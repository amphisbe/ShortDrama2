package androidx.media3.datasource;

import android.text.TextUtils;
import p016IiL.llL1ii;

/* JADX INFO: renamed from: androidx.media3.datasource.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract /* synthetic */ class Ll1 {
    static {
        llL1ii lll1ii = HttpDataSource.REJECT_PAYWALL_TYPES;
    }

    public static /* synthetic */ boolean IL1Iii(String str) {
        if (str == null) {
            return false;
        }
        String strIlil = p016IiL.I1I.Ilil(str);
        return (TextUtils.isEmpty(strIlil) || (strIlil.contains("text") && !strIlil.contains("text/vtt")) || strIlil.contains("html") || strIlil.contains("xml")) ? false : true;
    }
}
