package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class i1 extends IlILI {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final List f34246ILL;

    static {
        ArrayList arrayList = new ArrayList(1);
        AbstractC3824IiL.ILL(i1.class, arrayList);
        f34246ILL = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List iI(int i) {
        return f34246ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 20;
    }

    public i1(IL1Iii iL1Iii) {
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
        return iI(i);
    }
}
