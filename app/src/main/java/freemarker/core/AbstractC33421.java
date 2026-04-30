package freemarker.core;

import freemarker.template.L111;
import freemarker.template.L1l;

/* JADX INFO: renamed from: freemarker.core.丨丨丨1丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class AbstractC33421 extends iIi1 {
    /* JADX INFO: renamed from: il丨iiL丨 */
    public abstract L111 mo9536iliiL(L1l l1l, Environment environment);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonNodeException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof L1l) {
            return mo9536iliiL((L1l) l111M9833i11LL, environment);
        }
        throw new NonNodeException(this.f29568LLL, l111M9833i11LL, environment);
    }
}
