package com.bytedance.sdk.openadsdk.mediation.Is;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY {
    private static Random gb = new SecureRandom();

    public static JSONObject gb(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                try {
                    String strGb = gb(jSONObject.toString());
                    if (TextUtils.isEmpty(strGb)) {
                        jSONObject2.put("message", jSONObject.toString());
                        jSONObject2.put("cypher", 0);
                        return jSONObject2;
                    }
                    jSONObject2.put("message", strGb);
                    jSONObject2.put("cypher", 3);
                    return jSONObject2;
                } catch (Throwable unused) {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                    return jSONObject2;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(th.getMessage());
            }
        }
        return jSONObject2;
    }

    public static String pFY(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strGb = gb(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strGb == null) ? str : gb.pFY(str.substring(49), strSubstring, strGb);
    }

    public static String pFY() {
        String strGb = gb(8);
        if (strGb == null || strGb.length() != 16) {
            return null;
        }
        return strGb;
    }

    public static JSONObject pFY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                if (iOptInt == 3) {
                    strOptString = pFY(strOptString);
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    return PangleNetworkBridge.jsonObjectInit(strOptString);
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strGb = gb();
        String strGb2 = gb(strGb, 32);
        String strPFY = pFY();
        return 3 + strGb + strPFY + ((strGb2 == null || strPFY == null) ? null : gb.gb(str, strPFY, strGb2));
    }

    public static String gb() {
        String strGb = gb(16);
        if (strGb == null || strGb.length() != 32) {
            return null;
        }
        return strGb;
    }

    public static String gb(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String gb(int i) {
        try {
            byte[] bArr = new byte[i];
            gb.nextBytes(bArr);
            return Is.gb(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
