package com.inmobi.media;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.e7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2180e7 extends Lambda implements Function1 {
    public final /* synthetic */ C2196f7 a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2180e7(C2196f7 c2196f7, Context context) {
        super(1);
        this.a = c2196f7;
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Y6 it = (Y6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2196f7 c2196f7 = this.a;
        c2196f7.a(this.b, c2196f7.a, it);
        return Unit.INSTANCE;
    }
}
