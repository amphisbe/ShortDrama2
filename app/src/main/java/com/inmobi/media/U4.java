package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class U4 extends Lambda implements Function1 {
    public final /* synthetic */ EnumC2359pa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U4(EnumC2359pa enumC2359pa) {
        super(1);
        this.a = enumC2359pa;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GestureDetectorOnGestureListenerC2185ec it = (GestureDetectorOnGestureListenerC2185ec) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EnumC2359pa orientation = this.a;
        it.getClass();
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        InterfaceC2513z5 interfaceC2513z5 = it.i;
        if (interfaceC2513z5 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "handle orientationChange " + it + ' ' + orientation);
        }
        int iA = AbstractC2375qa.a(orientation);
        InterfaceC2513z5 interfaceC2513z52 = it.i;
        if (interfaceC2513z52 != null) {
            String TAG2 = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "fireOrientationChange " + it + ' ' + iA);
        }
        it.c("window.imraid.broadcastEvent('orientationChange','" + iA + "');");
        return Unit.INSTANCE;
    }
}
