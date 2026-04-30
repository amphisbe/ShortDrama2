package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class BackgroundPoster implements Runnable {
    private final PendingPostQueue a = new PendingPostQueue();
    private volatile boolean b;
    private final EventBus c;

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostA;
        while (true) {
            try {
                try {
                    pendingPostA = this.a.a(1000);
                } catch (InterruptedException unused) {
                    Thread.currentThread().getName();
                    this.b = false;
                    return;
                }
            } catch (Throwable th) {
                this.b = false;
                throw th;
            }
            if (pendingPostA == null) {
                synchronized (this) {
                    pendingPostA = this.a.a();
                    if (pendingPostA == null) {
                        this.b = false;
                        this.b = false;
                        return;
                    }
                    this.b = false;
                    throw th;
                }
            }
            this.c.a(pendingPostA);
        }
    }

    public BackgroundPoster(EventBus eventBus) {
        this.c = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostA = PendingPost.a(subscription, obj);
        synchronized (this) {
            try {
                this.a.a(pendingPostA);
                if (!this.b) {
                    this.b = true;
                    EventBus.n.execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
