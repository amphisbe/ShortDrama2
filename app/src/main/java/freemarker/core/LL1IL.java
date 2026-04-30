package freemarker.core;

import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LL1IL extends iIi1 {
    /* JADX INFO: renamed from: il丨iiL丨 */
    public abstract L111 mo9422iliiL(InterfaceC3345ill interfaceC3345ill);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonSequenceException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof InterfaceC3345ill) {
            return mo9422iliiL((InterfaceC3345ill) l111M9833i11LL);
        }
        throw new NonSequenceException(this.f29568LLL, l111M9833i11LL, environment);
    }
}
