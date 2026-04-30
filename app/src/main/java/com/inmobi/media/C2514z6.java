package com.inmobi.media;

import android.app.Activity;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C2514z6;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.z6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2514z6 extends P {
    public final WeakReference e;
    public final InterfaceC2475x f;
    public final RelativeLayout g;
    public boolean h;
    public boolean i;
    public C2294l9 j;

    public static final void a(C2514z6 this$0, C2148c9 c2148c9) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.f.getPlacementType() == 1) {
            Object obj = c2148c9.t.get("didCompleteQ4");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                return;
            }
        }
        C2294l9 c2294l9 = this$0.j;
        if (c2294l9 != null) {
            c2294l9.start();
        }
    }

    @Override // com.inmobi.media.P
    public final void d() {
        this.h = true;
        C2294l9 c2294l9 = this.j;
        if (c2294l9 != null) {
            c2294l9.pause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2514z6(WeakReference activityRef, InterfaceC2475x adContainer, RelativeLayout adBackgroundView) {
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
        C2294l9 c2294l9;
        Activity activity = (Activity) this.e.get();
        if (!(activity instanceof InMobiAdActivity) ? false : ((InMobiAdActivity) activity).e) {
            InterfaceC2475x interfaceC2475x = this.f;
            if (interfaceC2475x instanceof C2114a9) {
                View videoContainerView = ((C2114a9) interfaceC2475x).getVideoContainerView();
                C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
                if (c2310m9 != null) {
                    Object tag = c2310m9.getVideoView().getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    a((C2148c9) tag);
                }
            } else if (interfaceC2475x instanceof T7) {
                a((C2148c9) null);
            }
        } else {
            InterfaceC2475x interfaceC2475x2 = this.f;
            if (interfaceC2475x2 instanceof C2114a9) {
                C2294l9 c2294l92 = this.j;
                Object tag2 = c2294l92 != null ? c2294l92.getTag() : null;
                C2148c9 c2148c9 = tag2 instanceof C2148c9 ? (C2148c9) tag2 : null;
                if (c2148c9 != null) {
                    if (1 == ((T7) interfaceC2475x2).a && (c2294l9 = this.j) != null) {
                        c2294l9.f();
                    }
                    a(c2148c9);
                }
            } else if (interfaceC2475x2 instanceof T7) {
                a((C2148c9) null);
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
        InterfaceC2475x interfaceC2475x = this.f;
        if (interfaceC2475x instanceof C2114a9) {
            C2294l9 c2294l9 = this.j;
            Object tag = c2294l9 != null ? c2294l9.getTag() : null;
            final C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
            if (c2148c9 != null && this.h) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: i丨l.L丨1lI
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2514z6.a(this.f16271ill, c2148c9);
                    }
                }, 50L);
            }
            try {
                if (!this.i) {
                    this.i = true;
                    InterfaceC2459w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                    if (fullScreenEventsListener != null) {
                        fullScreenEventsListener.a(c2148c9);
                    }
                }
            } catch (Exception e) {
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
            }
        } else if (interfaceC2475x instanceof T7) {
            try {
                if (!this.i) {
                    this.i = true;
                    InterfaceC2459w fullScreenEventsListener2 = interfaceC2475x.getFullScreenEventsListener();
                    if (fullScreenEventsListener2 != null) {
                        fullScreenEventsListener2.a(null);
                    }
                }
            } catch (Exception e2) {
                S5 s52 = S5.a;
                S5.d.a(AbstractC2465w5.a(e2, "event"));
            }
        }
        this.h = false;
    }

    @Override // com.inmobi.media.P
    public final void f() {
        C2229h8 c2229h8;
        C2181e8 c2181e8;
        byte placementType = this.f.getPlacementType();
        this.g.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        Object dataModel = this.f.getDataModel();
        C2290l5 c2290l5 = null;
        C2357p8 c2357p8 = dataModel instanceof C2357p8 ? (C2357p8) dataModel : null;
        Point point = (c2357p8 == null || (c2229h8 = c2357p8.e) == null || (c2181e8 = c2229h8.d) == null) ? null : c2181e8.a;
        Xe viewableAd = this.f.getViewableAd();
        int requestedOrientation = 0;
        View viewA = viewableAd != null ? viewableAd.a(null, this.g, false) : null;
        InterfaceC2475x interfaceC2475x = this.f;
        if (interfaceC2475x instanceof C2114a9) {
            View videoContainerView = ((C2114a9) interfaceC2475x).getVideoContainerView();
            C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
            if (c2310m9 != null) {
                C2294l9 videoView = c2310m9.getVideoView();
                this.j = videoView;
                if (videoView != null) {
                    videoView.requestFocus();
                }
                C2294l9 c2294l9 = this.j;
                Object tag = c2294l9 != null ? c2294l9.getTag() : null;
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                C2148c9 c2148c9 = (C2148c9) tag;
                C2164d8 c2164d8 = c2148c9.w;
                if (c2164d8 != null) {
                    Intrinsics.checkNotNull(c2164d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    c2148c9.a((C2148c9) c2164d8);
                }
                if (placementType == 0) {
                    c2148c9.t.put("placementType", (byte) 0);
                } else {
                    c2148c9.t.put("placementType", (byte) 1);
                }
            }
        }
        if (viewA != null) {
            Intrinsics.checkNotNull(point);
            this.g.addView(viewA, new RelativeLayout.LayoutParams(point.x, point.y));
        }
        Activity activity = (Activity) this.e.get();
        if (activity == null || c2357p8 == null) {
            return;
        }
        byte b = c2357p8.b;
        if (b == 1) {
            requestedOrientation = 1;
        } else if (b != 2) {
            requestedOrientation = activity.getRequestedOrientation();
        }
        if (activity instanceof InMobiAdActivity) {
            C2290l5 c2290l52 = ((InMobiAdActivity) activity).a;
            if (c2290l52 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orientationHandler");
            } else {
                c2290l5 = c2290l52;
            }
            c2290l5.a.setRequestedOrientation(requestedOrientation);
        }
    }

    @Override // com.inmobi.media.P
    public final void g() {
        try {
            AdConfig adConfig = this.f.getAdConfig();
            Xe viewableAd = this.f.getViewableAd();
            if ((viewableAd != null ? viewableAd.b() : null) != null) {
                InterfaceC2475x interfaceC2475x = this.f;
                if (!(interfaceC2475x instanceof C2114a9)) {
                    if (interfaceC2475x instanceof T7) {
                        try {
                            viewableAd.a((Map) null);
                            return;
                        } catch (Exception unused) {
                            InterfaceC2459w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                            if (fullScreenEventsListener != null) {
                                fullScreenEventsListener.a();
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                C2294l9 c2294l9 = this.j;
                Object tag = c2294l9 != null ? c2294l9.getTag() : null;
                C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
                if (c2148c9 != null) {
                    AdConfig.ViewabilityConfig viewability = adConfig.getViewability();
                    int videoImpressionMinTimeViewed = viewability.getVideoImpressionMinTimeViewed();
                    HashMap map = c2148c9.F;
                    Object obj = map != null ? map.get("time") : null;
                    if (obj instanceof Integer) {
                        videoImpressionMinTimeViewed = ((Number) obj).intValue();
                    }
                    viewability.setVideoImpressionMinTimeViewed(videoImpressionMinTimeViewed);
                    viewableAd.a((Map) null);
                }
            }
        } catch (Exception e) {
            InterfaceC2459w fullScreenEventsListener2 = this.f.getFullScreenEventsListener();
            if (fullScreenEventsListener2 != null) {
                fullScreenEventsListener2.a();
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    @Override // com.inmobi.media.P
    public final void a() {
        if (this.f.c()) {
            return;
        }
        InterfaceC2475x interfaceC2475x = this.f;
        if (interfaceC2475x instanceof C2114a9) {
            if (((C2114a9) interfaceC2475x).b.c) {
                return;
            }
            Activity activity = (Activity) this.e.get();
            if (activity instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity).e = true;
            }
            C2294l9 c2294l9 = this.j;
            if (c2294l9 == null) {
                Activity activity2 = (Activity) this.e.get();
                if (activity2 == null) {
                    return;
                }
                activity2.finish();
                return;
            }
            Object tag = c2294l9.getTag();
            C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
            if (c2148c9 != null) {
                if (1 == ((T7) interfaceC2475x).a) {
                    c2294l9.f();
                }
                try {
                    Object obj = c2148c9.t.get("isFullScreen");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) obj).booleanValue()) {
                        c2148c9.t.put("seekPosition", Integer.valueOf(c2294l9.getCurrentPosition()));
                        ((C2114a9) interfaceC2475x).b(c2148c9);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error in closing video");
                    S5 s5 = S5.a;
                    S5.d.a(AbstractC2465w5.a(e, "event"));
                    return;
                }
            }
            return;
        }
        if (interfaceC2475x instanceof T7) {
            T7 t7 = (T7) interfaceC2475x;
            if (t7.b.c) {
                return;
            }
            t7.a();
            return;
        }
        Activity activity3 = (Activity) this.e.get();
        if (activity3 == null) {
            return;
        }
        activity3.finish();
    }

    public final void a(C2148c9 c2148c9) {
        try {
            InterfaceC2459w fullScreenEventsListener = this.f.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.b(c2148c9);
            }
        } catch (Exception e) {
            AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }
}
