package com.smartdigimkt.sdk.basead.webtemplet;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.smartdigimkt.h6.e;
import com.smartdigimkt.r3.d;
import com.smartdigimkt.v3.h;
import com.smartdigimkt.v3.i;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class b {
    private static final String a = "b";
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = -999;

    public class a implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ WTWebView Y;
        final /* synthetic */ f Z;
        final /* synthetic */ com.smartdigimkt.v6.a e0;
        final /* synthetic */ int f0;
        final /* synthetic */ String g0;
        final /* synthetic */ InterfaceC0881b h0;
        final /* synthetic */ Object i0;

        /* JADX INFO: renamed from: com.smartdigimkt.sdk.basead.webtemplet.b$a$a, reason: collision with other inner class name */
        public class C0880a extends com.smartdigimkt.g6.b {
            boolean a = false;

            public C0880a() {
            }

            @Override // com.smartdigimkt.g6.b, com.smartdigimkt.g6.c
            public void a(WebView webView) {
                a aVar = a.this;
                if (aVar.f0 == 1) {
                    d.a(aVar.g0, aVar.Y);
                }
                if (this.a) {
                    return;
                }
                this.a = true;
                String unused = b.a;
                a aVar2 = a.this;
                String str = aVar2.X;
                InterfaceC0881b interfaceC0881b = aVar2.h0;
                if (interfaceC0881b != null) {
                    interfaceC0881b.a(aVar2.Y);
                }
            }

            @Override // com.smartdigimkt.g6.b, com.smartdigimkt.g6.c
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                h hVarA;
                if (this.a) {
                    return;
                }
                this.a = true;
                a.this.Y.release();
                super.onReceivedError(webView, i, str, str2);
                if (i == -999) {
                    hVarA = i.a("30010", i + "_" + str);
                } else {
                    hVarA = i.a("10000", i + "_" + str);
                }
                String unused = b.a;
                String str3 = a.this.X;
                hVarA.c();
                InterfaceC0881b interfaceC0881b = a.this.h0;
                if (interfaceC0881b != null) {
                    interfaceC0881b.a(hVarA);
                }
            }

            @Override // com.smartdigimkt.g6.b, com.smartdigimkt.g6.c
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                if (this.a) {
                    return;
                }
                this.a = true;
                a.this.Y.release();
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                h hVarA = i.a("10000", sslError != null ? sslError.toString() : "onReceivedSslError");
                String unused = b.a;
                String str = a.this.X;
                hVarA.c();
                InterfaceC0881b interfaceC0881b = a.this.h0;
                if (interfaceC0881b != null) {
                    interfaceC0881b.a(hVarA);
                }
            }

            @Override // com.smartdigimkt.g6.b, com.smartdigimkt.g6.c
            public void onRenderProcessGone(WebView webView) {
                super.onRenderProcessGone(webView);
                if (!this.a) {
                    this.a = true;
                    a.this.Y.release();
                    h hVarA = i.a("10000", "onRenderProcessGone");
                    String unused = b.a;
                    String str = a.this.X;
                    hVarA.c();
                    InterfaceC0881b interfaceC0881b = a.this.h0;
                    if (interfaceC0881b != null) {
                        interfaceC0881b.a(hVarA);
                    }
                }
            }
        }

        public a(String str, WTWebView wTWebView, f fVar, com.smartdigimkt.v6.a aVar, int i, String str2, InterfaceC0881b interfaceC0881b, Object obj) {
            this.X = str;
            this.Y = wTWebView;
            this.Z = fVar;
            this.e0 = aVar;
            this.f0 = i;
            this.g0 = str2;
            this.h0 = interfaceC0881b;
            this.i0 = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            String unused = b.a;
            WTWebView wTWebView = this.Y;
            f fVar = this.Z;
            com.smartdigimkt.v6.a aVar = this.e0;
            boolean z = true;
            if (this.f0 != 1) {
                z = false;
            }
            wTWebView.initData(fVar, aVar, z);
            this.Y.setWebViewListener(new C0880a());
            Object obj = this.i0;
            if (obj instanceof e) {
                ((e) obj).a(this.Z, this.e0);
            }
            this.Y.setJsCommunicationObject(this.i0);
            this.Y.loadUrl(this.X);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.sdk.basead.webtemplet.b$b, reason: collision with other inner class name */
    public interface InterfaceC0881b {
        void a(WebView webView);

        void a(h hVar);
    }

    public static void a(String str, String str2, WTWebView wTWebView, InterfaceC0881b interfaceC0881b, f fVar, com.smartdigimkt.v6.a aVar, int i, Object obj) {
        if (wTWebView == null) {
            h hVarA = i.a("10000", "wtWebView is null");
            hVarA.c();
            if (interfaceC0881b != null) {
                interfaceC0881b.a(hVarA);
                return;
            }
            return;
        }
        if (obj == null) {
            h hVarA2 = i.a("10000", "h5 template not support this format");
            hVarA2.c();
            if (interfaceC0881b != null) {
                interfaceC0881b.a(hVarA2);
            }
        }
        com.smartdigimkt.l7.b.a().e(new a(str2, wTWebView, fVar, aVar, i, str, interfaceC0881b, obj));
    }
}
