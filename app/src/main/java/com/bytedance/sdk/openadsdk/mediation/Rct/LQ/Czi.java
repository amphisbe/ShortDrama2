package com.bytedance.sdk.openadsdk.mediation.Rct.LQ;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi {
    public static com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar, Is is) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY next;
        int i;
        String strKf = is.kf();
        if (gqVar == null || TextUtils.isEmpty(strKf)) {
            return null;
        }
        if (gqVar.ax().isEmpty() && gqVar.pFY().isEmpty() && gqVar.gb().isEmpty()) {
            return null;
        }
        Iterator<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> it = gqVar.ax().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (strKf.equals(next.pFY())) {
                break;
            }
        }
        if (next == null) {
            for (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy : gqVar.pFY()) {
                if (strKf.equals(pfy.pFY())) {
                    i = 1;
                    next = pfy;
                    break;
                }
            }
            i = 0;
        } else {
            i = 0;
        }
        if (next == null) {
            Iterator<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> it2 = gqVar.gb().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY next2 = it2.next();
                if (strKf.equals(next2.pFY())) {
                    i = 2;
                    next = next2;
                    break;
                }
            }
        }
        if (next == null) {
            return null;
        }
        return gqVar.gb(next, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq r8, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is r9) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Rct.LQ.Czi.pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is):com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq");
    }

    public static String gb(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("pagm_test_slot_")) {
                return str.substring(15);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
