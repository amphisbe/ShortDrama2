package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.丨iIli1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iIli1 extends AbstractC3823ILl {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20884ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34430Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final L1l f20885Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20886lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I11IIi f34431ILL;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static List m17773lIIiIlL(int i) {
        return (i == 2 || i == 3 || i == 4) ? f20884ILl : f34430Lil;
    }

    static {
        L1l l1lI1IILIIL = AbstractC3823ILl.I1IILIIL(iIli1.class);
        f20885Ll1 = l1lI1IILIIL;
        iILLl iilll = new iILLl(iIli1.class, "name", I11IIi.class, true, false);
        f20886lIiI = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(iIli1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20884ILl = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(3);
        AbstractC3824IiL.ILL(iIli1.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1lI1IILIIL, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        f34430Lil = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20885Ll1 ? L1iI1() : super.I11L(l1l);
    }

    public I11IIi ill1LI1l() {
        if (this.f34431ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34431ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34431ILL = il11ll;
                        m17324LLlI1(il11ll, f20886lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34431ILL;
    }

    @Override // p2841.AbstractC3823ILl
    public final L1l l1Lll() {
        return f20885Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 43;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m17774i11LL(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f34431ILL;
        iILLl iilll = f20886lIiI;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f34431ILL = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20886lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return ill1LI1l();
        }
        m17774i11LL((I11IIi) abstractC3824IiL);
        return null;
    }

    public iIli1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34431ILL = null;
    }

    @Override // p2841.LllL
    public boolean I1() {
        m17301ILLIi();
        if (Long.compare(this.f34162IL1Iii.f34138ILL.f33808ILil, 3538944L) < 0) {
            return false;
        }
        if (this.f34431ILL == null) {
            ill1LI1l();
        }
        String strM17197I = this.f34431ILL.m17197I();
        if (strM17197I == null || !strM17197I.equals("var")) {
            return false;
        }
        return true;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii >= 8) {
                Ilil(abstractC3828Ll1, this.f20492il);
            }
            m17303IL(abstractC3828Ll1, ill1LI1l());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17773lIIiIlL(i);
    }
}
