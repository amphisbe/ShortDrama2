package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.iiIIi丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iiIIi11 extends iliiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20703ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34297Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34298LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20704lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34299ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20705Ll1;

    static {
        iILLl iilll = new iILLl(iiIIi11.class, "expression", I.class, true, true);
        f20704lIiI = iilll;
        L1l l1lM17656I = iliiL.m17656I(iiIIi11.class);
        f20703ILl = l1lM17656I;
        iILLl iilll2 = new iILLl(iiIIi11.class, "name", iL11ll.class, true, false);
        f34297Lil = iilll2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(iiIIi11.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lM17656I, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34298LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static List m17625i11i(int i) {
        return f34298LlLI1;
    }

    public iL11ll I1() {
        if (this.f20705Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20705Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20705Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34297Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20705Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20703ILl ? l1Lll() : super.I11L(l1l);
    }

    public void L1iI1(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34299ILL;
        iILLl iilll = f20704lIiI;
        m17310L1l(i2, i, iilll);
        this.f34299ILL = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public I m17626iILilI() {
        if (this.f34299ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34299ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34299ILL = il11ll;
                        m17324LLlI1(il11ll, f20704lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34299ILL;
    }

    @Override // p2841.iliiL
    /* JADX INFO: renamed from: iiIIi丨11 */
    public final L1l mo17222iiIIi11() {
        return f20703ILl;
    }

    public List l1Lll() {
        return this.f20734il;
    }

    public void lL(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20705Ll1;
        iILLl iilll = f34297Lil;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20705Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 90;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34297Lil) {
            if (z) {
                return I1();
            }
            lL((iL11ll) abstractC3824IiL);
            return null;
        }
        if (iilll != f20704lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17626iILilI();
        }
        L1iI1((I) abstractC3824IiL);
        return null;
    }

    public iiIIi11(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34299ILL = null;
        this.f20705Ll1 = null;
        m17314ili11();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17626iILilI());
            Ilil(abstractC3828Ll1, this.f20734il);
            m17303IL(abstractC3828Ll1, I1());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17625i11i(i);
    }
}
