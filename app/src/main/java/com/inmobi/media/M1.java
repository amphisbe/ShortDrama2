package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.M1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class M1 extends S0 implements Application.ActivityLifecycleCallbacks {
    public final String N;
    public final String O;
    public boolean P;
    public int Q;
    public final N1 R;

    public static final void e(M1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (this$0.Q() != 6) {
                if (this$0.Q() == 7) {
                    this$0.Q++;
                    return;
                }
                return;
            }
            this$0.Q++;
            this$0.d((byte) 7);
            InterfaceC2513z5 interfaceC2513z5 = this$0.j;
            if (interfaceC2513z5 != null) {
                String TAG = this$0.N;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).d(TAG, "AdUnit " + this$0 + " state - ACTIVE");
            }
            InterfaceC2513z5 interfaceC2513z52 = this$0.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).c(this$0.O, "Successfully displayed banner ad for placement Id : " + this$0.I());
            }
            F0 f0R = this$0.r();
            if (f0R != null) {
                this$0.d(f0R);
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z53 = this$0.j;
            if (interfaceC2513z53 != null) {
                String str = this$0.N;
                ((A5) interfaceC2513z53).b(str, rf.a(e, H6.a(str, "TAG", "BannerAdUnit.onAdScreenDisplayed threw unexpected error: ")));
            }
        }
    }

    public static final void g(M1 this$0) {
        LinkedList<C2220h> linkedListF;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.b0()) {
            this$0.a(System.currentTimeMillis());
            C2492y0 c2492y0Y = this$0.y();
            if (c2492y0Y != null && (linkedListF = c2492y0Y.f()) != null) {
                int i = 0;
                for (Object obj : linkedListF) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    this$0.B().add(Integer.valueOf(i));
                    i = i2;
                }
            }
        }
        this$0.s0();
    }

    @Override // com.inmobi.media.S0
    public final byte J() {
        return (byte) 0;
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public synchronized void d(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        try {
            Intrinsics.checkNotNullParameter(renderView, "renderView");
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                String str = this.N;
                ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "onAdScreenDismissed ", this));
            }
            super.d(renderView);
            Handler handlerD = D();
            if (handlerD != null) {
                handlerD.post(new Runnable() { // from class: i丨l.Li1iLi
                    @Override // java.lang.Runnable
                    public final void run() {
                        M1.d(this.f16246ill);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.inmobi.media.S0
    public void o(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if (b0() && (iIndexOf = this.g.indexOf(renderView)) > A() && renderView.F != EnumC2171df.c) {
            B().remove(Integer.valueOf(iIndexOf));
        } else {
            C0();
            super.o(renderView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M1(@NotNull Context context, @NotNull Z placement, @Nullable F0 f0) {
        super(context, placement, f0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placement, "placement");
        String TAG = M1.class.getSimpleName();
        this.N = TAG;
        this.O = "InMobi";
        this.R = new N1();
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        placement.l();
        a(context, placement, f0);
    }

    public static final void c(M1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5 = this$0.j;
        if (interfaceC2513z5 != null) {
            String TAG = this$0.N;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "start loading html ad");
        }
        this$0.s0();
    }

    public static final void f(M1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (this$0.Q() == 4) {
                this$0.d((byte) 6);
                InterfaceC2513z5 interfaceC2513z5 = this$0.j;
                if (interfaceC2513z5 != null) {
                    String TAG = this$0.N;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).d(TAG, "AdUnit " + this$0 + " state - RENDERED");
                }
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this$0.j;
            if (interfaceC2513z52 != null) {
                String str = this$0.N;
                ((A5) interfaceC2513z52).b(str, rf.a(e, H6.a(str, "TAG", "BannerAdUnit.onRenderViewVisible threw unexpected error: ")));
            }
        }
    }

    public boolean D0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "canProceedToLoad ", this));
        }
        if (f0()) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String TAG = this.N;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z52).b(TAG, "Some of the dependency libraries for Banner not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return false;
        }
        if (1 == Q() || 2 == Q()) {
            AbstractC2228h7.a((byte) 1, this.O, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                String TAG2 = this.N;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z53).b(TAG2, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            }
            if (1 == Q()) {
                a((short) 2008);
            } else {
                a((short) 2011);
            }
            return false;
        }
        if (7 == Q()) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2010);
            InterfaceC2513z5 interfaceC2513z54 = this.j;
            if (interfaceC2513z54 != null) {
                String str2 = this.N;
                StringBuilder sbA = H6.a(str2, "TAG", AbstractC2474we.j);
                sbA.append(I().l());
                ((A5) interfaceC2513z54).b(str2, sbA.toString());
            }
            return false;
        }
        InterfaceC2513z5 interfaceC2513z55 = this.j;
        if (interfaceC2513z55 != null) {
            ((A5) interfaceC2513z55).c(this.O, "Fetching a Banner ad for placement id: " + I());
        }
        e0();
        return true;
    }

    public final void F0() {
        Xe viewableAd;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "onPause ", this));
        }
        byte bQ = Q();
        if (bQ == 4 || bQ == 6 || bQ == 7) {
            InterfaceC2475x interfaceC2475xK = k();
            Context contextT = t();
            if (interfaceC2475xK == null || contextT == null || (viewableAd = interfaceC2475xK.getViewableAd()) == null) {
                return;
            }
            viewableAd.a(contextT, (byte) 1);
        }
    }

    public final void G0() {
        Xe viewableAd;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "onResume ", this));
        }
        byte bQ = Q();
        if (bQ == 4 || bQ == 6 || bQ == 7) {
            InterfaceC2475x interfaceC2475xK = k();
            Context contextT = t();
            if (interfaceC2475xK == null || contextT == null || (viewableAd = interfaceC2475xK.getViewableAd()) == null) {
                return;
            }
            viewableAd.a(contextT, (byte) 0);
        }
    }

    public final void H0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "registerLifeCycleCallbacks ", this));
        }
        Context contextT = t();
        if (contextT != null) {
            Uc.a(contextT, this);
        }
    }

    public final void I0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.N;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "renderAdPostInternetCheck");
        }
        try {
            if (o0()) {
                return;
            }
            U0 u0S = s();
            u0S.getClass();
            u0S.g = SystemClock.elapsedRealtime();
            d0();
            Handler handlerD = D();
            if (handlerD != null) {
                handlerD.post(new Runnable() { // from class: i丨l.I1LilL
                    @Override // java.lang.Runnable
                    public final void run() {
                        M1.g(this.f16130ill);
                    }
                });
            }
        } catch (IllegalStateException e) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.N;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).a(TAG2, "Exception while loading ad.", e);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2134);
        }
    }

    public final void J0() {
        Application application;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "unregisterLifeCycleCallbacks ", this));
        }
        Context contextT = t();
        Activity activity = contextT instanceof Activity ? (Activity) contextT : null;
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        application.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void a(boolean z, @NotNull InMobiAdRequestStatus status) {
        F0 f0R;
        Intrinsics.checkNotNullParameter(status, "status");
        super.a(z, status);
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onDidParseAfterFetch ", this));
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).c(this.O, "Banner ad fetch successful for placement id: " + I());
        }
        if (Q() != 2 || (f0R = r()) == null) {
            return;
        }
        e(f0R);
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    public void b() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "closeAll ", this));
        }
    }

    @Override // com.inmobi.media.S0
    public void c0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "load ", this));
        }
        if (D0()) {
            super.c0();
        }
    }

    @Override // com.inmobi.media.S0
    public boolean f0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 == null) {
            return false;
        }
        String str = this.N;
        ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "missingPrerequisitesForAd ", this));
        return false;
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.AbstractC2217gc
    public void i(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onRenderViewVisible ", this));
        }
        super.i(renderView);
        Handler handlerD = D();
        if (handlerD != null) {
            handlerD.post(new Runnable() { // from class: i丨l.L11LlL
                @Override // java.lang.Runnable
                public final void run() {
                    M1.f(this.f16198ill);
                }
            });
        }
    }

    @Override // com.inmobi.media.S0
    public final void m(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "handleRenderViewSignaledAdReady ", this));
        }
        super.m(gestureDetectorOnGestureListenerC2185ec);
        if (b0() && this.g.indexOf(gestureDetectorOnGestureListenerC2185ec) > 0 && Q() == 6) {
            b((byte) 1);
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = (GestureDetectorOnGestureListenerC2185ec) this.g.get(A());
            if (gestureDetectorOnGestureListenerC2185ec2 != null) {
                gestureDetectorOnGestureListenerC2185ec2.a(true);
                return;
            }
            return;
        }
        if (Q() != 2) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String str2 = this.N;
                StringBuilder sbA = H6.a(str2, "TAG", "AdUnit is not in available state, ignoring the ad ready signal - ");
                sbA.append((int) Q());
                ((A5) interfaceC2513z52).a(str2, sbA.toString());
                return;
            }
            return;
        }
        b((byte) 1);
        d((byte) 4);
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            String TAG = this.N;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z53).d(TAG, "AdUnit " + this + " state - READY");
        }
        U0 u0S = s();
        u0S.getClass();
        u0S.i = SystemClock.elapsedRealtime();
        u0();
        z0();
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            ((A5) interfaceC2513z54).c(this.O, "Successfully loaded Banner ad markup in the WebView for placement id: " + I());
        }
        F0 f0R = r();
        if (f0R != null) {
            f(f0R);
        } else {
            InterfaceC2513z5 interfaceC2513z55 = this.j;
            if (interfaceC2513z55 != null) {
                String TAG2 = this.N;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z55).b(TAG2, "AdUnit listener is null");
            }
        }
        i();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onActivityCreated ", this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onActivityDestroyed ", this));
        }
        Context contextT = t();
        if (Intrinsics.areEqual(contextT, activity)) {
            Intrinsics.checkNotNull(contextT, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) contextT).getApplication().unregisterActivityLifecycleCallbacks(this);
            g();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onActivityPaused ", this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onActivityResumed ", this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onActivitySaveInstanceState ", this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onActivityStarted ", this));
        }
        if (Intrinsics.areEqual(t(), activity)) {
            G0();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "onActivityStopped ", this));
        }
        if (Intrinsics.areEqual(t(), activity)) {
            F0();
        }
    }

    @Override // com.inmobi.media.S0
    @NotNull
    public String q() {
        return "banner";
    }

    @Override // com.inmobi.media.S0
    @Nullable
    public GestureDetectorOnGestureListenerC2185ec w() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "htmlAdContainer getter ", this));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecW = super.w();
        if (I().p() && gestureDetectorOnGestureListenerC2185ecW != null) {
            gestureDetectorOnGestureListenerC2185ecW.e();
        }
        return gestureDetectorOnGestureListenerC2185ecW;
    }

    public final boolean E0() {
        if (Q() == 7) {
            return true;
        }
        return false;
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void j0() {
        if (p0()) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                String TAG = this.N;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).a(TAG, "renderAd without internet check");
            }
            I0();
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            String TAG2 = this.N;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "renderAd");
        }
        a(new K1(this), new L1(this));
    }

    public static final void d(M1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (this$0.Q() == 7) {
                int i = this$0.Q - 1;
                this$0.Q = i;
                if (i == 0) {
                    this$0.d((byte) 6);
                    F0 f0R = this$0.r();
                    if (f0R != null) {
                        f0R.b();
                    }
                }
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z5 = this$0.j;
            if (interfaceC2513z5 != null) {
                String str = this$0.N;
                ((A5) interfaceC2513z5).b(str, rf.a(e, H6.a(str, "TAG", "BannerAdUnit.onAdScreenDismissed threw unexpected error: ")));
            }
        }
    }

    @Override // com.inmobi.media.S0
    public void g() {
        this.R.a = false;
        super.g();
    }

    @Override // com.inmobi.media.S0
    public final HashMap o() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).c(str, J1.a(str, "TAG", "adSpecificRequestParams getter ", this));
        }
        HashMap map = new HashMap();
        map.put("u-rt", this.P ? "1" : "0");
        map.put("mk-ad-slot", I().a());
        return map;
    }

    public static final void a(M1 this$0, GestureDetectorOnGestureListenerC2185ec renderView, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(renderView, "$renderView");
        int iIndexOf = this$0.g.indexOf(renderView);
        try {
            F0 f0R = this$0.r();
            InterfaceC2513z5 interfaceC2513z5 = this$0.j;
            if (interfaceC2513z5 != null) {
                String TAG = this$0.N;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "callback onShowNextPodAd");
            }
            if (f0R != null) {
                f0R.a(i, iIndexOf, renderView);
            }
        } catch (Exception unused) {
            this$0.b(iIndexOf, false);
            this$0.g(iIndexOf);
        }
    }

    public final void e(boolean z) {
        InterfaceC2513z5 interfaceC2513z5;
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            String str = this.N;
            ((A5) interfaceC2513z52).a(str, J1.a(str, "TAG", "load ", this));
        }
        if (z && (interfaceC2513z5 = this.j) != null) {
            ((A5) interfaceC2513z5).c(this.O, "Initiating Banner refresh for placement id: " + I());
        }
        this.P = z;
        c0();
    }

    @Override // com.inmobi.media.S0
    public final void a(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, short s) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "handleRenderViewSignaledAdFailed ", this));
        }
        super.a(gestureDetectorOnGestureListenerC2185ec, s);
        if (b0()) {
            int iIndexOf = this.g.indexOf(gestureDetectorOnGestureListenerC2185ec);
            S0.a(this, iIndexOf, false, 2, null);
            if (iIndexOf > 0 && Q() == 6) {
                b((byte) 1);
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = (GestureDetectorOnGestureListenerC2185ec) this.g.get(A());
                if (gestureDetectorOnGestureListenerC2185ec2 != null) {
                    gestureDetectorOnGestureListenerC2185ec2.a(false);
                }
            }
        }
        if (Q() == 2) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).c(this.O, "Failed to load the Banner markup in the WebView for placement id: " + I());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public synchronized void e(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        try {
            Intrinsics.checkNotNullParameter(renderView, "renderView");
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                String str = this.N;
                ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "onAdScreenDisplayed ", this));
            }
            super.e(renderView);
            Handler handlerD = D();
            if (handlerD != null) {
                handlerD.post(new Runnable() { // from class: i丨l.lILi1lLl
                    @Override // java.lang.Runnable
                    public final void run() {
                        M1.e(this.f16407ill);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str2 = this.N;
            ((A5) interfaceC2513z5).c(str2, J1.a(str2, "TAG", "setAdSize ", this));
        }
        Z zI = I();
        Intrinsics.checkNotNull(str);
        zI.a(str);
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    @WorkerThread
    public void a(int i, @NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str = this.N;
            ((A5) interfaceC2513z5).a(str, J1.a(str, "TAG", "loadPodAd ", this));
        }
        if (B().contains(Integer.valueOf(i)) && i > this.g.indexOf(renderView)) {
            h(i);
            Handler handlerD = D();
            if (handlerD != null) {
                handlerD.post(new Runnable() { // from class: i丨l.Ii丨丨Li
                    @Override // java.lang.Runnable
                    public final void run() {
                        M1.c(this.f16170ill);
                    }
                });
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            String TAG = this.N;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).a(TAG, "No more ads present in pod adSet or current adSet is not pod adSet");
        }
        ArrayList arrayList = this.g;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) arrayList.get(arrayList.indexOf(renderView));
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            gestureDetectorOnGestureListenerC2185ec.a(false);
        }
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    @WorkerThread
    public void a(final int i, @NotNull final GestureDetectorOnGestureListenerC2185ec renderView, @Nullable Context context) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.N;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "showPodAdAtIndex " + this + " index - " + i);
        }
        if (!b0()) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.N;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).b(TAG2, "Cannot show an pod ad as isPod is not set.");
            }
            ArrayList arrayList = this.g;
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = (GestureDetectorOnGestureListenerC2185ec) arrayList.get(arrayList.indexOf(renderView));
            if (gestureDetectorOnGestureListenerC2185ec2 != null) {
                gestureDetectorOnGestureListenerC2185ec2.b(false);
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            String TAG3 = this.N;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            ((A5) interfaceC2513z53).c(TAG3, "isInValidShowPodIndex " + i + ' ' + B() + ' ' + this.g.indexOf(renderView) + ' ' + this + ' ');
        }
        if (B().contains(Integer.valueOf(i)) && i > this.g.indexOf(renderView) && this.g.get(i) != null && ((gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) this.g.get(i)) == null || gestureDetectorOnGestureListenerC2185ec.x0)) {
            super.a(i, renderView, context);
            Handler handlerD = D();
            if (handlerD != null) {
                handlerD.post(new Runnable() { // from class: i丨l.LLlIiil
                    @Override // java.lang.Runnable
                    public final void run() {
                        M1.a(this.f16234ill, renderView, i);
                    }
                });
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            String TAG4 = this.N;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            ((A5) interfaceC2513z54).b(TAG4, "Cannot show an pod ad with invalid index passed");
        }
        ArrayList arrayList2 = this.g;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec3 = (GestureDetectorOnGestureListenerC2185ec) arrayList2.get(arrayList2.indexOf(renderView));
        if (gestureDetectorOnGestureListenerC2185ec3 != null) {
            gestureDetectorOnGestureListenerC2185ec3.b(false);
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void a(@NotNull D1 audioStatusInternal) {
        Intrinsics.checkNotNullParameter(audioStatusInternal, "audioStatusInternal");
        F0 f0R = r();
        if (f0R != null) {
            f0R.a(audioStatusInternal);
        }
        N1 n1 = this.R;
        n1.getClass();
        Intrinsics.checkNotNullParameter(audioStatusInternal, "audioStatusInternal");
        if (!n1.a && audioStatusInternal == D1.e) {
            n1.a = true;
            C2449v5 c2449v5 = C2449v5.c;
            c2449v5.a = System.currentTimeMillis();
            c2449v5.b++;
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void a(boolean z) {
        C2449v5 c2449v5 = C2449v5.c;
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6 c6A = B6.a(contextD, "banner_audio_pref_file");
        Intrinsics.checkNotNullParameter("user_mute_count", "key");
        int i = c6A.a.getInt("user_mute_count", 0);
        C6.a(c6A, "user_mute_count", z ? Math.max(0, i - 1) : i + 1, false, 4, (Object) null);
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.AbstractC2217gc
    public void a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView, boolean z) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        super.a(renderView, z);
        byte bQ = Q();
        if (bQ != 4 && bQ != 6) {
            if (bQ == 7) {
                renderView.a(z, Q() == 7 ? z ? (short) 2224 : (short) 2223 : (short) 2227);
                return;
            }
            return;
        }
        byte bQ2 = Q();
        if (bQ2 == 4) {
            s = z ? (short) 2220 : (short) 2219;
        } else if (bQ2 == 6) {
            s = z ? (short) 2222 : (short) 2221;
        }
        m0();
        renderView.a(z, s);
    }
}
