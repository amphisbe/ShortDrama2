package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2317n0 extends Lambda implements Function0 {
    public final /* synthetic */ C2333o0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2317n0(C2333o0 c2333o0) {
        super(0);
        this.a = c2333o0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.a.h == EnumC2171df.c);
    }
}
