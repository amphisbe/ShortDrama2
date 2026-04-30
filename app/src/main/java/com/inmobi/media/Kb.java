package com.inmobi.media;

import com.inmobi.ads.rendering.InMobiAdActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Kb extends Lambda implements Function0 {
    public static final Kb a = new Kb();

    public Kb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = InMobiAdActivity.l;
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            gestureDetectorOnGestureListenerC2185ec.p();
        }
        return Unit.INSTANCE;
    }
}
