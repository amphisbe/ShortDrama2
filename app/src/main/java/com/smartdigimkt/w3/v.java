package com.smartdigimkt.w3;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class v {
    public static final v e = new v(1.0f);
    public final float a;
    public final float b;
    public final boolean c;
    private final int d;

    public v(float f) {
        this(f, 1.0f, false);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v.class == obj.getClass()) {
            v vVar = (v) obj;
            if (this.a == vVar.a && this.b == vVar.b && this.c == vVar.c) {
                return true;
            }
        }
        return false;
    }

    public v(float f, float f2) {
        this(f, f2, false);
    }

    public long a(long j) {
        return j * ((long) this.d);
    }

    public int hashCode() {
        return ((((Float.floatToRawIntBits(this.a) + 527) * 31) + Float.floatToRawIntBits(this.b)) * 31) + (this.c ? 1 : 0);
    }

    public v(float f, float f2, boolean z) {
        com.smartdigimkt.p4.a.a(f > 0.0f);
        com.smartdigimkt.p4.a.a(f2 > 0.0f);
        this.a = f;
        this.b = f2;
        this.c = z;
        this.d = Math.round(f * 1000.0f);
    }
}
