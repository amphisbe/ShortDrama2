package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class X3 extends Lambda implements Function1 {
    public final /* synthetic */ Y3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X3(Y3 y3) {
        super(1);
        this.a = y3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jsonObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        InterfaceC2126b4 interfaceC2126b4 = this.a.d;
        if (interfaceC2126b4 != null) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            InterfaceC2475x interfaceC2475x = ((C2242i5) interfaceC2126b4).a.b;
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec ? (GestureDetectorOnGestureListenerC2185ec) interfaceC2475x : null;
            if (gestureDetectorOnGestureListenerC2185ec != null) {
                gestureDetectorOnGestureListenerC2185ec.a(jsonObject);
            }
        }
        return Unit.INSTANCE;
    }
}
