package com.novelah.page.read;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: renamed from: com.novelah.page.read.I11II丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class I11IIi {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final HashMap f27974IL1Iii = ILil();

    public static String IL1Iii(long j, String str) {
        return new SimpleDateFormat(str).format(new Date(j));
    }

    public static HashMap ILil() {
        HashMap map = new HashMap();
        char[] charArray = "零一二三四五六七八九十".toCharArray();
        for (int i = 0; i <= 10; i++) {
            map.put(Character.valueOf(charArray[i]), Integer.valueOf(i));
        }
        char[] charArray2 = "〇壹贰叁肆伍陆柒捌玖拾".toCharArray();
        for (int i2 = 0; i2 <= 10; i2++) {
            map.put(Character.valueOf(charArray2[i2]), Integer.valueOf(i2));
        }
        map.put((char) 20004, 2);
        map.put((char) 30334, 100);
        map.put((char) 20336, 100);
        map.put((char) 21315, 1000);
        map.put((char) 20191, 1000);
        map.put((char) 19975, 10000);
        map.put((char) 20159, 100000000);
        return map;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m7906IL(String str, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static String I1I(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            if (c == ' ') {
                charArray[i] = 12288;
            } else if (c > ' ' && c < 127) {
                charArray[i] = (char) (c + 65248);
            }
        }
        return new String(charArray);
    }
}
