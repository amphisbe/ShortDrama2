package I1IL;

import LI.IL1Iii;
import android.text.SpannableStringBuilder;
import lILIiLL.ILL;
import net.nightwhistler.htmlspanner.style.Style;
import org.htmlcleaner.lL;
import p081LllI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class I1I extends IL {
    @Override // I1IL.IL, lILIiLL.ILL
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void mo60IiL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, Style style, iILLL1 iilll1) {
        String strILL = lLVar.ILL("style");
        if (!I1I().m2856L11I() || strILL == null) {
            super.mo60IiL(lLVar, spannableStringBuilder, i, i2, style, iilll1);
        } else {
            super.mo60IiL(lLVar, spannableStringBuilder, i, i2, m61il(style, strILL), iilll1);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Style m61il(Style style, String str) {
        Style styleIL1Iii = style;
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length != 2) {
                return style;
            }
            IL1Iii.I11L i11lM1802IL = LI.IL1Iii.m1802IL(strArrSplit[0].toLowerCase().trim(), strArrSplit[1].toLowerCase().trim());
            if (i11lM1802IL != null) {
                styleIL1Iii = i11lM1802IL.IL1Iii(styleIL1Iii, I1I());
            }
        }
        return styleIL1Iii;
    }

    public I1I(ILL ill) {
        super(ill);
    }
}
