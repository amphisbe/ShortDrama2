package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.L111;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LLlIiil extends AbstractC1027 {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ii111i f29555i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ii111i f29556iIilII1;

    @Override // freemarker.core.AbstractC1027
    public int L1ii1() {
        return 2;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return (this.f29568LLL.Liil1L1l(environment) ? this.f29556iIilII1 : this.f29555i1).m9828iI1LI(environment);
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: IL11L丨 */
    public List mo9484IL11L() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f29556iIilII1);
        arrayList.add(this.f29555i1);
        return arrayList;
    }

    @Override // freemarker.core.AbstractC1027
    public ii111i L1li1(int i) {
        if (i == 0) {
            return this.f29556iIilII1;
        }
        if (i == 1) {
            return this.f29555i1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: 丨i */
    public void mo9488i(ii111i ii111iVar, String str, ii111i ii111iVar2, ii111i.IL1Iii iL1Iii) {
        LLlIiil lLlIiil = (LLlIiil) ii111iVar;
        lLlIiil.f29556iIilII1 = this.f29556iIilII1.I1IILIIL(str, ii111iVar2, iL1Iii);
        lLlIiil.f29555i1 = this.f29555i1.I1IILIIL(str, ii111iVar2, iL1Iii);
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: il丨iiL丨 */
    public void mo9486iliiL(List list, ll1111i ll1111iVar, ll1111i ll1111iVar2) throws ParseException {
        if (list.size() == 2) {
            this.f29556iIilII1 = (ii111i) list.get(0);
            this.f29555i1 = (ii111i) list.get(1);
            return;
        }
        throw m9893llI11I("requires exactly 2", ll1111iVar, ll1111iVar2);
    }
}
