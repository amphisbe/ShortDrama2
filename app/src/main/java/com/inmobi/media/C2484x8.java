package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.x8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2484x8 {
    public boolean a;
    public final T7 b;
    public final InterfaceC2513z5 c;
    public final String d;
    public final D8 e;

    public C2484x8(Context context, AdConfig adConfig, T7 mNativeAdContainer, C2357p8 dataModel, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        Intrinsics.checkNotNullParameter(mNativeAdContainer, "mNativeAdContainer");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        this.b = mNativeAdContainer;
        this.c = interfaceC2513z5;
        this.d = C2484x8.class.getSimpleName();
        D8 d8 = new D8(context, adConfig, mNativeAdContainer, dataModel, new C2468w8(this), new C2452v8(this), this, interfaceC2513z5);
        this.e = d8;
        D9 d9 = d8.m;
        int i = mNativeAdContainer.B;
        d9.getClass();
        D9.f = i;
    }

    public final J8 a(View view, ViewGroup parent, boolean z, GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        J8 j8A;
        InterfaceC2513z5 interfaceC2513z5;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewFindViewWithTag = view != null ? view.findViewWithTag("InMobiAdView") : null;
        J8 j8 = viewFindViewWithTag instanceof J8 ? (J8) viewFindViewWithTag : null;
        if (z) {
            j8A = this.e.a(j8, parent, gestureDetectorOnGestureListenerC2185ec);
        } else {
            D8 d8 = this.e;
            d8.getClass();
            Intrinsics.checkNotNullParameter(parent, "parent");
            d8.o = gestureDetectorOnGestureListenerC2185ec;
            J8 container = d8.a(j8, parent);
            if (!d8.n) {
                C2229h8 root = d8.c.e;
                if (container != null && root != null) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(root, "root");
                    d8.b((ViewGroup) container, root);
                }
            }
            j8A = container;
        }
        if (j8 == null && (interfaceC2513z5 = this.c) != null) {
            String TAG = this.d;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).b(TAG, "InMobiNative.getPrimaryView called with Non Native View.");
        }
        if (j8A != null) {
            j8A.setNativeStrandAd(this.b);
        }
        if (j8A == null) {
            return j8A;
        }
        j8A.setTag("InMobiAdView");
        return j8A;
    }
}
