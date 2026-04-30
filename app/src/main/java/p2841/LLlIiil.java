package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LLlIiil extends AbstractC3824IiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20594ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34213Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34214LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20595lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20596llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34215ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20597Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public iL11ll f20598il;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17401I(int i) {
        return (i == 2 || i == 3 || i == 4) ? f34214LlLI1 : f20596llL1ii;
    }

    static {
        L1l l1l = new L1l(LLlIiil.class, "modifiers", lIIiIlL.class, true);
        f20595lIiI = l1l;
        iILLl iilll = new iILLl(LLlIiil.class, "name", iL11ll.class, true, false);
        f20594ILl = iilll;
        L1l l1l2 = new L1l(LLlIiil.class, "typeBounds", LllL.class, false);
        f34213Lil = l1l2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(LLlIiil.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        f34214LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(LLlIiil.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList2);
        f20596llL1ii = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public List I1() {
        return this.f34215ILL;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20595lIiI ? m17402LlLiLL() : l1l == f34213Lil ? I1() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m17402LlLiLL() {
        if (this.f20597Ll1 == null) {
            m17314ili11();
        }
        return this.f20597Ll1;
    }

    public iL11ll iI() {
        if (this.f20598il == null) {
            synchronized (this) {
                try {
                    if (this.f20598il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20598il = il11ll;
                        m17324LLlI1(il11ll, f20594ILl);
                    }
                } finally {
                }
            }
        }
        return this.f20598il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17403iILilI(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20598il;
        iILLl iilll = f20594ILl;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20598il = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final LiL1 m17404iiIIi11() {
        return this.f34162IL1Iii.m17258lLi1LL().iIi1(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 73;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20594ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17403iILilI((iL11ll) abstractC3824IiL);
        return null;
    }

    public LLlIiil(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20598il = null;
        this.f34215ILL = new AbstractC3824IiL.IL1Iii(f34213Lil);
        this.f20597Ll1 = null;
        iIilII1();
        if (iL1Iii.f34137IL1Iii >= 8) {
            this.f20597Ll1 = new AbstractC3824IiL.IL1Iii(f20595lIiI);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii >= 8) {
                Ilil(abstractC3828Ll1, this.f20597Ll1);
            }
            m17303IL(abstractC3828Ll1, iI());
            Ilil(abstractC3828Ll1, this.f34215ILL);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17401I(i);
    }
}
