package com.smartdigimkt.c4;

import com.smartdigimkt.p4.s;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class l {
    public c a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public long[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public long[] k;
    public boolean[] l;
    public boolean m;
    public boolean[] n;
    public k o;
    public int p;
    public s q;
    public boolean r;
    public long s;

    public void a() {
        this.e = 0;
        this.s = 0L;
        this.m = false;
        this.r = false;
        this.o = null;
    }

    public void b(int i) {
        s sVar = this.q;
        if (sVar == null || sVar.d() < i) {
            this.q = new s(i);
        }
        this.p = i;
        this.m = true;
        this.r = true;
    }

    public void a(int i, int i2) {
        this.e = i;
        this.f = i2;
        int[] iArr = this.h;
        if (iArr == null || iArr.length < i) {
            this.g = new long[i];
            this.h = new int[i];
        }
        int[] iArr2 = this.i;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.i = new int[i3];
            this.j = new int[i3];
            this.k = new long[i3];
            this.l = new boolean[i3];
            this.n = new boolean[i3];
        }
    }

    public void a(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        fVar.c(this.q.a, 0, this.p);
        this.q.e(0);
        this.r = false;
    }

    public void a(s sVar) {
        sVar.a(this.q.a, 0, this.p);
        this.q.e(0);
        this.r = false;
    }

    public long a(int i) {
        return this.k[i] + ((long) this.j[i]);
    }
}
