package com.smartdigimkt.h0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b implements m {
    private int a;
    private int b;
    private final int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    public b() {
        this(30000, 0);
    }

    @Override // com.smartdigimkt.h0.m
    public boolean a(com.smartdigimkt.i0.a aVar) {
        int i = this.b + 1;
        this.b = i;
        return i <= this.c;
    }

    public b(int i, int i2) {
        this.d = 2;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.a = i <= 0 ? 30000 : i;
        this.c = i2;
    }

    @Override // com.smartdigimkt.h0.m
    public int b() {
        return this.h;
    }

    @Override // com.smartdigimkt.h0.m
    public int c() {
        return this.f;
    }

    @Override // com.smartdigimkt.h0.m
    public int d() {
        return this.d;
    }

    @Override // com.smartdigimkt.h0.m
    public int e() {
        return this.g;
    }

    @Override // com.smartdigimkt.h0.m
    public int f() {
        return this.c;
    }

    @Override // com.smartdigimkt.h0.m
    public int g() {
        return this.a;
    }

    @Override // com.smartdigimkt.h0.m
    public int h() {
        return this.b;
    }

    @Override // com.smartdigimkt.h0.m
    public int a() {
        return this.e;
    }

    public b(int i, int i2, int i3, int i4, int i5, int i6) {
        this.d = 2;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.e = Math.max(i, 0);
        this.f = Math.max(i2, 0);
        this.g = Math.max(i3, 0);
        this.h = Math.max(i4, 0);
        this.c = Math.max(i5, 0);
        this.d = i6;
    }

    public b(int i, int i2, int i3, int i4, int i5) {
        this.d = 2;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.e = Math.max(i, 0);
        this.f = Math.max(i2, 0);
        this.g = Math.max(i3, 0);
        this.h = Math.max(i4, 0);
        this.c = Math.max(i5, 0);
    }
}
