package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.LLi丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LLil extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final iILLl f34212ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20592Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I f20593il;

    static {
        iILLl iilll = new iILLl(LLil.class, "expression", I.class, true, true);
        f34212ILL = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(LLil.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20592Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17398I(int i) {
        return f20592Ll1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17399LlLiLL() {
        if (this.f20593il == null) {
            synchronized (this) {
                try {
                    if (this.f20593il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20593il = il11ll;
                        m17324LLlI1(il11ll, f34212ILL);
                    }
                } finally {
                }
            }
        }
        return this.f20593il;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17400iiIIi11(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20593il;
        iILLl iilll = f34212ILL;
        m17310L1l(i2, i, iilll);
        this.f20593il = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 36;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f34212ILL) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17399LlLiLL();
        }
        m17400iiIIi11((I) abstractC3824IiL);
        return null;
    }

    public LLil(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20593il = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17399LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17398I(i);
    }
}
