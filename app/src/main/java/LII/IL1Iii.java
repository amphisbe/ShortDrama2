package LII;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii extends I1I {
    public IL1Iii(C1251il c1251il, IL il2, long j, int i) {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (il2.f22423IL1Iii) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j2 = j + ((long) (i * 8));
        this.f22420IL1Iii = c1251il.m1874Ll1(byteBufferAllocate, j2);
        this.f22421ILil = c1251il.m1874Ll1(byteBufferAllocate, j2 + 4);
    }
}
