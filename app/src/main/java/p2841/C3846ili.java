package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.丨ili丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3846ili extends AbstractC3824IiL implements ill1LI1l {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20900ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34442Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34443LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20901lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public iL11ll f34444ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20902Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20903il;

    static {
        iILLl iilll = new iILLl(C3846ili.class, "qualifier", I11IIi.class, false, false);
        f20901lIiI = iilll;
        iILLl iilll2 = new iILLl(C3846ili.class, "name", iL11ll.class, true, false);
        f20900ILl = iilll2;
        L1l l1l = new L1l(C3846ili.class, "parameters", Li1IL1.class, false);
        f34442Lil = l1l;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(C3846ili.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f34443LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17781iiIIi11(int i) {
        return f34443LlLI1;
    }

    public void I1(I11IIi i11IIi) {
        I11IIi i11IIi2 = this.f20903il;
        iILLl iilll = f20901lIiI;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20903il = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34442Lil ? m17782I() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public List m17782I() {
        return this.f20902Ll1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I11IIi m17783LlLiLL() {
        return this.f20903il;
    }

    public iL11ll iI() {
        if (this.f34444ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34444ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34444ILL = il11ll;
                        m17324LLlI1(il11ll, f20900ILl);
                    }
                } finally {
                }
            }
        }
        return this.f34444ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17784iILilI(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f34444ILL;
        iILLl iilll = f20900ILl;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f34444ILL = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 68;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20901lIiI) {
            if (z) {
                return m17783LlLiLL();
            }
            I1((I11IIi) abstractC3824IiL);
            return null;
        }
        if (iilll != f20900ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17784iILilI((iL11ll) abstractC3824IiL);
        return null;
    }

    public C3846ili(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20903il = null;
        this.f34444ILL = null;
        this.f20902Ll1 = new AbstractC3824IiL.IL1Iii(f34442Lil);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17783LlLiLL());
            m17303IL(abstractC3828Ll1, iI());
            Ilil(abstractC3828Ll1, this.f20902Ll1);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17781iiIIi11(i);
    }
}
