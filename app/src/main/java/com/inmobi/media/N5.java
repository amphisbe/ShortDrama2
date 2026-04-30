package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class N5 extends We {
    public final C2114a9 e;
    public final C2154cf f;
    public final InterfaceC2513z5 g;
    public final String h;
    public final WeakReference i;
    public final Z7 j;

    @Override // com.inmobi.media.Xe
    public final View a(View view, ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "inflate view");
        }
        View viewB = this.f.b();
        Context context = (Context) this.i.get();
        if (viewB != null && context != null) {
            this.j.a(context, viewB, this.e);
        }
        return this.f.a(view, parent, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N5(C2114a9 mAdContainer, C2154cf mViewableAd, InterfaceC2513z5 interfaceC2513z5) {
        super(mAdContainer);
        Intrinsics.checkNotNullParameter(mAdContainer, "mAdContainer");
        Intrinsics.checkNotNullParameter(mViewableAd, "mViewableAd");
        this.e = mAdContainer;
        this.f = mViewableAd;
        this.g = interfaceC2513z5;
        this.h = N5.class.getSimpleName();
        this.i = new WeakReference(mAdContainer.j());
        this.j = new Z7((byte) 0, interfaceC2513z5);
    }

    @Override // com.inmobi.media.Xe
    public final View b() {
        return this.f.b();
    }

    @Override // com.inmobi.media.Xe
    public final C2484x8 c() {
        return this.f.b;
    }

    @Override // com.inmobi.media.Xe
    public final void e() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String TAG = this.h;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "stop tracking for impression");
        }
        try {
            try {
                Context context = (Context) this.i.get();
                if (context != null) {
                    InterfaceC2513z5 interfaceC2513z52 = this.g;
                    if (interfaceC2513z52 != null) {
                        String TAG2 = this.h;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        ((A5) interfaceC2513z52).a(TAG2, "stop tracking");
                    }
                    this.j.a(context, this.e);
                }
                this.f.getClass();
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z53 = this.g;
                if (interfaceC2513z53 != null) {
                    String TAG3 = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z53).b(TAG3, "Exception in stopTrackingForImpression with message : " + e.getMessage());
                }
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
                this.f.getClass();
            }
        } catch (Throwable th) {
            this.f.getClass();
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
        this.f.getClass();
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        this.f.getClass();
        Intrinsics.checkNotNullParameter(childView, "childView");
    }

    @Override // com.inmobi.media.Xe
    public final void a(Map map) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            StringBuilder sbA = H6.a(str, "TAG", "start tracking impression with ");
            sbA.append(map != null ? Integer.valueOf(map.size()) : null);
            sbA.append(" friendlyViews");
            ((A5) interfaceC2513z5).a(str, sbA.toString());
        }
        try {
            try {
                View videoContainerView = this.a.getVideoContainerView();
                C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
                Context context = (Context) this.i.get();
                AdConfig.ViewabilityConfig viewability = this.d.getViewability();
                if (context != null && c2310m9 != null && !this.e.t) {
                    C2294l9 videoView = c2310m9.getVideoView();
                    InterfaceC2513z5 interfaceC2513z52 = this.g;
                    if (interfaceC2513z52 != null) {
                        String TAG = this.h;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        ((A5) interfaceC2513z52).a(TAG, "start tracking");
                    }
                    this.j.a(context, videoView, this.e, viewability);
                    View viewB = this.f.b();
                    Object tag = videoView.getTag();
                    C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
                    if (c2148c9 != null && viewB != null && a(c2148c9)) {
                        InterfaceC2513z5 interfaceC2513z53 = this.g;
                        if (interfaceC2513z53 != null) {
                            String TAG2 = this.h;
                            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                            ((A5) interfaceC2513z53).a(TAG2, "start tracking inline ad");
                        }
                        Z7 z7 = this.j;
                        C2114a9 c2114a9 = this.e;
                        z7.a(context, viewB, c2114a9, c2114a9.b0, viewability);
                    }
                }
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z54 = this.g;
                if (interfaceC2513z54 != null) {
                    String TAG3 = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z54).b(TAG3, "Exception in startTrackingForImpression with message : " + e.getMessage());
                }
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
            }
            this.f.getClass();
        } catch (Throwable th) {
            this.f.getClass();
            throw th;
        }
    }

    @Override // com.inmobi.media.Xe
    public final void a(byte b) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            ((A5) interfaceC2513z5).a(str, X8.a(str, "TAG", "Received event : ", b));
        }
        this.f.getClass();
    }

    @Override // com.inmobi.media.Xe
    public final void a(Context context, byte b) {
        C2154cf c2154cf;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            ((A5) interfaceC2513z5).c(str, X8.a(str, "TAG", "onActivityStateChanged state - ", b));
        }
        try {
            try {
                if (b == 0) {
                    Z7 z7 = this.j;
                    z7.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    C2210g5 c2210g5 = (C2210g5) z7.d.get(context);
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
                } else if (b == 1) {
                    Z7 z72 = this.j;
                    z72.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    C2210g5 c2210g52 = (C2210g5) z72.d.get(context);
                    if (c2210g52 != null) {
                        Intrinsics.checkNotNullExpressionValue(c2210g52.d, "TAG");
                        c2210g52.c.a();
                        c2210g52.e.removeCallbacksAndMessages(null);
                        c2210g52.b.clear();
                    }
                } else if (b == 2) {
                    Z7 z73 = this.j;
                    z73.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    InterfaceC2513z5 interfaceC2513z52 = z73.b;
                    if (interfaceC2513z52 != null) {
                        String TAG = z73.c;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        ((A5) interfaceC2513z52).a(TAG, "Activity destroyed, removing impression tracker");
                    }
                    C2210g5 c2210g53 = (C2210g5) z73.d.remove(context);
                    if (c2210g53 != null) {
                        c2210g53.a.clear();
                        c2210g53.b.clear();
                        c2210g53.c.a();
                        c2210g53.e.removeMessages(0);
                        c2210g53.c.b();
                    }
                    if (context instanceof Activity) {
                        z73.d.isEmpty();
                    }
                } else {
                    InterfaceC2513z5 interfaceC2513z53 = this.g;
                    if (interfaceC2513z53 != null) {
                        String TAG2 = this.h;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        ((A5) interfaceC2513z53).b(TAG2, "UnHandled sate ( " + ((int) b) + " ) received in onActivityStateChanged()");
                    }
                }
                c2154cf = this.f;
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z54 = this.g;
                if (interfaceC2513z54 != null) {
                    String TAG3 = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z54).b(TAG3, "Exception in onActivityStateChanged with message : " + e.getMessage());
                }
                S5 s5 = S5.a;
                C2191f2 event = new C2191f2(e);
                Intrinsics.checkNotNullParameter(event, "event");
                S5.d.a(event);
                c2154cf = this.f;
            }
            c2154cf.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
        } catch (Throwable th) {
            this.f.getClass();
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
        Context context = (Context) this.i.get();
        View viewB = this.f.b();
        if (context != null && viewB != null) {
            this.j.a(context, viewB, this.e);
        }
        super.a();
        this.i.clear();
        this.f.a();
    }

    public final boolean a(C2148c9 c2148c9) {
        Object obj = c2148c9.t.get("isFullScreen");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        return this.e.a == 0 && !(bool != null ? bool.booleanValue() : false);
    }
}
