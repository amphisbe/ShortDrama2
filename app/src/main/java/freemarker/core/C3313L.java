package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.丨L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class C3313L extends L111 {

    /* JADX INFO: renamed from: freemarker.core.丨L$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14930ill;

        public IL1Iii(String str) {
            this.f14930ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            C3313L.this.li(list, 1);
            String strLLIL1 = C3313L.this.lLIL1(list, 0);
            return new SimpleScalar(this.f14930ill.startsWith(strLLIL1) ? this.f14930ill.substring(strLLIL1.length()) : this.f14930ill);
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
