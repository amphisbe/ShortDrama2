package p116il1L;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: il1L丨.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30354IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String f30353ILil = AbstractC3393il.m106671(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final AtomicLong f30352I1I = new AtomicLong(0);

    public static byte[] IL1Iii(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) j);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    public static byte[] ILil(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    public String I1I() {
        return this.f30354IL1Iii;
    }

    public final void Ilil(byte[] bArr) {
        byte[] bArrILil = ILil(f30352I1I.incrementAndGet());
        bArr[6] = bArrILil[0];
        bArr[7] = bArrILil[1];
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10573lLi1LL(byte[] bArr) {
        long time = new Date().getTime();
        byte[] bArrIL1Iii = IL1Iii(time / 1000);
        bArr[0] = bArrIL1Iii[0];
        bArr[1] = bArrIL1Iii[1];
        bArr[2] = bArrIL1Iii[2];
        bArr[3] = bArrIL1Iii[3];
        byte[] bArrILil = ILil(time % 1000);
        bArr[4] = bArrILil[0];
        bArr[5] = bArrILil[1];
    }

    public String toString() {
        return this.f30354IL1Iii;
    }

    public L11I() {
        byte[] bArr = new byte[10];
        m10573lLi1LL(bArr);
        Ilil(bArr);
        m10572IL(bArr);
        String strIIlLiL = AbstractC3393il.iIlLiL(bArr);
        Locale locale = Locale.US;
        this.f30354IL1Iii = String.format(locale, "%s%s%s%s", strIIlLiL.substring(0, 12), strIIlLiL.substring(12, 16), strIIlLiL.subSequence(16, 20), f30353ILil.substring(0, 12)).toUpperCase(locale);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m10572IL(byte[] bArr) {
        byte[] bArrILil = ILil(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = bArrILil[0];
        bArr[9] = bArrILil[1];
    }
}
