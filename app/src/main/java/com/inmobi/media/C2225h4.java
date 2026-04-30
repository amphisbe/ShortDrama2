package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.inmobi.commons.core.configs.AdConfig;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.h4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2225h4 extends X1 implements InterfaceC2503yb {
    public long b;
    public final String c;
    public final String d;
    public final String e;
    public final X3 f;
    public final InterfaceC2513z5 g;
    public final C2143c4 h;
    public final String i;
    public final AdConfig.RenderingConfig j;
    public final Lazy k;
    public R6 l;
    public boolean m;
    public boolean n;

    private void safedk_webview_h4_webviewLoadData_172d49d32092f6f80826f3dca3960029(String p1, String p2, String p3) {
        Logger.d("InMobiNetwork|SafeDK: Partial-Network> Lcom/inmobi/media/h4;->safedk_webview_h4_webviewLoadData_172d49d32092f6f80826f3dca3960029(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        boolean z = SafeDK.getInstance() != null && SafeDK.getInstance().p();
        Logger.d("SafeDKNetwork", "webviewLoadData invoked, WebView address : ", this, ", isSafeDKInitialized = ", Boolean.valueOf(z), ", SDK_PACKAGE_NAME = ", com.safedk.android.utils.h.i);
        if (z) {
            CreativeInfoManager.a((String) null, p1, this, com.safedk.android.utils.h.i);
            SafeDKWebAppInterface.a(com.safedk.android.utils.h.i, (WebView) this, p1, true);
        }
        super.loadData(p1, p2, p3);
    }

    private void safedk_webview_h4_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(String p1) {
        Logger.d("InMobiNetwork|SafeDK: Partial-Network> Lcom/inmobi/media/h4;->safedk_webview_h4_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        Logger.d("SafeDKNetwork", "webviewLoadUrl2. url: ", p1, ", WebView address : ", toString(), ", SDK_PACKAGE_NAME = ", com.safedk.android.utils.h.i);
        if (SafeDK.getInstance() != null && SafeDK.getInstance().p()) {
            if (TextUtils.isEmpty(p1) || p1.startsWith("javascript:")) {
                Logger.d("SafeDKNetwork", "webviewLoadUrl2 loadUrl url is null or a javascript command : ", p1);
            } else {
                NetworkBridge.logWebviewLoadURLRequest(com.safedk.android.utils.h.i, this, p1);
                AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(com.safedk.android.utils.h.i);
                if (adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.d().b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION)) {
                    CreativeInfoManager.a(p1, (String) null, this, com.safedk.android.utils.h.i);
                }
                SafeDKWebAppInterface.a(com.safedk.android.utils.h.i, (WebView) this, p1, true);
            }
        }
        super.loadUrl(p1);
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final boolean a() {
        String TAG = this.i;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        return g();
    }

    @Override // com.inmobi.media.X1, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.inmobi.media.X1, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2225h4(Context context, long j, String placementType, String impressionId, String creativeId, X3 onLpLifecycleEvent, InterfaceC2513z5 interfaceC2513z5) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(impressionId, "impressionId");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(onLpLifecycleEvent, "onLpLifecycleEvent");
        this.b = j;
        this.c = placementType;
        this.d = impressionId;
        this.e = creativeId;
        this.f = onLpLifecycleEvent;
        this.g = interfaceC2513z5;
        this.i = C2225h4.class.getSimpleName();
        LinkedHashMap linkedHashMap = O2.a;
        this.j = ((AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getRendering();
        this.k = LazyKt.lazy(C2160d4.a);
        setImportantForAccessibility(2);
        getSettings().setJavaScriptEnabled(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        C2143c4 c2143c4 = new C2143c4("IN_CUSTOM_EXPAND", new C2177e4(this), new C2193f4(this), new C2209g4(this), interfaceC2513z5);
        setWebViewClient(c2143c4);
        this.h = c2143c4;
        if (getAdConfig().getEnableCookiesOnInAppBrowser()) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
    }

    private final AdConfig getAdConfig() {
        return (AdConfig) this.k.getValue();
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final boolean d() {
        String TAG = this.i;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        return g();
    }

    @Override // com.inmobi.media.X1
    public final M6 f() {
        N6 n6 = new N6(true, "DEFAULT", getAdConfig().getCctEnabled(), false);
        Context context = getContext();
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        Intrinsics.checkNotNull(context);
        return new M6(context, n6, null, null, this, null, interfaceC2513z5);
    }

    @Nullable
    public final R6 getLandingPageTelemetryControlInfo() {
        return this.l;
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public long getViewTouchTimestamp() {
        return this.b;
    }

    @Override // android.webkit.WebView
    public final void loadData(String data, String str, String str2) {
        Intrinsics.checkNotNullParameter(data, "data");
        safedk_webview_h4_webviewLoadData_172d49d32092f6f80826f3dca3960029(data, str, str2);
        C2143c4 c2143c4 = this.h;
        if (c2143c4 != null) {
            c2143c4.d = true;
        }
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        safedk_webview_h4_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(url);
        C2143c4 c2143c4 = this.h;
        if (c2143c4 != null) {
            c2143c4.d = true;
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        if (!this.n) {
            this.n = true;
            X3 x3 = this.f;
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            x3.invoke(Gb.a("IN_CUSTOM_EXPAND", "onScroll"));
        }
        super.onScrollChanged(i, i2, i3, i4);
    }

    public final void setLandingPageTelemetryControlInfo(@Nullable R6 r6) {
        this.l = r6;
        C2143c4 c2143c4 = this.h;
        if (c2143c4 == null) {
            return;
        }
        c2143c4.j = r6;
        c2143c4.k = new O6(r6, c2143c4);
    }

    public void setViewTouchTimestamp(long j) {
        this.b = j;
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final void a(String triggerApi) {
        Intrinsics.checkNotNullParameter(triggerApi, "triggerApi");
        HashMap map = new HashMap();
        map.put("creativeId", this.e);
        map.put("trigger", triggerApi);
        map.put("impressionId", this.d);
        map.put("adType", this.c);
        Pd pd = Pd.a;
        Pd.b("BlockAutoRedirection", map, Td.a);
    }

    public final boolean g() {
        boolean z;
        if (getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < this.j.getUserTouchResetTime()) {
            z = true;
        } else {
            z = false;
        }
        if (this.j.getAutoRedirectionEnforcement() && !z) {
            return false;
        }
        return true;
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        if (!this.m) {
            this.m = true;
            X3 x3 = this.f;
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            x3.invoke(Gb.a("IN_CUSTOM_EXPAND", "onInteraction"));
        }
        return super.onTouchEvent(motionEvent);
    }
}
