package freemarker.core;

import freemarker.template.L111;
import freemarker.template.l1IIi1;

/* JADX INFO: renamed from: freemarker.core.丨i1丨1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class i11i extends iIi1 {
    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws _MiscTemplateException, IL1Iii, InvalidReferenceException {
        if (environment.LIlLi()) {
            L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
            if (l111M9833i11LL instanceof l1IIi1) {
                return ((l1IIi1) l111M9833i11LL).getAPI();
            }
            this.f29568LLL.lL(l111M9833i11LL, environment);
            throw new IL1Iii(environment, this.f29568LLL, l111M9833i11LL);
        }
        throw new _MiscTemplateException(this, "Can't use ?api, because the \"", "api_builtin_enabled", "\" configuration setting is false. Think twice before you set it to true though. Especially, it shouldn't abused for modifying Map-s and Collection-s.");
    }
}
