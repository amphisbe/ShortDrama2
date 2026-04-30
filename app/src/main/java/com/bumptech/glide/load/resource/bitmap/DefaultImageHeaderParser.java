package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.core.view.InputDeviceCompat;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import p048LIl.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final byte[] f24899IL1Iii = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int[] f24900ILil = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static final class I1I implements Reader {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final InputStream f24901IL1Iii;

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int ILil(byte[] bArr, int i) throws Reader.EndOfFileException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f24901IL1Iii.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i2;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short I1I() throws IOException {
            int i = this.f24901IL1Iii.read();
            if (i != -1) {
                return (short) i;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.f24901IL1Iii.skip(j2);
                if (jSkip <= 0) {
                    if (this.f24901IL1Iii.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }

        public I1I(InputStream inputStream) {
            this.f24901IL1Iii = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int IL1Iii() {
            return (I1I() << 8) | I1I();
        }
    }

    public static final class IL1Iii implements Reader {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ByteBuffer f24902IL1Iii;

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short I1I() throws Reader.EndOfFileException {
            if (this.f24902IL1Iii.remaining() >= 1) {
                return (short) (this.f24902IL1Iii.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int ILil(byte[] bArr, int i) {
            int iMin = Math.min(i, this.f24902IL1Iii.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f24902IL1Iii.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j) {
            int iMin = (int) Math.min(this.f24902IL1Iii.remaining(), j);
            ByteBuffer byteBuffer = this.f24902IL1Iii;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }

        public IL1Iii(ByteBuffer byteBuffer) {
            this.f24902IL1Iii = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int IL1Iii() {
            return (I1I() << 8) | I1I();
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ByteBuffer f24903IL1Iii;

        public short IL1Iii(int i) {
            if (I1I(i, 2)) {
                return this.f24903IL1Iii.getShort(i);
            }
            return (short) -1;
        }

        public int ILil(int i) {
            if (I1I(i, 4)) {
                return this.f24903IL1Iii.getInt(i);
            }
            return -1;
        }

        public final boolean I1I(int i, int i2) {
            return this.f24903IL1Iii.remaining() - i >= i2;
        }

        public void Ilil(ByteOrder byteOrder) {
            this.f24903IL1Iii.order(byteOrder);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int m4259IL() {
            return this.f24903IL1Iii.remaining();
        }

        public ILil(byte[] bArr, int i) {
            this.f24903IL1Iii = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }
    }

    public interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        short I1I() throws IOException;

        int IL1Iii() throws IOException;

        int ILil(byte[] bArr, int i) throws IOException;

        long skip(long j) throws IOException;
    }

    public static int ILL(ILil iLil) {
        ByteOrder byteOrder;
        short sIL1Iii = iLil.IL1Iii(6);
        if (sIL1Iii == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (sIL1Iii != 19789) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        iLil.Ilil(byteOrder);
        int iILil = iLil.ILil(10) + 6;
        short sIL1Iii2 = iLil.IL1Iii(iILil);
        for (int i = 0; i < sIL1Iii2; i++) {
            int iIlil = Ilil(iILil, i);
            if (iLil.IL1Iii(iIlil) == 274) {
                short sIL1Iii3 = iLil.IL1Iii(iIlil + 2);
                if (sIL1Iii3 < 1 || sIL1Iii3 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int iILil2 = iLil.ILil(iIlil + 4);
                    if (iILil2 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i2 = iILil2 + f24900ILil[sIL1Iii3];
                        if (i2 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i3 = iIlil + 8;
                            if (i3 < 0 || i3 > iLil.m4259IL()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i2 >= 0 && i2 + i3 <= iLil.m4259IL()) {
                                    return iLil.IL1Iii(i3);
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    public static int Ilil(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m4252IiL(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m4254L11I(byte[] bArr, int i) {
        boolean z = bArr != null && i > f24899IL1Iii.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f24899IL1Iii;
                if (i2 >= bArr2.length) {
                    break;
                }
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
                i2++;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m4257lLi1LL(Reader reader, p073L1l.ILil iLil) throws IOException {
        try {
            if (!m4252IiL(reader.IL1Iii())) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iM4258il = m4258il(reader);
            if (iM4258il == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) iLil.I1I(iM4258il, byte[].class);
            try {
                return m4253Ll1(reader, bArr, iM4258il);
            } finally {
                iLil.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int I1I(InputStream inputStream, p073L1l.ILil iLil) {
        return m4257lLi1LL(new I1I((InputStream) ILL.m2054IL(inputStream)), (p073L1l.ILil) ILL.m2054IL(iLil));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int IL1Iii(ByteBuffer byteBuffer, p073L1l.ILil iLil) {
        return m4257lLi1LL(new IL1Iii((ByteBuffer) ILL.m2054IL(byteBuffer)), (p073L1l.ILil) ILL.m2054IL(iLil));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType ILil(InputStream inputStream) {
        return m4255iILLL1(new I1I((InputStream) ILL.m2054IL(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: I丨L */
    public ImageHeaderParser.ImageType mo1305IL(ByteBuffer byteBuffer) {
        return m4255iILLL1(new IL1Iii((ByteBuffer) ILL.m2054IL(byteBuffer)));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final int m4253Ll1(Reader reader, byte[] bArr, int i) {
        if (reader.ILil(bArr, i) != i) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        if (m4254L11I(bArr, i)) {
            return ILL(new ILil(bArr, i));
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ImageHeaderParser.ImageType m4255iILLL1(Reader reader) throws IOException {
        try {
            int iIL1Iii = reader.IL1Iii();
            if (iIL1Iii == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iI1I = (iIL1Iii << 8) | reader.I1I();
            if (iI1I == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iI1I2 = (iI1I << 8) | reader.I1I();
            if (iI1I2 == -1991225785) {
                reader.skip(21L);
                try {
                    if (reader.I1I() >= 3) {
                        return ImageHeaderParser.ImageType.PNG_A;
                    }
                    return ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iI1I2 != 1380533830) {
                return m4256lIiI(reader, iI1I2);
            }
            reader.skip(4L);
            if (((reader.IL1Iii() << 16) | reader.IL1Iii()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iIL1Iii2 = (reader.IL1Iii() << 16) | reader.IL1Iii();
            if ((iIL1Iii2 & InputDeviceCompat.SOURCE_ANY) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i = iIL1Iii2 & 255;
            if (i == 88) {
                reader.skip(4L);
                short sI1I = reader.I1I();
                if ((sI1I & 2) != 0) {
                    return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                }
                if ((sI1I & 16) != 0) {
                    return ImageHeaderParser.ImageType.WEBP_A;
                }
                return ImageHeaderParser.ImageType.WEBP;
            }
            if (i == 76) {
                reader.skip(4L);
                if ((reader.I1I() & 8) != 0) {
                    return ImageHeaderParser.ImageType.WEBP_A;
                }
                return ImageHeaderParser.ImageType.WEBP;
            }
            return ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final ImageHeaderParser.ImageType m4256lIiI(Reader reader, int i) throws IOException {
        boolean z;
        if (((reader.IL1Iii() << 16) | reader.IL1Iii()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int iIL1Iii = (reader.IL1Iii() << 16) | reader.IL1Iii();
        if (iIL1Iii == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i2 = 0;
        if (iIL1Iii == 1635150182) {
            z = true;
        } else {
            z = false;
        }
        reader.skip(4L);
        int i3 = i - 16;
        if (i3 % 4 == 0) {
            while (i2 < 5 && i3 > 0) {
                int iIL1Iii2 = (reader.IL1Iii() << 16) | reader.IL1Iii();
                if (iIL1Iii2 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (iIL1Iii2 == 1635150182) {
                    z = true;
                }
                i2++;
                i3 -= 4;
            }
        }
        if (z) {
            return ImageHeaderParser.ImageType.AVIF;
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m4258il(Reader reader) throws IOException {
        while (reader.I1I() == 255) {
            short sI1I = reader.I1I();
            if (sI1I == 218) {
                return -1;
            }
            if (sI1I == 217) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iIL1Iii = reader.IL1Iii() - 2;
            if (sI1I != 225) {
                long j = iIL1Iii;
                if (reader.skip(j) != j) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                    return -1;
                }
            } else {
                return iIL1Iii;
            }
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }
}
