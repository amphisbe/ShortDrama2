package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.O2;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class O2 {
    public static final LinkedHashMap a = new LinkedHashMap();
    public static final Lazy b = LazyKt.lazy(L2.a);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicBoolean d = new AtomicBoolean(true);
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final Lazy f = LazyKt.lazy(K2.a);

    @JvmStatic
    @NotNull
    public static final Config a(@NotNull String str, @Nullable String str2, @Nullable N2 n2) {
        return M2.a(str, str2, n2);
    }

    static {
        Uc.f().a(new int[]{2, 1}, H2.a);
        Uc.a(new Runnable() { // from class: i丨l.LI1丨l
            @Override // java.lang.Runnable
            public final void run() {
                O2.a();
            }
        });
    }

    public static final void a() {
        M2.a();
    }

    public static final /* synthetic */ String b() {
        return "ConfigBootstrapHandler";
    }

    public static final /* synthetic */ String f() {
        return "O2";
    }

    @JvmStatic
    @WorkerThread
    public static final void h() {
        if (c.getAndSet(false)) {
            Intrinsics.checkNotNullExpressionValue(f(), "access$getTAG$cp(...)");
            ((I2) b.getValue()).sendEmptyMessage(5);
        }
    }

    @JvmStatic
    @WorkerThread
    public static final void g() {
        M2.a();
    }
}
