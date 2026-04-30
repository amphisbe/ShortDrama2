package freemarker.core;

import freemarker.core.lILIlI;
import freemarker.template.L111;

/* JADX INFO: renamed from: freemarker.core.丨丨I丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3338I extends iIi1 {
    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws InvalidReferenceException, UnexpectedTypeException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        lL(l111M9833i11LL, environment);
        if (l111M9833i11LL instanceof lILIlI) {
            return ((lILIlI) l111M9833i11LL).m9774lLi1LL();
        }
        if (l111M9833i11LL instanceof lILIlI.IL) {
            return ((lILIlI.IL) l111M9833i11LL).f14836;
        }
        throw new UnexpectedTypeException(this.f29568LLL, l111M9833i11LL, "regular expression matcher", new Class[]{lILIlI.class, lILIlI.IL.class}, environment);
    }
}
