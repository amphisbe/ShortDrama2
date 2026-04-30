package freemarker.core;

import freemarker.template.L111;
import freemarker.template.LlLLL;

/* JADX INFO: renamed from: freemarker.core.丨lL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC3328lL extends iIi1 {
    /* JADX INFO: renamed from: il丨iiL丨 */
    public abstract L111 mo9470iliiL(LlLLL llLLL, Environment environment);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonExtendedHashException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof LlLLL) {
            return mo9470iliiL((LlLLL) l111M9833i11LL, environment);
        }
        throw new NonExtendedHashException(this.f29568LLL, l111M9833i11LL, environment);
    }

    public InvalidReferenceException IIi1II(String str, L111 l111, Environment environment) {
        if (environment.LLIIllII()) {
            return InvalidReferenceException.FAST_INSTANCE;
        }
        return new InvalidReferenceException(new C3305ll("The exteneded hash (of class ", l111.getClass().getName(), ") has returned null for its \"", str, "\" property. This is maybe a bug. The extended hash was returned by this expression:").ILil(this.f29568LLL), environment, this);
    }
}
