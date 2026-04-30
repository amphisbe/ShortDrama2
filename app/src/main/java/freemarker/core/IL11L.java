package freemarker.core;

import freemarker.template.L111;

/* JADX INFO: renamed from: freemarker.core.IL11L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL11L extends ilIlIiI {
    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public abstract L111 mo9475i(String str, i1IlIiLI i1iliili, Environment environment);

    @Override // freemarker.core.ilIlIiI
    public L111 IIi1II(Environment environment) throws _TemplateModelException {
        Object objIlil = ililL1L1.Ilil(this.f29568LLL.m9833i11LL(environment), this.f29568LLL, null, environment);
        i1IlIiLI i1iliili = this.f29609iIilII1;
        if (objIlil instanceof String) {
            return mo9475i((String) objIlil, i1iliili, environment);
        }
        LL1L11 ll1l11 = (LL1L11) objIlil;
        i1IlIiLI i1iliiliMo9468lLi1LL = ll1l11.mo9468lLi1LL();
        if (i1iliiliMo9468lLi1LL == i1iliili || i1iliili.I1I()) {
            return ll1l11;
        }
        String strMo9545il = i1iliiliMo9468lLi1LL.mo9545il(ll1l11);
        if (strMo9545il != null) {
            return i1iliili.mo9541IiL(strMo9545il);
        }
        throw new _TemplateModelException(this.f29568LLL, "The left side operand of ?", this.f14705iI1iI, " is in ", new L1ll(i1iliiliMo9468lLi1LL), " format, which differs from the current output format, ", new L1ll(i1iliili), ". Conversion wasn't possible.");
    }
}
