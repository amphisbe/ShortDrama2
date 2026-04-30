package freemarker.core;

import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: freemarker.core.丨丨l丨1L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C3341l1L extends L111 {

    /* JADX INFO: renamed from: freemarker.core.丨丨l丨1L$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f15000ill;

        public IL1Iii(String str) {
            this.f15000ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            long jM9576lLi1LL;
            int length;
            int size = list.size();
            C3341l1L.this.lI1I1(size, 1, 2);
            String strLLIL1 = C3341l1L.this.lLIL1(list, 0);
            if (size > 1) {
                jM9576lLi1LL = iLLILi.m9576lLi1LL(C3341l1L.this.lLIL1(list, 1));
            } else {
                jM9576lLi1LL = 0;
            }
            if ((4294967296L & jM9576lLi1LL) == 0) {
                iLLILi.ILil(C3341l1L.this.f14705iI1iI, jM9576lLi1LL, true);
                if ((iLLILi.f14737lLi1LL & jM9576lLi1LL) == 0) {
                    length = this.f15000ill.lastIndexOf(strLLIL1);
                } else {
                    length = this.f15000ill.toLowerCase().lastIndexOf(strLLIL1.toLowerCase());
                }
                if (length >= 0) {
                    length += strLLIL1.length();
                }
            } else if (strLLIL1.length() == 0) {
                length = this.f15000ill.length();
            } else {
                Matcher matcher = iLLILi.I1I(strLLIL1, (int) jM9576lLi1LL).matcher(this.f15000ill);
                if (matcher.find()) {
                    int iEnd = matcher.end();
                    while (matcher.find(matcher.start() + 1)) {
                        iEnd = matcher.end();
                    }
                    length = iEnd;
                } else {
                    length = -1;
                }
            }
            if (length == -1) {
                return LIll.f15081il;
            }
            return new SimpleScalar(this.f15000ill.substring(length));
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
