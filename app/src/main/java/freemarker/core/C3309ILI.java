package freemarker.core;

import freemarker.template.L111;
import freemarker.template.L1l;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: freemarker.core.丨ILI, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C3309ILI extends AbstractC33421 {
    @Override // freemarker.core.AbstractC33421
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9536iliiL(L1l l1l, Environment environment) throws TemplateModelException {
        iIlL1 iill1 = new iIlL1(environment);
        for (L1l l1lILil = l1l.ILil(); l1lILil != null; l1lILil = l1lILil.ILil()) {
            iill1.add(l1lILil);
        }
        return iill1;
    }
}
