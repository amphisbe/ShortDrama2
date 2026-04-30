package LII;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILL extends lLi1LL {
    public ILL(C1251il c1251il, IL il2, long j) {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (il2.f22423IL1Iii) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j2 = il2.f22422I1I + (j * ((long) il2.f22425Ilil));
        this.f22428IL1Iii = c1251il.m1874Ll1(byteBufferAllocate, j2);
        this.f22429ILil = c1251il.m1874Ll1(byteBufferAllocate, 4 + j2);
        this.f22427I1I = c1251il.m1874Ll1(byteBufferAllocate, 8 + j2);
        this.f1293IL = c1251il.m1874Ll1(byteBufferAllocate, j2 + 20);
    }
}
