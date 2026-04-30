package com.thinkup.core.common.no.m.o;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class m implements Runnable {
    protected final String n;

    public abstract void n();

    public m(String str, Object... objArr) {
        this.n = n.o(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.n);
        try {
            n();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
