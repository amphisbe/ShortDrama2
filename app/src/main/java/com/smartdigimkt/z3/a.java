package com.smartdigimkt.z3;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class a {
    private int a;

    public void a() {
        this.a = 0;
    }

    public final boolean b() {
        return c(Integer.MIN_VALUE);
    }

    public final boolean c() {
        return c(4);
    }

    public final boolean d() {
        return c(1);
    }

    public final void a(int i) {
        this.a = i | this.a;
    }

    public final void b(int i) {
        this.a = (~i) & this.a;
    }

    public final boolean c(int i) {
        return (this.a & i) == i;
    }

    public final void d(int i) {
        this.a = i;
    }
}
