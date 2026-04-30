package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebSettings;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Uc {
    public static final Uc a = new Uc();
    public static Context b = null;
    public static String c = "";
    public static String d;
    public static final AtomicBoolean e;
    public static final Lazy f;
    public static boolean g;
    public static final ExecutorService h;
    public static int i;

    @Nullable
    public static final String b() {
        return d;
    }

    @JvmStatic
    public static /* synthetic */ void c() {
    }

    @JvmStatic
    public static /* synthetic */ void e() {
    }

    @JvmStatic
    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void j() {
    }

    @JvmStatic
    public static /* synthetic */ void l() {
    }

    @JvmStatic
    public static /* synthetic */ void n() {
    }

    @JvmStatic
    public static /* synthetic */ void p() {
    }

    @JvmStatic
    public static /* synthetic */ void r() {
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.h.i);
        p0.startActivity(p1);
    }

    @JvmStatic
    public static final void u() {
        b = null;
        d = null;
        i = 0;
    }

    @VisibleForTesting(otherwise = 2)
    public final void a(int i2) {
        i = i2;
    }

    public final void s() {
        d = null;
        b = null;
        i = 3;
    }

    public final void t() {
        i = 2;
    }

    static {
        String TAG = Uc.class.getSimpleName();
        e = new AtomicBoolean();
        f = LazyKt.lazy(Tc.a);
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        h = Executors.newSingleThreadExecutor(new K5(TAG));
    }

    @JvmStatic
    public static final void a(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        h.submit(runnable);
    }

    public static final void b(boolean z) {
        g = z;
    }

    @VisibleForTesting(otherwise = 2)
    public static final void c(@Nullable Context context) {
        b = context;
    }

    @Nullable
    public static final Context d() {
        return b;
    }

    @NotNull
    public static final H7 f() {
        return (H7) f.getValue();
    }

    @NotNull
    public static final String k() {
        Context applicationContext;
        String str = "";
        if (c.length() == 0) {
            Context context = b;
            if (context != null) {
                try {
                    applicationContext = context.getApplicationContext();
                } catch (Exception e2) {
                    try {
                        throw new Ee(e2.getMessage());
                    } catch (Ee e3) {
                        Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
                        S5 s5 = S5.a;
                        C2191f2 event = new C2191f2(e3);
                        Intrinsics.checkNotNullParameter(event, "event");
                        S5.d.a(event);
                        try {
                            String property = System.getProperty("http.agent");
                            if (property != null) {
                                str = property;
                            }
                            Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
                        } catch (Exception e4) {
                            Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
                            Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
                            S5 s52 = S5.a;
                            S5.d.a(AbstractC2465w5.a(e4, "event"));
                        }
                    } catch (Exception unused) {
                        Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
                    }
                }
            } else {
                applicationContext = null;
            }
            String defaultUserAgent = WebSettings.getDefaultUserAgent(applicationContext);
            Intrinsics.checkNotNull(defaultUserAgent);
            str = defaultUserAgent;
            c = str;
        }
        return c;
    }

    public static final boolean m() {
        return e.get();
    }

    public static final boolean o() {
        return g;
    }

    public static final boolean q() {
        return i == 2;
    }

    @WorkerThread
    @Nullable
    public final String h() {
        Context context = b;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6 c6A = B6.a(context, "coppa_store");
        Intrinsics.checkNotNullParameter("im_accid", "key");
        return c6A.a.getString("im_accid", null);
    }

    public final int i() {
        return i;
    }

    public static final void a(boolean z) {
        e.set(z);
        if (z) {
            f().b(new C2158d2(101, 6, (String) null));
        } else {
            f().b(new C2158d2(102, 6, (String) null));
        }
    }

    @JvmStatic
    @UiThread
    public static final boolean b(@NotNull Context context, @NotNull String accountId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        i = 1;
        b = context.getApplicationContext();
        e.set(true);
        d = accountId;
        return true;
    }

    @VisibleForTesting(otherwise = 2)
    public static final void c(@Nullable String str) {
        d = str;
    }

    @WorkerThread
    public final void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            F4.a(b(context));
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
        }
    }

    @NotNull
    public final File b(@Nullable Context context) {
        return new File(context != null ? context.getFilesDir() : null, "im_cached_content");
    }

    @WorkerThread
    public final void b(@NotNull String primaryAccountId) {
        Intrinsics.checkNotNullParameter(primaryAccountId, "primaryAccountId");
        Context context = b;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = C6.b;
            C6.a(B6.a(context, "coppa_store"), "im_accid", primaryAccountId, false, 4, (Object) null);
        }
    }

    @WorkerThread
    public final void a() {
        Context context = b;
        if (context != null) {
            File fileB = b(context);
            if (!fileB.mkdir() && !fileB.isDirectory()) {
                Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
            } else {
                Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
            }
        }
    }

    public final boolean a(@Nullable Context context, @Nullable String str) {
        if (context != null && str != null) {
            context.getPackageManager();
            try {
                String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        if (Intrinsics.areEqual(str2, str)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
                Intrinsics.checkNotNullExpressionValue("Uc", "TAG");
            }
        }
        return false;
    }

    @JvmStatic
    public static final void a(@Nullable Context context, @NotNull Application.ActivityLifecycleCallbacks lifecycleCallbacks) {
        Intrinsics.checkNotNullParameter(lifecycleCallbacks, "lifecycleCallbacks");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.getApplication().unregisterActivityLifecycleCallbacks(lifecycleCallbacks);
            activity.getApplication().registerActivityLifecycleCallbacks(lifecycleCallbacks);
        }
    }

    public final void a(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    @NotNull
    public final File a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        a();
        File fileB = b(b);
        int length = key.length() / 2;
        String strSubstring = key.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String strValueOf = String.valueOf(strSubstring.hashCode() & Integer.MAX_VALUE);
        StringBuilder sb = new StringBuilder();
        sb.append(strValueOf);
        String strSubstring2 = key.substring(length);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring2.hashCode() & Integer.MAX_VALUE);
        return new File(fileB, sb.toString());
    }
}
