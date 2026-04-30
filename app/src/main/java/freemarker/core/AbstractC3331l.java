package freemarker.core;

import freemarker.template.L111;

/* JADX INFO: renamed from: freemarker.core.丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC3331l extends iIi1 {
    /* JADX INFO: renamed from: il丨iiL丨 */
    public abstract L111 mo9599iliiL(LL1L11 ll1l11);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonMarkupOutputException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof LL1L11) {
            return mo9599iliiL((LL1L11) l111M9833i11LL);
        }
        throw new NonMarkupOutputException(this.f29568LLL, l111M9833i11LL, environment);
    }
}
