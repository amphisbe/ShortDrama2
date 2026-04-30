package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2462w2 implements InterfaceC2414t2 {
    @Override // com.inmobi.media.InterfaceC2414t2
    public final void a(C2287l2 click) {
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullExpressionValue(C2478x2.f(), "access$getTAG$p(...)");
        String str = click.b;
        C2478x2.b(C2478x2.a, click);
        C2303m2 c2303m2B = Nc.b();
        c2303m2B.getClass();
        Intrinsics.checkNotNullParameter(click, "click");
        c2303m2B.a("id = ?", new String[]{String.valueOf(click.a)});
    }

    @Override // com.inmobi.media.InterfaceC2414t2
    public final void a(C2287l2 click, EnumC2337o4 errorCode) {
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullExpressionValue(C2478x2.f(), "access$getTAG$p(...)");
        String str = click.b;
        if (click.f == 0) {
            C2478x2.a.a(click, errorCode.name());
        }
        C2478x2 c2478x2 = C2478x2.a;
        C2478x2.c(c2478x2, click);
        c2478x2.h();
    }
}
