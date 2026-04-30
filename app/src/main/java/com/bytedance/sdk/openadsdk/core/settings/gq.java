package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq {
    private static String ax = null;
    private static volatile String gb = "";
    private static volatile int gq = 0;
    private static volatile String pFY = "";

    public static String ax() {
        if (gq != 0) {
            return pFY;
        }
        gb();
        return pFY;
    }

    public static String gq() {
        if (TextUtils.isEmpty(ax)) {
            ax = ZMn.gb().getPackageManager().getInstallerPackageName(iwK.cHk());
        }
        if (ax == null) {
            ax = "";
        }
        return ax;
    }

    public static String pFY() {
        if (gq != 0) {
            return gb;
        }
        gb();
        return gb;
    }

    public static void gb() {
        try {
            AppSet.getClient(ZMn.gb()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                @Keep
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = gq.gb = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = gq.pFY = appSetIdInfo.getId();
                    int unused3 = gq.gq = 1;
                }
            });
        } catch (Throwable unused) {
            gq = 2;
        }
    }
}
