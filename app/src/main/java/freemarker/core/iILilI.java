package freemarker.core;

import com.tapjoy.TJAdUnitConstants;
import freemarker.template.IIi;
import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.lIlii;

/* JADX INFO: renamed from: freemarker.core.iI丨Li丨lI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class iILilI extends iIi1 {
    /* JADX INFO: renamed from: il丨iiL丨 */
    public abstract L111 mo9511iliiL(Environment environment, L111 l111);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws UnexpectedTypeException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof IIi) {
            return mo9511iliiL(environment, l111M9833i11LL);
        }
        if (l111M9833i11LL instanceof lIlii) {
            return new SimpleScalar(((lIlii) l111M9833i11LL).getAsBoolean() ? "true" : TJAdUnitConstants.String.FALSE);
        }
        throw new UnexpectedTypeException(this.f29568LLL, l111M9833i11LL, "number or boolean", new Class[]{IIi.class, lIlii.class}, environment);
    }
}
