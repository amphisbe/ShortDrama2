package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L5 extends Xe {
    public final C2120af e;
    public final S4 f;
    public final InterfaceC2513z5 g;
    public final String h;

    @Override // com.inmobi.media.Xe
    public final void a(byte b) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L5(GestureDetectorOnGestureListenerC2185ec container, C2120af mViewableAd, S4 htmlAdTracker, InterfaceC2513z5 interfaceC2513z5) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(mViewableAd, "mViewableAd");
        Intrinsics.checkNotNullParameter(htmlAdTracker, "htmlAdTracker");
        this.e = mViewableAd;
        this.f = htmlAdTracker;
        this.g = interfaceC2513z5;
        this.h = L5.class.getSimpleName();
    }

    @Override // com.inmobi.media.Xe
    public final View a(View view, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewB = this.e.b();
        if (viewB != null) {
            this.f.a(viewB);
            this.f.b(viewB);
        }
        C2120af c2120af = this.e;
        c2120af.getClass();
        Intrinsics.checkNotNullParameter(parent, "parent");
        return c2120af.d();
    }

    @Override // com.inmobi.media.Xe
    public final View b() {
        return this.e.b();
    }

    @Override // com.inmobi.media.Xe
    public final C2484x8 c() {
        return this.e.b;
    }

    @Override // com.inmobi.media.Xe
    public final View d() {
        return this.e.d();
    }

    @Override // com.inmobi.media.Xe
    public final void e() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "stopTrackingForImpression");
        }
        View viewB = this.e.b();
        if (viewB != null) {
            this.f.a(viewB);
            this.e.getClass();
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(Map map) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            StringBuilder sbA = H6.a(str, "TAG", "startTrackingForImpression with ");
            sbA.append(map != null ? Integer.valueOf(map.size()) : null);
            sbA.append(" friendly views");
            ((A5) interfaceC2513z5).a(str, sbA.toString());
        }
        View token = this.e.b();
        if (token != null) {
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 != null) {
                String TAG = this.h;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z52).a(TAG, "start tracking");
            }
            AdConfig.ViewabilityConfig viewabilityConfig = this.d.getViewability();
            InterfaceC2475x interfaceC2475x = this.a;
            Intrinsics.checkNotNull(interfaceC2475x, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) interfaceC2475x;
            gestureDetectorOnGestureListenerC2185ec.setFriendlyViews(map);
            S4 s4 = this.f;
            s4.getClass();
            Intrinsics.checkNotNullParameter(token, "view");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(viewabilityConfig, "viewabilityConfig");
            InterfaceC2513z5 interfaceC2513z53 = s4.f;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).c("HtmlAdTracker", "startTrackingForImpression");
            }
            if (s4.a == 0) {
                InterfaceC2513z5 interfaceC2513z54 = s4.f;
                if (interfaceC2513z54 != null) {
                    ((A5) interfaceC2513z54).b("HtmlAdTracker", "impression type is loaded. return");
                }
            } else if (!Intrinsics.areEqual(s4.b, "video") && !Intrinsics.areEqual(s4.b, "audio")) {
                byte b = s4.a;
                C2210g5 c2210g5 = s4.g;
                if (c2210g5 == null) {
                    InterfaceC2513z5 interfaceC2513z55 = s4.f;
                    if (interfaceC2513z55 != null) {
                        ((A5) interfaceC2513z55).c("HtmlAdTracker", "creating Visibility Tracker for " + ((int) b));
                    }
                    X4 x4 = new X4(viewabilityConfig, b, s4.f);
                    InterfaceC2513z5 interfaceC2513z56 = s4.f;
                    if (interfaceC2513z56 != null) {
                        ((A5) interfaceC2513z56).c("HtmlAdTracker", "creating Impression Tracker for " + ((int) b));
                    }
                    C2210g5 c2210g52 = new C2210g5(viewabilityConfig, x4, s4.j);
                    s4.g = c2210g52;
                    c2210g5 = c2210g52;
                }
                InterfaceC2513z5 interfaceC2513z57 = s4.f;
                if (interfaceC2513z57 != null) {
                    ((A5) interfaceC2513z57).c("HtmlAdTracker", "impression tracker add view");
                }
                c2210g5.a(token, token, s4.d, s4.c);
            } else {
                InterfaceC2513z5 interfaceC2513z58 = s4.f;
                if (interfaceC2513z58 != null) {
                    ((A5) interfaceC2513z58).b("HtmlAdTracker", "creative type is video and audio. return");
                }
            }
            this.f.a(token, token, gestureDetectorOnGestureListenerC2185ec.getVISIBILITY_CHANGE_LISTENER(), viewabilityConfig, false);
            this.e.getClass();
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
        if (childView instanceof C2297lc) {
            InterfaceC2513z5 interfaceC2513z5 = this.g;
            if (interfaceC2513z5 != null) {
                String TAG = this.h;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).a(TAG, "Ignoring RenderViewSibling as friendly view");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.g;
        if (interfaceC2513z52 != null) {
            String str = this.h;
            StringBuilder sbA = H6.a(str, "TAG", "Adding friendly view: ");
            sbA.append(childView.getClass().getSimpleName());
            sbA.append(" with obstruction code: ");
            sbA.append(obstructionCode);
            ((A5) interfaceC2513z52).a(str, sbA.toString());
        }
        this.e.a(childView, obstructionCode);
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        if (childView instanceof C2297lc) {
            return;
        }
        this.e.a(childView);
    }

    @Override // com.inmobi.media.Xe
    public final void a(Context context, byte b) {
        C2120af c2120af;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            ((A5) interfaceC2513z5).a(str, X8.a(str, "TAG", "onActivityStateChanged - state - ", b));
        }
        try {
            try {
                if (b == 0) {
                    S4 s4 = this.f;
                    InterfaceC2513z5 interfaceC2513z52 = s4.f;
                    if (interfaceC2513z52 != null) {
                        ((A5) interfaceC2513z52).c("HtmlAdTracker", "onActivityStarted");
                    }
                    C2210g5 c2210g5 = s4.g;
                    if (c2210g5 != null) {
                        Intrinsics.checkNotNullExpressionValue(c2210g5.d, "TAG");
                        for (Map.Entry entry : c2210g5.a.entrySet()) {
                            View view = (View) entry.getKey();
                            C2178e5 c2178e5 = (C2178e5) entry.getValue();
                            c2210g5.c.a(view, c2178e5.a, c2178e5.b);
                        }
                        if (!c2210g5.e.hasMessages(0)) {
                            c2210g5.e.postDelayed(c2210g5.f, c2210g5.g);
                        }
                        c2210g5.c.f();
                    }
                    X4 x4 = s4.h;
                    if (x4 != null) {
                        x4.f();
                    }
                } else if (b == 1) {
                    S4 s42 = this.f;
                    InterfaceC2513z5 interfaceC2513z53 = s42.f;
                    if (interfaceC2513z53 != null) {
                        ((A5) interfaceC2513z53).c("HtmlAdTracker", "onActivityStopped");
                    }
                    C2210g5 c2210g52 = s42.g;
                    if (c2210g52 != null) {
                        Intrinsics.checkNotNullExpressionValue(c2210g52.d, "TAG");
                        c2210g52.c.a();
                        c2210g52.e.removeCallbacksAndMessages(null);
                        c2210g52.b.clear();
                    }
                    X4 x42 = s42.h;
                    if (x42 != null) {
                        x42.e();
                    }
                } else if (b == 2) {
                    S4 s43 = this.f;
                    InterfaceC2513z5 interfaceC2513z54 = s43.f;
                    if (interfaceC2513z54 != null) {
                        ((A5) interfaceC2513z54).c("HtmlAdTracker", "onActivityDestroyed");
                    }
                    C2210g5 c2210g53 = s43.g;
                    if (c2210g53 != null) {
                        c2210g53.a.clear();
                        c2210g53.b.clear();
                        c2210g53.c.a();
                        c2210g53.e.removeMessages(0);
                        c2210g53.c.b();
                    }
                    s43.g = null;
                    X4 x43 = s43.h;
                    if (x43 != null) {
                        x43.b();
                    }
                    s43.h = null;
                } else {
                    Intrinsics.checkNotNullExpressionValue(this.h, "TAG");
                }
                c2120af = this.e;
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z55 = this.g;
                if (interfaceC2513z55 != null) {
                    String TAG = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z55).b(TAG, "Exception in onActivityStateChanged with message : " + e.getMessage());
                }
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
                c2120af = this.e;
            }
            c2120af.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
        } catch (Throwable th) {
            this.e.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "destroy");
        }
        View viewB = this.e.b();
        if (viewB != null) {
            this.f.a(viewB);
            this.f.b(viewB);
        }
        super.a();
        this.e.a();
    }
}
