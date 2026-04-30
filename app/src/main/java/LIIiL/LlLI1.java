package LIIiL;

import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class LlLI1 {
    public static void I1I(List list) {
        Collections.sort(list, new Comparator() { // from class: LIIiL.Lil
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return LlLI1.IL1Iii((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m1911IL(List list) {
        Collections.sort(list, new Comparator() { // from class: LIIiL.IL丨丨l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((LocalMedia) obj2).LlLI1(), ((LocalMedia) obj).LlLI1());
            }
        });
    }

    public static /* synthetic */ int IL1Iii(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.Ilil() != null && localMediaFolder2.Ilil() != null) {
            return Integer.compare(localMediaFolder2.m7264il(), localMediaFolder.m7264il());
        }
        return 0;
    }
}
