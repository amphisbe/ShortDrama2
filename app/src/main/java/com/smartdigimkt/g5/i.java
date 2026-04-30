package com.smartdigimkt.g5;

import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i {
    public static String a = "i";

    public class a implements Runnable {
        final /* synthetic */ com.smartdigimkt.v6.a X;
        final /* synthetic */ com.smartdigimkt.w6.f Y;
        final /* synthetic */ int Z;
        final /* synthetic */ boolean e0;
        final /* synthetic */ String f0;
        final /* synthetic */ b g0;
        final /* synthetic */ MraidWebView h0;
        final /* synthetic */ String i0;

        /* JADX INFO: renamed from: com.smartdigimkt.g5.i$a$a, reason: collision with other inner class name */
        public class C0761a extends com.smartdigimkt.g5.b {
            boolean b = false;

            public C0761a() {
            }

            @Override // com.smartdigimkt.g5.b, com.smartdigimkt.u4.c
            public void onPageFinished(WebView webView, String str) {
                if (this.b) {
                    return;
                }
                this.b = true;
                if ("about:blank".equals(str)) {
                    a aVar = a.this;
                    String str2 = aVar.f0;
                    b bVar = aVar.g0;
                    if (bVar != null) {
                        bVar.a(com.smartdigimkt.v3.i.a("30005", "Html path is illegal!"));
                        return;
                    }
                    return;
                }
                c.a(webView);
                a aVar2 = a.this;
                MraidWebView mraidWebView = aVar2.h0;
                if (mraidWebView != null) {
                    com.smartdigimkt.r3.d.a(aVar2.i0, mraidWebView);
                }
                a aVar3 = a.this;
                String str3 = aVar3.f0;
                b bVar2 = aVar3.g0;
                if (bVar2 != null) {
                    bVar2.onPageFinished(aVar3.h0, str);
                }
            }

            @Override // com.smartdigimkt.g5.b, com.smartdigimkt.u4.c
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                if (this.b) {
                    return;
                }
                this.b = true;
                super.onReceivedError(webView, i, str, str2);
                com.smartdigimkt.v3.h hVarA = com.smartdigimkt.v3.i.a("10000", i + "_" + str);
                String str3 = a.this.f0;
                hVarA.c();
                b bVar = a.this.g0;
                if (bVar != null) {
                    bVar.a(hVarA);
                }
            }

            @Override // com.smartdigimkt.g5.b, com.smartdigimkt.u4.c
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                if (this.b) {
                    return;
                }
                this.b = true;
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                com.smartdigimkt.v3.h hVarA = com.smartdigimkt.v3.i.a("10000", sslError != null ? sslError.toString() : "onReceivedSslError");
                String str = a.this.f0;
                hVarA.c();
                b bVar = a.this.g0;
                if (bVar != null) {
                    bVar.a(hVarA);
                }
            }
        }

        public a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, int i, boolean z, String str, b bVar, MraidWebView mraidWebView, String str2) {
            this.X = aVar;
            this.Y = fVar;
            this.Z = i;
            this.e0 = z;
            this.f0 = str;
            this.g0 = bVar;
            this.h0 = mraidWebView;
            this.i0 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.i7.d.a(this.X, this.Y, this.Z, this.e0);
            String str = i.a;
            d dVar = new d();
            k kVar = new k(this.f0);
            kVar.a(new C0761a());
            this.h0.setWebViewClient(kVar);
            this.h0.setObject(dVar);
            this.h0.loadUrl(this.f0);
        }
    }

    public interface b {
        void a(com.smartdigimkt.v3.h hVar);

        void onPageFinished(WebView webView, String str);
    }

    public static String a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar) {
        com.smartdigimkt.w6.f fVar2;
        if (!TextUtils.isEmpty(fVar.P())) {
            if (com.smartdigimkt.k5.e.a().b(fVar, aVar)) {
                fVar2 = fVar;
                com.smartdigimkt.i7.d.a(aVar, fVar2, com.smartdigimkt.k5.e.a().b(), "1", false, "1", "can not inject omsdk js into offer_url");
            } else {
                fVar2 = fVar;
            }
            return fVar2.P();
        }
        if (TextUtils.isEmpty(fVar.K())) {
            return "";
        }
        File fileA = com.smartdigimkt.d7.d.c().a(aVar, fVar);
        if (fileA != null) {
            fileA.toURI().toString();
            return fileA.toURI().toString();
        }
        return com.smartdigimkt.d7.d.c().a(com.smartdigimkt.k5.e.a().a(fVar.K(), fVar, aVar), aVar, fVar);
    }

    public static void a(String str, String str2, MraidWebView mraidWebView, b bVar, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i, boolean z) {
        if (mraidWebView == null) {
            return;
        }
        com.smartdigimkt.l7.b.a().e(new a(aVar, fVar, i, z, str2, bVar, mraidWebView, str));
    }
}
