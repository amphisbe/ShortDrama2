package com.smartdigimkt.s0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class a implements Runnable {
    public static long Z;
    public b X = b.READY;
    public InterfaceC0847a Y;

    /* JADX INFO: renamed from: com.smartdigimkt.s0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0847a {
        void a(b bVar);
    }

    public enum b {
        READY,
        RUNNING,
        PAUSE,
        CANCEL,
        FINISH
    }

    private void a(b bVar) {
        this.X = bVar;
        InterfaceC0847a interfaceC0847a = this.Y;
        if (interfaceC0847a != null) {
            interfaceC0847a.a(bVar);
        }
    }

    public abstract void a(boolean z);

    public final void b() {
        b bVar = this.X;
        b bVar2 = b.CANCEL;
        if (bVar != bVar2) {
            a(bVar2);
            c();
        }
    }

    public abstract void c();

    public abstract void f();

    public final long d() {
        return Z;
    }

    public b e() {
        return this.X;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.X == b.READY) {
                a(b.RUNNING);
                f();
                a(b.FINISH);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public a() {
        Z++;
    }

    public void a(InterfaceC0847a interfaceC0847a) {
        this.Y = interfaceC0847a;
    }

    public final void b(boolean z) {
        b bVar = this.X;
        b bVar2 = b.PAUSE;
        if (bVar == bVar2 || bVar == b.CANCEL || bVar == b.FINISH) {
            return;
        }
        if (z) {
            a(bVar2);
        } else {
            a(b.RUNNING);
        }
        a(z);
    }
}
