package LI1;

import p037IiILI.LlIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class LlLI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final LlIl f22369IL1Iii = new LlIl("SplitInstallInfoProvider");

    public static String IL1Iii(String str) {
        return str.startsWith("config.") ? "" : str.split("\\.config\\.", 2)[0];
    }

    public static boolean ILil(String str) {
        return str.startsWith("config.") || str.contains(".config.");
    }
}
