package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.i丨1I1I1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class i1I1I1l extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20746ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34325Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final iILLl f34326LlLI1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20747llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34327ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IlILI f20748Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IlILI f20749lIiI;

    static {
        iILLl iilll = new iILLl(i1I1I1l.class, "expression", I.class, true, true);
        f20746ILl = iilll;
        iILLl iilll2 = new iILLl(i1I1I1l.class, "thenStatement", IlILI.class, true, true);
        f34325Lil = iilll2;
        iILLl iilll3 = new iILLl(i1I1I1l.class, "elseStatement", IlILI.class, false, true);
        f34326LlLI1 = iilll3;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(i1I1I1l.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll3, arrayList);
        f20747llL1ii = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17666iiIIi11(int i) {
        return f20747llL1ii;
    }

    public void I1(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34327ILL;
        iILLl iilll = f20746ILl;
        m17310L1l(i2, i, iilll);
        this.f34327ILL = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IlILI m17667I() {
        if (this.f20748Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20748Ll1 == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20748Ll1 = llLLL;
                        m17324LLlI1(llLLL, f34325Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20748Ll1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17668LlLiLL() {
        if (this.f34327ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34327ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34327ILL = il11ll;
                        m17324LLlI1(il11ll, f20746ILl);
                    }
                } finally {
                }
            }
        }
        return this.f34327ILL;
    }

    public IlILI iI() {
        return this.f20749lIiI;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17669iILilI(IlILI ilILI) {
        IlILI ilILI2 = this.f20749lIiI;
        iILLl iilll = f34326LlLI1;
        m17310L1l(ilILI2, ilILI, iilll);
        this.f20749lIiI = ilILI;
        m17323(ilILI2, ilILI, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 25;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17670i11i(IlILI ilILI) {
        if (ilILI == null) {
            throw new IllegalArgumentException();
        }
        IlILI ilILI2 = this.f20748Ll1;
        iILLl iilll = f34325Lil;
        m17310L1l(ilILI2, ilILI, iilll);
        this.f20748Ll1 = ilILI;
        m17323(ilILI2, ilILI, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20746ILl) {
            if (z) {
                return m17668LlLiLL();
            }
            I1((I) abstractC3824IiL);
            return null;
        }
        if (iilll == f34325Lil) {
            if (z) {
                return m17667I();
            }
            m17670i11i((IlILI) abstractC3824IiL);
            return null;
        }
        if (iilll != f34326LlLI1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17669iILilI((IlILI) abstractC3824IiL);
        return null;
    }

    public i1I1I1l(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34327ILL = null;
        this.f20748Ll1 = null;
        this.f20749lIiI = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17668LlLiLL());
            m17303IL(abstractC3828Ll1, m17667I());
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17666iiIIi11(i);
    }
}
