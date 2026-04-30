package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Xc extends Lambda implements Function0 {
    public static final Xc a = new Xc();

    public Xc() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Zc.a.getClass();
        C6 c6 = Zc.j;
        int i = 0;
        if (c6 != null) {
            Intrinsics.checkNotNullParameter(com.safedk.android.analytics.brandsafety.m.R, "key");
            i = c6.a.getInt(com.safedk.android.analytics.brandsafety.m.R, 0);
        }
        return Integer.valueOf(i);
    }
}
