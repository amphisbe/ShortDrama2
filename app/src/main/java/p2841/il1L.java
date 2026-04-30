package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.il1L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class il1L extends IlILI {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final LilI f34305Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final L1l f34306LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34307iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final List f34308iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final L1l f20719lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final iILLl f20720llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34309ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20721ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f20722Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public LllL f20723lIiI;

    public static List I1(int i) {
        return i == 2 ? f34307iIi1 : f34308iIlLiL;
    }

    static {
        LilI lilI = new LilI(il1L.class, "modifiers", Integer.TYPE, true);
        f34305Lil = lilI;
        L1l l1l = new L1l(il1L.class, "modifiers", lIIiIlL.class, true);
        f34306LlLI1 = l1l;
        iILLl iilll = new iILLl(il1L.class, "type", LllL.class, true, false);
        f20720llL1ii = iilll;
        L1l l1l2 = new L1l(il1L.class, "fragments", lIiILl1.class, true);
        f20719lIlii = l1l2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(il1L.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        f34307iIi1 = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(il1L.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList2);
        f34308iIlLiL = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34306LlLI1 ? m17643iILilI() : l1l == f20719lIlii ? iI() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public LllL m17641I() {
        if (this.f20723lIiI == null) {
            synchronized (this) {
                try {
                    if (this.f20723lIiI == null) {
                        m17316l1IIi1();
                        LIIlL lIIlLM17255lIII = this.f34162IL1Iii.m17255lIII(LIIlL.f20564Ll1);
                        this.f20723lIiI = lIIlLM17255lIII;
                        m17324LLlI1(lIIlLM17255lIII, f20720llL1ii);
                    }
                } finally {
                }
            }
        }
        return this.f20723lIiI;
    }

    public void L1iI1(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f20723lIiI;
        iILLl iilll = f20720llL1ii;
        m17310L1l(lllL2, lllL, iilll);
        this.f20723lIiI = lllL;
        m17323(lllL2, lllL, iilll);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int m17642LlLiLL() {
        if (this.f34309ILL == null) {
            return this.f20722Ll1;
        }
        int iIL1Iii = 0;
        for (Object obj : m17643iILilI()) {
            if (obj instanceof IIi1II) {
                iIL1Iii |= ((IIi1II) obj).iI().IL1Iii();
            }
        }
        return iIL1Iii;
    }

    public List iI() {
        return this.f20721ILl;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public List m17643iILilI() {
        if (this.f34309ILL == null) {
            iIilII1();
        }
        return this.f34309ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 60;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20720llL1ii) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17641I();
        }
        L1iI1((LllL) abstractC3824IiL);
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public final int mo173251(LilI lilI, boolean z, int i) {
        if (lilI != f34305Lil) {
            return super.mo173251(lilI, z, i);
        }
        if (z) {
            return m17642LlLiLL();
        }
        m17645i11i(i);
        return 0;
    }

    public il1L(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34309ILL = null;
        this.f20722Ll1 = 0;
        this.f20723lIiI = null;
        this.f20721ILl = new AbstractC3824IiL.IL1Iii(f20719lIlii);
        if (iL1Iii.f34137IL1Iii >= 3) {
            this.f34309ILL = new AbstractC3824IiL.IL1Iii(f34306LlLI1);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                Ilil(abstractC3828Ll1, this.f34309ILL);
            }
            m17303IL(abstractC3828Ll1, m17641I());
            Ilil(abstractC3828Ll1, this.f20721ILl);
        }
        abstractC3828Ll1.endVisit(this);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m17644iiIIi11(int i) {
        m17312iI1iI();
        LilI lilI = f34305Lil;
        m17321iILLl(lilI);
        this.f20722Ll1 = i;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return I1(i);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17645i11i(int i) {
        m17644iiIIi11(i);
    }
}
