package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Rb extends Lambda implements Function1 {
    public static final Rb a = new Rb();

    public Rb() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2297lc it = (C2297lc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.i();
        return Unit.INSTANCE;
    }
}
