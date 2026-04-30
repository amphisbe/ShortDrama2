package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax {
    private Double ax;
    JSONObject gb;
    JSONObject pFY;

    public static ax gb(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new ax(jSONObject);
        }
        return null;
    }

    public double ax() {
        Double d = this.ax;
        if (d != null) {
            return d.doubleValue();
        }
        JSONObject jSONObject = this.pFY;
        try {
            Double dValueOf = Double.valueOf(Double.parseDouble(jSONObject != null ? jSONObject.optString("usd_unit_type", "1") : "1"));
            this.ax = dValueOf;
            if (dValueOf.doubleValue() <= 0.0d) {
                this.ax = Double.valueOf(1.0d);
            }
        } catch (Throwable unused) {
            this.ax = Double.valueOf(1.0d);
        }
        return this.ax.doubleValue();
    }

    public JSONObject gb() {
        return this.gb;
    }

    public JSONObject pFY() {
        return this.pFY;
    }

    private ax(@NonNull JSONObject jSONObject) {
        this.gb = null;
        this.pFY = null;
        this.pFY = jSONObject.optJSONObject("communal");
        this.gb = jSONObject.optJSONObject("banner");
    }
}
