package com.inmobi.media;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class V4 extends P {
    public final WeakReference e;
    public final InterfaceC2475x f;
    public final RelativeLayout g;
    public boolean h;

    @Override // com.inmobi.media.P
    public final void a(EnumC2359pa orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.b = orientation;
        InterfaceC2475x interfaceC2475x = this.f;
        Intrinsics.checkNotNull(interfaceC2475x, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
        ((GestureDetectorOnGestureListenerC2185ec) interfaceC2475x).getWebViewFactory().a(new U4(orientation));
    }

    @Override // com.inmobi.media.P
    public final void d() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V4(WeakReference activityRef, InterfaceC2475x adContainer, RelativeLayout adBackgroundView) {
        super(adBackgroundView);
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        Intrinsics.checkNotNullParameter(adBackgroundView, "adBackgroundView");
        this.e = activityRef;
        this.f = adContainer;
        this.g = adBackgroundView;
    }

    @Override // com.inmobi.media.P
    public final void b() {
        Activity activity = (Activity) this.e.get();
        if (!(activity instanceof InMobiAdActivity) ? false : ((InMobiAdActivity) activity).e) {
            try {
                InterfaceC2459w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.b(null);
                }
            } catch (Exception unused) {
                AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
            }
        } else {
            InterfaceC2475x interfaceC2475x = this.f;
            Intrinsics.checkNotNull(interfaceC2475x, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) interfaceC2475x;
            gestureDetectorOnGestureListenerC2185ec.setFullScreenActivityContext(null);
            try {
                gestureDetectorOnGestureListenerC2185ec.i();
            } catch (Exception unused2) {
                AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
            }
            SparseArray sparseArray = InMobiAdActivity.k;
            InterfaceC2475x container = this.f;
            Intrinsics.checkNotNullParameter(container, "container");
            InMobiAdActivity.k.remove(container.hashCode());
        }
        this.f.b();
    }

    @Override // com.inmobi.media.P
    public final void c() {
        if (this.h) {
            return;
        }
        try {
            this.h = true;
            InterfaceC2459w fullScreenEventsListener = this.f.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.a(null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.inmobi.media.P
    public final void f() {
        this.g.setBackgroundColor(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        Xe viewableAd = this.f.getViewableAd();
        View viewD = viewableAd != null ? viewableAd.d() : null;
        if (viewD != null) {
            ViewParent parent = viewD.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(viewD);
            }
            this.g.addView(viewD, layoutParams);
        }
    }

    @Override // com.inmobi.media.P
    public final void g() {
        if (1 == this.f.getPlacementType()) {
            try {
                HashMap map = new HashMap();
                Xe viewableAd = this.f.getViewableAd();
                if (viewableAd != null) {
                    viewableAd.a(map);
                }
            } catch (Exception unused) {
                InterfaceC2459w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.a();
                }
            }
        }
    }

    @Override // com.inmobi.media.P
    public final void a() {
        InterfaceC2475x interfaceC2475x = this.f;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec ? (GestureDetectorOnGestureListenerC2185ec) interfaceC2475x : null;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            return;
        }
        gestureDetectorOnGestureListenerC2185ec.getWebViewFactory().a(T4.a);
        if (gestureDetectorOnGestureListenerC2185ec.H) {
            return;
        }
        try {
            gestureDetectorOnGestureListenerC2185ec.i();
        } catch (Exception unused) {
            AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }
}
