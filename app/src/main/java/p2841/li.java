package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class li extends AbstractC3826Lil {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final iILLl f34383ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20817Ll1;

    static {
        iILLl iilllM17416iiIIi11 = AbstractC3826Lil.m17416iiIIi11(li.class);
        f34383ILL = iilllM17416iiIIi11;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(li.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllM17416iiIIi11, arrayList);
        f20817Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static List m17728i11i(int i) {
        return f20817Ll1;
    }

    @Override // p2841.AbstractC3826Lil
    /* JADX INFO: renamed from: I丨 */
    public final iILLl mo17234I() {
        return f34383ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 78;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f34383ILL) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17417LlLiLL();
        }
        I1((I11IIi) abstractC3824IiL);
        return null;
    }

    public li(IL1Iii iL1Iii) {
        super(iL1Iii);
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17417LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17728i11i(i);
    }
}
