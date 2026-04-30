package LIIiL;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class I1I {
    public static int[] ILil(int i, int i2) {
        int i3 = -1;
        if (i == 0 && i2 == 0) {
            return new int[]{-1, -1};
        }
        int iIL1Iii = IL1Iii(i, i2);
        long jI1I = I1I();
        boolean z = false;
        int i4 = iIL1Iii;
        int i5 = -1;
        while (!z) {
            i3 = i / i4;
            i5 = i2 / i4;
            if (i3 * i5 * 4 > jI1I) {
                i4 *= 2;
            } else {
                z = true;
            }
        }
        return new int[]{i3, i5};
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Ilil(android.content.Context r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: LIIiL.I1I.Ilil(android.content.Context, java.lang.String):void");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m1890IL(Context context, String str) {
        ExifInterface exifInterface;
        InputStream inputStreamIL1Iii = null;
        try {
            try {
                if (p026I1L.I1I.I1I(str)) {
                    inputStreamIL1Iii = p159liIlil.ILil.IL1Iii(context, Uri.parse(str));
                    exifInterface = new ExifInterface(inputStreamIL1Iii);
                } else {
                    exifInterface = new ExifInterface(str);
                }
                int attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    Ll1.IL1Iii(inputStreamIL1Iii);
                    return SubsamplingScaleImageView.ORIENTATION_180;
                }
                if (attributeInt == 6) {
                    Ll1.IL1Iii(inputStreamIL1Iii);
                    return 90;
                }
                if (attributeInt != 8) {
                    Ll1.IL1Iii(inputStreamIL1Iii);
                    return 0;
                }
                Ll1.IL1Iii(inputStreamIL1Iii);
                return SubsamplingScaleImageView.ORIENTATION_270;
            } catch (Exception e) {
                e.printStackTrace();
                Ll1.IL1Iii(inputStreamIL1Iii);
                return 0;
            }
        } catch (Throwable th) {
            Ll1.IL1Iii(inputStreamIL1Iii);
            throw th;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1891iILLL1(Bitmap bitmap, FileOutputStream fileOutputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
                    fileOutputStream.write(byteArrayOutputStream2.toByteArray());
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    Ll1.IL1Iii(fileOutputStream);
                    Ll1.IL1Iii(byteArrayOutputStream2);
                } catch (Exception e) {
                    e = e;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    e.printStackTrace();
                    Ll1.IL1Iii(fileOutputStream);
                    Ll1.IL1Iii(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    Ll1.IL1Iii(fileOutputStream);
                    Ll1.IL1Iii(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static int IL1Iii(int i, int i2) {
        if (i % 2 == 1) {
            i++;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        int iMax = Math.max(i, i2);
        float fMin = Math.min(i, i2) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d));
            }
            int i3 = iMax / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Bitmap m1892lLi1LL(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static long I1I() {
        long j = Runtime.getRuntime().totalMemory();
        if (j > 104857600) {
            return 104857600L;
        }
        return j;
    }
}
