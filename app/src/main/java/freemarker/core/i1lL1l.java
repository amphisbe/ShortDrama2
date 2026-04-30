package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.i丨1lL1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class i1lL1l extends L111 {

    /* JADX INFO: renamed from: freemarker.core.i丨1lL1l$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14782ill;

        public IL1Iii(String str) {
            this.f14782ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            String strSubstring;
            i1lL1l.this.li(list, 1);
            String strLLIL1 = i1lL1l.this.lLIL1(list, 0);
            if (this.f14782ill.endsWith(strLLIL1)) {
                String str = this.f14782ill;
                strSubstring = str.substring(0, str.length() - strLLIL1.length());
            } else {
                strSubstring = this.f14782ill;
            }
            return new SimpleScalar(strSubstring);
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
