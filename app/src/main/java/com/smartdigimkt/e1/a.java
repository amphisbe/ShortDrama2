package com.smartdigimkt.e1;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.sdk.basead.express.web.BaseWebView;
import com.smartdigimkt.u4.b;
import com.smartdigimkt.x.d;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a extends b {
    private final String d = "BannerWebViewClient";
    String e;
    List<d> f;
    com.smartdigimkt.a1.a g;

    /* JADX INFO: renamed from: com.smartdigimkt.e1.a$a, reason: collision with other inner class name */
    public class C0733a implements ValueCallback<String> {
        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
        }

        public C0733a() {
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // com.smartdigimkt.u4.b, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            BaseWebView baseWebView = (BaseWebView) webView;
            if (System.currentTimeMillis() - baseWebView.lastTouchTime > com.smartdigimkt.r.a.e && com.smartdigimkt.r.a.a(this.f.get(0), baseWebView.getUrl(), com.smartdigimkt.r.a.d)) {
                return false;
            }
            if (this.f.size() > 1) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(com.smartdigimkt.m6.b.p().k(), new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            com.smartdigimkt.a1.a aVar = this.g;
            if (aVar != null) {
                aVar.a(false, str);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public a(String str, List<d> list, com.smartdigimkt.a1.a aVar) {
        this.e = str;
        this.f = list;
        this.g = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript("javascript:" + com.smartdigimkt.j5.b.a().b(), new C0733a());
        } catch (Throwable unused) {
        }
    }
}
