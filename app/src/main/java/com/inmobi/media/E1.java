package com.inmobi.media;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.E1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class E1 extends AbstractC2474we {
    public C2509z1 o;
    public C2509z1 p;
    public C2509z1 q;
    public C2509z1 r;

    @Override // com.inmobi.media.AbstractC2474we
    public final void a(byte[] bArr, PublisherCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public final void b(final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).c(str, "onAdFetchSuccess " + this);
        }
        C2509z1 c2509z1 = this.r;
        if ((c2509z1 != null ? c2509z1.m() : null) == null) {
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                String str2 = F1.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P2).b(str2, "adObject is null, fetch failed");
            }
            a((S0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            String str3 = F1.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P3).a(str3, "Ad fetch successful, calling loadIntoView()");
        }
        super.b(info);
        s().post(new Runnable() { // from class: i丨l.ii丨1
            @Override // java.lang.Runnable
            public final void run() {
                E1.a(this.f16341ill, info);
            }
        });
    }

    public E1(InMobiAudio.a callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        b(callbacks);
    }

    public static final void a(E1 this$0, AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdFetchSuccessful(info);
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public final void c(final AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).c(str, "onAdLoadSucceeded " + this);
        }
        super.c(info);
        a((byte) 0);
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String str2 = F1.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P2).d(str2, "AdManager state - CREATED");
        }
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            String str3 = F1.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P3).a(str3, "Ad load successful, providing callback");
        }
        s().post(new Runnable() { // from class: i丨l.i丨1lL1l
            @Override // java.lang.Runnable
            public final void run() {
                E1.b(this.f16371ill, info);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public final void a(S0 s0, InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).b(str, "onAdLoadFailed");
        }
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            ((A5) interfaceC2513z5P2).a();
        }
    }

    @Override // com.inmobi.media.F0
    public final void d() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "onAdShowFailed " + this);
        }
        s().post(new Runnable() { // from class: i丨l.丨丨Li丨i
            @Override // java.lang.Runnable
            public final void run() {
                E1.a(this.f16540ill);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2474we
    public final S0 j() {
        Byte bValueOf;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).c(str, "shouldUseForegroundUnit " + this);
        }
        C2509z1 c2509z1 = this.q;
        if (c2509z1 != null) {
            bValueOf = Byte.valueOf(c2509z1.Q());
        } else {
            bValueOf = null;
        }
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String str2 = F1.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P2).d(str2, "State - " + bValueOf);
        }
        if ((bValueOf != null && bValueOf.byteValue() == 4) || ((bValueOf != null && bValueOf.byteValue() == 7) || (bValueOf != null && bValueOf.byteValue() == 6))) {
            return this.q;
        }
        return this.r;
    }

    @Override // com.inmobi.media.AbstractC2474we
    public final void w() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "submitAdLoadCalled " + this);
        }
        C2509z1 c2509z1 = this.r;
        if (c2509z1 != null) {
            c2509z1.t0();
        }
    }

    public final void x() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).c(str, "registerLifeCycleCallbacks " + this);
        }
        C2509z1 c2509z1 = this.o;
        if (c2509z1 != null) {
            c2509z1.H0();
        }
        C2509z1 c2509z12 = this.p;
        if (c2509z12 != null) {
            c2509z12.H0();
        }
    }

    public final void y() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "loadIntoView " + this);
        }
        C2509z1 c2509z1 = this.r;
        if (c2509z1 != null) {
            if (a("InMobi", c2509z1.I().toString())) {
                a((byte) 8);
                InterfaceC2513z5 interfaceC2513z5P2 = p();
                if (interfaceC2513z5P2 != null) {
                    String str2 = F1.a;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z5P2).d(str2, "AdManager state - LOADING_INTO_VIEW");
                }
                c2509z1.j0();
                return;
            }
            return;
        }
        throw new IllegalStateException(AbstractC2474we.m);
    }

    public static final void a(E1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2513z5 interfaceC2513z5P = this$0.p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "callback - onAdDisplayFailed");
        }
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdDisplayFailed();
        }
        InterfaceC2513z5 interfaceC2513z5P2 = this$0.p();
        if (interfaceC2513z5P2 != null) {
            ((A5) interfaceC2513z5P2).a();
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public final void a(AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "onAdDisplayed");
        }
        super.a(info);
        S0 s0J = j();
        if (s0J != null) {
            s0J.x0();
        }
    }

    public static final void b(E1 this$0, AdMetaInfo info) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        PublisherCallbacks publisherCallbacksL = this$0.l();
        if (publisherCallbacksL != null) {
            publisherCallbacksL.onAdLoadSucceeded(info);
        }
    }

    @Override // com.inmobi.media.AbstractC2474we, com.inmobi.media.F0
    public final void b() {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "onAdDismissed " + this);
        }
        a((byte) 0);
        InterfaceC2513z5 interfaceC2513z5P2 = p();
        if (interfaceC2513z5P2 != null) {
            String str2 = F1.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P2).d(str2, "AdManager state - CREATED");
        }
        InterfaceC2513z5 interfaceC2513z5P3 = p();
        if (interfaceC2513z5P3 != null) {
            ((A5) interfaceC2513z5P3).a();
        }
        super.b();
    }

    public final void a(final InMobiAudio audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "show called");
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                a((RelativeLayout) audio);
            } else {
                s().post(new Runnable() { // from class: i丨l.i丨丨Ll
                    @Override // java.lang.Runnable
                    public final void run() {
                        E1.a(this.f16387ill, audio);
                    }
                });
            }
        } catch (Exception e) {
            C2509z1 c2509z1 = this.r;
            if (c2509z1 != null) {
                c2509z1.d((short) 26);
            }
            String str2 = F1.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            AbstractC2228h7.a((byte) 1, str2, "Unable to show ad; SDK encountered an unexpected error");
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                ((A5) interfaceC2513z5P2).b(str2, rf.a(e, H6.a(str2, "access$getTAG$p(...)", "Show failed with unexpected error: ")));
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public final void b(String adSize) {
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "load 1 " + this);
        }
        C2509z1 c2509z1 = this.r;
        if (c2509z1 != null && a("InMobi", c2509z1.I().toString(), l()) && c2509z1.e((byte) 1)) {
            a((byte) 1);
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                String str2 = F1.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P2).d(str2, "AdManager state - LOADING");
            }
            d(null);
            c2509z1.e(adSize);
            c2509z1.e(false);
        }
    }

    public static final void a(E1 this$0, RelativeLayout audio) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(audio, "$audio");
        this$0.a(audio);
    }

    public final void a(RelativeLayout relativeLayout) {
        InterfaceC2475x interfaceC2475xK;
        Z zI;
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).a(str, "showAudioAd");
        }
        C2509z1 c2509z1 = this.q;
        if (c2509z1 != null ? c2509z1.E0() : false) {
            String str2 = F1.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            AbstractC2228h7.a((byte) 1, str2, "An ad is currently being viewed by the user. Please wait for the user to close the ad before showing another ad.");
            InterfaceC2513z5 interfaceC2513z5P2 = p();
            if (interfaceC2513z5P2 != null) {
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P2).b(str2, "ad is active");
            }
            C2509z1 c2509z12 = this.r;
            if (c2509z12 != null) {
                c2509z12.d((short) 15);
                return;
            }
            return;
        }
        C2509z1 c2509z13 = this.r;
        if (c2509z13 != null) {
            InterfaceC2513z5 interfaceC2513z5 = c2509z13.j;
            if (interfaceC2513z5 != null) {
                String strE = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                ((A5) interfaceC2513z5).c(strE, "canProceedToShow");
            }
            if (c2509z13.W()) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                AbstractC2228h7.a((byte) 1, strE2, "Ad Show has failed because current ad is expired. Please call load() again.");
                InterfaceC2513z5 interfaceC2513z52 = c2509z13.j;
                if (interfaceC2513z52 != null) {
                    String strE3 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
                    ((A5) interfaceC2513z52).b(strE3, "ad is expired");
                }
                InterfaceC2513z5 interfaceC2513z53 = c2509z13.j;
                if (interfaceC2513z53 != null) {
                    String strE4 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE4, "<get-TAG>(...)");
                    ((A5) interfaceC2513z53).d(strE4, "AdUnit " + c2509z13 + " state - CREATED");
                }
                c2509z13.d((byte) 0);
                c2509z13.d((short) 2153);
                return;
            }
            byte bQ = c2509z13.Q();
            if (bQ == 1 || bQ == 2) {
                AbstractC2228h7.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
                InterfaceC2513z5 interfaceC2513z54 = c2509z13.j;
                if (interfaceC2513z54 != null) {
                    String strE5 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE5, "<get-TAG>(...)");
                    ((A5) interfaceC2513z54).b(strE5, "ad is not ready");
                }
                InterfaceC2513z5 interfaceC2513z55 = c2509z13.j;
                if (interfaceC2513z55 != null) {
                    String strE6 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE6, "<get-TAG>(...)");
                    ((A5) interfaceC2513z55).a(strE6, "callback - onShowFailure");
                }
                c2509z13.d((short) 2152);
                return;
            }
            if (bQ == 3) {
                AbstractC2228h7.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                c2509z13.d((short) 0);
                InterfaceC2513z5 interfaceC2513z56 = c2509z13.j;
                if (interfaceC2513z56 != null) {
                    String strE7 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE7, "<get-TAG>(...)");
                    ((A5) interfaceC2513z56).a(strE7, "callback - onShowFailure");
                }
                InterfaceC2513z5 interfaceC2513z57 = c2509z13.j;
                if (interfaceC2513z57 != null) {
                    String strE8 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE8, "<get-TAG>(...)");
                    ((A5) interfaceC2513z57).b(strE8, "ad is failed");
                    return;
                }
                return;
            }
            if (bQ == 8) {
                AbstractC2228h7.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                c2509z13.d((short) 0);
                InterfaceC2513z5 interfaceC2513z58 = c2509z13.j;
                if (interfaceC2513z58 != null) {
                    String strE9 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE9, "<get-TAG>(...)");
                    ((A5) interfaceC2513z58).a(strE9, "callback - onShowFailure");
                }
                InterfaceC2513z5 interfaceC2513z59 = c2509z13.j;
                if (interfaceC2513z59 != null) {
                    String strE10 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE10, "<get-TAG>(...)");
                    ((A5) interfaceC2513z59).b(strE10, "ad is unloaded");
                    return;
                }
                return;
            }
            if (bQ == 0) {
                AbstractC2228h7.a((byte) 1, "InMobi", "Ad Show has Failed. Please call load() before calling show().");
                c2509z13.d((short) 0);
                InterfaceC2513z5 interfaceC2513z510 = c2509z13.j;
                if (interfaceC2513z510 != null) {
                    String strE11 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE11, "<get-TAG>(...)");
                    ((A5) interfaceC2513z510).a(strE11, "callback - onShowFailure");
                }
                InterfaceC2513z5 interfaceC2513z511 = c2509z13.j;
                if (interfaceC2513z511 != null) {
                    String strE12 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE12, "<get-TAG>(...)");
                    ((A5) interfaceC2513z511).b(strE12, "show called before load");
                    return;
                }
                return;
            }
            InterfaceC2513z5 interfaceC2513z5P3 = p();
            if (interfaceC2513z5P3 != null) {
                String str3 = F1.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P3).a(str3, "swapAdUnits " + this);
            }
            C2509z1 c2509z14 = this.q;
            if (Intrinsics.areEqual(c2509z14, this.o)) {
                this.q = this.p;
                this.r = this.o;
            } else if (Intrinsics.areEqual(c2509z14, this.p) || c2509z14 == null) {
                this.q = this.o;
                this.r = this.p;
            }
            InterfaceC2513z5 interfaceC2513z5P4 = p();
            if (interfaceC2513z5P4 != null) {
                String str4 = F1.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5P4).a(str4, "displayAd " + this);
            }
            C2509z1 c2509z15 = this.q;
            if (c2509z15 == null || (interfaceC2475xK = c2509z15.k()) == null) {
                return;
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) interfaceC2475xK;
            Xe viewableAd = gestureDetectorOnGestureListenerC2185ec.getViewableAd();
            C2509z1 c2509z16 = this.q;
            if (c2509z16 != null && (zI = c2509z16.I()) != null && zI.p()) {
                gestureDetectorOnGestureListenerC2185ec.e();
            }
            ViewParent parent = gestureDetectorOnGestureListenerC2185ec.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            View viewD = viewableAd.d();
            viewableAd.a((Map) null);
            C2509z1 c2509z17 = this.r;
            if (c2509z17 != null) {
                c2509z17.F0();
            }
            if (viewGroup == null) {
                relativeLayout.addView(viewD, layoutParams);
            } else {
                viewGroup.removeAllViews();
                viewGroup.addView(viewD, layoutParams);
            }
            C2509z1 c2509z18 = this.r;
            if (c2509z18 != null) {
                c2509z18.g();
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2474we
    public final void a(short s) {
        InterfaceC2513z5 interfaceC2513z5P = p();
        if (interfaceC2513z5P != null) {
            String str = F1.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5P).b(str, "submitAdLoadDroppedAtSDK " + this);
        }
        C2509z1 c2509z1 = this.r;
        if (c2509z1 != null) {
            c2509z1.a(s);
        }
    }
}
