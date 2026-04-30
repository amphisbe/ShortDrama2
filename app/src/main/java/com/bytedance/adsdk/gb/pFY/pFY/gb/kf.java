package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class kf implements com.bytedance.adsdk.gb.pFY.pFY.gb {
    private Number gb;

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        return this.gb;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public com.bytedance.adsdk.gb.pFY.gq.jK gb() {
        return com.bytedance.adsdk.gb.pFY.gq.cHk.NUMBER;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public String pFY() {
        return this.gb.toString();
    }

    public kf(String str) {
        if (str.indexOf(46) >= 0) {
            Float fValueOf = Float.valueOf(str);
            this.gb = fValueOf;
            if (Float.isInfinite(fValueOf.floatValue())) {
                this.gb = Double.valueOf(str);
                return;
            }
            return;
        }
        try {
            this.gb = Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            this.gb = Long.valueOf(str);
        }
    }

    public String toString() {
        return pFY();
    }
}
