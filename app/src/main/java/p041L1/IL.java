package p041L1;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: L1丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IL {
    public static String IL1Iii(String str) {
        try {
            String str2 = ILil.f22243Ilil;
            Field declaredField = ILil.class.getDeclaredField(str);
            if (declaredField != null) {
                Object obj = declaredField.get(null);
                if (obj instanceof String) {
                    return (String) obj;
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoClassDefFoundError | NoSuchFieldException | SecurityException unused) {
        }
        return str;
    }
}
