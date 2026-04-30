package com.inmobi.media;

import android.os.Bundle;
import androidx.browser.customtabs.EngagementSignalsCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2255j2 implements EngagementSignalsCallback {
    public final /* synthetic */ C2271k2 a;

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onGreatestScrollPercentageIncreased(int i, Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    public C2255j2(C2271k2 c2271k2) {
        this.a = c2271k2;
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onSessionEnded(boolean z, Bundle extras) {
        InterfaceC2175e2 interfaceC2175e2;
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (z && (interfaceC2175e2 = (InterfaceC2175e2) this.a.i.get()) != null) {
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            interfaceC2175e2.a(Gb.a("IN_NATIVE_BROWSER", "onInteraction"));
        }
        InterfaceC2175e2 interfaceC2175e22 = (InterfaceC2175e2) this.a.i.get();
        if (interfaceC2175e22 != null) {
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            interfaceC2175e22.a(Gb.a("IN_NATIVE_BROWSER", "onClose"));
        }
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onVerticalScrollEvent(boolean z, Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        C2271k2 c2271k2 = this.a;
        if (c2271k2.h) {
            return;
        }
        c2271k2.h = true;
        InterfaceC2175e2 interfaceC2175e2 = (InterfaceC2175e2) c2271k2.i.get();
        if (interfaceC2175e2 != null) {
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            interfaceC2175e2.a(Gb.a("IN_NATIVE_BROWSER", "onScroll"));
        }
    }
}
