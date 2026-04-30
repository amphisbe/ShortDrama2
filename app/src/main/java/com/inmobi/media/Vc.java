package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Vc {
    public static final Vc a = new Vc();
    public static String b = null;
    public static String c = "dir";

    public static final void a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c = str;
    }

    @JvmStatic
    public static /* synthetic */ void b() {
    }

    @JvmStatic
    public static /* synthetic */ void e() {
    }

    @JvmStatic
    public static /* synthetic */ void g() {
    }

    public static final void b(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b = str;
    }

    @JvmStatic
    @VisibleForTesting
    @NotNull
    public static final String c() {
        return "10.8.7";
    }

    @Nullable
    public static final String d() {
        return c;
    }

    @Nullable
    public static final String f() {
        return b;
    }

    @NotNull
    public static final String a() {
        return !TextUtils.isEmpty("") ? "pr-SAND-10.8.7-20250730-" : "pr-SAND-10.8.7-20250730";
    }

    public final boolean b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6 c6A = B6.a(context, "sdk_version_store");
        Intrinsics.checkNotNullParameter("db_deletion_failed", "key");
        return c6A.a.getBoolean("db_deletion_failed", false);
    }

    @Nullable
    public final String a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6 c6A = B6.a(context, "sdk_version_store");
        Intrinsics.checkNotNullParameter("sdk_version", "key");
        return c6A.a.getString("sdk_version", null);
    }

    public final void a(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6.a(B6.a(context, "sdk_version_store"), "sdk_version", str, false, 4, (Object) null);
    }

    public final void a(@NotNull Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6.a(B6.a(context, "sdk_version_store"), "db_deletion_failed", z, false, 4, (Object) null);
    }
}
