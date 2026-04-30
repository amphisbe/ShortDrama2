package p013ILi;

import com.google.gson.I1I;
import com.novelah.net.response.Paragraph;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.ILil;
import com.novelah.util.lL;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String f21371IL1Iii;

    public static void I1I(String str) {
        if (str == null) {
            return;
        }
        try {
            f21371IL1Iii = new String(IlLlL.IL1Iii.I1I(str), Charset.forName("UTF-8"));
        } catch (Exception unused) {
        }
    }

    public String IL1Iii(List list) {
        if (list == null) {
            return null;
        }
        String strI11li1 = new I1I().I11li1(list);
        String str = f21371IL1Iii;
        return ILil.I1I(strI11li1, str, str);
    }

    public List ILil(String str) {
        if (str == null) {
            return null;
        }
        String str2 = f21371IL1Iii;
        List listIL1Iii = lL.IL1Iii(ILil.IL1Iii(str, str2, str2), Paragraph.class);
        return AbstractC3165ILl.IL1Iii(listIL1Iii) ? lL.IL1Iii(str, Paragraph.class) : listIL1Iii;
    }
}
