package com.bytedance.adsdk.pFY;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Db<T> {
    public static Executor gb = Executors.newCachedThreadPool();
    private final Set<Is<Throwable>> ax;
    private final Handler gq;
    private volatile Rct<T> jK;
    private final Set<Is<T>> pFY;

    public class gb extends FutureTask<Rct<T>> {
        public gb(Callable<Rct<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (!isCancelled()) {
                try {
                    Db.this.gb((Rct) get());
                } catch (InterruptedException | ExecutionException e) {
                    Db.this.gb(new Rct(e));
                }
            }
        }
    }

    public Db(Callable<Rct<T>> callable) {
        this(callable, false);
    }

    public synchronized Db<T> ax(Is<Throwable> is) {
        try {
            Rct<T> rct = this.jK;
            if (rct != null && rct.pFY() != null) {
                is.gb(rct.pFY());
            }
            this.ax.add(is);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized Db<T> gq(Is<Throwable> is) {
        this.ax.remove(is);
        return this;
    }

    public synchronized Db<T> pFY(Is<T> is) {
        this.pFY.remove(is);
        return this;
    }

    public Db(Callable<Rct<T>> callable, boolean z) {
        this.pFY = new LinkedHashSet(1);
        this.ax = new LinkedHashSet(1);
        this.gq = new Handler(Looper.getMainLooper());
        this.jK = null;
        if (!z) {
            gb.execute(new gb(callable));
            return;
        }
        try {
            gb((Rct) callable.call());
        } catch (Throwable th) {
            gb((Rct) new Rct<>(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Rct<T> rct) {
        if (this.jK == null) {
            this.jK = rct;
            gb();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized Db<T> gb(Is<T> is) {
        try {
            Rct<T> rct = this.jK;
            if (rct != null && rct.gb() != null) {
                is.gb(rct.gb());
            }
            this.pFY.add(is);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    private void gb() {
        this.gq.post(new Runnable() { // from class: com.bytedance.adsdk.pFY.Db.1
            @Override // java.lang.Runnable
            public void run() {
                Rct rct = Db.this.jK;
                if (rct == null) {
                    return;
                }
                if (rct.gb() != null) {
                    Db.this.gb(rct.gb());
                } else {
                    Db.this.gb(rct.pFY());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void gb(T t) {
        Iterator it = new ArrayList(this.pFY).iterator();
        while (it.hasNext()) {
            ((Is) it.next()).gb(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void gb(Throwable th) {
        ArrayList arrayList = new ArrayList(this.ax);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Is) it.next()).gb(th);
        }
    }
}
