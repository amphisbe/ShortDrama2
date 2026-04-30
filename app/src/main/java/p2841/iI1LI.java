package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.iI丨1LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iI1LI extends AbstractC3824IiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final LilI f20678ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final LilI f34281Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34282LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20679lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20680llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f34283ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f20681Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20682il;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17497iiIIi11(int i) {
        return i == 2 ? f34282LlLI1 : f20680llL1ii;
    }

    static {
        iILLl iilll = new iILLl(iI1LI.class, "name", I11IIi.class, true, false);
        f20679lIiI = iilll;
        Class cls = Boolean.TYPE;
        LilI lilI = new LilI(iI1LI.class, "onDemand", cls, true);
        f20678ILl = lilI;
        LilI lilI2 = new LilI(iI1LI.class, "static", cls, true);
        f34281Lil = lilI2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(iI1LI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f34282LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(iI1LI.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(lilI2, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList2);
        f20680llL1ii = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public void I1(boolean z) {
        LilI lilI = f20678ILl;
        m17321iILLl(lilI);
        this.f34283ILL = z;
        llI(lilI);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean m17499LlLiLL() {
        return this.f34283ILL;
    }

    public I11IIi iI() {
        if (this.f20682il == null) {
            synchronized (this) {
                try {
                    if (this.f20682il == null) {
                        m17316l1IIi1();
                        C3842L c3842lLL1IL = this.f34162IL1Iii.LL1IL(new iL11ll(this.f34162IL1Iii), new iL11ll(this.f34162IL1Iii));
                        this.f20682il = c3842lLL1IL;
                        m17324LLlI1(c3842lLL1IL, f20679lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f20682il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17500iILilI(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f20682il;
        iILLl iilll = f20679lIiI;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20682il = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final boolean llliI(LilI lilI, boolean z, boolean z2) {
        if (lilI == f20678ILl) {
            if (z) {
                return m17499LlLiLL();
            }
            I1(z2);
            return false;
        }
        if (lilI != f34281Lil) {
            return super.llliI(lilI, z, z2);
        }
        if (z) {
            return m17498I();
        }
        m17501i11i(z2);
        return false;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 26;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20679lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17500iILilI((I11IIi) abstractC3824IiL);
        return null;
    }

    public iI1LI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20682il = null;
        this.f34283ILL = false;
        this.f20681Ll1 = false;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean m17498I() {
        iIilII1();
        return this.f20681Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17497iiIIi11(i);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17501i11i(boolean z) {
        iIilII1();
        LilI lilI = f34281Lil;
        m17321iILLl(lilI);
        this.f20681Ll1 = z;
        llI(lilI);
    }
}
