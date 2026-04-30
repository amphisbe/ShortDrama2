package freemarker.core;

import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.lIlii;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.i丨丨Ll, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3288iLl extends L111 {

    /* JADX INFO: renamed from: freemarker.core.i丨丨Ll$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14813ill;

        public IL1Iii(String str) {
            this.f14813ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            C3288iLl.this.li(list, 1);
            return this.f14813ill.startsWith(C3288iLl.this.lLIL1(list, 0)) ? lIlii.f15111iILLL1 : lIlii.f15112lLi1LL;
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
