package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.x6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2482x6 extends Lambda implements Function1 {
    public final /* synthetic */ C2139c0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2482x6(C2139c0 c2139c0) {
        super(1);
        this.a = c2139c0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P9 it = (P9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.invoke(it.d);
        return Unit.INSTANCE;
    }
}
