package com.smartdigimkt.o;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class d {
    protected static final int c = 1;
    protected static final int d = 2;
    protected static final int e = 4;
    protected static final int f = 8;
    protected static final int g = 16;
    protected static final int h = 32;
    private int a = 1;
    protected e b;

    public int a() {
        return this.a;
    }

    public void a(int i) {
        this.a = i;
    }

    public boolean b() {
        return this.a == 32;
    }

    public boolean c() {
        return this.a == 4;
    }

    public boolean d() {
        return this.a == 2;
    }

    public boolean e() {
        int i = this.a;
        return i == 8 || i == 16;
    }

    public void f() {
        this.a = 8;
    }

    public void a(e eVar) {
        this.b = eVar;
    }
}
