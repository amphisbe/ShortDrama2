package com.mbridge.msdk.videocommon.entity;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    private String a;
    private String b;

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new a(jSONObject.optString(com.smartdigimkt.f3.b.u), jSONObject.optString(com.smartdigimkt.f3.b.v));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public a(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
