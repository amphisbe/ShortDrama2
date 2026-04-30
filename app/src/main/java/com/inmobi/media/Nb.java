package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Nb extends Lambda implements Function1 {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nb(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        super(1);
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        InterfaceC2513z5 interfaceC2513z5 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z5 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onRenderProcessGone");
        }
        gestureDetectorOnGestureListenerC2185ec.getListener().a(gestureDetectorOnGestureListenerC2185ec, zBooleanValue);
        return Unit.INSTANCE;
    }
}
