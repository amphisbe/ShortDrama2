package com.smartdigimkt.l7;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class d implements Runnable {
    public static final int g0 = 1;
    public static final int h0 = 2;
    public static final int i0 = 3;
    protected e Y;
    protected boolean X = true;
    protected int Z = 1;
    private long e0 = 0;
    private String f0 = "sdm_default_thread";

    public void a(long j) {
        this.e0 = j;
    }

    public abstract void d();

    public void a(e eVar) {
        this.Y = eVar;
    }

    public long b() {
        return this.e0;
    }

    public String c() {
        return this.f0;
    }

    public void a(String str) {
        this.f0 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setName(this.f0);
        e eVar = this.Y;
        if (eVar != null) {
            eVar.b(this);
        }
        d();
        e eVar2 = this.Y;
        if (eVar2 != null) {
            eVar2.a(this);
        }
    }
}
