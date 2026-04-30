package com.inmobi.media;

import androidx.collection.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class I3 {
    public final long a;
    public final long b;
    public final long c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I3)) {
            return false;
        }
        I3 i3 = (I3) obj;
        return this.a == i3.a && this.b == i3.b && this.c == i3.c;
    }

    public final int hashCode() {
        return IL1Iii.IL1Iii(this.c) + ((IL1Iii.IL1Iii(this.b) + (IL1Iii.IL1Iii(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "DeviceMemoryInfo(maxHeapSize=" + this.a + ", freeHeapSize=" + this.b + ", currentHeapSize=" + this.c + ')';
    }

    public I3(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }
}
