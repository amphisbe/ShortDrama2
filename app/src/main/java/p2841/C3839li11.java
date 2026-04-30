package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.l丨丨i11, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3839li11 extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20832ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34393Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20833lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public IlILI f34394ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I f20834Ll1;

    static {
        iILLl iilll = new iILLl(C3839li11.class, "body", IlILI.class, true, true);
        f20833lIiI = iilll;
        iILLl iilll2 = new iILLl(C3839li11.class, "expression", I.class, true, true);
        f20832ILl = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(C3839li11.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34393Lil = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17740I(int i) {
        return f34393Lil;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17741LlLiLL() {
        if (this.f20834Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20834Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20834Ll1 = il11ll;
                        m17324LLlI1(il11ll, f20832ILl);
                    }
                } finally {
                }
            }
        }
        return this.f20834Ll1;
    }

    public IlILI iI() {
        if (this.f34394ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34394ILL == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f34394ILL = llLLL;
                        m17324LLlI1(llLLL, f20833lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34394ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17742iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20834Ll1;
        iILLl iilll = f20832ILl;
        m17310L1l(i2, i, iilll);
        this.f20834Ll1 = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17743iiIIi11(IlILI ilILI) {
        if (ilILI == null) {
            throw new IllegalArgumentException();
        }
        IlILI ilILI2 = this.f34394ILL;
        iILLl iilll = f20833lIiI;
        m17310L1l(ilILI2, ilILI, iilll);
        this.f34394ILL = ilILI;
        m17323(ilILI2, ilILI, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 19;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20833lIiI) {
            if (z) {
                return iI();
            }
            m17743iiIIi11((IlILI) abstractC3824IiL);
            return null;
        }
        if (iilll != f20832ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17741LlLiLL();
        }
        m17742iILilI((I) abstractC3824IiL);
        return null;
    }

    public C3839li11(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34394ILL = null;
        this.f20834Ll1 = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            m17303IL(abstractC3828Ll1, m17741LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17740I(i);
    }
}
