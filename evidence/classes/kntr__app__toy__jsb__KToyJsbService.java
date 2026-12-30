package kntr.app.toy.jsb;

import com.bapis.bilibili.app.dynamic.v2.AdditionUP;
import com.bilibili.lib.brouter.uri.Builder;
import com.bilibili.lib.brouter.uri.Uri;
import defpackage.cjf2;
import defpackage.f0w0;
import defpackage.pm11;
import defpackage.tl33;
import defpackage.yif2;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kntr.base.account.AccountState;
import kntr.base.account.model.UserInfo;
import kntr.base.jsb.api.IKCoreAbility;
import kntr.base.jsb.api.JsbBizException;
import kntr.base.jsb.api.toy.AbilitiesResp;
import kntr.base.jsb.api.toy.ContainerState;
import kntr.base.jsb.api.toy.NavigateReq;
import kntr.base.jsb.api.toy.NavigateType;
import kntr.base.jsb.api.toy.PlayerState;
import kntr.base.jsb.api.toy.ToyJsbServiceApi;
import kntr.base.log.ILogger;
import kntr.base.log.KLog_androidKt;
import kntr.base.neuron.IPlatformNeuron;
import kntr.base.neuron.KNeuron;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.TailCallAsyncStackTraceEntryKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: 哔哩哔哩_9.25.0.apk */
public final class KToyJsbService implements ToyJsbServiceApi {

    @NotNull
    public static final List<String> d = CollectionsKt.listOf(new String[]{"position", "rate", "duration", "playing", "muted"});

    @NotNull
    public final IKCoreAbility a;

    @Nullable
    public final f0w0 b;

