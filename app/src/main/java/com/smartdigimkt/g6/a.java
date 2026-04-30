package com.smartdigimkt.g6;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a {
    public static final String a = "a";

    public static void a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            com.smartdigimkt.k6.c.a().a(obj, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public static void b(Object obj, String str) {
        try {
            com.smartdigimkt.k6.c.a().b(obj, str);
        } catch (Exception e) {
            a(obj, e.getMessage());
        }
    }

    public static void a(Object obj, JSONObject jSONObject) {
        try {
            new JSONObject().put("data", jSONObject);
            com.smartdigimkt.k6.c.a().b(obj, jSONObject.toString());
        } catch (Exception e) {
            a(obj, e.getMessage());
        }
    }
}
