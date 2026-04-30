package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.b6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2128b6 extends Lambda implements Function0 {
    public final /* synthetic */ C2162d6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2128b6(C2162d6 c2162d6) {
        super(0);
        this.a = c2162d6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC2308m7.a(this.a.a.c.a);
        Nc.d().a(this.a.a.c);
        return Unit.INSTANCE;
    }
}
