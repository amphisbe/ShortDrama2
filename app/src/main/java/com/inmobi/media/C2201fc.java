package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2201fc extends Y1 {
    public final C2329nc f;
    public final Nb g;
    public boolean h;
    public final String i;

    public final boolean a(WebView webView, String str) {
        String str2;
        boolean z;
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewClient", AbstractC2221h0.a("onShouldOverrideUrlLoading  - url - ", str));
        }
        if (webView instanceof GestureDetectorOnGestureListenerC2185ec) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) webView;
            z = true;
            if (gestureDetectorOnGestureListenerC2185ec.y) {
                InMobiNetworkBridge.webviewLoadUrl(webView, str);
                return true;
            }
            if (!gestureDetectorOnGestureListenerC2185ec.a()) {
                gestureDetectorOnGestureListenerC2185ec.a(this.i);
                return true;
            }
            InterfaceC2513z5 interfaceC2513z52 = this.a;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).a("RenderViewClient", "Placement type:  " + ((int) gestureDetectorOnGestureListenerC2185ec.getPlacementType()) + "  url:" + str);
            }
            InterfaceC2513z5 interfaceC2513z53 = this.a;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).a("RenderViewClient", AbstractC2221h0.a("Override URL loading :", str));
            }
            gestureDetectorOnGestureListenerC2185ec.l();
            str2 = str;
            K6 k6A = M6.a(gestureDetectorOnGestureListenerC2185ec.getLandingPageHandler(), this.i, null, str2, null, false, 24);
            InterfaceC2513z5 interfaceC2513z54 = this.a;
            if (interfaceC2513z54 != null) {
                ((A5) interfaceC2513z54).a("RenderViewClient", "Current Index :" + gestureDetectorOnGestureListenerC2185ec.copyBackForwardList().getCurrentIndex() + " Original Url :" + gestureDetectorOnGestureListenerC2185ec.getOriginalUrl() + " URL: " + str2);
            }
            InterfaceC2513z5 interfaceC2513z55 = this.a;
            if (interfaceC2513z55 != null) {
                ((A5) interfaceC2513z55).c("RenderViewClient", "landingPage process result - " + k6A.a);
            }
        } else {
            str2 = str;
            z = false;
        }
        InterfaceC2513z5 interfaceC2513z56 = this.a;
        if (interfaceC2513z56 != null) {
            ((A5) interfaceC2513z56).a("RenderViewClient", "Override URL loading :" + str2 + " returned " + z);
        }
        return z;
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/fc;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.h.i, webView, str);
        safedk_fc_onLoadResource_52e1883e67353a60304ebd4f86b33913(webView, str);
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/fc;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(com.safedk.android.utils.h.i, webView, str);
        safedk_fc_onPageStarted_d59304e82fc9bc4748240eae7143f8e0(webView, str, bitmap);
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/fc;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.i, webView, i, str, str2);
        safedk_fc_onReceivedError_f27ddc6be5884ebe69768bfb94195be9(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/fc;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.i, webView, webResourceRequest, webResourceError);
        safedk_fc_onReceivedError_5d2f9691b4d3546dc85dcffd24cf13a8(webView, webResourceRequest, webResourceError);
    }

    public void safedk_fc_onReceivedError_f27ddc6be5884ebe69768bfb94195be9(WebView view, int p1, String description, String failingUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).b("RenderViewClient", "OnReceivedError - errorCode - " + p1 + ", description - " + description + ", url - " + failingUrl);
        }
        super.onReceivedError(view, p1, description, failingUrl);
    }

    public boolean safedk_fc_shouldOverrideUrlLoading_0a1a6aa6479b7f0f93e4f606048f1fed(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewClient", "shouldOverrideUrlLoading Called");
        }
        if (!L3.G()) {
            return false;
        }
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return a(view, string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/fc;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_fc_shouldOverrideUrlLoading_0a1a6aa6479b7f0f93e4f606048f1fed = safedk_fc_shouldOverrideUrlLoading_0a1a6aa6479b7f0f93e4f606048f1fed(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.i, webView, webResourceRequest, zSafedk_fc_shouldOverrideUrlLoading_0a1a6aa6479b7f0f93e4f606048f1fed);
        return zSafedk_fc_shouldOverrideUrlLoading_0a1a6aa6479b7f0f93e4f606048f1fed;
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/fc;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_fc_shouldOverrideUrlLoading_456392e6cf096aa5ce703a942e3964d7 = safedk_fc_shouldOverrideUrlLoading_456392e6cf096aa5ce703a942e3964d7(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.i, webView, str, zSafedk_fc_shouldOverrideUrlLoading_456392e6cf096aa5ce703a942e3964d7);
        return zSafedk_fc_shouldOverrideUrlLoading_456392e6cf096aa5ce703a942e3964d7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2201fc(C2329nc c2329nc, InterfaceC2513z5 interfaceC2513z5, Nb onRenderViewProcessGone) {
        super(interfaceC2513z5);
        Intrinsics.checkNotNullParameter(onRenderViewProcessGone, "onRenderViewProcessGone");
        this.f = c2329nc;
        this.g = onRenderViewProcessGone;
        this.i = RedirectEvent.b;
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        C2329nc c2329nc = this.f;
        if (c2329nc != null) {
            Map mapA = c2329nc.a();
            long j = c2329nc.c;
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            String strA = c2329nc.a("WebViewLoadFinished");
            Pd pd = Pd.a;
            Pd.b(strA, mapA, Td.a);
        }
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewClient", AbstractC2221h0.a("Page load finished:", str));
        }
        if (webView instanceof GestureDetectorOnGestureListenerC2185ec) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) webView;
            a(gestureDetectorOnGestureListenerC2185ec);
            if (Intrinsics.areEqual("Loading", gestureDetectorOnGestureListenerC2185ec.u)) {
                gestureDetectorOnGestureListenerC2185ec.c("window.imaiview.broadcastEvent('ready');");
                gestureDetectorOnGestureListenerC2185ec.c("window.mraidview.broadcastEvent('ready');");
                gestureDetectorOnGestureListenerC2185ec.B();
            }
        }
        InterfaceC2513z5 interfaceC2513z52 = this.a;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE FINISHED ====");
        }
        InterfaceC2513z5 interfaceC2513z53 = this.a;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).b();
        }
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (Build.VERSION.SDK_INT >= 26) {
            InterfaceC2513z5 interfaceC2513z5 = this.a;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).c("RenderViewClient", "onRenderProcessGone detail did crash- " + detail.didCrash() + " priority - " + detail.rendererPriorityAtExit());
            }
            this.g.invoke(Boolean.valueOf(detail.didCrash()));
        } else {
            InterfaceC2513z5 interfaceC2513z52 = this.a;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).c("RenderViewClient", "onRenderProcessGone");
            }
        }
        return super.onRenderProcessGone(view, detail);
    }

    public void safedk_fc_onLoadResource_52e1883e67353a60304ebd4f86b33913(WebView p0, String p1) {
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewClient", AbstractC2221h0.a("Resource loading:", p1));
        }
        if (p0 instanceof GestureDetectorOnGestureListenerC2185ec) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) p0;
            String url = gestureDetectorOnGestureListenerC2185ec.getUrl();
            if (p1 == null || url == null || StringsKt.startsWith$default(url, "file:", false, 2, (Object) null)) {
                return;
            }
            a(gestureDetectorOnGestureListenerC2185ec);
        }
    }

    public void safedk_fc_onPageStarted_d59304e82fc9bc4748240eae7143f8e0(WebView p0, String p1, Bitmap p2) {
        C2329nc c2329nc = this.f;
        if (c2329nc != null) {
            Map mapA = c2329nc.a();
            long j = c2329nc.c;
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            String strA = c2329nc.a("PageStarted");
            Pd pd = Pd.a;
            Pd.b(strA, mapA, Td.a);
        }
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewClient", AbstractC2221h0.a("Page load started:", p1));
        }
        if (p0 instanceof GestureDetectorOnGestureListenerC2185ec) {
            InterfaceC2513z5 interfaceC2513z52 = this.a;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).a("RenderViewClient", "Page load started renderview: " + ((GestureDetectorOnGestureListenerC2185ec) p0).getMarkupType());
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) p0;
            a(gestureDetectorOnGestureListenerC2185ec);
            gestureDetectorOnGestureListenerC2185ec.setAndUpdateViewState("Loading");
        }
        InterfaceC2513z5 interfaceC2513z53 = this.a;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE STARTED ====");
        }
        InterfaceC2513z5 interfaceC2513z54 = this.a;
        if (interfaceC2513z54 != null) {
            ((A5) interfaceC2513z54).b();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String reasonPhrase;
        Integer numValueOf;
        Uri url;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            StringBuilder sb = new StringBuilder("ReceivedHttpError - error - ");
            Boolean boolValueOf = null;
            if (webResourceResponse != null) {
                reasonPhrase = webResourceResponse.getReasonPhrase();
            } else {
                reasonPhrase = null;
            }
            sb.append(reasonPhrase);
            sb.append(", statusCode - ");
            if (webResourceResponse != null) {
                numValueOf = Integer.valueOf(webResourceResponse.getStatusCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" url - ");
            if (webResourceRequest != null) {
                url = webResourceRequest.getUrl();
            } else {
                url = null;
            }
            sb.append(url);
            sb.append(" isMainFrame - ");
            if (webResourceRequest != null) {
                boolValueOf = Boolean.valueOf(webResourceRequest.isForMainFrame());
            }
            sb.append(boolValueOf);
            ((A5) interfaceC2513z5).b("RenderViewClient", sb.toString());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Integer numValueOf;
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            StringBuilder sb = new StringBuilder("onReceivedSSLError - error - ");
            String url = null;
            if (sslError != null) {
                numValueOf = Integer.valueOf(sslError.getPrimaryError());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" - url - ");
            if (sslError != null) {
                url = sslError.getUrl();
            }
            sb.append(url);
            ((A5) interfaceC2513z5).b("RenderViewClient", sb.toString());
        }
    }

    public void safedk_fc_onReceivedError_5d2f9691b4d3546dc85dcffd24cf13a8(WebView view, WebResourceRequest request, WebResourceError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        super.onReceivedError(view, request, error);
        if (Build.VERSION.SDK_INT >= 24) {
            InterfaceC2513z5 interfaceC2513z5 = this.a;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("RenderViewClient", "OnReceivedError - errorCode - " + error.getErrorCode() + ", description - " + ((Object) error.getDescription()) + ", url - " + request.getUrl() + ", method - " + request.getMethod() + ", isMainFrame - " + request.isForMainFrame());
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.a;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).b("RenderViewClient", "OnReceivedError ");
        }
    }

    public boolean safedk_fc_shouldOverrideUrlLoading_456392e6cf096aa5ce703a942e3964d7(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewClient", AbstractC2221h0.a("shouldOverrideUrlLoading Called ", url));
        }
        return a(view, url);
    }

    public final void a(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        if (this.h || gestureDetectorOnGestureListenerC2185ec.e) {
            return;
        }
        this.h = true;
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("RenderViewClient", "Injecting MRAID javascript for two piece creatives.");
        }
        gestureDetectorOnGestureListenerC2185ec.c(gestureDetectorOnGestureListenerC2185ec.getMraidJsString());
    }
}
