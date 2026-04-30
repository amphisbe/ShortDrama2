package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Q0 extends G1 {
    public final /* synthetic */ S0 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(S0 s0, String str, String str2) {
        super(s0);
        this.d = s0;
        this.e = str;
        this.f = str2;
    }

    @Override // com.inmobi.media.G1
    public final void a() {
        S0 s0 = (S0) this.b.get();
        if (s0 != null) {
            C2220h c2220hM = s0.m();
            if (c2220hM == null || !Intrinsics.areEqual(c2220hM.s(), this.e)) {
                InterfaceC2513z5 interfaceC2513z5 = this.d.j;
                if (interfaceC2513z5 != null) {
                    String strE = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                    ((A5) interfaceC2513z5).b(strE, "Impression ID is null for saveBlob");
                    return;
                }
                return;
            }
            S0.a(s0, c2220hM, this.f);
            InterfaceC2513z5 interfaceC2513z52 = this.d.j;
            if (interfaceC2513z52 != null) {
                String strE2 = S0.e();
                StringBuilder sbA = H6.a(strE2, "<get-TAG>(...)", "Updated blob ");
                sbA.append(this.f);
                ((A5) interfaceC2513z52).c(strE2, sbA.toString());
            }
        }
    }
}
