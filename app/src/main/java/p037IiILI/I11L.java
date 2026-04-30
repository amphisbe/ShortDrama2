package p037IiILI;

import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I11L implements Ll1 {
    @Override // p037IiILI.Ll1
    public final boolean IL1Iii(Object obj, File file, File file2) {
        try {
            return !((Boolean) L111.m1262lLi1LL(Class.forName("dalvik.system.DexFile"), "isDexOptNeeded", Boolean.class, String.class, file.getPath())).booleanValue();
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
