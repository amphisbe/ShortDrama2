package com.inmobi.media;

import androidx.webkit.Profile;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Vb implements InterfaceC2459w {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    @Override // com.inmobi.media.InterfaceC2459w
    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).a(str, "onAdScreenDisplayFailed");
        }
        this.a.getListener().c();
    }

    public Vb(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    @Override // com.inmobi.media.InterfaceC2459w
    public final void b(Object obj) {
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).a(str, "onAdScreenDismissed");
        }
        if (Intrinsics.areEqual(Profile.DEFAULT_PROFILE_NAME, this.a.getViewState())) {
            this.a.setAndUpdateViewState("Hidden");
        }
        this.a.z();
    }

    @Override // com.inmobi.media.InterfaceC2459w
    public final void a(Object obj) {
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).a(str, "onAdScreenDisplayed");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec.b == 0) {
            gestureDetectorOnGestureListenerC2185ec.M = false;
        }
        gestureDetectorOnGestureListenerC2185ec.getListener().e(this.a);
    }
}
