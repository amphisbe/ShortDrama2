package com.novelah.util;

import android.text.TextUtils;
import com.thinkup.core.common.n.mo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iIlLiL {
    public static boolean I1I(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.indexOf("/") == -1 && str.indexOf("\\") == -1) {
            return false;
        }
        return true;
    }

    public static String IL1Iii(String str) {
        if (!TextUtils.isEmpty(str) && I1I(str)) {
            int iLastIndexOf = str.lastIndexOf(47);
            if (iLastIndexOf < 0) {
                iLastIndexOf = str.lastIndexOf("\\");
            }
            if (iLastIndexOf > -1 && iLastIndexOf < str.length()) {
                return str.substring(iLastIndexOf + 1);
            }
            return str;
        }
        return str;
    }

    public static String ILil(String str) {
        String strIL1Iii = IL1Iii(str);
        int iLastIndexOf = strIL1Iii.lastIndexOf(mo.ono);
        if (iLastIndexOf < 0) {
            return "";
        }
        return strIL1Iii.substring(iLastIndexOf);
    }
}
