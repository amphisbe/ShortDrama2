package p2841;

import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.iLiLI丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3830iLiLI extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20697ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34293Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final iILLl f34294LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34295iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final List f20698lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final L1l f20699llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34296ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20700Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20701lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I f20702il;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17620iILilI(int i) {
        return i == 2 ? f20698lIlii : f34295iIi1;
    }

    static {
        iILLl iilll = new iILLl(C3830iLiLI.class, "expression", I.class, false, true);
        f20697ILl = iilll;
        L1l l1l = new L1l(C3830iLiLI.class, "typeArguments", LllL.class, false);
        f34293Lil = l1l;
        iILLl iilll2 = new iILLl(C3830iLiLI.class, "name", iL11ll.class, true, false);
        f34294LlLI1 = iilll2;
        L1l l1l2 = new L1l(C3830iLiLI.class, TJAdUnitConstants.String.ARGUMENTS, I.class, true);
        f20699llL1ii = l1l2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(C3830iLiLI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        f20698lIlii = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(5);
        AbstractC3824IiL.ILL(C3830iLiLI.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList2);
        f34295iIi1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public void I1(I i) {
        I i2 = this.f20702il;
        iILLl iilll = f20697ILl;
        m17310L1l(i2, i, iilll);
        this.f20702il = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20699llL1ii ? m17622LlLiLL() : l1l == f34293Lil ? L1iI1() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public I m17621I() {
        return this.f20702il;
    }

    public List L1iI1() {
        if (this.f34296ILL == null) {
            iIilII1();
        }
        return this.f34296ILL;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m17622LlLiLL() {
        return this.f20701lIiI;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public iL11ll m17623iiIIi11() {
        if (this.f20700Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20700Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20700Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34294LlLI1);
                    }
                } finally {
                }
            }
        }
        return this.f20700Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 32;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17624i11i(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20700Ll1;
        iILLl iilll = f34294LlLI1;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20700Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34294LlLI1) {
            if (z) {
                return m17623iiIIi11();
            }
            m17624i11i((iL11ll) abstractC3824IiL);
            return null;
        }
        if (iilll != f20697ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17621I();
        }
        I1((I) abstractC3824IiL);
        return null;
    }

    public C3830iLiLI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20702il = null;
        this.f34296ILL = null;
        this.f20700Ll1 = null;
        this.f20701lIiI = new AbstractC3824IiL.IL1Iii(f20699llL1ii);
        if (iL1Iii.f34137IL1Iii >= 3) {
            this.f34296ILL = new AbstractC3824IiL.IL1Iii(f34293Lil);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17621I());
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                Ilil(abstractC3828Ll1, this.f34296ILL);
            }
            m17303IL(abstractC3828Ll1, m17623iiIIi11());
            Ilil(abstractC3828Ll1, this.f20701lIiI);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17620iILilI(i);
    }
}
