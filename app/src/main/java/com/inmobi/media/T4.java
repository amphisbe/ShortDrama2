package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class T4 extends Lambda implements Function1 {
    public static final T4 a = new T4();

    public T4() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GestureDetectorOnGestureListenerC2185ec it = (GestureDetectorOnGestureListenerC2185ec) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC2513z5 interfaceC2513z5 = it.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(it, str, "TAG", "fireBackButtonPressedEvent "));
        }
        String str2 = it.I;
        if (str2 != null) {
            it.a(str2, "broadcastEvent('backButtonPressed')");
        }
        return Unit.INSTANCE;
    }
}
