package com.smartdigimkt.z1;

import android.text.TextUtils;
import android.util.Base64;
import com.smartdigimkt.n.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b {
    private static final String d = "HandlerH5MessageManager";
    private String a;
    int b;
    int c;

    /* JADX INFO: renamed from: com.smartdigimkt.z1.b$b, reason: collision with other inner class name */
    public static final class C0917b {
        private static b a = new b();

        private C0917b() {
        }
    }

    public static b a() {
        return C0917b.a;
    }

    private b() {
        this.a = "handlerNativeResult";
        this.b = 0;
        this.c = 1;
    }

    public void a(Object obj, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    String strOptString = jSONObject.optString("uniqueIdentifier");
                    String strOptString2 = jSONObject.optString("name");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                        int iOptInt = 0;
                        if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.toString())) {
                            iOptInt = jSONObjectOptJSONObject.optInt("type", 0);
                        }
                        a(this.b, "receivedMessage", obj);
                        if (!strOptString.equalsIgnoreCase("reporter") && strOptString.equalsIgnoreCase("MediaPlayer")) {
                            com.smartdigimkt.z1.a.a().a(obj, strOptString2, jSONArrayOptJSONArray, iOptInt);
                            return;
                        }
                        return;
                    }
                    a(this.c, "module or method is null", obj);
                    return;
                }
            } catch (Exception e) {
                e.getMessage();
                a(this.c, e.getMessage(), obj);
                return;
            } catch (Throwable th) {
                th.getMessage();
                a(this.c, th.getMessage(), obj);
                return;
            }
        }
        a(this.c, "params is null", obj);
    }

    public void a(int i, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("message", str);
            h.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e) {
            e.getMessage();
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
