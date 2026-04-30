package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.L111;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LLIIllII extends AbstractC1027 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public List f29546iIilII1;

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws _MiscTemplateException, InvalidReferenceException {
        L111 l111M9828iI1LI = this.f29568LLL.m9828iI1LI(environment);
        List list = this.f29546iIilII1;
        int size = list.size();
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= size) {
                if (size % 2 != 0) {
                    return ((ii111i) list.get(size - 1)).m9828iI1LI(environment);
                }
                throw new _MiscTemplateException(this.f29568LLL, "The value before ?", this.f14705iI1iI, "(case1, value1, case2, value2, ...) didn't match any of the case parameters, and there was no default value parameter (an additional last parameter) eithter. ");
            }
            ii111i ii111iVar = (ii111i) list.get(i);
            int i3 = i;
            if (ililL1L1.m9627il(l111M9828iI1LI, this.f29568LLL, 1, "==", ii111iVar.m9828iI1LI(environment), ii111iVar, this, true, false, false, false, environment)) {
                return ((ii111i) list.get(i2)).m9828iI1LI(environment);
            }
            i = i3 + 2;
        }
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: IL11L丨 */
    public List mo9484IL11L() {
        return this.f29546iIilII1;
    }

    @Override // freemarker.core.AbstractC1027
    public int L1ii1() {
        return this.f29546iIilII1.size();
    }

    @Override // freemarker.core.AbstractC1027
    public ii111i L1li1(int i) {
        return (ii111i) this.f29546iIilII1.get(i);
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: 丨i */
    public void mo9488i(ii111i ii111iVar, String str, ii111i ii111iVar2, ii111i.IL1Iii iL1Iii) {
        ArrayList arrayList = new ArrayList(this.f29546iIilII1.size());
        Iterator it = this.f29546iIilII1.iterator();
        while (it.hasNext()) {
            arrayList.add(((ii111i) it.next()).I1IILIIL(str, ii111iVar2, iL1Iii));
        }
        ((LLIIllII) ii111iVar).f29546iIilII1 = arrayList;
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: il丨iiL丨 */
    public void mo9486iliiL(List list, ll1111i ll1111iVar, ll1111i ll1111iVar2) throws ParseException {
        if (list.size() >= 2) {
            this.f29546iIilII1 = list;
            return;
        }
        throw m9893llI11I("must have at least 2", ll1111iVar, ll1111iVar2);
    }
}
