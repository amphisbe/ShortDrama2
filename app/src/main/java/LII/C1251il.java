package LII;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.UShort;

/* JADX INFO: renamed from: LII.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1251il implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f1294ill = 1179403647;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FileChannel f1295;

    public void Ilil(ByteBuffer byteBuffer, long j, int i) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i);
        long j2 = 0;
        while (j2 < i) {
            int i2 = this.f1295.read(byteBuffer, j + j2);
            if (i2 == -1) {
                throw new EOFException();
            }
            j2 += (long) i2;
        }
        byteBuffer.position(0);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public long m1874Ll1(ByteBuffer byteBuffer, long j) throws IOException {
        Ilil(byteBuffer, j, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m1875iILLL1(ByteBuffer byteBuffer, long j) throws IOException {
        Ilil(byteBuffer, j, 2);
        return byteBuffer.getShort() & UShort.MAX_VALUE;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public short m1876lLi1LL(ByteBuffer byteBuffer, long j) throws IOException {
        Ilil(byteBuffer, j, 1);
        return (short) (byteBuffer.get() & 255);
    }

    public IL I1I() throws IOException {
        this.f1295.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (m1874Ll1(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sM1876lLi1LL = m1876lLi1LL(byteBufferAllocate, 4L);
        boolean z = m1876lLi1LL(byteBufferAllocate, 5L) == 2;
        if (sM1876lLi1LL == 1) {
            return new IiL(z, this);
        }
        if (sM1876lLi1LL == 2) {
            return new L11I(z, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    public String ILL(ByteBuffer byteBuffer, long j) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short sM1876lLi1LL = m1876lLi1LL(byteBuffer, j);
            if (sM1876lLi1LL == 0) {
                return sb.toString();
            }
            sb.append((char) sM1876lLi1LL);
            j = j2;
        }
    }

    public final long ILil(IL il2, long j, long j2) {
        for (long j3 = 0; j3 < j; j3++) {
            lLi1LL lli1llILil = il2.ILil(j3);
            if (lli1llILil.f22428IL1Iii == 1) {
                long j4 = lli1llILil.f22427I1I;
                if (j4 <= j2 && j2 <= lli1llILil.f1293IL + j4) {
                    return (j2 - j4) + lli1llILil.f22429ILil;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List m1872IL() throws IOException {
        long j;
        long j2;
        this.f1295.position(0L);
        ArrayList arrayList = new ArrayList();
        IL ilI1I = I1I();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ilI1I.f22423IL1Iii ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j3 = ilI1I.f1290lLi1LL;
        int i = 0;
        if (j3 == 65535) {
            j3 = ilI1I.I1I(0).f22426IL1Iii;
        }
        long j4 = 0;
        while (true) {
            j = 1;
            if (j4 >= j3) {
                j2 = 0;
                break;
            }
            lLi1LL lli1llILil = ilI1I.ILil(j4);
            if (lli1llILil.f22428IL1Iii == 2) {
                j2 = lli1llILil.f22429ILil;
                break;
            }
            j4++;
        }
        if (j2 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j5 = 0;
        while (true) {
            I1I i1iIL1Iii = ilI1I.IL1Iii(j2, i);
            long j6 = j;
            long j7 = i1iIL1Iii.f22420IL1Iii;
            if (j7 == j6) {
                arrayList2.add(Long.valueOf(i1iIL1Iii.f22421ILil));
            } else if (j7 == 5) {
                j5 = i1iIL1Iii.f22421ILil;
            }
            i++;
            if (i1iIL1Iii.f22420IL1Iii == 0) {
                break;
            }
            j = j6;
            j3 = j3;
        }
        if (j5 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jILil = ILil(ilI1I, j3, j5);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(ILL(byteBufferAllocate, ((Long) it.next()).longValue() + jILil));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long m1873IiL(ByteBuffer byteBuffer, long j) throws IOException {
        Ilil(byteBuffer, j, 8);
        return byteBuffer.getLong();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1295.close();
    }

    public C1251il(File file) {
        if (file != null && file.exists()) {
            this.f1295 = new FileInputStream(file).getChannel();
            return;
        }
        throw new IllegalArgumentException("File is null or does not exist");
    }
}
