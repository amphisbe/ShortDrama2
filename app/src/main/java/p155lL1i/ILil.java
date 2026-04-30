package p155lL1i;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String f31099IL1Iii = "";

    public static String I1I() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            return objInvoke instanceof String ? (String) objInvoke : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static String IL1Iii(Context context) {
        if (!TextUtils.isEmpty(f31099IL1Iii)) {
            return f31099IL1Iii;
        }
        String strM12925IL = m12925IL();
        f31099IL1Iii = strM12925IL;
        if (!TextUtils.isEmpty(strM12925IL)) {
            return f31099IL1Iii;
        }
        String strI1I = I1I();
        f31099IL1Iii = strI1I;
        if (!TextUtils.isEmpty(strI1I)) {
            return f31099IL1Iii;
        }
        String strILil = ILil(context);
        f31099IL1Iii = strILil;
        return strILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m12925IL() {
        return Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
    }

    public static String ILil(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        }
        return "";
    }
}
