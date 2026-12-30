package kntr.app.toy.ui.detail;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.navigationevent.NavigationEventInfo;
import androidx.navigationevent.compose.NavigationEventHandlerKt;
import androidx.navigationevent.compose.NavigationEventState;
import androidx.navigationevent.compose.RememberNavigationEventStateKt;
import com.bilibili.bililive.videoliveplayer.net.beans.BiliLiveGuardAchievement;
import com.bilibili.compose.theme.BiliThemeKt;
import com.bilibili.compose.theme.ThemeStrategy;
import com.bilibili.jsb.IPrivacyController;
import com.bilibili.upper.module.contribute.up.mds.MoodDailySignTransmitActivity;
import defpackage.c051;
import defpackage.c4x2;
import defpackage.e4x2;
import defpackage.f0w0;
import defpackage.g2x2;
import defpackage.gww2;
import defpackage.jk11;
import defpackage.luw2;
import defpackage.lvw2;
import defpackage.m3x2;
import defpackage.mvw2;
import defpackage.nww2;
import defpackage.op20;
import defpackage.oww2;
import defpackage.vuw2;
import defpackage.w0x2;
import defpackage.www2;
import defpackage.x0x2;
import defpackage.zww2;
import j$.time.Clock;
import java.util.List;
import java.util.Map;
import kntr.app.ad.biz.comment.dialog.AdCommentDialogContentKt;
import kntr.app.ad.biz.comment.dialog.f;
import kntr.app.toy.core.ToyBarTheme;
import kntr.app.toy.core.ToyDetailViewModel;
import kntr.app.toy.core.ToyMainAction;
import kntr.app.toy.core.ToyPanelViewModel;
import kntr.app.toy.core.b;
import kntr.app.toy.ui.ToyNavigationGuardKt;
import kntr.app.toy.ui.detail.ToyDetailKt;
import kntr.app.toy.ui.detail.ToyFunctionSheetHostKt;
import kntr.app.toy.ui.detail.ToyFunctionSheetOrigin;
import kntr.app.toy.ui.page.ToyPageCloseController;
import kntr.app.toy.ui.panel.ToyPanelTab;
import kntr.app.toy.ui.panel.k;
import kntr.app.toy.ui.prefetch.ToyShellPrefetch;
import kntr.app.toy.ui.prefetch.ToyShellPrefetchDelivery;
import kntr.app.toy.ui.prefetch.ToyShellPrefetchKt;
import kntr.app.toy.ui.share.ToyShareKt;
import kntr.app.toy.ui.share.ToyShareType;
import kntr.base.config.SharedPreferences;
import kntr.base.device.DeviceFormFactor;
import kntr.base.device.KDevice;
import kntr.base.facial.FacialError;
import kntr.base.jsb.api.IKContainerAbility;
import kntr.base.jsb.api.IKJsbAccessPolicy;
import kntr.base.jsb.api.toy.ContainerState;
import kntr.base.localization.g;
import kntr.base.neuron.IPlatformNeuron;
import kntr.base.neuron.KNeuron;
import kntr.base.router.Router;
import kntr.base.webview.WebViewKt;
import kntr.base.webview.WebViewNativeGestureHost;
import kntr.base.webview.e;
import kntr.common.comment.section.viewmodel.SectionViewModel;
import kntr.common.restricted.KRestrictedModeType;
import kntr.common.router.RouterKt;
import kntr.common.trio.systemui.Orientation;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.internal.ThrowNoWhenBranchMatchedExceptionKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: 哔哩哔哩_9.25.0.apk */
public final class ToyDetailKt {