    @NotNull
    public final List<String> c;

    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NavigateType.values().length];
            try {
                iArr[NavigateType.SHOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigateType.CREATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NavigateType.ITEM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NavigateType.VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NavigateType.SPACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NavigateType.SEARCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NavigateType.OPUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NavigateType.TRIBEE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NavigateType.TOY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NavigateType.TOPIC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[NavigateType.LIVE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[NavigateType.PGC.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[NavigateType.ARTICLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[NavigateType.DYNAMIC.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[NavigateType.FAVORITE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[NavigateType.AUDIO.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[NavigateType.CHEESE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[NavigateType.GAME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[NavigateType.MANGA.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[NavigateType.RAW.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: kntr.app.toy.jsb.KToyJsbService$closeBrowser$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KToyJsbService.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            int i = this.label;
            if (i == 0) {
                IKCoreAbility iKCoreAbility = KToyJsbService.this.a;
                this.label = 1;
                if (iKCoreAbility.closeBrowser(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                dru1.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            return Unit.INSTANCE;
        }
    }

    public KToyJsbService(IKCoreAbility iKCoreAbility, f0w0 f0w0Var, List<String> list) {
        this.a = iKCoreAbility;
        this.b = f0w0Var;
        this.c = list;
    }

    public static String D1(Long l) {
        String strValueOf;
        if (l != null) {
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null && (strValueOf = String.valueOf(l.longValue())) != null) {
                return strValueOf;
            }
        }
        nai1.d(1012, "Toy author is unavailable", (Throwable) null, 0, 12);
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kntr.base.jsb.api.JsbBizException */
    public static String U1(NavigateReq navigateReq) throws JsbBizException {
        String string = StringsKt.trim(navigateReq.b).toString();
        if (pm11.f.matches(string)) {
            return string;
        }
        throw new JsbBizException(1013, lve0.a("invalid ", navigateReq.a.name().toLowerCase(Locale.ROOT), " id: ", navigateReq.b), (Throwable) null, false, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kntr.base.jsb.api.JsbBizException */
    public static String V(NavigateReq navigateReq) throws JsbBizException {
        String string = StringsKt.trim(navigateReq.b).toString();
        if (pm11.c.matches(string)) {
            return string;
        }
        throw new JsbBizException(1013, lve0.a("invalid ", navigateReq.a.name().toLowerCase(Locale.ROOT), " id: ", navigateReq.b), (Throwable) null, false, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kntr.base.jsb.api.JsbBizException */
    public static String u(String str, NavigateReq navigateReq) throws JsbBizException {
        MatchResult matchResultMatchEntire = pm11.d.matchEntire(StringsKt.trim(navigateReq.b).toString());
        if (matchResultMatchEntire == null) {
            throw new JsbBizException(1013, lve0.a("invalid ", navigateReq.a.name().toLowerCase(Locale.ROOT), " id: ", navigateReq.b), (Throwable) null, false, 12, (DefaultConstructorMarker) null);
        }
        MatchResult.Destructured destructured = matchResultMatchEntire.getDestructured();
        String str2 = (String) destructured.getMatch().getGroupValues().get(1);
        return iwo1.a(str, Intrinsics.areEqual(str2, "ep") ? "/ep/" : "/", (String) destructured.getMatch().getGroupValues().get(2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kntr.base.jsb.api.JsbBizException */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object E(NavigateReq navigateReq, ContinuationImpl continuationImpl) throws JsbBizException {
        KToyJsbService$navigate$1 kToyJsbService$navigate$1;
        Builder builderAppendQueryParameter;
        Object obj;
        String strValueOf;
        String strD;
        if (continuationImpl instanceof KToyJsbService$navigate$1) {
            kToyJsbService$navigate$1 = (KToyJsbService$navigate$1) continuationImpl;
            int i = kToyJsbService$navigate$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                kToyJsbService$navigate$1.label = i - Integer.MIN_VALUE;
            } else {
                kToyJsbService$navigate$1 = new KToyJsbService$navigate$1(this, continuationImpl);
            }
        } else {
            kToyJsbService$navigate$1 = new KToyJsbService$navigate$1(this, continuationImpl);
        }
        Object obj2 = kToyJsbService$navigate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = kToyJsbService$navigate$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            f0w0 f0w0Var = this.b;
            kntr.app.toy.core.b.a aVarH5 = f0w0Var != null ? f0w0Var.H5() : null;
            Long lBoxLong = aVarH5 != null ? Boxing.boxLong(aVarH5.h) : null;
            NavigateType navigateType = navigateReq.a;
            int[] iArr = a.a;
            int i3 = iArr[navigateType.ordinal()];
            if (i3 == 1) {
                builderAppendQueryParameter = Uri.Companion.parse("https://mall.bilibili.com/neul-next/detailshop/index.html").buildUpon().appendQueryParameter("page", "detailshop_detail").appendQueryParameter("noTitleBar", "1").appendQueryParameter("smallShopMid", U1(navigateReq)).appendQueryParameter("toy_publisherMid", D1(lBoxLong)).appendQueryParameter("msource", "toy");
            } else if (i3 == 2) {
                builderAppendQueryParameter = Uri.Companion.parse("https://mall.bilibili.com/neul-next/creativity/detail").buildUpon().appendQueryParameter("creativeId", U1(navigateReq)).appendQueryParameter("msource", "toy");
            } else if (i3 != 3) {
                NavigateType navigateType2 = navigateReq.a;
                String str = navigateReq.b;
                switch (iArr[navigateType2.ordinal()]) {
                    case 4:
                        strD = jn0.d("bilibili://video/", str);
                        break;
                    case 5:
                        strD = jn0.d("bilibili://space/", str);
                        break;
                    case 6:
                        strD = "bilibili://search";
                        break;
                    case 7:
                        strD = jn0.d("bilibili://opus/detail/", str);
                        break;
                    case 8:
                        strD = jn0.d("bilibili://tribee/home/", str);
                        break;
                    case 9:
                        strD = jn0.d("bilibili://toy/detail/", str);
                        break;
                    case 10:
                        strD = "https://m.bilibili.com/topic-detail";
                        break;
                    case 11:
                        strD = jn0.d("bilibili://live/", V(navigateReq));
                        break;
                    case AdditionUP.UP_MID_FIELD_NUMBER /* 12 */:
                        strD = u("bilibili://pgc/season", navigateReq);
                        break;
                    case AdditionUP.USER_INFO_FIELD_NUMBER /* 13 */:
                        strD = jn0.d("bilibili://article/", V(navigateReq));
                        break;
                    case AdditionUP.DYNAMIC_ID_FIELD_NUMBER /* 14 */:
                        strD = jn0.d("bilibili://following/detail/", V(navigateReq));
                        break;
                    case AdditionUP.SHOW_TEXT_2_FIELD_NUMBER /* 15 */:
                        strD = "bilibili://user_center/favorite/folders/detail";
                        break;
                    case AdditionUP.DYN_TYPE_FIELD_NUMBER /* 16 */:
                        strD = jn0.d("bilibili://music/detail/", V(navigateReq));
                        break;
                    case AdditionUP.BUSINESS_ID_FIELD_NUMBER /* 17 */:
                        strD = u("bilibili://cheese/season", navigateReq);
                        break;
                    case AdditionUP.BADGE_TEXT_FIELD_NUMBER /* 18 */:
                        strD = "bilibili://game_center/detail";
                        break;
                    case AdditionUP.IS_PREMIERE_FIELD_NUMBER /* 19 */:
                        strD = jn0.d("https://manga.bilibili.com/m/detail/mc", V(navigateReq));
                        break;
                    case 20:
                        strD = str;
                        break;
                    default:
                        nai1.d(1001, "Unsupported navigate type", (Throwable) null, 0, 12);
                        return null;
                }
                builderAppendQueryParameter = Uri.Companion.parse(strD).buildUpon();
                if (navigateType2 == NavigateType.SEARCH) {
                    builderAppendQueryParameter.appendQueryParameter("keyword", str);
                }
                if (navigateType2 == NavigateType.TOPIC) {
                    builderAppendQueryParameter.appendQueryParameter("topic_id", str);
                }
                if (navigateType2 == NavigateType.FAVORITE || navigateType2 == NavigateType.GAME) {
                    builderAppendQueryParameter.appendQueryParameter("id", V(navigateReq));
                }
                for (Map.Entry entry : navigateReq.c.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (!pm11.e.contains(str2) && (navigateType2 != NavigateType.TOY || !Intrinsics.areEqual(str2, "toy_origin_url"))) {
                        builderAppendQueryParameter.appendQueryParameter(str2, str3);
                    }
                }
            } else {
                builderAppendQueryParameter = Uri.Companion.parse("bilibili://mall/toy/resolve").buildUpon().appendQueryParameter("itemsId", U1(navigateReq)).appendQueryParameter("toy_publisherMid", D1(lBoxLong)).appendQueryParameter("msource", "toy");
            }
            Long lBoxLong2 = aVarH5 != null ? Boxing.boxLong(aVarH5.a) : null;
            try {
                Result.Companion companion = Result.Companion;
                Json.Default r0 = Json.Default;
                r0.getSerializersModule();
                obj = Result.constructor-impl(r0.encodeToString(NavigateReq.Companion.serializer(), navigateReq));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str4 = (String) obj;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            KNeuron kNeuron = KNeuron.INSTANCE;
            if (lBoxLong2 != null && (strValueOf = String.valueOf(lBoxLong2.longValue())) != null) {
                str5 = strValueOf;
            }
            IPlatformNeuron.reportClick$default(kNeuron, false, "toy-detail.leave.0.click", MapsKt.mapOf(new Pair[]{TuplesKt.to("toy_id", str5), TuplesKt.to("jump_map", str4)}), (IPlatformNeuron.PageType) null, 8, (Object) null);
            if (lBoxLong2 != null) {
                builderAppendQueryParameter.appendQueryParameter("from_spmid", "toy.toy-detail." + lBoxLong2 + ".0");
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            KToyJsbService$navigate$2 kToyJsbService$navigate$2 = new KToyJsbService$navigate$2(builderAppendQueryParameter, null);
            kToyJsbService$navigate$1.L$0 = SpillingKt.nullOutSpilledVariable(navigateReq);
            kToyJsbService$navigate$1.L$1 = SpillingKt.nullOutSpilledVariable(aVarH5);
            kToyJsbService$navigate$1.L$2 = SpillingKt.nullOutSpilledVariable(builderAppendQueryParameter);
            kToyJsbService$navigate$1.L$3 = SpillingKt.nullOutSpilledVariable(lBoxLong2);
            kToyJsbService$navigate$1.L$4 = SpillingKt.nullOutSpilledVariable(str4);
            kToyJsbService$navigate$1.label = 1;
            if (BuildersKt.withContext(main, kToyJsbService$navigate$2, kToyJsbService$navigate$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                dru1.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Flow F0() {
        MutableStateFlow mutableStateFlowM0;
        Flow flowFilterNotNull;
        f0w0 f0w0Var = this.b;
        if (f0w0Var != null && (mutableStateFlowM0 = f0w0Var.m0()) != null && (flowFilterNotNull = FlowKt.filterNotNull(mutableStateFlowM0)) != null) {
            return flowFilterNotNull;
        }
        nai1.d(1006, "Display control is not available in current container", (Throwable) null, 0, 12);
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kntr.base.jsb.api.JsbBizException */
    @Nullable
    public final Unit I0(ovj2 ovj2Var) throws JsbBizException {
        f0w0 f0w0Var = this.b;
        if (f0w0Var == null) {
            nai1.d(1006, "Display control is not available in current container", (Throwable) null, 0, 12);
            return null;
        }
        String str = ovj2Var.a;
        if (f0w0Var.G4() && str != null && !Intrinsics.areEqual(str, "auto")) {
            throw new JsbBizException(1007, iwo1.a("Only \"auto\" orientation is available on this container (tablet or unfolded foldable); requested \"", str, "\""), (Throwable) null, false, 12, (DefaultConstructorMarker) null);
        }
        f0w0Var.I0(ovj2Var);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Flow N() {
        Flow<Unit> flowC5;
        f0w0 f0w0Var = this.b;
        if (f0w0Var != null && (flowC5 = f0w0Var.c5()) != null) {
            return flowC5;
        }
        nai1.d(1006, "Page close notification is not available in current container", (Throwable) null, 0, 12);
        return null;
    }

    @Nullable
    public final AbilitiesResp O0() {
        return new AbilitiesResp(CollectionsKt.plus(this.c, pm11.b));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0095, code lost:

        if (r10 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d6, code lost:

        if (r10 == r0) goto L31;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O1(qif2 r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kntr.app.toy.jsb.KToyJsbService.O1(qif2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object S2(pwj2 pwj2Var, ContinuationImpl continuationImpl) {
        KToyJsbService$setPlayerState$1 kToyJsbService$setPlayerState$1;
        if (continuationImpl instanceof KToyJsbService$setPlayerState$1) {
            kToyJsbService$setPlayerState$1 = (KToyJsbService$setPlayerState$1) continuationImpl;
            int i = kToyJsbService$setPlayerState$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                kToyJsbService$setPlayerState$1.label = i - Integer.MIN_VALUE;
            } else {
                kToyJsbService$setPlayerState$1 = new KToyJsbService$setPlayerState$1(this, continuationImpl);
            }
        } else {
            kToyJsbService$setPlayerState$1 = new KToyJsbService$setPlayerState$1(this, continuationImpl);
        }
        Object obj = kToyJsbService$setPlayerState$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = kToyJsbService$setPlayerState$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            KToyJsbService$setPlayerState$2 kToyJsbService$setPlayerState$2 = new KToyJsbService$setPlayerState$2(this, pwj2Var, null);
            kToyJsbService$setPlayerState$1.L$0 = SpillingKt.nullOutSpilledVariable(pwj2Var);
            kToyJsbService$setPlayerState$1.label = 1;
            if (BuildersKt.withContext(main, kToyJsbService$setPlayerState$2, kToyJsbService$setPlayerState$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                dru1.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object U0(mlx1 mlx1Var, ContinuationImpl continuationImpl) {
        KToyJsbService$openChargePanel$1 kToyJsbService$openChargePanel$1;
        kntr.app.toy.core.b.a aVarH5;
        if (continuationImpl instanceof KToyJsbService$openChargePanel$1) {
            kToyJsbService$openChargePanel$1 = (KToyJsbService$openChargePanel$1) continuationImpl;
            int i = kToyJsbService$openChargePanel$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                kToyJsbService$openChargePanel$1.label = i - Integer.MIN_VALUE;
            } else {
                kToyJsbService$openChargePanel$1 = new KToyJsbService$openChargePanel$1(this, continuationImpl);
            }
        } else {
            kToyJsbService$openChargePanel$1 = new KToyJsbService$openChargePanel$1(this, continuationImpl);
        }
        Object obj = kToyJsbService$openChargePanel$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = kToyJsbService$openChargePanel$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (mlx1Var.a <= 0) {
                nai1.d(1011, "minPrice must be positive (unit: 分)", (Throwable) null, 0, 12);
                return null;
            }
            f0w0 f0w0Var = this.b;
            if (f0w0Var == null || (aVarH5 = f0w0Var.H5()) == null) {
                nai1.d(1012, "Charge panel is not available in current container", (Throwable) null, 0, 12);
                return null;
            }
            long j = aVarH5.a;
            long j2 = aVarH5.h;
            if (j2 <= 0) {
                nai1.d(1012, "Toy author is unavailable", (Throwable) null, 0, 12);
                return null;
            }
            Object objC = h282.c();
            if ((objC instanceof AccountState.Logged ? (AccountState.Logged) objC : null) == null) {
                nai1.d(1002, "User not logged in", (Throwable) null, 0, 12);
                return null;
            }
            String strA = vyf2.a(j, "333.40216.", ".0");
            Builder builderBuildUpon = Uri.Companion.parse("https://www.bilibili.com/h5/upower/index").buildUpon();
            builderBuildUpon.appendQueryParameter("mid", String.valueOf(j2));
            builderBuildUpon.appendQueryParameter("toy_id", String.valueOf(j));
            builderBuildUpon.appendQueryParameter("isHideCustom", "1");
            builderBuildUpon.appendQueryParameter("min_price", String.valueOf(mlx1Var.a));
            builderBuildUpon.appendQueryParameter("navhide", "1");
            builderBuildUpon.appendQueryParameter("finish_close", "1");
            builderBuildUpon.appendQueryParameter("prePage", strA);
            builderBuildUpon.appendQueryParameter("from_spmid", strA);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            KToyJsbService$openChargePanel$2 kToyJsbService$openChargePanel$2 = new KToyJsbService$openChargePanel$2(builderBuildUpon, null);
            kToyJsbService$openChargePanel$1.L$0 = SpillingKt.nullOutSpilledVariable(mlx1Var);
            kToyJsbService$openChargePanel$1.L$1 = SpillingKt.nullOutSpilledVariable(aVarH5);
            kToyJsbService$openChargePanel$1.L$2 = SpillingKt.nullOutSpilledVariable(strA);
            kToyJsbService$openChargePanel$1.L$3 = SpillingKt.nullOutSpilledVariable(builderBuildUpon);
            kToyJsbService$openChargePanel$1.label = 1;
            if (BuildersKt.withContext(main, kToyJsbService$openChargePanel$2, kToyJsbService$openChargePanel$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                dru1.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kntr.base.jsb.api.JsbBizException */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object V2(ajf2 ajf2Var, ContinuationImpl continuationImpl) throws JsbBizException {
        KToyJsbService$saveMediaToAlbum$1 kToyJsbService$saveMediaToAlbum$1;
        MediaKind mediaKind;
        String strD;
        cjf2 cjf2Var;
        if (continuationImpl instanceof KToyJsbService$saveMediaToAlbum$1) {
            kToyJsbService$saveMediaToAlbum$1 = (KToyJsbService$saveMediaToAlbum$1) continuationImpl;
            int i = kToyJsbService$saveMediaToAlbum$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                kToyJsbService$saveMediaToAlbum$1.label = i - Integer.MIN_VALUE;
            } else {
                kToyJsbService$saveMediaToAlbum$1 = new KToyJsbService$saveMediaToAlbum$1(this, continuationImpl);
            }
        } else {
            kToyJsbService$saveMediaToAlbum$1 = new KToyJsbService$saveMediaToAlbum$1(this, continuationImpl);
        }
        Object objWithTimeout = kToyJsbService$saveMediaToAlbum$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = kToyJsbService$saveMediaToAlbum$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithTimeout);
                Map<MediaKind, Integer> map = yif2.a;
                String str = ajf2Var.a;
                if (Intrinsics.areEqual(str, "image")) {
                    mediaKind = MediaKind.IMAGE;
                } else {
                    if (!Intrinsics.areEqual(str, "video")) {
                        throw new JsbBizException(1001, jn0.d("Unsupported media type: ", ajf2Var.a), (Throwable) null, false, 12, (DefaultConstructorMarker) null);
                    }
                    mediaKind = MediaKind.VIDEO;
                }
                MediaKind mediaKind2 = mediaKind;
                String lowerCase = StringsKt.trim(StringsKt.j0(';', ajf2Var.b)).toString().toLowerCase(Locale.ROOT);
                if (!(mediaKind2 == MediaKind.IMAGE ? yif2.c : b.a).contains(lowerCase)) {
                    throw new JsbBizException(1103, iwo1.a("Album does not support ", lowerCase, " on this device"), (Throwable) null, false, 12, (DefaultConstructorMarker) null);
                }
                String str2 = (String) MapsKt.getValue(yif2.b, lowerCase);
                String str3 = ajf2Var.d;
                String str4 = (str3 == null || str3.length() <= 0) ? null : str3;
                String str5 = ajf2Var.e;
                if (str5 == null || str5.length() <= 0) {
                    str5 = null;
                }
                if (str4 == null && str5 == null) {
                    nai1.d(1106, "url and base64Data are both empty", (Throwable) null, 0, 12);
                    return null;
                }
                if (str4 != null && !StringsKt.startsWith(str4, "https://", true) && !StringsKt.startsWith(str4, "http://", true)) {
                    nai1.d(1105, "url must be http(s)", (Throwable) null, 0, 12);
                    return null;
                }
                if (str4 == null) {
                    int length = str5.length();
                    Map<MediaKind, Integer> map2 = yif2.a;
                    if (length > ((Number) MapsKt.getValue(map2, mediaKind2)).intValue()) {
                        throw new JsbBizException(1104, lnd2.a(MapsKt.getValue(map2, mediaKind2), "base64Data exceeds ", " chars"), (Throwable) null, false, 12, (DefaultConstructorMarker) null);
                    }
                }
                String str6 = ajf2Var.c;
                if (str6 == null || !yif2.d.matches(str6)) {
                    str6 = null;
                }
                if (str6 == null || (strD = StringsKt.m0('.', str6)) == null) {
                    Uuid.Companion.getClass();
                    strD = jn0.d("toy_", StringsKt.take(kotlin.uuid.b.c().toHexString(), 12));
                }
                cjf2 cjf2Var2 = new cjf2(mediaKind2, lowerCase, str2, iwo1.a(strD, ".", str2), str4, str4 == null ? str5 : null);
                ILogger kLog = KLog_androidKt.getKLog();
                String str7 = str4 != null ? "url" : "base64";
                StringBuilder sb = new StringBuilder("saveMediaToAlbum start kind=");
                sb.append(mediaKind2);
                sb.append(" mime=");
                sb.append(lowerCase);
                sb.append(" source=");
                id51.a(sb, str7, kLog, "KJsb_toy");
                KToyJsbService$saveMediaToAlbum$localPath$1 kToyJsbService$saveMediaToAlbum$localPath$1 = new KToyJsbService$saveMediaToAlbum$localPath$1(cjf2Var2, null);
                kToyJsbService$saveMediaToAlbum$1.L$0 = SpillingKt.nullOutSpilledVariable(ajf2Var);
                kToyJsbService$saveMediaToAlbum$1.L$1 = cjf2Var2;
                kToyJsbService$saveMediaToAlbum$1.label = 1;
                objWithTimeout = TimeoutKt.withTimeout(170000L, kToyJsbService$saveMediaToAlbum$localPath$1, kToyJsbService$saveMediaToAlbum$1);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cjf2Var = cjf2Var2;
            } else {
                if (i2 != 1) {
                    dru1.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cjf2Var = (cjf2) kToyJsbService$saveMediaToAlbum$1.L$1;
                ResultKt.throwOnFailure(objWithTimeout);
            }
            String str8 = (String) objWithTimeout;
            KLog_androidKt.getKLog().i("KJsb_toy", "saveMediaToAlbum success kind=" + cjf2Var.a + " localPath=" + str8);
            return new bjf2(str8);
        } catch (TimeoutCancellationException e) {
            nai1.d(1107, "saveMediaToAlbum timed out after 170000ms", e, 0, 8);
            return null;
        }
    }

    @Nullable
    public final Flow b3() {
        return FlowKt.flow(new KToyJsbService$onPlayerChange$2(h(), this, null));
    }

    @Nullable
    public final Object closeBrowser(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(null), TailCallAsyncStackTraceEntryKt.wrapContinuation("kntr.app.toy.jsb.KToyJsbService", "closeBrowser", "KToyJsbServiceProvider.kt", 403, new Object[]{"this", this}, continuation));
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final tl33 h() {
        f0w0 f0w0Var = this.b;
        tl33 tl33VarR6 = f0w0Var != null ? f0w0Var.r6() : null;
        if (tl33VarR6 != null) {
            return tl33VarR6;
        }
        KLog_androidKt.getKLog().e("ToyPlaybackContainer", "playback controller unavailable contentProvider=" + (f0w0Var != null));
        nai1.d(1009, "Video playback is not available in current container", (Throwable) null, 0, 12);
        return null;
    }

    @Nullable
    public final c223 j1() {
        UserInfo userInfo;
        Object objC = h282.c();
        AccountState.Logged logged = objC instanceof AccountState.Logged ? (AccountState.Logged) objC : null;
        if (logged != null && (userInfo = logged.getUserInfo()) != null) {
            return new c223(userInfo.getAvatarUrl(), userInfo.getName());
        }
        nai1.d(1002, "User not logged in", (Throwable) null, 0, 12);
        return null;
    }

    @Nullable
    public final ContainerState m0() {
        f0w0 f0w0Var = this.b;
        if (f0w0Var == null) {
            nai1.d(1006, "Display control is not available in current container", (Throwable) null, 0, 12);
            return null;
        }
        ContainerState containerState = (ContainerState) f0w0Var.m0().getValue();
        if (containerState != null) {
            return new ContainerState(containerState.a, containerState.b, containerState.c, containerState.d, containerState.e, CollectionsKt.emptyList());
        }
        nai1.d(1010, "Container state is not ready", (Throwable) null, 0, 12);
        return null;
    }

    @Nullable
    public final Unit n(fwb2 fwb2Var) {
        String strValueOf;
        kntr.app.toy.core.b.a aVarH5;
        KNeuron kNeuron = KNeuron.INSTANCE;
        f0w0 f0w0Var = this.b;
        Long lValueOf = (f0w0Var == null || (aVarH5 = f0w0Var.H5()) == null) ? null : Long.valueOf(aVarH5.a);
        if (lValueOf == null || (strValueOf = String.valueOf(lValueOf.longValue())) == null) {
            strValueOf = "";
        }
        IPlatformNeuron.reportClick$default(kNeuron, false, "toy.toy-detail.action.0.click", MapsKt.mapOf(new Pair[]{TuplesKt.to("toy_id", strValueOf), TuplesKt.to("user_event_id", fwb2Var.a)}), (IPlatformNeuron.PageType) null, 8, (Object) null);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object n1(jkk2 jkk2Var, Continuation<? super Unit> continuation) {
        Object obj;
        if (jkk2Var.a.length() == 0) {
            nai1.d(1003, "share url is empty", (Throwable) null, 0, 12);
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Uri.Companion.parse(jkk2Var.a).getScheme());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            nai1.d(1005, "share url is not a valid uri", (Throwable) null, 0, 12);
            return null;
        }
        f0w0 f0w0Var = this.b;
        if (f0w0Var != null) {
            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new KToyJsbService$share$2(f0w0Var, jkk2Var, null), TailCallAsyncStackTraceEntryKt.wrapContinuation("kntr.app.toy.jsb.KToyJsbService", "share", "KToyJsbServiceProvider.kt", 550, new Object[]{"scheme", str, "provider", f0w0Var, "this", this, "input", jkk2Var}, continuation));
            return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
        }
        nai1.d(1004, "Share is not available in current container", (Throwable) null, 0, 12);
        return null;
    }

    @Nullable
    public final Object o0(mhk2 mhk2Var, Continuation<? super Unit> continuation) {
        String str = mhk2Var.a;
        if (str == null) {
            str = "";
        }
        String str2 = mhk2Var.b;
        String str3 = str2 == null ? "" : str2;
        if (str.length() == 0 && str3.length() == 0) {
            nai1.d(1008, "sharePicture requires url or base64Data", (Throwable) null, 0, 12);
            return null;
        }
        f0w0 f0w0Var = this.b;
        if (f0w0Var != null) {
            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new KToyJsbService$sharePicture$2(f0w0Var, str, str3, null), TailCallAsyncStackTraceEntryKt.wrapContinuation("kntr.app.toy.jsb.KToyJsbService", "sharePicture", "KToyJsbServiceProvider.kt", 571, new Object[]{"pictureUrl", str, "pictureBase64", str3, "provider", f0w0Var, "this", this, "input", mhk2Var}, continuation));
            return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
        }
        nai1.d(1004, "Share is not available in current container", (Throwable) null, 0, 12);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object s2(ContinuationImpl continuationImpl) {
        KToyJsbService$getPlayerState$1 kToyJsbService$getPlayerState$1;
        KToyJsbService kToyJsbService;
        tl33 tl33Var;
        if (continuationImpl instanceof KToyJsbService$getPlayerState$1) {
            kToyJsbService$getPlayerState$1 = (KToyJsbService$getPlayerState$1) continuationImpl;
            int i = kToyJsbService$getPlayerState$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                kToyJsbService$getPlayerState$1.label = i - Integer.MIN_VALUE;
                kToyJsbService = this;
            } else {
                kToyJsbService = this;
                kToyJsbService$getPlayerState$1 = new KToyJsbService$getPlayerState$1(kToyJsbService, continuationImpl);
            }
        } else {
            kToyJsbService = this;
            kToyJsbService$getPlayerState$1 = new KToyJsbService$getPlayerState$1(kToyJsbService, continuationImpl);
        }
        Object obj = kToyJsbService$getPlayerState$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = kToyJsbService$getPlayerState$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            tl33 tl33VarH = kToyJsbService.h();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            KToyJsbService$getPlayerState$2 kToyJsbService$getPlayerState$2 = new KToyJsbService$getPlayerState$2(tl33VarH, null);
            kToyJsbService$getPlayerState$1.L$0 = tl33VarH;
            kToyJsbService$getPlayerState$1.label = 1;
            if (BuildersKt.withContext(main, kToyJsbService$getPlayerState$2, kToyJsbService$getPlayerState$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            tl33Var = tl33VarH;
        } else {
            if (i2 != 1) {
                dru1.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tl33Var = (tl33) kToyJsbService$getPlayerState$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        zl32 zl32Var = (zl32) tl33Var.c().getValue();
        return new PlayerState(zl32Var.a, ((Number) tl33Var.getDuration().getValue()).longValue(), zl32Var.b > 0.0d, ((Boolean) tl33Var.a().getValue()).booleanValue(), CollectionsKt.emptyList(), zl32Var.b, zl32Var.c);
    }
}
