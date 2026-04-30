package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3831il extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20716ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34303Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20717Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20718lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public lIiI f34304ILL;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17636iILilI(int i) {
        return i == 2 ? f20716ILl : f34303Lil;
    }

    static {
        iILLl iilll = new iILLl(C3831il.class, "typeDeclaration", C3851I.class, true, true);
        f20717Ll1 = iilll;
        iILLl iilll2 = new iILLl(C3831il.class, "declaration", lIiI.class, true, true);
        f20718lIiI = iilll2;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(C3831il.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20716ILl = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(2);
        AbstractC3824IiL.ILL(C3831il.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList2);
        f34303Lil = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public void I1(lIiI liii) {
        if (liii == null) {
            throw new IllegalArgumentException();
        }
        lIiI liii2 = this.f34304ILL;
        iILLl iilllL1iI1 = L1iI1();
        m17310L1l(liii2, liii, iilllL1iI1);
        this.f34304ILL = liii;
        m17323(liii2, liii, iilllL1iI1);
    }

    public lIiI iI() {
        if (this.f34304ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34304ILL == null) {
                        m17316l1IIi1();
                        C3851I c3851i = new C3851I(this.f34162IL1Iii);
                        this.f34304ILL = c3851i;
                        m17324LLlI1(c3851i, L1iI1());
                    }
                } finally {
                }
            }
        }
        return this.f34304ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 56;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20717Ll1) {
            if (z) {
                return m17638LlLiLL();
            }
            m17640i11i((C3851I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20718lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        I1((lIiI) abstractC3824IiL);
        return null;
    }

    public C3831il(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34304ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final C3851I m17637I() {
        m17312iI1iI();
        return (C3851I) iI();
    }

    public final iILLl L1iI1() {
        if (m17309Ll1().IL1Iii() == 2) {
            return f20717Ll1;
        }
        return f20718lIiI;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public C3851I m17638LlLiLL() {
        return m17637I();
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m17639iiIIi11(C3851I c3851i) {
        m17312iI1iI();
        I1(c3851i);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17636iILilI(i);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17640i11i(C3851I c3851i) {
        m17639iiIIi11(c3851i);
    }
}
