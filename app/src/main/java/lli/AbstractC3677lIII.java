package lli;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: lli.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class AbstractC3677lIII {
    public static String I1I(String str) {
        StringBuilder sb = new StringBuilder(str);
        int i = 1;
        while (i < sb.length()) {
            boolean zIsUpperCase = Character.isUpperCase(sb.charAt(i - 1));
            if (Character.isUpperCase(sb.charAt(i)) && !zIsUpperCase) {
                sb.insert(i, '_');
                i++;
            }
            i++;
        }
        return sb.toString().toUpperCase();
    }

    public static String IL1Iii(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toUpperCase(str.charAt(0)));
        sb.append(str.length() > 1 ? str.substring(1) : "");
        return sb.toString();
    }

    public static int ILil(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return i;
            }
            outputStream.write(bArr, 0, i2);
            i += i2;
        }
    }

    public static String Ilil(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            return str.substring(0, iLastIndexOf);
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m13509IL(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf != -1 ? str.substring(iLastIndexOf + 1) : str;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static byte[] m13510iILLL1(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ILil(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static byte[] m13511lLi1LL(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return m13510iILLL1(fileInputStream);
        } finally {
            fileInputStream.close();
        }
    }
}
