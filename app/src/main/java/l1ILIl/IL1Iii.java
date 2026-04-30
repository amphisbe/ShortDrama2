package l1ILIl;

import com.google.common.math.IL;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final OutputStream f31005IL1Iii = new C1088IL1Iii();

    /* JADX INFO: renamed from: l1ILIl.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1088IL1Iii extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i) {
        }

        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            LlLI1.m416llL1ii(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            LlLI1.m416llL1ii(bArr);
            LlLI1.I11li1(i, i2 + i, bArr.length);
        }
    }

    public static byte[] I1I(InputStream inputStream, Queue queue, int i) throws IOException {
        int i2;
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(i) * 2));
        while (i < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i3 = 0;
            while (i3 < iMin2) {
                int i4 = inputStream.read(bArr, i3, iMin2 - i3);
                if (i4 == -1) {
                    return IL1Iii(queue, i);
                }
                i3 += i4;
                i += i4;
            }
            if (iMin < 4096) {
                i2 = 4;
            } else {
                i2 = 2;
            }
            iMin = IL.m6338IiL(iMin, i2);
        }
        if (inputStream.read() == -1) {
            return IL1Iii(queue, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static byte[] IL1Iii(Queue queue, int i) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) queue.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static byte[] ILil(InputStream inputStream) {
        LlLI1.m416llL1ii(inputStream);
        return I1I(inputStream, new ArrayDeque(20), 0);
    }
}
