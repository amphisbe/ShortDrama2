package com.inmobi.media;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L6 extends Lambda implements Function2 {
    public final /* synthetic */ M6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L6(M6 m6) {
        super(2);
        this.a = m6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String trackerName = (String) obj;
        Map macros = (Map) obj2;
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
        Ub ub = this.a.d;
        if (ub != null) {
            Intrinsics.checkNotNullParameter(trackerName, "trackerName");
            Intrinsics.checkNotNullParameter(macros, "macros");
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = ub.a;
            if (!gestureDetectorOnGestureListenerC2185ec.e) {
                gestureDetectorOnGestureListenerC2185ec.a(trackerName, macros);
            }
        }
        return Unit.INSTANCE;
    }
}
