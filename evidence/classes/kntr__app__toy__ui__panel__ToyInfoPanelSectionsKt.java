package kntr.app.toy.ui.panel;

import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.bilibili.biligame.ui.pointmall.address.MallAddressManagerActivity;
import com.bilibili.biligame.ui.pointmall.bean.UserAddressBean;
import com.bilibili.compose.iconfont.BiliIconfont;
import com.bilibili.compose.theme.BiliTheme;
import com.bilibili.compose.theme.ThemeDayNight;
import com.bilibili.lib.blrouter.BLRouter;
import com.bilibili.lib.blrouter.RouteRequest;
import com.bilibili.ogv.kmm.operation.banner.Banner;
import com.bilibili.ogv.kmm.operation.banner.h;
import defpackage.dfc0;
import defpackage.ivw2;
import defpackage.kgb2;
import defpackage.kuw2;
import defpackage.pvw2;
import defpackage.qp20;
import defpackage.x0x2;
import java.util.List;
import java.util.Map;
import kntr.app.attention.manager.RelationSource;
import kntr.app.attention.sync.SyncCenter;
import kntr.app.attention.ui.FollowButtonKt;
import kntr.app.attention.ui.FollowMenuAppearance;
import kntr.app.attention.ui.FollowStyle;
import kntr.app.attention.ui.PopupStyle;
import kntr.app.attention.ui.RelationStatus;
import kntr.app.mall.mall.trade.viewmodel.a;
import kntr.app.toy.core.b;
import kntr.app.toy.ui.panel.ToyInfoPanelSectionsKt;
import kntr.base.facial.FacialError;
import kntr.base.imageloader.BiliImageKt;
import kntr.base.imageloader.ImageRequest;
import kntr.base.imageloader.ImmutableImageRequest;
import kntr.base.neuron.IPlatformNeuron;
import kntr.base.neuron.KNeuron;
import kntr.base.router.Router;
import kntr.common.router.RouterKt;
import kntr.common.router.UrisKt;
import kntr.common.trio.toast.ToastGravity;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: loaded from: 哔哩哔哩_9.25.0.apk */
public final class ToyInfoPanelSectionsKt {
    public static final float a = Dp.constructor-impl(24.0f);

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 29725, key = 1749349746, startOffset = 29457)
    @Composable
    public static final void a(Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1749349746);
        int i2 = i | 6;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1749349746, i2, -1, "kntr.app.toy.ui.panel.Divider (ToyInfoPanelSections.kt:777)");
            }
            SpacerKt.Spacer(BackgroundKt.background-bw27NRU$default(PaddingKt.padding-qDBjuR0$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), Dp.constructor-impl(0.5f)), Dp.constructor-impl(12.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null), BiliTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getLine_regular-0d7_KjU(), (Shape) null, 2, (Object) null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new sn71(modifier2, i, 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:58:0x014e  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 24020, key = -1384319835, startOffset = 23356)
    @Composable
    public static final void b(final Painter painter, final String str, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        Function0 constructor;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1384319835);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(painter) : composerStartRestartGroup.changedInstance(painter) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
                if (i5 != 0) {
                    modifier4 = Modifier.Companion;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1384319835, i4, -1, "kntr.app.toy.ui.panel.InfoRow (ToyInfoPanelSections.kt:590)");
                }
                MeasurePolicy measurePolicyA = pm3.a(2.0f, Arrangement.INSTANCE, Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                constructor = companion.getConstructor();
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
                bf50.a(companion, composer2, measurePolicyA, composer2, currentCompositionLocalMap);
                Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion, composer2, Integer.valueOf(iHashCode), composer2));
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                BiliTheme biliTheme = BiliTheme.INSTANCE;
                IconKt.Icon-ww6aTOc(painter, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), biliTheme.getColors(composerStartRestartGroup, 6).getText3-0d7_KjU(), composerStartRestartGroup, (i4 & 14) | Painter.$stable | 432, 0);
                Modifier modifier5 = modifier4;
                TextKt.Text-Nvy7gAk(str, (Modifier) null, biliTheme.getColors(composerStartRestartGroup, 6).getText3-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(17), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, ((i4 >> 3) & 14) | 24576, 25008, 239594);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: zzw2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ToyInfoPanelSectionsKt.b(painter, str, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
            if (i5 != 0) {
                modifier4 = Modifier.Companion;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1384319835, i4, -1, "kntr.app.toy.ui.panel.InfoRow (ToyInfoPanelSections.kt:590)");
            }
            MeasurePolicy measurePolicyA2 = pm3.a(2.0f, Arrangement.INSTANCE, Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
            bf50.a(companion2, composer3, measurePolicyA2, composer3, currentCompositionLocalMap2);
            Updater.set-impl(composer3, modifierMaterializeModifier2, bh9.a(companion2, composer3, Integer.valueOf(iHashCode2), composer3));
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            BiliTheme biliTheme2 = BiliTheme.INSTANCE;
            IconKt.Icon-ww6aTOc(painter, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), biliTheme2.getColors(composerStartRestartGroup, 6).getText3-0d7_KjU(), composerStartRestartGroup, (i4 & 14) | Painter.$stable | 432, 0);
            Modifier modifier6 = modifier4;
            TextKt.Text-Nvy7gAk(str, (Modifier) null, biliTheme2.getColors(composerStartRestartGroup, 6).getText3-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(17), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, ((i4 >> 3) & 14) | 24576, 25008, 239594);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: zzw2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ToyInfoPanelSectionsKt.b(painter, str, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 12715, key = 1573607699, startOffset = 12084)
    @Composable
    public static final void c(final Painter painter, final String str, final long j, final Function0 function0, final Modifier modifier, Composer composer, final int i) {
        int i2;
        long j2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1573607699);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(painter) : composerStartRestartGroup.changedInstance(painter) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            j2 = j;
            i2 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        } else {
            j2 = j;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1573607699, i2, -1, "kntr.app.toy.ui.panel.PanelInteractionItem (ToyInfoPanelSections.kt:304)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Modifier modifier2 = ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVertical, centerHorizontally, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            bf50.a(companion, composer2, measurePolicyColumnMeasurePolicy, composer2, currentCompositionLocalMap);
            Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion, composer2, Integer.valueOf(iHashCode), composer2));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(painter, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), j2, composerStartRestartGroup, Painter.$stable | 432 | (i2 & 14) | ((i2 << 3) & 7168), 0);
            BiliTheme biliTheme = BiliTheme.INSTANCE;
            TextKt.Text-Nvy7gAk(str, (Modifier) null, biliTheme.getColors(composerStartRestartGroup, 6).getText3-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, biliTheme.getTextStyle(composerStartRestartGroup, 6).getT10(), composerStartRestartGroup, (i2 >> 3) & 14, 0, 130042);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: e0x2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ToyInfoPanelSectionsKt.c(painter, str, j, function0, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 23334, key = 703996134, startOffset = 19049)
    @Composable
    public static final void d(kgb2 kgb2Var, final Function0 function0, final String str, final String str2, final int i, Composer composer, final int i2) {
        int i3;
        String str3;
        int i4;
        Modifier modifier;
        final kgb2 kgb2Var2 = kgb2Var;
        String str4 = str;
        Composer composerStartRestartGroup = composer.startRestartGroup(703996134);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(kgb2Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(str4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            str3 = str2;
            i3 |= composerStartRestartGroup.changed(str3) ? 2048 : 1024;
        } else {
            str3 = str2;
        }
        if ((i2 & 24576) == 0) {
            i4 = i;
            i3 |= composerStartRestartGroup.changed(i4) ? 16384 : 8192;
        } else {
            i4 = i;
        }
        int i5 = i3;
        if (composerStartRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(703996134, i5, -1, "kntr.app.toy.ui.panel.RelatedVideoRow (ToyInfoPanelSections.kt:486)");
            }
            if (str4 != null) {
                composerStartRestartGroup.startReplaceGroup(423723159);
                Long lValueOf = Long.valueOf(kgb2Var2.a);
                boolean zChangedInstance = ((i5 & 896) == 256) | composerStartRestartGroup.changedInstance(kgb2Var2) | ((57344 & i5) == 16384) | ((i5 & 7168) == 2048);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    ToyInfoPanelSectionsKt$RelatedVideoRow$1$1 toyInfoPanelSectionsKt$RelatedVideoRow$1$1 = new ToyInfoPanelSectionsKt$RelatedVideoRow$1$1(str4, kgb2Var2, i4, str3, null);
                    str4 = str4;
                    kgb2Var2 = kgb2Var2;
                    composerStartRestartGroup.updateRememberedValue(toyInfoPanelSectionsKt$RelatedVideoRow$1$1);
                    objRememberedValue = toyInfoPanelSectionsKt$RelatedVideoRow$1$1;
                }
                EffectsKt.LaunchedEffect(lValueOf, str4, (Function2) objRememberedValue, composerStartRestartGroup, (i5 >> 3) & 112);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(424004732);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifier2 = Modifier.Companion;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            bf50.a(companion2, composer2, measurePolicyColumnMeasurePolicy, composer2, currentCompositionLocalMap);
            Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion2, composer2, Integer.valueOf(iHashCode), composer2));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifier3 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
            MeasurePolicy measurePolicyA = pm3.a(10.0f, arrangement, companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
            Function0 constructor2 = companion2.getConstructor();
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
            bf50.a(companion2, composer3, measurePolicyA, composer3, currentCompositionLocalMap2);
            Updater.set-impl(composer3, modifierMaterializeModifier2, bh9.a(companion2, composer3, Integer.valueOf(iHashCode2), composer3));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifier4 = SizeKt.width-3ABfNKs(PaddingKt.padding-VpY3zN4$default(modifier2, 0.0f, Dp.constructor-impl(12.0f), 1, (Object) null), Dp.constructor-impl(167.0f));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
            Function0 constructor3 = companion2.getConstructor();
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
            bf50.a(companion2, composer4, measurePolicyMaybeCachedBoxMeasurePolicy, composer4, currentCompositionLocalMap3);
            Updater.set-impl(composer4, modifierMaterializeModifier3, bh9.a(companion2, composer4, Integer.valueOf(iHashCode3), composer4));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            String str5 = kgb2Var2.d;
            String str6 = kgb2Var2.e;
            ImmutableImageRequest immutableImageRequestB = p4k1.b(ContentScale.Companion, new ImageRequest(str5));
            Modifier modifierA = f6a.a(AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, (Object) null), 1.7777778f, false, 2, (Object) null), 4.0f);
            BiliTheme biliTheme = BiliTheme.INSTANCE;
            BiliImageKt.BiliImage(immutableImageRequestB, BackgroundKt.background-bw27NRU$default(modifierA, biliTheme.getColors(composerStartRestartGroup, 6).getBg3-0d7_KjU(), (Shape) null, 2, (Object) null), null, null, null, null, null, null, null, null, composerStartRestartGroup, 0, 1020);
            Composer composer5 = composerStartRestartGroup;
            if (kgb2Var2.f.length() > 0) {
                composer5.startReplaceGroup(-142477390);
                TextKt.Text-Nvy7gAk(kgb2Var2.f, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(f6a.a(PaddingKt.padding-3ABfNKs(boxScopeInstance.align(modifier2, companion.getTopEnd()), Dp.constructor-impl(4.0f)), 4.0f), biliTheme.getColors(composer5, 6).getBrand_pink-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(4.0f), Dp.constructor-impl(1.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, biliTheme.getTextStyle(composer5, 6).getT10(), composer5, 384, 0, 130040);
                composer5 = composer5;
                composer5.endReplaceGroup();
            } else {
                composer5.startReplaceGroup(-141865636);
                composer5.endReplaceGroup();
            }
            if (str6.length() > 0) {
                composer5.startReplaceGroup(-141787113);
                boolean z = biliTheme.getDayNightTheme(composer5, 6) == ThemeDayNight.Night;
                long sp = TextUnitKt.getSp(10);
                long sp2 = TextUnitKt.getSp(14);
                Color.Companion companion3 = Color.Companion;
                Composer composer6 = composer5;
                TextKt.Text-Nvy7gAk(str6, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(f6a.a(PaddingKt.padding-3ABfNKs(boxScopeInstance.align(modifier2, companion.getBottomEnd()), Dp.constructor-impl(4.0f)), 2.0f), Color.copy-wmQWz5c$default(companion3.getBlack-0d7_KjU(), z ? 0.75f : 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(4.0f), Dp.constructor-impl(1.0f)), companion3.getWhite-0d7_KjU(), (TextAutoSize) null, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), sp2, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer6, 24960, 48, 259048);
                composer5 = composer6;
                composer5.endReplaceGroup();
            } else {
                composer5.startReplaceGroup(-141013508);
                composer5.endReplaceGroup();
            }
            composer5.endNode();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, modifier2, 1.0f, false, 2, (Object) null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer5.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer5, modifierWeight$default);
            Function0 constructor4 = companion2.getConstructor();
            if (composer5.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                composer5.createNode(constructor4);
            } else {
                composer5.useNode();
            }
            Composer composer7 = Updater.constructor-impl(composer5);
            bf50.a(companion2, composer7, measurePolicyMaybeCachedBoxMeasurePolicy2, composer7, currentCompositionLocalMap4);
            Updater.set-impl(composer7, modifierMaterializeModifier4, bh9.a(companion2, composer7, Integer.valueOf(iHashCode4), composer7));
            Composer composer8 = composer5;
            TextKt.Text-Nvy7gAk(kgb2Var2.c, (Modifier) null, biliTheme.getColors(composer5, 6).getText1-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, biliTheme.getTextStyle(composer5, 6).getT14(), composer8, 0, 24960, 110586);
            composerStartRestartGroup = composer8;
            String str7 = kgb2Var2.h;
            if (str7 == null) {
                composerStartRestartGroup.startReplaceGroup(126564192);
                composerStartRestartGroup.endReplaceGroup();
                modifier = modifier2;
            } else {
                composerStartRestartGroup.startReplaceGroup(126564193);
                modifier = modifier2;
                b(BiliIconfont.INSTANCE.getUploader_name_square_line_500(composerStartRestartGroup, 6), str7, PaddingKt.padding-qDBjuR0$default(modifier, 0.0f, Dp.constructor-impl(62.0f), 0.0f, 0.0f, 13, (Object) null), composerStartRestartGroup, Painter.$stable | 384, 0);
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
            }
            String strStringResource = StringResourcesKt.stringResource(d6z.k(196), composerStartRestartGroup, 0);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            Long l = kgb2Var2.g;
            String strC = l != null ? kntr.base.localization.g.c(l.longValue(), 1, true) : null;
            if (strC != null) {
                listCreateListBuilder.add(strC + strStringResource);
            }
            String str8 = kgb2Var2.i;
            if (str8.length() <= 0) {
                str8 = null;
            }
            if (str8 != null) {
                listCreateListBuilder.add(str8);
                Unit unit2 = Unit.INSTANCE;
            }
            String strQ = CollectionsKt.q(CollectionsKt.build(listCreateListBuilder), " · ", (CharSequence) null, (CharSequence) null, 0, (Function1) null, 62);
            if (strQ.length() > 0) {
                composerStartRestartGroup.startReplaceGroup(127219378);
                b(BiliIconfont.INSTANCE.getPlaydata_square_line_500(composerStartRestartGroup, 6), strQ, PaddingKt.padding-qDBjuR0$default(modifier, 0.0f, Dp.constructor-impl(81.0f), 0.0f, 0.0f, 13, (Object) null), composerStartRestartGroup, Painter.$stable | 384, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(127452901);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            a(null, composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: h0x2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ToyInfoPanelSectionsKt.d(kgb2Var2, function0, str, str2, i, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0347  */
    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 17711, key = 1463231615, startOffset = 12914)
    @Composable
    public static final void e(final kntr.app.toy.core.b.a aVar, final kuw2 kuw2Var, String str, Composer composer, int i) {
        int i2;
        final int i3;
        Router router;
        boolean z;
        boolean z2;
        int i4;
        String str2;
        Composer composer2;
        String str3;
        String strB;
        final String str4 = str;
        Composer composerStartRestartGroup = composer.startRestartGroup(1463231615);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(kuw2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str4) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1463231615, i2, -1, "kntr.app.toy.ui.panel.ToyAuthorCard (ToyInfoPanelSections.kt:333)");
            }
            Router router2 = (Router) composerStartRestartGroup.consume(RouterKt.getLocalRouter());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = ibr1.b();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Map map = (Map) SnapshotStateKt.collectAsState(((SyncCenter) objRememberedValue).getRelationStates(), (CoroutineContext) null, (SnapshotMutationPolicy) null, composerStartRestartGroup, 0, 3).getValue();
            x0x2 x0x2VarB = aVar.b();
            long j = aVar.a;
            long j2 = aVar.h;
            Boolean bool = (Boolean) map.get(Long.valueOf(j2));
            boolean zBooleanValue = bool != null ? bool.booleanValue() : x0x2VarB.c;
            boolean z3 = j2 > 0 && !x0x2VarB.d;
            kntr.app.attention.ui.c cVarA = u850.a((RelationStatus) null, (Object) null, (Object) null, composerStartRestartGroup, 7);
            Long lValueOf = Long.valueOf(j2);
            Long lValueOf2 = Long.valueOf(j);
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zChanged = composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changedInstance(aVar) | ((i2 & 896) == 256) | composerStartRestartGroup.changed(zBooleanValue);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                boolean z4 = zBooleanValue;
                router = router2;
                z = z3;
                z2 = z4;
                ToyInfoPanelSectionsKt$ToyAuthorCard$1$1 toyInfoPanelSectionsKt$ToyAuthorCard$1$1 = new ToyInfoPanelSectionsKt$ToyAuthorCard$1$1(z, aVar, str4, z2, null);
                composerStartRestartGroup.updateRememberedValue(toyInfoPanelSectionsKt$ToyAuthorCard$1$1);
                objRememberedValue2 = toyInfoPanelSectionsKt$ToyAuthorCard$1$1;
            } else {
                z = z3;
                z2 = zBooleanValue;
                router = router2;
            }
            Router router3 = router;
            EffectsKt.LaunchedEffect(lValueOf, lValueOf2, boolValueOf, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(router3) | composerStartRestartGroup.changedInstance(aVar);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new hpp(4, router3, aVar);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function0 function0 = (Function0) objRememberedValue3;
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierA = f6a.a(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null), 0.0f, Dp.constructor-impl(12.0f), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(57.0f)), 4.0f);
            BiliTheme biliTheme = BiliTheme.INSTANCE;
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(modifierA, biliTheme.getColors(composerStartRestartGroup, 6).getBg2_float-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, 2, (Object) null);
            Alignment.Companion companion3 = Alignment.Companion;
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            Function0 constructor = companion4.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
            bf50.a(companion4, composer3, measurePolicyRowMeasurePolicy, composer3, currentCompositionLocalMap);
            Updater.set-impl(composer3, modifierMaterializeModifier, bh9.a(companion4, composer3, Integer.valueOf(iHashCode), composer3));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ImmutableImageRequest immutableImageRequestB = p4k1.b(ContentScale.Companion, new ImageRequest(aVar.j));
            Modifier modifierClip = ClipKt.clip(SizeKt.size-3ABfNKs(companion2, Dp.constructor-impl(36.0f)), RoundedCornerShapeKt.getCircleShape());
            boolean z5 = j2 > 0;
            boolean zChanged2 = composerStartRestartGroup.changed(function0);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new x92(function0, 10);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Modifier modifier2 = ClickableKt.clickable-oSLSa3U$default(modifierClip, z5, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) objRememberedValue4, 14, (Object) null);
            ComposableLambda composableLambdaComposableLambdaInstance = qp20.a;
            if (composableLambdaComposableLambdaInstance == null) {
                i4 = 0;
                composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1714012239, false, new id00(1));
                qp20.a = composableLambdaComposableLambdaInstance;
            } else {
                i4 = 0;
            }
            int i5 = i4;
            boolean z6 = z;
            boolean z7 = z2;
            BiliImageKt.BiliImage(immutableImageRequestB, modifier2, null, null, null, null, null, null, null, composableLambdaComposableLambdaInstance, composerStartRestartGroup, 805306368, 508);
            Modifier modifier3 = PaddingKt.padding-qDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8.0f), 0.0f, Dp.constructor-impl(16.0f), 0.0f, 10, (Object) null);
            boolean z8 = j2 > 0 ? 1 : i5;
            boolean zChanged3 = composerStartRestartGroup.changed(function0);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new y92(function0, 6);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Modifier modifier4 = ClickableKt.clickable-oSLSa3U$default(modifier3, z8, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) objRememberedValue5, 14, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.spacedBy-0680j_4(Dp.constructor-impl(4.0f)), companion3.getStart(), composerStartRestartGroup, 6);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i5));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
            Function0 constructor2 = companion4.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
            bf50.a(companion4, composer4, measurePolicyColumnMeasurePolicy, composer4, currentCompositionLocalMap2);
            Updater.set-impl(composer4, modifierMaterializeModifier2, bh9.a(companion4, composer4, Integer.valueOf(iHashCode2), composer4));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (kuw2Var == null || (str2 = kuw2Var.b) == null) {
                str2 = aVar.i;
            } else {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = aVar.i;
                }
            }
            String str5 = str2;
            TextStyle t14 = biliTheme.getTextStyle(composerStartRestartGroup, 6).getT14();
            long j3 = biliTheme.getColors(composerStartRestartGroup, 6).getText1-0d7_KjU();
            TextOverflow.Companion companion5 = TextOverflow.Companion;
            TextKt.Text-Nvy7gAk(str5, (Modifier) null, j3, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, companion5.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, t14, composerStartRestartGroup, 0, 24960, 110586);
            String strStringResource = StringResourcesKt.stringResource(u9z.k(404), composerStartRestartGroup, i5);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            if (kuw2Var != null && (strB = kntr.base.localization.g.b(kuw2Var.d, 1)) != null) {
                if (strB.length() <= 0) {
                    strB = null;
                }
                if (strB != null) {
                    listCreateListBuilder.add(strB + strStringResource);
                }
            }
            if (kuw2Var != null && (str3 = kuw2Var.e) != null) {
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 != null) {
                    listCreateListBuilder.add(str3);
                    Unit unit = Unit.INSTANCE;
                }
            }
            String strQ = CollectionsKt.q(CollectionsKt.build(listCreateListBuilder), "  ", (CharSequence) null, (CharSequence) null, 0, (Function1) null, 62);
            if (strQ.length() > 0) {
                TextKt.Text-Nvy7gAk(strQ, (Modifier) null, biliTheme.getColors(composerStartRestartGroup, 6).getText3-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, companion5.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, jqd0.a(composerStartRestartGroup, -354916340, biliTheme, composerStartRestartGroup, 6), composerStartRestartGroup, 0, 24960, 110586);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceGroup();
            } else {
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-354659319);
                composer2.endReplaceGroup();
            }
            composer2.endNode();
            if (z6) {
                composer2.startReplaceGroup(-1298706690);
                long j4 = aVar.h;
                Composer composer5 = composer2;
                i3 = i;
                str4 = str;
                FollowButtonKt.a(new mli0(j4, RelationSource.DYNAMIC_NORMAL, z7 ? RelationStatus.FOLLOW_HIM : RelationStatus.NO_RELATION, FollowStyle.SINGLE_EFFECTIVE, (PopupStyle) null, (FollowMenuAppearance) null, 13.0f, "toy.toy-detail-float.0.0", str, (String) null, (String) null, aVar.i, MapsKt.mapOf(new Pair[]{TuplesKt.to("from_spmid", str == null ? "" : str), TuplesKt.to("spmid", "toy.toy-detail-float.0.0"), TuplesKt.to("mid", String.valueOf(j4)), TuplesKt.to("avid", aVar.k), TuplesKt.to("cid", String.valueOf(j))}), 55536), cVarA, (Modifier) null, SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(companion2, Dp.constructor-impl(56.0f)), Dp.constructor-impl(24.0f)), (kji0) null, (ToastGravity) null, false, (Shape) null, PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(2.0f), 0.0f, 2, (Object) null), (TextStyle) null, (Dp) null, (Function0) null, (Function1) null, (Function0) null, (Function1) null, (Function1) null, (Function1) null, composer5, 100666376, 0, 130804);
                composerStartRestartGroup = composer5;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                str4 = str;
                composerStartRestartGroup = composer2;
                i3 = i;
                composerStartRestartGroup.startReplaceGroup(-1297475649);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i3 = i;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: c0x2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags(i3 | 1);
                    ToyInfoPanelSectionsKt.e(aVar, kuw2Var, str4, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 10425, key = -1946140735, startOffset = 8720)
    @Composable
    public static final void f(final kntr.app.toy.core.b.a aVar, final x0x2 x0x2Var, final String str, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1946140735);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(x0x2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1946140735, i2, -1, "kntr.app.toy.ui.panel.ToyBasicInfo (ToyInfoPanelSections.kt:209)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f));
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVertical = arrangement.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVertical, companion2.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            bf50.a(companion3, composer2, measurePolicyRowMeasurePolicy, composer2, currentCompositionLocalMap);
            Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion3, composer2, Integer.valueOf(iHashCode), composer2));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str2 = aVar.e;
            if (str2.length() == 0) {
                str2 = aVar.d;
            }
            pvw2.a(Dp.constructor-impl(60.0f), Dp.constructor-impl(6.0f), 3120, composerStartRestartGroup, null, str2);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.spacedBy-0680j_4(Dp.constructor-impl(6.0f)), companion2.getStart(), composerStartRestartGroup, 6);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0 constructor2 = companion3.getConstructor();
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
            String str3 = aVar.b;
            long sp = TextUnitKt.getSp(18);
            FontWeight medium = FontWeight.Companion.getMedium();
            long sp2 = TextUnitKt.getSp(25);
            BiliTheme biliTheme = BiliTheme.INSTANCE;
            long j = biliTheme.getColors(composerStartRestartGroup, 6).getText1-0d7_KjU();
            TextOverflow.Companion companion4 = TextOverflow.Companion;
            TextKt.Text-Nvy7gAk(str3, (Modifier) null, j, (TextAutoSize) null, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp2, companion4.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 1597440, 25008, 239530);
            composerStartRestartGroup = composerStartRestartGroup;
            String strStringResource = StringResourcesKt.stringResource(d6z.k(194), composerStartRestartGroup, 0);
            int i3 = x0x2Var.e;
            String strB = i3 <= 0 ? "" : kntr.base.localization.g.b(i3, 1);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            if (strB.length() > 0 && str.length() > 0) {
                listCreateListBuilder.add(strB.concat(str));
            }
            long j2 = aVar.p;
            Long lValueOf = Long.valueOf(j2);
            if (j2 <= 0) {
                lValueOf = null;
            }
            String strC = lValueOf != null ? s870.c(lValueOf.longValue()) : null;
            if (strC == null) {
                strC = "";
            }
            if (strC.length() <= 0) {
                strC = null;
            }
            if (strC != null) {
                listCreateListBuilder.add(strStringResource + strC);
                Unit unit = Unit.INSTANCE;
            }
            String strQ = CollectionsKt.q(CollectionsKt.build(listCreateListBuilder), "  ", (CharSequence) null, (CharSequence) null, 0, (Function1) null, 62);
            if (strQ.length() > 0) {
                TextKt.Text-Nvy7gAk(strQ, (Modifier) null, biliTheme.getColors(composerStartRestartGroup, 6).getText3-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, companion4.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, jqd0.a(composerStartRestartGroup, 610724138, biliTheme, composerStartRestartGroup, 6), composerStartRestartGroup, 0, 24960, 110586);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(610981159);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (sg8.c(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i4 = 1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: u7f
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = i4;
                    int i6 = i;
                    Object obj3 = str;
                    Object obj4 = x0x2Var;
                    Object obj5 = aVar;
                    switch (i5) {
                        case FacialError.CODE_SUCCESS /* 0 */:
                            ((Integer) obj2).getClass();
                            h.a((Banner.c) obj5, (Modifier) obj4, (Function2) obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i6 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            ToyInfoPanelSectionsKt.f((b.a) obj5, (x0x2) obj4, (String) obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i6 | 1));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 29435, key = -1321288561, startOffset = 27778)
    @Composable
    public static final void g(final ivw2 ivw2Var, final String str, final Function0 function0, final Modifier modifier, final String str2, final String str3, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1321288561);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ivw2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 131072 : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1321288561, i2, -1, "kntr.app.toy.ui.panel.ToyGridCell (ToyInfoPanelSections.kt:732)");
            }
            if (str2 != null) {
                composerStartRestartGroup.startReplaceGroup(867971934);
                Long lValueOf = Long.valueOf(ivw2Var.a);
                boolean zChangedInstance = ((57344 & i2) == 16384) | composerStartRestartGroup.changedInstance(ivw2Var) | ((458752 & i2) == 131072);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new ToyInfoPanelSectionsKt$ToyGridCell$1$1(ivw2Var, str2, str3, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                EffectsKt.LaunchedEffect(lValueOf, str2, (Function2) objRememberedValue, composerStartRestartGroup, (i2 >> 9) & 112);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(868207379);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), 0.0f, Dp.constructor-impl(8.0f), 1, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
            bf50.a(companion, composer3, measurePolicyColumnMeasurePolicy, composer3, currentCompositionLocalMap);
            Updater.set-impl(composer3, modifierMaterializeModifier, bh9.a(companion, composer3, Integer.valueOf(iHashCode), composer3));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ImmutableImageRequest immutableImageRequestB = p4k1.b(ContentScale.Companion, new ImageRequest(ivw2Var.c));
            Modifier.Companion companion2 = Modifier.Companion;
            BiliImageKt.BiliImage(immutableImageRequestB, f6a.a(SizeKt.size-3ABfNKs(companion2, Dp.constructor-impl(56.0f)), 4.0f), null, null, null, null, null, null, null, null, composerStartRestartGroup, 0, 1020);
            String str4 = ivw2Var.b;
            BiliTheme biliTheme = BiliTheme.INSTANCE;
            TextStyle t13 = biliTheme.getTextStyle(composerStartRestartGroup, 6).getT13();
            long j = biliTheme.getColors(composerStartRestartGroup, 6).getText1-0d7_KjU();
            TextOverflow.Companion companion3 = TextOverflow.Companion;
            int i3 = companion3.getEllipsis-gIe3tQ8();
            TextAlign.Companion companion4 = TextAlign.Companion;
            TextKt.Text-Nvy7gAk(str4, SizeKt.width-3ABfNKs(PaddingKt.padding-qDBjuR0$default(companion2, 0.0f, Dp.constructor-impl(6.0f), 0.0f, Dp.constructor-impl(2.0f), 5, (Object) null), Dp.constructor-impl(75.0f)), j, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(companion4.getCenter-e0LSkKk()), 0L, i3, false, 1, 0, (Function1) null, t13, composerStartRestartGroup, 48, 24960, 109560);
            composer2 = composerStartRestartGroup;
            Integer num = ivw2Var.f;
            String strB = num != null ? kntr.base.localization.g.b(num.intValue(), 1) : null;
            if (strB == null || str.length() <= 0) {
                strB = null;
            }
            if (strB == null) {
                composer2.startReplaceGroup(-647988877);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-647988876);
                TextKt.Text-Nvy7gAk(strB + str, SizeKt.width-3ABfNKs(companion2, Dp.constructor-impl(75.0f)), biliTheme.getColors(composer2, 6).getText3-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(companion4.getCenter-e0LSkKk()), 0L, companion3.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, biliTheme.getTextStyle(composer2, 6).getT11(), composer2, 48, 24960, 109560);
                composer2 = composer2;
                composer2.endReplaceGroup();
            }
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: g0x2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ToyInfoPanelSectionsKt.g(ivw2Var, str, function0, modifier, str2, str3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 8400, key = 921831591, startOffset = 3293)
    @Composable
    public static final void h(final kntr.app.toy.core.b.a aVar, final kntr.app.toy.core.h hVar, final kntr.app.toy.core.h hVar2, final kntr.app.toy.core.h hVar3, final kuw2 kuw2Var, final x0x2 x0x2Var, final String str, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, final String str2, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Composer composer2;
        Composer composer3;
        Composer composerStartRestartGroup = composer.startRestartGroup(921831591);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(aVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(hVar) : composerStartRestartGroup.changedInstance(hVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerStartRestartGroup.changed(hVar2) : composerStartRestartGroup.changedInstance(hVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(hVar3) : composerStartRestartGroup.changedInstance(hVar3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(kuw2Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(x0x2Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(function3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function5) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
        }
        int i5 = i4;
        boolean z = false;
        if (composerStartRestartGroup.shouldExecute(((i3 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(921831591, i3, i5, "kntr.app.toy.ui.panel.ToyIntroTab (ToyInfoPanelSections.kt:88)");
            }
            final Router router = (Router) composerStartRestartGroup.consume(RouterKt.getLocalRouter());
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1312191262, 6, -1, "kntr.app.toy.ui.panel.platformNavigationBarsPadding (ToyPanelNavigationBarsPadding.android.kt:7)");
            }
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(modifierFillMaxWidth$default);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, a, 7, (Object) null);
            boolean zChangedInstance = ((i5 & 896) == 256) | composerStartRestartGroup.changedInstance(aVar) | composerStartRestartGroup.changedInstance(x0x2Var) | ((3670016 & i3) == 1048576) | ((29360128 & i3) == 8388608) | ((234881024 & i3) == 67108864) | ((1879048192 & i3) == 536870912) | ((i5 & 14) == 4) | composerStartRestartGroup.changedInstance(kuw2Var) | ((i5 & 7168) == 2048) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(hVar))) | ((i5 & 112) == 32) | composerStartRestartGroup.changedInstance(router) | ((i3 & 896) == 256 || ((i3 & 512) != 0 && composerStartRestartGroup.changedInstance(hVar2)));
            if ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && composerStartRestartGroup.changedInstance(hVar3))) {
                z = true;
            }
            boolean z2 = zChangedInstance | z;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                Function1 function6 = new Function1() { // from class: wzw2
                    /* JADX WARN: Code duplicated, block: B:14:0x00b4  */
                    /* JADX WARN: Code duplicated, block: B:26:0x0112  */
                    public final Object invoke(Object obj) {
                        Router router2;
                        String str3;
                        final Router router3;
                        LazyListScope lazyListScope = (LazyListScope) obj;
                        final b.a aVar2 = aVar;
                        final x0x2 x0x2Var2 = x0x2Var;
                        final String str4 = str;
                        LazyListScope.item$default(lazyListScope, "basic", (Object) null, ComposableLambdaKt.composableLambdaInstance(-307906066, true, new Function3() { // from class: j0x2
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                Composer composer4 = (Composer) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                if (composer4.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-307906066, iIntValue, -1, "kntr.app.toy.ui.panel.ToyIntroTab.<anonymous>.<anonymous>.<anonymous> (ToyInfoPanelSections.kt:100)");
                                    }
                                    ToyInfoPanelSectionsKt.f(aVar2, x0x2Var2, str4, composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                } else {
                                    composer4.skipToGroupEnd();
                                }
                                return Unit.INSTANCE;
                            }
                        }), 2, (Object) null);
                        final Function0 function7 = function0;
                        final Function0 function8 = function1;
                        final Function0 function9 = function2;
                        final Function0 function10 = function3;
                        LazyListScope.item$default(lazyListScope, "interaction", (Object) null, ComposableLambdaKt.composableLambdaInstance(-604009691, true, new Function3() { // from class: k0x2
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                Composer composer4 = (Composer) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                if (composer4.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-604009691, iIntValue, -1, "kntr.app.toy.ui.panel.ToyIntroTab.<anonymous>.<anonymous>.<anonymous> (ToyInfoPanelSections.kt:103)");
                                    }
                                    ToyInfoPanelSectionsKt.j(x0x2Var2, function7, function8, function9, function10, composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                } else {
                                    composer4.skipToGroupEnd();
                                }
                                return Unit.INSTANCE;
                            }
                        }), 2, (Object) null);
                        final kuw2 kuw2Var2 = kuw2Var;
                        final String str5 = str2;
                        LazyListScope.item$default(lazyListScope, "author", (Object) null, ComposableLambdaKt.composableLambdaInstance(1556546854, true, new Function3() { // from class: l0x2
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                Composer composer4 = (Composer) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                if (composer4.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1556546854, iIntValue, -1, "kntr.app.toy.ui.panel.ToyIntroTab.<anonymous>.<anonymous>.<anonymous> (ToyInfoPanelSections.kt:112)");
                                    }
                                    ToyInfoPanelSectionsKt.e(aVar2, kuw2Var2, str5, composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                } else {
                                    composer4.skipToGroupEnd();
                                }
                                return Unit.INSTANCE;
                            }
                        }), 2, (Object) null);
                        kntr.app.toy.core.h hVar4 = hVar;
                        kntr.app.toy.core.h.c cVar = hVar4 instanceof kntr.app.toy.core.h.c ? (kntr.app.toy.core.h.c) hVar4 : null;
                        Router router4 = router;
                        if (cVar == null) {
                            router2 = router4;
                        } else {
                            final kntr.app.toy.core.h.c cVar2 = !cVar.a.isEmpty() ? cVar : null;
                            if (cVar2 != null) {
                                final Function0 function11 = function4;
                                LazyListScope.item$default(lazyListScope, "related_header", (Object) null, ComposableLambdaKt.composableLambdaInstance(-958611956, true, new Function3() { // from class: m0x2
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        Composer composer4 = (Composer) obj3;
                                        int iIntValue = ((Integer) obj4).intValue();
                                        if (composer4.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-958611956, iIntValue, -1, "kntr.app.toy.ui.panel.ToyIntroTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ToyInfoPanelSections.kt:118)");
                                            }
                                            String strStringResource = StringResourcesKt.stringResource(d6z.k(187), composer4, 0);
                                            b.a aVar3 = aVar2;
                                            boolean zChangedInstance2 = composer4.changedInstance(aVar3);
                                            Function0 function12 = function11;
                                            boolean zChanged = zChangedInstance2 | composer4.changed(function12);
                                            Object objRememberedValue2 = composer4.rememberedValue();
                                            if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                                                objRememberedValue2 = new csz0(1, aVar3, function12);
                                                composer4.updateRememberedValue(objRememberedValue2);
                                            }
                                            if (!cVar2.c) {
                                                objRememberedValue2 = null;
                                            }
                                            ToyInfoPanelSectionsKt.l(strStringResource, (Function0) objRememberedValue2, composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        } else {
                                            composer4.skipToGroupEnd();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }), 2, (Object) null);
                                List<T> list = cVar2.a;
                                na2 na2Var = new na2(2);
                                int size = list.size();
                                q0x2 q0x2Var = new q0x2(na2Var, list);
                                r0x2 r0x2Var = new r0x2(list);
                                s0x2 s0x2Var = new s0x2(list, aVar2, cVar2, str5, router4);
                                router2 = router4;
                                str5 = str5;
                                aVar2 = aVar2;
                                lazyListScope.items(size, q0x2Var, r0x2Var, ComposableLambdaKt.composableLambdaInstance(802480018, true, s0x2Var));
                            } else {
                                router2 = router4;
                            }
                        }
                        kntr.app.toy.core.h hVar5 = hVar2;
                        kntr.app.toy.core.h.c cVar3 = hVar5 instanceof kntr.app.toy.core.h.c ? (kntr.app.toy.core.h.c) hVar5 : null;
                        if (cVar3 == null) {
                            str3 = str4;
                            router3 = router2;
                        } else {
                            final kntr.app.toy.core.h.c cVar4 = !cVar3.a.isEmpty() ? cVar3 : null;
                            if (cVar4 != null) {
                                final Function0 function12 = function5;
                                LazyListScope.item$default(lazyListScope, "author_toys_header", (Object) null, ComposableLambdaKt.composableLambdaInstance(1132855235, true, new Function3() { // from class: n0x2
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        Composer composer4 = (Composer) obj3;
                                        int iIntValue = ((Integer) obj4).intValue();
                                        if (composer4.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1132855235, iIntValue, -1, "kntr.app.toy.ui.panel.ToyIntroTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ToyInfoPanelSections.kt:143)");
                                            }
                                            String strStringResource = StringResourcesKt.stringResource(d6z.k(188), composer4, 0);
                                            b.a aVar3 = aVar2;
                                            boolean zChangedInstance2 = composer4.changedInstance(aVar3);
                                            Function0 function13 = function12;
                                            boolean zChanged = zChangedInstance2 | composer4.changed(function13);
                                            Object objRememberedValue2 = composer4.rememberedValue();
                                            if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                                                objRememberedValue2 = new n2w(3, aVar3, function13);
                                                composer4.updateRememberedValue(objRememberedValue2);
                                            }
                                            if (!cVar4.c) {
                                                objRememberedValue2 = null;
                                            }
                                            ToyInfoPanelSectionsKt.l(strStringResource, (Function0) objRememberedValue2, composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        } else {
                                            composer4.skipToGroupEnd();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }), 2, (Object) null);
                                List<T> list2 = cVar4.a;
                                k3p1 k3p1Var = new k3p1(1);
                                int size2 = list2.size();
                                t0x2 t0x2Var = new t0x2(k3p1Var, list2);
                                u0x2 u0x2Var = new u0x2(list2);
                                kntr.app.toy.core.h.c cVar5 = cVar4;
                                Router router5 = router2;
                                b.a aVar3 = aVar2;
                                v0x2 v0x2Var = new v0x2(list2, aVar3, cVar5, str4, str5, router5);
                                router3 = router5;
                                str3 = str4;
                                aVar2 = aVar3;
                                lazyListScope.items(size2, t0x2Var, u0x2Var, ComposableLambdaKt.composableLambdaInstance(802480018, true, v0x2Var));
                            } else {
                                str3 = str4;
                                router3 = router2;
                            }
                        }
                        kntr.app.toy.core.h hVar6 = hVar3;
                        kntr.app.toy.core.h.c cVar6 = hVar6 instanceof kntr.app.toy.core.h.c ? (kntr.app.toy.core.h.c) hVar6 : null;
                        if (cVar6 != null) {
                            kntr.app.toy.core.h.c cVar7 = cVar6.a.isEmpty() ? null : cVar6;
                            if (cVar7 != null) {
                                LazyListScope.item$default(lazyListScope, "plaza_header", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1001555516, true, new Function3() { // from class: xzw2
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        Composer composer4 = (Composer) obj3;
                                        int iIntValue = ((Integer) obj4).intValue();
                                        if (composer4.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1001555516, iIntValue, -1, "kntr.app.toy.ui.panel.ToyIntroTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ToyInfoPanelSections.kt:169)");
                                            }
                                            String strStringResource = StringResourcesKt.stringResource(d6z.k(192), composer4, 0);
                                            final b.a aVar4 = aVar2;
                                            boolean zChangedInstance2 = composer4.changedInstance(aVar4);
                                            final Router router6 = router3;
                                            boolean zChangedInstance3 = zChangedInstance2 | composer4.changedInstance(router6);
                                            Object objRememberedValue2 = composer4.rememberedValue();
                                            if (zChangedInstance3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                                                final int i6 = 2;
                                                objRememberedValue2 = new Function0() { // from class: whb
                                                    public final Object invoke() {
                                                        int i7 = i6;
                                                        Object obj5 = router6;
                                                        Object obj6 = aVar4;
                                                        switch (i7) {
                                                            case FacialError.CODE_SUCCESS /* 0 */:
                                                                Function0 function13 = (Function0) obj5;
                                                                if (!(((a) obj6) instanceof a.a)) {
                                                                    function13.invoke();
                                                                }
                                                                break;
                                                            case 1:
                                                                int i8 = MallAddressManagerActivity.r1;
                                                                BLRouter.routeTo(new RouteRequest.Builder(Uri.parse("bilibili://game_center/add_address")).extras(new g28((UserAddressBean) obj5, 2)).build(), (MallAddressManagerActivity) obj6);
                                                                break;
                                                            case 2:
                                                                IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy-detail-float.profile.hot-toys-more.click", jl9.a(((b.a) obj6).a, "from_toy_id"), (IPlatformNeuron.PageType) null, 8, (Object) null);
                                                                ((Router) obj5).launch(UrisKt.toUri(ToyInfoPanelSectionsKt.m(lvw2.a().g, "toy.toy-detail-float.profile.hot-toys-more")));
                                                                break;
                                                            default:
                                                                ((Function1) obj6).invoke(((t3j1) obj5).f);
                                                                break;
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                };
                                                composer4.updateRememberedValue(objRememberedValue2);
                                            }
                                            ToyInfoPanelSectionsKt.l(strStringResource, (Function0) objRememberedValue2, composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        } else {
                                            composer4.skipToGroupEnd();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }), 2, (Object) null);
                                final b.a aVar4 = aVar2;
                                final String str6 = str3;
                                final String str7 = str5;
                                final kntr.app.toy.core.h.c cVar8 = cVar7;
                                final Router router6 = router3;
                                LazyListScope.item$default(lazyListScope, "plaza_grid", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1043449349, true, new Function3() { // from class: yzw2
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        Composer composer4 = (Composer) obj3;
                                        int iIntValue = ((Integer) obj4).intValue();
                                        if (composer4.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1043449349, iIntValue, -1, "kntr.app.toy.ui.panel.ToyIntroTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ToyInfoPanelSections.kt:178)");
                                            }
                                            List<T> list3 = cVar8.a;
                                            final b.a aVar5 = aVar4;
                                            boolean zChangedInstance2 = composer4.changedInstance(aVar5);
                                            final String str8 = str7;
                                            boolean zChanged = zChangedInstance2 | composer4.changed(str8);
                                            final Router router7 = router6;
                                            boolean zChangedInstance3 = zChanged | composer4.changedInstance(router7);
                                            Object objRememberedValue2 = composer4.rememberedValue();
                                            if (zChangedInstance3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                                                objRememberedValue2 = new Function1() { // from class: a0x2
                                                    public final Object invoke(Object obj5) {
                                                        ivw2 ivw2Var = (ivw2) obj5;
                                                        String strValueOf = String.valueOf(ivw2Var.a);
                                                        String strValueOf2 = String.valueOf(aVar5.a);
                                                        Pair pair = TuplesKt.to("toy_id", strValueOf);
                                                        Pair pair2 = TuplesKt.to("from_toy_id", strValueOf2);
                                                        String str9 = str8;
                                                        if (str9 == null) {
                                                            str9 = "";
                                                        }
                                                        IPlatformNeuron.reportClick$default(KNeuron.INSTANCE, false, "toy.toy-detail-float.profile.hot-toy.click", MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("from_spmid", str9)}), (IPlatformNeuron.PageType) null, 8, (Object) null);
                                                        router7.launch(UrisKt.toUri(ToyInfoPanelSectionsKt.m(ivw2Var.e, "toy.toy-detail-float.profile.hot-toy")));
                                                        return Unit.INSTANCE;
                                                    }
                                                };
                                                composer4.updateRememberedValue(objRememberedValue2);
                                            }
                                            ToyInfoPanelSectionsKt.k(list3, str6, (Function1) objRememberedValue2, String.valueOf(aVar5.a), str8, composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        } else {
                                            composer4.skipToGroupEnd();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }), 2, (Object) null);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                composer3 = composerStartRestartGroup;
                composer3.updateRememberedValue(function6);
                objRememberedValue = function6;
            } else {
                composer3 = composerStartRestartGroup;
            }
            Composer composer4 = composer3;
            LazyDslKt.LazyColumn(modifierNavigationBarsPadding, (LazyListState) null, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (LazyLayoutCacheWindow) null, (Function1) objRememberedValue, composer4, 384, 0, 1018);
            composer2 = composer4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: b0x2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags(i | 1);
                    int iUpdateChangedFlags2 = RecomposeScopeImplKt.updateChangedFlags(i2);
                    ToyInfoPanelSectionsKt.h(aVar, hVar, hVar2, hVar3, kuw2Var, x0x2Var, str, function0, function1, function2, function3, function4, function5, str2, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 26512, key = 2066223399, startOffset = 24088)
    @Composable
    public static final void i(final ivw2 ivw2Var, final String str, final Function0 function0, final String str2, final String str3, final int i, Composer composer, final int i2) {
        int i3;
        String str4;
        char c;
        Composer composerStartRestartGroup = composer.startRestartGroup(2066223399);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(ivw2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            str4 = str3;
            i3 |= composerStartRestartGroup.changed(str4) ? 16384 : 8192;
        } else {
            str4 = str3;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 131072 : 65536;
        }
        int i4 = i3;
        if (composerStartRestartGroup.shouldExecute((74899 & i4) != 74898, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2066223399, i4, -1, "kntr.app.toy.ui.panel.ToyListRow (ToyInfoPanelSections.kt:622)");
            }
            if (str2 != null) {
                composerStartRestartGroup.startReplaceGroup(-609793474);
                c = 6;
                Long lValueOf = Long.valueOf(ivw2Var.a);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(ivw2Var) | ((i4 & 7168) == 2048) | ((458752 & i4) == 131072) | ((57344 & i4) == 16384);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    ToyInfoPanelSectionsKt$ToyListRow$1$1 toyInfoPanelSectionsKt$ToyListRow$1$1 = new ToyInfoPanelSectionsKt$ToyListRow$1$1(ivw2Var, str2, i, str4, null);
                    composerStartRestartGroup.updateRememberedValue(toyInfoPanelSectionsKt$ToyListRow$1$1);
                    objRememberedValue = toyInfoPanelSectionsKt$ToyListRow$1$1;
                }
                EffectsKt.LaunchedEffect(lValueOf, str2, (Function2) objRememberedValue, composerStartRestartGroup, (i4 >> 6) & 112);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                c = 6;
                composerStartRestartGroup.startReplaceGroup(-609519589);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier.Companion companion = Modifier.Companion;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            bf50.a(companion3, composer2, measurePolicyColumnMeasurePolicy, composer2, currentCompositionLocalMap);
            Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion3, composer2, Integer.valueOf(iHashCode), composer2));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifier = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(8.0f));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getCenterVertically(), composerStartRestartGroup, 48);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            Function0 constructor2 = companion3.getConstructor();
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
            bf50.a(companion3, composer3, measurePolicyRowMeasurePolicy, composer3, currentCompositionLocalMap2);
            Updater.set-impl(composer3, modifierMaterializeModifier2, bh9.a(companion3, composer3, Integer.valueOf(iHashCode2), composer3));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            pvw2.a(Dp.constructor-impl(60.0f), Dp.constructor-impl(8.0f), 3120, composerStartRestartGroup, null, ivw2Var.c);
            Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(10.0f), 0.0f, Dp.constructor-impl(16.0f), 0.0f, 10, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.spacedBy-0680j_4(Dp.constructor-impl(4.0f)), companion2.getStart(), composerStartRestartGroup, 6);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
            Function0 constructor3 = companion3.getConstructor();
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
            bf50.a(companion3, composer4, measurePolicyColumnMeasurePolicy2, composer4, currentCompositionLocalMap3);
            Updater.set-impl(composer4, modifierMaterializeModifier3, bh9.a(companion3, composer4, Integer.valueOf(iHashCode3), composer4));
            String str5 = ivw2Var.b;
            BiliTheme biliTheme = BiliTheme.INSTANCE;
            TextKt.Text-Nvy7gAk(str5, (Modifier) null, biliTheme.getColors(composerStartRestartGroup, 6).getText1-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, biliTheme.getTextStyle(composerStartRestartGroup, 6).getT14(), composerStartRestartGroup, 0, 24960, 110586);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            String str6 = ivw2Var.d;
            if (str6.length() <= 0) {
                str6 = null;
            }
            if (str6 != null) {
                listCreateListBuilder.add(str6);
            }
            Integer num = ivw2Var.f;
            String strB = num != null ? kntr.base.localization.g.b(num.intValue(), 1) : null;
            if (strB != null) {
                if (str.length() <= 0) {
                    strB = null;
                }
                if (strB != null) {
                    listCreateListBuilder.add(strB.concat(str));
                    Unit unit = Unit.INSTANCE;
                }
            }
            String strQ = CollectionsKt.q(CollectionsKt.build(listCreateListBuilder), "  ", (CharSequence) null, (CharSequence) null, 0, (Function1) null, 62);
            if (strQ.length() > 0) {
                composerStartRestartGroup.startReplaceGroup(-804400235);
                b(BiliIconfont.INSTANCE.getUploader_name_square_line_500(composerStartRestartGroup, 6), strQ, null, composerStartRestartGroup, Painter.$stable, 4);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-804225333);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(d6z.k(193), composerStartRestartGroup, 0), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(wet.a(99.0f, companion), biliTheme.getColors(composerStartRestartGroup, 6).getBrand_pink_thin-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.5f), Dp.constructor-impl(3.0f)), biliTheme.getColors(composerStartRestartGroup, 6).getBrand_pink-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, biliTheme.getTextStyle(composerStartRestartGroup, 6).getT13(), composerStartRestartGroup, 0, 0, 131064);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            a(null, composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: i0x2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ToyInfoPanelSectionsKt.i(ivw2Var, str, function0, str2, str3, i, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 12062, key = 1100173163, startOffset = 10490)
    @Composable
    public static final void j(final x0x2 x0x2Var, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Composer composer, final int i) {
        int i2;
        boolean z;
        String strB;
        BiliTheme biliTheme;
        long jA;
        long jA2;
        dfc0 dfc0Var = x0x2Var.f;
        Composer composerStartRestartGroup = composer.startRestartGroup(1100173163);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(x0x2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 16384 : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1100173163, i2, -1, "kntr.app.toy.ui.panel.ToyPanelInteractionRow (ToyInfoPanelSections.kt:261)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            bf50.a(companion2, composer2, measurePolicyRowMeasurePolicy, composer2, currentCompositionLocalMap);
            Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion2, composer2, Integer.valueOf(iHashCode), composer2));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            BiliIconfont biliIconfont = BiliIconfont.INSTANCE;
            Painter hand_thumbsup_fill_500 = biliIconfont.getHand_thumbsup_fill_500(composerStartRestartGroup, 6);
            int i3 = dfc0Var.a;
            if (i3 <= 0) {
                strB = "0";
                z = true;
            } else {
                z = true;
                strB = kntr.base.localization.g.b(i3, 1);
            }
            if (x0x2Var.a) {
                composerStartRestartGroup.startReplaceGroup(616811569);
                biliTheme = BiliTheme.INSTANCE;
                jA = ul9.a(biliTheme, composerStartRestartGroup, 6);
            } else {
                composerStartRestartGroup.startReplaceGroup(616812625);
                biliTheme = BiliTheme.INSTANCE;
                jA = biliTheme.getColors(composerStartRestartGroup, 6).getGraph_icon-0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            }
            String str = strB;
            long j = jA;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, (Object) null);
            int i4 = Painter.$stable;
            BiliTheme biliTheme2 = biliTheme;
            c(hand_thumbsup_fill_500, str, j, function0, modifierWeight$default, composerStartRestartGroup, i4 | ((i2 << 6) & 7168));
            Painter bubble_comment_fill_500 = biliIconfont.getBubble_comment_fill_500(composerStartRestartGroup, 6);
            int i5 = dfc0Var.b;
            c(bubble_comment_fill_500, i5 <= 0 ? "0" : kntr.base.localization.g.b(i5, 1), biliTheme2.getColors(composerStartRestartGroup, 6).getGraph_icon-0d7_KjU(), function3, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, i4 | ((i2 >> 3) & 7168));
            Painter star_favorite_fill_500 = biliIconfont.getStar_favorite_fill_500(composerStartRestartGroup, 6);
            int i6 = dfc0Var.c;
            String strB2 = i6 <= 0 ? "0" : kntr.base.localization.g.b(i6, 1);
            if (x0x2Var.b) {
                jA2 = vv43.a(composerStartRestartGroup, 616831345, biliTheme2, composerStartRestartGroup, 6);
            } else {
                composerStartRestartGroup.startReplaceGroup(616832401);
                jA2 = biliTheme2.getColors(composerStartRestartGroup, 6).getGraph_icon-0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            }
            c(star_favorite_fill_500, strB2, jA2, function1, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, i4 | ((i2 << 3) & 7168));
            Painter arrow_share_fill_500 = biliIconfont.getArrow_share_fill_500(composerStartRestartGroup, 6);
            int i7 = dfc0Var.d;
            c(arrow_share_fill_500, i7 > 0 ? kntr.base.localization.g.b(i7, 1) : "0", biliTheme2.getColors(composerStartRestartGroup, 6).getGraph_icon-0d7_KjU(), function2, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, i4 | (i2 & 7168));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: d0x2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ToyInfoPanelSectionsKt.j(x0x2Var, function0, function1, function2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 27756, key = -908852316, startOffset = 26671)
    @Composable
    public static final void k(final List list, final String str, final Function1 function1, final String str2, final String str3, Composer composer, final int i) {
        boolean z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-908852316);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? composerStartRestartGroup.changed(list) : composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        String str4 = str;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        String str5 = str2;
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str5) ? 2048 : 1024;
        }
        String str6 = str3;
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(str6) ? 16384 : 8192;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-908852316, i2, -1, "kntr.app.toy.ui.panel.ToyPlazaGrid (ToyInfoPanelSections.kt:695)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            bf50.a(companion, composer2, measurePolicyColumnMeasurePolicy, composer2, currentCompositionLocalMap);
            Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion, composer2, Integer.valueOf(iHashCode), composer2));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(977049823);
            for (List<ivw2> list2 : CollectionsKt.chunked(list, 4)) {
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i3, (Object) null);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
                ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                Function0 constructor2 = companion2.getConstructor();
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
                bf50.a(companion2, composer3, measurePolicyRowMeasurePolicy, composer3, currentCompositionLocalMap2);
                Updater.set-impl(composer3, modifierMaterializeModifier2, bh9.a(companion2, composer3, Integer.valueOf(iHashCode2), composer3));
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-544382385);
                for (ivw2 ivw2Var : list2) {
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    boolean zChangedInstance = ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(ivw2Var);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        z = true;
                        objRememberedValue = new gms(1, ivw2Var, function1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        z = true;
                    }
                    int i4 = i2 << 3;
                    g(ivw2Var, str4, (Function0) objRememberedValue, modifierWeight$default, str5, str6, composerStartRestartGroup, (i2 & 112) | (i4 & 57344) | (i4 & 458752));
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                }
                int iA = jvw.a(-544368613, 4, composerStartRestartGroup, list2);
                for (int i5 = 0; i5 < iA; i5++) {
                    BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                str4 = str;
                str5 = str2;
                str6 = str3;
                i3 = 1;
            }
            if (dh9.c(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: f0x2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ToyInfoPanelSectionsKt.k(list, str, function1, str2, str3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(endOffset = 18986, key = -733416895, startOffset = 17792)
    @Composable
    public static final void l(String str, Function0<Unit> function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-733416895);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-733416895, i2, -1, "kntr.app.toy.ui.panel.ToySectionHeader (ToyInfoPanelSections.kt:446)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifier = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(24.0f), Dp.constructor-impl(12.0f), Dp.constructor-impl(4.0f));
            Alignment.Companion companion2 = Alignment.Companion;
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            bf50.a(companion3, composer2, measurePolicyRowMeasurePolicy, composer2, currentCompositionLocalMap);
            Updater.set-impl(composer2, modifierMaterializeModifier, bh9.a(companion3, composer2, Integer.valueOf(iHashCode), composer2));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            BiliTheme biliTheme = BiliTheme.INSTANCE;
            TextKt.Text-Nvy7gAk(str, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, (Object) null), biliTheme.getColors(composerStartRestartGroup, 6).getText1-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, biliTheme.getTextStyle(composerStartRestartGroup, 6).getT16b(), composerStartRestartGroup, i2 & 14, 0, 131064);
            composerStartRestartGroup = composerStartRestartGroup;
            if (function0 != null) {
                composerStartRestartGroup.startReplaceGroup(-1479503029);
                Modifier modifier2 = ClickableKt.clickable-oSLSa3U$default(companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getCenterVertically(), composerStartRestartGroup, 48);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
                Function0 constructor2 = companion3.getConstructor();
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
                bf50.a(companion3, composer3, measurePolicyRowMeasurePolicy2, composer3, currentCompositionLocalMap2);
                Updater.set-impl(composer3, modifierMaterializeModifier2, bh9.a(companion3, composer3, Integer.valueOf(iHashCode2), composer3));
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(u9z.k(196), composerStartRestartGroup, 0), (Modifier) null, biliTheme.getColors(composerStartRestartGroup, 6).getText3-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, biliTheme.getTextStyle(composerStartRestartGroup, 6).getT13(), composerStartRestartGroup, 0, 0, 131066);
                composerStartRestartGroup = composerStartRestartGroup;
                IconKt.Icon-ww6aTOc(BiliIconfont.INSTANCE.getArrow_forward_right_line_500(composerStartRestartGroup, 6), (String) null, SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(companion, Dp.constructor-impl(2.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl(12.0f)), biliTheme.getColors(composerStartRestartGroup, 6).getGraph_medium-0d7_KjU(), composerStartRestartGroup, Painter.$stable | 432, 0);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1478809187);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            str = str;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new wn71(i, 2, str, function0));
        }
    }

    public static final String m(String str, String str2) {
        return UrisKt.toUri(str).buildUpon().appendQueryParameter("from_spmid", str2).build().toString();
    }
}
