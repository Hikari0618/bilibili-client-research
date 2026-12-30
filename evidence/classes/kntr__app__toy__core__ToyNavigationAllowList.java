package kntr.app.toy.core;

import defpackage.mb2;
import java.util.Set;
import kntr.base.config.SharedPreferences;
import kntr.base.log.KLog_androidKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: 哔哩哔哩_9.25.0.apk */
public final class ToyNavigationAllowList {

    @NotNull
    public static final ToyNavigationAllowList a = new ToyNavigationAllowList();

    @NotNull
    public static final CoroutineScope b = sy8.b((Job) null, 1, (Object) null, Dispatchers.getDefault());

    @NotNull
    public static final Lazy c = LazyKt.lazy(new mb2(8));

    @Nullable
    public static volatile Set<String> d;
    public static volatile boolean e;
    public static volatile boolean f;

    public static void a() {
        if (d == null) {
            d = b();
        }
        if (e || f) {
            return;
        }
        f = true;
        BuildersKt.launch$default(b, (CoroutineContext) null, (CoroutineStart) null, new ToyNavigationAllowList$prefetch$1(null), 3, (Object) null);
    }

    public static Set b() {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(((SharedPreferences) c.getValue()).e("allow_list_patterns", null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.isFailure-impl(obj) ? null : obj);
        if (str == null || str.length() == 0) {
            return SetsKt.emptySet();
        }
        try {
            Json.Default r1 = Json.Default;
            r1.getSerializersModule();
            obj2 = Result.constructor-impl((Set) r1.decodeFromString(new LinkedHashSetSerializer(StringSerializer.INSTANCE), str));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj2);
        if (th3 != null) {
            tc33.a("cached allow list unreadable, ignoring it: ", th3, KLog_androidKt.getKLog(), "ToyNavAllowList");
        }
        Set setEmptySet = SetsKt.emptySet();
        if (Result.isFailure-impl(obj2)) {
            obj2 = setEmptySet;
        }
        return (Set) obj2;
    }
}
