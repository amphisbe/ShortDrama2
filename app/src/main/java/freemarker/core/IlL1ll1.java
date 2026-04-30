package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: freemarker.core.丨IlL1ll1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IlL1ll1 extends L111 {

    /* JADX INFO: renamed from: freemarker.core.丨IlL1ll1$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14928ill;

        public IL1Iii(String str) {
            this.f14928ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            long jM9576lLi1LL;
            int length;
            int size = list.size();
            IlL1ll1.this.lI1I1(size, 1, 2);
            String strLLIL1 = IlL1ll1.this.lLIL1(list, 0);
            if (size > 1) {
                jM9576lLi1LL = iLLILi.m9576lLi1LL(IlL1ll1.this.lLIL1(list, 1));
            } else {
                jM9576lLi1LL = 0;
            }
            if ((4294967296L & jM9576lLi1LL) == 0) {
                iLLILi.ILil(IlL1ll1.this.f14705iI1iI, jM9576lLi1LL, true);
                if ((jM9576lLi1LL & iLLILi.f14737lLi1LL) == 0) {
                    length = this.f14928ill.lastIndexOf(strLLIL1);
                } else {
                    length = this.f14928ill.toLowerCase().lastIndexOf(strLLIL1.toLowerCase());
                }
            } else if (strLLIL1.length() == 0) {
                length = this.f14928ill.length();
            } else {
                Matcher matcher = iLLILi.I1I(strLLIL1, (int) jM9576lLi1LL).matcher(this.f14928ill);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    while (matcher.find(iStart + 1)) {
                        iStart = matcher.start();
                    }
                    length = iStart;
                } else {
                    length = -1;
                }
            }
            if (length == -1) {
                return new SimpleScalar(this.f14928ill);
            }
            return new SimpleScalar(this.f14928ill.substring(0, length));
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
