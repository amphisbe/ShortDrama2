package com.inmobi.media;

import android.os.Handler;
import com.inmobi.media.P0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class P0 {
    public final /* synthetic */ S0 a;
    public final /* synthetic */ WeakReference b;

    public static final void b(S0 this$0, WeakReference listenerWeakReference) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(listenerWeakReference, "$listenerWeakReference");
        InterfaceC2513z5 interfaceC2513z5 = this$0.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).a(strE, "callback- onAdDisplayed");
        }
        this$0.b((F0) listenerWeakReference.get());
    }

    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            StringBuilder sbA = H6.a(strE, "<get-TAG>(...)", "Ad interaction for placement id: ");
            sbA.append(this.a.I());
            ((A5) interfaceC2513z5).a(strE, sbA.toString());
        }
        if (this.a.Z()) {
            InterfaceC2513z5 interfaceC2513z52 = this.a.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).b(strE2, "ad unit is destroyed");
                return;
            }
            return;
        }
        F0 f0 = (F0) this.b.get();
        if (f0 != null) {
            InterfaceC2513z5 interfaceC2513z53 = this.a.j;
            if (interfaceC2513z53 != null) {
                String strE3 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
                ((A5) interfaceC2513z53).a(strE3, "callback - onAdInteraction");
            }
            f0.a(new HashMap());
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.a.j;
        if (interfaceC2513z54 != null) {
            String strE4 = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE4, "<get-TAG>(...)");
            ((A5) interfaceC2513z54).b(strE4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public P0(S0 s0, WeakReference weakReference) {
        this.a = s0;
        this.b = weakReference;
    }

    public final void c() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).a(strE, "onAdDisplayFailed native interaction callback");
        }
        if (this.a.Z()) {
            InterfaceC2513z5 interfaceC2513z52 = this.a.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).b(strE2, "callback onAdDisplayFailed failed. already destroyed.");
                return;
            }
            return;
        }
        F0 f0 = (F0) this.b.get();
        if (f0 != null) {
            InterfaceC2513z5 interfaceC2513z53 = this.a.j;
            if (interfaceC2513z53 != null) {
                String strE3 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
                ((A5) interfaceC2513z53).a(strE3, "callback - onAdShowFailed");
            }
            this.a.a(f0, (short) 91);
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.a.j;
        if (interfaceC2513z54 != null) {
            String strE4 = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE4, "<get-TAG>(...)");
            ((A5) interfaceC2513z54).b(strE4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void d() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).c(strE, "onAdDisplay ");
        }
        this.a.b((byte) 4);
        if (this.a.Z()) {
            InterfaceC2513z5 interfaceC2513z52 = this.a.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).b(strE2, "onAdDisplay callback failed. adunit destroyed.");
                return;
            }
            return;
        }
        Handler handlerD = this.a.D();
        if (handlerD != null) {
            final S0 s0 = this.a;
            final WeakReference weakReference = this.b;
            handlerD.post(new Runnable() { // from class: i丨l.I1II
                @Override // java.lang.Runnable
                public final void run() {
                    P0.b(s0, weakReference);
                }
            });
        }
    }

    public final void e() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).c(strE, "onAdFullScreenWillDisplay");
        }
        if (this.a.Z()) {
            InterfaceC2513z5 interfaceC2513z52 = this.a.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).a(strE2, "onAdFullScreenWillDisplay callback failed. adunit destroyed");
                return;
            }
            return;
        }
        F0 f0 = (F0) this.b.get();
        if (f0 != null) {
            InterfaceC2513z5 interfaceC2513z53 = this.a.j;
            if (interfaceC2513z53 != null) {
                String strE3 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
                ((A5) interfaceC2513z53).a(strE3, "callback - onAdScreenWillDisplay");
            }
            f0.e();
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.a.j;
        if (interfaceC2513z54 != null) {
            String strE4 = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE4, "<get-TAG>(...)");
            ((A5) interfaceC2513z54).b(strE4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void f() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            StringBuilder sbA = H6.a(strE, "<get-TAG>(...)", "Successfully impressed ad for placement id: ");
            sbA.append(this.a.I());
            ((A5) interfaceC2513z5).a(strE, sbA.toString());
        }
        if (this.a.Z()) {
            InterfaceC2513z5 interfaceC2513z52 = this.a.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).b(strE2, "ad unit is destroyed");
                return;
            }
            return;
        }
        F0 f0 = (F0) this.b.get();
        if (f0 != null) {
            InterfaceC2513z5 interfaceC2513z53 = this.a.j;
            if (interfaceC2513z53 != null) {
                String strE3 = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
                ((A5) interfaceC2513z53).a(strE3, "callback - onAdImpressed");
            }
            f0.c();
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.a.j;
        if (interfaceC2513z54 != null) {
            String strE4 = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE4, "<get-TAG>(...)");
            ((A5) interfaceC2513z54).b(strE4, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void g() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).a(strE, "onUserLeftApplication");
        }
        if (this.a.Z()) {
            return;
        }
        F0 f0 = (F0) this.b.get();
        if (f0 != null) {
            f0.h();
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.a.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void h() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).a(strE, "onUserSkippedMedia");
        }
        if (this.a.Z()) {
            return;
        }
        F0 f0 = (F0) this.b.get();
        if (f0 != null) {
            f0.i();
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.a.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void b() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).a(strE, "onAdDismissed");
        }
        if (this.a.Z()) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.a.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a("InMobi", "Ad dismissed for placement id: " + this.a.I());
        }
        Handler handlerD = this.a.D();
        if (handlerD != null) {
            final S0 s0 = this.a;
            final WeakReference weakReference = this.b;
            handlerD.post(new Runnable() { // from class: i丨l.llL丨1
                @Override // java.lang.Runnable
                public final void run() {
                    P0.a(s0, weakReference);
                }
            });
        }
    }

    public static final void a(S0 this$0, WeakReference listenerWeakReference) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(listenerWeakReference, "$listenerWeakReference");
        this$0.a((F0) listenerWeakReference.get());
    }
}
