package com.smartdigimkt.x;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class r implements Serializable, com.smartdigimkt.w1.a {
    public static final String h = "amount_max";
    public static final String i = "callback_rule";
    public static final String j = "virtual_currency";
    public static final String k = "amount";
    public static final String l = "icon";
    public static final String m = "currency_id";
    public static final String n = "name";
    private int a = 0;
    private int b = 1;
    private String c = "";
    private int d = 1;
    private String e = "";
    private int f = 1;
    private String g = "Virtual Item";

    public void a(int i2) {
        this.d = i2;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public int e() {
        return this.f;
    }

    public static r a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        r rVar = new r();
        rVar.b(jSONObject.optInt("amount_max", 0));
        rVar.c(jSONObject.optInt("callback_rule", 1));
        rVar.e(jSONObject.optString("virtual_currency", ""));
        rVar.c(jSONObject.optString("icon", ""));
        rVar.d(jSONObject.optInt("currency_id", 1));
        if (jSONObject.has("amount")) {
            rVar.a(jSONObject.optInt("amount", 1));
        }
        if (jSONObject.has("name")) {
            rVar.d(jSONObject.optString("name", "Virtual Item"));
        }
        return rVar;
    }

    public void b(int i2) {
        this.a = i2;
    }

    public void c(int i2) {
        this.b = i2;
    }

    public void d(int i2) {
        this.f = i2;
    }

    public void e(String str) {
        this.c = str;
    }

    public String f() {
        return this.e;
    }

    public String g() {
        return this.g;
    }

    public String h() {
        return this.c;
    }

    public JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("amount_max", this.a);
            jSONObject.put("callback_rule", this.b);
            jSONObject.put("virtual_currency", this.c);
            jSONObject.put("amount", this.d);
            jSONObject.put("icon", this.e);
            jSONObject.put("currency_id", this.f);
            jSONObject.put("name", this.g);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public static r b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return a(new JSONObject(str));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.g = str;
    }
}
