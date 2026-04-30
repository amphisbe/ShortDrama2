package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LlLLL extends IlILI {

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final L1l f20629Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final List f20630lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34245ILL;

    static {
        L1l l1l = new L1l(LlLLL.class, "statements", IlILI.class, true);
        f20629Ll1 = l1l;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(LlLLL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f20630lIiI = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List iI(int i) {
        return f20630lIiI;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20629Ll1 ? m17437LlLiLL() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m17437LlLiLL() {
        return this.f34245ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 8;
    }

    public LlLLL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34245ILL = new AbstractC3824IiL.IL1Iii(f20629Ll1);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            Ilil(abstractC3828Ll1, this.f34245ILL);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return iI(i);
    }
}
