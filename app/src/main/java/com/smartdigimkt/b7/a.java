package com.smartdigimkt.b7;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a {
    private static volatile a f = null;
    private static final String g = "IABTCF_PurposeConsents";
    private static final String h = "IABTCF_TCString";
    private static final String i = "IABTCF_AddtlConsent";
    private static final String j = "IABTCF_VendorConsents";
    private SharedPreferences a;
    private String b;
    private String c;
    private String d;
    private String e;

    public static a a(Context context) {
        if (f == null) {
            synchronized (a.class) {
                try {
                    if (f == null) {
                        f = new a(context);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public String b() {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null ? sharedPreferences.getString(g, "") : this.b;
    }

    public String c() {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null ? sharedPreferences.getString("IABTCF_TCString", "") : "";
    }

    public String d() {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null ? sharedPreferences.getString(j, "") : "";
    }

    private a(Context context) {
        this.a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public String a() {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null ? sharedPreferences.getString(i, "") : "";
    }

    public synchronized JSONObject a(JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(this.c)) {
                this.c = c();
                this.d = a();
            }
            if (jSONObject != null) {
                if (!TextUtils.isEmpty(this.c)) {
                    jSONObject.put("tc_string", this.c);
                }
                if (!TextUtils.isEmpty(this.d)) {
                    jSONObject.put("addtl_consent", this.d);
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
