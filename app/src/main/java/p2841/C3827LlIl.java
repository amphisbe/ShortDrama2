package p2841;

import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.LlIl丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C3827LlIl extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20613ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34229Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34230LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20614lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34231ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20615Ll1;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17421LlLiLL(int i) {
        return i == 2 ? f34229Lil : f34230LlLI1;
    }

    static {
        L1l l1l = new L1l(C3827LlIl.class, "typeArguments", LllL.class, false);
        f20614lIiI = l1l;
        L1l l1l2 = new L1l(C3827LlIl.class, TJAdUnitConstants.String.ARGUMENTS, I.class, true);
        f20613ILl = l1l2;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(C3827LlIl.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        f34229Lil = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(3);
        AbstractC3824IiL.ILL(C3827LlIl.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList2);
        f34230LlLI1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20613ILl ? iI() : l1l == f20614lIiI ? m17422I() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public List m17422I() {
        if (this.f34231ILL == null) {
            iIilII1();
        }
        return this.f34231ILL;
    }

    public List iI() {
        return this.f20615Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 17;
    }

    public C3827LlIl(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34231ILL = null;
        this.f20615Ll1 = new AbstractC3824IiL.IL1Iii(f20613ILl);
        if (iL1Iii.f34137IL1Iii >= 3) {
            this.f34231ILL = new AbstractC3824IiL.IL1Iii(f20614lIiI);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                Ilil(abstractC3828Ll1, this.f34231ILL);
            }
            Ilil(abstractC3828Ll1, this.f20615Ll1);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17421LlLiLL(i);
    }
}
