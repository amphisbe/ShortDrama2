package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.lL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3838lL extends IlILI {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34375Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final iILLl f34376LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34377iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final iILLl f20808lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final L1l f20809llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34378ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IlILI f20810ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I f20811Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20812lIiI;

    static {
        L1l l1l = new L1l(C3838lL.class, "initializers", I.class, true);
        f34375Lil = l1l;
        iILLl iilll = new iILLl(C3838lL.class, "expression", I.class, false, true);
        f34376LlLI1 = iilll;
        L1l l1l2 = new L1l(C3838lL.class, "updaters", I.class, true);
        f20809llL1ii = l1l2;
        iILLl iilll2 = new iILLl(C3838lL.class, "body", IlILI.class, true, true);
        f20808lIlii = iilll2;
        ArrayList arrayList = new ArrayList(5);
        AbstractC3824IiL.ILL(C3838lL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34377iIi1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17723iiIIi11(int i) {
        return f34377iIi1;
    }

    public void I1(I i) {
        I i2 = this.f20811Ll1;
        iILLl iilll = f34376LlLI1;
        m17310L1l(i2, i, iilll);
        this.f20811Ll1 = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34375Lil ? m17724I() : l1l == f20809llL1ii ? m17727i11i() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public List m17724I() {
        return this.f34378ILL;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17725LlLiLL() {
        return this.f20811Ll1;
    }

    public IlILI iI() {
        if (this.f20810ILl == null) {
            synchronized (this) {
                try {
                    if (this.f20810ILl == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20810ILl = llLLL;
                        m17324LLlI1(llLLL, f20808lIlii);
                    }
                } finally {
                }
            }
        }
        return this.f20810ILl;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17726iILilI(IlILI ilILI) {
        if (ilILI == null) {
            throw new IllegalArgumentException();
        }
        IlILI ilILI2 = this.f20810ILl;
        iILLl iilll = f20808lIlii;
        m17310L1l(ilILI2, ilILI, iilll);
        this.f20810ILl = ilILI;
        m17323(ilILI2, ilILI, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 24;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public List m17727i11i() {
        return this.f20812lIiI;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34376LlLI1) {
            if (z) {
                return m17725LlLiLL();
            }
            I1((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20808lIlii) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17726iILilI((IlILI) abstractC3824IiL);
        return null;
    }

    public C3838lL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34378ILL = new AbstractC3824IiL.IL1Iii(f34375Lil);
        this.f20811Ll1 = null;
        this.f20812lIiI = new AbstractC3824IiL.IL1Iii(f20809llL1ii);
        this.f20810ILl = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            Ilil(abstractC3828Ll1, this.f34378ILL);
            m17303IL(abstractC3828Ll1, m17725LlLiLL());
            Ilil(abstractC3828Ll1, this.f20812lIiI);
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17723iiIIi11(i);
    }
}
