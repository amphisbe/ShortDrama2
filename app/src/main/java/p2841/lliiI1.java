package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.l丨liiI1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lliiI1 extends iliiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20829ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20830Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20831lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public LllL f34392ILL;

    static {
        iILLl iilll = new iILLl(lliiI1.class, "type", LllL.class, true, false);
        f20830Ll1 = iilll;
        L1l l1lM17656I = iliiL.m17656I(lliiI1.class);
        f20831lIiI = l1lM17656I;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(lliiI1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lM17656I, arrayList);
        f20829ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List I1(int i) {
        return f20829ILl;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20831lIiI ? L1iI1() : super.I11L(l1l);
    }

    public List L1iI1() {
        return this.f20734il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public LllL m17738iILilI() {
        if (this.f34392ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34392ILL == null) {
                        m17316l1IIi1();
                        iIli1 iili1 = new iIli1(this.f34162IL1Iii);
                        this.f34392ILL = iili1;
                        m17324LLlI1(iili1, f20830Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f34392ILL;
    }

    @Override // p2841.iliiL
    /* JADX INFO: renamed from: iiIIi丨11 */
    public final L1l mo17222iiIIi11() {
        return f20831lIiI;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 89;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17739i11i(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f34392ILL;
        iILLl iilll = f20830Ll1;
        m17310L1l(lllL2, lllL, iilll);
        this.f34392ILL = lllL;
        m17323(lllL2, lllL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20830Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17738iILilI();
        }
        m17739i11i((LllL) abstractC3824IiL);
        return null;
    }

    public lliiI1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34392ILL = null;
        m17314ili11();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17738iILilI());
            Ilil(abstractC3828Ll1, this.f20734il);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return I1(i);
    }
}
