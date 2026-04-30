package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class N {
    public final WeakReference a;
    public final String b;
    public final boolean c;
    public final AtomicBoolean d;
    public final String e;
    public InterfaceC2513z5 f;

    public N(WeakReference adUnitEventListener, String adtype, boolean z) {
        Intrinsics.checkNotNullParameter(adUnitEventListener, "adUnitEventListener");
        Intrinsics.checkNotNullParameter(adtype, "adtype");
        this.a = adUnitEventListener;
        this.b = adtype;
        this.c = z;
        this.d = new AtomicBoolean(false);
        this.e = String.valueOf(Reflection.getOrCreateKotlinClass(N.class).getSimpleName());
    }

    public final void a(Yd yd) {
        Zd zd;
        AtomicBoolean atomicBoolean;
        if (this.d.getAndSet(true)) {
            InterfaceC2513z5 interfaceC2513z5 = this.f;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).c(this.e, "skipping as Impression is already Called");
            }
            if (yd != null) {
                U0 u0 = yd.a;
                if (u0 == null || (zd = u0.b) == null || (atomicBoolean = zd.a) == null || !atomicBoolean.getAndSet(true)) {
                    yd.a().put("networkType", L3.q());
                    yd.a().put("errorCode", (short) 2179);
                    LinkedHashMap linkedHashMapA = yd.a();
                    Pd pd = Pd.a;
                    Pd.b("AdImpressionSuccessful", linkedHashMapA, Td.a);
                    return;
                }
                return;
            }
            return;
        }
        Zc zc = Zc.a;
        String str = this.b;
        Boolean boolValueOf = Boolean.valueOf(this.c);
        zc.getClass();
        Zc.a(str, boolValueOf);
        F0 f0 = (F0) this.a.get();
        if (f0 != null) {
            f0.a(yd);
        } else if (yd != null) {
            yd.c();
        }
        InterfaceC2513z5 interfaceC2513z52 = this.f;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a(this.e, "==== CHECKPOINT REACHED - IMPRESSION FIRED ====");
        }
        InterfaceC2513z5 interfaceC2513z53 = this.f;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).b();
        }
    }
}
