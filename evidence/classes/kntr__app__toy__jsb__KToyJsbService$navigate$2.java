package kntr.app.toy.jsb;

import com.bilibili.lib.brouter.uri.Builder;
import kntr.base.router.Response;
import kntr.common.router.GlobalRouterKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: 哔哩哔哩_9.25.0.apk */
final class KToyJsbService$navigate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Response>, Object> {
    final /* synthetic */ Builder $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KToyJsbService$navigate$2(Builder builder, Continuation<? super KToyJsbService$navigate$2> continuation) {
        super(2, continuation);
        this.$uri = builder;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KToyJsbService$navigate$2(this.$uri, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Response> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.label == 0) {
            return GlobalRouterKt.getGlobalRouter().launch(this.$uri.build());
        }
        dru1.a("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
