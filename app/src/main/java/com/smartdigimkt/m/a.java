package com.smartdigimkt.m;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.n.h;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a {
    private static int e = 0;
    private static int f = 1;
    private String a;
    private String b;
    private String c;
    private WindVaneWebView d;

    public static a a() {
        return b.a;
    }

    public static class b {
        static a a = new a();

        private b() {
        }
    }

    private a() {
        this.a = "ShakeCacheManager";
    }

    private void b(Object obj, WindVaneWebView windVaneWebView) {
        a(obj, new JSONObject());
    }

    public void a(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.smartdigimkt.q0.b.O, this.c);
            a(obj, jSONObject);
        } catch (JSONException e2) {
            a(obj, e2.getMessage(), new JSONObject());
        }
    }

    public void a(Object obj, WindVaneWebView windVaneWebView, String str, String str2, int i) {
        if ((!TextUtils.isEmpty(this.c) && this.c.equals(str)) || (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(str))) {
            this.c = str2;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    this.b = new JSONObject(str2).optString(CmcdConfiguration.KEY_SESSION_ID);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            this.d = windVaneWebView;
            b(obj, windVaneWebView);
            return;
        }
        a(obj, windVaneWebView, this.c, "cache had changed");
    }

    public void a(Object obj, WindVaneWebView windVaneWebView, String str) {
        if (!TextUtils.isEmpty(this.c) && this.c.equals(str)) {
            this.c = "";
            this.d = null;
            a(obj, windVaneWebView);
            a(obj, new JSONObject());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("currentCache", this.c);
            a(obj, "cache is exception", jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void a(Object obj, WindVaneWebView windVaneWebView, String str, String str2, String str3) {
        if ((str + str2 + str3 + "").equals(this.b)) {
            a(obj, windVaneWebView);
        }
    }

    private void a(Object obj, WindVaneWebView windVaneWebView) {
        if (windVaneWebView != null) {
            h.a().a(obj, "releaseShake", "");
        }
    }

    private void a(Object obj, WebView webView, String str, String str2) {
        if (webView != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("currentCache", str);
                a(obj, str2, jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", e);
            jSONObject2.put("message", "");
            jSONObject2.put("data", jSONObject);
            h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e2) {
            a(obj, e2.getMessage(), new JSONObject());
            e2.getMessage();
        }
    }

    public void a(Object obj, String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", f);
            jSONObject2.put("message", str);
            jSONObject2.put("data", jSONObject);
            h.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.getMessage();
        }
    }
}
