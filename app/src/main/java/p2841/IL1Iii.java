package p2841;

import LlILli11.iILLL1;
import com.smartdigimkt.f3.b;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p259llii.L111;
import p2841.LIIlL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f34136I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f34137IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public L111 f34138ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f34139ILil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final Class[] f20478lIiI = {IL1Iii.class};

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Map f20477ILl = m17235IiL();

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static Map f34135Lil = Ilil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f20479IL = 0;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f34140Ilil = 0;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C3833iLI f20484lLi1LL = new C3833iLI();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Object f20483iILLL1 = new Object();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long f20480IiL = 0;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f20482L11I = 0;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C38551 f20485il = new C38551();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Object[] f20481Ll1 = {this};

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public I11IIi m17249L11I(String[] strArr) {
        int length = strArr.length;
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll = new iL11ll(this);
        il11ll.m17619i11i(strArr[0]);
        int i = 1;
        I11IIi i11IIiLL1IL = il11ll;
        while (i < length) {
            iL11ll il11ll2 = new iL11ll(this);
            il11ll2.m17619i11i(strArr[i]);
            i++;
            i11IIiLL1IL = LL1IL(i11IIiLL1IL, il11ll2);
        }
        return i11IIiLL1IL;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public I11IIi m17250LlLLL(String[] strArr) {
        int length = strArr.length;
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIiM17244L111 = m17244L111(strArr[0]);
        for (int i = 1; i < length; i++) {
            i11IIiM17244L111 = LL1IL(i11IIiM17244L111, m17244L111(strArr[i]));
        }
        return i11IIiM17244L111;
    }

    public IL1Iii(int i, boolean z) {
        this.f34139ILil = z;
        if (i == 2 || i == 3) {
            this.f34137IL1Iii = i;
            this.f34138ILL = new L111(true, true, false, 3080192L, 3211264L, null, null, true, false);
            return;
        }
        if (i == 4) {
            this.f34137IL1Iii = i;
            this.f34138ILL = new L111(true, true, false, 3342336L, 3342336L, null, null, true, false);
            return;
        }
        switch (i) {
            case 8:
                this.f34137IL1Iii = i;
                this.f34138ILL = new L111(true, true, false, 3407872L, 3407872L, null, null, true, false);
                return;
            case 9:
                this.f34137IL1Iii = i;
                this.f34138ILL = new L111(true, true, false, 3473408L, 3473408L, null, null, true, false);
                return;
            case 10:
                this.f34137IL1Iii = i;
                this.f34138ILL = new L111(true, true, false, 3538944L, 3538944L, null, null, true, false);
                return;
            case 11:
                this.f34137IL1Iii = i;
                long jIL1Iii = iILLL1.IL1Iii(55);
                this.f34138ILL = new L111(true, true, false, jIL1Iii, jIL1Iii, null, null, true, false);
                return;
            case 12:
                this.f34137IL1Iii = i;
                long jIL1Iii2 = iILLL1.IL1Iii(56);
                this.f34138ILL = new L111(true, true, false, jIL1Iii2, jIL1Iii2, null, null, true, z);
                return;
            case 13:
                this.f34137IL1Iii = i;
                long jIL1Iii3 = iILLL1.IL1Iii(57);
                this.f34138ILL = new L111(true, true, false, jIL1Iii3, jIL1Iii3, null, null, true, z);
                return;
            default:
                throw new IllegalArgumentException("Unsupported JLS level");
        }
    }

    public static Map Ilil() {
        HashMap map = new HashMap();
        map.put(null, 2);
        map.put("1.2", 2);
        map.put("1.3", 3);
        map.put("1.4", 4);
        map.put("1.5", 4);
        map.put("1.6", 4);
        map.put("1.7", 4);
        map.put("1.8", 8);
        map.put(b.j, 9);
        map.put("10", 10);
        map.put("11", 11);
        map.put("12", 12);
        map.put("13", 13);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Map m17235IiL() {
        HashMap map = new HashMap();
        map.put(null, 3014656L);
        map.put("1.2", 3014656L);
        map.put("1.3", 3080192L);
        map.put("1.4", 3145728L);
        map.put("1.5", 3211264L);
        map.put("1.6", 3276800L);
        map.put("1.7", 3342336L);
        map.put("1.8", 3407872L);
        map.put(b.j, 3473408L);
        map.put("10", 3538944L);
        map.put("11", 3604480L);
        map.put("12", 3670016L);
        map.put("13", 3735552L);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static IL1Iii m17236lIiI(int i, boolean z) {
        return new IL1Iii(i, z);
    }

    public IillIi I11L() {
        return new IillIi(this);
    }

    public iI1LI I11li1() {
        return new iI1LI(this);
    }

    public AbstractC3824IiL I1I(Class cls) {
        if (cls == null) {
            throw new IllegalArgumentException();
        }
        try {
            return (AbstractC3824IiL) cls.getDeclaredConstructor(f20478lIiI).newInstance(this.f20481Ll1);
        } catch (IllegalAccessException e) {
            e = e;
            throw new IllegalArgumentException(e);
        } catch (InstantiationException e2) {
            e = e2;
            throw new IllegalArgumentException(e);
        } catch (NoSuchMethodException e3) {
            e = e3;
            throw new IllegalArgumentException(e);
        } catch (InvocationTargetException e4) {
            throw new IllegalArgumentException(e4.getCause());
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m17238IIiI(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, IlLLl ilLLl) {
        synchronized (this.f20483iILLL1) {
            try {
                if (this.f34140Ilil > 0) {
                    return;
                }
                m17242IL();
                try {
                    this.f20484lLi1LL.m17679lLi1LL(abstractC3824IiL, abstractC3824IiL2, ilLLl);
                } finally {
                    m17251iI1iI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int IL1Iii() {
        return this.f34137IL1Iii;
    }

    public long ILL() {
        return this.f20480IiL;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m17239ILLIi(C38551 c38551) {
        if (c38551 == null) {
            throw new IllegalArgumentException();
        }
        this.f20485il = c38551;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public llL1ii m17240ILl() {
        return new llL1ii(this);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public C38491 m17241IIi() {
        return new C38491(this);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m17242IL() {
        synchronized (this.f20483iILLL1) {
            this.f34140Ilil++;
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m17243L11(AbstractC3824IiL abstractC3824IiL, LilI lilI) {
        synchronized (this.f20483iILLL1) {
            try {
                if (this.f34140Ilil > 0) {
                    return;
                }
                m17242IL();
                try {
                    this.f20484lLi1LL.m17676IL(abstractC3824IiL, lilI);
                } finally {
                    m17251iI1iI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public iL11ll m17244L111(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll = new iL11ll(this);
        il11ll.l1Lll(str);
        return il11ll;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m17245LIll(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, IlLLl ilLLl) {
        synchronized (this.f20483iILLL1) {
            try {
                if (this.f34140Ilil > 0) {
                    return;
                }
                m17242IL();
                try {
                    this.f20484lLi1LL.IL1Iii(abstractC3824IiL, abstractC3824IiL2, ilLLl);
                } finally {
                    m17251iI1iI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C3842L LL1IL(I11IIi i11IIi, iL11ll il11ll) {
        C3842L c3842l = new C3842L(this);
        c3842l.l1Lll(i11IIi);
        c3842l.lL(il11ll);
        return c3842l;
    }

    public void LLL(AbstractC3824IiL abstractC3824IiL, LilI lilI) {
        synchronized (this.f20483iILLL1) {
            try {
                if (this.f34140Ilil > 0) {
                    return;
                }
                m17242IL();
                try {
                    this.f20484lLi1LL.m17677IiL(abstractC3824IiL, lilI);
                } finally {
                    m17251iI1iI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public I11L Lil(LllL lllL) {
        if (this.f34137IL1Iii < 8) {
            I11L i11l = new I11L(this);
            m17237I1L11L(i11l, lllL);
            return i11l;
        }
        if (lllL.iI()) {
            throw new IllegalArgumentException();
        }
        I11L i11l2 = new I11L(this);
        i11l2.LI11(lllL);
        return i11l2;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m17246LlIl(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, IlLLl ilLLl) {
        synchronized (this.f20483iILLL1) {
            try {
                if (this.f34140Ilil > 0) {
                    return;
                }
                m17242IL();
                try {
                    this.f20484lLi1LL.Ilil(abstractC3824IiL, abstractC3824IiL2, ilLLl);
                } finally {
                    m17251iI1iI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public I11L LlLI1(LllL lllL, int i) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        if (i < 0 || i > 255) {
            throw new IllegalArgumentException();
        }
        if (this.f34137IL1Iii < 8) {
            if (i < 1) {
                throw new IllegalArgumentException();
            }
            I11L i11l = new I11L(this);
            m17237I1L11L(i11l, lllL);
            for (int i2 = 2; i2 <= i; i2++) {
                i11l = Lil(i11l);
            }
            return i11l;
        }
        if (lllL.iI()) {
            throw new IllegalArgumentException();
        }
        I11L i11l2 = new I11L(this, 0);
        i11l2.LI11(lllL);
        for (int i3 = 0; i3 < i; i3++) {
            i11l2.L1iI1().add(new ILLIi(this));
        }
        return i11l2;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m17247Ll1() {
        if (this.f34140Ilil > 0) {
            return;
        }
        this.f20480IiL++;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public C3851I m17248L1l() {
        C3851I c3851i = new C3851I(this);
        c3851i.LIlLi(false);
        return c3851i;
    }

    public void i1(long j) {
        this.f20482L11I = j;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m17251iI1iI() {
        synchronized (this.f20483iILLL1) {
            this.f34140Ilil--;
        }
    }

    public ILLIi iIi1() {
        return new ILLIi(this);
    }

    public void iIilII1(int i) {
        this.f34136I1I = i | this.f34136I1I;
    }

    public iILilI iIlLiL(I i) {
        iILilI iilili = new iILilI(this);
        iilili.m17618I(i);
        return iilili;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m17252iILLL1() {
        return this.f20479IL;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m17253ill(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, IlLLl ilLLl) {
        synchronized (this.f20483iILLL1) {
            try {
                if (this.f34140Ilil > 0) {
                    return;
                }
                m17242IL();
                try {
                    this.f20484lLi1LL.ILil(abstractC3824IiL, abstractC3824IiL2, ilLLl);
                } finally {
                    m17251iI1iI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public Ili m17254l1IIi1() {
        return new Ili(this);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public LIIlL m17255lIII(LIIlL.IL1Iii iL1Iii) {
        LIIlL lIIlL = new LIIlL(this);
        lIIlL.m17372i11LL(iL1Iii);
        return lIIlL;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public C3832ill m17256lIlii() {
        return new C3832ill(this);
    }

    public IlILil llI() {
        return new IlILil(this);
    }

    public C3846ili llliI() {
        return new C3846ili(this);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public LlLLL m17257llL1ii() {
        return new LlLLL(this);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C38551 m17258lLi1LL() {
        return this.f20485il;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m17259lliiI1(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, AbstractC3824IiL abstractC3824IiL3, IlLLl ilLLl) {
        synchronized (this.f20483iILLL1) {
            try {
                if (this.f34140Ilil > 0) {
                    return;
                }
                m17242IL();
                try {
                    this.f20484lLi1LL.m17678iILLL1(abstractC3824IiL, abstractC3824IiL2, abstractC3824IiL3, ilLLl);
                } finally {
                    m17251iI1iI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m17260li11(int i) {
        this.f20479IL = i;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public lIiILl1 m17261iILLl() {
        return new lIiILl1(this);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m17262il() {
        return this.f34137IL1Iii == 13 && this.f34139ILil;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public iILiiLl m17263lL() {
        return new iILiiLl(this);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public Li1IL1 m17264l() {
        return new Li1IL1(this);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public C3835l11 m17265() {
        return new C3835l11(this);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public iIli1 m17266LLlI1(I11IIi i11IIi) {
        iIli1 iili1 = new iIli1(this);
        iili1.m17774i11LL(i11IIi);
        return iili1;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public L1li1 m172671() {
        return new L1li1(this);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m17268(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, AbstractC3824IiL abstractC3824IiL3, IlLLl ilLLl) {
        synchronized (this.f20483iILLL1) {
            try {
                if (this.f34140Ilil > 0) {
                    return;
                }
                m17242IL();
                try {
                    this.f20484lLi1LL.I1I(abstractC3824IiL, abstractC3824IiL2, abstractC3824IiL3, ilLLl);
                } finally {
                    m17251iI1iI();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m17237I1L11L(I11L i11l, LllL lllL) {
        i11l.m17202iIl1il(lllL);
    }

    public AbstractC3824IiL ILil(int i) {
        return I1I(AbstractC3824IiL.m17296L111(i));
    }
}
