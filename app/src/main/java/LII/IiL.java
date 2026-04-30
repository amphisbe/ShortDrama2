package LII;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: LII.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IiL extends IL {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final C1251il f1291il;

    @Override // LII.IL
    public iILLL1 I1I(int i) {
        return new lIiI(this.f1291il, this, i);
    }

    @Override // LII.IL
    public I1I IL1Iii(long j, int i) {
        return new IL1Iii(this.f1291il, this, j, i);
    }

    @Override // LII.IL
    public lLi1LL ILil(long j) {
        return new ILL(this.f1291il, this, j);
    }

    public IiL(boolean z, C1251il c1251il) {
        ByteOrder byteOrder;
        this.f22423IL1Iii = z;
        this.f1291il = c1251il;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (z) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f22424ILil = c1251il.m1875iILLL1(byteBufferAllocate, 16L);
        this.f22422I1I = c1251il.m1874Ll1(byteBufferAllocate, 28L);
        this.f1286IL = c1251il.m1874Ll1(byteBufferAllocate, 32L);
        this.f22425Ilil = c1251il.m1875iILLL1(byteBufferAllocate, 42L);
        this.f1290lLi1LL = c1251il.m1875iILLL1(byteBufferAllocate, 44L);
        this.f1289iILLL1 = c1251il.m1875iILLL1(byteBufferAllocate, 46L);
        this.f1287IiL = c1251il.m1875iILLL1(byteBufferAllocate, 48L);
        this.f1288L11I = c1251il.m1875iILLL1(byteBufferAllocate, 50L);
    }
}
