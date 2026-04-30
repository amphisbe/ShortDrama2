package L1iI1;

import android.text.TextUtils;
import com.thinkup.core.common.n.mo;
import p237i11i.Lil;

/* JADX INFO: renamed from: L1iI1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iILLL1 implements I1I {
    public final String ILil(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || iLastIndexOf + 6 <= str.length()) ? "" : str.substring(iLastIndexOf + 1);
    }

    @Override // L1iI1.I1I
    public String IL1Iii(String str) {
        String strILil = ILil(str);
        String strM16349IL = Lil.m16349IL(str);
        if (TextUtils.isEmpty(strILil)) {
            return strM16349IL;
        }
        return strM16349IL + mo.ono + strILil;
    }
}
