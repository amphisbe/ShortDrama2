package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.iIL丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C3829iIL extends IlILI {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34271Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final L1l f34272LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34273iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final List f20663lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final LilI f20664llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34274ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f20665ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f20666Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20667lIiI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17479iILilI(int i) {
        return I1(i, false);
    }

    static {
        iILLl iilll = new iILLl(C3829iIL.class, "expression", I.class, false, true);
        f34271Lil = iilll;
        L1l l1l = new L1l(C3829iIL.class, "expression", I.class, true);
        f34272LlLI1 = l1l;
        LilI lilI = new LilI(C3829iIL.class, "switchLabeledRule", Boolean.TYPE, true);
        f20664llL1ii = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(C3829iIL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20663lIlii = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(2);
        AbstractC3824IiL.ILL(C3829iIL.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList2);
        f34273iIi1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public static List I1(int i, boolean z) {
        return (i == 13 && z) ? f34273iIi1 : f20663lIlii;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34272LlLI1 ? iI() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean m17480I() {
        return this.f34162IL1Iii.m17262il() ? iI().isEmpty() : m17481LlLiLL() == null;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17481LlLiLL() {
        if (!this.f20665ILl) {
            synchronized (this) {
                try {
                    if (!this.f20665ILl) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34274ILL = il11ll;
                        this.f20665ILl = true;
                        m17324LLlI1(il11ll, f34271Lil);
                    }
                } finally {
                }
            }
        }
        return this.f34274ILL;
    }

    public List iI() {
        if (this.f20667lIiI == null) {
            LLL();
            m17306LIl();
        }
        return this.f20667lIiI;
    }

    @Override // p2841.AbstractC3824IiL
    public final boolean llliI(LilI lilI, boolean z, boolean z2) {
        if (lilI != f20664llL1ii) {
            return super.llliI(lilI, z, z2);
        }
        if (z) {
            return m17482iiIIi11();
        }
        L1iI1(z2);
        return false;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 49;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17483i11i(I i) {
        I i2 = this.f34274ILL;
        iILLl iilll = f34271Lil;
        m17310L1l(i2, i, iilll);
        this.f34274ILL = i;
        this.f20665ILl = true;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f34271Lil) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17481LlLiLL();
        }
        m17483i11i((I) abstractC3824IiL);
        return null;
    }

    public C3829iIL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34274ILL = null;
        this.f20666Ll1 = false;
        this.f20667lIiI = null;
        this.f20665ILl = false;
        if (iL1Iii.m17262il()) {
            this.f20667lIiI = new AbstractC3824IiL.IL1Iii(f34272LlLI1);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.m17262il()) {
                Ilil(abstractC3828Ll1, this.f20667lIiI);
            } else {
                m17303IL(abstractC3828Ll1, m17481LlLiLL());
            }
        }
        abstractC3828Ll1.endVisit(this);
    }

    public void L1iI1(boolean z) {
        LLL();
        m17306LIl();
        LilI lilI = f20664llL1ii;
        m17321iILLl(lilI);
        this.f20666Ll1 = z;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    public final List LL1IL(int i, boolean z) {
        return I1(i, z);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean m17482iiIIi11() {
        LLL();
        m17306LIl();
        return this.f20666Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17479iILilI(i);
    }
}
