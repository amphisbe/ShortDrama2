package com.bytedance.sdk.openadsdk.mediation.adr.gq.gb;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.Ofk;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class pFY {
    public static Map<String, String> gb(String str, String str2) {
        HashMap map = new HashMap();
        map.put("os_type", "android");
        map.put("adn_name", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("creative_id", str2);
        return map;
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfy, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
        if (pfy == null || axVar == null || axVar.gb == null || !pfy.gb()) {
            return;
        }
        JSONObject jSONObject = axVar.gb;
        JSON.putObject(jSONObject, "type", "ad_review_show");
        JSONObject jSONObjectBuild = JSON.build();
        JSON.putInt(jSONObjectBuild, "data_type", 1);
        JSON.putObject(jSONObjectBuild, "data", pfy.pFY);
        JSON.putObject(jSONObject, "event_extra", jSONObjectBuild);
        com.bytedance.sdk.openadsdk.mediation.adr.gb.pFY.gb.gb().gb("ad_review_show", jSONObject);
    }

    public static void gb(String str, final View view, com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfy, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar, Map<String, String> map) {
        final com.bytedance.sdk.openadsdk.mediation.adr.ax.gb gbVarPFY;
        if (TextUtils.isEmpty(str) || pfy == null || axVar == null || axVar.gb == null || !pfy.gb() || (gbVarPFY = com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb.pFY(str)) == null) {
            return;
        }
        final HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        JSONObject jSONObject = axVar.gb;
        if (jSONObject != null) {
            map2.put("link_id", JSON.getString(jSONObject, "link_id"));
            map2.put("mediation_rit", JSON.getString(axVar.gb, "mediation_rit"));
            map2.put("adtype", JSON.getString(axVar.gb, "adtype"));
        }
        com.bytedance.sdk.openadsdk.mediation.adr.utils.ax.ax.schedule(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.pFY.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.adr.utils.Ofk ofkGb = com.bytedance.sdk.openadsdk.mediation.adr.utils.Ofk.gb().gb(new Ofk.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.gq.gb.pFY.1.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.adr.utils.Ofk.gb
                    public void gb(Bitmap bitmap) {
                        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
                            return;
                        }
                        float fMax = Math.max(Math.min(gbVarPFY.Czi, 1.0f), 0.0f);
                        if (fMax > 0.0f && fMax < 1.0f) {
                            bitmap = com.bytedance.sdk.openadsdk.mediation.adr.utils.gq.gb(bitmap, Float.valueOf(bitmap.getWidth() * fMax).intValue(), Float.valueOf(bitmap.getHeight() * fMax).intValue(), true);
                        }
                        com.bytedance.sdk.openadsdk.mediation.adr.utils.Czi.gb(Float.valueOf(Math.max(Math.min(gbVarPFY.cHk, 1.0f), 0.0f) * 100.0f).intValue(), bitmap, map2);
                    }
                });
                View view2 = view;
                if (view2 != null) {
                    ofkGb.gb(view2);
                    return;
                }
                Activity activityPFY = com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.gb.gb().pFY();
                if (activityPFY != null) {
                    ofkGb.gb(activityPFY);
                }
            }
        }, gbVarPFY.jK, TimeUnit.MILLISECONDS);
    }
}
