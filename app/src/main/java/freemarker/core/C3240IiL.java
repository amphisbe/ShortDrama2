package freemarker.core;

import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.IiL丨丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3240IiL extends L111 {

    /* JADX INFO: renamed from: freemarker.core.IiL丨丨$IL1Iii */
    public class IL1Iii implements LIll, freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f14615ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Environment f14616;

        public IL1Iii(String str, Environment environment) {
            this.f14615ill = str;
            this.f14616 = environment;
        }

        public final String I1I(String str) throws _TemplateModelException {
            try {
                Environment environment = this.f14616;
                return environment.m9392L1I1Ll(environment.LiiLIiIL(str, this.f14615ill));
            } catch (MalformedTemplateNameException e) {
                throw new _TemplateModelException(e, "Can't resolve ", new IllIli1(this.f14615ill), "to absolute template name using base ", new IllIli1(str), "; see cause exception");
            }
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            C3240IiL.this.li(list, 1);
            return I1I(C3240IiL.this.lLIL1(list, 0));
        }

        @Override // freemarker.template.LIll
        public String getAsString() {
            return I1I(C3240IiL.this.m9610iI1iI().l1L());
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str, environment);
    }
}