    public static final class a implements IKContainerAbility {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        public final Map<KClass<?>, IPrivacyController> getPrivacyControllers() {
            return MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(f0w0.class), this.a));
        }
    }

    public static final class b implements DisposableEffectResult {
        public final /* synthetic */ m3x2 a;

        public b(m3x2 m3x2Var) {
            this.a = m3x2Var;
        }

        public final void dispose() {
            this.a.a();
        }
    }

    public static final class c implements DisposableEffectResult {
        public final /* synthetic */ ToyPageCloseController a;

        public c(ToyPageCloseController toyPageCloseController) {
            this.a = toyPageCloseController;
        }

        public final void dispose() {
            ToyPageCloseController toyPageCloseController = this.a;
            if (toyPageCloseController.d) {
                return;
            }
            toyPageCloseController.d = true;
            toyPageCloseController.a.tryEmit(Unit.INSTANCE);
        }
    }

    public static final class d implements f0w0 {
        public final MutableStateFlow<ContainerState> a;
        public final MutableSharedFlow b;
        public final /* synthetic */ ToyDetailViewModel c;
        public final /* synthetic */ State<Function2<ToyFunctionSheetOrigin, c4x2, Unit>> d;
        public final /* synthetic */ m3x2 e;
        public final /* synthetic */ State<Boolean> f;
        public final /* synthetic */ State<Function1<Orientation, Unit>> g;
        public final /* synthetic */ MutableState<Boolean> h;

        public d(MutableStateFlow<ContainerState> mutableStateFlow, ToyPageCloseController toyPageCloseController, ToyDetailViewModel toyDetailViewModel, State<? extends Function2<? super ToyFunctionSheetOrigin, ? super c4x2, Unit>> state, m3x2 m3x2Var, State<Boolean> state2, State<? extends Function1<? super Orientation, Unit>> state3, MutableState<Boolean> mutableState) {
            this.c = toyDetailViewModel;
            this.d = state;
            this.e = m3x2Var;
            this.f = state2;
            this.g = state3;
            this.h = mutableState;
            this.a = mutableStateFlow;
            this.b = toyPageCloseController.a;
        }

        @Override // defpackage.f0w0
        public final boolean G4() {
            return ((Boolean) this.f.getValue()).booleanValue();
        }

        @Override // defpackage.f0w0
        public final kntr.app.toy.core.b.a H5() {
            Object value = this.c.h.getValue();
            if (value instanceof kntr.app.toy.core.b.a) {
                return (kntr.app.toy.core.b.a) value;
            }
            return null;
        }

        @Override // defpackage.f0w0
        public final void I0(ovj2 ovj2Var) {
            String str = ovj2Var.a;
            if (str != null) {
                ((Function1) this.g.getValue()).invoke(nww2.b(str));
            }
            Boolean bool = ovj2Var.b;
            if (bool != null) {
                this.h.setValue(bool);
            }
        }

        @Override // defpackage.f0w0
        public final void V6(c4x2 c4x2Var) {
            ((Function2) this.d.getValue()).invoke(ToyFunctionSheetOrigin.H5, c4x2Var);
        }

        @Override // defpackage.f0w0
        public final Flow<Unit> c5() {
            return this.b;
        }

        @Override // defpackage.f0w0
        public final MutableStateFlow m0() {
            return this.a;
        }

        @Override // defpackage.f0w0
        public final void w6(c4x2 c4x2Var) {
            c4x2 c4x2VarE = ToyShareKt.e(ToyShareType.Picture, this.c, false, c4x2Var);
            if (c4x2VarE != null) {
                ToyShareKt.c(c4x2VarE, this.e);
            }
        }
    }

    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DeviceFormFactor.values().length];
            try {
                iArr[DeviceFormFactor.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceFormFactor.Pad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @FunctionKeyMeta(endOffset = 29269, key = -64955993, startOffset = 28801)
    @Composable
    public static final void a(final kntr.base.webview.e eVar, Function0<Unit> function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-64955993);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(eVar) : composerStartRestartGroup.changedInstance(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        boolean z = false;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-64955993, i2, -1, "kntr.app.toy.ui.detail.ToyBackHandler (ToyDetail.kt:657)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function0, composerStartRestartGroup, (i2 >> 3) & 14);
            NavigationEventState navigationEventStateRememberNavigationEventState = RememberNavigationEventStateKt.rememberNavigationEventState(NavigationEventInfo.None.INSTANCE, (List) null, (List) null, composerStartRestartGroup, 6, 6);
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && composerStartRestartGroup.changedInstance(eVar))) {
                z = true;
            }
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | z | composerStartRestartGroup.changed(stateRememberUpdatedState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: kntr.app.toy.ui.detail.a
                    public final Object invoke() {
                        e eVar2 = eVar;
                        if (eVar2.b()) {
                            BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ToyDetailKt$ToyBackHandler$1$1$1(eVar2, null), 3, (Object) null);
                        } else {
                            ((Function0) stateRememberUpdatedState.getValue()).invoke();
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            NavigationEventHandlerKt.NavigationBackHandler(navigationEventStateRememberNavigationEventState, true, (Function0) null, (Function0) objRememberedValue2, composerStartRestartGroup, 48, 4);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new c051(eVar, function0, i));
        }
    }

    /* JADX WARN: Code duplicated, block: B:279:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:286:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:289:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:290:0x0606  */
    /* JADX WARN: Code duplicated, block: B:293:0x0616  */
    /* JADX WARN: Code duplicated, block: B:296:0x062d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0656  */
    /* JADX WARN: Code duplicated, block: B:306:0x0676  */
    /* JADX WARN: Code duplicated, block: B:313:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:318:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:323:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:326:0x0718  */
    /* JADX WARN: Code duplicated, block: B:327:0x071c  */
    /* JADX WARN: Code duplicated, block: B:329:0x071f  */
    /* JADX WARN: Code duplicated, block: B:330:0x0722  */
    /* JADX WARN: Code duplicated, block: B:332:0x0725  */
    /* JADX WARN: Code duplicated, block: B:334:0x0728  */
    /* JADX WARN: Code duplicated, block: B:337:0x0734 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:338:0x0736  */
    /* JADX WARN: Code duplicated, block: B:341:0x073a  */
    /* JADX WARN: Code duplicated, block: B:343:0x0741  */
    /* JADX WARN: Code duplicated, block: B:344:0x0744  */
    /* JADX WARN: Code duplicated, block: B:347:0x0750  */
    /* JADX WARN: Code duplicated, block: B:348:0x075a  */
    /* JADX WARN: Code duplicated, block: B:351:0x0768  */
    /* JADX WARN: Code duplicated, block: B:356:0x0782  */
    /* JADX WARN: Code duplicated, block: B:361:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:364:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:367:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:368:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:371:0x0806  */
    /* JADX WARN: Code duplicated, block: B:372:0x080e  */
    /* JADX WARN: Code duplicated, block: B:375:0x082b  */
    /* JADX WARN: Code duplicated, block: B:377:0x0830  */
    /* JADX WARN: Code duplicated, block: B:379:0x0835  */
    /* JADX WARN: Code duplicated, block: B:384:0x0857  */
    /* JADX WARN: Code duplicated, block: B:391:0x0874  */
    /* JADX WARN: Code duplicated, block: B:394:0x088b  */
    /* JADX WARN: Code duplicated, block: B:395:0x0895  */
    /* JADX WARN: Code duplicated, block: B:400:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:405:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:408:0x0929  */
    /* JADX WARN: Code duplicated, block: B:410:0x0930  */
    /* JADX WARN: Code duplicated, block: B:415:0x0962  */
    /* JADX WARN: Code duplicated, block: B:420:0x0984  */
    /* JADX WARN: Code duplicated, block: B:427:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:430:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:431:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:436:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:438:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:439:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:441:0x0a00  */
    /* JADX WARN: Code duplicated, block: B:442:0x0a03  */
    /* JADX WARN: Code duplicated, block: B:444:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:452:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:458:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:460:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:461:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:466:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:504:0x0b50  */
    /* JADX WARN: Code duplicated, block: B:506:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:507:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:510:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:512:0x0b9d  */
    /* JADX WARN: Code duplicated, block: B:513:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:518:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:523:0x0bda  */
    /* JADX WARN: Code duplicated, block: B:525:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:530:0x0c11  */
    /* JADX WARN: Code duplicated, block: B:533:0x0c26  */
    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 22788, key = -322328548, startOffset = 4399)
    @Composable
    public static final void b(final oww2 oww2Var, final ToyDetailViewModel toyDetailViewModel, final String str, final ToyFoldPosture toyFoldPosture, final Modifier modifier, final Function2<? super Boolean, ? super Boolean, Unit> function2, final Function1<? super Orientation, Unit> function1, Function1<? super Boolean, Unit> function3, ToyShellPrefetch toyShellPrefetch, long j, Composer composer, final int i, final int i2) {
        int i3;
        long j2;
        int i4;
        final Function1<? super Boolean, Unit> function4;
        final long j3;
        Composer composer2;
        final ToyShellPrefetch toyShellPrefetch2;
        Function1<? super Boolean, Unit> function5;
        SnapshotMutationPolicy snapshotMutationPolicy;
        Composer composer3;
        MutableStateFlow mutableStateFlow;
        int i5;
        MutableState mutableState;
        MutableState mutableState2;
        SnapshotMutationPolicy snapshotMutationPolicy2;
        int i6;
        m3x2 m3x2Var;
        Object obj;
        final kntr.app.toy.core.b.a aVar;
        final boolean z;
        float f;
        int i7;
        MutableState mutableState3;
        State state;
        Function2 function6;
        State stateRememberUpdatedState;
        boolean zChanged;
        Object dVar;
        Function2 function7;
        ToyPageCloseController toyPageCloseController;
        d dVar2;
        boolean zChanged2;
        Object objRememberedValue;
        Object objRememberedValue2;
        int i8;
        SnapshotMutationPolicy snapshotMutationPolicy3;
        final MutableState mutableState4;
        Object objRememberedValue3;
        final MutableState mutableState5;
        Object objRememberedValue4;
        final long j4;
        boolean zChangedInstance;
        Object objRememberedValue5;
        Function0 function0;
        Object objRememberedValue6;
        ToyPageCloseController toyPageCloseController2;
        boolean z2;
        State stateRememberUpdatedState2;
        boolean zChanged3;
        Object objRememberedValue7;
        boolean zChanged4;
        Object objRememberedValue8;
        Composer composer4;
        final boolean z3;
        MutableState mutableState6;
        kntr.app.toy.core.b bVar;
        kntr.app.toy.core.b.a aVar2;
        ToyBarTheme toyBarTheme;
        int i9;
        ThemeStrategy themeStrategy;
        Object objRememberedValue9;
        SnapshotMutationPolicy snapshotMutationPolicy4;
        int i10;
        final MutableState mutableState7;
        Object objRememberedValue10;
        final MutableState mutableState8;
        boolean zChanged5;
        Object objRememberedValue11;
        final Function2 function8;
        boolean zChangedInstance2;
        Object objRememberedValue12;
        final int i11;
        final kntr.app.toy.core.b.a aVar3;
        Function0 constructor;
        int i12;
        x0x2 x0x2Var;
        boolean z4;
        boolean zChangedInstance3;
        Object objRememberedValue13;
        boolean zChangedInstance4;
        Object objRememberedValue14;
        Object objRememberedValue15;
        boolean zChangedInstance5;
        Object objRememberedValue16;
        boolean zChangedInstance6;
        Object objRememberedValue17;
        kntr.app.toy.core.b bVar2;
        kntr.app.toy.core.b.d dVar3;
        boolean zChanged6;
        Object objRememberedValue18;
        boolean zChangedInstance7;
        Object objRememberedValue19;
        boolean zChangedInstance8;
        Object objRememberedValue20;
        final ToyFunctionSheetOrigin toyFunctionSheetOrigin;
        ToyPanelTab toyPanelTab;
        Long lValueOf;
        boolean zChanged7;
        Object objRememberedValue21;
        Object value;
        kntr.app.toy.core.b.a aVar4;
        ToyPanelViewModel toyPanelViewModel;
        ToyPanelViewModel toyPanelViewModel2;
        boolean z5;
        final boolean z6;
        int iOrdinal;
        boolean zChanged8;
        Object objRememberedValue22;
        boolean z7;
        Function2 function2RememberComposableLambda;
        Composer composer5;
        int i13;
        int i14;
        ToyPageCloseController toyPageCloseController3;
        boolean zChangedInstance9;
        Object objRememberedValue23;
        Router router;
        Object objRememberedValue24;
        MutableState mutableState9;
        boolean zChangedInstance10;
        Object objRememberedValue25;
        boolean zChangedInstance11;
        Object objRememberedValue26;
        boolean z8;
        x0x2 x0x2Var2;
        Function2 function9;
        int i15;
        int i16;
        final ToyDetailViewModel toyDetailViewModel2 = toyDetailViewModel;
        Composer composerStartRestartGroup = composer.startRestartGroup(-322328548);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(oww2Var) : composerStartRestartGroup.changedInstance(oww2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(toyDetailViewModel2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(toyFoldPosture.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        int i17 = i2 & 64;
        if (i17 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 8388608 : 4194304;
        }
        int i18 = i2 & 128;
        int i19 = 100663296;
        if (i18 != 0) {
            i3 |= i19;
        } else if ((i & 100663296) == 0) {
            i19 = (i & 134217728) == 0 ? composerStartRestartGroup.changed(toyShellPrefetch) : composerStartRestartGroup.changedInstance(toyShellPrefetch) ? 67108864 : 33554432;
            i3 |= i19;
        }
        int i20 = i2 & 256;
        if (i20 != 0) {
            i4 = i3 | 805306368;
            j2 = j;
        } else {
            int i21 = i3;
            j2 = j;
            if ((i & 805306368) == 0) {
                i21 |= composerStartRestartGroup.changed(j2) ? 536870912 : 268435456;
            }
            i4 = i21;
        }
        if (composerStartRestartGroup.shouldExecute((i4 & 306783379) != 306783378, i4 & 1)) {
            if (i17 != 0) {
                Object objRememberedValue27 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue27 == Composer.Companion.getEmpty()) {
                    objRememberedValue27 = new wab0(3);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue27);
                }
                function5 = (Function1) objRememberedValue27;
            } else {
                function5 = function3;
            }
            ToyShellPrefetch toyShellPrefetch3 = i18 != 0 ? null : toyShellPrefetch;
            if (i20 != 0) {
                j2 = 0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-322328548, i4, -1, "kntr.app.toy.ui.detail.ToyDetail (ToyDetail.kt:111)");
            }
            long j5 = j2;
            int i22 = i4;
            Function1<? super Boolean, Unit> function10 = function5;
            State stateCollectAsState = SnapshotStateKt.collectAsState(toyDetailViewModel2.h, (CoroutineContext) null, (SnapshotMutationPolicy) null, composerStartRestartGroup, 0, 3);
            String str2 = toyDetailViewModel2.c;
            String str3 = toyDetailViewModel2.a;
            boolean zChangedInstance12 = composerStartRestartGroup.changedInstance(toyDetailViewModel2);
            Object objRememberedValue28 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance12 || objRememberedValue28 == Composer.Companion.getEmpty()) {
                objRememberedValue28 = new jwv(toyDetailViewModel2, 7);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue28);
            }
            int i23 = i22 >> 15;
            kntr.base.webview.e eVarB = ToyNavigationGuardKt.b(str2, str3, (Function0) objRememberedValue28, toyShellPrefetch3, composerStartRestartGroup, 4096 | (i23 & 7168), 0);
            ToyShellPrefetch toyShellPrefetch4 = toyShellPrefetch3;
            Object objRememberedValue29 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue29 == companion.getEmpty()) {
                objRememberedValue29 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue29);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue29;
            if (j5 > 0) {
                eVarB.g.setLongValue(j5);
            }
            ToyPageCloseController toyPageCloseControllerB = otz0.b((Function0) composerStartRestartGroup.consume(vvh0.a), composerStartRestartGroup);
            Object objRememberedValue30 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue30 == companion.getEmpty()) {
                objRememberedValue30 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue30);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue30;
            boolean zChangedInstance13 = composerStartRestartGroup.changedInstance(eVarB);
            Object objRememberedValue31 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance13 || objRememberedValue31 == companion.getEmpty()) {
                objRememberedValue31 = new ToyDetailKt$ToyDetail$4$1(eVarB, mutableState10, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue31);
            }
            EffectsKt.LaunchedEffect(eVarB, (Function2) objRememberedValue31, composerStartRestartGroup, 8);
            boolean zChangedInstance14 = composerStartRestartGroup.changedInstance(eVarB);
            Object objRememberedValue32 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance14 || objRememberedValue32 == companion.getEmpty()) {
                snapshotMutationPolicy = null;
                objRememberedValue32 = new ToyDetailKt$ToyDetail$5$1(eVarB, mutableState10, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue32);
            } else {
                snapshotMutationPolicy = null;
            }
            EffectsKt.LaunchedEffect(eVarB, (Function2) objRememberedValue32, composerStartRestartGroup, 8);
            w0x2 w0x2Var = toyDetailViewModel2.f;
            Object objRememberedValue33 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue33 == companion.getEmpty()) {
                objRememberedValue33 = vf9.a(w0x2Var.b, snapshotMutationPolicy, 2, snapshotMutationPolicy, composerStartRestartGroup);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue33;
            Object objRememberedValue34 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue34 == companion.getEmpty()) {
                objRememberedValue34 = SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue34);
            }
            MutableState mutableState12 = (MutableState) objRememberedValue34;
            boolean zC = c(mutableState11);
            kntr.app.toy.core.b bVar3 = (kntr.app.toy.core.b) stateCollectAsState.getValue();
            kntr.app.toy.core.b.a aVar5 = bVar3 instanceof kntr.app.toy.core.b.a ? (kntr.app.toy.core.b.a) bVar3 : null;
            boolean z9 = aVar5 == null || aVar5.o;
            int i24 = (i22 >> 6) & 126;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1619317039, i24, -1, "kntr.app.toy.ui.detail.rememberToyDetailLayout (ToyDetailLayout.kt:76)");
            }
            final boolean zAreEqual = Intrinsics.areEqual(str, "landscape");
            boolean avoidsDisplayCutout = toyFoldPosture.getAvoidsDisplayCutout();
            boolean zC2 = m9k0.c(toyFoldPosture);
            WindowInsets.Companion companion2 = WindowInsets.Companion;
            boolean z10 = z9;
            PaddingValues paddingValuesAsPaddingValues = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getDisplayCutout(companion2, composerStartRestartGroup, 6), composerStartRestartGroup, 0);
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1441405802, 0, -1, "kntr.app.toy.ui.detail.rememberStableTopInset (ToyDetailLayout.kt:143)");
            }
            float f2 = ComparisonsKt.maxOf(Dp.box-impl(t1p1.a(companion2, composerStartRestartGroup, 6, composerStartRestartGroup, 0)), Dp.box-impl(WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getDisplayCutout(companion2, composerStartRestartGroup, 6), composerStartRestartGroup, 0).calculateTopPadding-D9Ej5fM())).unbox-impl();
            boolean zChanged9 = composerStartRestartGroup.changed(zAreEqual);
            Object objRememberedValue35 = composerStartRestartGroup.rememberedValue();
            if (zChanged9 || objRememberedValue35 == companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Dp.box-impl(f2), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue35 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState13 = (MutableState) objRememberedValue35;
            Boolean boolValueOf = Boolean.valueOf(zAreEqual);
            Dp dp = Dp.box-impl(f2);
            boolean zChanged10 = composerStartRestartGroup.changed(f2) | composerStartRestartGroup.changed(mutableState13);
            Object objRememberedValue36 = composerStartRestartGroup.rememberedValue();
            if (zChanged10 || objRememberedValue36 == companion.getEmpty()) {
                objRememberedValue36 = new ToyDetailLayoutKt$rememberStableTopInset$1$1(f2, mutableState13, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue36);
            }
            EffectsKt.LaunchedEffect(boolValueOf, dp, (Function2) objRememberedValue36, composerStartRestartGroup, 0);
            float f3 = (zAreEqual || !avoidsDisplayCutout) ? Dp.constructor-impl(0.0f) : ((Dp) mutableState13.getValue()).unbox-impl();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            boolean z11 = z10 || zC || zAreEqual;
            float fA = sva0.a(f3, vuw2.b, 0.0f);
            kntr.base.jsb.api.toy.a aVar6 = new kntr.base.jsb.api.toy.a(z11 ? MathKt.roundToInt(fA) : 0, avoidsDisplayCutout ? MathKt.roundToInt(paddingValuesAsPaddingValues.calculateRightPadding-u2uoSUM(layoutDirection)) : 0, avoidsDisplayCutout ? MathKt.roundToInt(paddingValuesAsPaddingValues.calculateBottomPadding-D9Ej5fM()) : 0, avoidsDisplayCutout ? MathKt.roundToInt(paddingValuesAsPaddingValues.calculateLeftPadding-u2uoSUM(layoutDirection)) : 0);
            boolean z12 = toyFoldPosture.getHidesStatusBar() || zC || zAreEqual;
            boolean z13 = zC || zAreEqual;
            String str4 = (KDevice.INSTANCE.getFormFactor() == DeviceFormFactor.Pad || toyFoldPosture.isUnfolded()) ? "tablet" : "phone";
            float f4 = f3;
            final gww2 gww2Var = new gww2(zAreEqual, avoidsDisplayCutout, zC2, f4, fA, z11, aVar6, z12, z13, str4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Object objRememberedValue37 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue37 == companion.getEmpty()) {
                objRememberedValue37 = StateFlowKt.MutableStateFlow((Object) null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue37);
            }
            MutableStateFlow mutableStateFlow2 = (MutableStateFlow) objRememberedValue37;
            State stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(function2, composerStartRestartGroup, i23 & 14);
            Boolean boolValueOf2 = Boolean.valueOf(z12);
            Boolean boolValueOf3 = Boolean.valueOf(z13);
            boolean zChanged11 = composerStartRestartGroup.changed(stateRememberUpdatedState3) | composerStartRestartGroup.changed(gww2Var);
            Object objRememberedValue38 = composerStartRestartGroup.rememberedValue();
            if (zChanged11 || objRememberedValue38 == companion.getEmpty()) {
                objRememberedValue38 = new ToyDetailKt$ToyDetail$6$1(gww2Var, stateRememberUpdatedState3, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue38);
            }
            EffectsKt.LaunchedEffect(boolValueOf2, boolValueOf3, (Function2) objRememberedValue38, composerStartRestartGroup, 0);
            kntr.base.jsb.api.toy.b bVar4 = (kntr.base.jsb.api.toy.b) mutableState12.getValue();
            Boolean bool = (Boolean) mutableState11.getValue();
            bool.getClass();
            Object[] objArr = {bVar4, str, bool, aVar6, str4};
            boolean zChangedInstance15 = composerStartRestartGroup.changedInstance(mutableStateFlow2) | ((i22 & 896) == 256) | composerStartRestartGroup.changed(gww2Var);
            Object objRememberedValue39 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance15 || objRememberedValue39 == companion.getEmpty()) {
                composer3 = composerStartRestartGroup;
                mutableStateFlow = mutableStateFlow2;
                i5 = 0;
                ToyDetailKt$ToyDetail$7$1 toyDetailKt$ToyDetail$7$1 = new ToyDetailKt$ToyDetail$7$1(mutableState12, mutableStateFlow, str, gww2Var, mutableState11, null);
                mutableState = mutableState11;
                mutableState2 = mutableState12;
                composer3.updateRememberedValue(toyDetailKt$ToyDetail$7$1);
                objRememberedValue39 = toyDetailKt$ToyDetail$7$1;
            } else {
                composer3 = composerStartRestartGroup;
                i5 = 0;
                mutableState2 = mutableState12;
                mutableState = mutableState11;
                mutableStateFlow = mutableStateFlow2;
            }
            EffectsKt.LaunchedEffect(objArr, (Function2) objRememberedValue39, composer3, i5);
            State stateRememberUpdatedState4 = SnapshotStateKt.rememberUpdatedState(function1, composer3, (i22 >> 18) & 14);
            State stateRememberUpdatedState5 = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(zC2), composer3, i5);
            Object objRememberedValue40 = composer3.rememberedValue();
            if (objRememberedValue40 == companion.getEmpty()) {
                objRememberedValue40 = new m3x2();
                composer3.updateRememberedValue(objRememberedValue40);
            }
            m3x2 m3x2Var2 = (m3x2) objRememberedValue40;
            Object objRememberedValue41 = composer3.rememberedValue();
            if (objRememberedValue41 == companion.getEmpty()) {
                snapshotMutationPolicy2 = null;
                i6 = 2;
                objRememberedValue41 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composer3.updateRememberedValue(objRememberedValue41);
            } else {
                snapshotMutationPolicy2 = null;
                i6 = 2;
            }
            final State state2 = (MutableState) objRememberedValue41;
            Object objRememberedValue42 = composer3.rememberedValue();
            if (objRememberedValue42 == companion.getEmpty()) {
                objRememberedValue42 = SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy2, snapshotMutationPolicy2, i6, snapshotMutationPolicy2);
                composer3.updateRememberedValue(objRememberedValue42);
            }
            final MutableState mutableState14 = (MutableState) objRememberedValue42;
            Object objRememberedValue43 = composer3.rememberedValue();
            if (objRememberedValue43 == companion.getEmpty()) {
                objRememberedValue43 = new gym2(1, state2, mutableState14);
                composer3.updateRememberedValue(objRememberedValue43);
            }
            final Function0 function11 = (Function0) objRememberedValue43;
            boolean zChangedInstance16 = composer3.changedInstance(m3x2Var2);
            Object objRememberedValue44 = composer3.rememberedValue();
            if (zChangedInstance16 || objRememberedValue44 == companion.getEmpty()) {
                objRememberedValue44 = new uhp(m3x2Var2, 4);
                composer3.updateRememberedValue(objRememberedValue44);
            }
            EffectsKt.DisposableEffect(m3x2Var2, (Function1) objRememberedValue44, composer3, 8);
            boolean z14 = ((kntr.app.toy.core.b) stateCollectAsState.getValue()) instanceof kntr.app.toy.core.b.a;
            kntr.app.toy.core.b bVar5 = (kntr.app.toy.core.b) stateCollectAsState.getValue();
            kntr.app.toy.core.b.a aVar7 = bVar5 instanceof kntr.app.toy.core.b.a ? (kntr.app.toy.core.b.a) bVar5 : null;
            x0x2 x0x2VarB = aVar7 != null ? aVar7.b() : null;
            boolean zChanged12 = composer3.changed(z14) | composer3.changedInstance(aVar7) | composer3.changedInstance(toyDetailViewModel2);
            Object objRememberedValue45 = composer3.rememberedValue();
            if (zChanged12) {
                m3x2Var = m3x2Var2;
            } else {
                m3x2Var = m3x2Var2;
                if (objRememberedValue45 != companion.getEmpty()) {
                    obj = objRememberedValue45;
                    mutableState3 = mutableState14;
                    state = state2;
                    f = 0.0f;
                    aVar = aVar7;
                    z = z14;
                    i7 = 0;
                }
                function6 = (Function2) obj;
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function6, composer3, i7);
                zChanged = composer3.changed(toyDetailViewModel2);
                Object objRememberedValue46 = composer3.rememberedValue();
                if (!zChanged || objRememberedValue46 == companion.getEmpty()) {
                    function7 = function6;
                    toyPageCloseController = toyPageCloseControllerB;
                    dVar = new d(mutableStateFlow, toyPageCloseController, toyDetailViewModel2, stateRememberUpdatedState, m3x2Var, stateRememberUpdatedState5, stateRememberUpdatedState4, mutableState);
                    composer3.updateRememberedValue(dVar);
                } else {
                    function7 = function6;
                    dVar = objRememberedValue46;
                    toyPageCloseController = toyPageCloseControllerB;
                }
                dVar2 = (d) dVar;
                zChanged2 = composer3.changed(dVar2);
                objRememberedValue = composer3.rememberedValue();
                if (zChanged2 || objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = new a(dVar2);
                    composer3.updateRememberedValue(objRememberedValue);
                }
                a aVar8 = (a) objRememberedValue;
                objRememberedValue2 = composer3.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                    i8 = 2;
                    snapshotMutationPolicy3 = null;
                    objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composer3.updateRememberedValue(objRememberedValue2);
                } else {
                    i8 = 2;
                    snapshotMutationPolicy3 = null;
                }
                mutableState4 = (MutableState) objRememberedValue2;
                objRememberedValue3 = composer3.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, snapshotMutationPolicy3, i8, snapshotMutationPolicy3);
                    composer3.updateRememberedValue(objRememberedValue3);
                }
                mutableState5 = (MutableState) objRememberedValue3;
                objRememberedValue4 = composer3.rememberedValue();
                if (objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = TimeSource.Monotonic.ValueTimeMark.box-impl(TimeSource.Monotonic.INSTANCE.markNow-z9LOYto());
                    composer3.updateRememberedValue(objRememberedValue4);
                }
                j4 = ((TimeSource.Monotonic.ValueTimeMark) objRememberedValue4).unbox-impl();
                zChangedInstance = composer3.changedInstance(toyPageCloseController);
                objRememberedValue5 = composer3.rememberedValue();
                if (zChangedInstance || objRememberedValue5 == companion.getEmpty()) {
                    final ToyPageCloseController toyPageCloseController4 = toyPageCloseController;
                    objRememberedValue5 = new Function0() { // from class: wvw2
                        public final Object invoke() {
                            yzy0.Companion.getClass();
                            long jG = new yzy0(Clock.systemUTC().instant()).g();
                            www2 www2Var = (www2) lvw2.f.getValue();
                            Lazy lazy = axw2.a;
                            SharedPreferences sharedPreferences = (SharedPreferences) lazy.getValue();
                            Class cls = Long.TYPE;
                            if (zww2.c(www2Var, ((Number) sharedPreferences.a.a(0L, "last_shown_at_ms", Reflection.getOrCreateKotlinClass(cls))).longValue(), jG, Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j4)))) {
                                ((SharedPreferences) lazy.getValue()).g(Long.valueOf(jG), "last_shown_at_ms", Reflection.getOrCreateKotlinClass(cls));
                                mutableState5.setValue(Boolean.FALSE);
                                mutableState4.setValue(Boolean.TRUE);
                            } else {
                                toyPageCloseController4.a();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue5);
                }
                function0 = (Function0) objRememberedValue5;
                Unit unit = Unit.INSTANCE;
                objRememberedValue6 = composer3.rememberedValue();
                toyPageCloseController2 = toyPageCloseController;
                if (objRememberedValue6 == companion.getEmpty()) {
                    objRememberedValue6 = new ToyDetailKt$ToyDetail$9$1(j4, mutableState5, null);
                    composer3.updateRememberedValue(objRememberedValue6);
                }
                EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue6, composer3, 6);
                if (!((Boolean) mutableState5.getValue()).booleanValue() || ((Boolean) mutableState4.getValue()).booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function10, composer3, (i22 >> 21) & 14);
                Boolean boolValueOf4 = Boolean.valueOf(z2);
                zChanged3 = composer3.changed(stateRememberUpdatedState2) | composer3.changed(z2);
                objRememberedValue7 = composer3.rememberedValue();
                if (zChanged3 || objRememberedValue7 == companion.getEmpty()) {
                    objRememberedValue7 = new ToyDetailKt$ToyDetail$10$1(z2, stateRememberUpdatedState2, null);
                    composer3.updateRememberedValue(objRememberedValue7);
                }
                EffectsKt.LaunchedEffect(boolValueOf4, (Function2) objRememberedValue7, composer3, 0);
                a(eVarB, function0, composer3, 8);
                zChanged4 = composer3.changed(function7);
                objRememberedValue8 = composer3.rememberedValue();
                if (zChanged4 || objRememberedValue8 == companion.getEmpty()) {
                    objRememberedValue8 = new iqi(function7, 4);
                    composer3.updateRememberedValue(objRememberedValue8);
                }
                Function0 function12 = (Function0) objRememberedValue8;
                Function2 function13 = function7;
                composer4 = composer3;
                z3 = z;
                mutableState6 = mutableState2;
                final State stateCollectAsState2 = SnapshotStateKt.collectAsState(toyDetailViewModel2.j, (CoroutineContext) null, (SnapshotMutationPolicy) null, composer4, 0, 3);
                bVar = (kntr.app.toy.core.b) stateCollectAsState.getValue();
                if (bVar instanceof kntr.app.toy.core.b.a) {
                    aVar2 = (kntr.app.toy.core.b.a) bVar;
                } else {
                    aVar2 = null;
                }
                if (aVar2 != null) {
                    toyBarTheme = aVar2.n;
                } else {
                    toyBarTheme = null;
                }
                if (toyBarTheme == null) {
                    i9 = -1;
                } else {
                    i9 = luw2.a.a[toyBarTheme.ordinal()];
                }
                if (i9 == -1) {
                    themeStrategy = ThemeStrategy.ForceNight;
                } else if (i9 != 1) {
                    if (i9 != 2) {
                        ThrowNoWhenBranchMatchedExceptionKt.throwNoWhenBranchMatchedException(toyBarTheme);
                        equ0.a();
                        return;
                    }
                    themeStrategy = ThemeStrategy.ForceNight;
                } else {
                    themeStrategy = ThemeStrategy.ForceDay;
                }
                objRememberedValue9 = composer4.rememberedValue();
                if (objRememberedValue9 == companion.getEmpty()) {
                    snapshotMutationPolicy4 = null;
                    i10 = 2;
                    objRememberedValue9 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composer4.updateRememberedValue(objRememberedValue9);
                } else {
                    snapshotMutationPolicy4 = null;
                    i10 = 2;
                }
                mutableState7 = (MutableState) objRememberedValue9;
                objRememberedValue10 = composer4.rememberedValue();
                if (objRememberedValue10 == companion.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy4, snapshotMutationPolicy4, i10, snapshotMutationPolicy4);
                    composer4.updateRememberedValue(objRememberedValue10);
                }
                mutableState8 = (MutableState) objRememberedValue10;
                zChanged5 = composer4.changed(z3);
                objRememberedValue11 = composer4.rememberedValue();
                if (zChanged5 || objRememberedValue11 == companion.getEmpty()) {
                    objRememberedValue11 = new Function2() { // from class: xvw2
                        public final Object invoke(Object obj2, Object obj3) {
                            ToyPanelTab toyPanelTab2 = (ToyPanelTab) obj2;
                            String str5 = (String) obj3;
                            if (z3) {
                                mutableState8.setValue(str5);
                                mutableState7.setValue(toyPanelTab2);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue11);
                }
                function8 = (Function2) objRememberedValue11;
                String str5 = toyDetailViewModel2.e;
                zChangedInstance2 = composer4.changedInstance(toyDetailViewModel2);
                objRememberedValue12 = composer4.rememberedValue();
                i11 = 5;
                if (zChangedInstance2 || objRememberedValue12 == companion.getEmpty()) {
                    objRememberedValue12 = new Function1() { // from class: k12
                        public final Object invoke(Object obj2) {
                            int i25 = i11;
                            Object obj3 = toyDetailViewModel2;
                            switch (i25) {
                                case FacialError.CODE_SUCCESS /* 0 */:
                                    return new AdCommentDialogContentKt.a((f.b) obj3);
                                case 1:
                                    FocusManager.clearFocus$default((FocusManager) obj3, false, 1, (Object) null);
                                    return Unit.INSTANCE;
                                case 2:
                                    c0g1 c0g1Var = (c0g1) obj3;
                                    BiliLiveGuardAchievement biliLiveGuardAchievement = (BiliLiveGuardAchievement) obj2;
                                    if (biliLiveGuardAchievement == null) {
                                        return Unit.INSTANCE;
                                    }
                                    c0g1Var.s.setValue(biliLiveGuardAchievement);
                                    return Unit.INSTANCE;
                                case 3:
                                    Animatable animatable = (Animatable) obj3;
                                    GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj2;
                                    graphicsLayerScope.setScaleY(((Number) cj70.a((Number) animatable.getValue(), graphicsLayerScope, animatable)).floatValue());
                                    graphicsLayerScope.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                case 4:
                                    MoodDailySignTransmitActivity moodDailySignTransmitActivity = (MoodDailySignTransmitActivity) obj3;
                                    moodDailySignTransmitActivity.d1 = true;
                                    moodDailySignTransmitActivity.e1 = (String) obj2;
                                    return Boolean.valueOf(!moodDailySignTransmitActivity.f1);
                                default:
                                    int iLongValue = (int) ((Long) obj2).longValue();
                                    MutableStateFlow<b> mutableStateFlow3 = ((ToyDetailViewModel) obj3).g;
                                    Object value2 = mutableStateFlow3.getValue();
                                    b.a aVar9 = value2 instanceof b.a ? (b.a) value2 : null;
                                    if (aVar9 != null) {
                                        mutableStateFlow3.setValue(b.a.a(aVar9, dfc0.a(aVar9.s, 0, iLongValue, 0, 13), false, false, 16252927));
                                    }
                                    return Unit.INSTANCE;
                            }
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue12);
                }
                aVar3 = aVar;
                SectionViewModel sectionViewModelA = kntr.app.toy.ui.panel.d.a(aVar3, str5, (Function1) objRememberedValue12, composer4);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifier);
                ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
                constructor = companion3.getConstructor();
                if (composer4.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor);
                } else {
                    composer4.useNode();
                }
                Composer composer6 = Updater.constructor-impl(composer4);
                bf50.a(companion3, composer6, measurePolicyMaybeCachedBoxMeasurePolicy, composer6, currentCompositionLocalMap);
                Updater.set-impl(composer6, modifierMaterializeModifier, bh9.a(companion3, composer6, Integer.valueOf(iHashCode), composer6));
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                if (x0x2VarB == null) {
                    i12 = 0;
                    x0x2Var = new x0x2(i12);
                } else {
                    i12 = 0;
                    x0x2Var = x0x2VarB;
                }
                boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                boolean zBooleanValue2 = ((Boolean) stateCollectAsState2.getValue()).booleanValue();
                int intValue = mutableIntState.getIntValue();
                if (toyShellPrefetch4 != null) {
                    z4 = 1;
                } else {
                    z4 = i12;
                }
                if (z11) {
                    fA = Dp.constructor-impl(f);
                }
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, f, 1, (Object) null);
                zChangedInstance3 = composer4.changedInstance(toyDetailViewModel2);
                objRememberedValue13 = composer4.rememberedValue();
                if (zChangedInstance3 || objRememberedValue13 == companion.getEmpty()) {
                    objRememberedValue13 = new yab0(toyDetailViewModel2, 1);
                    composer4.updateRememberedValue(objRememberedValue13);
                }
                Function0 function14 = (Function0) objRememberedValue13;
                zChangedInstance4 = composer4.changedInstance(toyDetailViewModel2);
                objRememberedValue14 = composer4.rememberedValue();
                if (zChangedInstance4 || objRememberedValue14 == companion.getEmpty()) {
                    objRememberedValue14 = new gu4(toyDetailViewModel2, 4);
                    composer4.updateRememberedValue(objRememberedValue14);
                }
                Function0 function15 = (Function0) objRememberedValue14;
                objRememberedValue15 = composer4.rememberedValue();
                if (objRememberedValue15 == companion.getEmpty()) {
                    objRememberedValue15 = new x22(mutableState6, 5);
                    composer4.updateRememberedValue(objRememberedValue15);
                }
                Function1 function16 = (Function1) objRememberedValue15;
                zChangedInstance5 = composer4.changedInstance(aVar3) | composer4.changed(function8);
                objRememberedValue16 = composer4.rememberedValue();
                if (zChangedInstance5 || objRememberedValue16 == companion.getEmpty()) {
                    objRememberedValue16 = new Function0() { // from class: dww2
                        public final Object invoke() {
                            b.a aVar9 = aVar3;
                            if (aVar9 != null) {
                                IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy-detail.bottom.profile.click", jl9.a(aVar9.a, "toy_id"), (IPlatformNeuron.PageType) null, 8, (Object) null);
                                function8.invoke(ToyPanelTab.Intro, "toy.toy-detail.bottom.profile");
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue16);
                }
                Function0 function17 = (Function0) objRememberedValue16;
                zChangedInstance6 = composer4.changedInstance(aVar3) | composer4.changedInstance(toyDetailViewModel2) | composer4.changed(function8);
                objRememberedValue17 = composer4.rememberedValue();
                if (zChangedInstance6 || objRememberedValue17 == companion.getEmpty()) {
                    objRememberedValue17 = new Function0() { // from class: eww2
                        public final Object invoke() {
                            b.a aVar9 = aVar3;
                            if (aVar9 != null) {
                                String strValueOf = String.valueOf(aVar9.a);
                                ToyMainAction toyMainAction = ToyMainAction.Comment;
                                ToyDetailViewModel toyDetailViewModel3 = toyDetailViewModel2;
                                String str6 = toyDetailViewModel3.d;
                                String str7 = toyDetailViewModel3.e;
                                Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                                mapCreateMapBuilder.put("toy_id", strValueOf);
                                mapCreateMapBuilder.put("action_type", toyMainAction.getValue());
                                if (str6 == null) {
                                    str6 = "";
                                }
                                mapCreateMapBuilder.put("from_spmid", str6);
                                if (str7 == null) {
                                    str7 = "";
                                }
                                mapCreateMapBuilder.put("track_id", str7);
                                Unit unit2 = Unit.INSTANCE;
                                IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy_detail.main_action.interaction.click", MapsKt.build(mapCreateMapBuilder), (IPlatformNeuron.PageType) null, 8, (Object) null);
                            }
                            function8.invoke(ToyPanelTab.Comment, "toy.toy_detail.main_action.interaction");
                            return Unit.INSTANCE;
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue17);
                }
                ThemeStrategy themeStrategy2 = themeStrategy;
                d(oww2Var, eVarB, aVar8, aVar3, x0x2Var, function14, function15, zBooleanValue, function16, modifierFillMaxSize$default, fA, zBooleanValue2, themeStrategy2, function17, (Function0) objRememberedValue17, intValue, z4, composer4, (i22 & 14) | 905969728, 0, 0);
                bVar2 = (kntr.app.toy.core.b) stateCollectAsState.getValue();
                if (bVar2 instanceof kntr.app.toy.core.b.d) {
                    dVar3 = (kntr.app.toy.core.b.d) bVar2;
                } else {
                    dVar3 = null;
                }
                String str6 = toyDetailViewModel.d;
                boolean z15 = !((Boolean) mutableState.getValue()).booleanValue();
                boolean z16 = !((Boolean) mutableState.getValue()).booleanValue();
                boolean z17 = !z11;
                zChanged6 = composer4.changed(function8);
                objRememberedValue18 = composer4.rememberedValue();
                if (zChanged6 || objRememberedValue18 == companion.getEmpty()) {
                    objRememberedValue18 = new bmz0(function8, 4);
                    composer4.updateRememberedValue(objRememberedValue18);
                }
                Function0 function18 = (Function0) objRememberedValue18;
                zChangedInstance7 = composer4.changedInstance(aVar3) | composer4.changed(function0);
                objRememberedValue19 = composer4.rememberedValue();
                if (zChangedInstance7 || objRememberedValue19 == companion.getEmpty()) {
                    objRememberedValue19 = new zir1(1, aVar3, function0);
                    composer4.updateRememberedValue(objRememberedValue19);
                }
                Function0 function19 = (Function0) objRememberedValue19;
                zChangedInstance8 = composer4.changedInstance(aVar3);
                objRememberedValue20 = composer4.rememberedValue();
                if (zChangedInstance8 || objRememberedValue20 == companion.getEmpty()) {
                    objRememberedValue20 = new i6k0(aVar3, 5);
                    composer4.updateRememberedValue(objRememberedValue20);
                }
                kntr.app.toy.ui.detail.b.g(aVar3, dVar3, themeStrategy2, function18, function12, function19, null, (Function0) objRememberedValue20, str6, z15, z16, z17, f4, avoidsDisplayCutout, composer4, 0, 0);
                composer4.endNode();
                toyFunctionSheetOrigin = (ToyFunctionSheetOrigin) state.getValue();
                toyPanelTab = (ToyPanelTab) mutableState7.getValue();
                if (aVar3 != null) {
                    lValueOf = Long.valueOf(aVar3.a);
                } else {
                    lValueOf = null;
                }
                zChanged7 = composer4.changed(lValueOf);
                objRememberedValue21 = composer4.rememberedValue();
                if (zChanged7 || objRememberedValue21 == companion.getEmpty()) {
                    value = toyDetailViewModel.g.getValue();
                    if (value instanceof kntr.app.toy.core.b.a) {
                        aVar4 = (kntr.app.toy.core.b.a) value;
                    } else {
                        aVar4 = null;
                    }
                    if (aVar4 == null) {
                        toyPanelViewModel2 = null;
                    } else {
                        toyPanelViewModel = toyDetailViewModel.k;
                        if (toyPanelViewModel == null) {
                            toyPanelViewModel = new ToyPanelViewModel(aVar4.a, aVar4.h);
                            toyDetailViewModel.k = toyPanelViewModel;
                        }
                        toyPanelViewModel2 = toyPanelViewModel;
                    }
                    composer4.updateRememberedValue(toyPanelViewModel2);
                    objRememberedValue21 = toyPanelViewModel2;
                }
                ToyPanelViewModel toyPanelViewModel3 = (ToyPanelViewModel) objRememberedValue21;
                if (toyPanelTab != null || aVar3 == null || toyPanelViewModel3 == null) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (toyFunctionSheetOrigin == ToyFunctionSheetOrigin.InfoPanel || zAreEqual || !z5) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (toyFunctionSheetOrigin == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = toyFunctionSheetOrigin.ordinal();
                }
                zChanged8 = composer4.changed(iOrdinal) | composer4.changed(zAreEqual);
                objRememberedValue22 = composer4.rememberedValue();
                if (zChanged8 || objRememberedValue22 == companion.getEmpty()) {
                    objRememberedValue22 = new g2x2();
                    composer4.updateRememberedValue(objRememberedValue22);
                }
                final g2x2 g2x2Var = (g2x2) objRememberedValue22;
                final x0x2 x0x2Var3 = x0x2VarB;
                final MutableState mutableState15 = mutableState3;
                final MutableState mutableState16 = mutableState;
                Function2 function20 = new Function2() { // from class: fww2
                    public final Object invoke(Object obj2, Object obj3) {
                        final b.a aVar9;
                        Composer composer7 = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        int i25 = 0;
                        if (composer7.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1428682355, iIntValue, -1, "kntr.app.toy.ui.detail.ToyDetail.<anonymous> (ToyDetail.kt:428)");
                            }
                            ToyFunctionSheetOrigin toyFunctionSheetOrigin2 = toyFunctionSheetOrigin;
                            if (toyFunctionSheetOrigin2 == null || (aVar9 = aVar3) == null) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                return Unit.INSTANCE;
                            }
                            c4x2 c4x2Var = (c4x2) mutableState15.getValue();
                            boolean zChanged13 = composer7.changed(aVar9.a) | composer7.changed(c4x2Var);
                            Object objRememberedValue47 = composer7.rememberedValue();
                            final ToyDetailViewModel toyDetailViewModel3 = toyDetailViewModel;
                            if (zChanged13 || objRememberedValue47 == Composer.Companion.getEmpty()) {
                                objRememberedValue47 = ToyShareKt.e(ToyShareType.Link, toyDetailViewModel3, false, c4x2Var);
                                composer7.updateRememberedValue(objRememberedValue47);
                            }
                            c4x2 c4x2Var2 = (c4x2) objRememberedValue47;
                            x0x2 x0x2Var4 = x0x2Var3;
                            if (x0x2Var4 == null) {
                                x0x2Var4 = new x0x2(i25);
                            }
                            final State state3 = stateCollectAsState2;
                            boolean zBooleanValue3 = ((Boolean) state3.getValue()).booleanValue();
                            boolean shareOnly = toyFunctionSheetOrigin2.getShareOnly();
                            boolean z18 = gww2Var.b;
                            boolean zBooleanValue4 = ((Boolean) mutableState16.getValue()).booleanValue();
                            boolean zChangedInstance17 = composer7.changedInstance(aVar9);
                            final Function2 function21 = function8;
                            boolean zChanged14 = zChangedInstance17 | composer7.changed(function21);
                            Object objRememberedValue48 = composer7.rememberedValue();
                            final Function0 function22 = function11;
                            if (zChanged14 || objRememberedValue48 == Composer.Companion.getEmpty()) {
                                objRememberedValue48 = new Function0() { // from class: bww2
                                    public final Object invoke() {
                                        function22.invoke();
                                        IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy-detail.share-float.profile.click", jl9.a(aVar9.a, "toy_id"), (IPlatformNeuron.PageType) null, 8, (Object) null);
                                        function21.invoke(ToyPanelTab.Intro, "toy.toy-detail.share-float.profile");
                                        return Unit.INSTANCE;
                                    }
                                };
                                composer7.updateRememberedValue(objRememberedValue48);
                            }
                            Function0 function23 = (Function0) objRememberedValue48;
                            boolean zChangedInstance18 = composer7.changedInstance(toyDetailViewModel3) | composer7.changed(state3);
                            Object objRememberedValue49 = composer7.rememberedValue();
                            if (zChangedInstance18 || objRememberedValue49 == Composer.Companion.getEmpty()) {
                                objRememberedValue49 = new Function0() { // from class: cww2
                                    public final Object invoke() {
                                        boolean z19 = !((Boolean) state3.getValue()).booleanValue();
                                        ToyDetailViewModel toyDetailViewModel4 = toyDetailViewModel3;
                                        MutableStateFlow<Boolean> mutableStateFlow3 = toyDetailViewModel4.i;
                                        if (((Boolean) mutableStateFlow3.getValue()).booleanValue() != z19) {
                                            mutableStateFlow3.setValue(Boolean.valueOf(z19));
                                            Lazy lazy = muw2.a;
                                            String str7 = toyDetailViewModel4.a;
                                            if (str7.length() != 0) {
                                                ((SharedPreferences) muw2.a.getValue()).g(Boolean.valueOf(z19), "bottom_bar_collapsed_".concat(str7), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
                                            }
                                        }
                                        function22.invoke();
                                        return Unit.INSTANCE;
                                    }
                                };
                                composer7.updateRememberedValue(objRememberedValue49);
                            }
                            Function0 function24 = (Function0) objRememberedValue49;
                            Object objRememberedValue50 = composer7.rememberedValue();
                            if (objRememberedValue50 == Composer.Companion.getEmpty()) {
                                objRememberedValue50 = new tlz0(2, mutableIntState, function22);
                                composer7.updateRememberedValue(objRememberedValue50);
                            }
                            ToyFunctionSheetHostKt.a(c4x2Var2, aVar9, x0x2Var4, zBooleanValue3, function22, function23, function24, (Function0) objRememberedValue50, shareOnly, g2x2Var, zAreEqual, z6, z18, zBooleanValue4, false, false, composer7, 12607488, 0, 49152);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer7.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                };
                toyDetailViewModel2 = toyDetailViewModel;
                z7 = z6;
                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1428682355, true, function20, composer4, 54);
                if (toyPanelTab != null || aVar3 == null || toyPanelViewModel3 == null) {
                    composer5 = composer4;
                    i13 = 5;
                    i14 = 6;
                    composer5.startReplaceGroup(1074553638);
                    composer5.endReplaceGroup();
                } else {
                    composer4.startReplaceGroup(1073578037);
                    if (x0x2Var3 == null) {
                        z8 = false;
                        x0x2Var2 = new x0x2(0 == true ? 1 : 0);
                    } else {
                        z8 = false;
                        x0x2Var2 = x0x2Var3;
                    }
                    String str7 = lvw2.a().h;
                    String str8 = (String) mutableState8.getValue();
                    String str9 = toyDetailViewModel2.e;
                    if (z7) {
                        function9 = function2RememberComposableLambda;
                    } else {
                        Function2 function2ComposableLambdaInstance = fd00.b;
                        if (function2ComposableLambdaInstance == null) {
                            function2ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-842786571, z8, new op20());
                            fd00.b = function2ComposableLambdaInstance;
                        }
                        function9 = function2ComposableLambdaInstance;
                    }
                    Object objRememberedValue47 = composer4.rememberedValue();
                    if (objRememberedValue47 == companion.getEmpty()) {
                        i15 = 5;
                        objRememberedValue47 = new fwv(mutableState7, 5);
                        composer4.updateRememberedValue(objRememberedValue47);
                    } else {
                        i15 = 5;
                    }
                    Function0 function21 = (Function0) objRememberedValue47;
                    boolean zChangedInstance17 = composer4.changedInstance(toyDetailViewModel2);
                    Object objRememberedValue48 = composer4.rememberedValue();
                    if (zChangedInstance17 || objRememberedValue48 == companion.getEmpty()) {
                        objRememberedValue48 = new b4m(toyDetailViewModel2, i15);
                        composer4.updateRememberedValue(objRememberedValue48);
                    }
                    Function0 function22 = (Function0) objRememberedValue48;
                    boolean zChangedInstance18 = composer4.changedInstance(toyDetailViewModel2);
                    Object objRememberedValue49 = composer4.rememberedValue();
                    if (zChangedInstance18 || objRememberedValue49 == companion.getEmpty()) {
                        objRememberedValue49 = new gwv(toyDetailViewModel2, i15);
                        composer4.updateRememberedValue(objRememberedValue49);
                    }
                    Function0 function23 = (Function0) objRememberedValue49;
                    boolean zChanged13 = composer4.changed(function13);
                    Object objRememberedValue50 = composer4.rememberedValue();
                    if (zChanged13 || objRememberedValue50 == companion.getEmpty()) {
                        i16 = 6;
                        objRememberedValue50 = new o12(function13, 6);
                        composer4.updateRememberedValue(objRememberedValue50);
                    } else {
                        i16 = 6;
                    }
                    i13 = i15;
                    i14 = i16;
                    k.d(aVar3, toyPanelViewModel3, sectionViewModelA, toyPanelTab, x0x2Var2, function21, function22, function23, (Function0) objRememberedValue50, str7, str8, str9, avoidsDisplayCutout, zAreEqual, function9, composer4, 197120, 0);
                    composer5 = composer4;
                    composer5.endReplaceGroup();
                }
                if (z7) {
                    composer5.startReplaceGroup(1074667718);
                    composer5.endReplaceGroup();
                } else {
                    i9b0.b(composer5, 1074637927, i14, function2RememberComposableLambda, composer5);
                }
                if (((Boolean) mutableState4.getValue()).booleanValue()) {
                    composer5.startReplaceGroup(1074754549);
                    router = (Router) composer5.consume(RouterKt.getLocalRouter());
                    www2 www2Var = (www2) lvw2.f.getValue();
                    objRememberedValue24 = composer5.rememberedValue();
                    if (objRememberedValue24 == companion.getEmpty()) {
                        mutableState9 = mutableState4;
                        objRememberedValue24 = new pt4(mutableState9, i13);
                        composer5.updateRememberedValue(objRememberedValue24);
                    } else {
                        mutableState9 = mutableState4;
                    }
                    Function0 function24 = (Function0) objRememberedValue24;
                    toyPageCloseController3 = toyPageCloseController2;
                    zChangedInstance10 = composer5.changedInstance(toyPageCloseController3);
                    objRememberedValue25 = composer5.rememberedValue();
                    if (zChangedInstance10 || objRememberedValue25 == companion.getEmpty()) {
                        objRememberedValue25 = new rt40(2, toyPageCloseController3, mutableState9);
                        composer5.updateRememberedValue(objRememberedValue25);
                    }
                    Function0 function25 = (Function0) objRememberedValue25;
                    zChangedInstance11 = composer5.changedInstance(router);
                    objRememberedValue26 = composer5.rememberedValue();
                    if (zChangedInstance11 || objRememberedValue26 == companion.getEmpty()) {
                        objRememberedValue26 = new gpm1(3, router, mutableState9);
                        composer5.updateRememberedValue(objRememberedValue26);
                    }
                    Function0 function26 = (Function0) objRememberedValue26;
                    www2.b bVar6 = www2.Companion;
                    Composer composer7 = composer5;
                    zww2.b(www2Var, function24, function25, function26, composer7, 48);
                    composer5 = composer7;
                    composer5.endReplaceGroup();
                } else {
                    toyPageCloseController3 = toyPageCloseController2;
                    composer5.startReplaceGroup(1075232166);
                    composer5.endReplaceGroup();
                }
                zChangedInstance9 = composer5.changedInstance(toyPageCloseController3);
                objRememberedValue23 = composer5.rememberedValue();
                if (zChangedInstance9 || objRememberedValue23 == companion.getEmpty()) {
                    objRememberedValue23 = new rt4(toyPageCloseController3, i14);
                    composer5.updateRememberedValue(objRememberedValue23);
                }
                EffectsKt.DisposableEffect(toyPageCloseController3, (Function1) objRememberedValue23, composer5, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2 = composer5;
                function4 = function10;
                toyShellPrefetch2 = toyShellPrefetch4;
                j3 = j5;
            }
            aVar = aVar7;
            z = z14;
            f = 0.0f;
            i7 = 0;
            obj = new Function2() { // from class: vvw2
                public final Object invoke(Object obj2, Object obj3) {
                    ToyFunctionSheetOrigin toyFunctionSheetOrigin2 = (ToyFunctionSheetOrigin) obj2;
                    c4x2 c4x2Var = (c4x2) obj3;
                    if (z) {
                        b.a aVar9 = aVar;
                        if (aVar9 != null) {
                            String strValueOf = String.valueOf(aVar9.a);
                            ToyMainAction toyMainAction = ToyMainAction.Share;
                            ToyDetailViewModel toyDetailViewModel3 = toyDetailViewModel2;
                            String str10 = toyDetailViewModel3.d;
                            String str11 = toyDetailViewModel3.e;
                            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                            mapCreateMapBuilder.put("toy_id", strValueOf);
                            mapCreateMapBuilder.put("action_type", toyMainAction.getValue());
                            if (str10 == null) {
                                str10 = "";
                            }
                            mapCreateMapBuilder.put("from_spmid", str10);
                            if (str11 == null) {
                                str11 = "";
                            }
                            mapCreateMapBuilder.put("track_id", str11);
                            Unit unit2 = Unit.INSTANCE;
                            IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy_detail.main_action.interaction.click", MapsKt.build(mapCreateMapBuilder), (IPlatformNeuron.PageType) null, 8, (Object) null);
                        }
                        mutableState14.setValue(c4x2Var);
                        state2.setValue(toyFunctionSheetOrigin2);
                    }
                    return Unit.INSTANCE;
                }
            };
            mutableState3 = mutableState14;
            state = state2;
            composer3.updateRememberedValue(obj);
            function6 = (Function2) obj;
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function6, composer3, i7);
            zChanged = composer3.changed(toyDetailViewModel2);
            Object objRememberedValue410 = composer3.rememberedValue();
            if (zChanged) {
                function7 = function6;
                toyPageCloseController = toyPageCloseControllerB;
                dVar = new d(mutableStateFlow, toyPageCloseController, toyDetailViewModel2, stateRememberUpdatedState, m3x2Var, stateRememberUpdatedState5, stateRememberUpdatedState4, mutableState);
                composer3.updateRememberedValue(dVar);
            } else {
                function7 = function6;
                toyPageCloseController = toyPageCloseControllerB;
                dVar = new d(mutableStateFlow, toyPageCloseController, toyDetailViewModel2, stateRememberUpdatedState, m3x2Var, stateRememberUpdatedState5, stateRememberUpdatedState4, mutableState);
                composer3.updateRememberedValue(dVar);
            }
            dVar2 = (d) dVar;
            zChanged2 = composer3.changed(dVar2);
            objRememberedValue = composer3.rememberedValue();
            if (zChanged2) {
                objRememberedValue = new a(dVar2);
                composer3.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new a(dVar2);
                composer3.updateRememberedValue(objRememberedValue);
            }
            a aVar9 = (a) objRememberedValue;
            objRememberedValue2 = composer3.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                i8 = 2;
                snapshotMutationPolicy3 = null;
                objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                composer3.updateRememberedValue(objRememberedValue2);
            } else {
                i8 = 2;
                snapshotMutationPolicy3 = null;
            }
            mutableState4 = (MutableState) objRememberedValue2;
            objRememberedValue3 = composer3.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, snapshotMutationPolicy3, i8, snapshotMutationPolicy3);
                composer3.updateRememberedValue(objRememberedValue3);
            }
            mutableState5 = (MutableState) objRememberedValue3;
            objRememberedValue4 = composer3.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = TimeSource.Monotonic.ValueTimeMark.box-impl(TimeSource.Monotonic.INSTANCE.markNow-z9LOYto());
                composer3.updateRememberedValue(objRememberedValue4);
            }
            j4 = ((TimeSource.Monotonic.ValueTimeMark) objRememberedValue4).unbox-impl();
            zChangedInstance = composer3.changedInstance(toyPageCloseController);
            objRememberedValue5 = composer3.rememberedValue();
            if (zChangedInstance) {
                final ToyPageCloseController toyPageCloseController5 = toyPageCloseController;
                objRememberedValue5 = new Function0() { // from class: wvw2
                    public final Object invoke() {
                        yzy0.Companion.getClass();
                        long jG = new yzy0(Clock.systemUTC().instant()).g();
                        www2 www2Var2 = (www2) lvw2.f.getValue();
                        Lazy lazy = axw2.a;
                        SharedPreferences sharedPreferences = (SharedPreferences) lazy.getValue();
                        Class cls = Long.TYPE;
                        if (zww2.c(www2Var2, ((Number) sharedPreferences.a.a(0L, "last_shown_at_ms", Reflection.getOrCreateKotlinClass(cls))).longValue(), jG, Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j4)))) {
                            ((SharedPreferences) lazy.getValue()).g(Long.valueOf(jG), "last_shown_at_ms", Reflection.getOrCreateKotlinClass(cls));
                            mutableState5.setValue(Boolean.FALSE);
                            mutableState4.setValue(Boolean.TRUE);
                        } else {
                            toyPageCloseController5.a();
                        }
                        return Unit.INSTANCE;
                    }
                };
                composer3.updateRememberedValue(objRememberedValue5);
            } else {
                final ToyPageCloseController toyPageCloseController6 = toyPageCloseController;
                objRememberedValue5 = new Function0() { // from class: wvw2
                    public final Object invoke() {
                        yzy0.Companion.getClass();
                        long jG = new yzy0(Clock.systemUTC().instant()).g();
                        www2 www2Var2 = (www2) lvw2.f.getValue();
                        Lazy lazy = axw2.a;
                        SharedPreferences sharedPreferences = (SharedPreferences) lazy.getValue();
                        Class cls = Long.TYPE;
                        if (zww2.c(www2Var2, ((Number) sharedPreferences.a.a(0L, "last_shown_at_ms", Reflection.getOrCreateKotlinClass(cls))).longValue(), jG, Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j4)))) {
                            ((SharedPreferences) lazy.getValue()).g(Long.valueOf(jG), "last_shown_at_ms", Reflection.getOrCreateKotlinClass(cls));
                            mutableState5.setValue(Boolean.FALSE);
                            mutableState4.setValue(Boolean.TRUE);
                        } else {
                            toyPageCloseController6.a();
                        }
                        return Unit.INSTANCE;
                    }
                };
                composer3.updateRememberedValue(objRememberedValue5);
            }
            function0 = (Function0) objRememberedValue5;
            Unit unit2 = Unit.INSTANCE;
            objRememberedValue6 = composer3.rememberedValue();
            toyPageCloseController2 = toyPageCloseController;
            if (objRememberedValue6 == companion.getEmpty()) {
                objRememberedValue6 = new ToyDetailKt$ToyDetail$9$1(j4, mutableState5, null);
                composer3.updateRememberedValue(objRememberedValue6);
            }
            EffectsKt.LaunchedEffect(unit2, (Function2) objRememberedValue6, composer3, 6);
            if (((Boolean) mutableState5.getValue()).booleanValue()) {
                z2 = true;
            } else {
                z2 = true;
            }
            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function10, composer3, (i22 >> 21) & 14);
            Boolean boolValueOf5 = Boolean.valueOf(z2);
            zChanged3 = composer3.changed(stateRememberUpdatedState2) | composer3.changed(z2);
            objRememberedValue7 = composer3.rememberedValue();
            if (zChanged3) {
                objRememberedValue7 = new ToyDetailKt$ToyDetail$10$1(z2, stateRememberUpdatedState2, null);
                composer3.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = new ToyDetailKt$ToyDetail$10$1(z2, stateRememberUpdatedState2, null);
                composer3.updateRememberedValue(objRememberedValue7);
            }
            EffectsKt.LaunchedEffect(boolValueOf5, (Function2) objRememberedValue7, composer3, 0);
            a(eVarB, function0, composer3, 8);
            zChanged4 = composer3.changed(function7);
            objRememberedValue8 = composer3.rememberedValue();
            if (zChanged4) {
                objRememberedValue8 = new iqi(function7, 4);
                composer3.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = new iqi(function7, 4);
                composer3.updateRememberedValue(objRememberedValue8);
            }
            Function0 function110 = (Function0) objRememberedValue8;
            Function2 function111 = function7;
            composer4 = composer3;
            z3 = z;
            mutableState6 = mutableState2;
            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(toyDetailViewModel2.j, (CoroutineContext) null, (SnapshotMutationPolicy) null, composer4, 0, 3);
            bVar = (kntr.app.toy.core.b) stateCollectAsState.getValue();
            if (bVar instanceof kntr.app.toy.core.b.a) {
                aVar2 = (kntr.app.toy.core.b.a) bVar;
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                toyBarTheme = aVar2.n;
            } else {
                toyBarTheme = null;
            }
            if (toyBarTheme == null) {
                i9 = -1;
            } else {
                i9 = luw2.a.a[toyBarTheme.ordinal()];
            }
            if (i9 == -1) {
                themeStrategy = ThemeStrategy.ForceNight;
            } else if (i9 != 1) {
                if (i9 != 2) {
                    ThrowNoWhenBranchMatchedExceptionKt.throwNoWhenBranchMatchedException(toyBarTheme);
                    equ0.a();
                    return;
                }
                themeStrategy = ThemeStrategy.ForceNight;
            } else {
                themeStrategy = ThemeStrategy.ForceDay;
            }
            objRememberedValue9 = composer4.rememberedValue();
            if (objRememberedValue9 == companion.getEmpty()) {
                snapshotMutationPolicy4 = null;
                i10 = 2;
                objRememberedValue9 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composer4.updateRememberedValue(objRememberedValue9);
            } else {
                snapshotMutationPolicy4 = null;
                i10 = 2;
            }
            mutableState7 = (MutableState) objRememberedValue9;
            objRememberedValue10 = composer4.rememberedValue();
            if (objRememberedValue10 == companion.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy4, snapshotMutationPolicy4, i10, snapshotMutationPolicy4);
                composer4.updateRememberedValue(objRememberedValue10);
            }
            mutableState8 = (MutableState) objRememberedValue10;
            zChanged5 = composer4.changed(z3);
            objRememberedValue11 = composer4.rememberedValue();
            if (zChanged5) {
                objRememberedValue11 = new Function2() { // from class: xvw2
                    public final Object invoke(Object obj2, Object obj3) {
                        ToyPanelTab toyPanelTab2 = (ToyPanelTab) obj2;
                        String str10 = (String) obj3;
                        if (z3) {
                            mutableState8.setValue(str10);
                            mutableState7.setValue(toyPanelTab2);
                        }
                        return Unit.INSTANCE;
                    }
                };
                composer4.updateRememberedValue(objRememberedValue11);
            } else {
                objRememberedValue11 = new Function2() { // from class: xvw2
                    public final Object invoke(Object obj2, Object obj3) {
                        ToyPanelTab toyPanelTab2 = (ToyPanelTab) obj2;
                        String str10 = (String) obj3;
                        if (z3) {
                            mutableState8.setValue(str10);
                            mutableState7.setValue(toyPanelTab2);
                        }
                        return Unit.INSTANCE;
                    }
                };
                composer4.updateRememberedValue(objRememberedValue11);
            }
            function8 = (Function2) objRememberedValue11;
            String str10 = toyDetailViewModel2.e;
            zChangedInstance2 = composer4.changedInstance(toyDetailViewModel2);
            objRememberedValue12 = composer4.rememberedValue();
            i11 = 5;
            if (zChangedInstance2) {
                objRememberedValue12 = new Function1() { // from class: k12
                    public final Object invoke(Object obj2) {
                        int i25 = i11;
                        Object obj3 = toyDetailViewModel2;
                        switch (i25) {
                            case FacialError.CODE_SUCCESS /* 0 */:
                                return new AdCommentDialogContentKt.a((f.b) obj3);
                            case 1:
                                FocusManager.clearFocus$default((FocusManager) obj3, false, 1, (Object) null);
                                return Unit.INSTANCE;
                            case 2:
                                c0g1 c0g1Var = (c0g1) obj3;
                                BiliLiveGuardAchievement biliLiveGuardAchievement = (BiliLiveGuardAchievement) obj2;
                                if (biliLiveGuardAchievement == null) {
                                    return Unit.INSTANCE;
                                }
                                c0g1Var.s.setValue(biliLiveGuardAchievement);
                                return Unit.INSTANCE;
                            case 3:
                                Animatable animatable = (Animatable) obj3;
                                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj2;
                                graphicsLayerScope.setScaleY(((Number) cj70.a((Number) animatable.getValue(), graphicsLayerScope, animatable)).floatValue());
                                graphicsLayerScope.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.0f, 1.0f));
                                return Unit.INSTANCE;
                            case 4:
                                MoodDailySignTransmitActivity moodDailySignTransmitActivity = (MoodDailySignTransmitActivity) obj3;
                                moodDailySignTransmitActivity.d1 = true;
                                moodDailySignTransmitActivity.e1 = (String) obj2;
                                return Boolean.valueOf(!moodDailySignTransmitActivity.f1);
                            default:
                                int iLongValue = (int) ((Long) obj2).longValue();
                                MutableStateFlow<b> mutableStateFlow3 = ((ToyDetailViewModel) obj3).g;
                                Object value2 = mutableStateFlow3.getValue();
                                b.a aVar10 = value2 instanceof b.a ? (b.a) value2 : null;
                                if (aVar10 != null) {
                                    mutableStateFlow3.setValue(b.a.a(aVar10, dfc0.a(aVar10.s, 0, iLongValue, 0, 13), false, false, 16252927));
                                }
                                return Unit.INSTANCE;
                        }
                    }
                };
                composer4.updateRememberedValue(objRememberedValue12);
            } else {
                objRememberedValue12 = new Function1() { // from class: k12
                    public final Object invoke(Object obj2) {
                        int i25 = i11;
                        Object obj3 = toyDetailViewModel2;
                        switch (i25) {
                            case FacialError.CODE_SUCCESS /* 0 */:
                                return new AdCommentDialogContentKt.a((f.b) obj3);
                            case 1:
                                FocusManager.clearFocus$default((FocusManager) obj3, false, 1, (Object) null);
                                return Unit.INSTANCE;
                            case 2:
                                c0g1 c0g1Var = (c0g1) obj3;
                                BiliLiveGuardAchievement biliLiveGuardAchievement = (BiliLiveGuardAchievement) obj2;
                                if (biliLiveGuardAchievement == null) {
                                    return Unit.INSTANCE;
                                }
                                c0g1Var.s.setValue(biliLiveGuardAchievement);
                                return Unit.INSTANCE;
                            case 3:
                                Animatable animatable = (Animatable) obj3;
                                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj2;
                                graphicsLayerScope.setScaleY(((Number) cj70.a((Number) animatable.getValue(), graphicsLayerScope, animatable)).floatValue());
                                graphicsLayerScope.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.0f, 1.0f));
                                return Unit.INSTANCE;
                            case 4:
                                MoodDailySignTransmitActivity moodDailySignTransmitActivity = (MoodDailySignTransmitActivity) obj3;
                                moodDailySignTransmitActivity.d1 = true;
                                moodDailySignTransmitActivity.e1 = (String) obj2;
                                return Boolean.valueOf(!moodDailySignTransmitActivity.f1);
                            default:
                                int iLongValue = (int) ((Long) obj2).longValue();
                                MutableStateFlow<b> mutableStateFlow3 = ((ToyDetailViewModel) obj3).g;
                                Object value2 = mutableStateFlow3.getValue();
                                b.a aVar10 = value2 instanceof b.a ? (b.a) value2 : null;
                                if (aVar10 != null) {
                                    mutableStateFlow3.setValue(b.a.a(aVar10, dfc0.a(aVar10.s, 0, iLongValue, 0, 13), false, false, 16252927));
                                }
                                return Unit.INSTANCE;
                        }
                    }
                };
                composer4.updateRememberedValue(objRememberedValue12);
            }
            aVar3 = aVar;
            SectionViewModel sectionViewModelA2 = kntr.app.toy.ui.panel.d.a(aVar3, str10, (Function1) objRememberedValue12, composer4);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, modifier);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            constructor = companion4.getConstructor();
            if (composer4.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor);
            } else {
                composer4.useNode();
            }
            Composer composer8 = Updater.constructor-impl(composer4);
            bf50.a(companion4, composer8, measurePolicyMaybeCachedBoxMeasurePolicy2, composer8, currentCompositionLocalMap2);
            Updater.set-impl(composer8, modifierMaterializeModifier2, bh9.a(companion4, composer8, Integer.valueOf(iHashCode2), composer8));
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            if (x0x2VarB == null) {
                i12 = 0;
                x0x2Var = new x0x2(i12);
            } else {
                i12 = 0;
                x0x2Var = x0x2VarB;
            }
            boolean zBooleanValue3 = ((Boolean) mutableState.getValue()).booleanValue();
            boolean zBooleanValue4 = ((Boolean) stateCollectAsState3.getValue()).booleanValue();
            int intValue2 = mutableIntState.getIntValue();
            if (toyShellPrefetch4 != null) {
                z4 = 1;
            } else {
                z4 = i12;
            }
            if (z11) {
                fA = Dp.constructor-impl(f);
            }
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, f, 1, (Object) null);
            zChangedInstance3 = composer4.changedInstance(toyDetailViewModel2);
            objRememberedValue13 = composer4.rememberedValue();
            if (zChangedInstance3) {
                objRememberedValue13 = new yab0(toyDetailViewModel2, 1);
                composer4.updateRememberedValue(objRememberedValue13);
            } else {
                objRememberedValue13 = new yab0(toyDetailViewModel2, 1);
                composer4.updateRememberedValue(objRememberedValue13);
            }
            Function0 function112 = (Function0) objRememberedValue13;
            zChangedInstance4 = composer4.changedInstance(toyDetailViewModel2);
            objRememberedValue14 = composer4.rememberedValue();
            if (zChangedInstance4) {
                objRememberedValue14 = new gu4(toyDetailViewModel2, 4);
                composer4.updateRememberedValue(objRememberedValue14);
            } else {
                objRememberedValue14 = new gu4(toyDetailViewModel2, 4);
                composer4.updateRememberedValue(objRememberedValue14);
            }
            Function0 function113 = (Function0) objRememberedValue14;
            objRememberedValue15 = composer4.rememberedValue();
            if (objRememberedValue15 == companion.getEmpty()) {
                objRememberedValue15 = new x22(mutableState6, 5);
                composer4.updateRememberedValue(objRememberedValue15);
            }
            Function1 function114 = (Function1) objRememberedValue15;
            zChangedInstance5 = composer4.changedInstance(aVar3) | composer4.changed(function8);
            objRememberedValue16 = composer4.rememberedValue();
            if (zChangedInstance5) {
                objRememberedValue16 = new Function0() { // from class: dww2
                    public final Object invoke() {
                        b.a aVar10 = aVar3;
                        if (aVar10 != null) {
                            IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy-detail.bottom.profile.click", jl9.a(aVar10.a, "toy_id"), (IPlatformNeuron.PageType) null, 8, (Object) null);
                            function8.invoke(ToyPanelTab.Intro, "toy.toy-detail.bottom.profile");
                        }
                        return Unit.INSTANCE;
                    }
                };
                composer4.updateRememberedValue(objRememberedValue16);
            } else {
                objRememberedValue16 = new Function0() { // from class: dww2
                    public final Object invoke() {
                        b.a aVar10 = aVar3;
                        if (aVar10 != null) {
                            IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy-detail.bottom.profile.click", jl9.a(aVar10.a, "toy_id"), (IPlatformNeuron.PageType) null, 8, (Object) null);
                            function8.invoke(ToyPanelTab.Intro, "toy.toy-detail.bottom.profile");
                        }
                        return Unit.INSTANCE;
                    }
                };
                composer4.updateRememberedValue(objRememberedValue16);
            }
            Function0 function115 = (Function0) objRememberedValue16;
            zChangedInstance6 = composer4.changedInstance(aVar3) | composer4.changedInstance(toyDetailViewModel2) | composer4.changed(function8);
            objRememberedValue17 = composer4.rememberedValue();
            if (zChangedInstance6) {
                objRememberedValue17 = new Function0() { // from class: eww2
                    public final Object invoke() {
                        b.a aVar10 = aVar3;
                        if (aVar10 != null) {
                            String strValueOf = String.valueOf(aVar10.a);
                            ToyMainAction toyMainAction = ToyMainAction.Comment;
                            ToyDetailViewModel toyDetailViewModel3 = toyDetailViewModel2;
                            String str11 = toyDetailViewModel3.d;
                            String str12 = toyDetailViewModel3.e;
                            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                            mapCreateMapBuilder.put("toy_id", strValueOf);
                            mapCreateMapBuilder.put("action_type", toyMainAction.getValue());
                            if (str11 == null) {
                                str11 = "";
                            }
                            mapCreateMapBuilder.put("from_spmid", str11);
                            if (str12 == null) {
                                str12 = "";
                            }
                            mapCreateMapBuilder.put("track_id", str12);
                            Unit unit3 = Unit.INSTANCE;
                            IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy_detail.main_action.interaction.click", MapsKt.build(mapCreateMapBuilder), (IPlatformNeuron.PageType) null, 8, (Object) null);
                        }
                        function8.invoke(ToyPanelTab.Comment, "toy.toy_detail.main_action.interaction");
                        return Unit.INSTANCE;
                    }
                };
                composer4.updateRememberedValue(objRememberedValue17);
            } else {
                objRememberedValue17 = new Function0() { // from class: eww2
                    public final Object invoke() {
                        b.a aVar10 = aVar3;
                        if (aVar10 != null) {
                            String strValueOf = String.valueOf(aVar10.a);
                            ToyMainAction toyMainAction = ToyMainAction.Comment;
                            ToyDetailViewModel toyDetailViewModel3 = toyDetailViewModel2;
                            String str11 = toyDetailViewModel3.d;
                            String str12 = toyDetailViewModel3.e;
                            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                            mapCreateMapBuilder.put("toy_id", strValueOf);
                            mapCreateMapBuilder.put("action_type", toyMainAction.getValue());
                            if (str11 == null) {
                                str11 = "";
                            }
                            mapCreateMapBuilder.put("from_spmid", str11);
                            if (str12 == null) {
                                str12 = "";
                            }
                            mapCreateMapBuilder.put("track_id", str12);
                            Unit unit3 = Unit.INSTANCE;
                            IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy_detail.main_action.interaction.click", MapsKt.build(mapCreateMapBuilder), (IPlatformNeuron.PageType) null, 8, (Object) null);
                        }
                        function8.invoke(ToyPanelTab.Comment, "toy.toy_detail.main_action.interaction");
                        return Unit.INSTANCE;
                    }
                };
                composer4.updateRememberedValue(objRememberedValue17);
            }
            ThemeStrategy themeStrategy3 = themeStrategy;
            d(oww2Var, eVarB, aVar9, aVar3, x0x2Var, function112, function113, zBooleanValue3, function114, modifierFillMaxSize$default2, fA, zBooleanValue4, themeStrategy3, function115, (Function0) objRememberedValue17, intValue2, z4, composer4, (i22 & 14) | 905969728, 0, 0);
            bVar2 = (kntr.app.toy.core.b) stateCollectAsState.getValue();
            if (bVar2 instanceof kntr.app.toy.core.b.d) {
                dVar3 = (kntr.app.toy.core.b.d) bVar2;
            } else {
                dVar3 = null;
            }
            String str11 = toyDetailViewModel.d;
            boolean z18 = !((Boolean) mutableState.getValue()).booleanValue();
            boolean z19 = !((Boolean) mutableState.getValue()).booleanValue();
            boolean z110 = !z11;
            zChanged6 = composer4.changed(function8);
            objRememberedValue18 = composer4.rememberedValue();
            if (zChanged6) {
                objRememberedValue18 = new bmz0(function8, 4);
                composer4.updateRememberedValue(objRememberedValue18);
            } else {
                objRememberedValue18 = new bmz0(function8, 4);
                composer4.updateRememberedValue(objRememberedValue18);
            }
            Function0 function116 = (Function0) objRememberedValue18;
            zChangedInstance7 = composer4.changedInstance(aVar3) | composer4.changed(function0);
            objRememberedValue19 = composer4.rememberedValue();
            if (zChangedInstance7) {
                objRememberedValue19 = new zir1(1, aVar3, function0);
                composer4.updateRememberedValue(objRememberedValue19);
            } else {
                objRememberedValue19 = new zir1(1, aVar3, function0);
                composer4.updateRememberedValue(objRememberedValue19);
            }
            Function0 function117 = (Function0) objRememberedValue19;
            zChangedInstance8 = composer4.changedInstance(aVar3);
            objRememberedValue20 = composer4.rememberedValue();
            if (zChangedInstance8) {
                objRememberedValue20 = new i6k0(aVar3, 5);
                composer4.updateRememberedValue(objRememberedValue20);
            } else {
                objRememberedValue20 = new i6k0(aVar3, 5);
                composer4.updateRememberedValue(objRememberedValue20);
            }
            kntr.app.toy.ui.detail.b.g(aVar3, dVar3, themeStrategy3, function116, function110, function117, null, (Function0) objRememberedValue20, str11, z18, z19, z110, f4, avoidsDisplayCutout, composer4, 0, 0);
            composer4.endNode();
            toyFunctionSheetOrigin = (ToyFunctionSheetOrigin) state.getValue();
            toyPanelTab = (ToyPanelTab) mutableState7.getValue();
            if (aVar3 != null) {
                lValueOf = Long.valueOf(aVar3.a);
            } else {
                lValueOf = null;
            }
            zChanged7 = composer4.changed(lValueOf);
            objRememberedValue21 = composer4.rememberedValue();
            if (zChanged7) {
                value = toyDetailViewModel.g.getValue();
                if (value instanceof kntr.app.toy.core.b.a) {
                    aVar4 = (kntr.app.toy.core.b.a) value;
                } else {
                    aVar4 = null;
                }
                if (aVar4 == null) {
                    toyPanelViewModel2 = null;
                } else {
                    toyPanelViewModel = toyDetailViewModel.k;
                    if (toyPanelViewModel == null) {
                        toyPanelViewModel = new ToyPanelViewModel(aVar4.a, aVar4.h);
                        toyDetailViewModel.k = toyPanelViewModel;
                    }
                    toyPanelViewModel2 = toyPanelViewModel;
                }
                composer4.updateRememberedValue(toyPanelViewModel2);
                objRememberedValue21 = toyPanelViewModel2;
            } else {
                value = toyDetailViewModel.g.getValue();
                if (value instanceof kntr.app.toy.core.b.a) {
                    aVar4 = (kntr.app.toy.core.b.a) value;
                } else {
                    aVar4 = null;
                }
                if (aVar4 == null) {
                    toyPanelViewModel2 = null;
                } else {
                    toyPanelViewModel = toyDetailViewModel.k;
                    if (toyPanelViewModel == null) {
                        toyPanelViewModel = new ToyPanelViewModel(aVar4.a, aVar4.h);
                        toyDetailViewModel.k = toyPanelViewModel;
                    }
                    toyPanelViewModel2 = toyPanelViewModel;
                }
                composer4.updateRememberedValue(toyPanelViewModel2);
                objRememberedValue21 = toyPanelViewModel2;
            }
            ToyPanelViewModel toyPanelViewModel4 = (ToyPanelViewModel) objRememberedValue21;
            if (toyPanelTab != null) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (toyFunctionSheetOrigin == ToyFunctionSheetOrigin.InfoPanel) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (toyFunctionSheetOrigin == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = toyFunctionSheetOrigin.ordinal();
            }
            zChanged8 = composer4.changed(iOrdinal) | composer4.changed(zAreEqual);
            objRememberedValue22 = composer4.rememberedValue();
            if (zChanged8) {
                objRememberedValue22 = new g2x2();
                composer4.updateRememberedValue(objRememberedValue22);
            } else {
                objRememberedValue22 = new g2x2();
                composer4.updateRememberedValue(objRememberedValue22);
            }
            final g2x2 g2x2Var2 = (g2x2) objRememberedValue22;
            final x0x2 x0x2Var4 = x0x2VarB;
            final MutableState mutableState17 = mutableState3;
            final MutableState mutableState18 = mutableState;
            Function2 function27 = new Function2() { // from class: fww2
                public final Object invoke(Object obj2, Object obj3) {
                    final b.a aVar10;
                    Composer composer9 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    int i25 = 0;
                    if (composer9.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1428682355, iIntValue, -1, "kntr.app.toy.ui.detail.ToyDetail.<anonymous> (ToyDetail.kt:428)");
                        }
                        ToyFunctionSheetOrigin toyFunctionSheetOrigin2 = toyFunctionSheetOrigin;
                        if (toyFunctionSheetOrigin2 == null || (aVar10 = aVar3) == null) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            return Unit.INSTANCE;
                        }
                        c4x2 c4x2Var = (c4x2) mutableState17.getValue();
                        boolean zChanged14 = composer9.changed(aVar10.a) | composer9.changed(c4x2Var);
                        Object objRememberedValue411 = composer9.rememberedValue();
                        final ToyDetailViewModel toyDetailViewModel3 = toyDetailViewModel;
                        if (zChanged14 || objRememberedValue411 == Composer.Companion.getEmpty()) {
                            objRememberedValue411 = ToyShareKt.e(ToyShareType.Link, toyDetailViewModel3, false, c4x2Var);
                            composer9.updateRememberedValue(objRememberedValue411);
                        }
                        c4x2 c4x2Var2 = (c4x2) objRememberedValue411;
                        x0x2 x0x2Var5 = x0x2Var4;
                        if (x0x2Var5 == null) {
                            x0x2Var5 = new x0x2(i25);
                        }
                        final State state3 = stateCollectAsState3;
                        boolean zBooleanValue5 = ((Boolean) state3.getValue()).booleanValue();
                        boolean shareOnly = toyFunctionSheetOrigin2.getShareOnly();
                        boolean z111 = gww2Var.b;
                        boolean zBooleanValue6 = ((Boolean) mutableState18.getValue()).booleanValue();
                        boolean zChangedInstance19 = composer9.changedInstance(aVar10);
                        final Function2 function28 = function8;
                        boolean zChanged15 = zChangedInstance19 | composer9.changed(function28);
                        Object objRememberedValue412 = composer9.rememberedValue();
                        final Function0 function29 = function11;
                        if (zChanged15 || objRememberedValue412 == Composer.Companion.getEmpty()) {
                            objRememberedValue412 = new Function0() { // from class: bww2
                                public final Object invoke() {
                                    function29.invoke();
                                    IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy-detail.share-float.profile.click", jl9.a(aVar10.a, "toy_id"), (IPlatformNeuron.PageType) null, 8, (Object) null);
                                    function28.invoke(ToyPanelTab.Intro, "toy.toy-detail.share-float.profile");
                                    return Unit.INSTANCE;
                                }
                            };
                            composer9.updateRememberedValue(objRememberedValue412);
                        }
                        Function0 function210 = (Function0) objRememberedValue412;
                        boolean zChangedInstance110 = composer9.changedInstance(toyDetailViewModel3) | composer9.changed(state3);
                        Object objRememberedValue413 = composer9.rememberedValue();
                        if (zChangedInstance110 || objRememberedValue413 == Composer.Companion.getEmpty()) {
                            objRememberedValue413 = new Function0() { // from class: cww2
                                public final Object invoke() {
                                    boolean z112 = !((Boolean) state3.getValue()).booleanValue();
                                    ToyDetailViewModel toyDetailViewModel4 = toyDetailViewModel3;
                                    MutableStateFlow<Boolean> mutableStateFlow3 = toyDetailViewModel4.i;
                                    if (((Boolean) mutableStateFlow3.getValue()).booleanValue() != z112) {
                                        mutableStateFlow3.setValue(Boolean.valueOf(z112));
                                        Lazy lazy = muw2.a;
                                        String str12 = toyDetailViewModel4.a;
                                        if (str12.length() != 0) {
                                            ((SharedPreferences) muw2.a.getValue()).g(Boolean.valueOf(z112), "bottom_bar_collapsed_".concat(str12), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
                                        }
                                    }
                                    function29.invoke();
                                    return Unit.INSTANCE;
                                }
                            };
                            composer9.updateRememberedValue(objRememberedValue413);
                        }
                        Function0 function211 = (Function0) objRememberedValue413;
                        Object objRememberedValue51 = composer9.rememberedValue();
                        if (objRememberedValue51 == Composer.Companion.getEmpty()) {
                            objRememberedValue51 = new tlz0(2, mutableIntState, function29);
                            composer9.updateRememberedValue(objRememberedValue51);
                        }
                        ToyFunctionSheetHostKt.a(c4x2Var2, aVar10, x0x2Var5, zBooleanValue5, function29, function210, function211, (Function0) objRememberedValue51, shareOnly, g2x2Var2, zAreEqual, z6, z111, zBooleanValue6, false, false, composer9, 12607488, 0, 49152);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer9.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            };
            toyDetailViewModel2 = toyDetailViewModel;
            z7 = z6;
            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1428682355, true, function27, composer4, 54);
            if (toyPanelTab != null) {
                composer5 = composer4;
                i13 = 5;
                i14 = 6;
                composer5.startReplaceGroup(1074553638);
                composer5.endReplaceGroup();
            } else {
                composer5 = composer4;
                i13 = 5;
                i14 = 6;
                composer5.startReplaceGroup(1074553638);
                composer5.endReplaceGroup();
            }
            if (z7) {
                i9b0.b(composer5, 1074637927, i14, function2RememberComposableLambda, composer5);
            } else {
                composer5.startReplaceGroup(1074667718);
                composer5.endReplaceGroup();
            }
            if (((Boolean) mutableState4.getValue()).booleanValue()) {
                composer5.startReplaceGroup(1074754549);
                router = (Router) composer5.consume(RouterKt.getLocalRouter());
                www2 www2Var2 = (www2) lvw2.f.getValue();
                objRememberedValue24 = composer5.rememberedValue();
                if (objRememberedValue24 == companion.getEmpty()) {
                    mutableState9 = mutableState4;
                    objRememberedValue24 = new pt4(mutableState9, i13);
                    composer5.updateRememberedValue(objRememberedValue24);
                } else {
                    mutableState9 = mutableState4;
                }
                Function0 function28 = (Function0) objRememberedValue24;
                toyPageCloseController3 = toyPageCloseController2;
                zChangedInstance10 = composer5.changedInstance(toyPageCloseController3);
                objRememberedValue25 = composer5.rememberedValue();
                if (zChangedInstance10) {
                    objRememberedValue25 = new rt40(2, toyPageCloseController3, mutableState9);
                    composer5.updateRememberedValue(objRememberedValue25);
                } else {
                    objRememberedValue25 = new rt40(2, toyPageCloseController3, mutableState9);
                    composer5.updateRememberedValue(objRememberedValue25);
                }
                Function0 function29 = (Function0) objRememberedValue25;
                zChangedInstance11 = composer5.changedInstance(router);
                objRememberedValue26 = composer5.rememberedValue();
                if (zChangedInstance11) {
                    objRememberedValue26 = new gpm1(3, router, mutableState9);
                    composer5.updateRememberedValue(objRememberedValue26);
                } else {
                    objRememberedValue26 = new gpm1(3, router, mutableState9);
                    composer5.updateRememberedValue(objRememberedValue26);
                }
                Function0 function210 = (Function0) objRememberedValue26;
                www2.b bVar7 = www2.Companion;
                Composer composer9 = composer5;
                zww2.b(www2Var2, function28, function29, function210, composer9, 48);
                composer5 = composer9;
                composer5.endReplaceGroup();
            } else {
                toyPageCloseController3 = toyPageCloseController2;
                composer5.startReplaceGroup(1075232166);
                composer5.endReplaceGroup();
            }
            zChangedInstance9 = composer5.changedInstance(toyPageCloseController3);
            objRememberedValue23 = composer5.rememberedValue();
            if (zChangedInstance9) {
                objRememberedValue23 = new rt4(toyPageCloseController3, i14);
                composer5.updateRememberedValue(objRememberedValue23);
            } else {
                objRememberedValue23 = new rt4(toyPageCloseController3, i14);
                composer5.updateRememberedValue(objRememberedValue23);
            }
            EffectsKt.DisposableEffect(toyPageCloseController3, (Function1) objRememberedValue23, composer5, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composer5;
            function4 = function10;
            toyShellPrefetch2 = toyShellPrefetch4;
            j3 = j5;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            function4 = function3;
            j3 = j2;
            composer2 = composerStartRestartGroup;
            toyShellPrefetch2 = toyShellPrefetch;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final ToyDetailViewModel toyDetailViewModel3 = toyDetailViewModel2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: uvw2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    ToyDetailKt.b(oww2Var, toyDetailViewModel3, str, toyFoldPosture, modifier, function2, function1, function4, toyShellPrefetch2, j3, (Composer) obj2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final boolean c(MutableState<Boolean> mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:140:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:164:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:166:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:167:0x0206  */
    /* JADX WARN: Code duplicated, block: B:169:0x020a  */
    /* JADX WARN: Code duplicated, block: B:170:0x020d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0211  */
    /* JADX WARN: Code duplicated, block: B:173:0x0216  */
    /* JADX WARN: Code duplicated, block: B:175:0x021a  */
    /* JADX WARN: Code duplicated, block: B:177:0x0226  */
    /* JADX WARN: Code duplicated, block: B:179:0x0234  */
    /* JADX WARN: Code duplicated, block: B:182:0x0239  */
    /* JADX WARN: Code duplicated, block: B:184:0x0245  */
    /* JADX WARN: Code duplicated, block: B:186:0x0251  */
    /* JADX WARN: Code duplicated, block: B:188:0x0255  */
    /* JADX WARN: Code duplicated, block: B:189:0x0258  */
    /* JADX WARN: Code duplicated, block: B:192:0x0260  */
    /* JADX WARN: Code duplicated, block: B:194:0x026a  */
    /* JADX WARN: Code duplicated, block: B:195:0x026d  */
    /* JADX WARN: Code duplicated, block: B:198:0x0281  */
    /* JADX WARN: Code duplicated, block: B:199:0x0286  */
    /* JADX WARN: Code duplicated, block: B:203:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:207:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:213:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:214:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:216:0x0316  */
    /* JADX WARN: Code duplicated, block: B:219:0x0345  */
    /* JADX WARN: Code duplicated, block: B:222:0x0366  */
    /* JADX WARN: Code duplicated, block: B:223:0x0369  */
    /* JADX WARN: Code duplicated, block: B:232:0x037f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0391  */
    /* JADX WARN: Code duplicated, block: B:240:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:243:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:244:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:249:0x0409  */
    /* JADX WARN: Code duplicated, block: B:255:0x0424  */
    /* JADX WARN: Code duplicated, block: B:258:0x045b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0467  */
    /* JADX WARN: Code duplicated, block: B:262:0x046b  */
    /* JADX WARN: Code duplicated, block: B:267:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:270:0x0517  */
    /* JADX WARN: Code duplicated, block: B:273:0x0523  */
    /* JADX WARN: Code duplicated, block: B:274:0x0527  */
    /* JADX WARN: Code duplicated, block: B:277:0x053e  */
    /* JADX WARN: Code duplicated, block: B:278:0x0577  */
    /* JADX WARN: Code duplicated, block: B:281:0x058d  */
    /* JADX WARN: Code duplicated, block: B:283:0x059a  */
    /* JADX WARN: Code duplicated, block: B:286:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:288:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 28071, key = 430008412, startOffset = 22811)
    @Composable
    public static final void d(final oww2 oww2Var, final kntr.base.webview.e eVar, final IKContainerAbility iKContainerAbility, final kntr.app.toy.core.b.a aVar, final x0x2 x0x2Var, final Function0<Unit> function0, final Function0<Unit> function1, final boolean z, final Function1<? super kntr.base.jsb.api.toy.b, Unit> function2, final Modifier modifier, float f, boolean z2, ThemeStrategy themeStrategy, Function0<Unit> function3, Function0<Unit> function4, final int i, boolean z3, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        float f2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4;
        final boolean z5;
        final ThemeStrategy themeStrategy2;
        final Function0<Unit> function5;
        final Function0<Unit> function6;
        final boolean z6;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f4;
        boolean z7;
        ThemeStrategy themeStrategy3;
        Function0<Unit> function7;
        Function0<Unit> function8;
        boolean z8;
        boolean z9;
        String str;
        lu53 lu53Var;
        lu53 lu53Var2;
        Object objRememberedValue;
        Composer.Companion companion;
        final MutableState mutableState;
        final Density density;
        State stateRememberUpdatedState;
        String str2;
        boolean z10;
        boolean zChanged;
        Object objRememberedValue2;
        Function0 constructor;
        boolean zChanged2;
        Object objRememberedValue3;
        boolean z11;
        boolean z12;
        Function0 constructor2;
        boolean zChanged3;
        Object objRememberedValue4;
        final Function0<Unit> function9;
        Function0 constructor3;
        Function0<Unit> function10;
        final ThemeStrategy themeStrategy4;
        Function0<Unit> function11;
        ToyShellPrefetchDelivery toyShellPrefetchDelivery;
        int i12;
        lu53 lu53VarA;
        Object objRememberedValue5;
        Object objRememberedValue6;
        Composer composerStartRestartGroup = composer.startRestartGroup(430008412);
        if ((i2 & 6) == 0) {
            i5 = ((i2 & 8) == 0 ? composerStartRestartGroup.changed(oww2Var) : composerStartRestartGroup.changedInstance(oww2Var) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= (i2 & 64) == 0 ? composerStartRestartGroup.changed(eVar) : composerStartRestartGroup.changedInstance(eVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= (i2 & 512) == 0 ? composerStartRestartGroup.changed(iKContainerAbility) : composerStartRestartGroup.changedInstance(iKContainerAbility) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(aVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(x0x2Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= composerStartRestartGroup.changed(modifier) ? 536870912 : 268435456;
        }
        int i13 = i4 & 512;
        if (i13 != 0) {
            f2 = f;
            i6 = i3 | 6;
        } else {
            f2 = f;
            if ((i3 & 6) == 0) {
                i6 = i3 | (composerStartRestartGroup.changed(f2) ? 4 : 2);
            } else {
                i6 = i3;
            }
        }
        int i14 = i4 & 1024;
        if (i14 != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        int i15 = i6;
        int i16 = i4 & 2048;
        if (i16 != 0) {
            i7 = i15 | 384;
        } else if ((i3 & 384) == 0) {
            i7 = i15 | (composerStartRestartGroup.changed(themeStrategy == null ? -1 : themeStrategy.ordinal()) ? 256 : 128);
        } else {
            i7 = i15;
        }
        int i17 = i4 & 4096;
        if (i17 != 0) {
            i8 = i7 | 3072;
        } else {
            int i18 = i7;
            if ((i3 & 3072) == 0) {
                i18 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
            }
            i8 = i18;
        }
        int i19 = i4 & 8192;
        if (i19 == 0) {
            i9 = i8;
            if ((i3 & 24576) == 0) {
                i9 |= composerStartRestartGroup.changedInstance(function4) ? 16384 : 8192;
            }
            if ((i3 & 196608) != 0) {
                i9 |= composerStartRestartGroup.changed(i) ? 131072 : 65536;
            }
            i10 = i4 & 32768;
            if (i10 != 0) {
                i9 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                i9 |= composerStartRestartGroup.changed(z3) ? 1048576 : 524288;
            }
            i11 = i9;
            if ((i5 & 306783379) == 306783378 || (599187 & i11) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i5 & 1)) {
                if (i13 != 0) {
                    f4 = Dp.constructor-impl(0.0f);
                } else {
                    f4 = f2;
                }
                if (i14 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if (i16 != 0) {
                    themeStrategy3 = ThemeStrategy.FollowApp;
                } else {
                    themeStrategy3 = themeStrategy;
                }
                if (i17 != 0) {
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                        objRememberedValue6 = new owv(4);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (i19 != 0) {
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        objRememberedValue5 = new k8y(3);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    function8 = (Function0) objRememberedValue5;
                } else {
                    function8 = function4;
                }
                if (i10 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(430008412, i5, i11, "kntr.app.toy.ui.detail.ToyDetailContent (ToyDetail.kt:547)");
                }
                if (aVar != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean debug = fit0.a().getDebug();
                if (jk11.a.e(KRestrictedModeType.TEENAGERS)) {
                    str = "teenagers_mode/1";
                } else {
                    str = null;
                }
                lu53Var = new lu53(str, false, false, false, debug, false, false, false, false, true, false, false, false, 0.0f, 0, false, false, false, false, false, true, (List) null, new wv01(SetsKt.setOf("offline.*")), false, false, (String) null, (WebViewNativeGestureHost) null, (g37) null, 1610481531, 255);
                if (z8) {
                    toyShellPrefetchDelivery = e4x2.a;
                    i12 = ToyShellPrefetchKt.a.a[toyShellPrefetchDelivery.ordinal()];
                    if (i12 != 1) {
                        lu53VarA = lu53.a(lu53Var, false, 0.0f, false, (IKJsbAccessPolicy) null, false, false, false, (String) null, (WebViewNativeGestureHost) null, -1, 191);
                    } else if (i12 != 2) {
                        if (i12 != 3 && i12 != 4) {
                            ThrowNoWhenBranchMatchedExceptionKt.throwNoWhenBranchMatchedException(toyShellPrefetchDelivery);
                            equ0.a();
                            return;
                        }
                        lu53Var2 = lu53Var;
                    } else {
                        lu53VarA = lu53.a(lu53Var, false, 0.0f, true, (IKJsbAccessPolicy) null, false, false, false, (String) null, (WebViewNativeGestureHost) null, -8388609, 255);
                    }
                    lu53Var2 = lu53VarA;
                } else {
                    lu53Var2 = lu53Var;
                }
                lu53 lu53VarC = WebViewKt.c(lu53Var2, composerStartRestartGroup, 0);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.Companion;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function2, composerStartRestartGroup, (i5 >> 24) & 14);
                if (aVar != null) {
                    str2 = aVar.c;
                } else {
                    str2 = null;
                }
                int i20 = i5;
                if ((i5 & 112) != 32 || ((i20 & 64) != 0 && composerStartRestartGroup.changedInstance(eVar))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChanged = z10 | composerStartRestartGroup.changed(str2);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new ToyDetailKt$ToyDetailContent$3$1(eVar, str2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                EffectsKt.LaunchedEffect(str2, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
                Alignment.Companion companion2 = Alignment.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
                ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
                constructor = companion3.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                bf50.a(companion3, composer2, measurePolicyMaybeCachedBoxMeasurePolicy, composer2, currentCompositionLocalMap);
                Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion3, composer2, Integer.valueOf(iHashCode), composer2));
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                kntr.base.jsb.api.toy.b bVar = (kntr.base.jsb.api.toy.b) mutableState.getValue();
                zChanged2 = composerStartRestartGroup.changed(stateRememberUpdatedState);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new ToyDetailKt$ToyDetailContent$4$1$1(mutableState, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                EffectsKt.LaunchedEffect(bVar, (Function2) objRememberedValue3, composerStartRestartGroup, 0);
                if (oww2Var.a() || z || z7) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                Modifier.Companion companion4 = Modifier.Companion;
                z12 = z11;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion4, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
                constructor2 = companion3.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
                bf50.a(companion3, composer3, measurePolicyColumnMeasurePolicy, composer3, currentCompositionLocalMap2);
                Updater.set-impl(composer3, modifierMaterializeModifier2, bh9.a(companion3, composer3, Integer.valueOf(iHashCode2), composer3));
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startMovableGroup(-285851348, Integer.valueOf(i));
                Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), 0.0f, f4, 0.0f, 0.0f, 13, (Object) null);
                zChanged3 = composerStartRestartGroup.changed(density);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: yvw2
                        public final Object invoke(Object obj) {
                            long j = ((IntSize) obj).unbox-impl();
                            float density2 = density.getDensity();
                            mutableState.setValue(new kntr.base.jsb.api.toy.b(MathKt.roundToInt(((int) (j >> 32)) / density2), MathKt.roundToInt(((int) (j & 4294967295L)) / density2)));
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                function9 = function8;
                WebViewKt.a(eVar, lu53VarC, OnRemeasuredModifierKt.onSizeChanged(modifier2, (Function1) objRememberedValue4), iKContainerAbility, (CoroutineScope) null, composerStartRestartGroup, ((i20 >> 3) & 14) | 8 | ((i20 << 3) & 7168), 16);
                composerStartRestartGroup.endMovableGroup();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
                constructor3 = companion3.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
                bf50.a(companion3, composer4, measurePolicyMaybeCachedBoxMeasurePolicy2, composer4, currentCompositionLocalMap3);
                Updater.set-impl(composer4, modifierMaterializeModifier3, bh9.a(companion3, composer4, Integer.valueOf(iHashCode3), composer4));
                if (z12) {
                    composerStartRestartGroup.startReplaceGroup(-1060989518);
                    themeStrategy4 = themeStrategy3;
                    final Function0<Unit> function12 = function7;
                    final boolean z13 = z9;
                    function11 = function12;
                    function10 = function9;
                    BiliThemeKt.BiliTheme(themeStrategy4, false, ComposableLambdaKt.rememberComposableLambda(271989937, true, new Function2() { // from class: zvw2
                        public final Object invoke(Object obj, Object obj2) {
                            String str3;
                            Function0 function13;
                            Function0 function14;
                            Function0 function15;
                            Function0 function16;
                            Composer composer5 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (composer5.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(271989937, iIntValue, -1, "kntr.app.toy.ui.detail.ToyDetailContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ToyDetail.kt:618)");
                                }
                                b.a aVar2 = aVar;
                                String str4 = aVar2 != null ? aVar2.b : null;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                if (aVar2 == null || (str3 = aVar2.e) == null) {
                                    str3 = null;
                                } else if (str3.length() == 0) {
                                    str3 = aVar2.d;
                                }
                                if (str3 == null) {
                                    str3 = "";
                                }
                                x0x2 x0x2Var2 = x0x2Var;
                                int i21 = x0x2Var2.e;
                                String strB = i21 <= 0 ? "" : g.b(i21, 1);
                                if (strB.length() <= 0 || lvw2.a().h.length() <= 0) {
                                    strB = null;
                                }
                                String strD = strB != null ? jn0.d(strB, lvw2.a().h) : null;
                                String str5 = strD != null ? strD : "";
                                boolean z14 = z13;
                                int i22 = 3;
                                if (z14) {
                                    composer5.startReplaceGroup(-610650849);
                                    composer5.endReplaceGroup();
                                    function13 = function12;
                                } else {
                                    composer5.startReplaceGroup(-1750286673);
                                    Object objRememberedValue7 = composer5.rememberedValue();
                                    if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                                        objRememberedValue7 = new n8y(i22);
                                        composer5.updateRememberedValue(objRememberedValue7);
                                    }
                                    function13 = (Function0) objRememberedValue7;
                                    composer5.endReplaceGroup();
                                }
                                Function0 function17 = function13;
                                if (z14) {
                                    composer5.startReplaceGroup(-610648132);
                                    composer5.endReplaceGroup();
                                    function14 = function0;
                                } else {
                                    composer5.startReplaceGroup(-1750205329);
                                    Object objRememberedValue8 = composer5.rememberedValue();
                                    if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                                        objRememberedValue8 = new o8y(3);
                                        composer5.updateRememberedValue(objRememberedValue8);
                                    }
                                    function14 = (Function0) objRememberedValue8;
                                    composer5.endReplaceGroup();
                                }
                                Function0 function18 = function14;
                                if (z14) {
                                    composer5.startReplaceGroup(-610645541);
                                    composer5.endReplaceGroup();
                                    function15 = function1;
                                } else {
                                    composer5.startReplaceGroup(-1750125969);
                                    Object objRememberedValue9 = composer5.rememberedValue();
                                    if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                                        objRememberedValue9 = new p8y(7);
                                        composer5.updateRememberedValue(objRememberedValue9);
                                    }
                                    function15 = (Function0) objRememberedValue9;
                                    composer5.endReplaceGroup();
                                }
                                Function0 function19 = function15;
                                if (z14) {
                                    composer5.startReplaceGroup(-610642849);
                                    composer5.endReplaceGroup();
                                    function16 = function9;
                                } else {
                                    composer5.startReplaceGroup(-1750038673);
                                    Object objRememberedValue10 = composer5.rememberedValue();
                                    if (objRememberedValue10 == Composer.Companion.getEmpty()) {
                                        objRememberedValue10 = new h7b(5);
                                        composer5.updateRememberedValue(objRememberedValue10);
                                    }
                                    function16 = (Function0) objRememberedValue10;
                                    composer5.endReplaceGroup();
                                }
                                vuw2.b(str4, str3, str5, x0x2Var2, themeStrategy4, function17, function18, function19, function16, null, composer5, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            } else {
                                composer5.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i11 >> 6) & 14) | 384, 2);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function10 = function9;
                    composerStartRestartGroup = composerStartRestartGroup;
                    themeStrategy4 = themeStrategy3;
                    function11 = function7;
                    composerStartRestartGroup.startReplaceGroup(-1059803644);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (p8m0.b(composerStartRestartGroup)) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function11;
                function6 = function10;
                themeStrategy2 = themeStrategy4;
                z6 = z8;
                z5 = z7;
                f3 = f4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z5 = z2;
                themeStrategy2 = themeStrategy;
                function5 = function3;
                function6 = function4;
                z6 = z3;
                f3 = f2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: aww2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags(i2 | 1);
                        int iUpdateChangedFlags2 = RecomposeScopeImplKt.updateChangedFlags(i3);
                        ToyDetailKt.d(oww2Var, eVar, iKContainerAbility, aVar, x0x2Var, function0, function1, z, function2, modifier, f3, z5, themeStrategy2, function5, function6, i, z6, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i4);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        i9 = i8 | 24576;
        if ((i3 & 196608) != 0) {
            i9 |= composerStartRestartGroup.changed(i) ? 131072 : 65536;
        }
        i10 = i4 & 32768;
        if (i10 != 0) {
            i9 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            i9 |= composerStartRestartGroup.changed(z3) ? 1048576 : 524288;
        }
        i11 = i9;
        if ((i5 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z4, i5 & 1)) {
            if (i13 != 0) {
                f4 = Dp.constructor-impl(0.0f);
            } else {
                f4 = f2;
            }
            if (i14 != 0) {
                z7 = false;
            } else {
                z7 = z2;
            }
            if (i16 != 0) {
                themeStrategy3 = ThemeStrategy.FollowApp;
            } else {
                themeStrategy3 = themeStrategy;
            }
            if (i17 != 0) {
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                    objRememberedValue6 = new owv(4);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                function7 = (Function0) objRememberedValue6;
            } else {
                function7 = function3;
            }
            if (i19 != 0) {
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    objRememberedValue5 = new k8y(3);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                function8 = (Function0) objRememberedValue5;
            } else {
                function8 = function4;
            }
            if (i10 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(430008412, i5, i11, "kntr.app.toy.ui.detail.ToyDetailContent (ToyDetail.kt:547)");
            }
            if (aVar != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean debug2 = fit0.a().getDebug();
            if (jk11.a.e(KRestrictedModeType.TEENAGERS)) {
                str = "teenagers_mode/1";
            } else {
                str = null;
            }
            lu53Var = new lu53(str, false, false, false, debug2, false, false, false, false, true, false, false, false, 0.0f, 0, false, false, false, false, false, true, (List) null, new wv01(SetsKt.setOf("offline.*")), false, false, (String) null, (WebViewNativeGestureHost) null, (g37) null, 1610481531, 255);
            if (z8) {
                lu53Var2 = lu53Var;
            } else {
                toyShellPrefetchDelivery = e4x2.a;
                i12 = ToyShellPrefetchKt.a.a[toyShellPrefetchDelivery.ordinal()];
                if (i12 != 1) {
                    lu53VarA = lu53.a(lu53Var, false, 0.0f, false, (IKJsbAccessPolicy) null, false, false, false, (String) null, (WebViewNativeGestureHost) null, -1, 191);
                } else if (i12 != 2) {
                    if (i12 != 3) {
                        ThrowNoWhenBranchMatchedExceptionKt.throwNoWhenBranchMatchedException(toyShellPrefetchDelivery);
                        equ0.a();
                        return;
                    }
                    lu53Var2 = lu53Var;
                } else {
                    lu53VarA = lu53.a(lu53Var, false, 0.0f, true, (IKJsbAccessPolicy) null, false, false, false, (String) null, (WebViewNativeGestureHost) null, -8388609, 255);
                }
                lu53Var2 = lu53VarA;
            }
            lu53 lu53VarC2 = WebViewKt.c(lu53Var2, composerStartRestartGroup, 0);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function2, composerStartRestartGroup, (i5 >> 24) & 14);
            if (aVar != null) {
                str2 = aVar.c;
            } else {
                str2 = null;
            }
            int i21 = i5;
            if ((i5 & 112) != 32) {
                z10 = true;
            } else {
                z10 = true;
            }
            zChanged = z10 | composerStartRestartGroup.changed(str2);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new ToyDetailKt$ToyDetailContent$3$1(eVar, str2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new ToyDetailKt$ToyDetailContent$3$1(eVar, str2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(str2, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            Alignment.Companion companion5 = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(companion5.getTopStart(), false);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion6 = ComposeUiNode.Companion;
            constructor = companion6.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer5 = Updater.constructor-impl(composerStartRestartGroup);
            bf50.a(companion6, composer5, measurePolicyMaybeCachedBoxMeasurePolicy3, composer5, currentCompositionLocalMap4);
            Updater.set-impl(composer5, modifierMaterializeModifier4, bh9.a(companion6, composer5, Integer.valueOf(iHashCode4), composer5));
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            kntr.base.jsb.api.toy.b bVar2 = (kntr.base.jsb.api.toy.b) mutableState.getValue();
            zChanged2 = composerStartRestartGroup.changed(stateRememberUpdatedState);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue3 = new ToyDetailKt$ToyDetailContent$4$1$1(mutableState, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new ToyDetailKt$ToyDetailContent$4$1$1(mutableState, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(bVar2, (Function2) objRememberedValue3, composerStartRestartGroup, 0);
            if (oww2Var.a()) {
                z11 = false;
            } else {
                z11 = false;
            }
            Modifier.Companion companion7 = Modifier.Companion;
            z12 = z11;
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion7, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion5.getStart(), composerStartRestartGroup, 0);
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default2);
            constructor2 = companion6.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer6 = Updater.constructor-impl(composerStartRestartGroup);
            bf50.a(companion6, composer6, measurePolicyColumnMeasurePolicy2, composer6, currentCompositionLocalMap5);
            Updater.set-impl(composer6, modifierMaterializeModifier5, bh9.a(companion6, composer6, Integer.valueOf(iHashCode5), composer6));
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startMovableGroup(-285851348, Integer.valueOf(i));
            Modifier modifier3 = PaddingKt.padding-qDBjuR0$default(ColumnScope.weight$default(columnScopeInstance2, SizeKt.fillMaxWidth$default(companion7, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), 0.0f, f4, 0.0f, 0.0f, 13, (Object) null);
            zChanged3 = composerStartRestartGroup.changed(density);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                objRememberedValue4 = new Function1() { // from class: yvw2
                    public final Object invoke(Object obj) {
                        long j = ((IntSize) obj).unbox-impl();
                        float density2 = density.getDensity();
                        mutableState.setValue(new kntr.base.jsb.api.toy.b(MathKt.roundToInt(((int) (j >> 32)) / density2), MathKt.roundToInt(((int) (j & 4294967295L)) / density2)));
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: yvw2
                    public final Object invoke(Object obj) {
                        long j = ((IntSize) obj).unbox-impl();
                        float density2 = density.getDensity();
                        mutableState.setValue(new kntr.base.jsb.api.toy.b(MathKt.roundToInt(((int) (j >> 32)) / density2), MathKt.roundToInt(((int) (j & 4294967295L)) / density2)));
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            function9 = function8;
            WebViewKt.a(eVar, lu53VarC2, OnRemeasuredModifierKt.onSizeChanged(modifier3, (Function1) objRememberedValue4), iKContainerAbility, (CoroutineScope) null, composerStartRestartGroup, ((i21 >> 3) & 14) | 8 | ((i21 << 3) & 7168), 16);
            composerStartRestartGroup.endMovableGroup();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion7, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(companion5.getTopStart(), false);
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
            constructor3 = companion6.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer7 = Updater.constructor-impl(composerStartRestartGroup);
            bf50.a(companion6, composer7, measurePolicyMaybeCachedBoxMeasurePolicy4, composer7, currentCompositionLocalMap6);
            Updater.set-impl(composer7, modifierMaterializeModifier6, bh9.a(companion6, composer7, Integer.valueOf(iHashCode6), composer7));
            if (z12) {
                composerStartRestartGroup.startReplaceGroup(-1060989518);
                themeStrategy4 = themeStrategy3;
                final Function0 function13 = function7;
                final boolean z14 = z9;
                function11 = function13;
                function10 = function9;
                BiliThemeKt.BiliTheme(themeStrategy4, false, ComposableLambdaKt.rememberComposableLambda(271989937, true, new Function2() { // from class: zvw2
                    public final Object invoke(Object obj, Object obj2) {
                        String str3;
                        Function0 function14;
                        Function0 function15;
                        Function0 function16;
                        Function0 function17;
                        Composer composer8 = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (composer8.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(271989937, iIntValue, -1, "kntr.app.toy.ui.detail.ToyDetailContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ToyDetail.kt:618)");
                            }
                            b.a aVar2 = aVar;
                            String str4 = aVar2 != null ? aVar2.b : null;
                            if (str4 == null) {
                                str4 = "";
                            }
                            if (aVar2 == null || (str3 = aVar2.e) == null) {
                                str3 = null;
                            } else if (str3.length() == 0) {
                                str3 = aVar2.d;
                            }
                            if (str3 == null) {
                                str3 = "";
                            }
                            x0x2 x0x2Var2 = x0x2Var;
                            int i22 = x0x2Var2.e;
                            String strB = i22 <= 0 ? "" : g.b(i22, 1);
                            if (strB.length() <= 0 || lvw2.a().h.length() <= 0) {
                                strB = null;
                            }
                            String strD = strB != null ? jn0.d(strB, lvw2.a().h) : null;
                            String str5 = strD != null ? strD : "";
                            boolean z15 = z14;
                            int i23 = 3;
                            if (z15) {
                                composer8.startReplaceGroup(-610650849);
                                composer8.endReplaceGroup();
                                function14 = function13;
                            } else {
                                composer8.startReplaceGroup(-1750286673);
                                Object objRememberedValue7 = composer8.rememberedValue();
                                if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                                    objRememberedValue7 = new n8y(i23);
                                    composer8.updateRememberedValue(objRememberedValue7);
                                }
                                function14 = (Function0) objRememberedValue7;
                                composer8.endReplaceGroup();
                            }
                            Function0 function18 = function14;
                            if (z15) {
                                composer8.startReplaceGroup(-610648132);
                                composer8.endReplaceGroup();
                                function15 = function0;
                            } else {
                                composer8.startReplaceGroup(-1750205329);
                                Object objRememberedValue8 = composer8.rememberedValue();
                                if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                                    objRememberedValue8 = new o8y(3);
                                    composer8.updateRememberedValue(objRememberedValue8);
                                }
                                function15 = (Function0) objRememberedValue8;
                                composer8.endReplaceGroup();
                            }
                            Function0 function19 = function15;
                            if (z15) {
                                composer8.startReplaceGroup(-610645541);
                                composer8.endReplaceGroup();
                                function16 = function1;
                            } else {
                                composer8.startReplaceGroup(-1750125969);
                                Object objRememberedValue9 = composer8.rememberedValue();
                                if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                                    objRememberedValue9 = new p8y(7);
                                    composer8.updateRememberedValue(objRememberedValue9);
                                }
                                function16 = (Function0) objRememberedValue9;
                                composer8.endReplaceGroup();
                            }
                            Function0 function110 = function16;
                            if (z15) {
                                composer8.startReplaceGroup(-610642849);
                                composer8.endReplaceGroup();
                                function17 = function9;
                            } else {
                                composer8.startReplaceGroup(-1750038673);
                                Object objRememberedValue10 = composer8.rememberedValue();
                                if (objRememberedValue10 == Composer.Companion.getEmpty()) {
                                    objRememberedValue10 = new h7b(5);
                                    composer8.updateRememberedValue(objRememberedValue10);
                                }
                                function17 = (Function0) objRememberedValue10;
                                composer8.endReplaceGroup();
                            }
                            vuw2.b(str4, str3, str5, x0x2Var2, themeStrategy4, function18, function19, function110, function17, null, composer8, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer8.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i11 >> 6) & 14) | 384, 2);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function10 = function9;
                composerStartRestartGroup = composerStartRestartGroup;
                themeStrategy4 = themeStrategy3;
                function11 = function7;
                composerStartRestartGroup.startReplaceGroup(-1059803644);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (p8m0.b(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
            function5 = function11;
            function6 = function10;
            themeStrategy2 = themeStrategy4;
            z6 = z8;
            z5 = z7;
            f3 = f4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z5 = z2;
            themeStrategy2 = themeStrategy;
            function5 = function3;
            function6 = function4;
            z6 = z3;
            f3 = f2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: aww2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags(i2 | 1);
                    int iUpdateChangedFlags2 = RecomposeScopeImplKt.updateChangedFlags(i3);
                    ToyDetailKt.d(oww2Var, eVar, iKContainerAbility, aVar, x0x2Var, function0, function1, z, function2, modifier, f3, z5, themeStrategy2, function5, function6, i, z6, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i4);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void e(MutableStateFlow<ContainerState> mutableStateFlow, kntr.base.jsb.api.toy.b bVar, String str, boolean z, kntr.base.jsb.api.toy.a aVar, String str2) {
        ContainerState containerState = (ContainerState) mutableStateFlow.getValue();
        if (containerState == null) {
            mutableStateFlow.setValue(new ContainerState(str2, bVar, str, z, aVar, mvw2.a));
            return;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (!Intrinsics.areEqual(containerState.a, str2)) {
            listCreateListBuilder.add("deviceType");
        }
        if (!Intrinsics.areEqual(containerState.b, bVar)) {
            listCreateListBuilder.add("viewport");
        }
        if (!Intrinsics.areEqual(containerState.c, str)) {
            listCreateListBuilder.add("orientation");
        }
        if (containerState.d != z) {
            listCreateListBuilder.add("immersive");
        }
        if (!Intrinsics.areEqual(containerState.e, aVar)) {
            listCreateListBuilder.add("safeArea");
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        if (listBuild.isEmpty()) {
            return;
        }
        mutableStateFlow.setValue(new ContainerState(str2, bVar, str, z, aVar, listBuild));
    }
}
