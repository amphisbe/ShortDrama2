package com.bytedance.sdk.component.utils;

import android.webkit.WebView;
import com.safedk.android.internal.partials.PangleNetworkBridge;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pn {
    private static final gb gb = new pFY();

    public static class gb {
        private gb() {
        }

        public void gb(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                PangleNetworkBridge.webviewLoadUrl(webView, str);
            } catch (Throwable unused) {
            }
        }
    }

    public static class pFY extends gb {
        private pFY() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.pn.gb
        public void gb(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (Throwable th) {
                    boolean z = th instanceof IllegalStateException;
                }
            }
            try {
                PangleNetworkBridge.webviewLoadUrl(webView, str);
            } catch (Throwable unused) {
            }
        }
    }

    public static void gb(WebView webView, String str) {
        gb.gb(webView, str);
    }
}
