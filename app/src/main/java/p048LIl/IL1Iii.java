package p048LIl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final AtomicReference f22552IL1Iii = new AtomicReference();

    /* JADX INFO: renamed from: LI丨l.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0047IL1Iii extends InputStream {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ByteBuffer f1439ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f1440 = -1;

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.f1440 = this.f1439ill.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f1439ill.hasRemaining()) {
                return this.f1439ill.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i = this.f1440;
            if (i == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f1439ill.position(i);
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f1439ill.remaining();
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (!this.f1439ill.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j, available());
            ByteBuffer byteBuffer = this.f1439ill;
            byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
            return jMin;
        }

        public C0047IL1Iii(ByteBuffer byteBuffer) {
            this.f1439ill = byteBuffer;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (!this.f1439ill.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i2, available());
            this.f1439ill.get(bArr, i, iMin);
            return iMin;
        }
    }

    public static ByteBuffer IL1Iii(File file) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                channel = randomAccessFile.getChannel();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return mappedByteBufferLoad;
            } catch (Throwable th3) {
                th = th3;
                fileChannel = channel;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ByteBuffer m2051IL(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final byte[] f22553I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f22554IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f22555ILil;

        public ILil(byte[] bArr, int i, int i2) {
            this.f22553I1I = bArr;
            this.f22554IL1Iii = i;
            this.f22555ILil = i2;
        }
    }

    public static ByteBuffer ILil(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] bArr = (byte[]) f22552IL1Iii.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[16384];
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (i < 0) {
                f22552IL1Iii.set(bArr);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return m2051IL(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static InputStream m2052iILLL1(ByteBuffer byteBuffer) {
        return new C0047IL1Iii(byteBuffer);
    }

    public static ILil I1I(ByteBuffer byteBuffer) {
        if (!byteBuffer.isReadOnly() && byteBuffer.hasArray()) {
            return new ILil(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        }
        return null;
    }

    public static byte[] Ilil(ByteBuffer byteBuffer) {
        ILil iLilI1I = I1I(byteBuffer);
        if (iLilI1I != null && iLilI1I.f22554IL1Iii == 0 && iLilI1I.f22555ILil == iLilI1I.f22553I1I.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        m2051IL(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m2053lLi1LL(ByteBuffer byteBuffer, File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        m2051IL(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Throwable th) {
            th = th;
            randomAccessFile = null;
        }
        try {
            channel = randomAccessFile.getChannel();
            channel.write(byteBuffer);
            channel.force(false);
            channel.close();
            randomAccessFile.close();
            try {
                channel.close();
            } catch (IOException unused) {
            }
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
            if (channel != null) {
                try {
                    channel.close();
                } catch (IOException unused3) {
                }
            }
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
            throw th;
        }
    }
}
