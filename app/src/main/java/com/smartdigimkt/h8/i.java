package com.smartdigimkt.h8;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class i implements Executor {
    private Runnable a;
    private Runnable b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable) {
        try {
            runnable.run();
        } finally {
            a();
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        try {
            if (this.a == null) {
                this.a = b(runnable);
                h.a().execute(this.a);
            } else if (this.b == null) {
                this.b = b(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private Runnable b(final Runnable runnable) {
        return new Runnable() { // from class: com.smartdigimkt.h8.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                this.f14154ill.a(runnable);
            }
        };
    }

    private synchronized void a() {
        Runnable runnable = this.b;
        this.a = runnable;
        this.b = null;
        if (runnable != null) {
            h.a().execute(this.a);
        }
    }
}
