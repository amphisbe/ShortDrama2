package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleNumber;

/* JADX INFO: renamed from: freemarker.core.丨丨LllL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LllL extends L111 {
    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) throws NonNumericalException {
        try {
            return new SimpleNumber(environment.Lil().ILL(str));
        } catch (NumberFormatException unused) {
            throw NonNumericalException.newMalformedNumberException(this, str, environment);
        }
    }
}
