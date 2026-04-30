package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.gb$gb, reason: collision with other inner class name */
    public static class C0230gb {
        static final Random gb = gb.ax();
    }

    public static String ax(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strGb = gb(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strGb == null) ? str : com.bytedance.sdk.component.gq.gb.pFY(str.substring(49), strSubstring, strGb);
    }

    public static JSONObject gb(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : gb(jSONObject.toString());
    }

    public static String pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strGb = gb();
        String strGb2 = gb(strGb, 32);
        String strPFY = pFY();
        return 3 + strGb + strPFY + ((strGb2 == null || strPFY == null) ? null : com.bytedance.sdk.component.gq.gb.gb(str, strPFY, strGb2));
    }

    public static JSONObject gb(String str) {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                try {
                    String strPFY = pFY(str);
                    if (!TextUtils.isEmpty(strPFY)) {
                        jSONObject.put("message", strPFY);
                        jSONObject.put("cypher", 3);
                        return jSONObject;
                    }
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                    return jSONObject;
                } catch (Throwable unused) {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                    return jSONObject;
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return jSONObject;
    }

    public static Random ax() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static String pFY() {
        String strGb = gb(8);
        if (strGb == null || strGb.length() != 16) {
            return null;
        }
        return strGb;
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
            C0230gb.gb.nextBytes(bArr);
            return jK.gb(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
