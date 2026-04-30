package com.inmobi.media;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Hb implements ef {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    public Hb(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    @Override // com.inmobi.media.ef
    public final void a(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof GestureDetectorOnGestureListenerC2185ec) {
            if (this.a.hasWindowFocus()) {
                this.a.c(z);
            } else {
                this.a.c(false);
            }
        }
    }
}
