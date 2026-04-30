package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ED {
    private String gb = "horizontal";
    private int pFY = 1;
    private int ax = 1;
    private int gq = 0;
    private int jK = 0;
    private int cHk = 0;
    private int Czi = 0;
    private int Ofk = 5000;
    private int id = 500;
    private int LQ = 0;

    public String gb() {
        return this.gb;
    }

    public static ED gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new ED();
        }
        ED ed = new ED();
        ed.gb = jSONObject.optString("direction", "horizontal");
        ed.pFY = jSONObject.optInt("auto_loop", 1);
        ed.ax = jSONObject.optInt("allow_manual_loop", 1);
        ed.gq = jSONObject.optInt("unlimited_loop", 0);
        ed.jK = jSONObject.optInt("left_margin", 0);
        ed.cHk = jSONObject.optInt("right_margin", 0);
        ed.Czi = jSONObject.optInt("ad_margin", 0);
        ed.Ofk = jSONObject.optInt("loop_interval_time", 5000);
        ed.id = jSONObject.optInt("flip_speed", 500);
        ed.LQ = jSONObject.optInt("stop_auto_loop", 0);
        return ed;
    }

    public int Czi() {
        return this.Czi;
    }

    public JSONObject Is() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("direction", this.gb);
            jSONObject.put("auto_loop", this.pFY);
            jSONObject.put("allow_manual_loop", this.ax);
            jSONObject.put("unlimited_loop", this.gq);
            jSONObject.put("left_margin", this.jK);
            jSONObject.put("right_margin", this.cHk);
            jSONObject.put("ad_margin", this.Czi);
            jSONObject.put("loop_interval_time", this.Ofk);
            jSONObject.put("flip_speed", this.id);
            jSONObject.put("stop_auto_loop", this.LQ);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public int LQ() {
        return this.LQ;
    }

    public int Ofk() {
        return this.Ofk;
    }

    public int ax() {
        return this.ax;
    }

    public int cHk() {
        return this.cHk;
    }

    public int gq() {
        return this.gq;
    }

    public int id() {
        return this.id;
    }

    public int jK() {
        return this.jK;
    }

    public int pFY() {
        return this.pFY;
    }
}
