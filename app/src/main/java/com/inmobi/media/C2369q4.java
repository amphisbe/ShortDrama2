package com.inmobi.media;

import androidx.collection.IL1Iii;

/* JADX INFO: renamed from: com.inmobi.media.q4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2369q4 {
    public final int a;
    public final long b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final long i;
    public final long j;
    public String k;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2369q4)) {
            return false;
        }
        C2369q4 c2369q4 = (C2369q4) obj;
        return this.a == c2369q4.a && this.b == c2369q4.b && this.c == c2369q4.c && this.d == c2369q4.d && this.e == c2369q4.e && this.f == c2369q4.f && this.g == c2369q4.g && this.h == c2369q4.h && this.i == c2369q4.i && this.j == c2369q4.j;
    }

    public final int hashCode() {
        return IL1Iii.IL1Iii(this.j) + ((IL1Iii.IL1Iii(this.i) + ((this.h + ((this.g + ((this.f + ((this.e + ((IL1Iii.IL1Iii(this.d) + ((IL1Iii.IL1Iii(this.c) + ((IL1Iii.IL1Iii(this.b) + (this.a * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EventConfig(maxRetryCount=" + this.a + ", timeToLiveInSec=" + this.b + ", processingInterval=" + this.c + ", ingestionLatencyInSec=" + this.d + ", minBatchSizeWifi=" + this.e + ", maxBatchSizeWifi=" + this.f + ", minBatchSizeMobile=" + this.g + ", maxBatchSizeMobile=" + this.h + ", retryIntervalWifi=" + this.i + ", retryIntervalMobile=" + this.j + ')';
    }

    public C2369q4(int i, long j, long j2, long j3, int i2, int i3, int i4, int i5, long j4, long j5) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = j4;
        this.j = j5;
    }
}
