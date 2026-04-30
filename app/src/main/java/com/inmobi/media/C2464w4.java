package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.w4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2464w4 extends Lambda implements Function0 {
    public static final C2464w4 a = new C2464w4();

    public C2464w4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = AbstractC2512z4.a;
        return new ScheduledThreadPoolExecutor(5, new K5("ExecutorProvider.high"));
    }
}
