package com.smartdigimkt.z2;

import android.util.Base64;
import android.webkit.WebView;
import com.smartdigimkt.expressad.video.module.AnythinkVideoView;
import com.smartdigimkt.v0.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class l extends e {
    private static final String o = "onVideoStatusNotify";
    private static final String p = "onJSClick";
    private static final String q = "onVideoProgressNotify";
    private static final String r = "webviewshow";
    private static final String s = "showDataInfo";
    private static final String t = "portrait";
    private static final String u = "landscape";
    private WebView n;

    @Override // com.smartdigimkt.z2.e, com.smartdigimkt.x2.g
    public void a() {
        super.a();
        com.smartdigimkt.n.h.a().a(this.n);
    }

    public l(WebView webView) {
        this.n = webView;
    }

    @Override // com.smartdigimkt.z2.e, com.smartdigimkt.x2.g
    public void a(int i) {
        super.a(i);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            com.smartdigimkt.n.h.a().a(this.n, o, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.e, com.smartdigimkt.x2.g
    public void a(int i, String str) {
        super.a(i, str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i);
            jSONObject.put("pt", str);
            com.smartdigimkt.n.h.a().a(this.n, p, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.z2.e, com.smartdigimkt.x2.g
    public void a(AnythinkVideoView.t tVar) {
        super.a(tVar);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", a(tVar.a, tVar.b));
            jSONObject.put("time", String.valueOf(tVar.a));
            jSONObject.put("duration", String.valueOf(tVar.b));
            com.smartdigimkt.n.h.a().a(this.n, q, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String a(int i, int i2) {
        if (i2 != 0) {
            try {
                return v.a(Double.valueOf(i / i2)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i2 + "";
    }

    @Override // com.smartdigimkt.z2.e, com.smartdigimkt.x2.g
    public void a(Object obj) {
        String strEncodeToString;
        super.a(obj);
        if (obj != null && (obj instanceof String)) {
            strEncodeToString = Base64.encodeToString(obj.toString().getBytes(), 2);
        } else {
            strEncodeToString = "";
        }
        com.smartdigimkt.n.h.a().a(this.n, r, strEncodeToString);
    }

    @Override // com.smartdigimkt.z2.e, com.smartdigimkt.x2.g
    public void a(int i, int i2, int i3, int i4) {
        super.a(i, i2, i3, i4);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String str = "landscape";
            if (i != 2 ? i2 != 2 : i2 == 1) {
                str = "portrait";
            }
            jSONObject2.put("orientation", str);
            jSONObject2.put("screen_width", i3);
            jSONObject2.put("screen_height", i4);
            jSONObject.put("data", jSONObject2);
            com.smartdigimkt.n.h.a().a(this.n, s, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
    }
}
