package p237i11i;

import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: 丨i1丨1i.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC3800ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LlLI1 f33517IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p237i11i.IL1Iii f33518ILil;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public volatile boolean f19770iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public volatile Thread f19771lLi1LL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Object f33516I1I = new Object();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object f19768IL = new Object();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public volatile int f19769IiL = -1;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final AtomicInteger f33519Ilil = new AtomicInteger();

    /* JADX INFO: renamed from: 丨i1丨1i.IL丨丨l$ILil */
    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3800ILl.this.ILL();
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final synchronized void m16331Ll1() {
        try {
            boolean z = (this.f19771lLi1LL == null || this.f19771lLi1LL.getState() == Thread.State.TERMINATED) ? false : true;
            if (!this.f19770iILLL1 && !this.f33518ILil.isCompleted() && !z) {
                this.f19771lLi1LL = new Thread(new ILil(), "Source reader for " + this.f33517IL1Iii);
                this.f19771lLi1LL.start();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo16333iILLL1(int i);

    public final void I1I() {
        try {
            this.f33517IL1Iii.close();
        } catch (ProxyCacheException e) {
            m16330IiL(new ProxyCacheException("Error closing source " + this.f33517IL1Iii, e));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r2 = r2 + ((long) r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ILL() {
        /*
            r8 = this;
            r0 = -1
            r2 = 0
            丨i1丨1i.IL1Iii r4 = r8.f33518ILil     // Catch: java.lang.Throwable -> L41
            long r2 = r4.available()     // Catch: java.lang.Throwable -> L41
            丨i1丨1i.LlLI1 r4 = r8.f33517IL1Iii     // Catch: java.lang.Throwable -> L41
            r4.IL1Iii(r2)     // Catch: java.lang.Throwable -> L41
            丨i1丨1i.LlLI1 r4 = r8.f33517IL1Iii     // Catch: java.lang.Throwable -> L41
            long r0 = r4.length()     // Catch: java.lang.Throwable -> L41
            r4 = 8192(0x2000, float:1.14794E-41)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L41
        L19:
            丨i1丨1i.LlLI1 r5 = r8.f33517IL1Iii     // Catch: java.lang.Throwable -> L41
            int r5 = r5.read(r4)     // Catch: java.lang.Throwable -> L41
            r6 = -1
            if (r5 == r6) goto L45
            java.lang.Object r6 = r8.f19768IL     // Catch: java.lang.Throwable -> L41
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L41
            boolean r7 = r8.m16329IL()     // Catch: java.lang.Throwable -> L33
            if (r7 == 0) goto L35
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
        L2c:
            r8.I1I()
            r8.Ilil(r2, r0)
            return
        L33:
            r4 = move-exception
            goto L43
        L35:
            丨i1丨1i.IL1Iii r7 = r8.f33518ILil     // Catch: java.lang.Throwable -> L33
            r7.IL1Iii(r4, r5)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
            long r5 = (long) r5
            long r2 = r2 + r5
            r8.Ilil(r2, r0)     // Catch: java.lang.Throwable -> L41
            goto L19
        L41:
            r4 = move-exception
            goto L4c
        L43:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
            throw r4     // Catch: java.lang.Throwable -> L41
        L45:
            r8.m16328ILl()     // Catch: java.lang.Throwable -> L41
            r8.m16332L11I()     // Catch: java.lang.Throwable -> L41
            goto L2c
        L4c:
            java.util.concurrent.atomic.AtomicInteger r5 = r8.f33519Ilil     // Catch: java.lang.Throwable -> L5b
            r5.incrementAndGet()     // Catch: java.lang.Throwable -> L5b
            r8.m16330IiL(r4)     // Catch: java.lang.Throwable -> L5b
            r8.I1I()
            r8.Ilil(r2, r0)
            return
        L5b:
            r4 = move-exception
            r8.I1I()
            r8.Ilil(r2, r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p237i11i.AbstractC3800ILl.ILL():void");
    }

    public final void ILil() throws ProxyCacheException {
        int i = this.f33519Ilil.get();
        if (i < 1) {
            return;
        }
        this.f33519Ilil.set(0);
        throw new ProxyCacheException("Error reading source " + i + " times");
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m16328ILl() {
        synchronized (this.f19768IL) {
            try {
                if (!m16329IL() && this.f33518ILil.available() == this.f33517IL1Iii.length()) {
                    this.f33518ILil.complete();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m16330IiL(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            iILLL1.m16356IL("ProxyCache is interrupted");
        } else {
            iILLL1.I1I("ProxyCache error", th.getMessage());
        }
    }

    public final void Lil() {
        synchronized (this.f33516I1I) {
            try {
                try {
                    this.f33516I1I.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m16332L11I() {
        this.f19769IiL = 100;
        mo16333iILLL1(this.f19769IiL);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m16334lIiI() {
        synchronized (this.f19768IL) {
            try {
                try {
                    this.f19770iILLL1 = true;
                    if (this.f19771lLi1LL != null) {
                        this.f19771lLi1LL.interrupt();
                    }
                    this.f33518ILil.close();
                } catch (ProxyCacheException e) {
                    m16330IiL(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m16335lLi1LL(long j, long j2) {
        int i = j2 == 0 ? 100 : (int) ((j / j2) * 100.0f);
        boolean z = i != this.f19769IiL;
        if (j2 >= 0 && z) {
            mo16333iILLL1(i);
        }
        this.f19769IiL = i;
    }

    public AbstractC3800ILl(LlLI1 llLI1, p237i11i.IL1Iii iL1Iii) {
        this.f33517IL1Iii = (LlLI1) lIiI.m16359IL(llLI1);
        this.f33518ILil = (p237i11i.IL1Iii) lIiI.m16359IL(iL1Iii);
    }

    public final void Ilil(long j, long j2) {
        m16335lLi1LL(j, j2);
        synchronized (this.f33516I1I) {
            this.f33516I1I.notifyAll();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m16329IL() {
        if (!Thread.currentThread().isInterrupted() && !this.f19770iILLL1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m16336il(byte[] bArr, long j, int i) throws ProxyCacheException {
        Lil.IL1Iii(bArr, j, i);
        while (!this.f33518ILil.isCompleted() && this.f33518ILil.available() < ((long) i) + j && !this.f19770iILLL1) {
            m16331Ll1();
            Lil();
            ILil();
        }
        int iILil = this.f33518ILil.ILil(bArr, j, i);
        if (this.f33518ILil.isCompleted() && this.f19769IiL != 100) {
            this.f19769IiL = 100;
            mo16333iILLL1(100);
        }
        return iILil;
    }
}
