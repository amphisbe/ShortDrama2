package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    private String ax;
    private String gb;
    private String gq;
    private boolean jK;
    private String pFY;

    public void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.gb = jSONObject.optString("icon");
        this.pFY = jSONObject.optString("text");
        this.ax = jSONObject.optString("privacy_url");
        this.gq = jSONObject.optString("privacy_title");
    }

    public String ax() {
        return this.ax;
    }

    public JSONObject cHk() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("privacy_url", this.ax);
            jSONObject.put("privacy_title", this.gq);
            jSONObject.put("text", this.pFY);
            jSONObject.put("icon", this.gb);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String gq() {
        return this.gq;
    }

    public boolean jK() {
        return this.jK;
    }

    public String pFY() {
        return this.pFY;
    }

    public String gb() {
        return this.gb;
    }

    public void gb(boolean z) {
        this.jK = z;
    }
}
