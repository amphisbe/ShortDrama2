package lILIiLL;

import android.text.SpannableStringBuilder;
import java.util.Iterator;
import net.nightwhistler.htmlspanner.spans.FontFamilySpan;
import org.htmlcleaner.lL;
import p081LllI.AbstractC1312il;
import p081LllI.iILLL1;

/* JADX INFO: renamed from: lILIiLL.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L11I extends p081LllI.L11I {
    @Override // p081LllI.L11I
    public boolean Ilil() {
        return true;
    }

    @Override // p081LllI.L11I
    /* JADX INFO: renamed from: I丨L */
    public void mo2863IL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, iILLL1 iilll1) {
        StringBuffer stringBuffer = new StringBuffer();
        m12876iILLL1(stringBuffer, lLVar);
        spannableStringBuilder.append((CharSequence) stringBuffer.toString());
        iilll1.Ilil(new FontFamilySpan(I1I().m2857iILLL1().ILil()), i, spannableStringBuilder.length());
        IL1Iii(spannableStringBuilder);
        IL1Iii(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m12876iILLL1(StringBuffer stringBuffer, Object obj) {
        if (obj instanceof org.htmlcleaner.L11I) {
            stringBuffer.append(AbstractC1312il.ILil(((org.htmlcleaner.L11I) obj).I1I().toString(), true));
        } else if (obj instanceof lL) {
            Iterator it = ((lL) obj).m15475il().iterator();
            while (it.hasNext()) {
                m12876iILLL1(stringBuffer, it.next());
            }
        }
    }
}
