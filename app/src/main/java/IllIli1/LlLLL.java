package IllIli1;

import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: IllIli1.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LlLLL implements iIlLiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Boolean f21825IL1Iii;

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract URL mo1052lLi1LL(String str);

    public static String Ilil(String str) {
        String strReplace = str.replace('\\', IOUtils.DIR_SEPARATOR_UNIX);
        if (strReplace.length() <= 0 || strReplace.endsWith("/")) {
            return strReplace;
        }
        return strReplace + "/";
    }

    @Override // IllIli1.iIlLiL
    public long I1I(Object obj) {
        return ((C1203lIII) obj).m1065IL();
    }

    @Override // IllIli1.iIlLiL
    public Reader ILil(Object obj, String str) {
        return new InputStreamReader(((C1203lIII) obj).ILil(), str);
    }

    @Override // IllIli1.iIlLiL
    /* JADX INFO: renamed from: I丨L */
    public void mo1061IL(Object obj) {
        ((C1203lIII) obj).IL1Iii();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Boolean m1064iILLL1() {
        return this.f21825IL1Iii;
    }

    @Override // IllIli1.iIlLiL
    public Object IL1Iii(String str) {
        URL urlMo1052lLi1LL = mo1052lLi1LL(str);
        if (urlMo1052lLi1LL == null) {
            return null;
        }
        return new C1203lIII(urlMo1052lLi1LL, m1064iILLL1());
    }
}
