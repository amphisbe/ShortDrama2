package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class L111 extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final LilI f34171ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20539Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f20540il;

    static {
        LilI lilI = new LilI(L111.class, "booleanValue", Boolean.TYPE, true);
        f34171ILL = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(L111.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20539Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17343I(int i) {
        return f20539Ll1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean m17344LlLiLL() {
        return this.f20540il;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17345iiIIi11(boolean z) {
        LilI lilI = f34171ILL;
        m17321iILLl(lilI);
        this.f20540il = z;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    public final boolean llliI(LilI lilI, boolean z, boolean z2) {
        if (lilI != f34171ILL) {
            return super.llliI(lilI, z, z2);
        }
        if (z) {
            return m17344LlLiLL();
        }
        m17345iiIIi11(z2);
        return false;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 9;
    }

    public L111(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20540il = false;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17343I(i);
    }
}
