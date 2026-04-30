package p135ii1LI1;

import java.nio.charset.Charset;
import p274Il1.I1I;

/* JADX INFO: renamed from: i丨i1丨LI1.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3407ILl extends IL1Iii {
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m109951() {
        String str;
        String[] strArrSplit = new String(this.f16061ill.ILil(), Charset.defaultCharset()).split(":");
        if (strArrSplit == null || strArrSplit.length <= 1 || (str = strArrSplit[0]) == null || strArrSplit[1] == null || !str.equals("Automatic-Module-Name")) {
            return;
        }
        iIi1(strArrSplit[1].toCharArray());
    }

    public C3407ILl(I1I i1i) {
        super(i1i);
    }
}
