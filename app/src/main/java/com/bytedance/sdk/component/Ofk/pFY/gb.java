package com.bytedance.sdk.component.Ofk.pFY;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb {
    public int ax;
    public int gb;
    public int gq;
    public int pFY;

    public JSONObject gb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.gb);
            jSONObject.put("sdk_max_thread_num", this.pFY);
            jSONObject.put("app_thread_num", this.ax);
            jSONObject.put("app_max_thread_num", this.gq);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public gb(int i, int i2, int i3, int i4) {
        this.gb = i;
        this.pFY = i2;
        this.ax = i3;
        this.gq = i4;
    }
}
