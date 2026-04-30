package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Y9 extends Lambda implements Function1 {
    public final /* synthetic */ Z9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y9(Z9 z9) {
        super(1);
        this.a = z9;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P9 it = (P9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC2513z5 interfaceC2513z5 = this.a.b;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("NovatiqDataHandler", "Novatiq hyper id synced");
        }
        return Unit.INSTANCE;
    }
}
