package com.smartdigimkt.n;

import android.text.TextUtils;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class f extends a {
    private static f a = new f();

    @Override // com.smartdigimkt.v4.b
    public void b(Object obj, String str) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            String str2 = TextUtils.isEmpty(str) ? String.format("javascript:window.OW.onSuccess(%s,'');", bVar.g) : String.format("javascript:window.OW.onSuccess(%s,'%s');", bVar.g, com.smartdigimkt.v4.d.a(str));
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

    public static f a() {
        return a;
    }

    private f() {
    }
}
