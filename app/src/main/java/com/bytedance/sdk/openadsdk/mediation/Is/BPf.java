package com.bytedance.sdk.openadsdk.mediation.Is;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class BPf {
    private static final MessageDigest pFY = gb();
    public static final Charset gb = Charset.forName("UTF-8");
    private static final char[] ax = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private static MessageDigest gb() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String gb(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = pFY;
        if (str == null) {
            return "";
        }
        byte[] bytes = str.getBytes(gb);
        synchronized (BPf.class) {
            bArrDigest = messageDigest.digest(bytes);
        }
        return gb(bArrDigest);
    }

    private BPf() {
    }

    public static String gb(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = ax;
            cArr[i] = cArr2[(b & 240) >> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
