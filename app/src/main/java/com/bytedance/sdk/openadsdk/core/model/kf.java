package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class kf {
    private final int gb;
    private final int pFY;

    public int gb() {
        return this.gb;
    }

    public static boolean gb(bwT bwt) {
        if (bwt == null || !bwt.QU() || bwt.bv() == null) {
            return false;
        }
        return bwt.bv().pFY();
    }

    public JSONObject ax() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i = this.gb;
            if (i == 1) {
                jSONObject.put("auto_click", i);
            }
            if (this.pFY == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean pFY() {
        return this.pFY == 1;
    }

    public kf(JSONObject jSONObject) {
        this.gb = jSONObject.optInt("auto_click", 0);
        this.pFY = jSONObject.optInt("hidden_bar", 0);
    }
}
