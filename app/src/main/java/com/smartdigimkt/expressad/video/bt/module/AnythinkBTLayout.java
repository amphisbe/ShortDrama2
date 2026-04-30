package com.smartdigimkt.expressad.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.webkit.WebView;
import com.smartdigimkt.n.h;
import com.smartdigimkt.x.d;
import com.smartdigimkt.z1.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class AnythinkBTLayout extends BTBaseView {
    private static final String v0 = "portrait";
    private static final String w0 = "landscape";
    private WebView u0;

    public AnythinkBTLayout(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.expressad.video.bt.module.BTBaseView
    public void init(Context context) {
    }

    @Override // com.smartdigimkt.expressad.video.bt.module.BTBaseView
    public void onDestory() {
    }

    public AnythinkBTLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.u0 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", BTBaseView.s0);
                jSONObject2.put("id", getInstanceId());
                jSONObject2.put("eventName", str);
                jSONObject2.put("data", jSONObject);
                h.a().a(this.u0, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                c.c().a(this.u0, "broadcast", getInstanceId());
            }
        }
    }

    public void notifyEvent(String str) {
        WebView webView = this.u0;
        if (webView != null) {
            BTBaseView.a(webView, str, this.h0);
        }
    }

    public void onBackPressed() {
        if (this.u0 != null) {
            c.c().a(this.u0, "onSystemBackPressed", this.h0);
        }
    }

    @Override // com.smartdigimkt.expressad.video.bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (this.u0 != null) {
            try {
                d dVar = this.f0;
                if (dVar == null || !dVar.H2()) {
                    JSONObject jSONObject = new JSONObject();
                    if (configuration.orientation == 2) {
                        jSONObject.put("orientation", "landscape");
                    } else {
                        jSONObject.put("orientation", "portrait");
                    }
                    jSONObject.put("instanceId", this.h0);
                    h.a().a(this.u0, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setWebView(WebView webView) {
        this.u0 = webView;
    }
}
