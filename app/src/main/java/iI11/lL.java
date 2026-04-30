package iI11;

import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jface.text.BadLocationException;
import p165lil.LlLLL;

/* JADX INFO: renamed from: iI11.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class lL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f29914IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String[] f29915ILil;

    static {
        String[] strArr = {IOUtils.LINE_SEPARATOR_UNIX, "\r", IOUtils.LINE_SEPARATOR_WINDOWS};
        f29914IL1Iii = strArr;
        f29915ILil = strArr;
    }

    public static String[] IL1Iii(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        String[] strArr2 = new String[strArr.length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    public static String ILil(ILL ill) {
        String strMo10024IL;
        if (ill instanceof Ll1) {
            strMo10024IL = ((Ll1) ill).Ilil();
            if (strMo10024IL != null) {
                return strMo10024IL;
            }
        } else {
            strMo10024IL = null;
        }
        try {
            strMo10024IL = ill.mo10024IL(0);
        } catch (BadLocationException unused) {
        }
        if (strMo10024IL != null) {
            return strMo10024IL;
        }
        String strLineSeparator = System.lineSeparator();
        String[] strArrMo10039lLi1LL = ill.mo10039lLi1LL();
        LlLLL.Ilil(strArrMo10039lLi1LL.length > 0);
        int length = strArrMo10039lLi1LL.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (strArrMo10039lLi1LL[i].equals(strLineSeparator)) {
                strMo10024IL = strLineSeparator;
                break;
            }
            i++;
        }
        return strMo10024IL == null ? strArrMo10039lLi1LL[0] : strMo10024IL;
    }
}
