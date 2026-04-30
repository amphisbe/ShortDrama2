package com.bytedance.sdk.openadsdk.core.Rct;

import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LQ {
    private final String ax;
    private final String gb;
    private final String gq;
    private final URL pFY;

    public String gb() {
        return this.gb;
    }

    private boolean gb(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public URL ax() {
        return this.pFY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LQ)) {
            return false;
        }
        LQ lq = (LQ) obj;
        if (gb(this.gb, lq.gb) && gb(this.pFY, lq.pFY) && gb(this.ax, lq.ax)) {
            return gb(this.gq, lq.gq);
        }
        return false;
    }

    public JSONObject gq() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apiFramework", "omid");
            jSONObject.put("javascriptResourceUrl", this.pFY.toString());
            if (!TextUtils.isEmpty(this.gb)) {
                jSONObject.put("vendorKey", this.gb);
            }
            if (!TextUtils.isEmpty(this.ax)) {
                jSONObject.put("verificationParameters", this.ax);
            }
            if (!TextUtils.isEmpty(this.gq)) {
                jSONObject.put("verificationNotExecuted", this.gq);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int hashCode() {
        String str = this.gb;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.pFY.hashCode()) * 31;
        String str2 = this.ax;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.gq;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String pFY() {
        return this.ax;
    }

    private LQ(String str, String str2, String str3, String str4) throws MalformedURLException {
        this.gb = str2;
        this.pFY = new URL(str);
        this.ax = str3;
        this.gq = str4;
    }

    public static LQ gb(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new LQ(str, str2, str3, str4);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static LQ gb(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("apiFramework");
            String strOptString2 = jSONObject.optString("javascriptResourceUrl");
            if ("omid".equalsIgnoreCase(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                return new LQ(strOptString2, jSONObject.optString("vendorKey"), jSONObject.optString("verificationParameters"), jSONObject.optString("verificationNotExecuted"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static HashSet<LQ> gb(JSONArray jSONArray) {
        HashSet<LQ> hashSet = new HashSet<>();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    hashSet.add(gb(jSONArray.getJSONObject(i)));
                } catch (Throwable unused) {
                }
            }
        }
        return hashSet;
    }
}
