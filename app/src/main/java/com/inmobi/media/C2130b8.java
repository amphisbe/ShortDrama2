package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.b8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2130b8 extends Lambda implements Function1 {
    public final /* synthetic */ C2147c8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2130b8(C2147c8 c2147c8) {
        super(1);
        this.a = c2147c8;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EnumC2337o4 it = (EnumC2337o4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, AbstractC2119ae.a(it));
        return Unit.INSTANCE;
    }
}
