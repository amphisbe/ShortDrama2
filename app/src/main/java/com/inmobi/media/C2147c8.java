package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.C2147c8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2147c8 extends S0 {
    public static final /* synthetic */ int Q = 0;
    public WeakReference N;
    public boolean O;
    public int P;

    @Override // com.inmobi.media.S0
    public final byte J() {
        return (byte) 0;
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    public final void a(int i, GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    public final void b() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2147c8(Context context, Z placement, V8 v8) {
        super(context, placement, v8);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullExpressionValue("c8", "TAG");
        placement.l();
        a(context, placement, v8);
    }

    public final void E0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).a("c8", "renderAdPostInternetCheck");
        }
        k0();
        try {
            if (!o0()) {
                U0 u0S = s();
                u0S.getClass();
                u0S.g = SystemClock.elapsedRealtime();
                d0();
                return;
            }
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z52).b("c8", "render ad is blocked");
            }
        } catch (IllegalStateException e) {
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z53).a("c8", "Exception while loading ad.", e);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2134);
        }
    }

    @Override // com.inmobi.media.S0
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.a(context);
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "setContainerContext");
        }
        InterfaceC2475x interfaceC2475xK = k();
        if (interfaceC2475xK instanceof T7) {
            ((T7) interfaceC2475xK).a(context);
        }
    }

    @Override // com.inmobi.media.S0
    public final void b(F0 f0) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "handleAdScreenDisplayed");
        }
        if (Q() == 4) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z52).d("c8", "AdUnit " + this + " state change - RENDERED");
            }
            d((byte) 6);
        } else if (Q() == 6) {
            this.P++;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).a("InMobi", "Successfully displayed fullscreen for placement id: " + I());
        }
        if (this.P == 0) {
            if (f0 != null) {
                InterfaceC2513z5 interfaceC2513z54 = this.j;
                if (interfaceC2513z54 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z54).a("c8", "callback - onAdDisplayed");
                }
                d(f0);
                return;
            }
            InterfaceC2513z5 interfaceC2513z55 = this.j;
            if (interfaceC2513z55 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z55).b("c8", "listener is null. cannot give AdDisplayed callback");
            }
        }
    }

    @Override // com.inmobi.media.S0
    public final HashMap o() {
        HashMap map = new HashMap();
        map.put("a-parentViewWidth", String.valueOf(U3.d().a));
        map.put("a-productVersion", "NS-1.0.0-20160411");
        map.put("trackerType", "url_ping");
        return map;
    }

    @Override // com.inmobi.media.S0
    public final String q() {
        return "native";
    }

    @Override // com.inmobi.media.S0
    public final void r0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "signalSuccess");
        }
        A aV = v();
        int iHashCode = hashCode();
        E8 e8 = new E8(this);
        aV.getClass();
        A.a(iHashCode, e8);
    }

    public final void D0() {
        try {
            super.g();
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("c8", rf.a(e, H6.a("c8", "TAG", "SDK encountered unexpected error in destroying native ad unit; ")));
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    @Override // com.inmobi.media.S0
    public final void c0() {
        if (Z()) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z5).b("c8", "Ad unit is already destroyed! Returning ...");
                return;
            }
            return;
        }
        F0 f0R = r();
        if (f0()) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z52).b("c8", "Some of the dependency libraries for InMobiNative not found");
            }
            if (f0R != null) {
                f0R.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
                return;
            }
            return;
        }
        if (1 != Q() && 2 != Q()) {
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                StringBuilder sbA = H6.a("c8", "TAG", "Fetching a Native ad for placement id: ");
                sbA.append(I());
                ((A5) interfaceC2513z53).a("c8", sbA.toString());
            }
            if (4 == Q()) {
                if (!W()) {
                    InterfaceC2513z5 interfaceC2513z54 = this.j;
                    if (interfaceC2513z54 != null) {
                        Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                        ((A5) interfaceC2513z54).a("c8", "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    if (f0R != null) {
                        Context contextT = t();
                        InterfaceC2513z5 interfaceC2513z55 = this.j;
                        if (interfaceC2513z55 != null) {
                            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                            ((A5) interfaceC2513z55).c("c8", "setContainerContext");
                        }
                        InterfaceC2475x interfaceC2475xK = k();
                        if (interfaceC2475xK instanceof T7) {
                            ((T7) interfaceC2475xK).a(contextT);
                        }
                        InterfaceC2513z5 interfaceC2513z56 = this.j;
                        if (interfaceC2513z56 != null) {
                            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                            ((A5) interfaceC2513z56).a("c8", "callback - onFetchSuccess");
                        }
                        InterfaceC2513z5 interfaceC2513z57 = this.j;
                        if (interfaceC2513z57 != null) {
                            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                            ((A5) interfaceC2513z57).a("c8", "callback - onLoadSuccess");
                        }
                        e(f0R);
                        f(f0R);
                        return;
                    }
                    return;
                }
                InterfaceC2513z5 interfaceC2513z58 = this.j;
                if (interfaceC2513z58 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z58).b("c8", "ad is expired - destroy");
                }
                D0();
            }
            e0();
            super.c0();
            return;
        }
        InterfaceC2513z5 interfaceC2513z59 = this.j;
        if (interfaceC2513z59 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z59).b("c8", "An ad load is already in progress");
        }
    }

    @Override // com.inmobi.media.S0
    public final void j0() {
        if (p0()) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z5).a("c8", "renderAd without internet check");
            }
            E0();
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z52).a("c8", "renderAd");
        }
        a(new C2113a8(this), new C2130b8(this));
    }

    public final View a(View view, ViewGroup parent, int i) {
        View view2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "getAdView");
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            if (!G4.a.a()) {
                D0();
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z52).b("c8", "dropping because of GDPR");
                }
                return null;
            }
            if (W()) {
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z53).a("c8", "Ad has expired.");
                }
                D0();
                return null;
            }
            if (Q() != 4 && Q() != 6) {
                InterfaceC2513z5 interfaceC2513z54 = this.j;
                if (interfaceC2513z54 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z54).b("c8", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
                }
                AbstractC2228h7.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
                InterfaceC2513z5 interfaceC2513z55 = this.j;
                if (interfaceC2513z55 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z55).b("c8", "Ad Load is not complete");
                }
                WeakReference weakReference = this.N;
                if (weakReference == null || (view2 = (View) weakReference.get()) == null) {
                    return null;
                }
                View view3 = new View(Uc.d());
                view3.setLayoutParams(view2.getLayoutParams());
                return view3;
            }
            T7 t7G = G();
            if (t7G != null) {
                boolean z = this.O;
                InterfaceC2513z5 interfaceC2513z56 = t7G.j;
                if (interfaceC2513z56 != null) {
                    String TAG = t7G.m;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z56).c(TAG, "showOnLockScreen - " + z);
                }
                t7G.D = z;
                t7G.B = i;
                final Xe viewableAd = t7G.getViewableAd();
                viewA = viewableAd != null ? viewableAd.a(view, parent, true) : null;
                this.N = new WeakReference(viewA);
                Handler handlerD = D();
                if (handlerD != null) {
                    handlerD.post(new Runnable() { // from class: i丨l.I1LI11
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2147c8.a(this.f16128ill, viewableAd);
                        }
                    });
                }
            }
            return viewA;
        }
        InterfaceC2513z5 interfaceC2513z57 = this.j;
        if (interfaceC2513z57 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z57).b("c8", "getPrimaryView called on background thread");
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD), false, (short) 2150);
        return null;
    }

    public static final void a(C2147c8 this$0, Xe xe) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5 = this$0.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).a("c8", "start tracking for impression");
        }
        if (xe != null) {
            xe.a((Map) null);
        }
    }

    @Override // com.inmobi.media.S0
    public final void a(C2492y0 adSet) {
        Intrinsics.checkNotNullParameter(adSet, "adSet");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "handleAdFetchSuccessful");
        }
        if (Q() == 1) {
            e(adSet);
        }
        if (!Intrinsics.areEqual("html", E()) && !Intrinsics.areEqual("htmlUrl", E()) && !Intrinsics.areEqual("unknown", E())) {
            super.a(adSet);
            return;
        }
        a(I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 57);
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z52).b("c8", "invalid markup. fetch failed");
        }
    }

    @Override // com.inmobi.media.S0
    public final void a(F0 f0) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "handleAdScreenDismissed");
        }
        if (Q() == 6) {
            int i = this.P;
            if (i > 0) {
                this.P = i - 1;
            } else {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z52).d("c8", "AdUnit " + this + " state - READY");
                }
                d((byte) 4);
            }
        }
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).a("InMobi", "Successfully dismissed fullscreen for placement id: " + I());
        }
        if (this.P == 0 && Q() == 4) {
            if (f0 != null) {
                InterfaceC2513z5 interfaceC2513z54 = this.j;
                if (interfaceC2513z54 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z54).a("c8", "callback - onAdDismissed");
                }
                f0.b();
            } else {
                InterfaceC2513z5 interfaceC2513z55 = this.j;
                if (interfaceC2513z55 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z55).b("c8", "Listener was garbage collected. Unable to give callback");
                }
            }
            InterfaceC2513z5 interfaceC2513z56 = this.j;
            if (interfaceC2513z56 != null) {
                ((A5) interfaceC2513z56).a();
            }
        }
    }

    @Override // com.inmobi.media.S0
    public final void a(Z placement, boolean z) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "handleAssetAvailabilityChanged");
        }
        super.a(placement, z);
        if (!z) {
            if (Intrinsics.areEqual(I(), placement)) {
                if (2 == Q() || 4 == Q()) {
                    d((byte) 0);
                    InterfaceC2513z5 interfaceC2513z52 = this.j;
                    if (interfaceC2513z52 != null) {
                        Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                        ((A5) interfaceC2513z52).d("c8", "AdUnit " + this + " state - CREATED");
                    }
                    F0 f0R = r();
                    if (f0R != null) {
                        f0R.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(I(), placement) || 2 != Q() || r() == null || t() == null) {
            return;
        }
        if (a0()) {
            c(true);
            f();
        } else {
            r0();
        }
    }

    @Override // com.inmobi.media.S0
    public final void a(boolean z, InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "onDidParseAfterFetch");
        }
        super.a(z, status);
        if (Q() == 2) {
            F0 f0R = r();
            if (f0R != null) {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z52).a("c8", "callback - onFetchSuccess");
                }
                e(f0R);
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z53).b("c8", "invalid state - ignore parse callback");
        }
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.Te
    public final void a(C2220h ad, boolean z, short s) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("c8", "TAG");
            ((A5) interfaceC2513z5).c("c8", "onVastProcessCompleted");
        }
        try {
            if (!z) {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    ((A5) interfaceC2513z52).b("c8", X8.a("c8", "TAG", "VAST processing failed - ", s));
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
                return;
            }
            try {
                super.a(ad, z, s);
            } catch (IllegalStateException e) {
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z53).b("c8", "Exception while onVastProcessCompleted : " + e.getMessage());
                }
            }
            C2220h c2220hM = m();
            if (c2220hM == null) {
                InterfaceC2513z5 interfaceC2513z54 = this.j;
                if (interfaceC2513z54 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z54).b("c8", "current ad is null. failing");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 55);
                return;
            }
            if (T() == 0) {
                if (!c2220hM.G()) {
                    InterfaceC2513z5 interfaceC2513z55 = this.j;
                    if (interfaceC2513z55 != null) {
                        Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                        ((A5) interfaceC2513z55).c("c8", "start OMID session for HTML ad");
                    }
                    a(true, (GestureDetectorOnGestureListenerC2185ec) null);
                }
            } else {
                InterfaceC2513z5 interfaceC2513z56 = this.j;
                if (interfaceC2513z56 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z56).c("c8", "start OMID session for current AD");
                }
                a(c2220hM);
            }
            if (c2220hM.G()) {
                b(true);
                InterfaceC2513z5 interfaceC2513z57 = this.j;
                if (interfaceC2513z57 != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    ((A5) interfaceC2513z57).c("c8", "handleInterActive");
                }
                V();
            }
        } catch (Exception e2) {
            InterfaceC2513z5 interfaceC2513z58 = this.j;
            if (interfaceC2513z58 != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                ((A5) interfaceC2513z58).a("c8", "Exception while loading ad.", e2);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 13);
        }
    }
}
