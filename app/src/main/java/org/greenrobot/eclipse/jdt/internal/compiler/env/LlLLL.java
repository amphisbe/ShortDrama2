package org.greenrobot.eclipse.jdt.internal.compiler.env;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.env.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract /* synthetic */ class LlLLL {
    public static LIll IL1Iii(IModuleAwareNameEnvironment iModuleAwareNameEnvironment, char[] cArr, char[][] cArr2) {
        return iModuleAwareNameEnvironment.Lil(cArr, cArr2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f18377I);
    }

    public static LIll ILil(IModuleAwareNameEnvironment iModuleAwareNameEnvironment, char[][] cArr) {
        return iModuleAwareNameEnvironment.mo2812ILl(cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f18377I);
    }

    public static char[][] I1I(IModuleAwareNameEnvironment iModuleAwareNameEnvironment, char[][] cArr, char[] cArr2) {
        char[][] cArrMo2819lIlii = iModuleAwareNameEnvironment.mo2819lIlii(cArr, cArr2);
        if (cArrMo2819lIlii != null && cArrMo2819lIlii.length > 1) {
            LlIII.LlLLL llLLL = new LlIII.LlLLL(cArrMo2819lIlii.length);
            for (char[] cArr3 : cArrMo2819lIlii) {
                llLLL.IL1Iii(cArr3);
            }
            char[][] cArr4 = new char[llLLL.f2045][];
            llLLL.ILil(cArr4);
            return cArr4;
        }
        return cArrMo2819lIlii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m14704IL(IModuleAwareNameEnvironment iModuleAwareNameEnvironment, char[][] cArr, char[] cArr2) {
        if (iModuleAwareNameEnvironment.mo2819lIlii(p046LIIi.ILil.I1I(cArr, cArr2), org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f18377I) != null) {
            return true;
        }
        return false;
    }
}
