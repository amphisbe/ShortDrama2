package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lILi1lLl extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final LilI f20790ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34362Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final iILLl f34363LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34364iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final List f20791lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final L1l f20792llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f34365ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public LllL f20793Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20794lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20795il;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static List m17711i11i(int i) {
        return i == 2 ? f20791lIlii : f34364iIi1;
    }

    static {
        LilI lilI = new LilI(lILi1lLl.class, "modifiers", Integer.TYPE, true);
        f20790ILl = lilI;
        L1l l1l = new L1l(lILi1lLl.class, "modifiers", lIIiIlL.class, true);
        f34362Lil = l1l;
        iILLl iilll = new iILLl(lILi1lLl.class, "type", LllL.class, true, false);
        f34363LlLI1 = iilll;
        L1l l1l2 = new L1l(lILi1lLl.class, "fragments", lIiILl1.class, true);
        f20792llL1ii = l1l2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(lILi1lLl.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        f20791lIlii = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(lILi1lLl.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList2);
        f34364iIi1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public List I1() {
        if (this.f20795il == null) {
            iIilII1();
        }
        return this.f20795il;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34362Lil ? I1() : l1l == f20792llL1ii ? m17713LlLiLL() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int m17712I() {
        if (this.f20795il == null) {
            return this.f34365ILL;
        }
        int iIL1Iii = 0;
        for (Object obj : I1()) {
            if (obj instanceof IIi1II) {
                iIL1Iii |= ((IIi1II) obj).iI().IL1Iii();
            }
        }
        return iIL1Iii;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m17713LlLiLL() {
        return this.f20794lIiI;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public LllL m17715iiIIi11() {
        if (this.f20793Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20793Ll1 == null) {
                        m17316l1IIi1();
                        LIIlL lIIlLM17255lIII = this.f34162IL1Iii.m17255lIII(LIIlL.f20564Ll1);
                        this.f20793Ll1 = lIIlLM17255lIII;
                        m17324LLlI1(lIIlLM17255lIII, f34363LlLI1);
                    }
                } finally {
                }
            }
        }
        return this.f20793Ll1;
    }

    public void lL(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f20793Ll1;
        iILLl iilll = f34363LlLI1;
        m17310L1l(lllL2, lllL, iilll);
        this.f20793Ll1 = lllL;
        m17323(lllL2, lllL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 58;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f34363LlLI1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17715iiIIi11();
        }
        lL((LllL) abstractC3824IiL);
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public final int mo173251(LilI lilI, boolean z, int i) {
        if (lilI != f20790ILl) {
            return super.mo173251(lilI, z, i);
        }
        if (z) {
            return m17712I();
        }
        L1iI1(i);
        return 0;
    }

    public lILi1lLl(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20795il = null;
        this.f34365ILL = 0;
        this.f20793Ll1 = null;
        this.f20794lIiI = new AbstractC3824IiL.IL1Iii(f20792llL1ii);
        if (iL1Iii.f34137IL1Iii >= 3) {
            this.f20795il = new AbstractC3824IiL.IL1Iii(f34362Lil);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                Ilil(abstractC3828Ll1, this.f20795il);
            }
            m17303IL(abstractC3828Ll1, m17715iiIIi11());
            Ilil(abstractC3828Ll1, this.f20794lIiI);
        }
        abstractC3828Ll1.endVisit(this);
    }

    public void L1iI1(int i) {
        m17714iILilI(i);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m17714iILilI(int i) {
        m17312iI1iI();
        LilI lilI = f20790ILl;
        m17321iILLl(lilI);
        this.f34365ILL = i;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17711i11i(i);
    }
}
