package p272IiI1l;

import ili.IL;
import ili.IiL;
import ili.iILLL1;
import ili.lLi1LL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import p041L1.AbstractC1234il;
import p165lil.L11;
import p165lil.L1l;
import p165lil.LlLLL;
import p165lil.li11;
import p165lil.llI;

/* JADX INFO: renamed from: 丨丨Ii丨I1l.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class llL1ii implements iLl1.ILil {

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static llL1ii f34027iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final lLi1LL f34028iIlLiL = new IL1Iii();

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean f20385lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean f20386llL1ii;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LlLI1 f34029I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f34031ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public p272IiI1l.IL1Iii f20387ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final IL f34033Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object f20388IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final HashSet f20389IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final List f34034Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final iILLL1 f34035LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final iIlLiL f20390Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final HashSet f20391L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public llliI f20392iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final iIlLiL f20393lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final I11li1 f20394lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final iIlLiL f20395il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public volatile boolean f34030IL1Iii = true;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p272IiI1l.I1I f34032ILil = new p272IiI1l.I1I(this);

    /* JADX INFO: renamed from: 丨丨Ii丨I1l.ll丨L1ii$I1I */
    public class I1I extends IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object f34036IL1Iii;

        public I1I(Object obj) {
            this.f34036IL1Iii = obj;
        }

        @Override // ili.IL
        public void Ilil(ili.I1I i1i) {
            i1i.IL1Iii().mo10690iLiLI();
        }
    }

    /* JADX INFO: renamed from: 丨丨Ii丨I1l.ll丨L1ii$IL1Iii */
    public class IL1Iii implements lLi1LL {
        @Override // ili.lLi1LL
        /* JADX INFO: renamed from: I丨iL */
        public boolean mo10695IiL(lLi1LL lli1ll) {
            return lli1ll == this;
        }

        @Override // ili.lLi1LL
        /* JADX INFO: renamed from: 丨il */
        public boolean mo10696il(lLi1LL lli1ll) {
            return lli1ll == this;
        }
    }

    /* JADX INFO: renamed from: 丨丨Ii丨I1l.ll丨L1ii$ILil */
    public class ILil extends IiL {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ lL f34039ILil;

        public ILil(lL lLVar) {
            this.f34039ILil = lLVar;
        }

        @Override // ili.IL
        public void Ilil(ili.I1I i1i) {
            this.f34039ILil.ILil();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m17095lLi1LL(String str) {
        throw null;
    }

    public void IL1Iii(lLi1LL lli1ll, boolean z) {
        LlLLL.ILil(false, "jobGroup should not be null");
        synchronized (this.f20388IL) {
            try {
                int iILL = lli1ll.ILL();
                if (iILL != 0) {
                    if (iILL != 2) {
                        lli1ll.IL1Iii(z);
                    } else {
                        if (!z) {
                            lli1ll.m17107ILl(z);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized llL1ii ILL() {
        try {
            if (f34027iIi1 == null) {
                new llL1ii();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34027iIi1;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c7 A[Catch: all -> 0x004e, TryCatch #3 {all -> 0x004e, blocks: (B:6:0x000c, B:15:0x0034, B:18:0x0051, B:19:0x0057, B:20:0x005b, B:36:0x0091, B:45:0x00a6, B:46:0x00c1, B:55:0x00fd, B:47:0x00c7, B:48:0x00d3, B:50:0x00d9, B:52:0x00df, B:53:0x00f2, B:54:0x00f3, B:26:0x006f, B:28:0x0079, B:30:0x007f, B:32:0x0085, B:34:0x008b), top: B:72:0x000c, outer: #0, inners: #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3 A[Catch: all -> 0x004e, TryCatch #3 {all -> 0x004e, blocks: (B:6:0x000c, B:15:0x0034, B:18:0x0051, B:19:0x0057, B:20:0x005b, B:36:0x0091, B:45:0x00a6, B:46:0x00c1, B:55:0x00fd, B:47:0x00c7, B:48:0x00d3, B:50:0x00d9, B:52:0x00df, B:53:0x00f2, B:54:0x00f3, B:26:0x006f, B:28:0x0079, B:30:0x007f, B:32:0x0085, B:34:0x008b), top: B:72:0x000c, outer: #0, inners: #1, #2, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I1I(p272IiI1l.IL r18, int r19) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p272IiI1l.llL1ii.I1I(丨丨Ii丨I1l.I丨L, int):void");
    }

    public boolean ILil(IL il2) {
        llI lliM17075i;
        boolean z;
        synchronized (this.f20388IL) {
            try {
                il2.m17073IlL1ll1(true);
                int iL1ii1 = il2.L1ii1();
                if (iL1ii1 == 0) {
                    return true;
                }
                if (iL1ii1 != 4) {
                    I1I(il2, 0);
                    lliM17075i = null;
                    z = false;
                } else {
                    if (il2.m17062I11IIi() != 4) {
                        return false;
                    }
                    lliM17075i = il2.m17075i();
                    boolean zM17066LllI11 = il2.m17066LllI11();
                    z = !zM17066LllI11;
                    if (!zM17066LllI11) {
                        il2.m17079Lii(true);
                    }
                }
                if (lliM17075i == null) {
                    this.f34029I1I.m17083IL((iILLL1) il2, li11.f17219iILLL1, false);
                    return true;
                }
                if (z) {
                    if (!lliM17075i.isCanceled()) {
                        lliM17075i.I1I(true);
                    }
                    il2.mo10689iI1L1Ll();
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m17096ILl(IL il2, long j, llI lli2) {
        long jCurrentTimeMillis;
        LlLLL.ILil(j >= 0, "timeout should not be negative");
        long jCurrentTimeMillis2 = j == 0 ? 0L : System.currentTimeMillis() + j;
        iILLL1 iilll1Ilil = Ilil();
        if (iilll1Ilil != null) {
            iilll1Ilil.mo10690iLiLI();
        }
        synchronized (this.f20388IL) {
            try {
                int iL1ii1 = il2.L1ii1();
                if (iL1ii1 == 0) {
                    return true;
                }
                if (this.f34031ILL && iL1ii1 != 4) {
                    return true;
                }
                if (iL1ii1 == 4 && il2.Li1l() == Thread.currentThread()) {
                    throw new IllegalStateException("Job attempted to join itself");
                }
                lL lLVar = new lL(null);
                ILil iLil = new ILil(lLVar);
                il2.iIlL1(iLil);
                try {
                    boolean zM17055IL = this.f20394lLi1LL.m17055IL();
                    while (true) {
                        if (lli2 != null && lli2.isCanceled()) {
                            throw new OperationCanceledException();
                        }
                        if (jCurrentTimeMillis2 != 0) {
                            jCurrentTimeMillis = jCurrentTimeMillis2 - System.currentTimeMillis();
                            if (jCurrentTimeMillis <= 0) {
                                this.f20394lLi1LL.IL1Iii();
                                il2.mo10694iIIi1(iLil);
                                return false;
                            }
                        } else {
                            jCurrentTimeMillis = jCurrentTimeMillis2;
                        }
                        this.f20394lLi1LL.ILil(il2.Li1l());
                        if (jCurrentTimeMillis == 0 || jCurrentTimeMillis > 100) {
                            jCurrentTimeMillis = 100;
                        }
                        try {
                        } catch (InterruptedException e) {
                            if (zM17055IL) {
                                throw e;
                            }
                        }
                        if (lLVar.IL1Iii(jCurrentTimeMillis)) {
                            this.f20394lLi1LL.IL1Iii();
                            il2.mo10694iIIi1(iLil);
                            return true;
                        }
                    }
                } catch (Throwable th) {
                    this.f20394lLi1LL.IL1Iii();
                    il2.mo10694iIIi1(iLil);
                    throw th;
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final llI m17097IL(iILLL1 iilll1) {
        return new L11();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m17098IiL(IL il2, long j) {
        boolean z;
        synchronized (this.f20388IL) {
            try {
                int iM17062I11IIi = il2.m17062I11IIi();
                if (iM17062I11IIi != 32 && iM17062I11IIi != 1) {
                    return false;
                }
                if (il2.lI11lLL()) {
                    il2.m17074L(li11.f17219iILLL1);
                    il2.m17064IliLL1i(null);
                    il2.mo10692iiLL(null);
                    I1I(il2, 0);
                    z = true;
                } else {
                    if (il2.IIi1II() == 50 && il2.L1li1() == null) {
                        j = Math.max(j, this.f20389IiL.size() * 100);
                    }
                    if (j > 0) {
                        il2.m17069iLl(System.currentTimeMillis() + j);
                        I1I(il2, 1);
                    } else {
                        il2.m17069iLl(System.currentTimeMillis() + m17101iILLL1(il2.IIi1II()));
                        il2.m17067iL11ll(this.f20387ILl.IL1Iii());
                        I1I(il2, 2);
                    }
                    z = false;
                }
                if (z) {
                    this.f34029I1I.m17083IL((iILLL1) il2, li11.f17219iILLL1, false);
                }
                return !z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final iILLL1 Lil() {
        synchronized (this.f20388IL) {
            try {
                if (this.f34031ILL) {
                    return null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                IL ilM17086IL = this.f20395il.m17086IL();
                while (ilM17086IL != null && ilM17086IL.m17063IL11L() < jCurrentTimeMillis) {
                    ilM17086IL.m17069iLl(m17101iILLL1(ilM17086IL.IIi1II()) + jCurrentTimeMillis);
                    ilM17086IL.m17067iL11ll(this.f20387ILl.IL1Iii());
                    I1I(ilM17086IL, 2);
                    ilM17086IL = this.f20395il.m17086IL();
                }
                IL ilM17086IL2 = this.f20390Ll1.m17086IL();
                while (ilM17086IL2 != null) {
                    IL ilM17105il = m17105il(ilM17086IL2);
                    ilM17086IL2.mo10690iLiLI();
                    IL ilLIiiILi = ilM17086IL2.LIiiILi();
                    if (ilM17105il == null) {
                        break;
                    }
                    I1I(ilM17086IL2, 8);
                    LlLLL.Ilil(ilM17086IL2.Ll1() == null);
                    LlLLL.Ilil(ilM17086IL2.LIiiILi() == null);
                    ilM17105il.m17071ILI(ilM17086IL2);
                    ilM17086IL2 = ilLIiiILi == this.f20390Ll1.f34020IL1Iii ? null : ilLIiiILi;
                }
                if (ilM17086IL2 != null) {
                    I1I(ilM17086IL2, 16);
                    if (f20386llL1ii) {
                        m17095lLi1LL("Starting job: " + ilM17086IL2);
                    }
                }
                return (iILLL1) ilM17086IL2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void LlLI1(IL il2, long j, boolean z) {
        if (!this.f34030IL1Iii) {
            throw new IllegalStateException("Job manager has been shut down.");
        }
        LlLLL.m13236IL(il2, "Job is null");
        LlLLL.ILil(j >= 0, "Scheduling delay is negative");
        synchronized (this.f20388IL) {
            if (!z) {
                try {
                    il2.m17073IlL1ll1(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (il2.L1ii1() == 4) {
                il2.m17069iLl(j);
                return;
            }
            if (il2.m17062I11IIi() != 0) {
                return;
            }
            if (f20386llL1ii) {
                m17095lLi1LL("Scheduling job: " + il2);
            }
            I1I(il2, 32);
            this.f34029I1I.m17085il((iILLL1) il2, j, z);
            m17098IiL(il2, j);
            this.f20392iILLL1.m17093lLi1LL();
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I11li1 m17099Ll1() {
        return this.f20394lLi1LL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m17100L11I(IL il2, L1l l1l, boolean z) {
        synchronized (this.f20388IL) {
            try {
                if (l1l == iILLL1.f15810I) {
                    return;
                }
                if (il2.L1ii1() == 0) {
                    return;
                }
                if (f20386llL1ii && z) {
                    m17095lLi1LL("Ending job: " + il2);
                }
                il2.m17074L(l1l);
                il2.m17064IliLL1i(null);
                il2.mo10692iiLL(null);
                long jM17063IL11L = il2.m17063IL11L();
                boolean z2 = false;
                I1I(il2, 0);
                if (this.f34030IL1Iii && jM17063IL11L > -1 && il2.mo10688LilI()) {
                    z2 = true;
                }
                if (z) {
                    this.f34029I1I.m17083IL((iILLL1) il2, l1l, z2);
                }
                if (z2) {
                    LlLI1(il2, jM17063IL11L, z2);
                }
                il2.mo10690iLiLI();
                if (l1l.ILil(6)) {
                    AbstractC1234il.I1I(l1l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long iIlLiL() {
        synchronized (this.f20388IL) {
            try {
                if (this.f34031ILL) {
                    return Long.MAX_VALUE;
                }
                if (!this.f20390Ll1.I1I()) {
                    return 0L;
                }
                IL ilM17086IL = this.f20395il.m17086IL();
                if (ilM17086IL == null) {
                    return Long.MAX_VALUE;
                }
                return ilM17086IL.m17063IL11L() - System.currentTimeMillis();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final long m17101iILLL1(int i) {
        if (i == 10) {
            return 0L;
        }
        if (i == 20) {
            return 50L;
        }
        if (i == 30) {
            return 100L;
        }
        if (i == 40) {
            return 500L;
        }
        if (i == 50) {
            return 1000L;
        }
        LlLLL.m13237lLi1LL(false, "Job has invalid priority: " + i);
        return 0L;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m17102lIiI() {
        return this.f34030IL1Iii;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m17103lIlii(IL il2, lLi1LL lli1ll) {
        synchronized (this.f20388IL) {
            LlLLL.IL1Iii(il2.L1ii1() == 0);
            m17106lL(lli1ll);
            il2.m17070IL1iLI(lli1ll);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m17104llL1ii(IL il2, int i) {
        synchronized (this.f20388IL) {
            try {
                int iIIi1II = il2.IIi1II();
                if (iIIi1II == i) {
                    return;
                }
                il2.m17065LL(i);
                if (il2.L1ii1() == 2) {
                    il2.m17069iLl(il2.m17063IL11L() + (m17101iILLL1(i) - m17101iILLL1(iIIi1II)));
                    this.f20390Ll1.m17087lLi1LL(il2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m17106lL(lLi1LL lli1ll) {
        if (lli1ll == null) {
            return;
        }
        LlLLL.IL1Iii(lli1ll.mo10696il(lli1ll));
        lLi1LL lli1ll2 = f34028iIlLiL;
        LlLLL.IL1Iii(!lli1ll.mo10696il(lli1ll2));
        LlLLL.IL1Iii(lli1ll.mo10695IiL(lli1ll));
        LlLLL.IL1Iii(!lli1ll.mo10695IiL(lli1ll2));
    }

    public llL1ii() {
        llliI lllii;
        LlLI1 llLI1 = new LlLI1();
        this.f34029I1I = llLI1;
        Object obj = new Object();
        this.f20388IL = obj;
        I1I i1i = new I1I(obj);
        this.f34033Ilil = i1i;
        this.f20394lLi1LL = new I11li1();
        this.f34031ILL = false;
        this.f20387ILl = new p272IiI1l.IL1Iii();
        this.f34034Lil = new ArrayList();
        f34027iIi1 = this;
        synchronized (obj) {
            this.f20390Ll1 = new iIlLiL(false);
            this.f20393lIiI = new iIlLiL(false, false);
            this.f20395il = new iIlLiL(true);
            this.f20389IiL = new HashSet(10);
            this.f20391L11I = new HashSet(10);
            lllii = new llliI(this);
            this.f20392iILLL1 = lllii;
        }
        lllii.m17090IiL(iIi1.ILil().I1I());
        iILLL1 iilll1 = new iILLL1(this);
        this.f34035LlLI1 = iilll1;
        iilll1.setDaemon(iIi1.ILil().I1I());
        iilll1.start();
        llLI1.ILil(i1i);
    }

    public iILLL1 I11li1(I11L i11l) {
        boolean z;
        while (true) {
            iILLL1 iilll1Lil = Lil();
            if (iilll1Lil == null) {
                return null;
            }
            boolean zIIi1 = iIi1(iilll1Lil);
            if (zIIi1) {
                this.f34029I1I.IL1Iii(iilll1Lil);
            }
            synchronized (this.f20388IL) {
                iilll1Lil.mo10690iLiLI();
                z = false;
                synchronized (iilll1Lil.f20365LIl) {
                    if (iilll1Lil.m17062I11IIi() == 16) {
                        if (zIIi1 && !iilll1Lil.lI11lLL()) {
                            iilll1Lil.m17064IliLL1i(m17097IL(iilll1Lil));
                            iilll1Lil.mo10692iiLL(i11l);
                            iilll1Lil.m17077li1Ii1i(4);
                            iilll1Lil.f20365LIl.notifyAll();
                            this.f34029I1I.m17084L11I(iilll1Lil);
                            return iilll1Lil;
                        }
                        z = true;
                    }
                }
            }
            if (z) {
                m17100L11I(iilll1Lil, li11.f17219iILLL1, true);
            }
        }
    }

    public iILLL1 Ilil() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof I11L) {
            return ((I11L) threadCurrentThread).IL1Iii();
        }
        synchronized (this.f20388IL) {
            try {
                Iterator it = this.f20389IiL.iterator();
                while (it.hasNext()) {
                    iILLL1 iilll1 = (iILLL1) ((IL) it.next());
                    if (iilll1.Li1l() == threadCurrentThread) {
                        return iilll1;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean iIi1(iILLL1 iilll1) {
        try {
            return iilll1.l11();
        } catch (AssertionError | Exception | LinkageError e) {
            AbstractC1234il.I1I(new li11(4, "org.greenrobot.eclipse.core.jobs", 2, "Error invoking shouldRun() method on: " + iilll1, e));
            return false;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL m17105il(IL il2) {
        if (il2.L1li1() == null) {
            return null;
        }
        synchronized (this.f20388IL) {
            try {
                if (this.f20389IiL.isEmpty()) {
                    return null;
                }
                while (true) {
                    boolean z = false;
                    for (IL il3 : this.f20389IiL) {
                        if (il2.m17068iLI(il3)) {
                            return il3;
                        }
                        if (!z) {
                            if (il3.LIiiILi() != null) {
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        return null;
                    }
                    for (IL ilLIiiILi : this.f20389IiL) {
                        do {
                            ilLIiiILi = ilLIiiILi.LIiiILi();
                            if (ilLIiiILi == null) {
                                break;
                            }
                        } while (!il2.m17068iLI(ilLIiiILi));
                        return ilLIiiILi;
                    }
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
