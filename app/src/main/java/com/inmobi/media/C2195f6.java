package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2195f6 extends AbstractC2410se {
    public final WeakReference d;
    public final WeakReference e;
    public short f;

    @Override // com.inmobi.media.AbstractC2410se
    public final void a(Object obj) {
        F0 f0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2307m6 c2307m6 = (C2307m6) this.d.get();
        if (c2307m6 == null || (f0 = (F0) this.e.get()) == null) {
            return;
        }
        if (!zBooleanValue) {
            short s = this.f;
            if (s != 0) {
                c2307m6.a(this.e, s, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            } else {
                c2307m6.b(f0, (short) 85);
                return;
            }
        }
        InterfaceC2475x interfaceC2475xK = c2307m6.k();
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecX = c2307m6.x();
        if (gestureDetectorOnGestureListenerC2185ecX != null) {
            if (interfaceC2475xK instanceof T7) {
                T7 t7 = (T7) interfaceC2475xK;
                t7.H = gestureDetectorOnGestureListenerC2185ecX;
                t7.K = c2307m6.T();
            } else {
                c2307m6.b(f0, (short) 84);
            }
        }
        c2307m6.h(f0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2195f6(C2307m6 adUnit, F0 eventListener) {
        super(adUnit, (byte) 5);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.d = new WeakReference(adUnit);
        this.e = new WeakReference(eventListener);
    }

    @Override // com.inmobi.media.G1
    public final void c() {
        super.c();
        C2307m6 c2307m6 = (C2307m6) this.d.get();
        if (c2307m6 != null && ((F0) this.e.get()) != null) {
            c2307m6.a(this.e, (short) 40, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    @Override // com.inmobi.media.G1
    public final void a() {
        C2307m6 c2307m6 = (C2307m6) this.d.get();
        F0 f0 = (F0) this.e.get();
        if (c2307m6 != null && f0 != null) {
            if (c2307m6.E0()) {
                short sC = c2307m6.c(f0);
                this.f = sC;
                b(Boolean.valueOf(sC == 0));
                return;
            }
            b(Boolean.FALSE);
            return;
        }
        b(Boolean.FALSE);
    }
}
