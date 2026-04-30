package com.inmobi.media;

import androidx.collection.IL1Iii;

/* JADX INFO: renamed from: com.inmobi.media.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2235he {
    public final long a;
    public final long b;
    public final long c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2235he)) {
            return false;
        }
        C2235he c2235he = (C2235he) obj;
        return this.a == c2235he.a && this.b == c2235he.b && this.c == c2235he.c;
    }

    public final int hashCode() {
        return IL1Iii.IL1Iii(this.c) + ((IL1Iii.IL1Iii(this.b) + (IL1Iii.IL1Iii(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "TimeoutConfig(connectTimeoutInSec=" + this.a + ", readTimeoutInSec=" + this.b + ", callTimeoutInSec=" + this.c + ')';
    }

    public C2235he(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }
}
