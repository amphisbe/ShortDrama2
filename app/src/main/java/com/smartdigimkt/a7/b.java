package com.smartdigimkt.a7;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class b extends e {
    public int a;
    public a b;
    public long c;

    @Override // com.smartdigimkt.a7.e
    public JSONObject a() {
        JSONObject jSONObjectC = this.b.C(this.a);
        if (jSONObjectC != null) {
            try {
                jSONObjectC.put("sdk_time", this.c);
                return jSONObjectC;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONObjectC;
    }
}
