package com.inmobi.media;

import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Re extends Lambda implements Function0 {
    public static final Re a = new Re();

    public Re() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Se se = Se.a;
        Intrinsics.checkNotNullExpressionValue("Se", "access$getTAG$p(...)");
        return Executors.newCachedThreadPool(new K5("Se"));
    }
}
