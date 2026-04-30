package llI;

import android.net.Uri;
import com.facebook.share.internal.ShareConstants;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class I11L {
    public static boolean I1I(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && ShareConstants.WEB_DIALOG_PARAM_MEDIA.equals(uri.getAuthority());
    }

    public static boolean Ilil(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    public static boolean IL1Iii(Uri uri) {
        if (I1I(uri) && uri.getPathSegments().contains("picker")) {
            return true;
        }
        return false;
    }

    public static boolean ILil(Uri uri) {
        if (I1I(uri) && !m13456lLi1LL(uri)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m13455IL(Uri uri) {
        if (I1I(uri) && m13456lLi1LL(uri)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m13456lLi1LL(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
