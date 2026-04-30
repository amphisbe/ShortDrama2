package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class A4 {
    public final float a;
    public final B4 b;
    public final ArrayList c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A4)) {
            return false;
        }
        A4 a4 = (A4) obj;
        return Float.compare(this.a, a4.a) == 0 && Intrinsics.areEqual(this.b, a4.b) && Intrinsics.areEqual(this.c, a4.c);
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.a) * 31;
        B4 b4 = this.b;
        int iHashCode = (iFloatToIntBits + (b4 == null ? 0 : b4.hashCode())) * 31;
        ArrayList arrayList = this.c;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "ExposureMetrics(exposedPercentage=" + this.a + ", visibleRectangle=" + this.b + ", occlusionRectangles=" + this.c + ')';
    }

    public A4(float f, B4 b4, ArrayList arrayList) {
        this.a = f;
        this.b = b4;
        this.c = arrayList;
    }
}
