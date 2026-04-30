package freemarker.core;

import freemarker.core.C3314L1;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iI extends llliI {

    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final C3314L1.IL1Iii f14698ill;

        public IL1Iii(C3314L1.IL1Iii iL1Iii) {
            this.f14698ill = iL1Iii;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            iI.this.m9551IillIi(list, 1, Integer.MAX_VALUE);
            return list.get(this.f14698ill.m9811iILLL1() % list.size());
        }
    }

    @Override // freemarker.core.llliI
    public L111 IIi1II(C3314L1.IL1Iii iL1Iii, Environment environment) {
        return new IL1Iii(iL1Iii);
    }
}
