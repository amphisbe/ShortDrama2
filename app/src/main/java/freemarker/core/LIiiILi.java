package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LIiiILi extends L111 {

    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14651ill;

        public IL1Iii(String str) {
            this.f14651ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            boolean zStartsWith;
            String str;
            LIiiILi.this.m9551IillIi(list, 1, 3);
            String strLLIL1 = LIiiILi.this.lLIL1(list, 0);
            if (list.size() > 1) {
                String strLLIL12 = LIiiILi.this.lLIL1(list, 1);
                long jM9576lLi1LL = list.size() > 2 ? iLLILi.m9576lLi1LL(LIiiILi.this.lLIL1(list, 2)) : 4294967296L;
                if ((4294967296L & jM9576lLi1LL) == 0) {
                    iLLILi.ILil(LIiiILi.this.f14705iI1iI, jM9576lLi1LL, true);
                    zStartsWith = (iLLILi.f14737lLi1LL & jM9576lLi1LL) == 0 ? this.f14651ill.startsWith(strLLIL1) : this.f14651ill.toLowerCase().startsWith(strLLIL1.toLowerCase());
                } else {
                    zStartsWith = iLLILi.I1I(strLLIL1, (int) jM9576lLi1LL).matcher(this.f14651ill).lookingAt();
                }
                strLLIL1 = strLLIL12;
            } else {
                zStartsWith = this.f14651ill.startsWith(strLLIL1);
            }
            if (zStartsWith) {
                str = this.f14651ill;
            } else {
                str = strLLIL1 + this.f14651ill;
            }
            return new SimpleScalar(str);
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
