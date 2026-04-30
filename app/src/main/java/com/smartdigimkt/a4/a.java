package com.smartdigimkt.a4;

import com.smartdigimkt.p4.f0;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class a {
    private static final String a = "ClearKeyUtil";

    public static byte[] a(byte[] bArr) {
        return f0.a >= 27 ? bArr : f0.e(a(f0.a(bArr)));
    }

    public static byte[] b(byte[] bArr) {
        if (f0.a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(f0.a(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(b(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(b(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return f0.e(sb.toString());
        } catch (JSONException unused) {
            f0.a(bArr);
            return bArr;
        }
    }

    private a() {
    }

    private static String a(String str) {
        return str.replace('+', '-').replace(IOUtils.DIR_SEPARATOR_UNIX, '_');
    }

    private static String b(String str) {
        return str.replace('-', '+').replace('_', IOUtils.DIR_SEPARATOR_UNIX);
    }
}
