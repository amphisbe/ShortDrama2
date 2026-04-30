package iLiIi;

import java.util.Locale;

/* JADX INFO: renamed from: iLiIi.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class llL1ii {
    public static byte[] IL1Iii(String str) {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (Character.digit(lowerCase.charAt(i2 + 1), 16) | (Character.digit(lowerCase.charAt(i2), 16) << 4));
        }
        return bArr;
    }
}
