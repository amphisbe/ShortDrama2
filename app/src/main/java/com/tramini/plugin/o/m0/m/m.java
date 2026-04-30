package com.tramini.plugin.o.m0.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class m implements Runnable {
    private int o = 0;
    protected n o0;

    public abstract void o();

    public final void o(int i) {
        this.o = i;
    }

    private int m() {
        return this.o;
    }

    @Override // java.lang.Runnable
    public void run() {
        o();
    }
}
