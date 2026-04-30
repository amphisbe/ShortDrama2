package i1iL1;

import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import p016IiL.llL1ii;

/* JADX INFO: renamed from: i1iL1.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class AbstractC3350ILl {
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
