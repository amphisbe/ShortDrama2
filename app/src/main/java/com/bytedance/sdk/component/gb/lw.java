package com.bytedance.sdk.component.gb;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.safedk.android.internal.partials.PangleNetworkBridge;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class lw extends gb {
    static final /* synthetic */ boolean LQ = true;
    protected String Ofk;
    protected WebView id;

    @Override // com.bytedance.sdk.component.gb.gb
    public Context gb(LQ lq) {
        Context context = lq.jK;
        if (context != null) {
            return context;
        }
        WebView webView = lq.gb;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.gb.gb
    public void pFY(LQ lq) {
        this.id = lq.gb;
        this.Ofk = lq.ax;
        if (lq.pn) {
            return;
        }
        ax();
    }

    public void ax() {
        if (!LQ && this.id == null) {
            throw new AssertionError();
        }
        PangleNetworkBridge.webviewAddJavascriptInterface(this.id, this, this.Ofk);
    }

    public void gq() {
        this.id.removeJavascriptInterface(this.Ofk);
    }

    @Override // com.bytedance.sdk.component.gb.gb
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.bytedance.sdk.component.gb.gb
    public String gb() {
        return this.id.getUrl();
    }

    @Override // com.bytedance.sdk.component.gb.gb
    public void pFY() {
        super.pFY();
        gq();
    }

    @Override // com.bytedance.sdk.component.gb.gb
    public void gb(String str, YM ym) {
        if (ym != null && !TextUtils.isEmpty(ym.Ofk)) {
            String str2 = ym.Ofk;
            gb(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.gb(str, ym);
    }

    @Override // com.bytedance.sdk.component.gb.gb
    public void gb(String str) {
        gb(str, "javascript:" + this.Ofk + "._handleMessageFromToutiao(" + str + ")");
    }

    private void gb(String str, final String str2) {
        if (this.cHk || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.gb.lw.1
            @Override // java.lang.Runnable
            public void run() {
                if (lw.this.cHk) {
                    return;
                }
                try {
                    lw.this.id.evaluateJavascript(str2, null);
                } catch (Throwable unused) {
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.gq.post(runnable);
        } else {
            runnable.run();
        }
    }
}
