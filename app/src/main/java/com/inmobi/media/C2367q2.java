package com.inmobi.media;

import android.graphics.Bitmap;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.inmobi.media.C2367q2;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2367q2 extends WebViewClient {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public boolean b;
    public final /* synthetic */ C2287l2 c;
    public final /* synthetic */ Handler d;
    public final /* synthetic */ C2382r2 e;

    public static final void a(C2367q2 this$0, C2287l2 click, Handler handler, C2382r2 this$1, final WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(click, "$click");
        Intrinsics.checkNotNullParameter(handler, "$handler");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        try {
            Thread.sleep((C2478x2.g != null ? r0.getPingInterval() : 0) * 1000);
        } catch (InterruptedException unused) {
        }
        if (this$0.a.get()) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(C2478x2.f(), "access$getTAG$p(...)");
        String str = click.b;
        click.i.set(true);
        handler.post(new Runnable() { // from class: i丨l.丨il1
            @Override // java.lang.Runnable
            public final void run() {
                C2367q2.a(webView);
            }
        });
        this$1.a.a(click, EnumC2337o4.e);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.h.i, view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/q2;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(com.safedk.android.utils.h.i, webView, str);
        safedk_q2_onPageStarted_57905b57cd54517a1a917ecab28af874(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/q2;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.i, webView, i, str, str2);
        safedk_q2_onReceivedError_e4f9ef52f4d6d57c1be00e6e2eb9db73(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/q2;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.i, webView, webResourceRequest, webResourceError);
        safedk_q2_onReceivedError_d60357e5e2cf7eacc8b6332627e0219b(webView, webResourceRequest, webResourceError);
    }

    public void safedk_q2_onPageStarted_57905b57cd54517a1a917ecab28af874(final WebView p0, String p1, Bitmap p2) {
        this.b = false;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue();
        final C2287l2 c2287l2 = this.c;
        final Handler handler = this.d;
        final C2382r2 c2382r2 = this.e;
        scheduledThreadPoolExecutor.submit(new Runnable() { // from class: i丨l.ll1丨111i
            @Override // java.lang.Runnable
            public final void run() {
                C2367q2.a(this.f16441ill, c2287l2, handler, c2382r2, p0);
            }
        });
    }

    public void safedk_q2_onReceivedError_e4f9ef52f4d6d57c1be00e6e2eb9db73(WebView view, int p1, String description, String failingUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        this.b = true;
        this.e.a.a(this.c, EnumC2337o4.e);
    }

    public boolean safedk_q2_shouldOverrideUrlLoading_4b6a2f578f89f6ed2e8b3b59286f0179(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        return (this.c.d || Intrinsics.areEqual(request.getUrl().toString(), this.c.b)) ? false : true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders(com.safedk.android.utils.h.i, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/q2;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_q2_shouldOverrideUrlLoading_4b6a2f578f89f6ed2e8b3b59286f0179 = safedk_q2_shouldOverrideUrlLoading_4b6a2f578f89f6ed2e8b3b59286f0179(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.i, webView, webResourceRequest, zSafedk_q2_shouldOverrideUrlLoading_4b6a2f578f89f6ed2e8b3b59286f0179);
        return zSafedk_q2_shouldOverrideUrlLoading_4b6a2f578f89f6ed2e8b3b59286f0179;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/q2;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_q2_shouldOverrideUrlLoading_4c937fd5b87a2e79db0bed59805c701d = safedk_q2_shouldOverrideUrlLoading_4c937fd5b87a2e79db0bed59805c701d(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.i, webView, str, zSafedk_q2_shouldOverrideUrlLoading_4c937fd5b87a2e79db0bed59805c701d);
        return zSafedk_q2_shouldOverrideUrlLoading_4c937fd5b87a2e79db0bed59805c701d;
    }

    public C2367q2(C2287l2 c2287l2, C2382r2 c2382r2, Handler handler) {
        this.c = c2287l2;
        this.d = handler;
        this.e = c2382r2;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.a.set(true);
        if (this.b || this.c.i.get()) {
            return;
        }
        this.e.a.a(this.c);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        this.b = true;
        this.e.a.a(this.c, EnumC2337o4.e);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return xf.a(view, detail, "click_mgr");
    }

    public void safedk_q2_onReceivedError_d60357e5e2cf7eacc8b6332627e0219b(WebView view, WebResourceRequest request, WebResourceError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        this.b = true;
        this.e.a.a(this.c, EnumC2337o4.e);
    }

    public boolean safedk_q2_shouldOverrideUrlLoading_4c937fd5b87a2e79db0bed59805c701d(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        C2287l2 c2287l2 = this.c;
        return (c2287l2.d || Intrinsics.areEqual(url, c2287l2.b)) ? false : true;
    }

    public static final void a(WebView webView) {
        try {
            uf ufVar = webView instanceof uf ? (uf) webView : null;
            if (ufVar == null || ufVar.a) {
                return;
            }
            ((uf) webView).stopLoading();
        } catch (Throwable th) {
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(th);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
    }
}
