package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LI1 extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20551ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20552Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20553lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34182ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I f20554il;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17357I(int i) {
        return m17358iiIIi11(i, false);
    }

    static {
        iILLl iilll = new iILLl(LI1.class, "expression", I.class, true, true);
        f20552Ll1 = iilll;
        L1l l1l = new L1l(LI1.class, "statements", IlILI.class, true);
        f20553lIiI = l1l;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(LI1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f20551ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17358iiIIi11(int i, boolean z) {
        if (i == 13 && z) {
            return f20551ILl;
        }
        return null;
    }

    public List I1() {
        return this.f34182ILL;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20553lIiI ? I1() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17359LlLiLL() {
        if (this.f20554il == null) {
            synchronized (this) {
                try {
                    if (this.f20554il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20554il = il11ll;
                        m17324LLlI1(il11ll, f20552Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f20554il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17360iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20554il;
        iILLl iilll = f20552Ll1;
        m17310L1l(i2, i, iilll);
        this.f20554il = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 100;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20552Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17359LlLiLL();
        }
        m17360iILilI((I) abstractC3824IiL);
        return null;
    }

    public LI1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20554il = null;
        this.f34182ILL = new AbstractC3824IiL.IL1Iii(f20553lIiI);
        LLL();
        m17306LIl();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17359LlLiLL());
            Ilil(abstractC3828Ll1, this.f34182ILL);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    public final List LL1IL(int i, boolean z) {
        return m17358iiIIi11(i, z);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17357I(i);
    }
}
