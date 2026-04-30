package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;

/* JADX INFO: renamed from: freemarker.core.丨li1Ii1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class li1Ii1i extends L111 {
    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        int length = str.length();
        int i = 0;
        while (i < length && Character.isWhitespace(str.charAt(i))) {
            i++;
        }
        if (i < length) {
            StringBuilder sb = new StringBuilder(str);
            sb.setCharAt(i, Character.toUpperCase(str.charAt(i)));
            str = sb.toString();
        }
        return new SimpleScalar(str);
    }
}
