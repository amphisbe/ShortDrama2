package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1LilL extends IL11L {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final iILLl f34114ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20450Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20451il;

    static {
        iILLl iilll = new iILLl(I1LilL.class, "name", I11IIi.class, true, false);
        f34114ILL = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(I1LilL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20450Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17212LlLiLL(int i) {
        return f20450Ll1;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17213I(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f20451il;
        iILLl iilll = f34114ILL;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20451il = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    public I11IIi iI() {
        if (this.f20451il == null) {
            synchronized (this) {
                try {
                    if (this.f20451il == null) {
                        m17316l1IIi1();
                        C3842L c3842lLL1IL = this.f34162IL1Iii.LL1IL(new iL11ll(this.f34162IL1Iii), new iL11ll(this.f34162IL1Iii));
                        this.f20451il = c3842lLL1IL;
                        m17324LLlI1(c3842lLL1IL, f34114ILL);
                    }
                } finally {
                }
            }
        }
        return this.f20451il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 97;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f34114ILL) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17213I((I11IIi) abstractC3824IiL);
        return null;
    }

    public I1LilL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20451il = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17212LlLiLL(i);
    }
}
