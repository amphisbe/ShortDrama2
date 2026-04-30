package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Sa {
    public final C6 a;

    public final void a(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C6.a(this.a, key, value, false, 4, (Object) null);
    }

    public final void b(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C6.a(this.a, key, value, false, 4, (Object) null);
        a(System.currentTimeMillis() / ((long) 1000));
    }

    public Sa(@NotNull Context context, @NotNull String sharePrefFile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePrefFile, "sharePrefFile");
        ConcurrentHashMap concurrentHashMap = C6.b;
        this.a = B6.a(context, sharePrefFile);
    }

    public final void a(@NotNull String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        C6.a(this.a, key, z, false, 4, (Object) null);
    }

    @WorkerThread
    public final boolean c(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.a(key);
    }

    @WorkerThread
    @Nullable
    public final String a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C6 c6 = this.a;
        c6.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return c6.a.getString(key, null);
    }

    @WorkerThread
    public final long b() {
        C6 c6 = this.a;
        c6.getClass();
        Intrinsics.checkNotNullParameter("last_ts", "key");
        return c6.a.getLong("last_ts", 0L);
    }

    public final void a(long j) {
        C6.a(this.a, "last_ts", j, false, 4, (Object) null);
    }

    @WorkerThread
    public final boolean b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C6 c6 = this.a;
        c6.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return c6.a.contains(key);
    }

    @WorkerThread
    public final void a() {
        this.a.b();
    }
}
