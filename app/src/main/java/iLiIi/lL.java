package iLiIi;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: iLiIi.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class lL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Pattern f30106IL1Iii = Pattern.compile("^[0-9a-f]{64}$");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final byte[] f30107ILil = {-10, -72, -36, -70, 112, 87, -71, -63, -86, -2, -65, -10, 4, 86, -32, -122, -98, 0, -71, -20, -100, -95, -30, 105, 79, 66, 18, -22, 118, -121, -10, 43, 64, 107, -60, -83, -84, 38, 78, -76, -115, 63, -2, 64, -58, 30, 117, -2, -6, -116, -55, 48, 91, 27, 62, -22, -1, 50, -108, 5, -98, 20, 10, -85, -35, 46, -87, -124, 73, 25, 55, -128, 85, 27, -109, -124, -55, 17, 33, 105, 95, 52, 55, 1, -22, -10, 109, -113, 127, -5, -116, 47, -86, 78, -1, -123, 108, 16, 70, 37, 111, -128, -54, 6, -84, 84, -105, 123, 97, 5, -95, 80, -7, -46, -16, -26, 108, -14, -102, -54, 22, -42, -38, -72, -121, -87, 5, 78, 77, -21, -19, 51, 36, 109, -128, 103, 100, -60, -89, 59, -30, -52, 80, -107, 76, 42, 65, 2, 86, -109, -4, -107, 17, 8, 11, 32, 82, 57, 29, 63, -27, 97, -120, -68, -30, 121, 84, -117, -32, 96, 30, -100, -9, -67, -79, -57, -115, 93, -66, -70, -127, 46, 83, 69, 126, -64, -16, -91, 9, 7, -116, 20, -123, -109, -46, -93, 92, -5, 105, -1, -100, -17, -98, 16, -107, -116, 16, -16, -16, 111, 22, 81, 46, 39, 76, -60, -116, -88, -66, 21, -28, -92, 87, 15, 71, -20, -118, 96, 110, 100, 112, 75, 117, 108, -99, 87, -81, -91, 82, 87, -11, -45, -121, 25, 68, 16, -48, -51, 54, -73, 99, 10, 95, -40, -15};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static MessageDigest f30105I1I = null;

    public static String IL1Iii(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            throw new IllegalArgumentException("encoded and salt need to have equal byte length");
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] ^ bArr2[i];
            byte[] bArr4 = f30107ILil;
            bArr3[i] = (byte) (i2 ^ bArr4[i % bArr4.length]);
        }
        return new String(bArr3, StandardCharsets.UTF_8);
    }

    public static byte[] ILil(String str) {
        if (f30105I1I == null) {
            try {
                f30105I1I = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException e) {
                e.toString();
                return new byte[0];
            }
        }
        byte[] bArrDigest = f30105I1I.digest(str.getBytes(StandardCharsets.UTF_8));
        f30105I1I.reset();
        return bArrDigest;
    }
}
