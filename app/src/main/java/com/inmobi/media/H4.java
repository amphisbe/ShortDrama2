package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class H4 extends AbstractC2410se {
    public final long d;
    public final InterfaceC2513z5 e;
    public final WeakReference f;
    public K g;

    @Override // com.inmobi.media.AbstractC2410se
    public final void a(Object obj) {
        byte[] bArr = (byte[]) obj;
        S0 s0 = (S0) this.f.get();
        if (s0 == null) {
            return;
        }
        if (this.g != null) {
            InterfaceC2513z5 interfaceC2513z5 = this.e;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).d("GetSignalsWorker", "AdUnit " + s0 + " state - FAILED");
            }
            s0.d((byte) 3);
        }
        F0 f0R = s0.r();
        if (f0R == null) {
            return;
        }
        K k = this.g;
        if (k != null) {
            InterfaceC2513z5 interfaceC2513z52 = this.e;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).a("GetSignalsWorker", "get signals failed", k);
            }
            s0.a(k.b, this.d);
            f0R.b(new InMobiAdRequestStatus(k.a.getStatusCode()));
            return;
        }
        if (bArr != null) {
            s0.b(this.d);
            f0R.a(bArr);
            InterfaceC2513z5 interfaceC2513z53 = this.e;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).a("GetSignalsWorker", "callback - onRequestCreated");
                return;
            }
            return;
        }
        s0.d((byte) 3);
        InterfaceC2513z5 interfaceC2513z54 = this.e;
        if (interfaceC2513z54 != null) {
            ((A5) interfaceC2513z54).d("GetSignalsWorker", "AdUnit " + this + " state - FAILED");
        }
        InterfaceC2513z5 interfaceC2513z55 = this.e;
        if (interfaceC2513z55 != null) {
            ((A5) interfaceC2513z55).b("GetSignalsWorker", "no request created - fail");
        }
        s0.a(13, this.d);
        f0R.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H4(S0 adUnit, long j, InterfaceC2513z5 interfaceC2513z5) {
        super(adUnit, (byte) 2);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.d = j;
        this.e = interfaceC2513z5;
        this.f = new WeakReference(adUnit);
    }

    @Override // com.inmobi.media.G1
    public final void c() {
        super.c();
        S0 s0 = (S0) this.f.get();
        if (s0 != null) {
            F0 f0R = s0.r();
            InterfaceC2513z5 interfaceC2513z5 = this.e;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("GetSignalsWorker", "onOOM");
            }
            if (f0R != null) {
                f0R.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
            }
        }
    }

    @Override // com.inmobi.media.G1
    public final void a() {
        S0 s0 = (S0) this.f.get();
        if ((s0 != null ? s0.H() : null) == null) {
            InterfaceC2513z5 interfaceC2513z5 = this.e;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("GetSignalsWorker", "OAManager is null");
            }
            b(null);
            return;
        }
        if (s0.r() == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.e;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("GetSignalsWorker", "listener is null");
            }
            b(null);
            return;
        }
        try {
            C2149ca c2149caH = s0.H();
            b(c2149caH != null ? new C2166da(c2149caH.a).a() : null);
        } catch (K e) {
            this.g = e;
            b(null);
        }
    }
}
