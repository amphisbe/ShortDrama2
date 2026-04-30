package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Db {
    private int ax;
    private String gb;
    private String pFY;

    public String gb() {
        return this.gb;
    }

    public String pFY() {
        return this.pFY;
    }

    public int ax() {
        return this.ax;
    }

    public void gb(String str) {
        this.gb = str;
    }

    @Nullable
    public JSONObject gq() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.gb);
            jSONObject.put("ft", this.ax);
            jSONObject.put("fu", this.pFY);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void pFY(String str) {
        this.pFY = str;
    }

    public void gb(int i) {
        this.ax = i;
    }
}
