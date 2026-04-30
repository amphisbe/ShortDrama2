package p052LLIl11l;

import LIIiL.LlLI1;
import android.content.Context;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;

/* JADX INFO: renamed from: LLI丨l11l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: LLI丨l11l.l丨Li1LL$IL1Iii */
    public class IL1Iii implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isDirectory();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList IL1Iii(android.content.Context r26, java.lang.String r27) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p052LLIl11l.lLi1LL.IL1Iii(android.content.Context, java.lang.String):java.util.ArrayList");
    }

    public static LocalMediaFolder ILil(Context context, String str) {
        ArrayList arrayListIL1Iii = IL1Iii(context, str);
        if (arrayListIL1Iii != null && arrayListIL1Iii.size() > 0) {
            LlLI1.m1911IL(arrayListIL1Iii);
            LocalMedia localMedia = (LocalMedia) arrayListIL1Iii.get(0);
            LocalMediaFolder localMediaFolder = new LocalMediaFolder();
            localMediaFolder.iIlLiL(localMedia.m72551());
            localMediaFolder.m7263llL1ii(localMedia.m7240lIII());
            localMediaFolder.m7262lIlii(localMedia.m7252lL());
            localMediaFolder.m7261lIiI(localMedia.m7218IiL());
            localMediaFolder.m7265lL(arrayListIL1Iii.size());
            localMediaFolder.LlLI1(arrayListIL1Iii);
            return localMediaFolder;
        }
        return null;
    }
}
