package kntr.app.toy.ui;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.bilibili.lib.brouter.uri.Uri;
import defpackage.e4x2;
import defpackage.lvw2;
import defpackage.qvw2;
import defpackage.t1x2;
import defpackage.u1x2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kntr.app.toy.core.ToyNavigationAllowList;
import kntr.app.toy.ui.ToyNavigationGuardKt;
import kntr.app.toy.ui.ToyNavigationGuardLayer;
import kntr.app.toy.ui.prefetch.ToyShellPrefetchDelivery;
import kntr.base.config.KConfig;
import kntr.base.log.ILogger;
import kntr.base.log.KLog_androidKt;
import kntr.base.webview.api.ResourceResponse;
import kntr.base.webview.api.WebViewNavigationTarget;
import kntr.base.webview.e;
import kntr.common.trio.toast.ToasterKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: loaded from: 哔哩哔哩_9.25.0.apk */
public final class ToyNavigationGuardKt {

    @NotNull
    public static final ResourceResponse a = new ResourceResponse(new byte[0], "text/html", (String) null, 204, "No Content", MapsKt.mapOf(TuplesKt.to("Cache-Control", "no-store")), 4, (DefaultConstructorMarker) null);

    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WebViewNavigationTarget.values().length];
            try {
                iArr[WebViewNavigationTarget.MainFrame.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WebViewNavigationTarget.ChildFrame.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WebViewNavigationTarget.NewWindow.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final boolean a(String str, String str2, Set set) {
        String host;
        Locale locale;
        String lowerCase;
        String scheme;
        if (!set.isEmpty()) {
            String str3 = !StringsKt.isBlank(str) ? str : null;
            Uri orNull = str3 != null ? Uri.Companion.parseOrNull(str3) : null;
            String lowerCase2 = (orNull == null || (scheme = orNull.getScheme()) == null) ? null : scheme.toLowerCase(Locale.ROOT);
            if (!Intrinsics.areEqual(lowerCase2, "bilibili")) {
                if (!Intrinsics.areEqual(str, "about:blank")) {
                    if ((Intrinsics.areEqual(lowerCase2, "http") || Intrinsics.areEqual(lowerCase2, "https")) && (host = orNull.getHost()) != null) {
                        if (StringsKt.isBlank(host)) {
                            host = null;
                        }
                        if (host != null && (lowerCase = host.toLowerCase((locale = Locale.ROOT))) != null) {
                            if (!Intrinsics.areEqual(lowerCase, str2 != null ? str2.toLowerCase(locale) : null)) {
                                Set set2 = set;
                                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                    Iterator it = set2.iterator();
                                    while (it.hasNext()) {
                                        String lowerCase3 = StringsKt.trim((String) it.next()).toString().toLowerCase(Locale.ROOT);
                                        if (lowerCase3.length() != 0) {
                                            List listS = StringsKt.S(lowerCase3, new char[]{'.'}, 0, 6);
                                            List listS2 = StringsKt.S(lowerCase, new char[]{'.'}, 0, 6);
                                            if (listS.size() == listS2.size()) {
                                                List list = listS;
                                                boolean z = list instanceof Collection;
                                                if (!z || !list.isEmpty()) {
                                                    Iterator it2 = list.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (((String) it2.next()).length() == 0) {
                                                            }
                                                        }
                                                    }
                                                }
                                                if (!z || !list.isEmpty()) {
                                                    Iterator it3 = list.iterator();
                                                    while (it3.hasNext()) {
                                                        if (!Intrinsics.areEqual((String) it3.next(), "*")) {
                                                            Collection indices = CollectionsKt.getIndices(listS);
                                                            if (!(indices instanceof Collection) || !indices.isEmpty()) {
                                                                IntIterator it4 = indices.iterator();
                                                                while (it4.hasNext()) {
                                                                    int iNextInt = it4.nextInt();
                                                                    if (!Intrinsics.areEqual(listS.get(iNextInt), "*") && !Intrinsics.areEqual(listS.get(iNextInt), listS2.get(iNextInt))) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @FunctionKeyMeta(endOffset = 7993, key = -1063341790, startOffset = 4635)
    @Composable
    @NotNull
    public static final e b(String str, String str2, Function0<String> function0, jtv0 jtv0Var, Composer composer, int i, int i2) {
        e eVar;
        e eVar2;
        jtv0 jtv0Var2 = (i2 & 8) != 0 ? null : jtv0Var;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1063341790, i, -1, "kntr.app.toy.ui.rememberToyWebViewState (ToyNavigationGuard.kt:132)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(composer.consume(ToasterKt.getLocalToaster()), composer, 0);
        State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(StringResourcesKt.stringResource(d6z.k(198), composer, 0), composer, 0);
        State stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(str2, composer, (i >> 3) & 14);
        State stateRememberUpdatedState4 = SnapshotStateKt.rememberUpdatedState(function0, composer, (i >> 6) & 14);
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            List<qvw2> list = lvw2.a;
            objRememberedValue = Boolean.valueOf(KConfig.INSTANCE.ff("dd.toy.nav_guard_enable", true));
            composer.updateRememberedValue(objRememberedValue);
        }
        boolean zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new t1x2(new ycm(stateRememberUpdatedState3, 3), new qrb0(stateRememberUpdatedState4, 2));
            composer.updateRememberedValue(objRememberedValue2);
        }
        final t1x2 t1x2Var = (t1x2) objRememberedValue2;
        Object objRememberedValue3 = composer.rememberedValue();
        Object obj = objRememberedValue3;
        if (objRememberedValue3 == companion.getEmpty()) {
            if (zBooleanValue) {
                final u1x2 u1x2Var = new u1x2(stateRememberUpdatedState, stateRememberUpdatedState2);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                e eVar3 = new e(3, new Function2() { // from class: v1x2
                    public final Object invoke(Object obj2, Object obj3) {
                        e eVar4;
                        boolean z;
                        Ref.ObjectRef objectRef2 = objectRef;
                        t1x2 t1x2Var2 = t1x2Var;
                        u1x2 u1x2Var2 = u1x2Var;
                        String str3 = (String) obj2;
                        WebViewNavigationTarget webViewNavigationTarget = (WebViewNavigationTarget) obj3;
                        Object obj4 = objectRef2.element;
                        e eVar5 = null;
                        if (obj4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("state");
                            eVar4 = null;
                        } else {
                            eVar4 = (e) obj4;
                        }
                        String strC = ToyNavigationGuardKt.c(eVar4.c());
                        ToyNavigationAllowList toyNavigationAllowList = ToyNavigationAllowList.a;
                        Set<String> setB = ToyNavigationAllowList.d;
                        if (setB == null) {
                            toyNavigationAllowList.getClass();
                            setB = ToyNavigationAllowList.b();
                            ToyNavigationAllowList.d = setB;
                        } else {
                            toyNavigationAllowList.getClass();
                        }
                        if (ToyNavigationGuardKt.a(str3, strC, setB)) {
                            ILogger kLog = KLog_androidKt.getKLog();
                            StringBuilder sb = new StringBuilder("navigation allowed: target=");
                            sb.append(webViewNavigationTarget);
                            sb.append(" selfHost=");
                            sb.append(strC);
                            sb.append(" url=");
                            id51.a(sb, str3, kLog, "ToyNavGuard");
                            z = false;
                        } else {
                            String str4 = Intrinsics.areEqual(StringsKt.j0(':', str3).toLowerCase(Locale.ROOT), "bilibili") ? ", H5 请改用 toy.navigate JSB 跳转，不要直接导航到 bilibili://" : "";
                            KLog_androidKt.getKLog().w("ToyNavGuard", "navigation blocked: target=" + webViewNavigationTarget + ", url=" + str3 + str4);
                            ToyNavigationGuardLayer toyNavigationGuardLayer = ToyNavigationGuardLayer.Navigation;
                            Object obj5 = objectRef2.element;
                            if (obj5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("state");
                            } else {
                                eVar5 = (e) obj5;
                            }
                            t1x2Var2.a(str3, toyNavigationGuardLayer, webViewNavigationTarget, eVar5.c());
                            u1x2Var2.invoke(str3);
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                });
                objectRef.element = eVar3;
                eVar2 = eVar3;
            } else {
                eVar2 = new e(7, (Function2) null);
            }
            if (str.length() > 0) {
                eVar2.f(str);
            }
            composer.updateRememberedValue(eVar2);
            obj = eVar2;
        }
        e eVar4 = (e) obj;
        int i3 = i & 14;
        boolean zChangedInstance = (((i3 ^ 6) > 4 && composer.changed(str)) || (i & 6) == 4) | composer.changedInstance(eVar4);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
            objRememberedValue4 = new ToyNavigationGuardKt$rememberToyWebViewState$1$1(str, eVar4, null);
            composer.updateRememberedValue(objRememberedValue4);
        }
        EffectsKt.LaunchedEffect(str, (Function2) objRememberedValue4, composer, i3);
        if (zBooleanValue) {
            composer.startReplaceGroup(1664925302);
            Unit unit = Unit.INSTANCE;
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new ToyNavigationGuardKt$rememberToyWebViewState$2$1(null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue5, composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1664996416);
            composer.endReplaceGroup();
        }
        Object objRememberedValue6 = composer.rememberedValue();
        if (objRememberedValue6 == companion.getEmpty()) {
            objRememberedValue6 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue6);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue6;
        boolean zChanged = composer.changed(eVar4) | composer.changed(coroutineScope);
        Object objRememberedValue7 = composer.rememberedValue();
        if (zChanged || objRememberedValue7 == companion.getEmpty()) {
            if (zBooleanValue && e4x2.a == ToyShellPrefetchDelivery.Intercept) {
                eVar = eVar4;
                objRememberedValue7 = new kntr.app.toy.ui.a(new mzm0(eVar4, 4), new b(t1x2Var, eVar, coroutineScope, stateRememberUpdatedState, stateRememberUpdatedState2));
            } else {
                eVar = eVar4;
                objRememberedValue7 = null;
            }
            composer.updateRememberedValue(objRememberedValue7);
        } else {
            eVar = eVar4;
        }
        kntr.app.toy.ui.a aVar = (kntr.app.toy.ui.a) objRememberedValue7;
        if (aVar == null && jtv0Var2 == null) {
            composer.startReplaceGroup(1666821696);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1666304678);
            boolean zChanged2 = composer.changed(eVar) | composer.changed(aVar) | ((((i & 7168) ^ 3072) > 2048 && composer.changed(jtv0Var2)) || (i & 3072) == 2048);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue8 == companion.getEmpty()) {
                pdz0 pdz0Var = new pdz0((Function1) null);
                if (aVar != null) {
                    ((ArrayList) pdz0Var.b).add(aVar);
                }
                if (jtv0Var2 != null) {
                    ((ArrayList) pdz0Var.b).add(jtv0Var2);
                }
                eVar.e.setValue(pdz0Var);
                KLog_androidKt.getKLog().i("ToyNavGuard", ys3.a("interceptors installed, documentGuard=", " shellPrefetch=", aVar != null, jtv0Var2 != null));
                composer.updateRememberedValue(Unit.INSTANCE);
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return eVar;
    }

    @Nullable
    public static final String c(String str) {
        Uri orNull;
        String host;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null && (orNull = Uri.Companion.parseOrNull(str)) != null && (host = orNull.getHost()) != null && !StringsKt.isBlank(host)) {
                return host;
            }
        }
        return null;
    }
}
