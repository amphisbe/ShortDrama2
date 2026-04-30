package com.inmobi.media;

import com.google.android.gms.appset.AppSetIdInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2190f1 extends Lambda implements Function1 {
    public static final C2190f1 a = new C2190f1();

    public C2190f1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC2206g1.a = (AppSetIdInfo) obj;
        return Unit.INSTANCE;
    }
}
