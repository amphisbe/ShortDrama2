package com.smartdigimkt.g6;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.smartdigimkt.l6.a;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class g implements com.smartdigimkt.h6.c {
    protected Pattern b;
    protected Context d;
    protected WTWebView e;
    protected Handler f;
    private final String a = g.class.getSimpleName();
    protected final int c = 1;

    public class a implements Runnable {
        final /* synthetic */ e X;

        public a(e eVar) {
            this.X = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e eVar = this.X;
                Object obj = eVar.c;
                a.f fVar = eVar.d;
                if (fVar == null || obj == null) {
                    return;
                }
                fVar.a(obj, eVar, TextUtils.isEmpty(eVar.g) ? JsonUtils.EMPTY_JSON : this.X.g);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.smartdigimkt.h6.c
    public WebView a() {
        return this.e;
    }

    @Override // com.smartdigimkt.h6.c
    public e b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = this.b.matcher(str);
        if (matcher.matches()) {
            e eVar = new e();
            int iGroupCount = matcher.groupCount();
            if (iGroupCount >= 5) {
                eVar.g = matcher.group(5);
            }
            if (iGroupCount >= 3) {
                eVar.e = matcher.group(1);
                eVar.h = matcher.group(2);
                eVar.f = matcher.group(3);
                eVar.b = this.e;
                return eVar;
            }
        }
        return null;
    }

    @Override // com.smartdigimkt.h6.c
    public void a(WTWebView wTWebView) {
        this.e = wTWebView;
    }

    public g(WTWebView wTWebView) {
        Context contextK;
        if (wTWebView != null) {
            contextK = wTWebView.getContext().getApplicationContext();
        } else {
            contextK = com.smartdigimkt.m6.b.p().k();
        }
        this.d = contextK;
        this.e = wTWebView;
    }

    @Override // com.smartdigimkt.h6.c
    public void a(String str) {
        e eVarB;
        if (TextUtils.isEmpty(str) || (eVarB = b(str)) == null) {
            return;
        }
        eVarB.a();
        b(eVarB);
    }

    @Override // com.smartdigimkt.h6.c
    public boolean c(String str) {
        if (h.h(str)) {
            a(h.e(str));
            return true;
        }
        return false;
    }

    @Override // com.smartdigimkt.h6.c
    public void a(Pattern pattern) {
        this.b = pattern;
    }

    private void a(e eVar) {
        com.smartdigimkt.l7.b.a().e(new a(eVar));
    }

    public void b(e eVar) {
        WTWebView wTWebView = eVar.b;
        Object jsObject = wTWebView == null ? null : wTWebView.getJsObject(eVar.e);
        if (jsObject == null) {
            return;
        }
        try {
            a.f fVarA = com.smartdigimkt.l6.a.a(this.d.getClassLoader(), jsObject.getClass().getName()).a(eVar.f, Object.class, String.class);
            fVarA.a();
            if (jsObject instanceof d) {
                eVar.d = fVarA;
                eVar.c = jsObject;
                a(eVar);
            }
        } catch (Throwable unused) {
        }
    }
}
