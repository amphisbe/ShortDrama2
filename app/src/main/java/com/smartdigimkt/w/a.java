package com.smartdigimkt.w;

import com.smartdigimkt.c0.d;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class a {
    private d a;

    public static class b {
        private static a a = new a();

        private b() {
        }
    }

    public static a a() {
        return b.a;
    }

    private a() {
        this.a = new d(1000);
    }

    public JSONObject a(String str) {
        JSONObject jSONObject = this.a.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        return null;
    }

    public JSONArray b() {
        return new JSONArray((Collection) this.a.a());
    }

    public void a(JSONObject jSONObject, boolean z) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.a.put(next, jSONObject.optJSONObject(next));
            }
        }
    }
}
