package com.inmobi.media;

import java.util.BitSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class E4 {
    public final C2107a2 a;

    public E4(String b64feature) {
        Intrinsics.checkNotNullParameter(b64feature, "b64feature");
        C2107a2 c2107a2 = new C2107a2();
        this.a = c2107a2;
        c2107a2.a(b64feature);
    }

    public final boolean a(boolean z) {
        BitSet bitSet = this.a.a;
        return bitSet != null ? bitSet.get(0) : z;
    }
}
