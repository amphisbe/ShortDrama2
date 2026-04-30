package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2348p extends Lambda implements Function0 {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2348p(Context context) {
        super(0);
        this.a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C2316n c2316n = C2395s.c;
        if (c2316n != null) {
            C2.a(new C2332o(this.a, c2316n));
            C2395s.c = null;
        }
        ScheduledFuture scheduledFuture = C2395s.f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        C2364q c2364q = C2395s.h;
        if (c2364q != null) {
            Uc.f().a(c2364q);
        }
        C2395s.h = null;
        C2395s.f = null;
        return Unit.INSTANCE;
    }
}
