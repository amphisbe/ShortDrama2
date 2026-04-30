package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: freemarker.core.LLi丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LLil extends L111 {

    /* JADX INFO: renamed from: freemarker.core.LLi丨l$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14668ill;

        public IL1Iii(String str) {
            this.f14668ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            long jM9576lLi1LL;
            int iStart;
            int size = list.size();
            LLil.this.lI1I1(size, 1, 2);
            String strLLIL1 = LLil.this.lLIL1(list, 0);
            if (size > 1) {
                jM9576lLi1LL = iLLILi.m9576lLi1LL(LLil.this.lLIL1(list, 1));
            } else {
                jM9576lLi1LL = 0;
            }
            if ((4294967296L & jM9576lLi1LL) == 0) {
                iLLILi.ILil(LLil.this.f14705iI1iI, jM9576lLi1LL, true);
                if ((jM9576lLi1LL & iLLILi.f14737lLi1LL) == 0) {
                    iStart = this.f14668ill.indexOf(strLLIL1);
                } else {
                    iStart = this.f14668ill.toLowerCase().indexOf(strLLIL1.toLowerCase());
                }
            } else {
                Matcher matcher = iLLILi.I1I(strLLIL1, (int) jM9576lLi1LL).matcher(this.f14668ill);
                if (matcher.find()) {
                    iStart = matcher.start();
                } else {
                    iStart = -1;
                }
            }
            if (iStart == -1) {
                return new SimpleScalar(this.f14668ill);
            }
            return new SimpleScalar(this.f14668ill.substring(0, iStart));
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
