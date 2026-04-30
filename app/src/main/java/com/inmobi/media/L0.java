package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L0 extends Lambda implements Function0 {
    public final /* synthetic */ S0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(S0 s0) {
        super(0);
        this.a = s0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        S0.d(this.a);
        return Unit.INSTANCE;
    }
}
