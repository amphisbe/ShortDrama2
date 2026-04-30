package com.inmobi.media;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2332o extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ C2316n b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2332o(Context context, C2316n c2316n) {
        super(0);
        this.a = context;
        this.b = c2316n;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.unregisterReceiver(this.b);
        return Unit.INSTANCE;
    }
}
