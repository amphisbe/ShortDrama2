package com.smartdigimkt.p4;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class j {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;

    public j(byte[] bArr, int i) {
        r rVar = new r(bArr);
        rVar.b(i * 8);
        this.a = rVar.a(16);
        this.b = rVar.a(16);
        this.c = rVar.a(24);
        this.d = rVar.a(24);
        this.e = rVar.a(20);
        this.f = rVar.a(3) + 1;
        this.g = rVar.a(5) + 1;
        this.h = ((((long) rVar.a(4)) & 15) << 32) | (((long) rVar.a(32)) & 4294967295L);
    }

    public int a() {
        return this.g * this.e;
    }

    public long a(long j) {
        return f0.b((j * ((long) this.e)) / 1000000, 0L, this.h - 1);
    }

    public long b() {
        return (this.h * 1000000) / ((long) this.e);
    }

    public long c() {
        long j;
        long j2;
        int i = this.d;
        if (i > 0) {
            j = (((long) i) + ((long) this.c)) / 2;
            j2 = 1;
        } else {
            int i2 = this.a;
            j = ((((i2 != this.b || i2 <= 0) ? 4096L : i2) * ((long) this.f)) * ((long) this.g)) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    public int d() {
        return this.b * this.f * (this.g / 8);
    }

    public j(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = j;
    }
}
