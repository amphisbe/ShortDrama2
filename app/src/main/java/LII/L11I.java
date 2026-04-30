package LII;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: LII.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class L11I extends IL {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final C1251il f1292il;

    @Override // LII.IL
    public iILLL1 I1I(int i) {
        return new C1250ILl(this.f1292il, this, i);
    }

    @Override // LII.IL
    public I1I IL1Iii(long j, int i) {
        return new ILil(this.f1292il, this, j, i);
    }

    @Override // LII.IL
    public lLi1LL ILil(long j) {
        return new Ll1(this.f1292il, this, j);
    }

    public L11I(boolean z, C1251il c1251il) {
        ByteOrder byteOrder;
        this.f22423IL1Iii = z;
        this.f1292il = c1251il;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (z) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f22424ILil = c1251il.m1875iILLL1(byteBufferAllocate, 16L);
        this.f22422I1I = c1251il.m1873IiL(byteBufferAllocate, 32L);
        this.f1286IL = c1251il.m1873IiL(byteBufferAllocate, 40L);
        this.f22425Ilil = c1251il.m1875iILLL1(byteBufferAllocate, 54L);
        this.f1290lLi1LL = c1251il.m1875iILLL1(byteBufferAllocate, 56L);
        this.f1289iILLL1 = c1251il.m1875iILLL1(byteBufferAllocate, 58L);
        this.f1287IiL = c1251il.m1875iILLL1(byteBufferAllocate, 60L);
        this.f1288L11I = c1251il.m1875iILLL1(byteBufferAllocate, 62L);
    }
}
