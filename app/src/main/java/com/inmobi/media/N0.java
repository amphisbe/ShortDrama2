package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class N0 extends Lambda implements Function1 {
    public final /* synthetic */ S0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(S0 s0) {
        super(1);
        this.a = s0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EnumC2337o4 it = (EnumC2337o4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            String strE = S0.e();
            Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
            ((A5) interfaceC2513z5).b(strE, "load with retry failed - max retry reached - No network");
        }
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, AbstractC2119ae.a(it));
        return Unit.INSTANCE;
    }
}
