package p156lL1Ll;

import IL1lIiiI.C1163ILl;
import IL1lIiiI.IL;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;

/* JADX INFO: renamed from: lL1丨Ll.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IiL {

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean f16931llL1ii;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f31104I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f31105IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public long f31106ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f31107ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f16932ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public C1163ILl f31108Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final C3655il f16934IiL;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public Map f31110LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f16938lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public File f16939lLi1LL;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f16933IL = new HashMap();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final HashMap f16937iILLL1 = new HashMap();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public HashMap f16936L11I = new HashMap();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL f16940il = new IL1Iii();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Object f16935Ll1 = new Object();

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public long f31109Lil = 0;

    /* JADX INFO: renamed from: lL1丨Ll.I丨iL$IL1Iii */
    public class IL1Iii implements IL, AutoCloseable {
        public IL1Iii() {
        }

        @Override // p156lL1Ll.IL, java.lang.AutoCloseable
        public void close() {
            IiL.this.m12934llL1ii();
        }
    }

    /* JADX INFO: renamed from: lL1丨Ll.I丨iL$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public List f31111I1I = new ArrayList();

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f31112IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f31113ILil;

        public int IL1Iii() {
            this.f31111I1I.add(Thread.currentThread().getStackTrace());
            return this.f31111I1I.size();
        }

        public void ILil(String str) {
            System.out.println("Thread: '" + str + "': " + this.f31112IL1Iii + " readlocks, " + this.f31113ILil + " writelocks");
            for (StackTraceElement[] stackTraceElementArr : this.f31111I1I) {
                System.out.println("  Stacktrace:");
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    System.out.println("    " + stackTraceElement);
                }
            }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m12933lIiI() {
        return false;
    }

    public static void LlLI1(Map map) {
        System.out.println("---------------------  Lock Debugging -------------------------");
        for (Thread thread : map.keySet()) {
            ((ILil) map.get(thread)).ILil(thread.getName());
        }
        System.out.println("---------------------------------------------------------------");
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static int m12929lIlii(int i, int i2) {
        return (i << 16) + i2;
    }

    public void I1I() {
        synchronized (this.f16937iILLL1) {
            this.f16937iILLL1.clear();
        }
    }

    public IL IL1Iii() {
        int i;
        IL il2;
        try {
            long jNanoTime = f16931llL1ii ? System.nanoTime() : 0L;
            synchronized (this.f16935Ll1) {
                try {
                    this.f16932ILl++;
                    while (true) {
                        try {
                            i = this.f16938lIiI;
                            if (i >= 0) {
                                break;
                            }
                            this.f16935Ll1.wait();
                        } catch (Throwable th) {
                            this.f16932ILl--;
                            throw th;
                        }
                    }
                    this.f16932ILl--;
                    this.f16938lIiI = i + 1;
                    this.f31108Ilil.m309LLlI1(true);
                    if (f16931llL1ii) {
                        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
                        if (jNanoTime2 >= 1000) {
                            System.out.println("Acquired index read lock after " + jNanoTime2 + " ms wait.");
                        }
                        m12927Ll1(this.f31110LlLI1);
                    }
                    il2 = this.f16940il;
                } finally {
                }
            }
            return il2;
        } catch (InterruptedException unused) {
            throw new OperationCanceledException();
        }
    }

    public long ILL() {
        return this.f31106ILL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m12930ILl() {
        int iI11L = this.f31108Ilil.I11L();
        return iI11L >= this.f31104I1I && iI11L <= this.f31107ILil;
    }

    public iILLL1 Ilil() {
        return this.f31108Ilil.m305il();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m12931IiL() {
        return this.f31105IL1Iii;
    }

    public final void Lil(File file, IL il2) {
        this.f16939lLi1LL = file;
        ILil();
        C1163ILl c1163ILl = new C1163ILl(this.f16939lLi1LL, il2, m12931IiL(), m12933lIiI());
        this.f31108Ilil = c1163ILl;
        c1163ILl.m295L111();
        if (!m12930ILl()) {
            Ll1.I1I("Index database uses the unsupported version " + this.f31108Ilil.I11L() + ". Deleting and recreating.");
            this.f31108Ilil.m294IiL();
            this.f16939lLi1LL.delete();
            C1163ILl c1163ILl2 = new C1163ILl(this.f16939lLi1LL, il2, m12931IiL(), m12933lIiI());
            this.f31108Ilil = c1163ILl2;
            c1163ILl2.m295L111();
        }
        this.f31108Ilil.llliI();
        this.f31106ILL = this.f31108Ilil.m302lIlii(2052L);
        this.f31108Ilil.m309LLlI1(this.f16938lIiI != 0);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Object m12932iILLL1(Class cls, Supplier supplier) {
        Object obj;
        synchronized (this.f16933IL) {
            obj = this.f16933IL.get(cls);
        }
        if (obj != null) {
            return obj;
        }
        Object obj2 = supplier.get();
        if (obj2 == null) {
            return obj2;
        }
        synchronized (this.f16933IL) {
            try {
                Object obj3 = this.f16933IL.get(cls);
                if (obj3 == null) {
                    this.f16933IL.put(cls, obj2);
                } else {
                    obj2 = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m12934llL1ii() {
        synchronized (this.f16935Ll1) {
            try {
                if (f16931llL1ii) {
                    m12926IL(this.f31110LlLI1);
                }
                int i = this.f16938lIiI;
                boolean z = true;
                if (i > 0) {
                    this.f16938lIiI = i - 1;
                }
                this.f16935Ll1.notifyAll();
                C1163ILl c1163ILl = this.f31108Ilil;
                if (this.f16938lIiI == 0) {
                    z = false;
                }
                c1163ILl.m309LLlI1(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C1163ILl m12935lLi1LL() {
        return this.f31108Ilil;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public L11I m12936il(long j, short s) {
        return (L11I) this.f16934IiL.IL1Iii(this, j, s);
    }

    public IiL(File file, IL il2, C3655il c3655il, int i, int i2, int i3) {
        this.f31105IL1Iii = i3;
        this.f31107ILil = i2;
        this.f31104I1I = i;
        this.f16934IiL = c3655il;
        Lil(file, il2);
        if (f16931llL1ii) {
            this.f31110LlLI1 = new HashMap();
            System.out.println("Debugging database Locks");
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m12926IL(Map map) {
        ILil iLilM12928L11I = m12928L11I(map);
        int i = iLilM12928L11I.f31112IL1Iii;
        if (i > 0) {
            if (iLilM12928L11I.f31113ILil == 0) {
                int i2 = i - 1;
                iLilM12928L11I.f31112IL1Iii = i2;
                if (i2 == 0) {
                    map.remove(Thread.currentThread());
                    return;
                } else {
                    iLilM12928L11I.IL1Iii();
                    return;
                }
            }
            LlLI1(map);
            throw new AssertionError("Releasing readlock while holding write lock");
        }
        LlLI1(map);
        throw new AssertionError("Superfluous releaseReadLock");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m12927Ll1(Map map) {
        ILil iLilM12928L11I = m12928L11I(map);
        iLilM12928L11I.f31112IL1Iii++;
        if (iLilM12928L11I.IL1Iii() > 10) {
            LlLI1(map);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static ILil m12928L11I(Map map) {
        Thread threadCurrentThread = Thread.currentThread();
        ILil iLil = (ILil) map.get(threadCurrentThread);
        if (iLil == null) {
            ILil iLil2 = new ILil();
            map.put(threadCurrentThread, iLil2);
            return iLil2;
        }
        return iLil;
    }

    public final void ILil() {
        I1I();
    }
}
