package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class lI11lLL extends AbstractC3823ILl {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20781ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34354Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34355LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20782lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I11IIi f34356ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20783Ll1;

    static {
        iILLl iilll = new iILLl(lI11lLL.class, "qualifier", I11IIi.class, true, false);
        f20782lIiI = iilll;
        L1l l1lI1IILIIL = AbstractC3823ILl.I1IILIIL(lI11lLL.class);
        f20781ILl = l1lI1IILIIL;
        iILLl iilll2 = new iILLl(lI11lLL.class, "name", iL11ll.class, true, false);
        f34354Lil = iilll2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(lI11lLL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lI1IILIIL, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34355LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static List m17699i11LL(int i) {
        return f34355LlLI1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20781ILl ? L1iI1() : super.I11L(l1l);
    }

    public void LI11(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f34356ILL;
        iILLl iilll = f20782lIiI;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f34356ILL = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m17700iIl1il(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20783Ll1;
        iILLl iilll = f34354Lil;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20783Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    public iL11ll ill1LI1l() {
        if (this.f20783Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20783Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20783Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34354Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20783Ll1;
    }

    @Override // p2841.AbstractC3823ILl
    public L1l l1Lll() {
        return f20781ILl;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public I11IIi m17701lIIiIlL() {
        if (this.f34356ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34356ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34356ILL = il11ll;
                        m17324LLlI1(il11ll, f20782lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34356ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 88;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20782lIiI) {
            if (z) {
                return m17701lIIiIlL();
            }
            LI11((I11IIi) abstractC3824IiL);
            return null;
        }
        if (iilll != f34354Lil) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return ill1LI1l();
        }
        m17700iIl1il((iL11ll) abstractC3824IiL);
        return null;
    }

    public lI11lLL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34356ILL = null;
        this.f20783Ll1 = null;
        m17314ili11();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17701lIIiIlL());
            Ilil(abstractC3828Ll1, this.f20492il);
            m17303IL(abstractC3828Ll1, ill1LI1l());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public List mo17204lIII(int i) {
        return m17699i11LL(i);
    }
}
