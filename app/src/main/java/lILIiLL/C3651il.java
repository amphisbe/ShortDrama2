package lILIiLL;

import android.text.SpannableStringBuilder;
import java.util.Iterator;
import org.htmlcleaner.lL;
import p081LllI.L11I;
import p081LllI.iILLL1;

/* JADX INFO: renamed from: lILIiLL.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3651il extends L11I {
    @Override // p081LllI.L11I
    public boolean Ilil() {
        return true;
    }

    @Override // p081LllI.L11I
    /* JADX INFO: renamed from: I丨L */
    public void mo2863IL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, iILLL1 iilll1) {
        if (I1I().m2856L11I() && lLVar.m15475il().size() == 1) {
            Object obj = lLVar.m15475il().get(0);
            if (obj instanceof org.htmlcleaner.L11I) {
                m12879iILLL1(((org.htmlcleaner.L11I) obj).I1I(), iilll1);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m12879iILLL1(String str, iILLL1 iilll1) {
        try {
            Iterator it = com.osbcp.cssparser.IL1Iii.IL1Iii(str).iterator();
            while (it.hasNext()) {
                iilll1.m2865lLi1LL(LI.IL1Iii.IL1Iii((I1I1LL1.I1I) it.next(), I1I()));
            }
        } catch (Exception unused) {
        }
    }
}
