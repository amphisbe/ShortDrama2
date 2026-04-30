package p044LI1l;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: LI1丨l.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IiL implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final Logger f22398LLL = Logger.getLogger(IiL.class.getName());

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ILil f1271IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f1272L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ILil f1273LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RandomAccessFile f1274ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final byte[] f1275lliiI1 = new byte[16];

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f1276;

    /* JADX INFO: renamed from: LI1丨l.I丨iL$I1I */
    public final class I1I extends InputStream {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f1278ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f1279;

        public /* synthetic */ I1I(IiL iiL, ILil iLil, IL1Iii iL1Iii) {
            this(iLil);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            IiL.LlLI1(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.f1279;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            IiL.this.m1845LlLLL(this.f1278ill, bArr, i, i2);
            this.f1278ill = IiL.this.m1851LLlI1(this.f1278ill + i2);
            this.f1279 -= i2;
            return i2;
        }

        public I1I(ILil iLil) {
            this.f1278ill = IiL.this.m1851LLlI1(iLil.f22403IL1Iii + 4);
            this.f1279 = iLil.f22404ILil;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f1279 == 0) {
                return -1;
            }
            IiL.this.f1274ill.seek(this.f1278ill);
            int i = IiL.this.f1274ill.read();
            this.f1278ill = IiL.this.m1851LLlI1(this.f1278ill + 1);
            this.f1279--;
            return i;
        }
    }

    /* JADX INFO: renamed from: LI1丨l.I丨iL$IL1Iii */
    public class IL1Iii implements IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f22400IL1Iii = true;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ StringBuilder f22401ILil;

        public IL1Iii(StringBuilder sb) {
            this.f22401ILil = sb;
        }

        @Override // p044LI1l.IiL.IL
        public void IL1Iii(InputStream inputStream, int i) {
            if (this.f22400IL1Iii) {
                this.f22400IL1Iii = false;
            } else {
                this.f22401ILil.append(", ");
            }
            this.f22401ILil.append(i);
        }
    }

    /* JADX INFO: renamed from: LI1丨l.I丨iL$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final ILil f22402I1I = new ILil(0, 0);

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f22403IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f22404ILil;

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f22403IL1Iii + ", length = " + this.f22404ILil + "]";
        }

        public ILil(int i, int i2) {
            this.f22403IL1Iii = i;
            this.f22404ILil = i2;
        }
    }

    /* JADX INFO: renamed from: LI1丨l.I丨iL$I丨L, reason: invalid class name */
    public interface IL {
        void IL1Iii(InputStream inputStream, int i) throws IOException;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static void m1840L1l(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            llI(bArr, i, i2);
            i += 4;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized void m1842IiL() {
        try {
            m1850(4096, 0, 0, 0);
            this.f1272L11 = 0;
            ILil iLil = ILil.f22402I1I;
            this.f1273LlIl = iLil;
            this.f1271IIiI = iLil;
            if (this.f1276 > 4096) {
                LL1IL(4096);
            }
            this.f1276 = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean Lil() {
        return this.f1272L11 == 0;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public synchronized void m1844Ll1(IL il2) {
        int iM1851LLlI1 = this.f1273LlIl.f22403IL1Iii;
        for (int i = 0; i < this.f1272L11; i++) {
            ILil iLilIIi1 = iIi1(iM1851LLlI1);
            il2.IL1Iii(new I1I(this, iLilIIi1, null), iLilIIi1.f22404ILil);
            iM1851LLlI1 = m1851LLlI1(iLilIIi1.f22403IL1Iii + 4 + iLilIIi1.f22404ILil);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f1274ill.close();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized void m1846iILLL1(byte[] bArr, int i, int i2) {
        int iM1851LLlI1;
        try {
            LlLI1(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            ILL(i2);
            boolean zLil = Lil();
            if (zLil) {
                iM1851LLlI1 = 16;
            } else {
                ILil iLil = this.f1271IIiI;
                iM1851LLlI1 = m1851LLlI1(iLil.f22403IL1Iii + 4 + iLil.f22404ILil);
            }
            ILil iLil2 = new ILil(iM1851LLlI1, i2);
            llI(this.f1275lliiI1, 0, i2);
            m1847lIII(iLil2.f22403IL1Iii, this.f1275lliiI1, 0, 4);
            m1847lIII(iLil2.f22403IL1Iii + 4, bArr, i, i2);
            m1850(this.f1276, this.f1272L11 + 1, zLil ? iLil2.f22403IL1Iii : this.f1273LlIl.f22403IL1Iii, iLil2.f22403IL1Iii);
            this.f1271IIiI = iLil2;
            this.f1272L11++;
            if (zLil) {
                this.f1273LlIl = iLil2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1848lLi1LL(byte[] bArr) {
        m1846iILLL1(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public synchronized void m18521() {
        try {
            if (Lil()) {
                throw new NoSuchElementException();
            }
            if (this.f1272L11 == 1) {
                m1842IiL();
            } else {
                ILil iLil = this.f1273LlIl;
                int iM1851LLlI1 = m1851LLlI1(iLil.f22403IL1Iii + 4 + iLil.f22404ILil);
                m1845LlLLL(iM1851LLlI1, this.f1275lliiI1, 0, 4);
                int iI11li1 = I11li1(this.f1275lliiI1, 0);
                m1850(this.f1276, this.f1272L11 - 1, iM1851LLlI1, this.f1271IIiI.f22403IL1Iii);
                this.f1272L11--;
                this.f1273LlIl = new ILil(iM1851LLlI1, iI11li1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static int I11li1(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m1838ILl(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileM1841lIlii = m1841lIlii(file2);
        try {
            randomAccessFileM1841lIlii.setLength(4096L);
            randomAccessFileM1841lIlii.seek(0L);
            byte[] bArr = new byte[16];
            m1840L1l(bArr, 4096, 0, 0, 0);
            randomAccessFileM1841lIlii.write(bArr);
            randomAccessFileM1841lIlii.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileM1841lIlii.close();
            throw th;
        }
    }

    public static Object LlLI1(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static RandomAccessFile m1841lIlii(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    public static void llI(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public final void ILL(int i) throws IOException {
        int i2 = i + 4;
        int iM1849l = m1849l();
        if (iM1849l >= i2) {
            return;
        }
        int i3 = this.f1276;
        do {
            iM1849l += i3;
            i3 <<= 1;
        } while (iM1849l < i2);
        LL1IL(i3);
        ILil iLil = this.f1271IIiI;
        int iM1851LLlI1 = m1851LLlI1(iLil.f22403IL1Iii + 4 + iLil.f22404ILil);
        if (iM1851LLlI1 < this.f1273LlIl.f22403IL1Iii) {
            FileChannel channel = this.f1274ill.getChannel();
            channel.position(this.f1276);
            long j = iM1851LLlI1 - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.f1271IIiI.f22403IL1Iii;
        int i5 = this.f1273LlIl.f22403IL1Iii;
        if (i4 < i5) {
            int i6 = (this.f1276 + i4) - 16;
            m1850(i3, this.f1272L11, i5, i6);
            this.f1271IIiI = new ILil(i6, this.f1271IIiI.f22404ILil);
        } else {
            m1850(i3, this.f1272L11, i5, i4);
        }
        this.f1276 = i3;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int m1843L111() {
        if (this.f1272L11 == 0) {
            return 16;
        }
        ILil iLil = this.f1271IIiI;
        int i = iLil.f22403IL1Iii;
        int i2 = this.f1273LlIl.f22403IL1Iii;
        return i >= i2 ? (i - i2) + 4 + iLil.f22404ILil + 16 : (((i + 4) + iLil.f22404ILil) + this.f1276) - i2;
    }

    public final void LL1IL(int i) throws IOException {
        this.f1274ill.setLength(i);
        this.f1274ill.getChannel().force(true);
    }

    public final ILil iIi1(int i) throws IOException {
        if (i == 0) {
            return ILil.f22402I1I;
        }
        this.f1274ill.seek(i);
        return new ILil(i, this.f1274ill.readInt());
    }

    public final void iIlLiL() throws IOException {
        this.f1274ill.seek(0L);
        this.f1274ill.readFully(this.f1275lliiI1);
        int iI11li1 = I11li1(this.f1275lliiI1, 0);
        this.f1276 = iI11li1;
        if (iI11li1 <= this.f1274ill.length()) {
            this.f1272L11 = I11li1(this.f1275lliiI1, 4);
            int iI11li12 = I11li1(this.f1275lliiI1, 8);
            int iI11li13 = I11li1(this.f1275lliiI1, 12);
            this.f1273LlIl = iIi1(iI11li12);
            this.f1271IIiI = iIi1(iI11li13);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f1276 + ", Actual length: " + this.f1274ill.length());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append("fileLength=");
        sb.append(this.f1276);
        sb.append(", size=");
        sb.append(this.f1272L11);
        sb.append(", first=");
        sb.append(this.f1273LlIl);
        sb.append(", last=");
        sb.append(this.f1271IIiI);
        sb.append(", element lengths=[");
        try {
            m1844Ll1(new IL1Iii(sb));
        } catch (IOException e) {
            f22398LLL.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final int m1849l() {
        return this.f1276 - m1843L111();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m1850(int i, int i2, int i3, int i4) throws IOException {
        m1840L1l(this.f1275lliiI1, i, i2, i3, i4);
        this.f1274ill.seek(0L);
        this.f1274ill.write(this.f1275lliiI1);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final int m1851LLlI1(int i) {
        int i2 = this.f1276;
        return i < i2 ? i : (i + 16) - i2;
    }

    public IiL(File file) throws IOException {
        if (!file.exists()) {
            m1838ILl(file);
        }
        this.f1274ill = m1841lIlii(file);
        iIlLiL();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m1845LlLLL(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iM1851LLlI1 = m1851LLlI1(i);
        int i4 = iM1851LLlI1 + i3;
        int i5 = this.f1276;
        if (i4 <= i5) {
            this.f1274ill.seek(iM1851LLlI1);
            this.f1274ill.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iM1851LLlI1;
        this.f1274ill.seek(iM1851LLlI1);
        this.f1274ill.readFully(bArr, i2, i6);
        this.f1274ill.seek(16L);
        this.f1274ill.readFully(bArr, i2 + i6, i3 - i6);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m1847lIII(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iM1851LLlI1 = m1851LLlI1(i);
        int i4 = iM1851LLlI1 + i3;
        int i5 = this.f1276;
        if (i4 <= i5) {
            this.f1274ill.seek(iM1851LLlI1);
            this.f1274ill.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iM1851LLlI1;
        this.f1274ill.seek(iM1851LLlI1);
        this.f1274ill.write(bArr, i2, i6);
        this.f1274ill.seek(16L);
        this.f1274ill.write(bArr, i2 + i6, i3 - i6);
    }
}
