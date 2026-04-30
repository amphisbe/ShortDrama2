package com.smartdigimkt.z2;

import android.content.res.Configuration;
import android.util.Base64;
import android.webkit.WebView;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class h extends a {
    private static final String i = "orientation";
    private static final String j = "onSystemPause";
    private static final String k = "onSystemResume";
    private static final String l = "onSystemDestory";
    private static final String m = "onSystemBackPressed";
    private static final String n = "portrait";
    private static final String o = "landscape";
    private WebView g;
    private int h = 0;

    @Override // com.smartdigimkt.z2.a, com.smartdigimkt.x2.a
    public void a(Configuration configuration) {
        super.a(configuration);
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", "landscape");
            } else {
                jSONObject.put("orientation", "portrait");
            }
            com.smartdigimkt.n.h.a().a(this.g, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public h(WebView webView) {
        this.g = webView;
    }

    @Override // com.smartdigimkt.z2.a, com.smartdigimkt.x2.a
    public void b() {
        super.b();
        com.smartdigimkt.n.h.a().a(this.g, "onSystemDestory", "");
    }

    @Override // com.smartdigimkt.z2.a, com.smartdigimkt.x2.a
    public void d() {
        super.d();
        this.h = 0;
        com.smartdigimkt.n.h.a().a(this.g, "onSystemResume", "");
    }

    @Override // com.smartdigimkt.z2.a, com.smartdigimkt.x2.a
    public void e() {
        super.e();
        com.smartdigimkt.n.h.a().a(this.g, m, "");
    }

    @Override // com.smartdigimkt.z2.a, com.smartdigimkt.x2.a
    public void g() {
        super.g();
        this.h = 1;
        com.smartdigimkt.n.h.a().a(this.g, "onSystemPause", "");
    }

    @Override // com.smartdigimkt.z2.a, com.smartdigimkt.x2.a
    public void a(int i2) {
        super.a(i2);
        this.h = i2;
    }

    @Override // com.smartdigimkt.z2.a, com.smartdigimkt.x2.a
    public int a() {
        return this.h;
    }
}
