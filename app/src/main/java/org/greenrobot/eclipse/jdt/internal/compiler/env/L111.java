package org.greenrobot.eclipse.jdt.internal.compiler.env;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.env.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract /* synthetic */ class L111 {
    public static l IL1Iii(InterfaceC3740LLlI1 interfaceC3740LLlI1) {
        return null;
    }

    public static char[][] I1I(InterfaceC3740LLlI1 interfaceC3740LLlI1) {
        return p046LIIi.ILil.f22452ILil;
    }

    public static l ILil(InterfaceC3740LLlI1 interfaceC3740LLlI1, char[] cArr) {
        l module = interfaceC3740LLlI1.getModule();
        if (module != null && p046LIIi.ILil.I11li1(cArr, module.name())) {
            return module;
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m14693IL(InterfaceC3740LLlI1 interfaceC3740LLlI1, char[] cArr) {
        if (interfaceC3740LLlI1.mo2780Ll1(cArr) != null) {
            return true;
        }
        return false;
    }
}
