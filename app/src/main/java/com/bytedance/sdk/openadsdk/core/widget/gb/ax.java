package com.bytedance.sdk.openadsdk.core.widget.gb;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.CJb;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax {
    private final WeakReference<Context> gb;
    private boolean pFY = true;
    private final boolean ax = true;
    private final boolean gq = true;
    private final boolean jK = false;
    private final boolean cHk = true;
    private boolean Czi = true;

    public static ax gb(Context context) {
        return new ax(context);
    }

    public ax pFY(boolean z) {
        this.pFY = z;
        return this;
    }

    public static void pFY(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            CJb.ax(th.toString(), new Object[0]);
        }
    }

    public ax gb(boolean z) {
        this.Czi = z;
        return this;
    }

    private ax(Context context) {
        this.gb = new WeakReference<>(context);
    }

    public void gb(WebView webView) {
        if (webView == null || this.gb.get() == null) {
            return;
        }
        pFY(webView);
        WebSettings settings = webView.getSettings();
        gb(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            CJb.ax("SSWebSettings", e.getMessage());
        }
        try {
            if (this.pFY) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            CJb.ax("SSWebSettings", th.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.Czi) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th2) {
            CJb.ax("SSWebSettings", th2.getMessage());
        }
    }

    private void gb(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            CJb.ax(th.toString(), new Object[0]);
        }
    }

    public static void gb(com.bytedance.sdk.component.id.cHk chk) {
        if (chk == null) {
            return;
        }
        int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("clear_web_cache_new", 0);
        if (iGb == 0) {
            chk.gb(true);
        } else if (iGb == 1) {
            chk.gb(false);
        }
    }
}
