package p112iilIl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.net.Uri;
import android.os.AsyncTask;
import android.view.WindowManager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import iLLlI.ILil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class IL1Iii {
    public static boolean ILil(Bitmap bitmap, BitmapFactory.Options options) {
        if ((bitmap != null ? bitmap.getByteCount() : 0) <= m10526il()) {
            return false;
        }
        options.inSampleSize *= 2;
        return true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m10521IiL(Context context, Uri uri) {
        int iM10532iILLL1 = 0;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return 0;
            }
            iM10532iILLL1 = new IiL(inputStreamOpenInputStream).m10532iILLL1();
            I1I(inputStreamOpenInputStream);
            return iM10532iILLL1;
        } catch (IOException unused) {
            uri.toString();
            return iM10532iILLL1;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m10524iILLL1(int i) {
        return (i == 2 || i == 7 || i == 4 || i == 5) ? -1 : 1;
    }

    public static void I1I(Closeable closeable) {
        if (closeable == null || !(closeable instanceof Closeable)) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static int IL1Iii(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getSize(point);
        }
        int iSqrt = (int) Math.sqrt(Math.pow(point.x, 2.0d) + Math.pow(point.y, 2.0d));
        Canvas canvas = new Canvas();
        int iMin = Math.min(canvas.getMaximumBitmapWidth(), canvas.getMaximumBitmapHeight());
        if (iMin > 0) {
            iSqrt = Math.min(iSqrt, iMin);
        }
        int iILil = IL.ILil();
        return iILil > 0 ? Math.min(iSqrt, iILil) : iSqrt;
    }

    public static boolean ILL(Uri uri) {
        return uri != null && "content".equals(uri.getScheme());
    }

    public static void Ilil(Context context, Uri uri, Uri uri2, int i, int i2, ILil iLil) {
        new p245iLL.ILil(context, uri, uri2, i, i2, iLil).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m10520IL(int i, int i2) {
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

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Bitmap m10522Ll1(Bitmap bitmap, Matrix matrix) {
        try {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                if (bitmap.sameAs(bitmapCreateBitmap)) {
                    return bitmap;
                }
                return bitmapCreateBitmap;
            } catch (OutOfMemoryError unused) {
                return bitmap;
            }
        } catch (OutOfMemoryError unused2) {
            return bitmap;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int[] m10523L11I(Context context, Uri uri) {
        InputStream inputStreamOpenInputStream;
        if (iILLL1.LlLI1(uri.toString())) {
            return new int[]{0, 0};
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeStream(context.getContentResolver().openInputStream(uri), null, options);
            options.inSampleSize = m10520IL(options.outWidth, options.outHeight);
        } catch (Exception e) {
            e.printStackTrace();
        }
        options.inJustDecodeBounds = false;
        boolean z = false;
        Bitmap bitmapDecodeStream = null;
        while (!z) {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            } catch (IOException unused) {
            } catch (OutOfMemoryError unused2) {
                options.inSampleSize *= 2;
            }
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                I1I(inputStreamOpenInputStream);
                if (!ILil(bitmapDecodeStream, options)) {
                    z = true;
                }
            } catch (Throwable th) {
                I1I(inputStreamOpenInputStream);
                throw th;
            }
        }
        if (bitmapDecodeStream == null) {
            return new int[]{0, 0};
        }
        return new int[]{bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight()};
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m10525lLi1LL(int i) {
        switch (i) {
            case 3:
            case 4:
                return SubsamplingScaleImageView.ORIENTATION_180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return SubsamplingScaleImageView.ORIENTATION_270;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static long m10526il() {
        long j = Runtime.getRuntime().totalMemory();
        if (j > 104857600) {
            return 104857600L;
        }
        return j;
    }
}
