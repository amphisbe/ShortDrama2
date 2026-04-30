package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.LI1丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LI1l extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20555ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34183Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20556lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34184ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IlILI f20557Ll1;

    static {
        iILLl iilll = new iILLl(LI1l.class, "expression", I.class, true, true);
        f20556lIiI = iilll;
        iILLl iilll2 = new iILLl(LI1l.class, "body", IlILI.class, true, true);
        f20555ILl = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(LI1l.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34183Lil = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17361I(int i) {
        return f34183Lil;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17362LlLiLL() {
        if (this.f34184ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34184ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34184ILL = il11ll;
                        m17324LLlI1(il11ll, f20556lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34184ILL;
    }

    public IlILI iI() {
        if (this.f20557Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20557Ll1 == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20557Ll1 = llLLL;
                        m17324LLlI1(llLLL, f20555ILl);
                    }
                } finally {
                }
            }
        }
        return this.f20557Ll1;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17363iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34184ILL;
        iILLl iilll = f20556lIiI;
        m17310L1l(i2, i, iilll);
        this.f34184ILL = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17364iiIIi11(IlILI ilILI) {
        if (ilILI == null) {
            throw new IllegalArgumentException();
        }
        IlILI ilILI2 = this.f20557Ll1;
        iILLl iilll = f20555ILl;
        m17310L1l(ilILI2, ilILI, iilll);
        this.f20557Ll1 = ilILI;
        m17323(ilILI2, ilILI, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 61;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20556lIiI) {
            if (z) {
                return m17362LlLiLL();
            }
            m17363iILilI((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20555ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17364iiIIi11((IlILI) abstractC3824IiL);
        return null;
    }

    public LI1l(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34184ILL = null;
        this.f20557Ll1 = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17362LlLiLL());
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17361I(i);
    }
}
