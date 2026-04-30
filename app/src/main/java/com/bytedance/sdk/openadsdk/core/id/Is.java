package com.bytedance.sdk.openadsdk.core.id;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.smartdigimkt.b0.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Is {
    public static void gb(String str, int i, String str2, String str3, String str4, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.core.Ofk.gb(i);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            bwT.gb gbVarPeT = bwt.PeT();
            if (gbVarPeT != null) {
                jSONObject.put("tpl_id", gbVarPeT.gq());
                if ("Web".equals(str)) {
                    if (gbVarPeT.Rct()) {
                        jSONObject.put("engine_version", a.k);
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (bwt.xw() != null) {
                jSONObject.put("tpl_id", bwt.xw().gb());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", a.k);
                }
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.kf.ax.gb().gb(com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb(gb(str3)).ax(str4).jK(bwt != null ? bwt.fx() : "").pFY(i).pFY(jSONObject.toString()).cHk(str2));
    }

    private static int gb(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }
}
