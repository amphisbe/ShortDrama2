package com.bytedance.sdk.openadsdk.mediation.adr.gq.gb;

import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq {
    public static void gb(String str, int i, com.bytedance.sdk.openadsdk.mediation.adr.ax.pFY pfy, com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar) {
        try {
            JSONObject jSONObject = axVar.gb;
            JSON.putObject(jSONObject, "type", "ad_review_show_fail");
            JSONObject jSONObjectBuild = JSON.build();
            JSON.putInt(jSONObjectBuild, "err_code", i);
            JSON.putInt(jSONObjectBuild, "hook", com.bytedance.sdk.openadsdk.mediation.adr.utils.jK.gb(str));
            JSON.putObject(jSONObject, "event_extra", jSONObjectBuild);
            com.bytedance.sdk.openadsdk.mediation.adr.gb.pFY.gb.gb().gb("ad_review_show_fail", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
