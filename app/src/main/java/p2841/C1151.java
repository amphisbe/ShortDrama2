package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1151 extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20920ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20921Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20922lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34456ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LllL f20923il;

    static {
        iILLl iilll = new iILLl(C1151.class, "type", LllL.class, true, false);
        f20921Ll1 = iilll;
        iILLl iilll2 = new iILLl(C1151.class, "expression", I.class, true, true);
        f20922lIiI = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(C1151.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f20920ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17797iiIIi11(int i) {
        return f20920ILl;
    }

    public void I1(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f20923il;
        iILLl iilll = f20921Ll1;
        m17310L1l(lllL2, lllL, iilll);
        this.f20923il = lllL;
        m17323(lllL2, lllL, iilll);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public LllL m17798I() {
        if (this.f20923il == null) {
            synchronized (this) {
                try {
                    if (this.f20923il == null) {
                        m17316l1IIi1();
                        LIIlL lIIlLM17255lIII = this.f34162IL1Iii.m17255lIII(LIIlL.f20564Ll1);
                        this.f20923il = lIIlLM17255lIII;
                        m17324LLlI1(lIIlLM17255lIII, f20921Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f20923il;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17799LlLiLL() {
        if (this.f34456ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34456ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34456ILL = il11ll;
                        m17324LLlI1(il11ll, f20922lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34456ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17800iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34456ILL;
        iILLl iilll = f20922lIiI;
        m17310L1l(i2, i, iilll);
        this.f34456ILL = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 11;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20922lIiI) {
            if (z) {
                return m17799LlLiLL();
            }
            m17800iILilI((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20921Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17798I();
        }
        I1((LllL) abstractC3824IiL);
        return null;
    }

    public C1151(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20923il = null;
        this.f34456ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17798I());
            m17303IL(abstractC3828Ll1, m17799LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17797iiIIi11(i);
    }
}
