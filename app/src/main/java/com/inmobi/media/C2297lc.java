package com.inmobi.media;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.webkit.Profile;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2297lc extends GestureDetectorOnGestureListenerC2185ec {
    public final byte c1;
    public final InterfaceC2513z5 d1;
    public final String e1;
    public final GestureDetectorOnGestureListenerC2185ec f1;
    public final C2281kc g1;

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec, com.inmobi.media.X1, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec
    public final void m() {
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec
    public final void o() {
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec, com.inmobi.media.X1, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2297lc(Context context, byte b, InterfaceC2513z5 interfaceC2513z5, Q adMetaData, tf webViewFactory, Cc route) {
        super(context, b, null, null, false, adMetaData.s, 0L, adMetaData.t, interfaceC2513z5, route, webViewFactory, adMetaData, 92);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adMetaData, "adMetaData");
        Intrinsics.checkNotNullParameter(webViewFactory, "webViewFactory");
        Intrinsics.checkNotNullParameter(route, "route");
        this.c1 = b;
        this.d1 = interfaceC2513z5;
        this.e1 = "RenderViewSibling - " + route.b;
        webViewFactory.getClass();
        Intrinsics.checkNotNullParameter("default", "id");
        this.f1 = (GestureDetectorOnGestureListenerC2185ec) webViewFactory.b.get("default");
        this.g1 = new C2281kc(this, webViewFactory, route);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GestureDetectorOnGestureListenerC2185ec getAdRenderView() {
        InterfaceC2513z5 interfaceC2513z5;
        if (this.f1 == null && (interfaceC2513z5 = this.d1) != null) {
            ((A5) interfaceC2513z5).b(this.e1, "Ad RenderView not found for id: " + getRoute().b);
        }
        return this.f1;
    }

    public final void a(AdConfig adConfig) {
        Map<View, FriendlyObstructionPurpose> friendlyViews;
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        InterfaceC2513z5 interfaceC2513z5 = this.d1;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a(this.e1, "initialize RenderViewSibling");
        }
        a(this.g1, adConfig);
        GestureDetectorOnGestureListenerC2185ec adRenderView = getAdRenderView();
        setContextualDataHandler(adRenderView != null ? adRenderView.getContextualDataHandler() : null);
        GestureDetectorOnGestureListenerC2185ec adRenderView2 = getAdRenderView();
        setEmbeddedBrowserJsCallbacks(adRenderView2 != null ? adRenderView2.getEmbeddedBrowserJsCallbacks() : null);
        GestureDetectorOnGestureListenerC2185ec adRenderView3 = getAdRenderView();
        if (adRenderView3 == null || (friendlyViews = adRenderView3.getFriendlyViews()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<View, FriendlyObstructionPurpose> entry : friendlyViews.entrySet()) {
            if (!(entry.getKey() instanceof C2297lc)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        InterfaceC2513z5 interfaceC2513z52 = this.d1;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a(this.e1, "Setting friendly views from adRenderView: " + linkedHashMap);
        }
        setFriendlyViews(MapsKt.toMutableMap(linkedHashMap));
    }

    @Nullable
    public final InterfaceC2513z5 getLogger() {
        return this.d1;
    }

    public final byte getMPlacementType() {
        return this.c1;
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec
    public final void i() {
        InterfaceC2513z5 interfaceC2513z5 = this.d1;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a(this.e1, "dismissCurrentViewContainer " + this);
        }
        F7 mediaProcessor = getMediaProcessor();
        if (mediaProcessor != null) {
            C2451v7 c2451v7 = mediaProcessor.c;
            if (c2451v7 != null) {
                c2451v7.b();
            }
            mediaProcessor.c = null;
        }
        if (Intrinsics.areEqual(Profile.DEFAULT_PROFILE_NAME, getViewState())) {
            setAndUpdateViewState("Hidden");
        }
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec, com.inmobi.media.InterfaceC2475x
    public final void b() {
        h();
        removeAllViews();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type android.webkit.WebView");
        destroy();
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec, com.inmobi.media.InterfaceC2475x
    @NotNull
    public Xe getViewableAd() {
        if (getMViewableAd() == null) {
            setMViewableAd(new O5(this, this, new S4(getImpressionType(), getMCreativeType(), getMImpressionMinTimeViewed(), getMImpressionMinPercentageViewed(), getMAdConfig().getViewability().getCompanionVisibilityMinPercentageViewed(), this.d1), this.d1));
        }
        Xe mViewableAd = getMViewableAd();
        Intrinsics.checkNotNull(mViewableAd);
        return mViewableAd;
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec, android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        tf webViewFactory = getWebViewFactory();
        String id = getRoute().a;
        webViewFactory.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) webViewFactory.b.get(id);
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z5 = this.d1;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b(this.e1, "Not able to give show success as the source view is not present");
                return;
            }
            return;
        }
        a(gestureDetectorOnGestureListenerC2185ec, getRoute().b);
    }

    @Override // com.inmobi.media.GestureDetectorOnGestureListenerC2185ec
    public final void a(C2390ra orientationProperties) {
        Intrinsics.checkNotNullParameter(orientationProperties, "orientationProperties");
        InterfaceC2513z5 interfaceC2513z5 = this.d1;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a(this.e1, "setOrientationProperties " + this);
        }
        setOrientationProperties(orientationProperties);
    }
}
