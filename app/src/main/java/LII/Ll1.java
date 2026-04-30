package LII;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: LII.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ll1 extends lLi1LL {
    public Ll1(C1251il c1251il, IL il2, long j) {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (il2.f22423IL1Iii) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j2 = il2.f22422I1I + (j * ((long) il2.f22425Ilil));
        this.f22428IL1Iii = c1251il.m1874Ll1(byteBufferAllocate, j2);
        this.f22429ILil = c1251il.m1873IiL(byteBufferAllocate, 8 + j2);
        this.f22427I1I = c1251il.m1873IiL(byteBufferAllocate, 16 + j2);
        this.f1293IL = c1251il.m1873IiL(byteBufferAllocate, j2 + 40);
    }
}
