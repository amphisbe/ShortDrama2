package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class O0 extends Lambda implements Function0 {
    public final /* synthetic */ S0 a;
    public final /* synthetic */ byte[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(S0 s0, byte[] bArr) {
        super(0);
        this.a = s0;
        this.b = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.d((byte) 1);
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            StringBuilder sbA = H6.a(strE, "<get-TAG>(...)", "AdUnit ");
            sbA.append(this.a);
            sbA.append(" state - LOADING");
            ((A5) interfaceC2513z5).d(strE, sbA.toString());
        }
        InterfaceC2513z5 interfaceC2513z52 = this.a.j;
        if (interfaceC2513z52 != null) {
            String strE2 = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
            ((A5) interfaceC2513z52).c(strE2, "starting load with response worker");
        }
        A aV = this.a.v();
        int iHashCode = this.a.hashCode();
        S0 s0 = this.a;
        C2149ca c2149caH = s0.H();
        Intrinsics.checkNotNull(c2149caH);
        V6 v6 = new V6(s0, c2149caH, this.b, this.a.j);
        aV.getClass();
        A.a(iHashCode, v6);
        return Unit.INSTANCE;
    }
}
