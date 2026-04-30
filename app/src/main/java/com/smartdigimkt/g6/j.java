package com.smartdigimkt.g6;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.smartdigimkt.n8.t;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class j extends WebViewClient {
    private final String a = j.class.getSimpleName();
    private c b;
    private String c;
    g d;

    public void a(WTWebView wTWebView) {
        this.d = new g(wTWebView);
    }

    @RequiresApi(api = 11)
    private WebResourceResponse a(String str) {
        Bitmap bitmapB;
        try {
            if (TextUtils.isEmpty(str) || !h.g(str) || (bitmapB = com.smartdigimkt.d7.b.a(com.smartdigimkt.m6.b.p().k()).b(new com.smartdigimkt.d7.e(1, str), 0, 0)) == null || bitmapB.isRecycled()) {
                return null;
            }
            return new WebResourceResponse(h.d(str), com.smartdigimkt.b0.a.R1, com.smartdigimkt.o8.b.a(bitmapB));
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (("onRenderProcessGone:" + renderProcessGoneDetail) != null) {
            renderProcessGoneDetail.toString();
        }
        if (webView != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                if (webView instanceof WTWebView) {
                    ((WTWebView) webView).release();
                } else {
                    webView.destroy();
                }
            } catch (Throwable unused) {
            }
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.onRenderProcessGone(webView);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (str.startsWith("file:")) {
            String str2 = "";
            String strReplace = str.replace(AdPayload.FILE_SCHEME, "");
            if (!t.a(strReplace, com.smartdigimkt.d7.d.c().b(6))) {
                return null;
            }
            if (str.endsWith(".js")) {
                str2 = "application/javascript";
            } else if (str.endsWith(".html")) {
                str2 = "text/html";
            } else if (str.endsWith(".css")) {
                str2 = "text/css";
            }
            if (!TextUtils.isEmpty(str2)) {
                try {
                    File file = new File(strReplace);
                    if (file.exists()) {
                        return new WebResourceResponse(str2, "UTF-8", new FileInputStream(file));
                    }
                } catch (Throwable unused) {
                }
            }
        }
        WebResourceResponse webResourceResponseA = a(str);
        return webResourceResponseA != null ? webResourceResponseA : super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        c cVar = this.b;
        if (cVar != null) {
            cVar.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.c = str;
        c cVar = this.b;
        if (cVar != null) {
            cVar.onPageStarted(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        c cVar = this.b;
        if (cVar != null) {
            cVar.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        sslError.toString();
        c cVar = this.b;
        if (cVar != null) {
            cVar.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith(h.a)) {
            if (!TextUtils.isEmpty(str) && str.startsWith(h.a) && this.d.c(h.a)) {
                this.d.a(str);
            }
            return true;
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.shouldOverrideUrlLoading(webView, str);
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public void a(c cVar) {
        this.b = cVar;
    }
}
