package com.smartdigimkt.x;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a implements Serializable, com.smartdigimkt.w1.a {
    private static String c = "a";
    public int a;
    public int b;

    public int b() {
        return this.a;
    }

    public void a(int i) {
        this.a = i;
    }

    public void b(int i) {
        this.b = i;
    }

    public int c() {
        return this.b;
    }

    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hlp", this.b);
            jSONObject.put(com.smartdigimkt.q0.b.w0, this.a);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public static a b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            a aVar = new a();
            if (jSONObject.has("hlp")) {
                aVar.b(jSONObject.optInt("hlp"));
            }
            if (jSONObject.has(com.smartdigimkt.q0.b.w0)) {
                aVar.a(jSONObject.optInt(com.smartdigimkt.q0.b.w0));
            }
            return aVar;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }
}
