package p104iLiliI;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: renamed from: iLiliI丨.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final byte f30146IL1Iii = Byte.parseByte("01110000", 2);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final byte f30147ILil = Byte.parseByte("00001111", 2);

    public static String ILil(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static byte[] I1I(UUID uuid, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    public String IL1Iii() {
        byte[] bArrI1I = I1I(UUID.randomUUID(), new byte[17]);
        byte b = bArrI1I[0];
        bArrI1I[16] = b;
        bArrI1I[0] = (byte) ((b & f30147ILil) | f30146IL1Iii);
        return ILil(bArrI1I);
    }
}
