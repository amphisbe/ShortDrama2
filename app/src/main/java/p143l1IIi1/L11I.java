package p143l1IIi1;

import android.os.Build;
import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.GlideException;
import iI.AbstractC3352il;
import iI.ILL;
import iI.Ll1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p143l1IIi1.C3647il;
import p143l1IIi1.iILLL1;

/* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class L11I implements iILLL1.IL1Iii, Runnable, Comparable, AbstractC3352il.iILLL1 {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f30952I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public Object f30953I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public p266.ILil f16795I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Pools.Pool f16796IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Priority f16797ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public EnumC1087L11I f16798I;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public Thread f30954L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public volatile boolean f30955LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public p266.lLi1LL f16800LIl;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public boolean f30957LiL1;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final lLi1LL f16801LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f16802LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f30958i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public ILil f30959iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public com.bumptech.glide.IL f16803iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f30960iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public volatile boolean f16804iIl1il;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public long f16805iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public IiL f16806iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ILL f16807ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public DataSource f30961ill1LI1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public p266.ILil f30962l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public com.bumptech.glide.load.data.IL f16809lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public p266.ILil f30963lL;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Lil f16811li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public Object f16812i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public volatile p143l1IIi1.iILLL1 f16813i11LL;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final p143l1IIi1.IiL f16808ill = new p143l1IIi1.IiL();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final List f16814 = new ArrayList();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Ll1 f16799L11 = Ll1.IL1Iii();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final IL f16810lliiI1 = new IL();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final iILLL1 f30956LLL = new iILLL1();

    /* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I$I1I */
    public final class I1I implements C3647il.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final DataSource f30964IL1Iii;

        public I1I(DataSource dataSource) {
            this.f30964IL1Iii = dataSource;
        }

        @Override // p143l1IIi1.C3647il.IL1Iii
        public lL IL1Iii(lL lLVar) {
            return L11I.this.m12819lL(this.f30964IL1Iii, lLVar);
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I$ILil */
    public interface ILil {
        void I1I(lL lLVar, DataSource dataSource, boolean z);

        void ILil(GlideException glideException);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        void mo12822IL(L11I l11i);
    }

    /* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public I11li1 f30969I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public p266.ILil f30970IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public p266.IiL f30971ILil;

        public void IL1Iii() {
            this.f30970IL1Iii = null;
            this.f30971ILil = null;
            this.f30969I1I = null;
        }

        public boolean I1I() {
            return this.f30969I1I != null;
        }

        public void ILil(lLi1LL lli1ll, p266.lLi1LL lli1ll2) {
            ILL.IL1Iii("DecodeJob.encode");
            try {
                lli1ll.IL1Iii().ILil(this.f30970IL1Iii, new p143l1IIi1.lLi1LL(this.f30971ILil, this.f30969I1I, lli1ll2));
            } finally {
                this.f30969I1I.m12781lLi1LL();
                ILL.Ilil();
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m12823IL(p266.ILil iLil, p266.IiL iiL, I11li1 i11li1) {
            this.f30970IL1Iii = iLil;
            this.f30971ILil = iiL;
            this.f30969I1I = i11li1;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I$I丨iL, reason: invalid class name */
    public enum IiL {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I$L丨1丨1丨I, reason: invalid class name and collision with other inner class name */
    public enum EnumC1087L11I {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f30972I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f30973IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f30974ILil;

        public synchronized boolean I1I() {
            this.f30972I1I = true;
            return IL1Iii(false);
        }

        public synchronized boolean ILil() {
            this.f30974ILil = true;
            return IL1Iii(false);
        }

        public synchronized void Ilil() {
            this.f30974ILil = false;
            this.f30973IL1Iii = false;
            this.f30972I1I = false;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public synchronized boolean m12824IL(boolean z) {
            this.f30973IL1Iii = true;
            return IL1Iii(z);
        }

        public final boolean IL1Iii(boolean z) {
            return (this.f30972I1I || z || this.f30974ILil) && this.f30973IL1Iii;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {
        p243iILLl.IL1Iii IL1Iii();
    }

    public void IL1Iii() {
        this.f30955LI11 = true;
        p143l1IIi1.iILLL1 iilll1 = this.f16813i11LL;
        if (iilll1 != null) {
            iilll1.cancel();
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public L11I m12805ILl(com.bumptech.glide.IL il2, Object obj, Lil lil, p266.ILil iLil, int i, int i2, Class cls, Class cls2, Priority priority, ILL ill, Map map, boolean z, boolean z2, boolean z3, p266.lLi1LL lli1ll, ILil iLil2, int i3) {
        this.f16808ill.m12797lL(il2, obj, iLil, i, i2, ill, cls, cls2, priority, lli1ll, map, z, z2, this.f16801LlIl);
        this.f16803iI1iI = il2;
        this.f16795I1L11L = iLil;
        this.f16797ILLIi = priority;
        this.f16811li11 = lil;
        this.f30960iIilII1 = i;
        this.f30958i1 = i2;
        this.f16807ili11 = ill;
        this.f30952I1 = z3;
        this.f16800LIl = lli1ll;
        this.f30959iI = iLil2;
        this.f16802LlLiLL = i3;
        this.f16806iiIIi11 = IiL.INITIALIZE;
        this.f16812i11i = obj;
        return this;
    }

    public final void Lil(String str, long j) {
        LlLI1(str, j, null);
    }

    /* JADX INFO: renamed from: l1IIi1丨.L丨1丨1丨I$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final /* synthetic */ int[] f30966I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f30967IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final /* synthetic */ int[] f30968ILil;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f30966I1I = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30966I1I[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC1087L11I.values().length];
            f30968ILil = iArr2;
            try {
                iArr2[EnumC1087L11I.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30968ILil[EnumC1087L11I.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30968ILil[EnumC1087L11I.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30968ILil[EnumC1087L11I.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30968ILil[EnumC1087L11I.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[IiL.values().length];
            f30967IL1Iii = iArr3;
            try {
                iArr3[IiL.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f30967IL1Iii[IiL.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f30967IL1Iii[IiL.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public void I11L(boolean z) {
        if (this.f30956LLL.m12824IL(z)) {
            llliI();
        }
    }

    public final void I11li1() {
        if (this.f30956LLL.I1I()) {
            llliI();
        }
    }

    @Override // p143l1IIi1.iILLL1.IL1Iii
    public void I1I(p266.ILil iLil, Object obj, com.bumptech.glide.load.data.IL il2, DataSource dataSource, p266.ILil iLil2) {
        this.f30963lL = iLil;
        this.f30953I1IILIIL = obj;
        this.f16809lIIiIlL = il2;
        this.f30961ill1LI1l = dataSource;
        this.f30962l1Lll = iLil2;
        this.f30957LiL1 = iLil != this.f16808ill.I1I().get(0);
        if (Thread.currentThread() != this.f30954L1iI1) {
            m12820l(IiL.DECODE_DATA);
            return;
        }
        ILL.IL1Iii("DecodeJob.decodeFromRetrievedData");
        try {
            m12810L11I();
        } finally {
            ILL.Ilil();
        }
    }

    public final EnumC1087L11I ILL(EnumC1087L11I enumC1087L11I) {
        int i = IL1Iii.f30968ILil[enumC1087L11I.ordinal()];
        if (i == 1) {
            return this.f16807ili11.IL1Iii() ? EnumC1087L11I.DATA_CACHE : ILL(EnumC1087L11I.DATA_CACHE);
        }
        if (i == 2) {
            return this.f30952I1 ? EnumC1087L11I.FINISHED : EnumC1087L11I.SOURCE;
        }
        if (i == 3 || i == 4) {
            return EnumC1087L11I.FINISHED;
        }
        if (i == 5) {
            return this.f16807ili11.ILil() ? EnumC1087L11I.RESOURCE_CACHE : ILL(EnumC1087L11I.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC1087L11I);
    }

    @Override // iI.AbstractC3352il.iILLL1
    public Ll1 Ilil() {
        return this.f16799L11;
    }

    @Override // p143l1IIi1.iILLL1.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo12806IL() {
        m12820l(IiL.SWITCH_TO_SOURCE_SERVICE);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final lL m12807IiL(Object obj, DataSource dataSource) {
        return m12811LlLLL(obj, dataSource, this.f16808ill.m12788IiL(obj.getClass()));
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean m12808L111() {
        EnumC1087L11I enumC1087L11IILL = ILL(EnumC1087L11I.INITIALIZE);
        return enumC1087L11IILL == EnumC1087L11I.RESOURCE_CACHE || enumC1087L11IILL == EnumC1087L11I.DATA_CACHE;
    }

    public final void LL1IL() {
        Throwable th;
        this.f16799L11.I1I();
        if (!this.f16804iIl1il) {
            this.f16804iIl1il = true;
            return;
        }
        if (this.f16814.isEmpty()) {
            th = null;
        } else {
            List list = this.f16814;
            th = (Throwable) list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final p266.lLi1LL m12809Ll1(DataSource dataSource) {
        p266.lLi1LL lli1ll = this.f16800LIl;
        if (Build.VERSION.SDK_INT < 26) {
            return lli1ll;
        }
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f16808ill.llliI();
        p266.IL il2 = com.bumptech.glide.load.resource.bitmap.IL1Iii.f4555il;
        Boolean bool = (Boolean) lli1ll.I1I(il2);
        if (bool != null && (!bool.booleanValue() || z)) {
            return lli1ll;
        }
        p266.lLi1LL lli1ll2 = new p266.lLi1LL();
        lli1ll2.m17010IL(this.f16800LIl);
        lli1ll2.m17011lLi1LL(il2, Boolean.valueOf(z));
        return lli1ll2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m12810L11I() {
        lL lLVarM12812iILLL1;
        if (Log.isLoggable("DecodeJob", 2)) {
            LlLI1("Retrieved data", this.f16805iILilI, "data: " + this.f30953I1IILIIL + ", cache key: " + this.f30963lL + ", fetcher: " + this.f16809lIIiIlL);
        }
        try {
            lLVarM12812iILLL1 = m12812iILLL1(this.f16809lIIiIlL, this.f30953I1IILIIL, this.f30961ill1LI1l);
        } catch (GlideException e) {
            e.setLoggingDetails(this.f30962l1Lll, this.f30961ill1LI1l);
            this.f16814.add(e);
            lLVarM12812iILLL1 = null;
        }
        if (lLVarM12812iILLL1 != null) {
            m12815lIlii(lLVarM12812iILLL1, this.f30961ill1LI1l, this.f30957LiL1);
        } else {
            m128211();
        }
    }

    public final void iIlLiL() {
        if (this.f30956LLL.ILil()) {
            llliI();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final lL m12812iILLL1(com.bumptech.glide.load.data.IL il2, Object obj, DataSource dataSource) {
        if (obj == null) {
            il2.ILil();
            return null;
        }
        try {
            long jILil = p048LIl.iILLL1.ILil();
            lL lLVarM12807IiL = m12807IiL(obj, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                Lil("Decoded result " + lLVarM12807IiL, jILil);
            }
            return lLVarM12807IiL;
        } finally {
            il2.ILil();
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final int m12813lIiI() {
        return this.f16797ILLIi.ordinal();
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m12814lIII() {
        int i = IL1Iii.f30967IL1Iii[this.f16806iiIIi11.ordinal()];
        if (i == 1) {
            this.f16798I = ILL(EnumC1087L11I.INITIALIZE);
            this.f16813i11LL = m12818il();
            m128211();
        } else if (i == 2) {
            m128211();
        } else {
            if (i == 3) {
                m12810L11I();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f16806iiIIi11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m12815lIlii(lL lLVar, DataSource dataSource, boolean z) {
        I11li1 i11li1;
        ILL.IL1Iii("DecodeJob.notifyEncodeAndRelease");
        try {
            if (lLVar instanceof lIlii) {
                ((lIlii) lLVar).initialize();
            }
            if (this.f16810lliiI1.I1I()) {
                lLVar = I11li1.I1I(lLVar);
                i11li1 = lLVar;
            } else {
                i11li1 = 0;
            }
            m12816llL1ii(lLVar, dataSource, z);
            this.f16798I = EnumC1087L11I.ENCODE;
            try {
                if (this.f16810lliiI1.I1I()) {
                    this.f16810lliiI1.ILil(this.f16801LlIl, this.f16800LIl);
                }
                iIlLiL();
                ILL.Ilil();
            } finally {
                if (i11li1 != 0) {
                    i11li1.m12781lLi1LL();
                }
            }
        } catch (Throwable th) {
            ILL.Ilil();
            throw th;
        }
    }

    public final void llliI() {
        this.f30956LLL.Ilil();
        this.f16810lliiI1.IL1Iii();
        this.f16808ill.IL1Iii();
        this.f16804iIl1il = false;
        this.f16803iI1iI = null;
        this.f16795I1L11L = null;
        this.f16800LIl = null;
        this.f16797ILLIi = null;
        this.f16811li11 = null;
        this.f30959iI = null;
        this.f16798I = null;
        this.f16813i11LL = null;
        this.f30954L1iI1 = null;
        this.f30963lL = null;
        this.f30953I1IILIIL = null;
        this.f30961ill1LI1l = null;
        this.f16809lIIiIlL = null;
        this.f16805iILilI = 0L;
        this.f30955LI11 = false;
        this.f16812i11i = null;
        this.f16814.clear();
        this.f16796IIiI.release(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        ILL.I1I("DecodeJob#run(reason=%s, model=%s)", this.f16806iiIIi11, this.f16812i11i);
        com.bumptech.glide.load.data.IL il2 = this.f16809lIIiIlL;
        try {
            try {
                try {
                    if (this.f30955LI11) {
                        iIi1();
                        if (il2 != null) {
                            il2.ILil();
                        }
                        ILL.Ilil();
                        return;
                    }
                    m12814lIII();
                    if (il2 != null) {
                        il2.ILil();
                    }
                    ILL.Ilil();
                } catch (p143l1IIi1.ILil e) {
                    throw e;
                }
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Objects.toString(this.f16798I);
                }
                if (this.f16798I != EnumC1087L11I.ENCODE) {
                    this.f16814.add(th);
                    iIi1();
                }
                if (!this.f30955LI11) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (il2 != null) {
                il2.ILil();
            }
            ILL.Ilil();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final p143l1IIi1.iILLL1 m12818il() {
        int i = IL1Iii.f30968ILil[this.f16798I.ordinal()];
        if (i == 1) {
            return new I11L(this.f16808ill, this);
        }
        if (i == 2) {
            return new p143l1IIi1.I1I(this.f16808ill, this);
        }
        if (i == 3) {
            return new C1(this.f16808ill, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f16798I);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m12820l(IiL iiL) {
        this.f16806iiIIi11 = iiL;
        this.f30959iI.mo12822IL(this);
    }

    public L11I(lLi1LL lli1ll, Pools.Pool pool) {
        this.f16801LlIl = lli1ll;
        this.f16796IIiI = pool;
    }

    @Override // p143l1IIi1.iILLL1.IL1Iii
    public void ILil(p266.ILil iLil, Exception exc, com.bumptech.glide.load.data.IL il2, DataSource dataSource) {
        il2.ILil();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(iLil, dataSource, il2.IL1Iii());
        this.f16814.add(glideException);
        if (Thread.currentThread() != this.f30954L1iI1) {
            m12820l(IiL.SWITCH_TO_SOURCE_SERVICE);
        } else {
            m128211();
        }
    }

    public final void LlLI1(String str, long j, String str2) {
        p048LIl.iILLL1.IL1Iii(j);
        Objects.toString(this.f16811li11);
        if (str2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(", ");
            sb.append(str2);
        }
        Thread.currentThread().getName();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final lL m12811LlLLL(Object obj, DataSource dataSource, iIlLiL iillil) {
        p266.lLi1LL lli1llM12809Ll1 = m12809Ll1(dataSource);
        com.bumptech.glide.load.data.lLi1LL lli1llM4218Ll1 = this.f16803iI1iI.m4185L11I().m4218Ll1(obj);
        try {
            return iillil.IL1Iii(lli1llM4218Ll1, lli1llM12809Ll1, this.f30960iIilII1, this.f30958i1, new I1I(dataSource));
        } finally {
            lli1llM4218Ll1.ILil();
        }
    }

    public final void iIi1() {
        LL1IL();
        this.f30959iI.ILil(new GlideException("Failed to load resource", new ArrayList(this.f16814)));
        I11li1();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m12816llL1ii(lL lLVar, DataSource dataSource, boolean z) {
        LL1IL();
        this.f30959iI.I1I(lLVar, dataSource, z);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(L11I l11i) {
        int iM12813lIiI = m12813lIiI() - l11i.m12813lIiI();
        if (iM12813lIiI == 0) {
            return this.f16802LlLiLL - l11i.f16802LlLiLL;
        }
        return iM12813lIiI;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public lL m12819lL(DataSource dataSource, lL lLVar) {
        lL lLVarILil;
        p266.L11I l11i;
        EncodeStrategy encodeStrategyIL1Iii;
        p266.ILil il2;
        Class<?> cls = lLVar.get().getClass();
        p266.IiL iiLM12786ILl = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            p266.L11I l11iIIi1 = this.f16808ill.iIi1(cls);
            l11i = l11iIIi1;
            lLVarILil = l11iIIi1.ILil(this.f16803iI1iI, lLVar, this.f30960iIilII1, this.f30958i1);
        } else {
            lLVarILil = lLVar;
            l11i = null;
        }
        if (!lLVar.equals(lLVarILil)) {
            lLVar.recycle();
        }
        if (this.f16808ill.I11L(lLVarILil)) {
            iiLM12786ILl = this.f16808ill.m12786ILl(lLVarILil);
            encodeStrategyIL1Iii = iiLM12786ILl.IL1Iii(this.f16800LIl);
        } else {
            encodeStrategyIL1Iii = EncodeStrategy.NONE;
        }
        p266.IiL iiL = iiLM12786ILl;
        if (this.f16807ili11.mo12784IL(!this.f16808ill.m12798l(this.f30963lL), dataSource, encodeStrategyIL1Iii)) {
            if (iiL != null) {
                int i = IL1Iii.f30966I1I[encodeStrategyIL1Iii.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        il2 = new llliI(this.f16808ill.ILil(), this.f30963lL, this.f16795I1L11L, this.f30960iIilII1, this.f30958i1, l11i, cls, this.f16800LIl);
                    } else {
                        throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyIL1Iii);
                    }
                } else {
                    il2 = new p143l1IIi1.IL(this.f30963lL, this.f16795I1L11L);
                }
                I11li1 i11li1I1I = I11li1.I1I(lLVarILil);
                this.f16810lliiI1.m12823IL(il2, iiL, i11li1I1I);
                return i11li1I1I;
            }
            throw new Registry.NoResultEncoderAvailableException(lLVarILil.get().getClass());
        }
        return lLVarILil;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m128211() {
        this.f30954L1iI1 = Thread.currentThread();
        this.f16805iILilI = p048LIl.iILLL1.ILil();
        boolean zIL1Iii = false;
        while (!this.f30955LI11 && this.f16813i11LL != null && !(zIL1Iii = this.f16813i11LL.IL1Iii())) {
            this.f16798I = ILL(this.f16798I);
            this.f16813i11LL = m12818il();
            if (this.f16798I == EnumC1087L11I.SOURCE) {
                m12820l(IiL.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f16798I == EnumC1087L11I.FINISHED || this.f30955LI11) && !zIL1Iii) {
            iIi1();
        }
    }
}
