package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class cHk {
    private int Czi;
    private String gb = "";
    private String pFY = "";
    private String ax = "";
    private String gq = "";
    private double jK = -1.0d;
    private int cHk = -1;

    public String ax() {
        return this.ax;
    }

    public String gb() {
        return this.gb;
    }

    public double gq() {
        return this.jK;
    }

    public String pFY() {
        return this.pFY;
    }

    public String Czi() {
        return this.gq;
    }

    public JSONObject Ofk() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", pFY());
            jSONObject.put("app_size", cHk());
            jSONObject.put("comment_num", jK());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, gb());
            jSONObject.put("package_name", ax());
            jSONObject.put("score", gq());
            jSONObject.put("app_category", Czi());
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax(e.toString(), new Object[0]);
            return jSONObject;
        }
    }

    public void ax(String str) {
        this.ax = str;
    }

    public int cHk() {
        return this.Czi;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public void gq(String str) {
        this.gq = str;
    }

    public int jK() {
        return this.cHk;
    }

    public void pFY(String str) {
        this.pFY = str;
    }

    public void gb(double d) {
        if (d >= 1.0d && d <= 5.0d) {
            this.jK = d;
        } else {
            this.jK = -1.0d;
        }
    }

    public void pFY(int i) {
        this.Czi = i;
    }

    public void gb(int i) {
        if (i <= 0) {
            this.cHk = -1;
        } else {
            this.cHk = i;
        }
    }
}
