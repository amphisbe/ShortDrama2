package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.丨lL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C3847lL extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final L1l f34445ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20904Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20905il;

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 4;
    }

    static {
        L1l l1l = new L1l(C3847lL.class, "expressions", I.class, true);
        f34445ILL = l1l;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(C3847lL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f20904Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17785I(int i) {
        return f20904Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34445ILL ? m17786LlLiLL() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m17786LlLiLL() {
        return this.f20905il;
    }

    public C3847lL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20905il = new AbstractC3824IiL.IL1Iii(f34445ILL);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            Ilil(abstractC3828Ll1, this.f20905il);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17785I(i);
    }
}
