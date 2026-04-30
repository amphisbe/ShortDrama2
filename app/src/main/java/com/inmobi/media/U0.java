package com.inmobi.media;

import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class U0 {
    public final S0 a;
    public final Zd b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public final T0 j;

    public U0(S0 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.a = adUnit;
        this.b = new Zd();
        this.j = new T0(this);
    }

    public final String a() {
        C2492y0 c2492y0Y;
        LinkedList<C2220h> linkedListF;
        C2220h c2220h;
        String strW;
        S0 s0 = this.a;
        return (s0 == null || (c2492y0Y = s0.y()) == null || (linkedListF = c2492y0Y.f()) == null || (c2220h = (C2220h) CollectionsKt.firstOrNull((List) linkedListF)) == null || (strW = c2220h.w()) == null) ? "" : strW;
    }
}
