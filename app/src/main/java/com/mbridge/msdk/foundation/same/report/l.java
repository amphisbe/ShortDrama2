package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.p0;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class l {
    private final Map<String, String> a;
    private final String b;

    public static class b {
        private final Map<String, String> a = new HashMap();
        private final String b;

        public l a() {
            return new l(this);
        }

        public b(String str) {
            this.b = str;
        }
    }

    private void a(Map<String, String> map, JSONObject jSONObject) {
        if (map == null || map.isEmpty() || jSONObject == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                jSONObject.put(str, a(map.get(str)));
            }
        } catch (Exception e) {
            p0.b("SameCommonReporter", e.getMessage());
        }
    }

    private l(b bVar) {
        this.b = bVar.b;
        this.a = bVar.a;
    }

    public void b(String str) {
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", this.b);
            a(this.a, jSONObject);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Throwable th) {
            p0.b("SameCommonReporter", th.getMessage());
        }
    }

    private String a(String str) {
        try {
            return URLEncoder.encode(str, com.smartdigimkt.b0.a.R1);
        } catch (Exception unused) {
            return str;
        }
    }
}
