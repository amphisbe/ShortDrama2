package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class E8 extends AbstractC2410se {
    public final WeakReference d;

    @Override // com.inmobi.media.AbstractC2410se
    public final void a(Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        S0 s0 = (C2147c8) this.d.get();
        if (s0 == null) {
            return;
        }
        if (sShortValue != 0) {
            s0.a(new WeakReference<>(s0.r()), sShortValue, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        if (2 == s0.Q()) {
            s0.d((byte) 4);
            InterfaceC2475x interfaceC2475xK = s0.k();
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecX = s0.x();
            F0 f0R = s0.r();
            if (!(interfaceC2475xK instanceof T7)) {
                if (f0R != null) {
                    Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                    f0R.a(s0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    return;
                }
                return;
            }
            T7 t7 = (T7) interfaceC2475xK;
            t7.H = gestureDetectorOnGestureListenerC2185ecX;
            t7.K = s0.T();
            U0 u0S = s0.s();
            u0S.getClass();
            u0S.i = SystemClock.elapsedRealtime();
            s0.u0();
            s0.z0();
            if (f0R != null) {
                Intrinsics.checkNotNullExpressionValue("c8", "TAG");
                s0.f(f0R);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E8(C2147c8 adUnit) {
        super(adUnit, (byte) 6);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.d = new WeakReference(adUnit);
    }

    @Override // com.inmobi.media.G1
    public final void c() {
        F0 f0R;
        super.c();
        S0 s0 = (C2147c8) this.d.get();
        if (s0 != null && (f0R = s0.r()) != null) {
            f0R.a(s0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    @Override // com.inmobi.media.G1
    public final void a() {
        C2147c8 c2147c8 = (C2147c8) this.d.get();
        if (c2147c8 == null) {
            b((short) 13);
            return;
        }
        F0 f0R = c2147c8.r();
        if (f0R != null) {
            b(Short.valueOf(c2147c8.c(f0R)));
        }
    }
}
