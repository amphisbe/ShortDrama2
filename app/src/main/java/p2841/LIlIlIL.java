package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LIlIlIL extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20572ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20573Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20574lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public iL11ll f34198ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20575il;

    static {
        iILLl iilll = new iILLl(LIlIlIL.class, "qualifier", I11IIi.class, false, false);
        f20573Ll1 = iilll;
        iILLl iilll2 = new iILLl(LIlIlIL.class, "name", iL11ll.class, true, false);
        f20574lIiI = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(LIlIlIL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f20572ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17377iiIIi11(int i) {
        return f20572ILl;
    }

    public void I1(I11IIi i11IIi) {
        I11IIi i11IIi2 = this.f20575il;
        iILLl iilll = f20573Ll1;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20575il = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public I11IIi m17378I() {
        return this.f20575il;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public iL11ll m17379LlLiLL() {
        if (this.f34198ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34198ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34198ILL = il11ll;
                        m17324LLlI1(il11ll, f20574lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34198ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17380iILilI(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f34198ILL;
        iILLl iilll = f20574lIiI;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f34198ILL = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 47;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20573Ll1) {
            if (z) {
                return m17378I();
            }
            I1((I11IIi) abstractC3824IiL);
            return null;
        }
        if (iilll != f20574lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17379LlLiLL();
        }
        m17380iILilI((iL11ll) abstractC3824IiL);
        return null;
    }

    public LIlIlIL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20575il = null;
        this.f34198ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17378I());
            m17303IL(abstractC3828Ll1, m17379LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17377iiIIi11(i);
    }
}
