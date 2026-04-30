package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.Il丨iLL1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IliLL1i extends IL11L {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20507ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20508Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20509lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34152ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20510il;

    static {
        iILLl iilll = new iILLl(IliLL1i.class, "name", I11IIi.class, true, false);
        f20508Ll1 = iilll;
        L1l l1l = new L1l(IliLL1i.class, "implementations", I11IIi.class, false);
        f20509lIiI = l1l;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(IliLL1i.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f20507ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17285I(int i) {
        return f20507ILl;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20509lIiI ? m17286LlLiLL() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m17286LlLiLL() {
        return this.f34152ILL;
    }

    public I11IIi iI() {
        if (this.f20510il == null) {
            synchronized (this) {
                try {
                    if (this.f20510il == null) {
                        m17316l1IIi1();
                        C3842L c3842lLL1IL = this.f34162IL1Iii.LL1IL(new iL11ll(this.f34162IL1Iii), new iL11ll(this.f34162IL1Iii));
                        this.f20510il = c3842lLL1IL;
                        m17324LLlI1(c3842lLL1IL, f20508Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f20510il;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17287iiIIi11(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f20510il;
        iILLl iilll = f20508Ll1;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20510il = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 98;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20508Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17287iiIIi11((I11IIi) abstractC3824IiL);
        return null;
    }

    public IliLL1i(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20510il = null;
        this.f34152ILL = new AbstractC3824IiL.IL1Iii(f20509lIiI);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            Ilil(abstractC3828Ll1, this.f34152ILL);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17285I(i);
    }
}
