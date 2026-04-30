package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.C2307m6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2307m6 extends S0 {
    public int N;
    public boolean O;
    public Nd P;
    public Function0 Q;

    public static final void c(C2307m6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a(this$0.r());
    }

    public static final void d(C2307m6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b(this$0.r());
    }

    public static final /* synthetic */ String e() {
        return "m6";
    }

    @Override // com.inmobi.media.S0
    public final byte J() {
        return (byte) 1;
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    public void a(int i, @NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
    }

    public final short b(Context context) {
        try {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z5).a("m6", ">>> Starting InMobiAdActivity to display interstitial ad ...");
            }
            InterfaceC2475x container = k();
            if (container == null) {
                return (short) 2155;
            }
            if (Intrinsics.areEqual("unknown", container.getMarkupType())) {
                return (short) 2156;
            }
            SparseArray sparseArray = InMobiAdActivity.k;
            Intrinsics.checkNotNullParameter(container, "container");
            int iHashCode = container.hashCode();
            InMobiAdActivity.k.put(iHashCode, container);
            Intent intent = new Intent(context, (Class<?>) InMobiAdActivity.class);
            InterfaceC2513z5 obj = this.j;
            if (obj != null) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                HashMap map = AbstractC2306m5.a;
                String key = string.toString();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(obj, "obj");
                AbstractC2306m5.a.put(key, new WeakReference(obj));
                intent.putExtra("loggerCacheKey", string.toString());
            }
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iHashCode);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
            String strE = E();
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", Intrinsics.areEqual(strE, "html") ? 200 : Intrinsics.areEqual(strE, "htmlUrl") ? 202 : 201);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            if (context == null) {
                return (short) 2157;
            }
            if (b0()) {
                if (C() == -1) {
                    a(System.currentTimeMillis());
                }
                if (z() > 0) {
                    intent.setFlags(603979776);
                }
            }
            Uc.a.a(context, intent);
            return (short) 0;
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("InMobiInterstitial", "Cannot show ad; SDK encountered an unexpected error");
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            return (short) 2154;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307m6(@NotNull Context context, @NotNull Z adPlacement, @Nullable F0 f0) {
        super(context, adPlacement, f0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adPlacement, "adPlacement");
        this.P = new Nd();
        Intrinsics.checkNotNullExpressionValue("m6", "TAG");
        adPlacement.l();
        a(context, adPlacement, f0);
        c("activity");
    }

    public static final void e(C2307m6 this$0) {
        LinkedList<C2220h> linkedListF;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.s0();
        if (this$0.b0()) {
            C2492y0 c2492y0Y = this$0.y();
            int size = (c2492y0Y == null || (linkedListF = c2492y0Y.f()) == null) ? 0 : linkedListF.size();
            for (int i = 1; i < size; i++) {
                this$0.h(this$0.z() + 1);
                this$0.s0();
            }
        }
    }

    @NotNull
    public final Nd G0() {
        return this.P;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r1.equals("html") != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I0() {
        /*
            r6 = this;
            java.lang.String r0 = "Cannot handle markupType: "
            com.inmobi.media.z5 r1 = r6.j
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "m6"
            if (r1 == 0) goto L14
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            com.inmobi.media.A5 r1 = (com.inmobi.media.A5) r1
            java.lang.String r4 = "renderAdPostInternetCheck"
            r1.a(r3, r4)
        L14:
            r6.k0()
            boolean r1 = r6.o0()     // Catch: java.lang.IllegalStateException -> L50
            if (r1 == 0) goto L1f
            goto Lb8
        L1f:
            com.inmobi.media.U0 r1 = r6.s()     // Catch: java.lang.IllegalStateException -> L50
            r1.getClass()     // Catch: java.lang.IllegalStateException -> L50
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.IllegalStateException -> L50
            r1.g = r4     // Catch: java.lang.IllegalStateException -> L50
            r6.d0()     // Catch: java.lang.IllegalStateException -> L50
            java.lang.String r1 = r6.E()     // Catch: java.lang.IllegalStateException -> L50
            int r4 = r1.hashCode()     // Catch: java.lang.IllegalStateException -> L50
            r5 = -1084172778(0xffffffffbf60d616, float:-0.8782667)
            if (r4 == r5) goto L69
            r5 = 3213227(0x3107ab, float:4.50269E-39)
            if (r4 == r5) goto L52
            r5 = 1236050372(0x49aca1c4, float:1414200.5)
            if (r4 == r5) goto L47
            goto L71
        L47:
            java.lang.String r4 = "htmlUrl"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.IllegalStateException -> L50
            if (r1 != 0) goto L5a
            goto L71
        L50:
            r0 = move-exception
            goto L9d
        L52:
            java.lang.String r4 = "html"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.IllegalStateException -> L50
            if (r1 == 0) goto L71
        L5a:
            android.os.Handler r0 = r6.D()     // Catch: java.lang.IllegalStateException -> L50
            if (r0 == 0) goto Lb8
            i丨l.LLLlI11丨 r1 = new i丨l.LLLlI11丨     // Catch: java.lang.IllegalStateException -> L50
            r1.<init>()     // Catch: java.lang.IllegalStateException -> L50
            r0.post(r1)     // Catch: java.lang.IllegalStateException -> L50
            return
        L69:
            java.lang.String r4 = "inmobiJson"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.IllegalStateException -> L50
            if (r1 != 0) goto L8e
        L71:
            com.inmobi.media.z5 r1 = r6.j     // Catch: java.lang.IllegalStateException -> L50
            if (r1 == 0) goto Lb8
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)     // Catch: java.lang.IllegalStateException -> L50
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.IllegalStateException -> L50
            r4.<init>(r0)     // Catch: java.lang.IllegalStateException -> L50
            java.lang.String r0 = r6.E()     // Catch: java.lang.IllegalStateException -> L50
            r4.append(r0)     // Catch: java.lang.IllegalStateException -> L50
            java.lang.String r0 = r4.toString()     // Catch: java.lang.IllegalStateException -> L50
            com.inmobi.media.A5 r1 = (com.inmobi.media.A5) r1     // Catch: java.lang.IllegalStateException -> L50
            r1.a(r3, r0)     // Catch: java.lang.IllegalStateException -> L50
            return
        L8e:
            com.inmobi.media.z5 r0 = r6.j     // Catch: java.lang.IllegalStateException -> L50
            if (r0 == 0) goto Lb8
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)     // Catch: java.lang.IllegalStateException -> L50
            java.lang.String r1 = "Waiting for Vast Processing"
            com.inmobi.media.A5 r0 = (com.inmobi.media.A5) r0     // Catch: java.lang.IllegalStateException -> L50
            r0.a(r3, r1)     // Catch: java.lang.IllegalStateException -> L50
            return
        L9d:
            com.inmobi.media.z5 r1 = r6.j
            if (r1 == 0) goto Lab
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            com.inmobi.media.A5 r1 = (com.inmobi.media.A5) r1
            java.lang.String r2 = "Exception while loading ad."
            r1.a(r3, r2, r0)
        Lab:
            com.inmobi.ads.InMobiAdRequestStatus r0 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r0.<init>(r1)
            r1 = 1
            r2 = 2134(0x856, float:2.99E-42)
            r6.b(r0, r1, r2)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2307m6.I0():void");
    }

    public final void K0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).c(strE, "submitAdNotReady " + this);
        }
        Nd nd = this.P;
        U0 u0S = s();
        C2220h c2220hB = this.A ? b(this.x) : m();
        String strP = c2220hB != null ? c2220hB.p() : null;
        C2492y0 c2492y0Y = y();
        Boolean boolO = c2492y0Y != null ? c2492y0Y.o() : null;
        String strE2 = E();
        byte bQ = Q();
        W adNotReadyMetadata = new W(u0S, strP, boolO, strE2, bQ);
        nd.getClass();
        Intrinsics.checkNotNullParameter(adNotReadyMetadata, "adNotReadyMetadata");
        HashMap map = new HashMap();
        long j = u0S.c;
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("errorCode", Short.valueOf(bQ == 0 ? (short) 2204 : bQ == 1 ? (short) 2205 : bQ == 2 ? (short) 2206 : bQ == 3 ? (short) 2207 : bQ == 6 ? (short) 2208 : bQ == 7 ? (short) 2209 : bQ == 8 ? (short) 2242 : (short) 2210));
        if (strE2 != null) {
            map.put("markupType", strE2);
        }
        if (strP != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        if (boolO != null) {
            map.put("isRewarded", boolO);
        }
        String strA = u0S.a();
        if (strA.length() > 0) {
            map.put("metadataBlob", strA);
        }
        map.put("adType", u0S.a.q());
        map.put("networkType", L3.q());
        map.put("plId", Long.valueOf(u0S.a.I().l()));
        map.put("isAdLoaded", Boolean.valueOf(nd.a));
        String strM = u0S.a.I().m();
        if (strM != null) {
            map.put("plType", strM);
        }
        Pd pd = Pd.a;
        Pd.b("AdNotReady", map, Td.a);
    }

    public final void L0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("InMobiInterstitial", "Successfully loaded Interstitial ad markup in the WebView for placement id: " + I());
        }
        i();
        r0();
    }

    @Override // com.inmobi.media.S0
    public void c(@NotNull String monetizationContext) {
        Intrinsics.checkNotNullParameter(monetizationContext, "monetizationContext");
        super.c("activity");
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public synchronized void d(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        super.d(renderView);
        Handler handlerD = D();
        if (handlerD != null) {
            handlerD.post(new Runnable() { // from class: i丨l.丨LLi1丨丨
                @Override // java.lang.Runnable
                public final void run() {
                    C2307m6.c(this.f16494ill);
                }
            });
        }
    }

    public final void i(F0 f0) {
        if (f0 == null) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            }
            a(true, (short) 2151);
            return;
        }
        Function0 function0 = this.Q;
        if (function0 != null) {
            function0.invoke();
            return;
        }
        if (Q() == 8) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z52).b("m6", "unload has been called on this ad. Dont show. ");
            }
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            AbstractC2228h7.a((byte) 2, "m6", "Failed to show Ad as creative has called unload() on the Ad");
            a(true, (short) 2239);
            return;
        }
        if (!H0()) {
            AbstractC2228h7.a((byte) 2, "InMobiInterstitial", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z53).b("m6", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            AbstractC2228h7.a((byte) 1, "m6", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(true, (short) 2152);
            return;
        }
        g(f0);
        d((byte) 6);
        if (!Intrinsics.areEqual("html", E()) && !Intrinsics.areEqual("htmlUrl", E())) {
            A aV = v();
            int iHashCode = hashCode();
            C2195f6 c2195f6 = new C2195f6(this, f0);
            aV.getClass();
            A.a(iHashCode, c2195f6);
            return;
        }
        if (!W()) {
            h(f0);
            return;
        }
        b(f0, (short) 2153);
        InterfaceC2475x interfaceC2475xK = k();
        if (interfaceC2475xK != null) {
            interfaceC2475xK.b();
        }
    }

    @Override // com.inmobi.media.S0
    public void o(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if (!b0() || !a(renderView)) {
            C0();
        }
        super.o(renderView);
    }

    @Override // com.inmobi.media.S0
    @NotNull
    public String q() {
        return com.safedk.android.analytics.brandsafety.m.w;
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void r0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            ((A5) interfaceC2513z5).d("m6", "AdUnit " + this + " state - READY");
        }
        d((byte) 4);
        U0 u0S = s();
        u0S.getClass();
        u0S.i = SystemClock.elapsedRealtime();
        u0();
        z0();
        this.P.a = true;
        F0 f0R = r();
        if (f0R == null || !f0R.a()) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            ((A5) interfaceC2513z52).a("m6", "signaling Success");
        }
        f(f0R);
    }

    public final boolean D0() {
        if (f0()) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z5).a("m6", "Some of the dependency libraries for Interstitial not found");
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return false;
        }
        F0 f0R = r();
        if (f0R == null) {
            return false;
        }
        byte bQ = Q();
        if (bQ == 1) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("InMobiInterstitial", AbstractC2474we.n + I());
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD), false, (short) 2008);
        } else if (bQ == 7 || bQ == 6) {
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).b("InMobiInterstitial", AbstractC2474we.j + I());
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2010);
        } else if (bQ == 2) {
            if (!Intrinsics.areEqual("html", E()) && !Intrinsics.areEqual("htmlUrl", E())) {
                e(f0R);
            } else {
                InterfaceC2513z5 interfaceC2513z54 = this.j;
                if (interfaceC2513z54 != null) {
                    ((A5) interfaceC2513z54).b("InMobiInterstitial", AbstractC2474we.n + I());
                }
                a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD), false, (short) 2011);
            }
        } else {
            if (4 == Q()) {
                if (W()) {
                    g();
                } else {
                    InterfaceC2513z5 interfaceC2513z55 = this.j;
                    if (interfaceC2513z55 != null) {
                        Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                        ((A5) interfaceC2513z55).a("m6", "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    F0 f0R2 = r();
                    if (f0R2 == null) {
                        InterfaceC2513z5 interfaceC2513z56 = this.j;
                        if (interfaceC2513z56 != null) {
                            ((A5) interfaceC2513z56).b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
                        }
                    } else {
                        e(f0R2);
                        f(f0R2);
                    }
                    return false;
                }
            }
            e0();
            return true;
        }
        return false;
    }

    public final boolean E0() {
        InterfaceC2513z5 interfaceC2513z5;
        C2220h c2220hM = m();
        if (c2220hM == null) {
            return false;
        }
        AdConfig adConfigJ = j();
        Intrinsics.checkNotNull(adConfigJ);
        boolean zA = c2220hM.a(adConfigJ.getCacheConfig(q()).getTimeToLive());
        if (zA && (interfaceC2513z5 = this.j) != null) {
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            ((A5) interfaceC2513z5).b("m6", "Top ad has expired, failing show of ad.");
        }
        return !zA;
    }

    @Override // com.inmobi.media.S0
    @Nullable
    public Integer F() {
        AdConfig adConfigJ = j();
        if (adConfigJ != null) {
            return Integer.valueOf(adConfigJ.getMinimumRefreshInterval());
        }
        return null;
    }

    public final void F0() {
        InterfaceC2475x interfaceC2475xK = k();
        if (interfaceC2475xK == null) {
            return;
        }
        this.O = true;
        interfaceC2475xK.e();
    }

    public final boolean H0() {
        if (Q() == 4) {
            return true;
        }
        return false;
    }

    public boolean J0() {
        if (2 == Q()) {
            return true;
        }
        return false;
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void c0() {
        if (D0()) {
            super.c0();
        }
    }

    @Override // com.inmobi.media.S0
    public void g() {
        super.g();
        this.Q = null;
    }

    public final void h(@Nullable F0 f0) {
        short sB = b(t());
        if (f0 == null) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("InMobiInterstitial", "Listener was garbage collected.Unable to give callback");
                return;
            }
            return;
        }
        if (sB != 0) {
            a(true, sB);
        } else {
            f0.e();
        }
    }

    @UiThread
    public final void j(@Nullable final F0 f0) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            i(f0);
        } else {
            ((ExecutorC2340o7) AbstractC2512z4.d.getValue()).a.post(new Runnable() { // from class: i丨l.II丨L
                @Override // java.lang.Runnable
                public final void run() {
                    C2307m6.a(this.f16144ill, f0);
                }
            });
        }
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void j0() {
        if (p0()) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z5).a("m6", "renderAd without internet check");
            }
            I0();
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            ((A5) interfaceC2513z52).a("m6", "renderAd");
        }
        a(new C2275k6(this), new C2291l6(this));
    }

    @Override // com.inmobi.media.S0
    public void k0() {
        super.k0();
        this.N = 0;
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void m(@Nullable GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        super.m(gestureDetectorOnGestureListenerC2185ec);
        if (b0()) {
            int iIndexOf = this.g.indexOf(gestureDetectorOnGestureListenerC2185ec);
            if (iIndexOf < A()) {
                InterfaceC2513z5 interfaceC2513z5 = this.j;
                if (interfaceC2513z5 != null) {
                    Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                    ((A5) interfaceC2513z5).a("m6", "Ignoring loaded ad with index " + iIndexOf + " as current rendering index is " + A());
                    return;
                }
                return;
            }
            B().add(Integer.valueOf(iIndexOf));
            for (int i = 0; i < iIndexOf; i++) {
                if (this.g.get(i) != null) {
                    return;
                }
            }
            if (Q() == 2) {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    ((A5) interfaceC2513z52).a("m6", X8.a("m6", "TAG", "Providing success based on index ", iIndexOf));
                }
                b((byte) 1);
                i(iIndexOf);
                L0();
                return;
            }
            return;
        }
        if (Q() == 2) {
            b((byte) 1);
            L0();
        }
    }

    @Override // com.inmobi.media.S0
    public void q0() {
        F0 f0R = r();
        if (f0R != null) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z5).a("m6", "callback - onFetchSuccess");
            }
            e(f0R);
            return;
        }
        b((short) 2188);
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            ((A5) interfaceC2513z52).b("m6", "listener is null");
        }
    }

    @Override // com.inmobi.media.S0
    @Nullable
    public GestureDetectorOnGestureListenerC2185ec w() {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecW = super.w();
        if (this.O && gestureDetectorOnGestureListenerC2185ecW != null) {
            gestureDetectorOnGestureListenerC2185ecW.e();
        }
        return gestureDetectorOnGestureListenerC2185ecW;
    }

    public final void a(@NotNull Nd nd) {
        Intrinsics.checkNotNullParameter(nd, "<set-?>");
        this.P = nd;
    }

    @Override // com.inmobi.media.S0
    public void a(@Nullable byte[] bArr) {
        if (D0()) {
            super.a(bArr);
        }
    }

    public static final void a(C2307m6 this$0, F0 f0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.i(f0);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public synchronized void e(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        super.e(renderView);
        Handler handlerD = D();
        if (handlerD != null) {
            handlerD.post(new Runnable() { // from class: i丨l.LIIL
                @Override // java.lang.Runnable
                public final void run() {
                    C2307m6.d(this.f16204ill);
                }
            });
        }
    }

    public static final void a(final C2307m6 this$0, GestureDetectorOnGestureListenerC2185ec renderView, Context context) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(renderView, "$renderView");
        final int iIndexOf = this$0.g.indexOf(renderView);
        ArrayList list = this$0.g;
        Intrinsics.checkNotNullParameter(list, "list");
        if (iIndexOf < 0 || iIndexOf >= list.size()) {
            return;
        }
        short sB = this$0.b(context);
        if (sB != 0) {
            this$0.g(iIndexOf);
        }
        this$0.b(iIndexOf, sB == 0);
        Handler handlerD = this$0.D();
        if (handlerD != null) {
            handlerD.post(new Runnable() { // from class: i丨l.丨丨ILI
                @Override // java.lang.Runnable
                public final void run() {
                    C2307m6.a(this.f16538ill, iIndexOf);
                }
            });
        }
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    @WorkerThread
    public void a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView, @Nullable Context context) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).c(strE, "closeCurrentPodAd " + this);
        }
        if (b0()) {
            Integer numHigher = B().higher(Integer.valueOf(this.g.indexOf(renderView)));
            if (numHigher != null) {
                a(numHigher.intValue(), renderView, context);
            } else {
                b();
            }
        }
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void a(@Nullable F0 f0) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("m6", "TAG", "handleAdScreenDismissed ");
            sbA.append((int) Q());
            ((A5) interfaceC2513z5).c("m6", sbA.toString());
        }
        if (Q() == 7) {
            int i = this.N - 1;
            this.N = i;
            if (i == 1) {
                d((byte) 6);
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                    ((A5) interfaceC2513z52).d("m6", "AdUnit " + this + " state - RENDERED");
                    return;
                }
                return;
            }
            return;
        }
        if (Q() == 6 || Q() == 8) {
            this.N--;
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).a("InMobiInterstitial", "Interstitial ad dismissed for placement id: " + I());
            }
            if (f0 != null) {
                f0.b();
                return;
            }
            InterfaceC2513z5 interfaceC2513z54 = this.j;
            if (interfaceC2513z54 != null) {
                ((A5) interfaceC2513z54).c("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            }
        }
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void b(@Nullable F0 f0) {
        if (Q() == 6) {
            int i = this.N + 1;
            this.N = i;
            if (i == 1) {
                InterfaceC2513z5 interfaceC2513z5 = this.j;
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).a("InMobiInterstitial", "Successfully displayed Interstitial for placement id: " + I());
                }
                if (f0 != null) {
                    b((byte) 4);
                    d(f0);
                    return;
                }
                return;
            }
            d((byte) 7);
            return;
        }
        if (Q() == 7) {
            this.N++;
        }
    }

    @Override // com.inmobi.media.S0
    public void a(boolean z, @NotNull InMobiAdRequestStatus status) {
        String placementType;
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            ((A5) interfaceC2513z5).c("m6", "onDidParseAfterFetch - parsingResult - " + z);
        }
        super.a(z, status);
        if (Q() == 2) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).a("InMobiInterstitial", "Interstitial ad successfully fetched for placement id: " + I());
            }
            if (Intrinsics.areEqual(E(), "inmobiJson") && (placementType = I().m()) != null) {
                EnumC2112a7 enumC2112a7 = Cb.a;
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                Intrinsics.checkNotNullParameter("intNative", "logType");
                Intrinsics.checkNotNullParameter(placementType, "placementType");
                TelemetryConfig.LoggingConfig loggingConfig = Cb.d.getLoggingConfig();
                if (interfaceC2513z53 != null) {
                    EnumC2112a7 logLevel = Cb.a("intNative", placementType, loggingConfig);
                    double dB = Cb.b("intNative", placementType, loggingConfig);
                    C2497y5 config = new C2497y5(logLevel, dB);
                    Intrinsics.checkNotNullParameter(config, "config");
                    Objects.toString(config);
                    Ab ab = ((A5) interfaceC2513z53).a;
                    if (ab != null) {
                        Intrinsics.checkNotNullParameter(config, "config");
                        Objects.toString(config);
                        Objects.toString(ab.i);
                        if (!ab.i.get()) {
                            C2146c7 c2146c7 = ab.e;
                            c2146c7.getClass();
                            Intrinsics.checkNotNullParameter(logLevel, "logLevel");
                            c2146c7.a = logLevel;
                            ab.f.a = dB;
                        }
                    }
                }
            }
            q0();
        }
    }

    public final void b(@Nullable F0 f0, short s) {
        a(true, s);
        d((byte) 0);
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    @WorkerThread
    public void b() {
        if (b0()) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z5).a("m6", "Closing the ad as closeAll is called");
            }
            Handler handlerD = D();
            if (handlerD != null) {
                handlerD.post(new Runnable() { // from class: i丨l.丨Li丨lil
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2307m6.b(this.f16500ill);
                    }
                });
            }
        }
    }

    public static final void b(C2307m6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5 = this$0.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).a("S0", "clearAdPods " + this$0);
        }
        if (this$0.A) {
            this$0.h();
            this$0.g.clear();
            this$0.w = 0;
            this$0.x = 0;
            this$0.z.clear();
        }
        InterfaceC2513z5 interfaceC2513z52 = this$0.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).c("InMobiInterstitial", "Interstitial ad dismissed for placement id: " + this$0.I());
        }
        if (this$0.r() != null) {
            F0 f0R = this$0.r();
            if (f0R != null) {
                f0R.b();
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this$0.j;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).c("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
        }
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.Te
    @UiThread
    public void a(@NotNull C2220h ad, boolean z, short s) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        if (!z) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
            return;
        }
        try {
            super.a(ad, z, s);
        } catch (IllegalStateException e) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                StringBuilder sbA = H6.a("m6", "TAG", "Exception while onVastProcessCompleted : ");
                sbA.append(e.getMessage());
                ((A5) interfaceC2513z5).b("m6", sbA.toString());
            }
        }
        C2220h c2220hM = m();
        if (c2220hM == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 55);
        } else if (c2220hM.G()) {
            b(true);
            V();
        } else {
            a(c2220hM);
        }
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void a(@NotNull Z placement, boolean z) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        super.a(placement, z);
        if (!z) {
            if (Intrinsics.areEqual(I(), placement)) {
                if (2 == Q() || 4 == Q()) {
                    d((byte) 0);
                    InterfaceC2513z5 interfaceC2513z5 = this.j;
                    if (interfaceC2513z5 != null) {
                        Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                        ((A5) interfaceC2513z5).d("m6", "AdUnit " + this + " state - CREATED");
                    }
                    b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), false, (short) 0);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(I(), placement) && 2 == Q()) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z52).a("m6", "Asset are ready now");
            }
            if (a0()) {
                c(true);
                f();
            } else {
                r0();
            }
        }
    }

    @Override // com.inmobi.media.S0
    @UiThread
    public void a(@Nullable GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, short s) {
        super.a(gestureDetectorOnGestureListenerC2185ec, s);
        if (b0()) {
            int iIndexOf = this.g.indexOf(gestureDetectorOnGestureListenerC2185ec);
            boolean z = false;
            S0.a(this, iIndexOf, false, 2, null);
            int size = this.g.size();
            boolean z2 = true;
            boolean z3 = true;
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = z2;
                    i = -1;
                    break;
                }
                if (i != iIndexOf && this.g.get(i) != null) {
                    if (B().contains(Integer.valueOf(i))) {
                        break;
                    }
                    z2 = false;
                    z3 = false;
                }
                i++;
            }
            if (i != -1) {
                if (z3 && Q() == 2) {
                    b((byte) 1);
                    i(i);
                    InterfaceC2513z5 interfaceC2513z5 = this.j;
                    if (interfaceC2513z5 != null) {
                        StringBuilder sbA = H6.a("m6", "TAG", "Providing success based on currIndex ");
                        sbA.append(A());
                        sbA.append(" as ");
                        sbA.append(iIndexOf);
                        sbA.append(" failed");
                        ((A5) interfaceC2513z5).a("m6", sbA.toString());
                    }
                    L0();
                    return;
                }
                return;
            }
            if (z && Q() == 2) {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    ((A5) interfaceC2513z52).a("InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + I());
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
                return;
            }
            return;
        }
        if (Q() == 2) {
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).a("InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + I());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s);
        }
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    @WorkerThread
    public void a(int i, @NotNull final GestureDetectorOnGestureListenerC2185ec renderView, @Nullable final Context context) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if (!b0()) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                ((A5) interfaceC2513z5).a("m6", "Cannot show an pod ad as isPod is not set.");
                return;
            }
            return;
        }
        if (B().contains(Integer.valueOf(i)) && i > this.g.indexOf(renderView) && i < this.g.size() && this.g.get(i) != null && ((gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) this.g.get(i)) == null || gestureDetectorOnGestureListenerC2185ec.x0)) {
            if (context == null) {
                context = t();
            }
            super.a(i, renderView, context);
            Handler handlerD = D();
            if (handlerD != null) {
                handlerD.post(new Runnable() { // from class: i丨l.丨LlI丨1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2307m6.a(this.f16502ill, renderView, context);
                    }
                });
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            ((A5) interfaceC2513z52).a("m6", "Cannot show an pod ad with invalid index passed");
        }
        b(this.g.indexOf(renderView), false);
    }

    public static final void a(C2307m6 this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a(i, false);
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2105a0
    @WorkerThread
    public boolean a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if (b0()) {
            if (B().higher(Integer.valueOf(this.g.indexOf(renderView))) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.InterfaceC2187ee
    public void a(byte b) {
        if (b == 1) {
            if (b0()) {
                if (Q() == 2) {
                    if (B().isEmpty()) {
                        InterfaceC2513z5 interfaceC2513z5 = this.j;
                        if (interfaceC2513z5 != null) {
                            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                            ((A5) interfaceC2513z5).b("m6", "RenderView time out, none of the ad provided success");
                        }
                        h();
                        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2139);
                        return;
                    }
                    b((byte) 1);
                    InterfaceC2513z5 interfaceC2513z52 = this.j;
                    if (interfaceC2513z52 != null) {
                        StringBuilder sbA = H6.a("m6", "TAG", "RenderView time out, providing success based on ");
                        sbA.append(B().first());
                        ((A5) interfaceC2513z52).a("m6", sbA.toString());
                    }
                    Integer numFirst = B().first();
                    Intrinsics.checkNotNullExpressionValue(numFirst, "first(...)");
                    i(numFirst.intValue());
                    L0();
                    int size = this.g.size();
                    for (int i = 0; i < size; i++) {
                        if (!B().contains(Integer.valueOf(i))) {
                            S0.a(this, i, false, 2, null);
                        }
                    }
                    return;
                }
                h();
                return;
            }
            super.a(b);
            return;
        }
        super.a(b);
    }

    @Override // com.inmobi.media.S0, com.inmobi.media.AbstractC2217gc
    public void a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView, boolean z) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        super.a(renderView, z);
        byte bQ = Q();
        if (bQ == 4) {
            this.Q = new C2259j6(this, z ? (short) 2220 : (short) 2219);
            return;
        }
        if (bQ != 6) {
            if (bQ == 7) {
                short s = z ? (short) 2224 : (short) 2223;
                AbstractC2228h7.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
                InterfaceC2513z5 interfaceC2513z5 = this.j;
                if (interfaceC2513z5 != null) {
                    Intrinsics.checkNotNullExpressionValue("m6", "TAG");
                    ((A5) interfaceC2513z5).b("m6", "RenderProcess of the WebView has crashed. Please create another adUnit");
                }
                renderView.a(z, s);
                Activity fullScreenActivity = renderView.getFullScreenActivity();
                if (fullScreenActivity != null) {
                    InterfaceC2513z5 interfaceC2513z52 = renderView.i;
                    if (interfaceC2513z52 != null) {
                        String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        ((A5) interfaceC2513z52).c(TAG, "fullScreenActivity is not null and finishing");
                    }
                    fullScreenActivity.finish();
                }
                a(r());
                return;
            }
            return;
        }
        short s2 = z ? (short) 2222 : (short) 2221;
        AbstractC2228h7.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            Intrinsics.checkNotNullExpressionValue("m6", "TAG");
            ((A5) interfaceC2513z53).b("m6", "RenderProcess of the WebView has crashed. Please create another adUnit");
        }
        Activity fullScreenActivity2 = renderView.getFullScreenActivity();
        if (fullScreenActivity2 != null) {
            InterfaceC2513z5 interfaceC2513z54 = renderView.i;
            if (interfaceC2513z54 != null) {
                String TAG2 = GestureDetectorOnGestureListenerC2185ec.a1;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z54).c(TAG2, "fullScreenActivity is not null and finishing");
            }
            fullScreenActivity2.finish();
        }
        if (this.N == 0) {
            a(true, s2);
        } else {
            renderView.a(z, s2);
            a(r());
        }
    }
}
