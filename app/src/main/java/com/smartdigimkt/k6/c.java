package com.smartdigimkt.k6;

import android.text.TextUtils;
import android.webkit.WebView;
import com.smartdigimkt.g6.e;
import com.smartdigimkt.g6.h;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class c implements a {
    private static volatile c b;
    private final String a = c.class.getSimpleName();

    public static c a() {
        if (b == null) {
            synchronized (c.class) {
                try {
                    if (b == null) {
                        b = new c();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Object obj, String str, String str2) {
        e eVar = (e) obj;
        WTWebView wTWebView = eVar.b;
        if (wTWebView == null || wTWebView.isDestroyed()) {
            return;
        }
        try {
            eVar.b.loadUrl(a(str, str2));
        } catch (Throwable th) {
            a(str, th);
        }
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(WebView webView, String str, String str2) {
        try {
            if ((webView instanceof WTWebView) && ((WTWebView) webView).isDestroyed()) {
                return;
            }
            webView.loadUrl(a(str, str2));
        } catch (Throwable th) {
            a(str, th);
        }
    }

    private String a(String str, String str2) {
        return TextUtils.isEmpty(str2) ? String.format("javascript:window.ATWebTPL.fireEvent('%s', '');", str) : String.format("javascript:window.ATWebTPL.fireEvent('%s','%s');", str, h.c(str2));
    }

    @Override // com.smartdigimkt.k6.a
    public void b(Object obj, String str) {
        if (obj instanceof e) {
            final e eVar = (e) obj;
            final String str2 = TextUtils.isEmpty(str) ? String.format("javascript:window.ATWebTPL.onSuccess('%s','');", eVar.h) : String.format("javascript:window.ATWebTPL.onSuccess('%s','%s');", eVar.h, h.c(str));
            String str3 = eVar.h;
            com.smartdigimkt.l7.b.a().e(new Runnable() { // from class: iL丨i.I丨L
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15499ill.b(eVar, str2);
                }
            });
        }
    }

    @Override // com.smartdigimkt.k6.a
    public void a(final Object obj, final String str, final String str2) {
        if (!(obj instanceof e) || TextUtils.isEmpty(str)) {
            return;
        }
        com.smartdigimkt.l7.b.a().e(new Runnable() { // from class: iL丨i.ILil
            @Override // java.lang.Runnable
            public final void run() {
                this.f15496ill.b(obj, str, str2);
            }
        });
    }

    public void a(final WebView webView, final String str, final String str2) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.smartdigimkt.l7.b.a().e(new Runnable() { // from class: iL丨i.I1I
            @Override // java.lang.Runnable
            public final void run() {
                this.f15492ill.b(webView, str, str2);
            }
        });
    }

    @Override // com.smartdigimkt.k6.a
    public void a(Object obj, String str) {
        if (obj instanceof e) {
            final e eVar = (e) obj;
            final String str2 = TextUtils.isEmpty(str) ? String.format("javascript:window.ATWebTPL.onFailure('%s','');", eVar.h) : String.format("javascript:window.ATWebTPL.onFailure('%s','%s');", eVar.h, h.c(str));
            String str3 = eVar.h;
            com.smartdigimkt.l7.b.a().e(new Runnable() { // from class: iL丨i.l丨Li1LL
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15502ill.a(eVar, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(e eVar, String str) {
        WTWebView wTWebView = eVar.b;
        if (wTWebView == null || wTWebView.isDestroyed()) {
            return;
        }
        try {
            eVar.b.loadUrl(str);
        } catch (Throwable th) {
            a("callSuccess", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(e eVar, String str) {
        WTWebView wTWebView = eVar.b;
        if (wTWebView == null || wTWebView.isDestroyed()) {
            return;
        }
        try {
            eVar.b.loadUrl(str);
        } catch (Throwable th) {
            a("callFailure", th);
        }
    }

    private void a(String str, Throwable th) {
        th.getMessage();
    }
}
