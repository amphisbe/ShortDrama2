package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class K1 extends Lambda implements Function0 {
    public final /* synthetic */ M1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K1(M1 m1) {
        super(0);
        this.a = m1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        M1 m1 = this.a;
        InterfaceC2513z5 interfaceC2513z5 = m1.j;
        if (interfaceC2513z5 != null) {
            String str = m1.N;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "loadWithRetry success");
        }
        this.a.I0();
        return Unit.INSTANCE;
    }
}
