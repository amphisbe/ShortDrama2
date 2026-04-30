package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILI1Ll extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20486ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20487Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20488lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public LllL f34141ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I f20489il;

    static {
        iILLl iilll = new iILLl(ILI1Ll.class, "leftOperand", I.class, true, true);
        f20487Ll1 = iilll;
        iILLl iilll2 = new iILLl(ILI1Ll.class, "rightOperand", LllL.class, true, true);
        f20488lIiI = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(ILI1Ll.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f20486ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17269iiIIi11(int i) {
        return f20486ILl;
    }

    public void I1(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f34141ILL;
        iILLl iilll = f20488lIiI;
        m17310L1l(lllL2, lllL, iilll);
        this.f34141ILL = lllL;
        m17323(lllL2, lllL, iilll);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public LllL m17270I() {
        if (this.f34141ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34141ILL == null) {
                        m17316l1IIi1();
                        iIli1 iili1 = new iIli1(this.f34162IL1Iii);
                        this.f34141ILL = iili1;
                        m17324LLlI1(iili1, f20488lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34141ILL;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17271LlLiLL() {
        if (this.f20489il == null) {
            synchronized (this) {
                try {
                    if (this.f20489il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20489il = il11ll;
                        m17324LLlI1(il11ll, f20487Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f20489il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17272iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20489il;
        iILLl iilll = f20487Ll1;
        m17310L1l(i2, i, iilll);
        this.f20489il = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 62;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20487Ll1) {
            if (z) {
                return m17271LlLiLL();
            }
            m17272iILilI((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20488lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17270I();
        }
        I1((LllL) abstractC3824IiL);
        return null;
    }

    public ILI1Ll(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20489il = null;
        this.f34141ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17271LlLiLL());
            m17303IL(abstractC3828Ll1, m17270I());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17269iiIIi11(i);
    }
}
