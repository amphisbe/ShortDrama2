package com.smartdigimkt.o;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class l {
    private static final String r = "l";
    private static final int s = 1;
    private static final int t = 2;
    private static final int u = 0;
    public static long v;
    private int a;
    private int b;
    private com.smartdigimkt.n1.a d;
    private f e;
    private String f;
    private String g;
    private WebView h;
    private boolean i;
    private String j;
    private int k;
    private boolean m;
    boolean n;
    boolean o;
    private boolean l = false;
    private final Runnable p = new d();
    private final Runnable q = new e();
    private Handler c = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ Context Z;

        public a(String str, String str2, Context context) {
            this.X = str;
            this.Y = str2;
            this.Z = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            lVar.a(this.X, this.Y, this.Z, lVar.f);
        }
    }

    public class b extends WebViewClient {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            try {
                synchronized (l.r) {
                    l.this.m = true;
                    l.this.b();
                    l.this.f();
                }
                if (l.this.e != null) {
                    l.this.e.a(-1, webView.getUrl(), "WebView render process crash.", l.this.j);
                }
                if (webView != null) {
                    webView.destroy();
                }
                return true;
            } catch (Throwable th) {
                String unused = l.r;
                th.getMessage();
                return true;
            }
        }

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public boolean a() {
            l lVar = l.this;
            return lVar.n || lVar.o;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                webView.loadUrl("javascript:window.navigator.vibrate([]);");
                if (l.this.m) {
                    l.this.k = 0;
                    l.this.f();
                    return;
                }
                l.this.o = false;
                if (webView.getTag() == null) {
                    webView.setTag("has_first_started");
                } else {
                    l.this.n = true;
                }
                synchronized (l.r) {
                    try {
                        l.this.f = str;
                        if (l.this.e == null || !l.this.e.a(str)) {
                            l.this.h();
                        } else {
                            l.this.m = true;
                            l.this.f();
                        }
                    } finally {
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                webView.loadUrl("javascript:window.navigator.vibrate([]);");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            String unused = l.r;
            webView.getUrl();
            synchronized (l.r) {
                l.this.m = true;
                l.this.b();
                l.this.f();
            }
            if (l.this.e != null) {
                l.this.e.a(i, webView.getUrl(), str, l.this.j);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            try {
                String unused = l.r;
                if (com.smartdigimkt.b.b.r && sslErrorHandler != null) {
                    sslErrorHandler.cancel();
                }
                if (!TextUtils.isEmpty(this.a)) {
                    TextUtils.isEmpty(this.b);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            synchronized (l.r) {
                try {
                    String unused = l.r;
                    l lVar = l.this;
                    lVar.o = true;
                    lVar.c();
                    if (!l.this.m) {
                        l.this.f = str;
                        if (l.this.e != null && l.this.e.c(str)) {
                            l.this.m = true;
                            l.this.d();
                            l.this.f();
                            return true;
                        }
                        if (l.this.i) {
                            HashMap map = new HashMap();
                            if (l.this.h.getUrl() != null) {
                                map.put("Referer", l.this.h.getUrl());
                            }
                            l.this.h.loadUrl(str, map);
                        } else {
                            l.this.h.loadUrl(str);
                        }
                        return true;
                    }
                    l.this.d();
                    l.this.f();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class c extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return true;
        }

        public c() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i == 100) {
                try {
                    String unused = l.r;
                    webView.getUrl();
                    webView.loadUrl("javascript:window.navigator.vibrate([]);");
                    if (!l.this.m) {
                        l lVar = l.this;
                        if (!lVar.o) {
                            lVar.g();
                        }
                    }
                    if (l.this.e != null) {
                        l.this.e.b(webView.getUrl());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.l = true;
            l.this.k = 1;
            String unused = l.r;
            int unused2 = l.this.b;
            l.this.e();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.l = true;
            l.this.k = 2;
            String unused = l.r;
            int unused2 = l.this.a;
            l.this.e();
        }
    }

    public interface f {
        void a(int i, String str, String str2, String str3);

        void a(String str, boolean z, String str2);

        boolean a(String str);

        boolean b(String str);

        boolean c(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.c.removeCallbacks(this.p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.c.removeCallbacks(this.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        synchronized (r) {
            try {
                b();
                this.h.destroy();
                f fVar = this.e;
                if (fVar != null) {
                    fVar.a(this.f, this.l, this.j);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        synchronized (r) {
            try {
                b();
                f fVar = this.e;
                if (fVar != null) {
                    fVar.a(this.f, this.l, this.j);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        c();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        d();
        j();
    }

    private void i() {
        this.c.postDelayed(this.p, this.b);
    }

    private void j() {
        this.c.postDelayed(this.q, this.a);
    }

    public l() {
        this.a = 15000;
        this.b = 3000;
        com.smartdigimkt.n1.a aVarC = com.smartdigimkt.n1.b.b().c(com.smartdigimkt.u.a.f().a());
        this.d = aVarC;
        if (aVarC == null) {
            this.d = com.smartdigimkt.n1.b.b().a();
        }
        this.i = this.d.u1();
        this.a = (int) this.d.V0();
        this.b = (int) this.d.V0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        c();
        d();
    }

    public void a(String str, String str2, Context context, String str3, String str4, f fVar) {
        if (fVar != null) {
            this.g = str4;
            this.f = str3;
            this.e = fVar;
            a(str, str2, context);
            return;
        }
        throw new NullPointerException("OverrideUrlLoadingListener can not be null");
    }

    public void a(String str, String str2, Context context, String str3, f fVar) {
        if (fVar != null) {
            this.f = str3;
            this.e = fVar;
            a(str, str2, context);
            return;
        }
        throw new NullPointerException("OverrideUrlLoadingListener can not be null");
    }

    private void a(String str, String str2, Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            a(str, str2, context, this.f);
        } else {
            this.c.post(new a(str, str2, context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, Context context, String str3) {
        try {
            a(context, str, str2);
            if (!TextUtils.isEmpty(this.g)) {
                this.h.getSettings().setDefaultTextEncodingName(com.smartdigimkt.b0.a.R1);
                this.b = 2000;
                this.a = 2000;
                this.h.loadDataWithBaseURL(str3, this.g, "*/*", com.smartdigimkt.b0.a.R1, str3);
                return;
            }
            if (this.i) {
                HashMap map = new HashMap();
                if (this.h.getUrl() != null) {
                    map.put("Referer", this.h.getUrl());
                }
                this.h.loadUrl(str3, map);
                return;
            }
            this.h.loadUrl(str3);
        } catch (Throwable th) {
            try {
                f fVar = this.e;
                if (fVar != null) {
                    fVar.a(0, this.f, th.getMessage(), this.j);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void a(Context context, String str, String str2) {
        WebView webView = new WebView(context);
        this.h = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.h.getSettings().setCacheMode(2);
        this.h.getSettings().setLoadsImagesAutomatically(false);
        this.h.setWebViewClient(new b(str2, str));
        this.h.setWebChromeClient(new c());
    }
}
