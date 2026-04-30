package freemarker.core;

import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LlLLL;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: freemarker.core.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IIiI extends AbstractC3328lL {
    @Override // freemarker.core.AbstractC3328lL
    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public L111 mo9470iliiL(LlLLL llLLL, Environment environment) throws TemplateModelException, InvalidReferenceException {
        freemarker.template.iIi1 iii1Keys = llLLL.keys();
        if (iii1Keys != null) {
            if (iii1Keys instanceof InterfaceC3345ill) {
                return iii1Keys;
            }
            return new CollectionAndSequence(iii1Keys);
        }
        throw IIi1II("keys", llLLL, environment);
    }
}
