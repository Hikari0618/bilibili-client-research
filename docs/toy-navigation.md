# Toy 详情页：内嵌 WebView、JSBridge 与导航守卫

分析对象：`哔哩哔哩_9.25.0.apk`（`tv.danmaku.bili`，versionName 9.25.0，39 个 dex，分析日期 2026-12-30）。

本文记录官方客户端「Toy 详情页」如何承载 H5 玩具、`toy.navigate` 如何跳到原生页、原生「关注 UP」按钮与关注状态接口。证据等级沿用 [README](../README.md#0-阅读约定)：**A 代码事实**、**B 代码推断**、**C 未确认/服务端行为**。

---

## 1. 页面整体结构（A）

Toy 详情页不是纯 H5，也不是纯原生，而是 **Compose 原生页面 + 内嵌 WebView**：

- `kntr.app.toy.ui.detail.ToyDetailKt` 里通过 `ToyNavigationGuardKt.b(str2, str3, ...)` 创建 `kntr.base.webview.e`（官方统一 WebView 状态对象），随后用 `WebViewKt.a(eVar, lu53VarC, ..., iKContainerAbility, ...)` 把 WebView 挂进 Compose 页面（`ToyDetailKt.java:621`、`:2637`）。
- `iKContainerAbility` 是原生 JSB 能力集合（`kntr.base.jsb.api.IKContainerAbility`），由 `kntr.app.toy.jsb.KToyJsbService` 实现；也就是说 Toy H5 里拿到的 `toy.*` 桥是原生注入的，不是 H5 自己实现。
- 原生层还在 Toy 详情页绘制悬浮作者胶囊、底部面板等（`ToyInfoPanelSectionsKt.java:648/809` 等），因此官方页面里能看到的「关注 UP」按钮实际上是原生 Compose 组件。

结论：官方实现的核心是「H5 负责玩法渲染 + 原生 JSB 负责所有账户与跳转动作」。

---

## 2. 导航守卫：MainFrame / ChildFrame / NewWindow 统一拦截（A/B）

`kntr.app.toy.ui.ToyNavigationGuardKt` 的 `rememberToyWebViewState` 给官方 WebView 安装导航拦截器：

- 拦截回调收到的第三参是 `WebViewNavigationTarget`，内置映射明确区分：
  - `MainFrame`
  - `ChildFrame`
  - `NewWindow`（即 H5 的 `window.open` / 新窗口）
  （见 `ToyNavigationGuardKt.java` 的 switch 静态表 `a.h`）。
- 放行判断 `ToyNavigationGuardKt.a(url, selfHost, allowList)`：
  - `about:blank`、`bilibili://` 等非 http(s) 地址不按普通域名匹配；
  - http(s) 且 host 等于 selfHost（自身页面 host）直接放行；
  - 否则拿 host 与 allowList 模式逐段比较（支持 `*` 通配）匹配；
  - 不匹配时记录 `navigation blocked`，并向 `ToyNavigationGuardLayer.Navigation` 上报。
- allowList 来自 `kntr.app.toy.core.ToyNavigationAllowList`：从 SharedPreferences 读取 `allow_list_patterns`，并异步刷新；**具体线上 allowlist 内容由服务端下发，不在 APK 内**（B）。
- 守卫被触发时有一条明确日志文案：
  `H5 请改用 toy.navigate JSB 跳转，不要直接导航到 bilibili://`
  ——说明官方期望 Toy H5 的所有原生跳转都走 `toy.navigate`，而不是 `location.href` 或 `bilibili://` 直链。

对第三方 WebView 的启示（B）：只放行主 frame 不够，`ChildFrame` 和 `NewWindow` 也必须进入同一套导航策略；Toy 内容在 iframe 中点击链接/作者空间属于 `ChildFrame`，`toy.navigate` 的 Web fallback 走 `window.open` 属于 `NewWindow`。

---

## 3. JSB `toy.navigate`：官方如何从 H5 跳原生页（A）

`kntr.app.toy.jsb.KToyJsbService` 的 `navigate(NavigateReq)`（协程体在 `KToyJsbService$navigate$2`）把请求类型映射为 URI，然后直接交给全局路由器：

| `NavigateType` | 目标 URI（节选） |
|---|---|
| `SPACE` | `bilibili://space/<id>` |
| `VIDEO` | `bilibili://video/<id>` |
| `LIVE` | `bilibili://live/<id>` |
| `TOY` | `bilibili://toy/detail/<id>` |
| `OPUS` | `bilibili://opus/detail/<id>` |
| `ARTICLE` | `bilibili://article/<id>` |
| `DYNAMIC` | `bilibili://following/detail/<id>` |
| `PGC` | `bilibili://pgc/season?...`（带 `season_id` / `ep_id`） |
| `SEARCH` | `bilibili://search`（追加 `keyword`） |
| `TOPIC` | `https://m.bilibili.com/topic-detail`（追加 `topic_id`） |
| `RAW` | 原样使用传入的 HTTPS URL |
| `SHOP` / `CREATIVE` / `ITEM` 等 | `mall.bilibili.com` / `bilibili://mall/toy/resolve` 等商城路径 |

执行细节：

- 会补 `from_spmid=toy.toy-detail.<toyId>.0`（`KToyJsbService.java:385-387`）；
- `navigate$2` 最终调用 `GlobalRouterKt.getGlobalRouter().launch(this.$uri.build())`，**不是 `window.open`**；
- 额外的 `NavigateReq.c` 参数会追加进 query，但排除保留字段（`pm11.e` 及 `toy_origin_url` 等）。

因此官方 Toy 页面「关注 UP」若要从 Toy 里跳到 UP 空间，H5 只需调用 `toy.navigate({type:'space', id})`，原生按 `bilibili://space/<id>` 打开。

---

## 4. 关注状态与原生「关注 UP」（A）

### 4.1 H5 / 原生桥的数据接口

`com.bilibili.lib.fasthybrid.runtime.ability.toy.ToyOpenApi` 是 Retrofit 接口，base URL 为：

```text
https://miniapp.bilibili.com
```

关键方法（均为 `@GET`）：

| 方法 | 路径 | 查询参数 |
|---|---|---|
| `getAuthorProfile` | `/open/open_api/v1/miniapp/up/info` | — |
| `getAuthorRelation` | `/open/open_api/v1/miniapp/up/relation` | `access_key=<占位符>` |
| `getAuthorVideos` | `/open/open_api/v1/miniapp/up/archives` | `page`、`size` |
| `getCloudStorage` | `/open/open_api/v1/miniapp/cloud-storage/get` | `keys`、`access_key` |
| `getQrCode` | `/open/open_api/v1/miniapp/common/qr-code` | `path`、`size`、`access_key` |

实现方是混淆类 `com.bilibili.lib.fasthybrid.runtime.ability.toy.c`（`ToyAuthorAbility`，`ToyAuthorAbility$call$1` 为其协程续体）；`getAuthorRelation` 会用当前登录账号的 `access_key` 查询服务端粉丝关系。**关注状态是服务端返回的，不是客户端本地判断**。

### 4.2 官方原生页面的「关注 UP」

`kntr.app.toy.ui.panel.ToyInfoPanelSectionsKt` 的 `ToyAuthorCard`：

- `SyncCenter.getRelationStates()` 收集关系状态（`ToyInfoPanelSectionsKt.java:648`）；
- 使用 `FollowButtonKt.a(...)`，传入 `RelationStatus.FOLLOW_HIM` / `NO_RELATION`、`FollowStyle.SINGLE_EFFECTIVE`，以及埋点 `spmid="toy.toy-detail-float.0.0"`、`from_spmid=toy.toy-detail...`（`:809`）。

也就是说，官方客户端的「关注 UP」是原生按钮，直接走原生关系链同步逻辑；不是 H5 页面里的一个 HTML 按钮。

---

## 5. H5 侧 Web fallback（远端 JS，非 APK 解包）（B）

没有原生 `biliInjectV2` 时，`s1.hdslb.com/bfs/seed/toy/app/sdk/toy-host.js` 会走浏览器回退逻辑，关键点：

- UA 检测：
  - `z() = /BiliApp/i.test(navigator.userAgent)`；
  - `B() = !z() && /Android|iPhone|iPad|iPod|Mobile/i.test(UA)`；
  - `B()` 为 true 时，`getUserProfile` / `authorRelation` / `videoUserActions` / `chargeUnlock` 等 RPC 直接返回 `unsupported`，并弹「请在哔哩哔哩 App 中打开 / 该功能需要使用你的 B站登录信息」。
- Web 端接口（在 `www.bilibili.com` 页面里用带 Cookie 的 fetch）：
  - `GET /x/toy/sdk/user/profile`
  - `GET /x/toy/sdk/author/relation?id=<toyId>`
  - `POST /x/toy/sdk/video/actions`（`id` + `aids` / `videos`）
  - `GET /x/toy/sdk/author/profile`、`POST /x/toy/sdk/author/videos` 等
- RPC `kind: "navigate"`（非原生桥路径）对 `space` 等目标使用 `window.open(Na(e, location.href), '_blank', 'noopener,noreferrer')`；原生桥路径则是 `kind: "jsb"`, method `"toy.navigate"`，最终调 `toy.getAuthorRelation` 等。
- `authorRelation` 的 HTTP 返回是 `{code:0,data:{status:'unauthorized'|'ok'...}}`（未登录时 `unauthorized`），仍是服务端检查。

对比官方（第 3 节）：官方 App 因为有 `KToyJsbService`，`toy.navigate` 直接进 `GlobalRouter`；浏览器/无桥环境才退到 `window.open`。

---

## 6. 对第三方客户端 WebView 的兼容要点（B）

1. **UA**：Toy H5 用 `/BiliApp/i` 区分 App 与手机浏览器；WebView 里想要打开 App 专属能力，UA 必须带 `BiliApp/<版本>` 标记。
2. **Cookie**：Web fallback 的 `/x/toy/sdk/...` 依赖登录 Cookie（`.bilibili.com`），普通 WebView 需要先在 `CookieManager` 同步账号 Cookie。
3. **导航**：同时处理三种导航目标：主 frame（含 `bilibili://` 拦截）、子 frame（Toy iframe 内链接）、新窗口（`window.open` / `toy.navigate` Web fallback）。
4. **JS 桥**：若 WebView 没有官方 `biliInjectV2`，要么注入一个最小桥响应 `toy.navigate`（映射 space/video/live 等到原生路由），要么把 `window.open` 改写成当前 frame 导航并交给导航策略。
5. **关注状态**：查询 `authorRelation` 是服务端行为；关注动作本身官方走原生 `FollowButtonKt` 关系链，H5 侧只能跳转到 UP 空间或依赖页面自己的关注接口。

---

## 7. 未确认项

| 项 | 现状 | 说明 |
|---|---|---|
| 线上 `allow_list_patterns` 具体内容 | 不在 APK 内 | `ToyNavigationAllowList` 会从服务端配置刷新，代码只提供匹配逻辑 |
| `ToyNavigationGuardKt.a` 对空 allowList 的最终行为 | 反编译存在 `set.isEmpty()` 分支，但混淆导致返回值不直观 | 代码事实：selfHost 匹配和模式匹配存在；边界行为未真机验证 |
| Toy H5 的 `toy.navigate` 在官方页面到底走 `kind:jsb` 还是 `kind:navigate` | H5 端 JS 分支同时存在两条 | 需要抓官方 Toy 页面请求/桥日志确认；两者最终都能达到原生路由（B） |
| `toy-host.js` 的 `authorRelation` HTTP 返回字段全集 | 未登录只验证到 `status:unauthorized`；登录态未抓包 | 需要真机/登录态抓 `/x/toy/sdk/author/relation` 响应（C） |

---

## 8. 证据文件

`evidence/classes/` 下保存了本次反编译的关键类（仅保留分析所需，未含用户标识）：

- `kntr__app__toy__ui__ToyNavigationGuardKt.java`
- `kntr__app__toy__core__ToyNavigationAllowList.java`
- `kntr__app__toy__jsb__KToyJsbService.java`
- `kntr__app__toy__jsb__KToyJsbService$navigate$2.java`
- `kntr__app__toy__ui__detail__ToyDetailKt.java`
- `kntr__app__toy__ui__panel__ToyInfoPanelSectionsKt.java`
- `com__bilibili__lib__fasthybrid__runtime__ability__toy__ToyOpenApi.java`
- `com__bilibili__lib__fasthybrid__runtime__ability__toy__c__ToyAuthorAbility.java`

反编译流程见 [tools/decompile-notes.md](../tools/decompile-notes.md)；本次使用 `jadx 1.5.6 --single-class`，按 dex 定位后只导出上述类。
