package freemarker.core;

import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.Lii1i丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Lii1ii extends L111 {

    /* JADX INFO: renamed from: freemarker.core.Lii1i丨i$IL1Iii */
    public class IL1Iii implements InterfaceC3346lIII {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14674ill;

        public IL1Iii(String str) {
            this.f14674ill = str;
        }

        @Override // freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            long jM9576lLi1LL;
            String strReplaceAll;
            boolean z;
            int size = list.size();
            Lii1ii.this.lI1I1(size, 2, 3);
            boolean z2 = false;
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            if (size > 2) {
                jM9576lLi1LL = iLLILi.m9576lLi1LL((String) list.get(2));
            } else {
                jM9576lLi1LL = 0;
            }
            if ((4294967296L & jM9576lLi1LL) == 0) {
                iLLILi.IL1Iii("replace", jM9576lLi1LL);
                String str3 = this.f14674ill;
                if ((iLLILi.f14737lLi1LL & jM9576lLi1LL) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((jM9576lLi1LL & 8589934592L) != 0) {
                    z2 = true;
                }
                strReplaceAll = IIi.LLL(str3, str, str2, z, z2);
            } else {
                Matcher matcher = iLLILi.I1I(str, (int) jM9576lLi1LL).matcher(this.f14674ill);
                if ((jM9576lLi1LL & 8589934592L) != 0) {
                    strReplaceAll = matcher.replaceFirst(str2);
                } else {
                    strReplaceAll = matcher.replaceAll(str2);
                }
            }
            return new SimpleScalar(strReplaceAll);
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
