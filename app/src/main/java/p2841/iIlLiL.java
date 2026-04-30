package p2841;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iIlLiL extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20674ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20675Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20676lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34280ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I f20677il;

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 2;
    }

    static {
        iILLl iilll = new iILLl(iIlLiL.class, "array", I.class, true, true);
        f20675Ll1 = iilll;
        iILLl iilll2 = new iILLl(iIlLiL.class, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, I.class, true, true);
        f20676lIiI = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(iIlLiL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f20674ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17493iiIIi11(int i) {
        return f20674ILl;
    }

    public void I1(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34280ILL;
        iILLl iilll = f20676lIiI;
        m17310L1l(i2, i, iilll);
        this.f34280ILL = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public I m17494I() {
        if (this.f34280ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34280ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34280ILL = il11ll;
                        m17324LLlI1(il11ll, f20676lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34280ILL;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17495LlLiLL() {
        if (this.f20677il == null) {
            synchronized (this) {
                try {
                    if (this.f20677il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20677il = il11ll;
                        m17324LLlI1(il11ll, f20675Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f20677il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17496iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20677il;
        iILLl iilll = f20675Ll1;
        m17310L1l(i2, i, iilll);
        this.f20677il = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20675Ll1) {
            if (z) {
                return m17495LlLiLL();
            }
            m17496iILilI((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20676lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17494I();
        }
        I1((I) abstractC3824IiL);
        return null;
    }

    public iIlLiL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20677il = null;
        this.f34280ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17495LlLiLL());
            m17303IL(abstractC3828Ll1, m17494I());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17493iiIIi11(i);
    }
}
