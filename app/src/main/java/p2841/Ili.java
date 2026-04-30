package p2841;

import LlIII.llI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class Ili extends AbstractC3824IiL implements ill1LI1l {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final LilI f34150ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20502Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f20503il;

    static {
        LilI lilI = new LilI(Ili.class, "text", String.class, true);
        f34150ILL = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(Ili.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20502Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17282LlLiLL(int i) {
        return f20502Ll1;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17283I(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (str.indexOf("*/") > 0) {
            throw new IllegalArgumentException();
        }
        LilI lilI = f34150ILL;
        m17321iILLl(lilI);
        this.f20503il = str;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f34150ILL) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return iI();
        }
        m17283I((String) obj);
        return null;
    }

    public String iI() {
        return this.f20503il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 66;
    }

    public Ili(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20503il = llI.f2057;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17282LlLiLL(i);
    }
}
