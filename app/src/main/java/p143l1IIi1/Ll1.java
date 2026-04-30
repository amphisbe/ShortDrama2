package p143l1IIi1;

import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import iI.AbstractC3352il;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p048LIl.ILL;
import p048LIl.iILLL1;
import p143l1IIi1.L11I;
import p143l1IIi1.llL1ii;
import p184li11.lLi1LL;
import p243iILLl.IL1Iii;
import p243iILLl.L11I;

/* JADX INFO: renamed from: l1IIi1丨.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Ll1 implements InterfaceC3646ILl, L11I.IL1Iii, llL1ii.IL1Iii {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final boolean f16787L11I = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final L11I f30934I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iIi1 f30935IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final LlLI1 f30936ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final l f30937Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil f16788IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final p143l1IIi1.IL1Iii f16789IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IL1Iii f16790iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final I1I f16791lLi1LL;

    /* JADX INFO: renamed from: l1IIi1丨.Ll丨1$I1I */
    public static class I1I implements L11I.lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IL1Iii.InterfaceC1139IL1Iii f30938IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public volatile p243iILLl.IL1Iii f30939ILil;

        @Override // p143l1IIi1.L11I.lLi1LL
        public p243iILLl.IL1Iii IL1Iii() {
            if (this.f30939ILil == null) {
                synchronized (this) {
                    try {
                        if (this.f30939ILil == null) {
                            this.f30939ILil = this.f30938IL1Iii.build();
                        }
                        if (this.f30939ILil == null) {
                            this.f30939ILil = new p243iILLl.ILil();
                        }
                    } finally {
                    }
                }
            }
            return this.f30939ILil;
        }

        public I1I(IL1Iii.InterfaceC1139IL1Iii interfaceC1139IL1Iii) {
            this.f30938IL1Iii = interfaceC1139IL1Iii;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.Ll丨1$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final p029IIi.IL1Iii f30944I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final p029IIi.IL1Iii f30945IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final p029IIi.IL1Iii f30946ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final InterfaceC3646ILl f30947Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final p029IIi.IL1Iii f16792IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final Pools.Pool f16793iILLL1 = AbstractC3352il.m9996IL(150, new IL1Iii());

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final llL1ii.IL1Iii f16794lLi1LL;

        /* JADX INFO: renamed from: l1IIi1丨.Ll丨1$ILil$IL1Iii */
        public class IL1Iii implements AbstractC3352il.IL {
            public IL1Iii() {
            }

            @Override // iI.AbstractC3352il.IL
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public lIiI IL1Iii() {
                ILil iLil = ILil.this;
                return new lIiI(iLil.f30945IL1Iii, iLil.f30946ILil, iLil.f30944I1I, iLil.f16792IL, iLil.f30947Ilil, iLil.f16794lLi1LL, iLil.f16793iILLL1);
            }
        }

        public lIiI IL1Iii(p266.ILil iLil, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((lIiI) ILL.m2054IL((lIiI) this.f16793iILLL1.acquire())).m12829Ll1(iLil, z, z2, z3, z4);
        }

        public ILil(p029IIi.IL1Iii iL1Iii, p029IIi.IL1Iii iL1Iii2, p029IIi.IL1Iii iL1Iii3, p029IIi.IL1Iii iL1Iii4, InterfaceC3646ILl interfaceC3646ILl, llL1ii.IL1Iii iL1Iii5) {
            this.f30945IL1Iii = iL1Iii;
            this.f30946ILil = iL1Iii2;
            this.f30944I1I = iL1Iii3;
            this.f16792IL = iL1Iii4;
            this.f30947Ilil = interfaceC3646ILl;
            this.f16794lLi1LL = iL1Iii5;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.Ll丨1$I丨L, reason: invalid class name */
    public class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final lIiI f30950IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final lLi1LL f30951ILil;

        public IL(lLi1LL lli1ll, lIiI liii) {
            this.f30951ILil = lli1ll;
            this.f30950IL1Iii = liii;
        }

        public void IL1Iii() {
            synchronized (Ll1.this) {
                this.f30950IL1Iii.m12833lIlii(this.f30951ILil);
            }
        }
    }

    public Ll1(p243iILLl.L11I l11i, IL1Iii.InterfaceC1139IL1Iii interfaceC1139IL1Iii, p029IIi.IL1Iii iL1Iii, p029IIi.IL1Iii iL1Iii2, p029IIi.IL1Iii iL1Iii3, p029IIi.IL1Iii iL1Iii4, boolean z) {
        this(l11i, interfaceC1139IL1Iii, iL1Iii, iL1Iii2, iL1Iii3, iL1Iii4, null, null, null, null, null, null, z);
    }

    @Override // p143l1IIi1.InterfaceC3646ILl
    public synchronized void I1I(lIiI liii, p266.ILil iLil) {
        this.f30935IL1Iii.m12825IL(iLil, liii);
    }

    @Override // p143l1IIi1.InterfaceC3646ILl
    /* JADX INFO: renamed from: I丨L */
    public synchronized void mo12785IL(lIiI liii, p266.ILil iLil, llL1ii lll1ii) {
        if (lll1ii != null) {
            try {
                if (lll1ii.m12837IL()) {
                    this.f16789IiL.IL1Iii(iLil, lll1ii);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f30935IL1Iii.m12825IL(iLil, liii);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final IL m12801Ll1(com.bumptech.glide.IL il2, Object obj, p266.ILil iLil, int i, int i2, Class cls, Class cls2, Priority priority, ILL ill, Map map, boolean z, boolean z2, p266.lLi1LL lli1ll, boolean z3, boolean z4, boolean z5, boolean z6, lLi1LL lli1ll2, Executor executor, Lil lil, long j) {
        lIiI liiiIL1Iii = this.f30935IL1Iii.IL1Iii(lil, z6);
        if (liiiIL1Iii != null) {
            liiiIL1Iii.IL1Iii(lli1ll2, executor);
            if (f16787L11I) {
                m12799il("Added to existing load", j, lil);
            }
            return new IL(lli1ll2, liiiIL1Iii);
        }
        lIiI liiiIL1Iii2 = this.f16788IL.IL1Iii(lil, z3, z4, z5, z6);
        L11I l11iIL1Iii = this.f16790iILLL1.IL1Iii(il2, obj, lil, iLil, i, i2, cls, cls2, priority, ill, map, z, z2, z6, lli1ll, liiiIL1Iii2);
        this.f30935IL1Iii.I1I(lil, liiiIL1Iii2);
        liiiIL1Iii2.IL1Iii(lli1ll2, executor);
        liiiIL1Iii2.iIi1(l11iIL1Iii);
        if (f16787L11I) {
            m12799il("Started new load", j, lil);
        }
        return new IL(lli1ll2, liiiIL1Iii2);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final llL1ii m12802L11I(Lil lil, boolean z, long j) {
        if (!z) {
            return null;
        }
        llL1ii lll1iiM12803iILLL1 = m12803iILLL1(lil);
        if (lll1iiM12803iILLL1 != null) {
            if (f16787L11I) {
                m12799il("Loaded resource from active resources", j, lil);
            }
            return lll1iiM12803iILLL1;
        }
        llL1ii lll1iiM12800IiL = m12800IiL(lil);
        if (lll1iiM12800IiL == null) {
            return null;
        }
        if (f16787L11I) {
            m12799il("Loaded resource from cache", j, lil);
        }
        return lll1iiM12800IiL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL m12804lLi1LL(com.bumptech.glide.IL il2, Object obj, p266.ILil iLil, int i, int i2, Class cls, Class cls2, Priority priority, ILL ill, Map map, boolean z, boolean z2, p266.lLi1LL lli1ll, boolean z3, boolean z4, boolean z5, boolean z6, lLi1LL lli1ll2, Executor executor) {
        long jILil = f16787L11I ? iILLL1.ILil() : 0L;
        Lil lilIL1Iii = this.f30936ILil.IL1Iii(obj, iLil, i, i2, map, cls, cls2, lli1ll);
        synchronized (this) {
            try {
                llL1ii lll1iiM12802L11I = m12802L11I(lilIL1Iii, z3, jILil);
                if (lll1iiM12802L11I == null) {
                    return m12801Ll1(il2, obj, iLil, i, i2, cls, cls2, priority, ill, map, z, z2, lli1ll, z3, z4, z5, z6, lli1ll2, executor, lilIL1Iii, jILil);
                }
                lli1ll2.I1I(lll1iiM12802L11I, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.Ll丨1$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f30940I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final L11I.lLi1LL f30941IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Pools.Pool f30942ILil = AbstractC3352il.m9996IL(150, new C1086IL1Iii());

        /* JADX INFO: renamed from: l1IIi1丨.Ll丨1$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1086IL1Iii implements AbstractC3352il.IL {
            public C1086IL1Iii() {
            }

            @Override // iI.AbstractC3352il.IL
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public L11I IL1Iii() {
                IL1Iii iL1Iii = IL1Iii.this;
                return new L11I(iL1Iii.f30941IL1Iii, iL1Iii.f30942ILil);
            }
        }

        public L11I IL1Iii(com.bumptech.glide.IL il2, Object obj, Lil lil, p266.ILil iLil, int i, int i2, Class cls, Class cls2, Priority priority, ILL ill, Map map, boolean z, boolean z2, boolean z3, p266.lLi1LL lli1ll, L11I.ILil iLil2) {
            L11I l11i = (L11I) ILL.m2054IL((L11I) this.f30942ILil.acquire());
            int i3 = this.f30940I1I;
            this.f30940I1I = i3 + 1;
            return l11i.m12805ILl(il2, obj, lil, iLil, i, i2, cls, cls2, priority, ill, map, z, z2, z3, lli1ll, iLil2, i3);
        }

        public IL1Iii(L11I.lLi1LL lli1ll) {
            this.f30941IL1Iii = lli1ll;
        }
    }

    public Ll1(p243iILLl.L11I l11i, IL1Iii.InterfaceC1139IL1Iii interfaceC1139IL1Iii, p029IIi.IL1Iii iL1Iii, p029IIi.IL1Iii iL1Iii2, p029IIi.IL1Iii iL1Iii3, p029IIi.IL1Iii iL1Iii4, iIi1 iii1, LlLI1 llLI1, p143l1IIi1.IL1Iii iL1Iii5, ILil iLil, IL1Iii iL1Iii6, l lVar, boolean z) {
        this.f30934I1I = l11i;
        I1I i1i = new I1I(interfaceC1139IL1Iii);
        this.f16791lLi1LL = i1i;
        p143l1IIi1.IL1Iii iL1Iii7 = iL1Iii5 == null ? new p143l1IIi1.IL1Iii(z) : iL1Iii5;
        this.f16789IiL = iL1Iii7;
        iL1Iii7.m12783lLi1LL(this);
        this.f30936ILil = llLI1 == null ? new LlLI1() : llLI1;
        this.f30935IL1Iii = iii1 == null ? new iIi1() : iii1;
        this.f16788IL = iLil == null ? new ILil(iL1Iii, iL1Iii2, iL1Iii3, iL1Iii4, this, this) : iLil;
        this.f16790iILLL1 = iL1Iii6 == null ? new IL1Iii(i1i) : iL1Iii6;
        this.f30937Ilil = lVar == null ? new l() : lVar;
        l11i.Ilil(this);
    }

    @Override // p143l1IIi1.llL1ii.IL1Iii
    public void IL1Iii(p266.ILil iLil, llL1ii lll1ii) {
        this.f16789IiL.m12782IL(iLil);
        if (lll1ii.m12837IL()) {
            this.f30934I1I.I1I(iLil, lll1ii);
        } else {
            this.f30937Ilil.IL1Iii(lll1ii, false);
        }
    }

    public void ILL(lL lLVar) {
        if (!(lLVar instanceof llL1ii)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((llL1ii) lLVar).Ilil();
    }

    @Override // p243iILLl.L11I.IL1Iii
    public void ILil(lL lLVar) {
        this.f30937Ilil.IL1Iii(lLVar, true);
    }

    public final llL1ii Ilil(p266.ILil iLil) {
        lL lLVarMo16371IL = this.f30934I1I.mo16371IL(iLil);
        if (lLVarMo16371IL == null) {
            return null;
        }
        return lLVarMo16371IL instanceof llL1ii ? (llL1ii) lLVarMo16371IL : new llL1ii(lLVarMo16371IL, true, true, iLil, this);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final llL1ii m12803iILLL1(p266.ILil iLil) {
        llL1ii lll1iiIlil = this.f16789IiL.Ilil(iLil);
        if (lll1iiIlil != null) {
            lll1iiIlil.ILil();
        }
        return lll1iiIlil;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m12799il(String str, long j, p266.ILil iLil) {
        iILLL1.IL1Iii(j);
        Objects.toString(iLil);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final llL1ii m12800IiL(p266.ILil iLil) {
        llL1ii lll1iiIlil = Ilil(iLil);
        if (lll1iiIlil != null) {
            lll1iiIlil.ILil();
            this.f16789IiL.IL1Iii(iLil, lll1iiIlil);
        }
        return lll1iiIlil;
    }
}
