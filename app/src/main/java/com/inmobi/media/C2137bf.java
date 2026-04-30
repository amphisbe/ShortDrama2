package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.bf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2137bf extends Xe {
    public final T7 e;
    public GestureDetectorOnGestureListenerC2185ec f;
    public final InterfaceC2513z5 g;
    public final String h;
    public boolean i;

    @Override // com.inmobi.media.Xe
    public final void a(byte b) {
    }

    @Override // com.inmobi.media.Xe
    public final void e() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2137bf(T7 mNativeAdContainer, GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, InterfaceC2513z5 interfaceC2513z5) {
        super(mNativeAdContainer);
        Intrinsics.checkNotNullParameter(mNativeAdContainer, "mNativeAdContainer");
        this.e = mNativeAdContainer;
        this.f = gestureDetectorOnGestureListenerC2185ec;
        this.g = interfaceC2513z5;
        this.h = "InMobi";
    }

    @Override // com.inmobi.media.Xe
    public final void a(Map map) {
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
    }

    @Override // com.inmobi.media.Xe
    public final void a(Context context, byte b) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
    }

    @Override // com.inmobi.media.Xe
    public final View a(View view, ViewGroup parent, boolean z) {
        Context contextJ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.i || (contextJ = this.e.j()) == null) {
            return null;
        }
        AdConfig adConfig = this.d;
        T7 t7 = this.e;
        C2357p8 c2357p8 = t7.b;
        Intrinsics.checkNotNull(c2357p8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeDataModel");
        this.b = new C2484x8(contextJ, adConfig, t7, c2357p8, this.g);
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).b(this.h, "Ad markup loaded into the container will be inflated into a View.");
        }
        C2484x8 c2484x8 = this.b;
        this.c = new WeakReference(c2484x8 != null ? c2484x8.a(view, parent, z, this.f) : null);
        T7 t72 = this.e;
        t72.getClass();
        D4.a(new J7(t72, t72), "EndCardBuilderTask");
        return b();
    }

    @Override // com.inmobi.media.Xe
    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        C2484x8 c2484x8 = this.b;
        if (c2484x8 != null) {
            D8 d8 = c2484x8.e;
            d8.n = true;
            d8.i.clear();
            d8.p = null;
            L8 l8 = d8.j;
            if (l8 != null) {
                l8.destroy();
            }
            d8.j = null;
            if (!c2484x8.a) {
                c2484x8.a = true;
            }
        }
        this.b = null;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.f;
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            gestureDetectorOnGestureListenerC2185ec.b();
        }
        this.f = null;
        super.a();
    }
}
