package p237i11i;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.smartdigimkt.b0.a;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class Lil {
    public static String ILil(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static void I1I(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                iILLL1.ILil("Error closing resource", e);
            }
        }
    }

    public static void IL1Iii(byte[] bArr, long j, int i) {
        lIiI.Ilil(bArr, "Buffer must be not null!");
        boolean z = false;
        lIiI.I1I(j >= 0, "Data offset must be positive!");
        if (i >= 0 && i <= bArr.length) {
            z = true;
        }
        lIiI.I1I(z, "Length must be in range [0..buffer.length]");
    }

    public static String Ilil(String str) {
        try {
            return URLDecoder.decode(str, a.R1);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error decoding url", e);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m16349IL(String str) {
        try {
            return ILil(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m16351lLi1LL(String str) {
        try {
            return URLEncoder.encode(str, a.R1);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error encoding url", e);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m16350iILLL1(String str) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl)) {
            return null;
        }
        return singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
    }
}
