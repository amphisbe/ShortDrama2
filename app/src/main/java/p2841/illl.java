package p2841;

import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class illl extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20728ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34313Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final iILLl f34314LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34315iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final List f20729lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final L1l f20730llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34316ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20731Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20732lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20733il;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17651iILilI(int i) {
        return i == 2 ? f20729lIlii : f34315iIi1;
    }

    static {
        iILLl iilll = new iILLl(illl.class, "qualifier", I11IIi.class, false, false);
        f20728ILl = iilll;
        L1l l1l = new L1l(illl.class, "typeArguments", LllL.class, false);
        f34313Lil = l1l;
        iILLl iilll2 = new iILLl(illl.class, "name", iL11ll.class, true, false);
        f34314LlLI1 = iilll2;
        L1l l1l2 = new L1l(illl.class, TJAdUnitConstants.String.ARGUMENTS, I.class, true);
        f20730llL1ii = l1l2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(illl.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        f20729lIlii = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(5);
        AbstractC3824IiL.ILL(illl.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList2);
        f34315iIi1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public void I1(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20731Ll1;
        iILLl iilll = f34314LlLI1;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20731Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20730llL1ii ? m17653LlLiLL() : l1l == f34313Lil ? L1iI1() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public iL11ll m17652I() {
        if (this.f20731Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20731Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20731Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34314LlLI1);
                    }
                } finally {
                }
            }
        }
        return this.f20731Ll1;
    }

    public List L1iI1() {
        if (this.f34316ILL == null) {
            iIilII1();
        }
        return this.f34316ILL;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m17653LlLiLL() {
        return this.f20732lIiI;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public I11IIi m17654iiIIi11() {
        return this.f20733il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 48;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17655i11i(I11IIi i11IIi) {
        I11IIi i11IIi2 = this.f20733il;
        iILLl iilll = f20728ILl;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20733il = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20728ILl) {
            if (z) {
                return m17654iiIIi11();
            }
            m17655i11i((I11IIi) abstractC3824IiL);
            return null;
        }
        if (iilll != f34314LlLI1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17652I();
        }
        I1((iL11ll) abstractC3824IiL);
        return null;
    }

    public illl(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20733il = null;
        this.f34316ILL = null;
        this.f20731Ll1 = null;
        this.f20732lIiI = new AbstractC3824IiL.IL1Iii(f20730llL1ii);
        if (iL1Iii.f34137IL1Iii >= 3) {
            this.f34316ILL = new AbstractC3824IiL.IL1Iii(f34313Lil);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17654iiIIi11());
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                Ilil(abstractC3828Ll1, this.f34316ILL);
            }
            m17303IL(abstractC3828Ll1, m17652I());
            Ilil(abstractC3828Ll1, this.f20732lIiI);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17651iILilI(i);
    }
}
