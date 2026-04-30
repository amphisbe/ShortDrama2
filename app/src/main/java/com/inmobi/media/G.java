package com.inmobi.media;

import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class G extends Lambda implements Function0 {
    public final /* synthetic */ I a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(I i) {
        super(0);
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScheduledFuture scheduledFuture = this.a.k;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        Df df = this.a.l;
        if (df != null) {
            df.a();
        }
        I i = this.a;
        i.l = null;
        i.k = null;
        i.a(new A4(0.0f, null, null));
        return Unit.INSTANCE;
    }
}
