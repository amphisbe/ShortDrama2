package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2117ac extends Lambda implements Function0 {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2117ac(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        super(0);
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new C2170de(this.a.getAdConfig().getRendering().getScrollThrottleInterval());
    }
}
