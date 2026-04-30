package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class fw {
    private static List<String> pFY() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }

    public static void gb() {
        Context contextGb = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        if (contextGb != null && com.bytedance.sdk.component.utils.kf.gq()) {
            String packageName = contextGb.getPackageName();
            int i = contextGb.getApplicationInfo().targetSdkVersion;
            try {
                String[] strArr = contextGb.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    List<String> listPFY = pFY();
                    for (String str : strArr) {
                        if (str != null) {
                            listPFY.remove(str);
                        }
                    }
                    if (!listPFY.isEmpty()) {
                        for (String str2 : listPFY) {
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
