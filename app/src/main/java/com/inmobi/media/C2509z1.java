package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2509z1 extends M1 {
    public final B1 S;

    @Override // com.inmobi.media.M1, com.inmobi.media.AbstractC2217gc
    public final void a(D1 audioStatusInternal) {
        Intrinsics.checkNotNullParameter(audioStatusInternal, "audioStatusInternal");
        F0 f0R = r();
        if (f0R != null) {
            f0R.a(audioStatusInternal);
        }
        B1 b1 = this.S;
        b1.getClass();
        Intrinsics.checkNotNullParameter(audioStatusInternal, "audioStatusInternal");
        if (!b1.a && audioStatusInternal == D1.e) {
            b1.a = true;
            C2385r5 c2385r5 = C2385r5.c;
            c2385r5.a = System.currentTimeMillis();
            c2385r5.b++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2509z1(Context context, Z placement, F0 f0) {
        super(context, placement, f0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.S = new B1();
    }

    @Override // com.inmobi.media.M1
    public final boolean D0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).c(strE, "canProceedToLoad");
        }
        if (f0()) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).b(strE2, "Some of the dependency libraries for Banner not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return false;
        }
        if (1 == Q() || 2 == Q()) {
            String strE3 = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
            AbstractC2228h7.a((byte) 1, strE3, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                String strE4 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE4, "<get-TAG>(...)");
                ((A5) interfaceC2513z53).b(strE4, "ad load in progress. ignore load");
            }
            a((short) 53);
            return false;
        }
        if (7 == Q()) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 15);
            AbstractC2228h7.a((byte) 1, "InMobi", AbstractC2474we.j + I().l());
            InterfaceC2513z5 interfaceC2513z54 = this.j;
            if (interfaceC2513z54 != null) {
                String strE5 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE5, "<get-TAG>(...)");
                ((A5) interfaceC2513z54).b(strE5, "Ad is active. ignore load");
            }
            return false;
        }
        if (Q() == 4) {
            if (!W()) {
                InterfaceC2513z5 interfaceC2513z55 = this.j;
                if (interfaceC2513z55 != null) {
                    String strE6 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE6, "<get-TAG>(...)");
                    ((A5) interfaceC2513z55).c(strE6, "signalCanShowForStateReady");
                }
                InterfaceC2513z5 interfaceC2513z56 = this.j;
                if (interfaceC2513z56 != null) {
                    String strE7 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE7, "<get-TAG>(...)");
                    ((A5) interfaceC2513z56).a(strE7, "An ad is ready with the ad unit. Signaling ad load success ...");
                }
                F0 f0R = r();
                if (f0R == null) {
                    AbstractC2228h7.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                    InterfaceC2513z5 interfaceC2513z57 = this.j;
                    if (interfaceC2513z57 != null) {
                        String strE8 = S0.e();
                        Intrinsics.checkNotNullExpressionValue(strE8, "<get-TAG>(...)");
                        ((A5) interfaceC2513z57).b(strE8, "listener is null. load show callback missed");
                    }
                } else {
                    InterfaceC2513z5 interfaceC2513z58 = this.j;
                    if (interfaceC2513z58 != null) {
                        String strE9 = S0.e();
                        Intrinsics.checkNotNullExpressionValue(strE9, "<get-TAG>(...)");
                        ((A5) interfaceC2513z58).a(strE9, "callback - onLoadSuccess");
                    }
                    f(f0R);
                }
                return false;
            }
            InterfaceC2513z5 interfaceC2513z59 = this.j;
            if (interfaceC2513z59 != null) {
                String strE10 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE10, "<get-TAG>(...)");
                ((A5) interfaceC2513z59).b(strE10, "ad is expired, clearing");
            }
            g();
        }
        e0();
        return true;
    }

    public final void d(short s) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).c(strE, "onShowFailure");
        }
        F0 f0R = r();
        if (f0R == null) {
            AbstractC2228h7.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).b(strE2, "listener is null. show fail callback missed. ");
            }
        } else {
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                String strE3 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
                ((A5) interfaceC2513z53).b(strE3, "callback - onAdShowFailed");
            }
            f0R.d();
        }
        if (s != 0) {
            InterfaceC2513z5 interfaceC2513z54 = this.j;
            if (interfaceC2513z54 != null) {
                String strE4 = S0.e();
                ((A5) interfaceC2513z54).b(strE4, X8.a(strE4, "<get-TAG>(...)", "show failed - ", s));
            }
            c(s);
        }
    }

    @Override // com.inmobi.media.M1, com.inmobi.media.S0, com.inmobi.media.AbstractC2217gc
    public final void i(GestureDetectorOnGestureListenerC2185ec renderView) {
        F0 f0R;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).c(strE, "onRenderViewVisible");
        }
        if (Q() == 4 && (f0R = r()) != null) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).a(strE2, "callback - onAdDisplayed");
            }
            d(f0R);
        }
        super.i(renderView);
    }

    @Override // com.inmobi.media.M1, com.inmobi.media.S0
    public final String q() {
        return "audio";
    }

    @Override // com.inmobi.media.M1, com.inmobi.media.AbstractC2217gc
    public final void a(boolean z) {
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6 c6A = B6.a(contextD, "audio_pref_file");
        Intrinsics.checkNotNullParameter("user_mute_count", "key");
        int i = c6A.a.getInt("user_mute_count", 0);
        C6.a(c6A, "user_mute_count", z ? Math.max(0, i - 1) : i + 1, false, 4, (Object) null);
    }
}
