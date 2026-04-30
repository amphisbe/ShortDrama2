package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.IiL丨丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IiL extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final iILLl f34145ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20493Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20494il;

    static {
        iILLl iilll = new iILLl(IiL.class, "qualifier", I11IIi.class, false, false);
        f34145ILL = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(IiL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20493Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17274I(int i) {
        return f20493Ll1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I11IIi m17275LlLiLL() {
        return this.f20494il;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17276iiIIi11(I11IIi i11IIi) {
        I11IIi i11IIi2 = this.f20494il;
        iILLl iilll = f34145ILL;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20494il = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 52;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f34145ILL) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17275LlLiLL();
        }
        m17276iiIIi11((I11IIi) abstractC3824IiL);
        return null;
    }

    public IiL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20494il = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17275LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17274I(i);
    }
}
