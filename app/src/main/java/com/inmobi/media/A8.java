package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class A8 implements InterfaceC2214g9 {
    public final /* synthetic */ D8 a;
    public final /* synthetic */ C2148c9 b;

    public A8(D8 d8, C2148c9 c2148c9) {
        this.a = d8;
        this.b = c2148c9;
    }

    public final void a(byte b) {
        T7 t7 = this.a.b;
        if (t7.t || !(t7 instanceof C2114a9) || b == 4) {
            return;
        }
        try {
            if (b == 0) {
                We we = ((C2114a9) t7).p;
                if (we != null) {
                    we.a((byte) 5);
                    return;
                }
                return;
            }
            if (b == 1) {
                ((C2114a9) t7).g(this.b);
                return;
            }
            if (b == 2) {
                ((C2114a9) t7).f(this.b);
            } else if (b == 3) {
                ((C2114a9) t7).h(this.b);
            } else if (b == 5) {
                ((C2114a9) t7).d(this.b);
            }
        } catch (Exception e) {
            D8 d8 = this.a;
            InterfaceC2513z5 interfaceC2513z5 = d8.f;
            if (interfaceC2513z5 != null) {
                String str = d8.g;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                StringBuilder sb = new StringBuilder("SDK encountered unexpected error in handling (");
                sb.append((int) b);
                sb.append(") event; ");
                ((A5) interfaceC2513z5).b(str, rf.a(e, sb));
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }
}
