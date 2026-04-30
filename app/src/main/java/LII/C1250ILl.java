package LII;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: LII.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C1250ILl extends iILLL1 {
    public C1250ILl(C1251il c1251il, IL il2, int i) {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (il2.f22423IL1Iii) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f22426IL1Iii = c1251il.m1874Ll1(byteBufferAllocate, il2.f1286IL + ((long) (i * il2.f1289iILLL1)) + 44);
    }
}
