package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lIlIl extends llI11I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20801ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20802Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20803lIiI;

    static {
        iILLl iilllI1 = llI11I.I1(lIlIl.class);
        f20802Ll1 = iilllI1;
        L1l l1lM17789iiIIi11 = llI11I.m17789iiIIi11(lIlIl.class);
        f20803lIiI = l1lM17789iiIIi11;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(lIlIl.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllI1, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lM17789iiIIi11, arrayList);
        f20801ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List lL(int i) {
        return f20801ILl;
    }

    @Override // p2841.llI11I
    /* JADX INFO: renamed from: I丨 */
    public final L1l mo17424I() {
        return f20803lIiI;
    }

    @Override // p2841.llI11I
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public final iILLl mo17425iILilI() {
        return f20802Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 96;
    }

    public lIlIl(IL1Iii iL1Iii) {
        super(iL1Iii);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        iI(abstractC3828Ll1.visit(this), abstractC3828Ll1);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return lL(i);
    }
}
