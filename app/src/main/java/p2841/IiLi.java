package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.Ii丨丨Li, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IiLi extends LllL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final L1l f34146ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20495Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20496il;

    static {
        L1l l1l = new L1l(IiLi.class, "types", LllL.class, true);
        f34146ILL = l1l;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(IiLi.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f20495Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List L1iI1(int i) {
        return f20495Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34146ILL ? lL() : super.I11L(l1l);
    }

    public List lL() {
        return this.f20496il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 84;
    }

    public IiLi(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20496il = new AbstractC3824IiL.IL1Iii(f34146ILL);
        i1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            Ilil(abstractC3828Ll1, this.f20496il);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return L1iI1(i);
    }
}
