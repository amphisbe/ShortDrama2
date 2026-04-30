package io.adjoe.protection;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iIi1 {
    public static byte[] IL1Iii(String str) {
        return str == null ? new byte[0] : MessageDigest.getInstance("SHA-256").digest(str.getBytes(Charset.forName("UTF-8")));
    }
}
