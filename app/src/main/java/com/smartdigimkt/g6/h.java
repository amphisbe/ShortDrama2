package com.smartdigimkt.g6;

import android.net.Uri;
import android.text.TextUtils;
import com.thinkup.core.common.n.mo;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class h {
    public static final String a = "atwt:";
    private static final String[] b = {a};
    private static final Pattern c = Pattern.compile("atwt://(.+?)#(.+?)/(.+?)(\\?(.*?))?");
    private static Map<String, String> d = new HashMap();

    static {
        for (com.smartdigimkt.v4.c cVar : com.smartdigimkt.v4.c.values()) {
            d.put(cVar.d(), cVar.c());
        }
    }

    public static String a(String str) {
        char[] cArr = {'\'', '\\'};
        StringBuffer stringBuffer = new StringBuffer(1000);
        stringBuffer.setLength(0);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 255) {
                int i2 = 0;
                while (true) {
                    if (i2 >= 2) {
                        stringBuffer.append(cCharAt);
                        break;
                    }
                    if (cArr[i2] == cCharAt) {
                        stringBuffer.append("\\" + cCharAt);
                        break;
                    }
                    i2++;
                }
            } else {
                stringBuffer.append("\\u");
                String upperCase = Integer.toHexString(cCharAt >>> '\b').toUpperCase();
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                String upperCase2 = Integer.toHexString(cCharAt & 255).toUpperCase();
                if (upperCase2.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase2);
            }
        }
        return new String(stringBuffer);
    }

    public static Pattern e(String str) {
        if (a.equals(str)) {
            return c;
        }
        return null;
    }

    public static boolean h(String str) {
        for (String str2 : b) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return com.smartdigimkt.n8.b.a(str);
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return com.smartdigimkt.n8.b.b(str);
    }

    public static String d(String str) {
        String str2 = d.get(f(str));
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public static String f(String str) {
        String path;
        int iLastIndexOf;
        if (TextUtils.isEmpty(str) || (path = Uri.parse(str).getPath()) == null || (iLastIndexOf = path.lastIndexOf(mo.ono)) == -1) {
            return "";
        }
        return path.substring(iLastIndexOf + 1);
    }

    public static boolean g(String str) {
        return d(str).startsWith("image");
    }
}
