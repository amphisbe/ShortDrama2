package com.bytedance.sdk.openadsdk.Wm.pFY;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    private final float ax;
    private final int gb;
    private final int pFY;

    public static JSONObject gb(gb gbVar) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", gbVar.gb);
        jSONObject.put("height", gbVar.pFY);
        jSONObject.put("alpha", gbVar.ax);
        return jSONObject;
    }

    public gb(int i, int i2, float f) {
        this.gb = i;
        this.pFY = i2;
        this.ax = f;
    }
}
