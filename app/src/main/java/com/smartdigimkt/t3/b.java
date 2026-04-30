package com.smartdigimkt.t3;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b {
    private Map<String, a> a = new HashMap();

    public static class a {
        private static final int d = 1;
        private static final int e = 2;
        private static final int f = 3;
        public String a;
        public int b;
        public String c;

        public String a() {
            int i = this.b;
            return i != 2 ? i != 3 ? this.a : Matcher.quoteReplacement(this.c) : "";
        }
    }

    public void a(JSONArray jSONArray) {
        this.a.clear();
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("macro");
                if (!TextUtils.isEmpty(strOptString)) {
                    a aVar = new a();
                    aVar.a = strOptString;
                    aVar.b = jSONObject.optInt("action", 1);
                    aVar.c = jSONObject.optString("value", "");
                    this.a.put(strOptString, aVar);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public String a(String str, String str2) {
        a aVar;
        Map<String, a> map = this.a;
        return (map == null || (aVar = map.get(str)) == null) ? str2 : aVar.a();
    }
}
