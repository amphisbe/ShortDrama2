package p143l1IIi1;

import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import iI.AbstractC3352il;
import iI.Ll1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p048LIl.ILL;
import p143l1IIi1.L11I;
import p143l1IIi1.llL1ii;

/* JADX INFO: renamed from: l1IIi1丨.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class lIiI implements L11I.ILil, AbstractC3352il.iILLL1 {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final I1I f30980I1IILIIL = new I1I();

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f30981I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final p029IIi.IL1Iii f16816I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final I1I f16817IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final p029IIi.IL1Iii f16818ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public DataSource f16819I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final llL1ii.IL1Iii f16820L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public L11I f30982L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f16821LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final p029IIi.IL1Iii f30983LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Pools.Pool f16822LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public lL f16823LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f30984i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public boolean f30985iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final p029IIi.IL1Iii f16824iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public p266.ILil f30986iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public GlideException f16825iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean f16826iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f16827ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final lLi1LL f16828ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public boolean f30987l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public volatile boolean f30988lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final InterfaceC3646ILl f16829lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final AtomicInteger f16830li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public llL1ii f16831i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Ll1 f16832;

    /* JADX INFO: renamed from: l1IIi1丨.lIi丨I$I1I */
    public static class I1I {
        public llL1ii IL1Iii(lL lLVar, boolean z, p266.ILil iLil, llL1ii.IL1Iii iL1Iii) {
            return new llL1ii(lLVar, z, true, iLil, iL1Iii);
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.lIi丨I$IL1Iii */
    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final p184li11.lLi1LL f16833ill;

        public IL1Iii(p184li11.lLi1LL lli1ll) {
            this.f16833ill = lli1ll;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f16833ill.mo14012IiL()) {
                synchronized (lIiI.this) {
                    try {
                        if (lIiI.this.f16828ill.ILil(this.f16833ill)) {
                            lIiI.this.m12834lLi1LL(this.f16833ill);
                        }
                        lIiI.this.m12830L11I();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.lIi丨I$ILil */
    public class ILil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final p184li11.lLi1LL f16835ill;

        public ILil(p184li11.lLi1LL lli1ll) {
            this.f16835ill = lli1ll;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f16835ill.mo14012IiL()) {
                synchronized (lIiI.this) {
                    try {
                        if (lIiI.this.f16828ill.ILil(this.f16835ill)) {
                            lIiI.this.f16831i11i.ILil();
                            lIiI.this.m12831iILLL1(this.f16835ill);
                            lIiI.this.m12833lIlii(this.f16835ill);
                        }
                        lIiI.this.m12830L11I();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.lIi丨I$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final p184li11.lLi1LL f30989IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Executor f30990ILil;

        public boolean equals(Object obj) {
            if (obj instanceof IL) {
                return this.f30989IL1Iii.equals(((IL) obj).f30989IL1Iii);
            }
            return false;
        }

        public int hashCode() {
            return this.f30989IL1Iii.hashCode();
        }

        public IL(p184li11.lLi1LL lli1ll, Executor executor) {
            this.f30989IL1Iii = lli1ll;
            this.f30990ILil = executor;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.lIi丨I$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements Iterable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final List f16837ill;

        public lLi1LL() {
            this(new ArrayList(2));
        }

        public lLi1LL(List list) {
            this.f16837ill = list;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static IL m12836IL(p184li11.lLi1LL lli1ll) {
            return new IL(lli1ll, p048LIl.IL.IL1Iii());
        }

        public lLi1LL I1I() {
            return new lLi1LL(new ArrayList(this.f16837ill));
        }

        public void IL1Iii(p184li11.lLi1LL lli1ll, Executor executor) {
            this.f16837ill.add(new IL(lli1ll, executor));
        }

        public boolean ILil(p184li11.lLi1LL lli1ll) {
            return this.f16837ill.contains(m12836IL(lli1ll));
        }

        public void Ilil(p184li11.lLi1LL lli1ll) {
            this.f16837ill.remove(m12836IL(lli1ll));
        }

        public void clear() {
            this.f16837ill.clear();
        }

        public boolean isEmpty() {
            return this.f16837ill.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f16837ill.iterator();
        }

        public int size() {
            return this.f16837ill.size();
        }
    }

    public lIiI(p029IIi.IL1Iii iL1Iii, p029IIi.IL1Iii iL1Iii2, p029IIi.IL1Iii iL1Iii3, p029IIi.IL1Iii iL1Iii4, InterfaceC3646ILl interfaceC3646ILl, llL1ii.IL1Iii iL1Iii5, Pools.Pool pool) {
        this(iL1Iii, iL1Iii2, iL1Iii3, iL1Iii4, interfaceC3646ILl, iL1Iii5, pool, f30980I1IILIIL);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    private synchronized void m12826llL1ii() {
        if (this.f30986iIilII1 == null) {
            throw new IllegalArgumentException();
        }
        this.f16828ill.clear();
        this.f30986iIilII1 = null;
        this.f16831i11i = null;
        this.f16823LlLiLL = null;
        this.f30981I1 = false;
        this.f30988lL = false;
        this.f16826iiIIi11 = false;
        this.f30987l1Lll = false;
        this.f30982L1iI1.I11L(false);
        this.f30982L1iI1 = null;
        this.f16825iILilI = null;
        this.f16819I = null;
        this.f16822LlIl.release(this);
    }

    @Override // p143l1IIi1.L11I.ILil
    public void I1I(lL lLVar, DataSource dataSource, boolean z) {
        synchronized (this) {
            this.f16823LlLiLL = lLVar;
            this.f16819I = dataSource;
            this.f30987l1Lll = z;
        }
        Lil();
    }

    public synchronized void IL1Iii(p184li11.lLi1LL lli1ll, Executor executor) {
        try {
            this.f16832.I1I();
            this.f16828ill.IL1Iii(lli1ll, executor);
            if (this.f16826iiIIi11) {
                ILL(1);
                executor.execute(new ILil(lli1ll));
            } else if (this.f30981I1) {
                ILL(1);
                executor.execute(new IL1Iii(lli1ll));
            } else {
                ILL.IL1Iii(!this.f30988lL, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void ILL(int i) {
        llL1ii lll1ii;
        ILL.IL1Iii(m12832lIiI(), "Not yet complete!");
        if (this.f16830li11.getAndAdd(i) == 0 && (lll1ii = this.f16831i11i) != null) {
            lll1ii.ILil();
        }
    }

    @Override // p143l1IIi1.L11I.ILil
    public void ILil(GlideException glideException) {
        synchronized (this) {
            this.f16825iILilI = glideException;
        }
        m12827ILl();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m12827ILl() {
        synchronized (this) {
            try {
                this.f16832.I1I();
                if (this.f30988lL) {
                    m12826llL1ii();
                    return;
                }
                if (this.f16828ill.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f30981I1) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f30981I1 = true;
                p266.ILil iLil = this.f30986iIilII1;
                lLi1LL<IL> lli1llI1I = this.f16828ill.I1I();
                ILL(lli1llI1I.size() + 1);
                this.f16829lliiI1.mo12785IL(this, iLil, null);
                for (IL il2 : lli1llI1I) {
                    il2.f30990ILil.execute(new IL1Iii(il2.f30989IL1Iii));
                }
                m12830L11I();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Lil() {
        synchronized (this) {
            try {
                this.f16832.I1I();
                if (this.f30988lL) {
                    this.f16823LlLiLL.recycle();
                    m12826llL1ii();
                    return;
                }
                if (this.f16828ill.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f16826iiIIi11) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f16831i11i = this.f16817IIiI.IL1Iii(this.f16823LlLiLL, this.f30984i1, this.f30986iIilII1, this.f16820L11);
                this.f16826iiIIi11 = true;
                lLi1LL<IL> lli1llI1I = this.f16828ill.I1I();
                ILL(lli1llI1I.size() + 1);
                this.f16829lliiI1.mo12785IL(this, this.f30986iIilII1, this.f16831i11i);
                for (IL il2 : lli1llI1I) {
                    il2.f30990ILil.execute(new ILil(il2.f30989IL1Iii));
                }
                m12830L11I();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public synchronized lIiI m12829Ll1(p266.ILil iLil, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f30986iIilII1 = iLil;
        this.f30984i1 = z;
        this.f16827ili11 = z2;
        this.f16821LIl = z3;
        this.f30985iI = z4;
        return this;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m12830L11I() {
        llL1ii lll1ii;
        synchronized (this) {
            try {
                this.f16832.I1I();
                ILL.IL1Iii(m12832lIiI(), "Not yet complete!");
                int iDecrementAndGet = this.f16830li11.decrementAndGet();
                ILL.IL1Iii(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    lll1ii = this.f16831i11i;
                    m12826llL1ii();
                } else {
                    lll1ii = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lll1ii != null) {
            lll1ii.Ilil();
        }
    }

    public synchronized void iIi1(L11I l11i) {
        try {
            this.f30982L1iI1 = l11i;
            (l11i.m12808L111() ? this.f30983LLL : m12835il()).execute(l11i);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public synchronized void m12833lIlii(p184li11.lLi1LL lli1ll) {
        try {
            this.f16832.I1I();
            this.f16828ill.Ilil(lli1ll);
            if (this.f16828ill.isEmpty()) {
                m12828IiL();
                if (this.f16826iiIIi11 || this.f30981I1) {
                    if (this.f16830li11.get() == 0) {
                        m12826llL1ii();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public lIiI(p029IIi.IL1Iii iL1Iii, p029IIi.IL1Iii iL1Iii2, p029IIi.IL1Iii iL1Iii3, p029IIi.IL1Iii iL1Iii4, InterfaceC3646ILl interfaceC3646ILl, llL1ii.IL1Iii iL1Iii5, Pools.Pool pool, I1I i1i) {
        this.f16828ill = new lLi1LL();
        this.f16832 = Ll1.IL1Iii();
        this.f16830li11 = new AtomicInteger();
        this.f30983LLL = iL1Iii;
        this.f16824iI1iI = iL1Iii2;
        this.f16816I1L11L = iL1Iii3;
        this.f16818ILLIi = iL1Iii4;
        this.f16829lliiI1 = interfaceC3646ILl;
        this.f16820L11 = iL1Iii5;
        this.f16822LlIl = pool;
        this.f16817IIiI = i1i;
    }

    @Override // iI.AbstractC3352il.iILLL1
    public Ll1 Ilil() {
        return this.f16832;
    }

    public boolean LlLI1() {
        return this.f30985iI;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m12831iILLL1(p184li11.lLi1LL lli1ll) {
        try {
            lli1ll.I1I(this.f16831i11i, this.f16819I, this.f30987l1Lll);
        } catch (Throwable th) {
            throw new p143l1IIi1.ILil(th);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m12832lIiI() {
        return this.f30981I1 || this.f16826iiIIi11 || this.f30988lL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m12834lLi1LL(p184li11.lLi1LL lli1ll) {
        try {
            lli1ll.ILil(this.f16825iILilI);
        } catch (Throwable th) {
            throw new p143l1IIi1.ILil(th);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final p029IIi.IL1Iii m12835il() {
        return this.f16827ili11 ? this.f16816I1L11L : this.f16821LIl ? this.f16818ILLIi : this.f16824iI1iI;
    }

    @Override // p143l1IIi1.L11I.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo12822IL(L11I l11i) {
        m12835il().execute(l11i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m12828IiL() {
        if (m12832lIiI()) {
            return;
        }
        this.f30988lL = true;
        this.f30982L1iI1.IL1Iii();
        this.f16829lliiI1.I1I(this, this.f30986iIilII1);
    }
}
