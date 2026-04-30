package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class I1i1LL1 extends iliiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20458ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34123Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34124LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20459lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I11IIi f34125ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20460Ll1;

    static {
        iILLl iilll = new iILLl(I1i1LL1.class, "qualifier", I11IIi.class, false, false);
        f20459lIiI = iilll;
        L1l l1lM17656I = iliiL.m17656I(I1i1LL1.class);
        f20458ILl = l1lM17656I;
        iILLl iilll2 = new iILLl(I1i1LL1.class, "name", iL11ll.class, true, false);
        f34123Lil = iilll2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(I1i1LL1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lM17656I, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34124LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static List m17220i11i(int i) {
        return f34124LlLI1;
    }

    public I11IIi I1() {
        return this.f34125ILL;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20458ILl ? l1Lll() : super.I11L(l1l);
    }

    public void L1iI1(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20460Ll1;
        iILLl iilll = f34123Lil;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20460Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public iL11ll m17221iILilI() {
        if (this.f20460Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20460Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20460Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34123Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20460Ll1;
    }

    @Override // p2841.iliiL
    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final L1l mo17222iiIIi11() {
        return f20458ILl;
    }

    public List l1Lll() {
        return this.f20734il;
    }

    public void lL(I11IIi i11IIi) {
        I11IIi i11IIi2 = this.f34125ILL;
        iILLl iilll = f20459lIiI;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f34125ILL = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 91;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20459lIiI) {
            if (z) {
                return I1();
            }
            lL((I11IIi) abstractC3824IiL);
            return null;
        }
        if (iilll != f34123Lil) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17221iILilI();
        }
        L1iI1((iL11ll) abstractC3824IiL);
        return null;
    }

    public I1i1LL1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34125ILL = null;
        this.f20460Ll1 = null;
        m17314ili11();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, I1());
            Ilil(abstractC3828Ll1, this.f20734il);
            m17303IL(abstractC3828Ll1, m17221iILilI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17220i11i(i);
    }
}
