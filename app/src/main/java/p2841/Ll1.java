package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ll1 extends I {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final List f20612il;

    static {
        ArrayList arrayList = new ArrayList(1);
        AbstractC3824IiL.ILL(Ll1.class, arrayList);
        f20612il = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17420LlLiLL(int i) {
        return f20612il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 33;
    }

    public Ll1(IL1Iii iL1Iii) {
        super(iL1Iii);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17420LlLiLL(i);
    }
}
