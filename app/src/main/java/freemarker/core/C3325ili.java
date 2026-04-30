package freemarker.core;

import freemarker.template.L111;
import freemarker.template.L1l;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: freemarker.core.丨ili丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3325ili extends AbstractC33421 {
    @Override // freemarker.core.AbstractC33421
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9536iliiL(L1l l1l, Environment environment) throws TemplateModelException {
        String strMo9939lIiI = l1l.mo9939lIiI();
        if (strMo9939lIiI == null) {
            return null;
        }
        return new SimpleScalar(strMo9939lIiI);
    }
}
