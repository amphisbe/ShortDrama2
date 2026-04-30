package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.丨丨l丨1L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C3854l1L extends LllL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20947ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34478Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20948lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public LllL f34479ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20949Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f20950il;

    static {
        iILLl iilll = new iILLl(C3854l1L.class, "type", LllL.class, true, true);
        f20948lIiI = iilll;
        L1l l1l = new L1l(C3854l1L.class, "typeArguments", LllL.class, true);
        f20947ILl = l1l;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(C3854l1L.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f34478Lil = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List lL(int i) {
        return f34478Lil;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20947ILl ? I1IILIIL() : super.I11L(l1l);
    }

    public List I1IILIIL() {
        return this.f20949Ll1;
    }

    public LllL L1iI1() {
        if (this.f34479ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34479ILL == null) {
                        m17316l1IIi1();
                        iIli1 iili1 = new iIli1(this.f34162IL1Iii);
                        this.f34479ILL = iili1;
                        m17324LLlI1(iili1, f20948lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34479ILL;
    }

    public void l1Lll(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f34479ILL;
        iILLl iilll = f20948lIiI;
        m17310L1l(lllL2, lllL, iilll);
        this.f34479ILL = lllL;
        m17323(lllL2, lllL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 74;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20948lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return L1iI1();
        }
        l1Lll((LllL) abstractC3824IiL);
        return null;
    }

    public C3854l1L(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34479ILL = null;
        this.f20949Ll1 = new AbstractC3824IiL.IL1Iii(f20947ILl);
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, L1iI1());
            Ilil(abstractC3828Ll1, this.f20949Ll1);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return lL(i);
    }
}
