package com.smartdigimkt.k5;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.sdk.api.business.omsdk.IOmsdkHandler;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class e {
    private static volatile e b;
    private IOmsdkHandler a;

    public static e a() {
        if (b == null) {
            synchronized (e.class) {
                try {
                    if (b == null) {
                        b = new e();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public boolean b(f fVar, com.smartdigimkt.v6.a aVar) {
        return c() && !TextUtils.isEmpty(fVar.S()) && a(fVar, aVar);
    }

    public boolean c() {
        IOmsdkHandler iOmsdkHandler = this.a;
        if (iOmsdkHandler != null) {
            return iOmsdkHandler.supportOmsdk();
        }
        return false;
    }

    private e() {
    }

    public String b() {
        if (c()) {
            return this.a.getOmsdkVersion();
        }
        return "";
    }

    public void a(IOmsdkHandler iOmsdkHandler) {
        this.a = iOmsdkHandler;
    }

    public String a(String str, f fVar, com.smartdigimkt.v6.a aVar) {
        return (c() && a(fVar, aVar)) ? this.a.injectScriptContentIntoHtml(str, fVar, aVar) : str;
    }

    public b a(Context context, boolean z, f fVar, com.smartdigimkt.v6.a aVar) {
        if (c()) {
            return this.a.createNativeAdSession(context, z, fVar, aVar);
        }
        return null;
    }

    public b a(Context context, WebView webView, f fVar, com.smartdigimkt.v6.a aVar) {
        if (c()) {
            return this.a.createWebViewAdSession(context, webView, fVar, aVar);
        }
        return null;
    }

    private boolean a(f fVar, com.smartdigimkt.v6.a aVar) {
        return !i.g(fVar, aVar) && fVar.v0();
    }
}
