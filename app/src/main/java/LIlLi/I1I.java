package LiLli;

import java.util.List;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3828Ll1;
import p2841.I11li1;
import p2841.IlLLl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I1I extends AbstractC3828Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static boolean f22922I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static boolean f22923ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public StringBuffer f22924IL1Iii;

    public String ILil(AbstractC3824IiL abstractC3824IiL) {
        StringBuffer stringBuffer = new StringBuffer();
        this.f22924IL1Iii = stringBuffer;
        abstractC3824IiL.ILil(this);
        this.f22924IL1Iii = null;
        if (stringBuffer.length() == 0) {
            return null;
        }
        return stringBuffer.toString();
    }

    public final boolean IL1Iii(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, AbstractC3824IiL abstractC3824IiL3) {
        if ((abstractC3824IiL.m17317lIiI() & 9) != 0 || (abstractC3824IiL3.m17317lIiI() & 9) != 0) {
            return false;
        }
        int iI11li1 = abstractC3824IiL.I11li1();
        int iM17302ILl = abstractC3824IiL.m17302ILl() + iI11li1;
        int iI11li12 = abstractC3824IiL3.I11li1();
        int iM17302ILl2 = abstractC3824IiL3.m17302ILl() + iI11li12;
        if (abstractC3824IiL2 != null) {
            if (abstractC3824IiL3.Lil() == I11li1.f20446ILl) {
                return false;
            }
            int iI11li13 = abstractC3824IiL2.I11li1();
            int iM17302ILl3 = abstractC3824IiL2.m17302ILl() + iI11li13;
            if (iI11li12 < iM17302ILl3) {
                this.f22924IL1Iii.append("- parent [" + iI11li1 + ", " + iM17302ILl + "] " + abstractC3824IiL.getClass().getName() + "\n   previous [" + iI11li13 + ", " + iM17302ILl3 + "] " + abstractC3824IiL2.getClass().getName() + "\n   " + abstractC3824IiL3.Lil().IL1Iii() + " [" + iI11li12 + ", " + iM17302ILl2 + "] " + abstractC3824IiL3.getClass().getName() + '\n');
            }
        }
        if (iI11li1 > iI11li12 || iM17302ILl2 > iM17302ILl) {
            this.f22924IL1Iii.append("- parent [" + iI11li1 + ", " + iM17302ILl + "] " + abstractC3824IiL.getClass().getName() + "\n   " + abstractC3824IiL3.Lil().IL1Iii() + " [" + iI11li12 + ", " + iM17302ILl2 + "] " + abstractC3824IiL3.getClass().getName() + '\n');
            return true;
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean preVisit2(AbstractC3824IiL abstractC3824IiL) {
        List listM17300IIiI = abstractC3824IiL.m17300IIiI();
        AbstractC3824IiL abstractC3824IiL2 = null;
        for (int i = 0; i < listM17300IIiI.size(); i++) {
            IlLLl ilLLl = (IlLLl) listM17300IIiI.get(i);
            if (ilLLl.m17281IL()) {
                AbstractC3824IiL abstractC3824IiL3 = (AbstractC3824IiL) abstractC3824IiL.m17322lL(ilLLl);
                if (abstractC3824IiL3 == null) {
                    continue;
                } else {
                    if (!IL1Iii(abstractC3824IiL, abstractC3824IiL2, abstractC3824IiL3)) {
                        return false;
                    }
                    abstractC3824IiL2 = abstractC3824IiL3;
                }
            } else if (ilLLl.I1I()) {
                List list = (List) abstractC3824IiL.m17322lL(ilLLl);
                int i2 = 0;
                while (i2 < list.size()) {
                    AbstractC3824IiL abstractC3824IiL4 = (AbstractC3824IiL) list.get(i2);
                    if (!IL1Iii(abstractC3824IiL, abstractC3824IiL2, abstractC3824IiL4)) {
                        return false;
                    }
                    i2++;
                    abstractC3824IiL2 = abstractC3824IiL4;
                }
            } else {
                continue;
            }
        }
        return true;
    }
}
