package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2134bc extends Lambda implements Function0 {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2134bc(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        super(0);
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new C2135bd(this.a.getWebViewFactory(), this.a.i);
    }
}
