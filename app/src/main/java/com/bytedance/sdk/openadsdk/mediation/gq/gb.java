package com.bytedance.sdk.openadsdk.mediation.gq;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.gq.Is.gq;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private static volatile com.bytedance.sdk.openadsdk.mediation.Ofk.ax.gb<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> ax;
    private static volatile Context gb;
    private static volatile gq pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.gb$gb, reason: collision with other inner class name */
    public static class C0339gb {
        private static volatile Application gb;

        private static Object pFY() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }

        static {
            try {
                Object objPFY = pFY();
                gb = (Application) objPFY.getClass().getMethod("getApplication", null).invoke(objPFY, null);
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK("MyApplication", "application get failed", th);
            }
        }

        public static Application gb() {
            return gb;
        }
    }

    public static Context gb() {
        if (gb == null) {
            gb(null);
        }
        return gb;
    }

    public static gq ax() {
        if (pFY == null) {
            synchronized (gq.class) {
                try {
                    if (pFY == null) {
                        pFY = new gq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    public static com.bytedance.sdk.openadsdk.mediation.Ofk.ax.gb<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> pFY() {
        if (ax == null) {
            synchronized (gb.class) {
                try {
                    if (ax == null) {
                        ax = new com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY(gb);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ax;
    }

    public static synchronized void gb(Context context) {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        if (context != null) {
                            gb = context;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                gb = applicationContext;
                            }
                            return;
                        }
                        try {
                            Application applicationGb = C0339gb.gb();
                            if (applicationGb != null) {
                                gb = applicationGb;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
