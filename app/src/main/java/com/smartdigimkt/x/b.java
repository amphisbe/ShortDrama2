package com.smartdigimkt.x;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b implements Serializable, com.smartdigimkt.w1.a {
    private static final String k = "https://img.toponad.com/sdk/app-permissions.html?key=";
    private static String l = "app_name";
    private static String m = "perm_desc";
    private static String n = "ori_perm_desc";
    private static String o = "ori_perm_all";
    private static String p = "pri_url";
    private static String q = "upd_time";
    private static String r = "app_ver";
    private static String s = "dev_name";
    private String a;
    private String b;
    private ArrayList<String> c = new ArrayList<>(3);
    private ArrayList<String> d = new ArrayList<>(3);
    private ArrayList<String> e = new ArrayList<>(3);
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;

    private static b a(b bVar) {
        return bVar == null ? new b() : bVar;
    }

    public String b() {
        return this.b;
    }

    public void c(String str) {
        this.b = str;
    }

    public void d(ArrayList<String> arrayList) {
        this.d = arrayList;
    }

    public String e() {
        return this.a;
    }

    public void f(String str) {
        this.a = str;
    }

    public void g(String str) {
        this.f = str;
    }

    public ArrayList<String> h() {
        return this.d;
    }

    public String i() {
        return this.f;
    }

    public JSONObject l() {
        try {
            JSONObject jSONObject = new JSONObject(this.a);
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ArrayList<String> a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.optString(i));
        }
        return arrayList;
    }

    public void b(ArrayList<String> arrayList) {
        this.e = arrayList;
    }

    public void c(ArrayList<String> arrayList) {
        this.c = arrayList;
    }

    public void d(String str) {
        this.i = str;
    }

    public void e(String str) {
        this.j = str;
    }

    public ArrayList<String> f() {
        return this.e;
    }

    public ArrayList<String> g() {
        return this.c;
    }

    public void h(String str) {
        this.g = str;
    }

    public void i(String str) {
        this.h = str;
    }

    public String j() {
        return this.g;
    }

    public String k() {
        return this.h;
    }

    public String toString() {
        return "ApkDisplayInfo{appName='" + this.b + "', permDescJArray=" + this.c + ", permDescOriJArray=" + this.d + ", permDescAll=" + this.e + ", priUrl='" + this.g + "', updateTime='" + this.h + "', appVersion='" + this.i + "', devName='" + this.j + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public static b b(String str) {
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

    public String c() {
        return this.i;
    }

    public String d() {
        return this.j;
    }

    public static JSONArray a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < arrayList.size(); i++) {
            jSONArray.put(arrayList.get(i));
        }
        return jSONArray;
    }

    public static b a(JSONObject jSONObject) {
        b bVarA = null;
        if (jSONObject != null) {
            if (jSONObject.has(l)) {
                bVarA = a((b) null);
                bVarA.c(jSONObject.optString(l));
            }
            if (jSONObject.has(m)) {
                bVarA = a(bVarA);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(m);
                if (jSONArrayOptJSONArray != null) {
                    bVarA.c(a(jSONArrayOptJSONArray));
                    ArrayList<String> arrayListF = bVarA.f();
                    String str = k;
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        try {
                            if (jSONArrayOptJSONArray.get(i) instanceof String) {
                                str = i == 0 ? str + jSONArrayOptJSONArray.optString(i) : str + "," + jSONArrayOptJSONArray.optString(i);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    bVarA.g(str);
                    bVarA.b(arrayListF);
                }
            }
            if (jSONObject.has(n)) {
                bVarA = a(bVarA);
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(n);
                if (jSONArrayOptJSONArray2 != null) {
                    bVarA.d(a(jSONArrayOptJSONArray2));
                    ArrayList<String> arrayListF2 = bVarA.f();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        try {
                            Object obj = jSONArrayOptJSONArray2.get(i2);
                            if (obj instanceof String) {
                                arrayListF2.add((String) obj);
                            }
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                    }
                    bVarA.b(arrayListF2);
                }
            }
            if (jSONObject.has(p)) {
                bVarA = a(bVarA);
                bVarA.h(jSONObject.optString(p));
            }
            if (jSONObject.has(q)) {
                bVarA = a(bVarA);
                bVarA.i(jSONObject.optString(q));
            }
            if (jSONObject.has(r)) {
                bVarA = a(bVarA);
                bVarA.d(jSONObject.optString(r));
            }
            if (jSONObject.has(s)) {
                bVarA = a(bVarA);
                bVarA.e(jSONObject.optString(s));
            }
            if (bVarA != null) {
                bVarA.f(jSONObject.toString());
            }
        }
        return bVarA;
    }
}
