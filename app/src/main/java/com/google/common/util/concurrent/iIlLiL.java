package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class iIlLiL extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final Runnable f7179ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final Runnable f7180;

    public static final class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public static final class ILil extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final iIlLiL f7181ill;

        @Override // java.lang.Runnable
        public void run() {
        }

        public ILil(iIlLiL iillil) {
            this.f7181ill = iillil;
        }

        public String toString() {
            return this.f7181ill.toString();
        }

        public final void ILil(Thread thread) {
            super.setExclusiveOwnerThread(thread);
        }
    }

    public abstract void IL1Iii(Throwable th);

    public abstract void ILil(Object obj);

    public abstract Object Ilil();

    /* JADX INFO: renamed from: I丨L */
    public abstract boolean mo6405IL();

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract String mo6406lLi1LL();

    static {
        f7179ill = new I1I();
        f7180 = new I1I();
    }

    public final void I1I() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            ILil iLil = new ILil();
            iLil.ILil(Thread.currentThread());
            if (compareAndSet(runnable, iLil)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(f7179ill)) == f7180) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m6414iILLL1(Thread thread) {
        Runnable runnable = (Runnable) get();
        ILil iLil = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof ILil;
            if (!z2 && runnable != f7180) {
                break;
            }
            if (z2) {
                iLil = (ILil) runnable;
            }
            i++;
            if (i > 1000) {
                Runnable runnable2 = f7180;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(iLil);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objIlil = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo6405IL = mo6405IL();
            if (!zMo6405IL) {
                try {
                    objIlil = Ilil();
                } catch (Throwable th) {
                    try {
                        AbstractC2055lIII.IL1Iii(th);
                        if (!compareAndSet(threadCurrentThread, f7179ill)) {
                            m6414iILLL1(threadCurrentThread);
                        }
                        if (!zMo6405IL) {
                            IL1Iii(th);
                            return;
                        }
                        return;
                    } finally {
                        if (!compareAndSet(threadCurrentThread, f7179ill)) {
                            m6414iILLL1(threadCurrentThread);
                        }
                        if (!zMo6405IL) {
                            ILil(C1.IL1Iii(null));
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f7179ill) {
            str = "running=[DONE]";
        } else if (runnable instanceof ILil) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + mo6406lLi1LL();
    }
}
