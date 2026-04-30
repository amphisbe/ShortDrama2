package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.u6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2434u6 extends Lambda implements Function1 {
    public final /* synthetic */ C2450v6 a;
    public final /* synthetic */ C2390ra b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2434u6(C2450v6 c2450v6, C2390ra c2390ra) {
        super(1);
        this.a = c2450v6;
        this.b = c2390ra;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GestureDetectorOnGestureListenerC2185ec it = (GestureDetectorOnGestureListenerC2185ec) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.K0) {
            InterfaceC2513z5 interfaceC2513z5 = this.a.c;
            if (interfaceC2513z5 != null) {
                String str = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).b(str, "setOrientationProperties called on unloaded ad");
            }
        } else {
            it.a(this.b);
        }
        return Unit.INSTANCE;
    }
}
