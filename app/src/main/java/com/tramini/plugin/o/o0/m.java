package com.tramini.plugin.o.o0;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class m {
    public static final int m = 2;
    public static final int o = 1;
    public String n;
    public int o0;
    public String oo;

    public final JSONObject o() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("att_pl", this.o0);
            jSONObject.put("att_ver", this.n);
            jSONObject.put("att_inf", this.oo);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
