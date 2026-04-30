package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2438ua extends AbstractC2410se {
    public final C2220h d;
    public final C2492y0 e;
    public InMobiAdRequestStatus f;
    public final InterfaceC2513z5 g;
    public final WeakReference h;

    @Override // com.inmobi.media.AbstractC2410se
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        a(((Boolean) obj).booleanValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2438ua(S0 adUnit, C2220h ad, C2492y0 adSet, InMobiAdRequestStatus status, InterfaceC2513z5 interfaceC2513z5) {
        super(adUnit, (byte) 1);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(adSet, "adSet");
        Intrinsics.checkNotNullParameter(status, "status");
        this.d = ad;
        this.e = adSet;
        this.f = status;
        this.g = interfaceC2513z5;
        this.h = new WeakReference(adUnit);
    }

    public final void a(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("ParseAdResponseWorker", "onComplete result - " + z);
        }
        S0 s0 = (S0) this.h.get();
        if (s0 != null) {
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).c("ParseAdResponseWorker", "updating vitals in logger");
            }
            s0.a(z, this.f);
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.g;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).b("ParseAdResponseWorker", "onComplete - adunit is null");
        }
    }

    @Override // com.inmobi.media.G1
    public final void c() {
        super.c();
        this.f = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY);
        a(false);
    }

    @Override // com.inmobi.media.G1
    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("ParseAdResponseWorker", "execute task");
        }
        S0 s0 = (S0) this.h.get();
        if (s0 == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("ParseAdResponseWorker", "adUnit is null. fail.");
            }
            b(Boolean.FALSE);
            return;
        }
        if (this.e.n()) {
            InterfaceC2513z5 interfaceC2513z53 = this.g;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).c("ParseAdResponseWorker", "parsing for ad pods");
            }
            LinkedList<C2220h> linkedListF = this.e.f();
            C2220h first = linkedListF.getFirst();
            Intrinsics.checkNotNull(first);
            if (s0.a(first, 0, true)) {
                InterfaceC2513z5 interfaceC2513z54 = this.g;
                if (interfaceC2513z54 != null) {
                    ((A5) interfaceC2513z54).c("ParseAdResponseWorker", "parse success for ad index 0");
                }
                ListIterator<C2220h> listIterator = linkedListF.listIterator(1);
                Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
                while (listIterator.hasNext()) {
                    C2220h next = listIterator.next();
                    if (!s0.a(next, linkedListF.indexOf(next), false)) {
                        InterfaceC2513z5 interfaceC2513z55 = this.g;
                        if (interfaceC2513z55 != null) {
                            ((A5) interfaceC2513z55).b("ParseAdResponseWorker", "parseAdResponse fail for index - " + linkedListF.indexOf(next));
                        }
                        listIterator.remove();
                    } else {
                        InterfaceC2513z5 interfaceC2513z56 = this.g;
                        if (interfaceC2513z56 != null) {
                            ((A5) interfaceC2513z56).c("ParseAdResponseWorker", "parseAdResponse success for index - " + linkedListF.indexOf(next));
                        }
                    }
                }
                b(Boolean.TRUE);
                return;
            }
            InterfaceC2513z5 interfaceC2513z57 = this.g;
            if (interfaceC2513z57 != null) {
                ((A5) interfaceC2513z57).b("ParseAdResponseWorker", "didParseAdResponseAndExtractData failed");
            }
            b(Boolean.FALSE);
            return;
        }
        InterfaceC2513z5 interfaceC2513z58 = this.g;
        if (interfaceC2513z58 != null) {
            ((A5) interfaceC2513z58).c("ParseAdResponseWorker", "parsing for single ad");
        }
        b(Boolean.valueOf(s0.a(this.d, 0, true)));
    }
}
