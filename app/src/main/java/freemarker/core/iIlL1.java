package freemarker.core;

import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L1l;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import java.util.List;
import p180ll.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class iIlL1 extends SimpleSequence implements InterfaceC3346lIII {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Environment f14718ill;

    @Override // freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) throws TemplateModelException {
        if (list == null || list.isEmpty()) {
            return this;
        }
        iIlL1 iill1 = new iIlL1(this.f14718ill);
        for (int i = 0; i < size(); i++) {
            L1l l1l = (L1l) get(i);
            String strMo9938IL = l1l.mo9938IL();
            String strMo9939lIiI = l1l.mo9939lIiI();
            if (strMo9939lIiI != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    }
                    if (llL1ii.IL1Iii((String) list.get(i2), strMo9938IL, strMo9939lIiI, this.f14718ill)) {
                        iill1.add(l1l);
                        break;
                    }
                    i2++;
                }
            } else if (list.contains(strMo9938IL)) {
                iill1.add(l1l);
            }
        }
        return iill1;
    }

    public iIlL1(Environment environment) {
        this.f14718ill = environment;
    }
}
