package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LIlLi extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20576ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34199Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34200LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final LilI f20577lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34201ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL f20578Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f20579il;

    static {
        LilI lilI = new LilI(LIlLi.class, "parentheses", Boolean.TYPE, true);
        f20577lIiI = lilI;
        L1l l1l = new L1l(LIlLi.class, "parameters", L11LlL.class, true);
        f20576ILl = l1l;
        iILLl iilll = new iILLl(LIlLi.class, "body", AbstractC3824IiL.class, true, true);
        f34199Lil = iilll;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(LIlLi.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f34200LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17381iILilI(int i) {
        return f34200LlLI1;
    }

    public void I1(AbstractC3824IiL abstractC3824IiL) {
        if (!(abstractC3824IiL instanceof I) && !(abstractC3824IiL instanceof LlLLL)) {
            throw new IllegalArgumentException();
        }
        AbstractC3824IiL abstractC3824IiL2 = this.f20578Ll1;
        iILLl iilll = f34199Lil;
        m17310L1l(abstractC3824IiL2, abstractC3824IiL, iilll);
        this.f20578Ll1 = abstractC3824IiL;
        m17323(abstractC3824IiL2, abstractC3824IiL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20576ILl ? m17384iiIIi11() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean m17382I() {
        return this.f20579il;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public AbstractC3824IiL m17383LlLiLL() {
        if (this.f20578Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20578Ll1 == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20578Ll1 = llLLL;
                        m17324LLlI1(llLLL, f34199Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20578Ll1;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public List m17384iiIIi11() {
        return this.f34201ILL;
    }

    @Override // p2841.AbstractC3824IiL
    public final boolean llliI(LilI lilI, boolean z, boolean z2) {
        if (lilI != f20577lIiI) {
            return super.llliI(lilI, z, z2);
        }
        if (z) {
            return m17382I();
        }
        m17385i11i(z2);
        return false;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 86;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17385i11i(boolean z) {
        LilI lilI = f20577lIiI;
        m17321iILLl(lilI);
        this.f20579il = z;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f34199Lil) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17383LlLiLL();
        }
        I1(abstractC3824IiL);
        return null;
    }

    public LIlLi(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20579il = true;
        this.f34201ILL = new AbstractC3824IiL.IL1Iii(f20576ILl);
        this.f20578Ll1 = null;
        m17314ili11();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            Ilil(abstractC3828Ll1, this.f34201ILL);
            m17303IL(abstractC3828Ll1, m17383LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17381iILilI(i);
    }
}
