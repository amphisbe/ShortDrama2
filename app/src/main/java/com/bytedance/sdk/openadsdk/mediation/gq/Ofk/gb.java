package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private String[] Czi;
    private String Db;
    private String[] Is;
    private String[] LQ;
    private String[] Ofk;
    private String Rct;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.pFY.gb.gb ax;
    private JSONObject cHk;
    private String gb;
    private String gq;
    private String[] id;
    private int jK;
    private String pFY;
    private double pn;

    public gb(String str, String str2, String str3, String str4, String str5, String str6, int i, JSONObject jSONObject, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String str7, String str8, double d) {
        this.gq = "0";
        this.jK = 2000;
        this.gb = str2;
        this.pFY = str3;
        this.ax = new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.pFY.gb.gb(str, str2, str3, str4, str5);
        if ("0".equals(str6) || "1".equals(str6)) {
            this.gq = str6;
        }
        this.jK = i;
        this.cHk = jSONObject;
        this.Czi = strArr;
        this.Ofk = strArr2;
        this.id = strArr3;
        this.LQ = strArr4;
        this.Is = strArr5;
        this.Rct = str7;
        this.Db = str8;
        this.pn = d;
    }

    public String gb() {
        return this.gb;
    }

    public static gb gb(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("app_id");
        String strOptString2 = jSONObject.optString("app_key");
        String strOptString3 = jSONObject.optString("custom_type");
        return new gb(str, strOptString, strOptString2, jSONObject.optString("adapter_class_name"), strOptString3, jSONObject.optString("no_initialize", "0"), jSONObject.optInt("token_time_out", 2000), jSONObject.optJSONObject("server_params"), gb(jSONObject, "iv"), gb(jSONObject, "rv"), gb(jSONObject, "banner"), gb(jSONObject, "native_ad"), gb(jSONObject, "open"), jSONObject.optString("price_key", ""), jSONObject.optString("unit_key", ""), jSONObject.optDouble("ex_rate", 1.0d));
    }

    public JSONObject Czi() {
        return this.cHk;
    }

    public String Db() {
        return this.Rct;
    }

    public String[] Is() {
        return this.LQ;
    }

    public String[] LQ() {
        return this.id;
    }

    public String[] Ofk() {
        return this.Czi;
    }

    public String[] Rct() {
        return this.Is;
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.pFY.gb.gb ax() {
        return this.ax;
    }

    public int cHk() {
        return this.jK;
    }

    public boolean gq() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.pFY.gb.gb gbVar = this.ax;
        return gbVar != null && gbVar.ax();
    }

    public String[] id() {
        return this.Ofk;
    }

    public boolean jK() {
        return "1".equals(this.gq);
    }

    public double kf() {
        return this.pn;
    }

    public String pFY() {
        return this.pFY;
    }

    public String pn() {
        return this.Db;
    }

    public String toString() {
        return "AdNetworkConfValue{mAppId='" + this.gb + "', mAppKey='" + this.pFY + "', mGMCustomConfig=" + this.ax + AbstractJsonLexerKt.END_OBJ;
    }

    public static String[] gb(JSONObject jSONObject, String str) {
        JSONArray jSONArray;
        try {
            if (!jSONObject.has(str) || (jSONArray = jSONObject.getJSONArray(str)) == null) {
                return null;
            }
            String[] strArr = new String[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                strArr[i] = jSONArray.getString(i);
            }
            return strArr;
        } catch (Throwable unused) {
            return null;
        }
    }
}
