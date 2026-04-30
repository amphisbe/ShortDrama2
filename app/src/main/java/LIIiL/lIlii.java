package LIIiL;

import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: LIIiL.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class lIlii {
    public static boolean I1I(int i) {
        return i != 0;
    }

    public static boolean IL1Iii(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }

    public static boolean ILil(int i) {
        return i > 0;
    }

    public static boolean Ilil(String str) {
        int i = 0;
        while (Pattern.compile("%[^%]*\\d").matcher(str).find()) {
            i++;
        }
        return i >= 2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m1929IL(String str) {
        return Pattern.compile("\\([^)]*\\)").matcher(str).find();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static ColorFilter m1930iILLL1(Context context, int i) {
        return BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(context, i), BlendModeCompat.SRC_ATOP);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m1931lLi1LL(String str) {
        return !TextUtils.isEmpty(str);
    }
}
