package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ZMn {
    private static int ax = -1;
    private static volatile Context gb;
    private static volatile ED<com.bytedance.sdk.openadsdk.gq.gb> pFY;

    public static class gb {
        private static volatile Application gb;

        private static Object pFY() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.gb("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }

        @Nullable
        public static Application gb() {
            return gb;
        }

        static {
            try {
                Object objPFY = pFY();
                gb = (Application) objPFY.getClass().getMethod("getApplication", null).invoke(objPFY, null);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.gb("MyApplication", "application get failed", th);
            }
        }
    }

    public static Context gb() {
        if (gb == null) {
            pFY(null);
        }
        return gb;
    }

    public static void pFY(Context context) {
        if (gb == null) {
            synchronized (ZMn.class) {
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
                            Application applicationGb = gb.gb();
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

    public static ED<com.bytedance.sdk.openadsdk.gq.gb> ax() {
        if (pFY == null) {
            synchronized (ZMn.class) {
                try {
                    if (pFY == null) {
                        pFY = new bwT(gb);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    public static com.bytedance.sdk.openadsdk.core.settings.cHk gq() {
        return com.bytedance.sdk.openadsdk.core.settings.Db.Bt();
    }

    public static com.bytedance.sdk.openadsdk.kf.ax.pFY jK() {
        if (!com.bytedance.sdk.openadsdk.core.settings.id.gb()) {
            return com.bytedance.sdk.openadsdk.kf.ax.ax.gb();
        }
        return com.bytedance.sdk.openadsdk.gq.gb.gq.gb();
    }

    public static Context gb(Context context) {
        if (context == null) {
            context = gb();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static int pFY() {
        Context contextGb;
        if (ax < 0 && (contextGb = gb()) != null) {
            ax = ViewConfiguration.get(contextGb).getScaledTouchSlop();
        }
        return ax;
    }
}
