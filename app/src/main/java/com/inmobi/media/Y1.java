package com.inmobi.media;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.browser.trusted.sharing.ShareTarget;
import com.inmobi.media.Y1;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class Y1 extends WebViewClient {
    public final InterfaceC2513z5 a;
    public boolean c;
    public boolean d;
    public int b = -1;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public final void a(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.e.set(true);
        view.postDelayed(new Runnable() { // from class: i丨l.LLi丨
            @Override // java.lang.Runnable
            public final void run() {
                Y1.a(this.f16231ill);
            }
        }, 1000L);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.h.i, view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(com.safedk.android.utils.h.i, view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        super.onReceivedError(view, errorCode, description, failingUrl);
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.i, view, errorCode, description, failingUrl);
    }

    public WebResourceResponse safedk_Y1_shouldInterceptRequest_bdcf33fbfc048861a65571dd5be6227c(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        WebResourceResponse webResourceResponseA = qf.a(url, this.a);
        return webResourceResponseA == null ? super.shouldInterceptRequest(view, url) : webResourceResponseA;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/Y1;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(com.safedk.android.utils.h.i, webView, webResourceRequest, safedk_Y1_shouldInterceptRequest_4b1e05d02dfc9a340c4b7bc9c9071a3c(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/Y1;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.h.i, webView, str, safedk_Y1_shouldInterceptRequest_bdcf33fbfc048861a65571dd5be6227c(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.i, view, url, zShouldOverrideUrlLoading);
        return zShouldOverrideUrlLoading;
    }

    public final void b(WebView webView) {
        String str;
        Z z;
        String strB;
        String str2;
        String str3;
        Z z2;
        String strM;
        T0 t0;
        int i = this.b;
        if (-1 != i) {
            if (i > 0) {
                this.b = i - 1;
                return;
            }
            if (this.c) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new G9(webView));
            this.c = true;
            if (webView instanceof GestureDetectorOnGestureListenerC2185ec) {
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) webView;
                InterfaceC2513z5 interfaceC2513z5 = gestureDetectorOnGestureListenerC2185ec.i;
                if (interfaceC2513z5 != null) {
                    String str4 = GestureDetectorOnGestureListenerC2185ec.a1;
                    ((A5) interfaceC2513z5).a(str4, Ob.a(gestureDetectorOnGestureListenerC2185ec, str4, "TAG", "sendTelemetryEventForNetworkLoad "));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String creativeId = gestureDetectorOnGestureListenerC2185ec.getCreativeId();
                if (creativeId != null) {
                    linkedHashMap.put("creativeId", creativeId);
                }
                String impressionId = gestureDetectorOnGestureListenerC2185ec.getImpressionId();
                if (impressionId != null) {
                    linkedHashMap.put("impressionId", impressionId);
                }
                linkedHashMap.put("errorCode", Short.valueOf(gestureDetectorOnGestureListenerC2185ec.x0 ? (short) 2212 : (short) 2211));
                C2233hc c2233hc = gestureDetectorOnGestureListenerC2185ec.h;
                if (c2233hc != null && (t0 = c2233hc.i) != null) {
                    linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - t0.a.c));
                }
                C2233hc c2233hc2 = gestureDetectorOnGestureListenerC2185ec.h;
                if (c2233hc2 != null && (z2 = c2233hc2.a) != null && (strM = z2.m()) != null) {
                    linkedHashMap.put("plType", strM);
                }
                C2233hc c2233hc3 = gestureDetectorOnGestureListenerC2185ec.h;
                if (c2233hc3 != null && (str3 = c2233hc3.e) != null) {
                    linkedHashMap.put("creativeType", str3);
                }
                C2233hc c2233hc4 = gestureDetectorOnGestureListenerC2185ec.h;
                if (c2233hc4 != null && (str2 = c2233hc4.b) != null) {
                    linkedHashMap.put("markupType", str2);
                }
                C2233hc c2233hc5 = gestureDetectorOnGestureListenerC2185ec.h;
                if (c2233hc5 != null && (z = c2233hc5.a) != null && (strB = z.b()) != null) {
                    linkedHashMap.put("adType", strB);
                }
                C2233hc c2233hc6 = gestureDetectorOnGestureListenerC2185ec.h;
                if (c2233hc6 != null && (str = c2233hc6.c) != null) {
                    linkedHashMap.put("metadataBlob", str);
                }
                C2233hc c2233hc7 = gestureDetectorOnGestureListenerC2185ec.h;
                if (c2233hc7 != null) {
                    linkedHashMap.put("isRewarded", Boolean.valueOf(c2233hc7.g));
                }
                InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ec.i;
                if (interfaceC2513z52 != null) {
                    String str5 = GestureDetectorOnGestureListenerC2185ec.a1;
                    ((A5) interfaceC2513z52).a(str5, Ob.a(gestureDetectorOnGestureListenerC2185ec, str5, "TAG", "processTelemetryEvent "));
                }
                gestureDetectorOnGestureListenerC2185ec.getListener().a("NetworkLoadLimitExceeded", linkedHashMap);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (this.d) {
            this.d = false;
            if (webView != null) {
                webView.clearHistory();
            }
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        AbstractC2228h7.a((byte) 1, "BaseWebViewClient", "WebView crash detected, destroying ad");
        view.destroy();
        return true;
    }

    public Y1(InterfaceC2513z5 interfaceC2513z5) {
        this.a = interfaceC2513z5;
    }

    public static final void a(Y1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.e.set(false);
    }

    public WebResourceResponse safedk_Y1_shouldInterceptRequest_4b1e05d02dfc9a340c4b7bc9c9071a3c(WebView view, WebResourceRequest request) {
        WebResourceResponse webResourceResponseA;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        b(view);
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(request, "<this>");
        if (StringsKt.equals(ShareTarget.METHOD_GET, request.getMethod(), true)) {
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            webResourceResponseA = qf.a(string, interfaceC2513z5);
        } else {
            webResourceResponseA = null;
        }
        return webResourceResponseA == null ? super.shouldInterceptRequest(view, request) : webResourceResponseA;
    }
}
