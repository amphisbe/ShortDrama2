package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lIlii extends LL1IL {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final List f34370I11li1;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final iILLl f34371LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final iILLl f34372iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final iILLl f34373iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final iILLl f20804lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final L1l f20805llL1ii;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public iL11ll f20806ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public I f34374Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public LllL f20807lIiI;

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: 丨i1丨1i */
    public final LilI mo17351i11i() {
        return null;
    }

    static {
        iILLl iilllM17390iiIIi11 = LL1IL.m17390iiIIi11(lIlii.class);
        f34371LlLI1 = iilllM17390iiIIi11;
        L1l l1lI1 = LL1IL.I1(lIlii.class);
        f20805llL1ii = l1lI1;
        iILLl iilll = new iILLl(lIlii.class, "type", LllL.class, true, false);
        f20804lIlii = iilll;
        iILLl iilll2 = new iILLl(lIlii.class, "name", iL11ll.class, true, false);
        f34372iIi1 = iilll2;
        iILLl iilll3 = new iILLl(lIlii.class, "default", I.class, false, true);
        f34373iIlLiL = iilll3;
        ArrayList arrayList = new ArrayList(6);
        AbstractC3824IiL.ILL(lIlii.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllM17390iiIIi11, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lI1, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll3, arrayList);
        f34370I11li1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public static List m17720iIl1il(int i) {
        return f34370I11li1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20805llL1ii ? l1Lll() : super.I11L(l1l);
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: I丨 */
    public final iILLl mo17347I() {
        return f34371LlLI1;
    }

    public iIl1il LI11() {
        return this.f34162IL1Iii.m17258lLi1LL().ILL(this);
    }

    public void LL(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f20807lIiI;
        iILLl iilll = f20804lIlii;
        m17310L1l(lllL2, lllL, iilll);
        this.f20807lIiI = lllL;
        m17323(lllL2, lllL, iilll);
    }

    public void LiL1(I i) {
        I i2 = this.f34374Lil;
        iILLl iilll = f34373iIlLiL;
        m17310L1l(i2, i, iilll);
        this.f34374Lil = i;
        m17323(i2, i, iilll);
    }

    public void Liil1L1l(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20806ILl;
        iILLl iilll = f34372iIi1;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20806ILl = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public final L1l mo17349iILilI() {
        return f20805llL1ii;
    }

    public I ill1LI1l() {
        return this.f34374Lil;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public iL11ll m17721lIIiIlL() {
        if (this.f20806ILl == null) {
            synchronized (this) {
                try {
                    if (this.f20806ILl == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20806ILl = il11ll;
                        m17324LLlI1(il11ll, f34372iIi1);
                    }
                } finally {
                }
            }
        }
        return this.f20806ILl;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 82;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public LllL m17722i11LL() {
        if (this.f20807lIiI == null) {
            synchronized (this) {
                try {
                    if (this.f20807lIiI == null) {
                        m17316l1IIi1();
                        LIIlL lIIlLM17255lIII = this.f34162IL1Iii.m17255lIII(LIIlL.f20564Ll1);
                        this.f20807lIiI = lIIlLM17255lIII;
                        m17324LLlI1(lIIlLM17255lIII, f20804lIlii);
                    }
                } finally {
                }
            }
        }
        return this.f20807lIiI;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34371LlLI1) {
            if (z) {
                return iI();
            }
            I1IILIIL((C1iIl) abstractC3824IiL);
            return null;
        }
        if (iilll == f20804lIlii) {
            if (z) {
                return m17722i11LL();
            }
            LL((LllL) abstractC3824IiL);
            return null;
        }
        if (iilll == f34372iIi1) {
            if (z) {
                return m17721lIIiIlL();
            }
            Liil1L1l((iL11ll) abstractC3824IiL);
            return null;
        }
        if (iilll != f34373iIlLiL) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return ill1LI1l();
        }
        LiL1((I) abstractC3824IiL);
        return null;
    }

    public lIlii(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20807lIiI = null;
        this.f20806ILl = null;
        this.f34374Lil = null;
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            Ilil(abstractC3828Ll1, this.f20585Ll1);
            m17303IL(abstractC3828Ll1, m17722i11LL());
            m17303IL(abstractC3828Ll1, m17721lIIiIlL());
            m17303IL(abstractC3828Ll1, ill1LI1l());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17720iIl1il(i);
    }
}
