package com.bilibili.lib.fasthybrid.runtime.ability.toy;

import androidx.compose.runtime.internal.StabilityInferred;
import com.bilibili.lib.fasthybrid.runtime.ability.toy.OkRetroToyApiGateway;
import com.bilibili.lib.fasthybrid.runtime.core.RuntimeRegistry;
import defpackage.cz;
import defpackage.dz;
import defpackage.j3x2;
import defpackage.x7q1;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.TailCallAsyncStackTraceEntryKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: 哔哩哔哩_9.25.0.apk */
@StabilityInferred(parameters = 0)
public final class c implements x7q1 {

    @NotNull
    private static final a Companion = new a();

    @NotNull
    public final String a;

    @NotNull
    public final RuntimeRegistry b;

    @NotNull
    public final OkRetroToyApiGateway c;

    @NotNull
    public final dz d = new dz(false, false, false, 31);

    public static final class a {
    }

    public c(String str, RuntimeRegistry runtimeRegistry, OkRetroToyApiGateway okRetroToyApiGateway) {
        this.a = str;
        this.b = runtimeRegistry;
        this.c = okRetroToyApiGateway;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0135, code lost:

        if (r14 == r0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0184, code lost:

        if (r14 == r0) goto L64;
     */
    @Override // defpackage.x7q1
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.sx r12, java.lang.String r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bilibili.lib.fasthybrid.runtime.ability.toy.c.a(sx, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(final j3x2 j3x2Var, String str, ContinuationImpl continuationImpl) {
        ToyAuthorAbility$getAuthorVideos$1 toyAuthorAbility$getAuthorVideos$1;
        if (continuationImpl instanceof ToyAuthorAbility$getAuthorVideos$1) {
            toyAuthorAbility$getAuthorVideos$1 = (ToyAuthorAbility$getAuthorVideos$1) continuationImpl;
            int i = toyAuthorAbility$getAuthorVideos$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                toyAuthorAbility$getAuthorVideos$1.label = i - Integer.MIN_VALUE;
            } else {
                toyAuthorAbility$getAuthorVideos$1 = new ToyAuthorAbility$getAuthorVideos$1(this, continuationImpl);
            }
        } else {
            toyAuthorAbility$getAuthorVideos$1 = new ToyAuthorAbility$getAuthorVideos$1(this, continuationImpl);
        }
        ToyAuthorAbility$getAuthorVideos$1 toyAuthorAbility$getAuthorVideos$2 = toyAuthorAbility$getAuthorVideos$1;
        Object objB = toyAuthorAbility$getAuthorVideos$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = toyAuthorAbility$getAuthorVideos$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            JSONObject jSONObjectA = cz.a(str);
            String str2 = this.a;
            if (jSONObjectA == null) {
                return new com.bilibili.lib.fasthybrid.runtime.ability.b.a("102", lve0.a("invalid ", str2, " arg : ", str));
            }
            Integer numA = wbm2.a(1, "page", jSONObjectA);
            String str3 = "103";
            if (numA == null) {
                return new com.bilibili.lib.fasthybrid.runtime.ability.b.a(str3, iwo1.a("invalid ", str2, " params : page"));
            }
            final int iIntValue = numA.intValue();
            Integer numA2 = wbm2.a(20, "size", jSONObjectA);
            if (numA2 == null) {
                return new com.bilibili.lib.fasthybrid.runtime.ability.b.a(str3, iwo1.a("invalid ", str2, " params : size"));
            }
            final int iIntValue2 = numA2.intValue();
            toyAuthorAbility$getAuthorVideos$2.L$0 = SpillingKt.nullOutSpilledVariable(j3x2Var);
            toyAuthorAbility$getAuthorVideos$2.L$1 = SpillingKt.nullOutSpilledVariable(str);
            toyAuthorAbility$getAuthorVideos$2.L$2 = SpillingKt.nullOutSpilledVariable(jSONObjectA);
            toyAuthorAbility$getAuthorVideos$2.I$0 = iIntValue;
            toyAuthorAbility$getAuthorVideos$2.I$1 = iIntValue2;
            toyAuthorAbility$getAuthorVideos$2.label = 1;
            final OkRetroToyApiGateway okRetroToyApiGateway = this.c;
            objB = okRetroToyApiGateway.b("get author videos failed", new Function0(okRetroToyApiGateway, j3x2Var, iIntValue, iIntValue2) { // from class: w2x1
                public final /* synthetic */ j3x2 a;
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.a = j3x2Var;
                    this.b = iIntValue;
                    this.c = iIntValue2;
                }

                public final Object invoke() {
                    return OkRetroToyApiGateway.a(this.a).getAuthorVideos(this.b, this.c).execute();
                }
            }, TailCallAsyncStackTraceEntryKt.wrapContinuation("com.bilibili.lib.fasthybrid.runtime.ability.toy.OkRetroToyApiGateway", "getAuthorVideos", "ToyApiGateway.kt", 71, new Object[]{"this", okRetroToyApiGateway, "context", j3x2Var, "page", numA, "size", numA2}, toyAuthorAbility$getAuthorVideos$2));
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                dru1.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objB);
        }
        return com.bilibili.lib.fasthybrid.runtime.ability.toy.a.a((b) objB);
    }

    @Override // defpackage.x7q1
    @NotNull
    public final String getName() {
        return this.a;
    }

    @Override // defpackage.x7q1
    @NotNull
    public final dz getPolicy() {
        return this.d;
    }
}
