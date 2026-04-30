package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class jf extends Lambda implements Function0 {
    public final /* synthetic */ lf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(lf lfVar) {
        super(0);
        this.a = lfVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        lf lfVar = this.a;
        return new gf(lfVar, lfVar.i);
    }
}
