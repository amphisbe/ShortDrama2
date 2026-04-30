package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.l6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2291l6 extends Lambda implements Function1 {
    public final /* synthetic */ C2307m6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2291l6(C2307m6 c2307m6) {
        super(1);
        this.a = c2307m6;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EnumC2337o4 it = (EnumC2337o4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, AbstractC2119ae.a(it));
        return Unit.INSTANCE;
    }
}
