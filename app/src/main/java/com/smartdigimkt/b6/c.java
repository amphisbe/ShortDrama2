package com.smartdigimkt.b6;

import android.webkit.WebView;
import com.smartdigimkt.w6.f;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c {
    f a;
    JSONObject b;
    HashMap<String, Boolean> c = new HashMap<>(3);

    public void a(WebView webView, String str) {
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && str != null && str.contains(next) && this.c.get(next) == null) {
                    this.c.put(next, Boolean.TRUE);
                    webView.loadUrl(this.b.optString(next));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public c(f fVar) {
        JSONObject jSONObject;
        this.a = fVar;
        if (fVar != null) {
            try {
                jSONObject = new JSONObject(fVar.m0());
            } catch (Throwable unused) {
                return;
            }
        } else {
            jSONObject = null;
        }
        this.b = jSONObject;
    }
}
