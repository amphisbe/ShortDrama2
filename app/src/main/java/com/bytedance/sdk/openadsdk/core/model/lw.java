package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lw {
    private String ax = "Next Ad";
    private int gb;
    private int pFY;

    public int gb() {
        return this.pFY;
    }

    public String pFY() {
        return this.ax;
    }

    public int ax() {
        return this.gb;
    }

    public void gb(int i) {
        this.pFY = i;
    }

    public JSONObject gq() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i = this.gb;
            if (i != -1) {
                jSONObject.put("endcard_show_time", i);
            }
            jSONObject.put("is_allow_pause", this.pFY);
            if (!TextUtils.isEmpty(this.ax)) {
                jSONObject.put("endcard_next_ad_text", this.ax);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void pFY(int i) {
        this.gb = i;
    }

    public void gb(String str) {
        this.ax = str;
    }

    public static lw gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        lw lwVar = new lw();
        try {
            int iMax = Math.max(jSONObject.optInt("endcard_show_time", 0), 0);
            int iOptInt = jSONObject.optInt("is_allow_pause", 0);
            String strOptString = jSONObject.optString("endcard_next_ad_text", "Next Ad");
            lwVar.pFY(iMax);
            lwVar.gb(iOptInt);
            lwVar.gb(strOptString);
        } catch (Throwable unused) {
        }
        return lwVar;
    }
}
