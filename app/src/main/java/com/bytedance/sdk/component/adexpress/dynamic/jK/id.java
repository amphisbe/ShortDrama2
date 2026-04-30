package com.bytedance.sdk.component.adexpress.dynamic.jK;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class id {
    public static void gb(String str, JSONObject jSONObject) {
        JSONObject jSONObjectWM = com.bytedance.sdk.component.adexpress.pFY.WM(str);
        if (jSONObjectWM == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectWM.optJSONObject("values");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        gb(jSONObjectOptJSONObject, jSONObject);
    }

    public static String pFY(String str, String str2) {
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            if (str.indexOf(46) < 0) {
                str = str + ".png";
            }
            return str2 + "static/images/" + str;
        }
        return gb.gb(str);
    }

    public static JSONObject gb(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectWM = com.bytedance.sdk.component.adexpress.pFY.WM(str);
        if (jSONObjectWM == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return gb(jSONObject2, jSONObjectWM.optJSONObject("themeValues"), jSONObject);
    }

    private static void gb(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static JSONObject gb(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String gb(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectWM = com.bytedance.sdk.component.adexpress.pFY.WM(str);
        if (jSONObjectWM == null || (jSONObjectOptJSONObject = jSONObjectWM.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("data");
    }

    public static String gb(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectWM = com.bytedance.sdk.component.adexpress.pFY.WM(str);
        if (jSONObjectWM == null || (jSONObjectOptJSONObject = jSONObjectWM.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(str2);
    }

    public static JSONObject gb(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("values");
    }
}
