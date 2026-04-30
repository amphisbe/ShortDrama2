package com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    private int Czi;
    private String ax;
    private int cHk;
    private int gb;
    private String gq;
    private int jK;
    private int pFY;

    public String gb() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason", this.gb);
            jSONObject.put("fill_error_code", this.pFY);
            jSONObject.put("fill_error_msg", this.ax);
            jSONObject.put("mediation_rit", this.gq);
            jSONObject.put("load_sort", this.jK);
            jSONObject.put("show_sort", this.cHk);
            jSONObject.put("has_shown", this.Czi);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{\"name\": \"json err\"}";
        }
    }

    public void pFY(int i) {
        this.gb = i;
    }

    public void ax(int i) {
        this.pFY = i;
    }

    public void gq(int i) {
        this.jK = i;
    }

    public void jK(int i) {
        this.cHk = i;
    }

    public void pFY(String str) {
        this.gq = str;
    }

    public void gb(int i) {
        this.Czi = i;
    }

    public void gb(String str) {
        this.ax = str;
    }
}
