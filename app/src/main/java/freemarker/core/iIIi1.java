package freemarker.core;

import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: freemarker.core.丨iI丨Ii丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iIIi1 extends L111 {

    /* JADX INFO: renamed from: freemarker.core.丨iI丨Ii丨1$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14949ill;

        public IL1Iii(String str) {
            this.f14949ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            long jM9576lLi1LL;
            int iEnd;
            int size = list.size();
            iIIi1.this.lI1I1(size, 1, 2);
            String strLLIL1 = iIIi1.this.lLIL1(list, 0);
            if (size > 1) {
                jM9576lLi1LL = iLLILi.m9576lLi1LL(iIIi1.this.lLIL1(list, 1));
            } else {
                jM9576lLi1LL = 0;
            }
            if ((4294967296L & jM9576lLi1LL) == 0) {
                iLLILi.ILil(iIIi1.this.f14705iI1iI, jM9576lLi1LL, true);
                if ((iLLILi.f14737lLi1LL & jM9576lLi1LL) == 0) {
                    iEnd = this.f14949ill.indexOf(strLLIL1);
                } else {
                    iEnd = this.f14949ill.toLowerCase().indexOf(strLLIL1.toLowerCase());
                }
                if (iEnd >= 0) {
                    iEnd += strLLIL1.length();
                }
            } else {
                Matcher matcher = iLLILi.I1I(strLLIL1, (int) jM9576lLi1LL).matcher(this.f14949ill);
                if (matcher.find()) {
                    iEnd = matcher.end();
                } else {
                    iEnd = -1;
                }
            }
            if (iEnd == -1) {
                return LIll.f15081il;
            }
            return new SimpleScalar(this.f14949ill.substring(iEnd));
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
