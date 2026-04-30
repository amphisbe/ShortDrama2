package com.inmobi.media;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class G7 extends Lambda implements Function1 {
    public final /* synthetic */ int[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G7(int[] iArr) {
        super(1);
        this.a = iArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2158d2 event = (C2158d2) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        return Boolean.valueOf(ArraysKt.contains(this.a, event.a));
    }
}
