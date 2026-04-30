package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.gq.pFY;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class fw {
    public static void gb(Context context, boolean z, JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str, int i, WebView webView, com.bytedance.sdk.openadsdk.core.widget.jK jKVar) {
        int iOptInt = jSONObject.optInt("landingStyle");
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("fallback_url");
        String strOptString3 = jSONObject.optString("title", "");
        boolean z2 = false;
        boolean z3 = jSONObject.optInt("only_loading", 0) == 1;
        try {
            jSONObject.put("is_activity", z);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, 1, jSONObject);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        if (iOptInt == 0) {
            if (webView != null) {
                PangleNetworkBridge.webviewLoadUrl(webView, strOptString);
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, 2, (JSONObject) null);
            } else {
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, -1, (JSONObject) null);
            }
        } else if (iOptInt == 1 || iOptInt == 8) {
            com.bytedance.sdk.openadsdk.kf.gb.pFY pfy = new com.bytedance.sdk.openadsdk.kf.gb.pFY();
            pfy.gb(pFY.gb.pFY);
            pfy.gb(bwt);
            pfy.pFY(str);
            pfy.gb(-1);
            pfy.gb(false);
            pfy.pFY(bwt.Kq());
            com.bytedance.sdk.openadsdk.gq.ax.gb(pfy);
            com.bytedance.sdk.openadsdk.utils.ED.gb(context, strOptString, bwt, pFY.gb.pFY);
        } else {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    BPf bPf = new BPf(bwt);
                    bPf.gb(strOptString3);
                    bPf.gb(z3);
                    UF.gb(context, strOptString, bwt, i, str, false, bPf);
                }
                if (jKVar == null && z2) {
                    jKVar.gb();
                    return;
                }
            }
            if (!com.bytedance.sdk.openadsdk.utils.ED.pFY(context, strOptString, bwt, str)) {
                com.bytedance.sdk.openadsdk.kf.gb.pFY pfy2 = new com.bytedance.sdk.openadsdk.kf.gb.pFY();
                pfy2.gb(pFY.gb.pFY);
                pfy2.gb(bwt);
                pfy2.pFY(str);
                pfy2.gb(-1);
                pfy2.gb(false);
                pfy2.pFY(bwt.Kq());
                com.bytedance.sdk.openadsdk.gq.ax.gb(pfy2);
                HashMap map = new HashMap();
                map.put("deeplink_url", strOptString);
                map.put("fallback_url", strOptString2);
                map.put("jsb_deeplink", 1);
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, "open_fallback_url", map);
                com.bytedance.sdk.openadsdk.utils.ED.gb(context, strOptString2, bwt, pFY.gb.pFY);
            }
        }
        z2 = true;
        if (jKVar == null) {
        }
    }
}
