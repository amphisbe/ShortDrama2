package com.bytedance.sdk.openadsdk.core.Is.Ofk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private String ax;
    private String gb;
    private String gq;
    private String jK;
    private String pFY;

    public String ax() {
        return this.ax;
    }

    public String gb() {
        return this.gb;
    }

    public String gq() {
        return this.gq;
    }

    public String jK() {
        return this.jK;
    }

    public String pFY() {
        return this.pFY;
    }

    public gb ax(String str) {
        this.ax = str;
        return this;
    }

    public gb gb(String str) {
        this.gb = str;
        return this;
    }

    public gb gq(String str) {
        this.gq = str;
        return this;
    }

    public gb jK(String str) {
        this.jK = str;
        return this;
    }

    public gb pFY(String str) {
        this.pFY = str;
        return this;
    }

    public JSONObject gb(gb gbVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.gb);
            jSONObject.put("md5", this.pFY);
            jSONObject.put("url", this.ax);
            if (gbVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", gbVar.gb());
                jSONObject2.put("md5", gbVar.pFY());
                jSONObject2.put("url", gbVar.ax());
                jSONObject.put("overlay", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
