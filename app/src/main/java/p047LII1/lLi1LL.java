package p047LII1;

import L1li1.lIiI;
import android.os.SystemClock;
import com.google.android.datatransport.Priority;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import lILi1lLl.iILLL1;
import p116il1L.L11;
import p116il1L.L111;
import p116il1L.li11;
import p123iliiL.IL;
import p123iliiL.ILL;
import p123iliiL.L11I;

/* JADX INFO: renamed from: LI丨I1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f22547I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final double f22548IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public long f22549ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final double f22550ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f22551Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f1427IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final L11I f1428IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final L11 f1429L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ThreadPoolExecutor f1430iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final BlockingQueue f1431lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f1432il;

    /* JADX INFO: renamed from: LI丨I1.l丨Li1LL$ILil */
    public final class ILil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final L111 f1434ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final TaskCompletionSource f1435;

        public ILil(L111 l111, TaskCompletionSource taskCompletionSource) {
            this.f1434ill = l111;
            this.f1435 = taskCompletionSource;
        }

        @Override // java.lang.Runnable
        public void run() {
            lLi1LL.this.m2043ILl(this.f1434ill, this.f1435);
            lLi1LL.this.f1429L11I.I1I();
            double dM2047iILLL1 = lLi1LL.this.m2047iILLL1();
            iILLL1.m12885lLi1LL().ILil("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dM2047iILLL1 / 1000.0d)) + " s for report: " + this.f1434ill.mo10555IL());
            lLi1LL.Lil(dM2047iILLL1);
        }
    }

    public lLi1LL(L11I l11i, I1i.lLi1LL lli1ll, L11 l112) {
        this(lli1ll.f139lLi1LL, lli1ll.f138iILLL1, ((long) lli1ll.f137IiL) * 1000, l11i, l112);
    }

    public static void Lil(double d) {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    public lLi1LL(double d, double d2, long j, L11I l11i, L11 l112) {
        this.f22548IL1Iii = d;
        this.f22550ILil = d2;
        this.f22547I1I = j;
        this.f1428IiL = l11i;
        this.f1429L11I = l112;
        this.f1427IL = SystemClock.elapsedRealtime();
        int i = (int) d;
        this.f22551Ilil = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.f1431lLi1LL = arrayBlockingQueue;
        this.f1430iILLL1 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f1432il = 0;
        this.f22549ILL = 0L;
    }

    public final boolean ILL() {
        return this.f1431lLi1LL.size() < this.f22551Ilil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m2044IiL() {
        if (this.f22549ILL == 0) {
            this.f22549ILL = m2048lIiI();
        }
        int iM2048lIiI = (int) ((m2048lIiI() - this.f22549ILL) / this.f22547I1I);
        int iMin = m2045Ll1() ? Math.min(100, this.f1432il + iM2048lIiI) : Math.max(0, this.f1432il - iM2048lIiI);
        if (this.f1432il != iMin) {
            this.f1432il = iMin;
            this.f22549ILL = m2048lIiI();
        }
        return iMin;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m2045Ll1() {
        return this.f1431lLi1LL.size() == this.f22551Ilil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public TaskCompletionSource m2046L11I(L111 l111, boolean z) {
        synchronized (this.f1431lLi1LL) {
            try {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                if (!z) {
                    m2043ILl(l111, taskCompletionSource);
                    return taskCompletionSource;
                }
                this.f1429L11I.ILil();
                if (!ILL()) {
                    m2044IiL();
                    iILLL1.m12885lLi1LL().ILil("Dropping report due to queue being full: " + l111.mo10555IL());
                    this.f1429L11I.IL1Iii();
                    taskCompletionSource.trySetResult(l111);
                    return taskCompletionSource;
                }
                iILLL1.m12885lLi1LL().ILil("Enqueueing report: " + l111.mo10555IL());
                iILLL1.m12885lLi1LL().ILil("Queue size: " + this.f1431lLi1LL.size());
                this.f1430iILLL1.execute(new ILil(l111, taskCompletionSource));
                iILLL1.m12885lLi1LL().ILil("Closing task for report: " + l111.mo10555IL());
                taskCompletionSource.trySetResult(l111);
                return taskCompletionSource;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m2049il() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: LI丨I1.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                lLi1LL.ILil(this.f1425ill, countDownLatch);
            }
        }).start();
        li11.I1I(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    public static /* synthetic */ void IL1Iii(lLi1LL lli1ll, TaskCompletionSource taskCompletionSource, boolean z, L111 l111, Exception exc) {
        lli1ll.getClass();
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (z) {
            lli1ll.m2049il();
        }
        taskCompletionSource.trySetResult(l111);
    }

    public static /* synthetic */ void ILil(lLi1LL lli1ll, CountDownLatch countDownLatch) {
        lli1ll.getClass();
        try {
            lIiI.IL1Iii(lli1ll.f1428IiL, Priority.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m2043ILl(final L111 l111, final TaskCompletionSource taskCompletionSource) {
        final boolean z;
        iILLL1.m12885lLi1LL().ILil("Sending report through Google DataTransport: " + l111.mo10555IL());
        if (SystemClock.elapsedRealtime() - this.f1427IL < 2000) {
            z = true;
        } else {
            z = false;
        }
        this.f1428IiL.IL1Iii(IL.m10711il(l111.ILil()), new ILL() { // from class: LI丨I1.I1I
            @Override // p123iliiL.ILL
            public final void IL1Iii(Exception exc) {
                lLi1LL.IL1Iii(this.f22541IL1Iii, taskCompletionSource, z, l111, exc);
            }
        });
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final long m2048lIiI() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final double m2047iILLL1() {
        return Math.min(3600000.0d, (60000.0d / this.f22548IL1Iii) * Math.pow(this.f22550ILil, m2044IiL()));
    }
}
