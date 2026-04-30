package freemarker.core;

import freemarker.template.L111;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.IlIL丨il, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IlILil extends L111 {

    /* JADX INFO: renamed from: freemarker.core.IlIL丨il$IL1Iii */
    public static class IL1Iii extends LIlIlIL {
        @Override // freemarker.core.LIlIlIL
        public String I1I(String str) {
            return IIi.m13038L11I(this.f14656, str);
        }

        public IL1Iii(iIi1 iii1, String str, Environment environment) {
            super(iii1, str, environment);
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(this, str, environment);
    }
}
