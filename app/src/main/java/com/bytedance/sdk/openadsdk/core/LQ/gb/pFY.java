package com.bytedance.sdk.openadsdk.core.LQ.gb;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY {
    private static volatile pFY gb;
    private final ArrayList<String> pFY = new ArrayList<>();
    private final AtomicBoolean ax = new AtomicBoolean(false);
    private long gq = System.currentTimeMillis();
    private long jK = 0;
    private long cHk = 0;
    private String Czi = "";
    private String Ofk = "";
    private String id = "";
    private boolean LQ = false;
    private boolean Is = false;

    public static pFY gb(Application application) {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        pFY pfy = new pFY();
                        gb = pfy;
                        pfy.LQ = gb((Context) application);
                        gb.Is = gb(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                        gb.gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public void pFY(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.pFY.contains(localClassName)) {
            this.pFY.remove(localClassName);
        }
        if (this.pFY.size() == 0) {
            this.gq = System.currentTimeMillis();
            this.ax.set(true);
            this.Ofk = localClassName;
        }
    }

    private static int gb(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable unused) {
            return -1;
        }
    }

    private static boolean gb(Context context) {
        ApplicationInfo applicationInfo;
        return (context == null || (applicationInfo = context.getApplicationInfo()) == null || (applicationInfo.flags & 1) <= 0) ? false : true;
    }

    public void gb(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.pFY.size() == 0) {
            this.Czi = localClassName;
            this.jK = System.currentTimeMillis();
            this.cHk = System.currentTimeMillis() - this.gq;
            this.ax.set(false);
        }
        if (!this.pFY.contains(localClassName)) {
            this.pFY.add(localClassName);
        }
        if (localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") || localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity")) {
            return;
        }
        this.id = localClassName;
    }

    private void gb() {
        int size;
        boolean z = true;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField("stopped");
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i = 0; i < size; i++) {
                    Object objValueAt = arrayMap.valueAt(i);
                    if (!((Boolean) declaredField2.get(objValueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(objValueAt)).getLocalClassName();
                        if (!this.pFY.contains(localClassName)) {
                            this.pFY.add(localClassName);
                        }
                    }
                }
                AtomicBoolean atomicBoolean = this.ax;
                if (this.pFY.size() > 0) {
                    z = false;
                }
                atomicBoolean.set(z);
            }
        } catch (Throwable unused) {
        }
    }

    public String gb(String str, long j, int i) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.jK;
        long j3 = jCurrentTimeMillis - j;
        int i2 = j3 < 500 ? 1 : 0;
        if (this.ax.get() && this.Is) {
            i2 |= 2;
        }
        if (!this.ax.get() && this.cHk >= 5000 && j2 < 1000) {
            i2 = this.Ofk.equals(this.id) ? i2 | 4 : i2 | 8;
        }
        try {
            string = new JSONObject().put("rst", i2).put("adtag", str).put("bakdur", this.cHk).put("rit", i).put("poptime", j2).put("unlocktime", j3).put("bakground", this.ax).put("alert", this.Is).put(NotificationCompat.CATEGORY_SYSTEM, this.LQ).put("actsize", this.pFY.size()).put("mutiproc", com.bytedance.sdk.openadsdk.multipro.pFY.ax()).toString();
        } catch (JSONException unused) {
            string = "";
        }
        this.Czi = "";
        this.cHk = 0L;
        this.jK = 0L;
        this.gq = System.currentTimeMillis();
        return string;
    }
}
