package com.inmobi.media;

import android.view.ViewParent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2177e4 extends Lambda implements Function0 {
    public final /* synthetic */ C2225h4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2177e4(C2225h4 c2225h4) {
        super(0);
        this.a = c2225h4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InterfaceC2126b4 interfaceC2126b4;
        ViewParent parent = this.a.getParent();
        Y3 y3 = parent instanceof Y3 ? (Y3) parent : null;
        if (y3 != null && (interfaceC2126b4 = y3.d) != null) {
            InterfaceC2475x interfaceC2475x = ((C2242i5) interfaceC2126b4).a.b;
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec ? (GestureDetectorOnGestureListenerC2185ec) interfaceC2475x : null;
            if (gestureDetectorOnGestureListenerC2185ec != null) {
                gestureDetectorOnGestureListenerC2185ec.p();
            }
        }
        return Unit.INSTANCE;
    }
}
