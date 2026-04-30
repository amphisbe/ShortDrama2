package com.smartdigimkt.n;

import android.text.TextUtils;
import android.webkit.WebView;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class a implements com.smartdigimkt.v4.b {
    @Override // com.smartdigimkt.v4.b
    public void a(Object obj, String str, String str2) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.MvBridge.fireEvent('%s', '');", str) : String.format("javascript:window.MvBridge.fireEvent('%s','%s');", str, com.smartdigimkt.v4.d.a(str2));
            WindVaneWebView windVaneWebView = bVar.a;
            if (windVaneWebView != null) {
                try {
                    windVaneWebView.loadUrl(str3);
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public void a(WebView webView, String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = String.format("javascript:window.MvBridge.fireEvent('%s', '');", str);
        } else {
            str3 = String.format("javascript:window.MvBridge.fireEvent('%s','%s');", str, com.smartdigimkt.v4.d.a(str2));
        }
        if (webView != null) {
            try {
                webView.loadUrl(str3);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.smartdigimkt.v4.b
    public void a(Object obj, String str) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (TextUtils.isEmpty(str)) {
                String.format("javascript:window.MvBridge.onFailure(%s,'');", bVar.g);
            } else {
                str = com.smartdigimkt.v4.d.a(str);
            }
            String str2 = String.format("javascript:window.MvBridge.onFailure(%s,'%s');", bVar.g, str);
            WindVaneWebView windVaneWebView = bVar.a;
            if (windVaneWebView != null) {
                try {
                    windVaneWebView.loadUrl(str2);
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
