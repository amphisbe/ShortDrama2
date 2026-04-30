package com.smartdigimkt.a6;

import android.view.View;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c {
    public static final int m = -999;
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    int g;
    int h;
    private long i;
    private long j;
    public com.smartdigimkt.v3.a k;
    private com.smartdigimkt.w6.f l;

    public static int b(int i, int i2) {
        if (i == 4) {
            return 2;
        }
        switch (i) {
            case 11:
                return (i2 == 15 || i2 == 16 || i2 == 21 || i2 == 48 || i2 == 45 || i2 == 46) ? 1 : 0;
            case 12:
            case 13:
                return 1;
            default:
                return 0;
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.e = i3;
        this.f = i4;
        this.i = System.currentTimeMillis();
        if (this.c == 0 && this.d == 0 && this.g == 0 && this.h == 0 && this.j == 0) {
            this.c = i;
            this.d = i2;
            this.g = i3;
            this.h = i4;
            this.j = System.currentTimeMillis() + ((long) (new Random().nextInt(10) + 5));
        }
    }

    public void b(int i, int i2, int i3, int i4) {
        this.c = i;
        this.d = i2;
        this.g = i3;
        this.h = i4;
        this.j = System.currentTimeMillis();
    }

    public c(com.smartdigimkt.w6.f fVar) {
        this.l = fVar;
    }

    public void c(View view) {
        b(view);
    }

    private void b(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0) {
            width = com.smartdigimkt.n8.c.j(com.smartdigimkt.m6.b.p().k());
            i2 = 0;
        }
        if (height == 0) {
            height = com.smartdigimkt.n8.c.i(com.smartdigimkt.m6.b.p().k());
        } else {
            i = i3;
        }
        int iB = b(width);
        int iB2 = b(height);
        int i4 = i2 + iB;
        int i5 = i + iB2;
        int iRandom = ((int) (Math.random() * 15.0d)) + i4;
        int iRandom2 = ((int) (Math.random() * 15.0d)) + i5;
        a(i4, i5, iB, iB2);
        b(iRandom, iRandom2, iRandom - i2, iRandom2 - i);
    }

    public com.smartdigimkt.v3.a a(int i) {
        return a(0, i);
    }

    public com.smartdigimkt.v3.a a(int i, int i2) {
        com.smartdigimkt.v3.a aVar = new com.smartdigimkt.v3.a();
        aVar.a = this.a;
        aVar.b = this.b;
        aVar.c = this.c;
        aVar.d = this.d;
        aVar.e = this.e;
        aVar.f = this.f;
        aVar.g = this.g;
        aVar.h = this.h;
        aVar.k = this.i;
        aVar.l = this.j;
        aVar.n = i;
        aVar.o = i2;
        if (i == 2) {
            aVar.m = com.smartdigimkt.t4.a.a().b();
        }
        aVar.p = this.k;
        return aVar;
    }

    private int b(int i) {
        Random random = new Random();
        if (i <= 0) {
            return 0;
        }
        double d = i;
        int i2 = (int) (0.1d * d);
        return random.nextInt((((int) (d * 0.9d)) - i2) + 1) + i2;
    }

    public com.smartdigimkt.v3.a a(View view, int i, int i2) {
        com.smartdigimkt.w6.f fVar;
        int iB = b(i, i2);
        if (i == 4 && (fVar = this.l) != null && fVar.e0() == 1) {
            this.k = a(view);
        }
        if (i == 5 || i == 6 || i == 7) {
            b(view);
            iB = 0;
        }
        return a(iB, i2);
    }

    private com.smartdigimkt.v3.a a(View view) {
        c cVar = new c(this.l);
        cVar.b(view);
        return cVar.a(0, 13);
    }
}
