package com.inmobi.media;

import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2432u4 extends Lambda implements Function0 {
    public static final C2432u4 a = new C2432u4();

    public C2432u4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Lazy lazy = AbstractC2448v4.a;
        Intrinsics.checkNotNullExpressionValue("v4", "access$getTAG$p(...)");
        return Executors.newSingleThreadScheduledExecutor(new K5("v4"));
    }
}
