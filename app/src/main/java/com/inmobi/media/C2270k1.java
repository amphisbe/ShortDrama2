package com.inmobi.media;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import androidx.annotation.UiThread;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.inmobi.media.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2270k1 {
    public static final C2270k1 a = new C2270k1();
    public static LinkedHashSet b;
    public static boolean c;

    public static final boolean a(C2270k1 c2270k1, Context context) {
        c2270k1.getClass();
        try {
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
                String packageName = context.getPackageName();
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (packageName.equals(runningAppProcessInfo.processName)) {
                        return runningAppProcessInfo.importance == 100;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("k1", "TAG");
            return false;
        }
    }

    public final void c() {
        c = true;
    }

    public final void d() {
        c = false;
    }

    public static final /* synthetic */ String b() {
        return "k1";
    }

    public static final void a(C2270k1 c2270k1, boolean z) {
        LinkedHashSet linkedHashSet;
        c2270k1.getClass();
        if (Uc.d() == null || (linkedHashSet = b) == null) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            try {
                ((Ce) ((InterfaceC2238i1) it.next())).a(z);
            } catch (Exception unused) {
                Intrinsics.checkNotNullExpressionValue("k1", "TAG");
            }
        }
    }

    @UiThread
    public final void a(@NotNull Context context, @NotNull InterfaceC2238i1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (b == null) {
            b = new LinkedHashSet();
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                try {
                    application.registerActivityLifecycleCallbacks(new C2254j1(context));
                } catch (Throwable unused) {
                }
            }
        }
        LinkedHashSet linkedHashSet = b;
        if (linkedHashSet != null) {
            linkedHashSet.add(listener);
        }
    }
}
