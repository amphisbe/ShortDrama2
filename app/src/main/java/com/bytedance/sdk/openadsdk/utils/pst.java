package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.smartdigimkt.r8.c;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pst {
    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, Double d) {
        if (bwt == null || bwt.ZBj() == null) {
            return;
        }
        Map<String, Object> mapZBj = bwt.ZBj();
        try {
            Object obj = bwt.ZBj().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapZBj.get("nurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d));
                }
                com.bytedance.sdk.openadsdk.core.ZMn.ax().gb(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.CJb.ax("report Win error", new Object[0]);
        }
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, Double d, String str, String str2) {
        if (bwt == null || bwt.ZBj() == null) {
            return;
        }
        Map<String, Object> mapZBj = bwt.ZBj();
        try {
            Object obj = bwt.ZBj().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapZBj.get("lurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace(c.a, String.valueOf(d));
                }
                if (str != null) {
                    strReplace = strReplace.replace("${AUCTION_LOSS}", str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.ZMn.ax().gb(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.CJb.ax("report Loss error", new Object[0]);
        }
    }
}
