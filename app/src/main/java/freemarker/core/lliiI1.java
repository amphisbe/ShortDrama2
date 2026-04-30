package freemarker.core;

import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LlLLL;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: freemarker.core.l丨liiI1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lliiI1 extends AbstractC3328lL {
    @Override // freemarker.core.AbstractC3328lL
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9470iliiL(LlLLL llLLL, Environment environment) throws TemplateModelException, InvalidReferenceException {
        freemarker.template.iIi1 iii1Values = llLLL.values();
        if (iii1Values != null) {
            if (iii1Values instanceof InterfaceC3345ill) {
                return iii1Values;
            }
            return new CollectionAndSequence(iii1Values);
        }
        throw IIi1II("values", llLLL, environment);
    }
}
