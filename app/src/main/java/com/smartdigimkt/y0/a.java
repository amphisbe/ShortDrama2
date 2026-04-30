package com.smartdigimkt.y0;

import android.util.Base64;
import android.webkit.WebView;
import com.google.android.gms.ads.AdError;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.n.h;
import com.smartdigimkt.v0.n;
import com.smartdigimkt.v0.v;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    private static final String a = "BannerCallJS";

    public static void a(WebView webView) {
        h.a().a(webView);
    }

    public static void a(WebView webView, float f, float f2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("startX", f);
            jSONObject.put("startY", f2);
            jSONObject.put("scale", v.d(com.smartdigimkt.m6.b.p().k()));
            h.a().a(webView, "webviewshow", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable unused) {
        }
    }

    public static void b(WebView webView) {
        h.a().a(webView);
    }

    public static void a(WebView webView, int i, int i2) {
        try {
            com.smartdigimkt.s4.a.a().c(webView, i, i2);
        } catch (Throwable unused) {
        }
    }

    public static void a(WindVaneWebView windVaneWebView, boolean z) {
        try {
            com.smartdigimkt.s4.a.a().c(windVaneWebView, z ? "true" : TJAdUnitConstants.String.FALSE);
        } catch (Throwable unused) {
        }
    }

    public static void a(WebView webView, int i, int i2, int i3, int i4) {
        String str;
        try {
            int i5 = com.smartdigimkt.m6.b.p().k().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            if (i5 == 2) {
                str = TJAdUnitConstants.String.LANDSCAPE;
            } else {
                str = i5 == 1 ? TJAdUnitConstants.String.PORTRAIT : AdError.UNDEFINED_DOMAIN;
            }
            jSONObject.put("orientation", str);
            jSONObject.put("locked", "true");
            float fG = n.g(com.smartdigimkt.m6.b.p().k());
            float f = n.f(com.smartdigimkt.m6.b.p().k());
            HashMap mapJ = n.j(com.smartdigimkt.m6.b.p().k());
            int iIntValue = ((Integer) mapJ.get("width")).intValue();
            int iIntValue2 = ((Integer) mapJ.get("height")).intValue();
            HashMap map = new HashMap();
            map.put("placementType", "inline");
            map.put("state", "default");
            map.put("viewable", "true");
            map.put("currentAppOrientation", jSONObject);
            float f2 = i;
            float f3 = i2;
            float f4 = i3;
            float f5 = i4;
            com.smartdigimkt.s4.a.a().b(webView, f2, f3, f4, f5);
            com.smartdigimkt.s4.a.a().a(webView, f2, f3, f4, f5);
            com.smartdigimkt.s4.a.a().b(webView, fG, f);
            com.smartdigimkt.s4.a.a().a(webView, iIntValue, iIntValue2);
            com.smartdigimkt.s4.a.a().a(webView, map);
            com.smartdigimkt.s4.a.a().a(webView);
        } catch (Throwable unused) {
        }
    }
}
