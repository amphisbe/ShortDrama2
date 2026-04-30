package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Ll1 extends L111 {

    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14676ill;

        public IL1Iii(String str) {
            this.f14676ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            String str;
            Ll1.this.li(list, 1);
            String strLLIL1 = Ll1.this.lLIL1(list, 0);
            if (this.f14676ill.endsWith(strLLIL1)) {
                str = this.f14676ill;
            } else {
                str = this.f14676ill + strLLIL1;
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
