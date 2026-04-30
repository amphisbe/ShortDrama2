package freemarker.core;

import freemarker.template.L111;
import freemarker.template.iILLl;

/* JADX INFO: renamed from: freemarker.core.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class LlLLL extends iIi1 {
    /* JADX INFO: renamed from: il丨iiL丨 */
    public abstract L111 mo9469iliiL(iILLl iilll, Environment environment);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonExtendedNodeException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof iILLl) {
            return mo9469iliiL((iILLl) l111M9833i11LL, environment);
        }
        throw new NonExtendedNodeException(this.f29568LLL, l111M9833i11LL, environment);
    }

    @Override // freemarker.core.iIi1, freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public /* bridge */ /* synthetic */ String mo9438L111() {
        return super.mo9438L111();
    }
}
