package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2381r1 extends Lambda implements Function1 {
    public static final C2381r1 a = new C2381r1();

    public C2381r1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2158d2 event = (C2158d2) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.a;
        if (i == 1 || i == 2) {
            C2413t1 c2413t1 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            C2413t1.m.set(false);
        } else if (i != 10) {
            C2413t1 c2413t12 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
        } else if (Intrinsics.areEqual("available", event.b)) {
            C2413t1 c2413t13 = C2413t1.a;
            if (!C2413t1.j.get()) {
                c2413t13.c();
            }
        } else {
            C2413t1.d();
        }
        return Unit.INSTANCE;
    }
}
