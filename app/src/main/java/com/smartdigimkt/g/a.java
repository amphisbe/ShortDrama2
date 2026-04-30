package com.smartdigimkt.g;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.facebook.share.internal.ShareConstants;
import com.smartdigimkt.d7.d;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJSBridgeImpl;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.f.c;
import com.smartdigimkt.n8.t;
import com.smartdigimkt.u4.b;
import com.vungle.ads.internal.model.AdPayload;
import java.io.FileInputStream;
import java.net.URLDecoder;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a extends b {
    String e;
    com.smartdigimkt.f.a f;
    private c g;
    private final String d = "NativeAdvancedWebViewClient";
    private final String h = com.smartdigimkt.r4.a.b("YkRXhr5AWBPfNgzuH7JQ+2Ha");
    private final String i = com.smartdigimkt.r4.a.b("Y+xgWkl2");

    /* JADX INFO: renamed from: com.smartdigimkt.g.a$a, reason: collision with other inner class name */
    public class C0752a implements ValueCallback<String> {
        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
        }

        public C0752a() {
        }
    }

    private WebResourceResponse a(WebView webView, String str) {
        if (!TextUtils.isEmpty(str) && this.g != null) {
            try {
                String strReplace = str.startsWith("file") ? str.replace(AdPayload.FILE_SCHEME, "") : "";
                if (a(str)) {
                    strReplace = this.g.a(URLDecoder.decode(Uri.parse(str).getQueryParameter(ShareConstants.MEDIA_URI)));
                }
                if (webView.getContext() == null) {
                    com.smartdigimkt.u.a.f().d();
                }
                boolean zA = t.a(strReplace, d.c().b(4));
                boolean z = com.smartdigimkt.b.b.a;
                if (!TextUtils.isEmpty(strReplace) && zA && !strReplace.contains("127.0.0.1") && !strReplace.startsWith("http")) {
                    HashMap map = new HashMap();
                    map.put("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);
                    WebResourceResponse webResourceResponse = new WebResourceResponse("video/mp4", com.smartdigimkt.b0.a.R1, new FileInputStream(strReplace));
                    webResourceResponse.setResponseHeaders(map);
                    boolean z2 = com.smartdigimkt.b.b.a;
                    return webResourceResponse;
                }
                return null;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return a(webView, str);
    }

    @Override // com.smartdigimkt.u4.b, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            try {
                WindVaneWebView windVaneWebView = (WindVaneWebView) webView;
                if (System.currentTimeMillis() - windVaneWebView.lastTouchTime > com.smartdigimkt.r.a.e) {
                    if (com.smartdigimkt.r.a.a(((NativeAdvancedJSBridgeImpl) windVaneWebView.getObject()).getmCampaignList().get(0), windVaneWebView.getUrl(), com.smartdigimkt.r.a.d)) {
                        return false;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            com.smartdigimkt.f.a aVar = this.f;
            if (aVar == null) {
                return true;
            }
            aVar.a(false, str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void b() {
        if (this.g != null) {
            this.g = null;
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return a(webView, webResourceRequest.getUrl().toString());
    }

    public a(String str, com.smartdigimkt.f.a aVar, c cVar) {
        this.e = str;
        this.f = aVar;
        this.g = cVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript("javascript:" + com.smartdigimkt.j5.b.a().b(), new C0752a());
        } catch (Throwable unused) {
        }
    }

    private boolean a(String str) {
        Uri uri;
        String scheme;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (scheme = uri.getScheme()) == null || TextUtils.isEmpty(scheme)) {
            return false;
        }
        return scheme.equals(this.i) || scheme.equals("mb-h5");
    }
}
