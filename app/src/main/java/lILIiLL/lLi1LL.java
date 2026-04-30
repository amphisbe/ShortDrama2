package lILIiLL;

import android.text.SpannableStringBuilder;
import org.apache.commons.io.IOUtils;
import org.htmlcleaner.lL;
import p081LllI.L11I;
import p081LllI.iILLL1;

/* JADX INFO: renamed from: lILIiLL.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lLi1LL extends L11I {
    @Override // p081LllI.L11I
    /* JADX INFO: renamed from: I丨L */
    public void mo2863IL(lL lLVar, SpannableStringBuilder spannableStringBuilder, int i, int i2, iILLL1 iilll1) {
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if ("ol".equals(m12877IiL(lLVar))) {
            iilll1.Ilil(new p126i1.lLi1LL(m12878iILLL1(lLVar)), i, i2);
        } else if ("ul".equals(m12877IiL(lLVar))) {
            iilll1.Ilil(new p126i1.lLi1LL(), i, i2);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String m12877IiL(lL lLVar) {
        if (lLVar.Lil() == null) {
            return null;
        }
        return lLVar.Lil().mo15327IL();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m12878iILLL1(lL lLVar) {
        if (lLVar.Lil() == null) {
            return -1;
        }
        int i = 1;
        for (Object obj : lLVar.Lil().m15475il()) {
            if (obj == lLVar) {
                return i;
            }
            if ((obj instanceof lL) && "li".equals(((lL) obj).mo15327IL())) {
                i++;
            }
        }
        return -1;
    }
}
