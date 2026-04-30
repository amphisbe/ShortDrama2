package com.smartdigimkt.z3;

import com.smartdigimkt.z3.e;
import com.smartdigimkt.z3.f;
import java.lang.Exception;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class g<I extends e, O extends f, E extends Exception> implements c<I, O, E> {
    private final Thread a;
    private final Object b = new Object();
    private final ArrayDeque<I> c = new ArrayDeque<>();
    private final ArrayDeque<O> d = new ArrayDeque<>();
    private final I[] e;
    private final O[] f;
    private int g;
    private int h;
    private I i;
    private E j;
    private boolean k;
    private boolean l;
    private int m;

    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            g.this.l();
        }
    }

    public abstract E a(I i, O o, boolean z);

    public abstract E a(Throwable th);

    public abstract I e();

    public abstract O f();

    private void b(I i) {
        i.a();
        I[] iArr = this.e;
        int i2 = this.g;
        this.g = i2 + 1;
        iArr[i2] = i;
    }

    private boolean d() {
        return !this.c.isEmpty() && this.h > 0;
    }

    private boolean g() throws InterruptedException {
        synchronized (this.b) {
            while (!this.l && !d()) {
                try {
                    this.b.wait();
                } finally {
                }
            }
            if (this.l) {
                return false;
            }
            I iRemoveFirst = this.c.removeFirst();
            O[] oArr = this.f;
            int i = this.h - 1;
            this.h = i;
            O o = oArr[i];
            boolean z = this.k;
            this.k = false;
            if (iRemoveFirst.c()) {
                o.a(4);
            } else {
                if (iRemoveFirst.b()) {
                    o.a(Integer.MIN_VALUE);
                }
                try {
                    this.j = (E) a(iRemoveFirst, o, z);
                } catch (OutOfMemoryError e) {
                    this.j = (E) a((Throwable) e);
                } catch (RuntimeException e2) {
                    this.j = (E) a((Throwable) e2);
                }
                if (this.j != null) {
                    synchronized (this.b) {
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k) {
                        b(o);
                    } else if (o.b()) {
                        this.m++;
                        b(o);
                    } else {
                        o.c = this.m;
                        this.m = 0;
                        this.d.addLast(o);
                    }
                    b(iRemoveFirst);
                } finally {
                }
            }
            return true;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Exception */
    private void k() throws Exception {
        E e = this.j;
        if (e != null) {
            throw e;
        }
    }

    @Override // com.smartdigimkt.z3.c
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                this.m = 0;
                I i = this.i;
                if (i != null) {
                    b(i);
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    b(this.c.removeFirst());
                }
                while (!this.d.isEmpty()) {
                    b(this.d.removeFirst());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.smartdigimkt.z3.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final I c() throws Exception {
        I i;
        synchronized (this.b) {
            k();
            com.smartdigimkt.p4.a.b(this.i == null);
            int i2 = this.g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.e;
                int i3 = i2 - 1;
                this.g = i3;
                i = iArr[i3];
            }
            this.i = i;
        }
        return i;
    }

    @Override // com.smartdigimkt.z3.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final O b() throws Exception {
        synchronized (this.b) {
            try {
                k();
                if (this.d.isEmpty()) {
                    return null;
                }
                return this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.smartdigimkt.z3.c
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public g(I[] iArr, O[] oArr) {
        this.e = iArr;
        this.g = iArr.length;
        for (int i = 0; i < this.g; i++) {
            ((I[]) this.e)[i] = e();
        }
        this.f = oArr;
        this.h = oArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            ((O[]) this.f)[i2] = f();
        }
        a aVar = new a();
        this.a = aVar;
        aVar.start();
    }

    private void j() {
        if (d()) {
            this.b.notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (g());
    }

    public final void a(int i) {
        com.smartdigimkt.p4.a.b(this.g == this.e.length);
        for (I i2 : this.e) {
            i2.f(i);
        }
    }

    private void b(O o) {
        o.a();
        O[] oArr = this.f;
        int i = this.h;
        this.h = i + 1;
        oArr[i] = o;
    }

    @Override // com.smartdigimkt.z3.c
    public final void a(I i) throws Exception {
        synchronized (this.b) {
            k();
            com.smartdigimkt.p4.a.a(i == this.i);
            this.c.addLast(i);
            j();
            this.i = null;
        }
    }

    public void a(O o) {
        synchronized (this.b) {
            b(o);
            j();
        }
    }
}
