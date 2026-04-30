package com.smartdigimkt.n;

import android.text.TextUtils;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class h extends com.smartdigimkt.v4.a {
    private static h a = new h();

    public static h a() {
        return a;
    }

    @Override // com.smartdigimkt.v4.b
    public void b(Object obj, String str) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            String str2 = TextUtils.isEmpty(str) ? String.format("javascript:window.WindVane.onSuccess(%s,'');", bVar.g) : String.format("javascript:window.WindVane.onSuccess(%s,'%s');", bVar.g, com.smartdigimkt.v4.d.a(str));
            WindVaneWebView windVaneWebView = bVar.a;
            if (windVaneWebView == null || windVaneWebView.isDestroyed()) {
                return;
            }
            try {
                bVar.a.loadUrl(str2);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.smartdigimkt.v4.b
    public void a(Object obj, String str, String str2) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.WindVane.fireEvent('%s', '');", str) : String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, com.smartdigimkt.v4.d.a(str2));
            WindVaneWebView windVaneWebView = bVar.a;
            if (windVaneWebView == null || windVaneWebView.isDestroyed()) {
                return;
            }
            try {
                bVar.a.loadUrl(str3);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private h() {
    }

    @Override // com.smartdigimkt.v4.b
    public void a(Object obj, String str) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (TextUtils.isEmpty(str)) {
                String.format("javascript:window.WindVane.onFailure(%s,'');", bVar.g);
            } else {
                str = com.smartdigimkt.v4.d.a(str);
            }
            String str2 = String.format("javascript:window.WindVane.onFailure(%s,'%s');", bVar.g, str);
            WindVaneWebView windVaneWebView = bVar.a;
            if (windVaneWebView == null || windVaneWebView.isDestroyed()) {
                return;
            }
            try {
                bVar.a.loadUrl(str2);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
