package com.inmobi.media;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class V3 {
    public final int a;
    public final int b;
    public final float c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V3)) {
            return false;
        }
        V3 v3 = (V3) obj;
        return this.a == v3.a && this.b == v3.b && Float.compare(this.c, v3.c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.c) + ((this.b + (this.a * 31)) * 31);
    }

    public final String toString() {
        return "DisplayProperties(width=" + this.a + ", height=" + this.b + ", density=" + this.c + ')';
    }

    public V3(int i, float f, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }
}
