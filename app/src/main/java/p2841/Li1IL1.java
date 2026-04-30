package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.Li1丨IL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Li1IL1 extends AbstractC3824IiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final LilI f20603ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34224Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34225LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20604lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20605llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f34226ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20606Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LllL f20607il;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17407iiIIi11(int i) {
        return i == 2 ? f34225LlLI1 : f20605llL1ii;
    }

    static {
        iILLl iilll = new iILLl(Li1IL1.class, "type", LllL.class, true, false);
        f20604lIiI = iilll;
        LilI lilI = new LilI(Li1IL1.class, "varargs", Boolean.TYPE, true);
        f20603ILl = lilI;
        iILLl iilll2 = new iILLl(Li1IL1.class, "name", iL11ll.class, false, false);
        f34224Lil = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(Li1IL1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34225LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(3);
        AbstractC3824IiL.ILL(Li1IL1.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList2);
        f20605llL1ii = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public void I1(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f20607il;
        iILLl iilll = f20604lIiI;
        m17310L1l(lllL2, lllL, iilll);
        this.f20607il = lllL;
        m17323(lllL2, lllL, iilll);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public LllL m17409LlLiLL() {
        if (this.f20607il == null) {
            synchronized (this) {
                try {
                    if (this.f20607il == null) {
                        m17316l1IIi1();
                        LIIlL lIIlLM17255lIII = this.f34162IL1Iii.m17255lIII(LIIlL.f20564Ll1);
                        this.f20607il = lIIlLM17255lIII;
                        m17324LLlI1(lIIlLM17255lIII, f20604lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f20607il;
    }

    public iL11ll iI() {
        return this.f20606Ll1;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17410iILilI(iL11ll il11ll) {
        iL11ll il11ll2 = this.f20606Ll1;
        iILLl iilll = f34224Lil;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20606Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final boolean llliI(LilI lilI, boolean z, boolean z2) {
        if (lilI != f20603ILl) {
            return super.llliI(lilI, z, z2);
        }
        if (z) {
            return m17408I();
        }
        m17411i11i(z2);
        return false;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 69;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20604lIiI) {
            if (z) {
                return m17409LlLiLL();
            }
            I1((LllL) abstractC3824IiL);
            return null;
        }
        if (iilll != f34224Lil) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17410iILilI((iL11ll) abstractC3824IiL);
        return null;
    }

    public Li1IL1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20607il = null;
        this.f34226ILL = false;
        this.f20606Ll1 = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17409LlLiLL());
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean m17408I() {
        iIilII1();
        return this.f34226ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17407iiIIi11(i);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17411i11i(boolean z) {
        iIilII1();
        LilI lilI = f20603ILl;
        m17321iILLl(lilI);
        this.f34226ILL = z;
        llI(lilI);
    }
}
