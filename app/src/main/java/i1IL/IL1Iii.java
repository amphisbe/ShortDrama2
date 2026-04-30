package I1IL;

import android.text.SpannableStringBuilder;
import lILIiLL.ILL;
import net.nightwhistler.htmlspanner.style.Style;
import org.htmlcleaner.lL;
import p081LllI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii extends IL {
    @Override // I1IL.IL, lILIiLL.ILL
    /* JADX INFO: renamed from: I丨iL */
    public void mo60IiL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, Style style, iILLL1 iilll1) {
        String strILL = lLVar.ILL("align");
        if ("right".equalsIgnoreCase(strILL)) {
            style = style.m14238L111(Style.TextAlignment.RIGHT);
        } else if ("center".equalsIgnoreCase(strILL)) {
            style = style.m14238L111(Style.TextAlignment.CENTER);
        } else if ("left".equalsIgnoreCase(strILL)) {
            style = style.m14238L111(Style.TextAlignment.LEFT);
        }
        super.mo60IiL(lLVar, spannableStringBuilder, i, i2, style, iilll1);
    }

    public IL1Iii(ILL ill) {
        super(ill);
    }
}
