package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iIi1 extends AbstractC3824IiL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final L1l f34275ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20668Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20669il;

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 1;
    }

    static {
        L1l l1l = new L1l(iIi1.class, "bodyDeclarations", LL1IL.class, true);
        f34275ILL = l1l;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(iIi1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f20668Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17484LlLiLL(int i) {
        return f20668Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34275ILL ? iI() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public LiL1 m17485I() {
        return this.f34162IL1Iii.m17258lLi1LL().Lil(this);
    }

    public List iI() {
        return this.f20669il;
    }

    public iIi1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20669il = new AbstractC3824IiL.IL1Iii(f34275ILL);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            Ilil(abstractC3828Ll1, this.f20669il);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17484LlLiLL(i);
    }
}
