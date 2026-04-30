package p2841;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: renamed from: 丨丨丨1.丨L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3842L extends I11IIi {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20872ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34422Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20873lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I11IIi f34423ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20874Ll1;

    static {
        iILLl iilll = new iILLl(C3842L.class, "qualifier", I11IIi.class, true, true);
        f20873lIiI = iilll;
        iILLl iilll2 = new iILLl(C3842L.class, "name", iL11ll.class, true, false);
        f20872ILl = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(C3842L.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34422Lil = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List L1iI1(int i) {
        return f34422Lil;
    }

    public iL11ll I1() {
        if (this.f20874Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20874Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20874Ll1 = il11ll;
                        m17324LLlI1(il11ll, f20872ILl);
                    }
                } finally {
                }
            }
        }
        return this.f20874Ll1;
    }

    public void l1Lll(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f34423ILL;
        iILLl iilll = f20873lIiI;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f34423ILL = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    public void lL(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20874Ll1;
        iILLl iilll = f20872ILl;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20874Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 40;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public I11IIi m17764i11i() {
        if (this.f34423ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34423ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34423ILL = il11ll;
                        m17324LLlI1(il11ll, f20873lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34423ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20873lIiI) {
            if (z) {
                return m17764i11i();
            }
            l1Lll((I11IIi) abstractC3824IiL);
            return null;
        }
        if (iilll != f20872ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return I1();
        }
        lL((iL11ll) abstractC3824IiL);
        return null;
    }

    public C3842L(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34423ILL = null;
        this.f20874Ll1 = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17764i11i());
            m17303IL(abstractC3828Ll1, I1());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.I11IIi
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public void mo17198LlLiLL(StringBuffer stringBuffer) {
        m17764i11i().mo17198LlLiLL(stringBuffer);
        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
        I1().mo17198LlLiLL(stringBuffer);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return L1iI1(i);
    }
}
