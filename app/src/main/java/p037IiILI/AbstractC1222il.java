package p037IiILI;

import android.os.Build;

/* JADX INFO: renamed from: I丨丨iILI.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC1222il {
    public static L11I IL1Iii() {
        switch (Build.VERSION.SDK_INT) {
            case 23:
                return new lIlii();
            case 24:
                return new iIi1();
            case 25:
                return new I11li1();
            case 26:
                return new llliI();
            case 27:
                if (Build.VERSION.PREVIEW_SDK_INT == 0) {
                    return new l();
                }
                break;
        }
        return new LlLLL();
    }
}
