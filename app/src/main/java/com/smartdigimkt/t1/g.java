package com.smartdigimkt.t1;

import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.smartdigimkt.expressad.splash.js.SplashJSBridgeImpl;
import com.smartdigimkt.expressad.splash.js.SplashJsUtils;
import com.smartdigimkt.expressad.splash.view.ATSplashView;
import com.smartdigimkt.expressad.splash.view.ATSplashWebview;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class g {
    private static final String c = "WebViewRenderManager";
    private boolean a;
    private boolean b;

    public class a extends com.smartdigimkt.k.b {
        final /* synthetic */ c b;
        final /* synthetic */ ATSplashView c;
        final /* synthetic */ com.smartdigimkt.x.d d;

        public a(c cVar, ATSplashView aTSplashView, com.smartdigimkt.x.d dVar) {
            this.b = cVar;
            this.c = aTSplashView;
            this.d = dVar;
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            c cVar = this.b;
            if (cVar != null) {
                cVar.a();
            }
            g.this.b = true;
            if (!this.d.I2()) {
                this.c.setH5Ready(true);
            }
            SplashJsUtils.fireOnJSBridgeConnected(webView);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            c cVar = this.b;
            if (cVar != null) {
                cVar.a(str);
            }
            g.this.b();
            this.c.setH5Ready(false);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            c cVar = this.b;
            if (cVar != null) {
                cVar.a(sslError.toString());
            }
            g.this.b();
            this.c.setH5Ready(false);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void readyState(WebView webView, int i) {
            super.readyState(webView, i);
            c cVar = this.b;
            if (cVar != null) {
                cVar.a(i);
            }
            if (i == 1) {
                g.this.a = true;
                this.c.setH5Ready(true);
            } else {
                g.this.a = false;
                this.c.setH5Ready(false);
            }
        }
    }

    public static class b {
        private static final g a = new g(null);
    }

    public interface c {
        void a();

        void a(int i);

        void a(String str);
    }

    public static class d {
        private String a;
        private String b;
        private com.smartdigimkt.x.d c;
        private String d;
        private boolean e;
        private int f;
        private boolean g;

        public void a(String str) {
            this.d = str;
        }

        public void b(boolean z) {
            this.g = z;
        }

        public String c() {
            return this.d;
        }

        public com.smartdigimkt.x.d a() {
            return this.c;
        }

        public void b(String str) {
            this.a = str;
        }

        public void c(String str) {
            this.b = str;
        }

        public String d() {
            return this.a;
        }

        public String e() {
            return this.b;
        }

        public boolean f() {
            return this.e;
        }

        public boolean g() {
            return this.g;
        }

        public void a(com.smartdigimkt.x.d dVar) {
            this.c = dVar;
        }

        public int b() {
            return this.f;
        }

        public void a(boolean z) {
            this.e = z;
        }

        public void a(int i) {
            this.f = i;
        }
    }

    public /* synthetic */ g(a aVar) {
        this();
    }

    private g() {
        this.a = false;
        this.b = false;
    }

    public static g a() {
        return b.a;
    }

    public void b() {
        this.a = false;
        this.b = false;
    }

    public void a(ATSplashView aTSplashView, d dVar, c cVar) {
        String strN1;
        if (aTSplashView == null || dVar == null) {
            return;
        }
        String strE = dVar.e();
        String strD = dVar.d();
        com.smartdigimkt.x.d dVarA = dVar.a();
        String strC = dVar.c();
        boolean zF = dVar.f();
        int iB = dVar.b();
        ATSplashWebview splashWebview = aTSplashView.getSplashWebview();
        if (splashWebview == null) {
            return;
        }
        SplashJSBridgeImpl splashJSBridgeImpl = new SplashJSBridgeImpl(aTSplashView.getContext(), strD, strE);
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVarA);
        splashJSBridgeImpl.setCampaignList(arrayList);
        splashJSBridgeImpl.setAllowSkip(zF ? 1 : 0);
        splashJSBridgeImpl.setCountdownS(iB);
        aTSplashView.setSplashJSBridgeImpl(splashJSBridgeImpl);
        if (TextUtils.isEmpty(dVarA.N1())) {
            strN1 = dVarA.O1();
        } else {
            strN1 = dVarA.N1();
        }
        String requestId = splashWebview.getRequestId();
        if (!TextUtils.isEmpty(requestId) && requestId.equals(strN1) && (this.a || this.b)) {
            aTSplashView.setH5Ready(true);
            if (cVar != null) {
                cVar.a(1);
                return;
            }
            return;
        }
        b();
        splashWebview.setRequestId(strN1);
        System.currentTimeMillis();
        splashWebview.setWebViewListener(new a(cVar, aTSplashView, dVarA));
        if (!splashWebview.isDestroyed()) {
            splashWebview.loadUrl(strC);
        } else {
            aTSplashView.setH5Ready(false);
        }
    }
}
