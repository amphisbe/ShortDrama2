package com.pgl.ssdk;

import org.greenrobot.osgi.framework.ServicePermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class y0 {
    public static String a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod(ServicePermission.GET, String.class).invoke(null, str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
