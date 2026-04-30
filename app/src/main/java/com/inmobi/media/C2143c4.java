package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2143c4 extends Y1 {
    public final String f;
    public final Lambda g;
    public final Lambda h;
    public final Lambda i;
    public R6 j;
    public O6 k;

    /* JADX WARN: Type inference failed for: r12v4, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final boolean a(WebView webView, String str) {
        String str2;
        Integer num;
        int i;
        InterfaceC2126b4 interfaceC2126b4;
        Fe userLeftApplicationListener;
        if (this.e.get()) {
            return true;
        }
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("EmbeddedBrowserViewClient", AbstractC2221h0.a("onShouldOverrideUrlLoading: ", str));
        }
        if (webView instanceof X1) {
            str2 = str;
            K6 k6A = M6.a(((X1) webView).getLandingPageHandler(), this.f, null, str2, this.j, false, 16);
            num = k6A.b;
            i = k6A.a;
        } else {
            str2 = str;
            num = null;
            i = 0;
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                return false;
            }
            a(3, false, str2, Integer.valueOf(num != null ? num.intValue() : 10));
            return true;
        }
        if (webView instanceof C2225h4) {
            ViewParent parent = ((C2225h4) webView).getParent();
            if ((parent instanceof Y3) && (userLeftApplicationListener = ((Y3) parent).getUserLeftApplicationListener()) != null) {
                userLeftApplicationListener.a();
            }
        }
        ?? r12 = this.h;
        Gb gb = GestureDetectorOnGestureListenerC2185ec.Y0;
        String str3 = this.f;
        gb.getClass();
        r12.invoke(Gb.a(str3, "onNavigatingAway"));
        a(webView);
        if (!AbstractC2510z2.a(str2)) {
            if (webView.canGoBack()) {
                webView.goBack();
            } else if (webView instanceof C2225h4) {
                ViewParent parent2 = ((C2225h4) webView).getParent();
                if ((parent2 instanceof Y3) && (interfaceC2126b4 = ((Y3) parent2).d) != null) {
                    C2258j5.a(((C2242i5) interfaceC2126b4).a);
                }
            }
        }
        a(this, 2, false, str2, 8);
        return true;
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.h.i, view, url);
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/c4;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(com.safedk.android.utils.h.i, webView, str);
        safedk_c4_onPageStarted_0a32ceddb9398fbcfb76ff5828252aa1(webView, str, bitmap);
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/c4;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.i, webView, i, str, str2);
        safedk_c4_onReceivedError_ec2f559ac4a991bae3848bc5d88d4ccc(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/c4;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.i, webView, webResourceRequest, webResourceError);
        safedk_c4_onReceivedError_b07db1496b936a7f5e12f53c3e5bfbea(webView, webResourceRequest, webResourceError);
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detail, "detail");
        boolean zOnRenderProcessGone = super.onRenderProcessGone(view, detail);
        if (Build.VERSION.SDK_INT >= 26) {
            a(3, true, null, 8007);
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(ShareConstants.FEED_SOURCE_PARAM, "embedded_browser"), TuplesKt.to("isCrashed", Boolean.valueOf(detail.didCrash())));
            Pd pd = Pd.a;
            Pd.b("WebViewRenderProcessGoneEvent", mapMutableMapOf, Td.a);
        }
        return zOnRenderProcessGone;
    }

    public void safedk_c4_onReceivedError_ec2f559ac4a991bae3848bc5d88d4ccc(WebView view, int p1, String description, String failingUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        a(3, false, failingUrl, Integer.valueOf(p1));
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("EmbeddedBrowserViewClient", AbstractC2221h0.a("onReceivedError: ", failingUrl));
        }
    }

    public boolean safedk_c4_shouldOverrideUrlLoading_210e5dc8d612f2c9ea99b0dc5606344e(WebView p0, WebResourceRequest p1) {
        String string;
        Uri url;
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (!L3.G()) {
            return false;
        }
        if (p1 == null || (url = p1.getUrl()) == null || (string = url.toString()) == null) {
            string = "";
        }
        if (p0 == null || string.length() <= 0) {
            return false;
        }
        return a(p0, string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/c4;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_c4_shouldOverrideUrlLoading_210e5dc8d612f2c9ea99b0dc5606344e = safedk_c4_shouldOverrideUrlLoading_210e5dc8d612f2c9ea99b0dc5606344e(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.i, webView, webResourceRequest, zSafedk_c4_shouldOverrideUrlLoading_210e5dc8d612f2c9ea99b0dc5606344e);
        return zSafedk_c4_shouldOverrideUrlLoading_210e5dc8d612f2c9ea99b0dc5606344e;
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/c4;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_c4_shouldOverrideUrlLoading_106a6ee810db3401f4e40ab1c496a9d2 = safedk_c4_shouldOverrideUrlLoading_106a6ee810db3401f4e40ab1c496a9d2(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.i, webView, str, zSafedk_c4_shouldOverrideUrlLoading_106a6ee810db3401f4e40ab1c496a9d2);
        return zSafedk_c4_shouldOverrideUrlLoading_106a6ee810db3401f4e40ab1c496a9d2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2143c4(String api, Function0 onUserLandingCompleted, Function1 onLpLifecycleEvent, Function2 fireLandingPageTracker, InterfaceC2513z5 interfaceC2513z5) {
        super(interfaceC2513z5);
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(onUserLandingCompleted, "onUserLandingCompleted");
        Intrinsics.checkNotNullParameter(onLpLifecycleEvent, "onLpLifecycleEvent");
        Intrinsics.checkNotNullParameter(fireLandingPageTracker, "fireLandingPageTracker");
        this.f = api;
        this.g = (Lambda) onUserLandingCompleted;
        this.h = (Lambda) onLpLifecycleEvent;
        this.i = (Lambda) fireLandingPageTracker;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("EmbeddedBrowserViewClient", AbstractC2221h0.a("onPageCommitVisible: ", str));
        }
        a(this, 4, true, str, 8);
    }

    @Override // com.inmobi.media.Y1, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("EmbeddedBrowserViewClient", AbstractC2221h0.a("onPageFinished: ", str));
        }
        a(this, 2, true, str, 8);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public void safedk_c4_onPageStarted_0a32ceddb9398fbcfb76ff5828252aa1(WebView p0, String p1, Bitmap p2) {
        super.onPageStarted(p0, p1, p2);
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("EmbeddedBrowserViewClient", AbstractC2221h0.a("onPageStarted: ", p1));
        }
        ?? r2 = this.h;
        Gb gb = GestureDetectorOnGestureListenerC2185ec.Y0;
        String str = this.f;
        gb.getClass();
        r2.invoke(Gb.a(str, "onPageStart"));
        a(this, 1, true, p1, 8);
    }

    public void safedk_c4_onReceivedError_b07db1496b936a7f5e12f53c3e5bfbea(WebView view, WebResourceRequest request, WebResourceError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("EmbeddedBrowserViewClient", "onReceivedError: " + request.getUrl());
        }
        if (request.isForMainFrame()) {
            a(3, true, request.getUrl().toString(), Integer.valueOf(error.getErrorCode()));
        }
    }

    public boolean safedk_c4_shouldOverrideUrlLoading_106a6ee810db3401f4e40ab1c496a9d2(WebView p0, String p1) {
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (p0 == null || p1 == null) {
            return false;
        }
        return a(p0, p1);
    }

    public static /* synthetic */ void a(C2143c4 c2143c4, int i, boolean z, String str, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        c2143c4.a(i, z, str, null);
    }

    /* JADX WARN: Type inference failed for: r9v11, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v15, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v17, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v23, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v7, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    public final void a(int i, boolean z, String str, Integer num) {
        O6 o6 = this.k;
        if (o6 != null) {
            try {
                if (o6.e) {
                    return;
                }
                R6 r6 = o6.a;
                if (r6 != null) {
                    r6.g = "IN_CUSTOM";
                }
                switch (i) {
                    case 1:
                        if (z) {
                            o6.d = str;
                            C2143c4 c2143c4 = o6.b;
                            F6 funnelState = F6.h;
                            c2143c4.getClass();
                            Intrinsics.checkNotNullParameter(funnelState, "funnelState");
                            J6.a(funnelState, r6, (Integer) null, (Function2) c2143c4.i);
                        }
                        break;
                    case 2:
                        if (z) {
                            o6.d = str;
                            o6.e = true;
                            if (!o6.c.contains(1)) {
                                C2143c4 c2143c42 = o6.b;
                                F6 funnelState2 = F6.h;
                                R6 r62 = o6.a;
                                c2143c42.getClass();
                                Intrinsics.checkNotNullParameter(funnelState2, "funnelState");
                                J6.a(funnelState2, r62, (Integer) 8006, (Function2) c2143c42.i);
                            }
                            o6.b.g.invoke();
                            C2143c4 c2143c43 = o6.b;
                            F6 funnelState3 = F6.i;
                            R6 r63 = o6.a;
                            c2143c43.getClass();
                            Intrinsics.checkNotNullParameter(funnelState3, "funnelState");
                            J6.a(funnelState3, r63, (Integer) null, (Function2) c2143c43.i);
                        }
                        break;
                    case 3:
                        if (z || (str != null && Intrinsics.areEqual(str, o6.d))) {
                            o6.e = true;
                            if (!o6.c.contains(1)) {
                                C2143c4 c2143c44 = o6.b;
                                F6 funnelState4 = F6.h;
                                R6 r64 = o6.a;
                                c2143c44.getClass();
                                Intrinsics.checkNotNullParameter(funnelState4, "funnelState");
                                J6.a(funnelState4, r64, (Integer) 8006, (Function2) c2143c44.i);
                            }
                            C2143c4 c2143c45 = o6.b;
                            F6 funnelState5 = F6.j;
                            R6 r65 = o6.a;
                            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 8100);
                            c2143c45.getClass();
                            Intrinsics.checkNotNullParameter(funnelState5, "funnelState");
                            J6.a(funnelState5, r65, numValueOf, (Function2) c2143c45.i);
                        }
                        break;
                    case 4:
                        if (z) {
                            o6.d = str;
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        o6.e = true;
                        switch (i) {
                            case 5:
                                i = 8200;
                                break;
                            case 6:
                                i = 8300;
                                break;
                            case 7:
                                i = 8400;
                                break;
                            case 8:
                                i = 8600;
                                break;
                            case 9:
                                i = 8500;
                                break;
                        }
                        int i2 = 4;
                        if (!o6.c.contains(4)) {
                            i2 = 0;
                        }
                        int i3 = i + i2;
                        C2143c4 c2143c46 = o6.b;
                        F6 funnelState6 = F6.j;
                        R6 r66 = o6.a;
                        Integer numValueOf2 = Integer.valueOf(i3);
                        c2143c46.getClass();
                        Intrinsics.checkNotNullParameter(funnelState6, "funnelState");
                        J6.a(funnelState6, r66, numValueOf2, (Function2) c2143c46.i);
                        break;
                }
                o6.c.add(Integer.valueOf(i));
            } catch (Exception e) {
                e.toString();
            }
        }
    }
}
