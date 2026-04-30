package freemarker.core;

import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class I11L extends iIlLiL {
    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public abstract L111 mo9435iliiL(String str, Environment environment);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonStringException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        Object objIlil = ililL1L1.Ilil(l111M9833i11LL, this.f29568LLL, null, environment);
        if (objIlil instanceof String) {
            return mo9435iliiL((String) objIlil, environment);
        }
        LL1L11 ll1l11 = (LL1L11) objIlil;
        if (ll1l11.mo9468lLi1LL().mo9508lIiI(this.f14705iI1iI)) {
            return ll1l11;
        }
        throw new NonStringException(this.f29568LLL, l111M9833i11LL, environment);
    }
}
