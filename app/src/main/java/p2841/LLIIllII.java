package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LLIIllII extends iliiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20587ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34208Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34209LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20588lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public LllL f34210ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20589Ll1;

    static {
        iILLl iilll = new iILLl(LLIIllII.class, "type", LllL.class, true, false);
        f20588lIiI = iilll;
        L1l l1lM17656I = iliiL.m17656I(LLIIllII.class);
        f20587ILl = l1lM17656I;
        iILLl iilll2 = new iILLl(LLIIllII.class, "name", iL11ll.class, true, false);
        f34208Lil = iilll2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(LLIIllII.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lM17656I, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34209LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static List m17392i11i(int i) {
        return f34209LlLI1;
    }

    public LllL I1() {
        if (this.f34210ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34210ILL == null) {
                        m17316l1IIi1();
                        iIli1 iili1 = new iIli1(this.f34162IL1Iii);
                        this.f34210ILL = iili1;
                        m17324LLlI1(iili1, f20588lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34210ILL;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20587ILl ? l1Lll() : super.I11L(l1l);
    }

    public void L1iI1(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20589Ll1;
        iILLl iilll = f34208Lil;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20589Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public iL11ll m17393iILilI() {
        if (this.f20589Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20589Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20589Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34208Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20589Ll1;
    }

    @Override // p2841.iliiL
    /* JADX INFO: renamed from: iiIIi丨11 */
    public final L1l mo17222iiIIi11() {
        return f20587ILl;
    }

    public List l1Lll() {
        return this.f20734il;
    }

    public void lL(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f34210ILL;
        iILLl iilll = f20588lIiI;
        m17310L1l(lllL2, lllL, iilll);
        this.f34210ILL = lllL;
        m17323(lllL2, lllL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 92;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34208Lil) {
            if (z) {
                return m17393iILilI();
            }
            L1iI1((iL11ll) abstractC3824IiL);
            return null;
        }
        if (iilll != f20588lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return I1();
        }
        lL((LllL) abstractC3824IiL);
        return null;
    }

    public LLIIllII(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34210ILL = null;
        this.f20589Ll1 = null;
        m17314ili11();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, I1());
            Ilil(abstractC3828Ll1, this.f20734il);
            m17303IL(abstractC3828Ll1, m17393iILilI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17392i11i(i);
    }
}
