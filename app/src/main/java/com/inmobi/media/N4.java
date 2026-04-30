package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class N4 extends Lambda implements Function1 {
    public final /* synthetic */ O4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N4(O4 o4) {
        super(1);
        this.a = o4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Da result = (Da) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        O4 o4 = this.a;
        o4.getClass();
        Intrinsics.checkNotNullParameter(result, "result");
        o4.b.a(result);
        return Unit.INSTANCE;
    }
}
