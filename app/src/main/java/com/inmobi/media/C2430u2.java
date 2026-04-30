package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2430u2 extends Lambda implements Function1 {
    public static final C2430u2 a = new C2430u2();

    public C2430u2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2158d2 event = (C2158d2) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.a;
        if (i == 1 || i == 2) {
            Intrinsics.checkNotNullExpressionValue(C2478x2.f(), "access$getTAG$p(...)");
            C2478x2.h.set(false);
        } else if (i != 10) {
            if (i != 11) {
                Intrinsics.checkNotNullExpressionValue(C2478x2.f(), "access$getTAG$p(...)");
            } else if (!Boolean.parseBoolean(event.b)) {
                C2478x2.a.h();
            }
        } else if (Intrinsics.areEqual("available", event.b)) {
            C2478x2.a.h();
        }
        return Unit.INSTANCE;
    }
}
