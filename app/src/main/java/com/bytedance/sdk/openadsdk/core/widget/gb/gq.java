package com.bytedance.sdk.openadsdk.core.widget.gb;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.gq.Rct;
import com.bytedance.sdk.openadsdk.utils.BPf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq extends WebChromeClient {
    private static final String gb = WebChromeClient.class.getSimpleName();
    private Rct ax;
    private com.bytedance.sdk.openadsdk.common.gq gq;
    private final nU pFY;

    public gq(nU nUVar) {
        this.pFY = nUVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        if (!TextUtils.isEmpty(str)) {
            gb(str);
        }
        super.onConsoleMessage(str, i, str2);
    }

    private boolean gb(@NonNull final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.regionMatches(true, 0, "bytedance:", 0, 10)) {
                pn.ax().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.gb.gq.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BPf.gb(Uri.parse(str), gq.this.pFY);
                    }
                });
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public gq(nU nUVar, Rct rct, com.bytedance.sdk.openadsdk.common.gq gqVar) {
        this(nUVar, rct);
        this.gq = gqVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        Rct rct = this.ax;
        if (rct != null) {
            rct.gb(webView, i);
        }
        com.bytedance.sdk.openadsdk.common.gq gqVar = this.gq;
        if (gqVar != null) {
            gqVar.gb(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !gb(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    public gq(nU nUVar, Rct rct) {
        this.pFY = nUVar;
        this.ax = rct;
    }
}
