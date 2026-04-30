package lILIiLL;

import LI.IL1Iii;
import android.text.SpannableStringBuilder;
import net.nightwhistler.htmlspanner.style.Style;
import org.htmlcleaner.lL;
import p081LllI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IL1Iii extends ILL {
    public IL1Iii() {
        super(new Style());
    }

    @Override // lILIiLL.ILL
    /* JADX INFO: renamed from: I丨iL */
    public void mo60IiL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, Style style, iILLL1 iilll1) {
        IL1Iii.I11L i11lM1802IL;
        IL1Iii.I11L i11lM1802IL2;
        if (I1I().m2856L11I()) {
            String strILL = lLVar.ILL("face");
            String strILL2 = lLVar.ILL("size");
            String strILL3 = lLVar.ILL("color");
            style = style.m14249lL(I1I().m2859lLi1LL(strILL));
            if (strILL2 != null && (i11lM1802IL2 = LI.IL1Iii.m1802IL("font-size", strILL2)) != null) {
                style = i11lM1802IL2.IL1Iii(style, I1I());
            }
            if (strILL3 != null && I1I().ILL() && (i11lM1802IL = LI.IL1Iii.m1802IL("color", strILL3)) != null) {
                style = i11lM1802IL.IL1Iii(style, I1I());
            }
        }
        super.mo60IiL(lLVar, spannableStringBuilder, i, i2, style, iilll1);
    }
}
