package p112iilIl;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: iilI丨l丨.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f30292IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final byte[] f30291ILil = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int[] f30290I1I = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: iilI丨l丨.I丨iL$I1I */
    public static class I1I implements ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final InputStream f30293IL1Iii;

        @Override // p112iilIl.IiL.ILil
        public int ILil(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int i3 = this.f30293IL1Iii.read(bArr, i - i2, i2);
                if (i3 == -1) {
                    break;
                }
                i2 -= i3;
            }
            return i - i2;
        }

        @Override // p112iilIl.IiL.ILil
        public short I1I() {
            return (short) (this.f30293IL1Iii.read() & 255);
        }

        @Override // p112iilIl.IiL.ILil
        public int IL1Iii() {
            return ((this.f30293IL1Iii.read() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (this.f30293IL1Iii.read() & 255);
        }

        @Override // p112iilIl.IiL.ILil
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.f30293IL1Iii.skip(j2);
                if (jSkip <= 0) {
                    if (this.f30293IL1Iii.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }

        public I1I(InputStream inputStream) {
            this.f30293IL1Iii = inputStream;
        }
    }

    /* JADX INFO: renamed from: iilI丨l丨.I丨iL$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ByteBuffer f30294IL1Iii;

        public int I1I() {
            return this.f30294IL1Iii.remaining();
        }

        public short IL1Iii(int i) {
            return this.f30294IL1Iii.getShort(i);
        }

        public int ILil(int i) {
            return this.f30294IL1Iii.getInt(i);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m10534IL(ByteOrder byteOrder) {
            this.f30294IL1Iii.order(byteOrder);
        }

        public IL1Iii(byte[] bArr, int i) {
            this.f30294IL1Iii = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }
    }

    /* JADX INFO: renamed from: iilI丨l丨.I丨iL$ILil */
    public interface ILil {
        short I1I() throws IOException;

        int IL1Iii() throws IOException;

        int ILil(byte[] bArr, int i) throws IOException;

        long skip(long j) throws IOException;
    }

    public static int ILL(IL1Iii iL1Iii) {
        ByteOrder byteOrder;
        short sIL1Iii = iL1Iii.IL1Iii(6);
        if (sIL1Iii == 19789) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (sIL1Iii == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            Log.isLoggable("ImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        iL1Iii.m10534IL(byteOrder);
        int iILil = iL1Iii.ILil(10) + 6;
        short sIL1Iii2 = iL1Iii.IL1Iii(iILil);
        for (int i = 0; i < sIL1Iii2; i++) {
            int iIL1Iii = IL1Iii(iILil, i);
            if (iL1Iii.IL1Iii(iIL1Iii) == 274) {
                short sIL1Iii3 = iL1Iii.IL1Iii(iIL1Iii + 2);
                if (sIL1Iii3 < 1 || sIL1Iii3 > 12) {
                    Log.isLoggable("ImageHeaderParser", 3);
                } else {
                    int iILil2 = iL1Iii.ILil(iIL1Iii + 4);
                    if (iILil2 < 0) {
                        Log.isLoggable("ImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("ImageHeaderParser", 3);
                        int i2 = iILil2 + f30290I1I[sIL1Iii3];
                        if (i2 > 4) {
                            Log.isLoggable("ImageHeaderParser", 3);
                        } else {
                            int i3 = iIL1Iii + 8;
                            if (i3 < 0 || i3 > iL1Iii.I1I()) {
                                Log.isLoggable("ImageHeaderParser", 3);
                            } else {
                                if (i2 >= 0 && i2 + i3 <= iL1Iii.I1I()) {
                                    return iL1Iii.IL1Iii(i3);
                                }
                                Log.isLoggable("ImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m10531L11I(byte[] bArr, int i) {
        boolean z = bArr != null && i > f30291ILil.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f30291ILil;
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

    public static void I1I(Context context, int i, int i2, Uri uri, String str) {
        if (context == null) {
            return;
        }
        InputStream inputStreamOpenInputStream = null;
        try {
        } catch (IOException e) {
            e.getMessage();
        }
        try {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                m10529lLi1LL(new ExifInterface(inputStreamOpenInputStream), new ExifInterface(str), i, i2);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
            } catch (IOException e2) {
                e2.getMessage();
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e3) {
                    e3.getMessage();
                }
            }
            throw th;
        }
    }

    public static int IL1Iii(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0036 -> B:45:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ILil(android.content.Context r3, int r4, int r5, android.net.Uri r6, android.net.Uri r7) throws java.lang.Throwable {
        /*
            if (r3 != 0) goto L3
            return
        L3:
            r0 = 0
            android.content.ContentResolver r1 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            java.io.InputStream r6 = r1.openInputStream(r6)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            androidx.exifinterface.media.ExifInterface r1 = new androidx.exifinterface.media.ExifInterface     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            java.lang.String r2 = "rw"
            android.os.ParcelFileDescriptor r0 = r3.openFileDescriptor(r7, r2)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            androidx.exifinterface.media.ExifInterface r3 = new androidx.exifinterface.media.ExifInterface     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            java.io.FileDescriptor r7 = r0.getFileDescriptor()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            m10529lLi1LL(r1, r3, r4, r5)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3e
            if (r6 == 0) goto L31
            r6.close()     // Catch: java.io.IOException -> L2d
            goto L31
        L2d:
            r3 = move-exception
            r3.getMessage()
        L31:
            r0.close()     // Catch: java.io.IOException -> L35
            goto L59
        L35:
            r3 = move-exception
            r3.getMessage()
            goto L59
        L3a:
            r3 = move-exception
            r4 = r0
            r0 = r6
            goto L5b
        L3e:
            r3 = move-exception
            r4 = r0
            r0 = r6
            goto L47
        L42:
            r3 = move-exception
            r4 = r0
            goto L5b
        L45:
            r3 = move-exception
            r4 = r0
        L47:
            r3.getMessage()     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L54
            r0.close()     // Catch: java.io.IOException -> L50
            goto L54
        L50:
            r3 = move-exception
            r3.getMessage()
        L54:
            if (r4 == 0) goto L59
            r4.close()     // Catch: java.io.IOException -> L35
        L59:
            return
        L5a:
            r3 = move-exception
        L5b:
            if (r0 == 0) goto L65
            r0.close()     // Catch: java.io.IOException -> L61
            goto L65
        L61:
            r5 = move-exception
            r5.getMessage()
        L65:
            if (r4 == 0) goto L6f
            r4.close()     // Catch: java.io.IOException -> L6b
            goto L6f
        L6b:
            r4 = move-exception
            r4.getMessage()
        L6f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p112iilIl.IiL.ILil(android.content.Context, int, int, android.net.Uri, android.net.Uri):void");
    }

    public static void Ilil(ExifInterface exifInterface, int i, int i2, String str) throws Throwable {
        try {
            m10529lLi1LL(exifInterface, new ExifInterface(str), i, i2);
        } catch (IOException e) {
            e.getMessage();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m10527IL(Context context, ExifInterface exifInterface, int i, int i2, Uri uri) {
        if (context == null) {
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        try {
            try {
                try {
                    parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
                    m10529lLi1LL(exifInterface, new ExifInterface(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), i, i2);
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException e) {
                    e.getMessage();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                }
            } catch (Throwable th) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (IOException e2) {
                        e2.getMessage();
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.getMessage();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m10529lLi1LL(ExifInterface exifInterface, ExifInterface exifInterface2, int i, int i2) throws Throwable {
        String[] strArr = {ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_DATETIME, ExifInterface.TAG_DATETIME_DIGITIZED, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_FLASH, ExifInterface.TAG_FOCAL_LENGTH, ExifInterface.TAG_GPS_ALTITUDE, ExifInterface.TAG_GPS_ALTITUDE_REF, ExifInterface.TAG_GPS_DATESTAMP, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_PROCESSING_METHOD, ExifInterface.TAG_GPS_TIMESTAMP, ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, ExifInterface.TAG_MAKE, ExifInterface.TAG_MODEL, ExifInterface.TAG_SUBSEC_TIME, ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, ExifInterface.TAG_WHITE_BALANCE};
        for (int i3 = 0; i3 < 22; i3++) {
            String str = strArr[i3];
            String attribute = exifInterface.getAttribute(str);
            if (!TextUtils.isEmpty(attribute)) {
                exifInterface2.setAttribute(str, attribute);
            }
        }
        exifInterface2.setAttribute(ExifInterface.TAG_IMAGE_WIDTH, String.valueOf(i));
        exifInterface2.setAttribute(ExifInterface.TAG_IMAGE_LENGTH, String.valueOf(i2));
        exifInterface2.setAttribute(ExifInterface.TAG_ORIENTATION, "0");
        exifInterface2.saveAttributes();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final int m10530Ll1(byte[] bArr, int i) {
        if (this.f30292IL1Iii.ILil(bArr, i) != i) {
            Log.isLoggable("ImageHeaderParser", 3);
            return -1;
        }
        if (m10531L11I(bArr, i)) {
            return ILL(new IL1Iii(bArr, i));
        }
        Log.isLoggable("ImageHeaderParser", 3);
        return -1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m10532iILLL1() throws IOException {
        if (!m10528IiL(this.f30292IL1Iii.IL1Iii())) {
            Log.isLoggable("ImageHeaderParser", 3);
            return -1;
        }
        int iM10533il = m10533il();
        if (iM10533il != -1) {
            return m10530Ll1(new byte[iM10533il], iM10533il);
        }
        Log.isLoggable("ImageHeaderParser", 3);
        return -1;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m10533il() throws IOException {
        while (this.f30292IL1Iii.I1I() == 255) {
            short sI1I = this.f30292IL1Iii.I1I();
            if (sI1I == 218) {
                return -1;
            }
            if (sI1I == 217) {
                Log.isLoggable("ImageHeaderParser", 3);
                return -1;
            }
            int iIL1Iii = this.f30292IL1Iii.IL1Iii() - 2;
            if (sI1I == 225) {
                return iIL1Iii;
            }
            long j = iIL1Iii;
            if (this.f30292IL1Iii.skip(j) != j) {
                Log.isLoggable("ImageHeaderParser", 3);
                return -1;
            }
        }
        Log.isLoggable("ImageHeaderParser", 3);
        return -1;
    }

    public IiL(InputStream inputStream) {
        this.f30292IL1Iii = new I1I(inputStream);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m10528IiL(int i) {
        if ((i & 65496) != 65496 && i != 19789 && i != 18761) {
            return false;
        }
        return true;
    }
}
