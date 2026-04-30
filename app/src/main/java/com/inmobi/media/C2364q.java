package com.inmobi.media;

import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2364q extends Lambda implements Function1 {
    public final /* synthetic */ long a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2364q(long j) {
        super(1);
        this.a = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2158d2 it = (C2158d2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.a;
        if (i != 101) {
            if (i == 102) {
                ScheduledFuture scheduledFuture = C2395s.f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                C2395s.f = null;
            }
        } else if (C2395s.f == null && C2395s.d.get()) {
            C2395s.a(this.a);
        }
        return Unit.INSTANCE;
    }
}
