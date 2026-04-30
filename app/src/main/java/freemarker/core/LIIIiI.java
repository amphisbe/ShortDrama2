package freemarker.core;

import com.tapjoy.TJAdUnitConstants;
import freemarker.template.L111;
import freemarker.template.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LIIIiI extends L111 {
    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) throws _MiscTemplateException {
        if (!str.equals("true")) {
            if (!str.equals(TJAdUnitConstants.String.FALSE)) {
                if (!str.equals(environment.m9316i1I1I1l())) {
                    if (!str.equals(environment.m9308iI1iI())) {
                        throw new _MiscTemplateException(this, environment, "Can't convert this string to boolean: ", new IllIli1(str));
                    }
                }
            }
            return lIlii.f15112lLi1LL;
        }
        return lIlii.f15111iILLL1;
    }
}
