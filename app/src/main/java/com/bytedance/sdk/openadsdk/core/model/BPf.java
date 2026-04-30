package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class BPf {
    public static int gb = 1;
    public static int pFY = 2;
    private int ax = 5;
    private int gq = 30;
    private int jK = 70;
    private int cHk = 1;
    private int Czi = gb;
    private int Ofk = 0;
    private int id = 0;
    private int LQ = 3;

    public int Czi() {
        return this.cHk;
    }

    public int Ofk() {
        return this.Czi;
    }

    public int ax() {
        return this.Ofk;
    }

    public int cHk() {
        return this.jK;
    }

    public int gb() {
        return this.LQ;
    }

    public int gq() {
        return this.ax;
    }

    public int jK() {
        return this.gq;
    }

    public int pFY() {
        return this.id;
    }

    public void Czi(int i) {
        this.cHk = i;
    }

    public void Ofk(int i) {
        this.Czi = i;
    }

    public void ax(int i) {
        this.Ofk = i;
    }

    public void cHk(int i) {
        this.jK = i;
    }

    public void gb(int i) {
        this.LQ = i;
    }

    public void gq(int i) {
        this.ax = i;
    }

    public void jK(int i) {
        this.gq = i;
    }

    public void pFY(int i) {
        this.id = i;
    }

    public boolean gb(boolean z) {
        if (z) {
            int i = this.Ofk;
            return i == 1 || i == 3;
        }
        int i2 = this.Ofk;
        return i2 == 3 || i2 == 2;
    }

    public JSONObject gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("ceiling_time", this.ax);
            jSONObject.put("ceiling_ratio", this.gq);
            jSONObject.put("expand_ratio", this.jK);
            jSONObject.put("back_type", this.cHk);
            jSONObject.put("boc_return_type", this.Czi);
            jSONObject.put("pre_render_status", this.Ofk);
            jSONObject.put("pre_render_use_gecko", this.id);
            jSONObject.put("pre_render_add_type", this.LQ);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("InteractionParams", th.getMessage());
            return jSONObject;
        }
    }
}
