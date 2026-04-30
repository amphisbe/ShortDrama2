package com.bytedance.sdk.openadsdk.core.Is.cHk;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Czi {
    public void gb(String str, bwT bwt, String str2, Map<String, String> map) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                String str3 = map.get("label");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String strIi = bwt.Ii();
                if (!"sendLogExtra".equals(str) || TextUtils.isEmpty(strIi)) {
                    jSONObject.put("log_extra", strIi);
                } else {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strIi);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!"label".equals(entry.getKey())) {
                            jSONObjectJsonObjectInit.put(entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("log_extra", jSONObjectJsonObjectInit.toString());
                }
                JSONObject jSONObject2 = new JSONObject();
                if ("sendAdExtra".equals(str)) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        if (!"label".equals(entry2.getKey())) {
                            jSONObject2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
                jSONObject.putOpt("ua_policy", Integer.valueOf(bwt.SJ()));
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, "app_union", str2, str3, Long.parseLong(bwt.yP()), 0L, jSONObject, CJb.jK(bwt));
            } catch (Throwable unused) {
            }
        }
    }
}
