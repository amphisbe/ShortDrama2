package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2445v1 extends Lambda implements Function1 {
    public final /* synthetic */ C2461w1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2445v1(C2461w1 c2461w1) {
        super(1);
        this.a = c2461w1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P9 response = (P9) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.b()) {
            InterfaceC2513z5 interfaceC2513z5 = this.a.a.a.c;
            if (interfaceC2513z5 != null) {
                String str = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).b(str, "asyncPing Failed");
            }
        } else {
            InterfaceC2513z5 interfaceC2513z52 = this.a.a.a.c;
            if (interfaceC2513z52 != null) {
                String str2 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).a(str2, "asyncPing Successful");
            }
        }
        return Unit.INSTANCE;
    }
}
