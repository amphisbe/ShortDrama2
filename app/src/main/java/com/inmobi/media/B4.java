package com.inmobi.media;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class B4 {
    public final float a;
    public final float b;
    public final int c;
    public final int d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B4)) {
            return false;
        }
        B4 b4 = (B4) obj;
        return Float.compare(this.a, b4.a) == 0 && Float.compare(this.b, b4.b) == 0 && this.c == b4.c && this.d == b4.d;
    }

    public final int hashCode() {
        return this.d + ((this.c + ((Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExposureRectangle(x=" + this.a + ", y=" + this.b + ", width=" + this.c + ", height=" + this.d + ')';
    }

    public B4(float f, float f2, int i, int i2) {
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
    }
}
