package p037IiILI;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class llliI implements L11I {
    public static void I1I(ClassLoader classLoader, Set set) {
        lIlii.I1I(classLoader, set, new lL());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m1270IL(ClassLoader classLoader, File file, File file2, boolean z) {
        return AbstractC1219ILl.m1248IL(classLoader, file, file2, z, new Lil(), "path", new I11L());
    }

    @Override // p037IiILI.L11I
    public final void IL1Iii(ClassLoader classLoader, Set set) {
        I1I(classLoader, set);
    }

    @Override // p037IiILI.L11I
    public final boolean ILil(ClassLoader classLoader, File file, File file2, boolean z) {
        return m1270IL(classLoader, file, file2, z);
    }
}
