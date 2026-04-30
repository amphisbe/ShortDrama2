package p039L11;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p048LIl.ILL;
import p073L1l.IL;

/* JADX INFO: renamed from: L11丨.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC1227LLlI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Paint f22058I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Paint f22059IL1Iii = new Paint(6);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Paint f22060ILil = new Paint(7);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Lock f22061Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Set f956IL;

    /* JADX INFO: renamed from: L11丨.丨丨LLlI1$I1I */
    public static final class I1I implements Lock {
        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j, TimeUnit timeUnit) {
            return true;
        }
    }

    /* JADX INFO: renamed from: L11丨.丨丨LLlI1$IL1Iii */
    public class IL1Iii implements ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f22062IL1Iii;

        public IL1Iii(int i) {
            this.f22062IL1Iii = i;
        }

        @Override // p039L11.AbstractC1227LLlI1.ILil
        public void IL1Iii(Canvas canvas, Paint paint, RectF rectF) {
            int i = this.f22062IL1Iii;
            canvas.drawRoundRect(rectF, i, i, paint);
        }
    }

    /* JADX INFO: renamed from: L11丨.丨丨LLlI1$ILil */
    public interface ILil {
        void IL1Iii(Canvas canvas, Paint paint, RectF rectF);
    }

    public static void Ilil(Canvas canvas) {
        canvas.setBitmap(null);
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f956IL = hashSet;
        f22061Ilil = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new I1I();
        Paint paint = new Paint(7);
        f22058I1I = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public static void IL1Iii(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        Lock lock = f22061Ilil;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f22059IL1Iii);
            Ilil(canvas);
            lock.unlock();
        } catch (Throwable th) {
            f22061Ilil.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Bitmap.Config m1310IiL(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
    }

    public static Bitmap Lil(IL il2, Bitmap bitmap, int i) {
        ILL.IL1Iii(i > 0, "roundingRadius must be greater than 0.");
        return LlLI1(il2, bitmap, new IL1Iii(i));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m1311Ll1(int i, Matrix matrix) {
        switch (i) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Lock m1312L11I() {
        return f22061Ilil;
    }

    public static Bitmap I1I(IL il2, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() <= i && bitmap.getHeight() <= i2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        Log.isLoggable("TransformationUtils", 2);
        return m1316lLi1LL(il2, bitmap, i, i2);
    }

    public static Bitmap.Config ILL(Bitmap bitmap) {
        if (bitmap.getConfig() != null) {
            return bitmap.getConfig();
        }
        return Bitmap.Config.ARGB_8888;
    }

    public static Bitmap ILil(IL il2, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo2723IL = il2.mo2723IL(i, i2, ILL(bitmap));
        m1315llL1ii(bitmap, bitmapMo2723IL);
        IL1Iii(bitmap, bitmapMo2723IL, matrix);
        return bitmapMo2723IL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Bitmap m1308ILl(IL il2, Bitmap bitmap, int i) {
        if (!m1314lIiI(i)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m1311Ll1(i, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap bitmapMo2723IL = il2.mo2723IL(Math.round(rectF.width()), Math.round(rectF.height()), ILL(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        bitmapMo2723IL.setHasAlpha(bitmap.hasAlpha());
        IL1Iii(bitmap, bitmapMo2723IL, matrix);
        return bitmapMo2723IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Bitmap m1309IL(IL il2, Bitmap bitmap, int i, int i2) {
        int iMin = Math.min(i, i2);
        float f = iMin;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f / width, f / height);
        float f3 = width * fMax;
        float f4 = fMax * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap bitmapM1313iILLL1 = m1313iILLL1(il2, bitmap);
        Bitmap bitmapMo2723IL = il2.mo2723IL(iMin, iMin, m1310IiL(bitmap));
        bitmapMo2723IL.setHasAlpha(true);
        Lock lock = f22061Ilil;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo2723IL);
            canvas.drawCircle(f2, f2, f2, f22060ILil);
            canvas.drawBitmap(bitmapM1313iILLL1, (Rect) null, rectF, f22058I1I);
            Ilil(canvas);
            lock.unlock();
            if (!bitmapM1313iILLL1.equals(bitmap)) {
                il2.I1I(bitmapM1313iILLL1);
            }
            return bitmapMo2723IL;
        } catch (Throwable th) {
            f22061Ilil.unlock();
            throw th;
        }
    }

    public static Bitmap LlLI1(IL il2, Bitmap bitmap, ILil iLil) {
        Bitmap.Config configM1310IiL = m1310IiL(bitmap);
        Bitmap bitmapM1313iILLL1 = m1313iILLL1(il2, bitmap);
        Bitmap bitmapMo2723IL = il2.mo2723IL(bitmapM1313iILLL1.getWidth(), bitmapM1313iILLL1.getHeight(), configM1310IiL);
        bitmapMo2723IL.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapM1313iILLL1, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapMo2723IL.getWidth(), bitmapMo2723IL.getHeight());
        Lock lock = f22061Ilil;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo2723IL);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            iLil.IL1Iii(canvas, paint, rectF);
            Ilil(canvas);
            lock.unlock();
            if (!bitmapM1313iILLL1.equals(bitmap)) {
                il2.I1I(bitmapM1313iILLL1);
            }
            return bitmapMo2723IL;
        } catch (Throwable th) {
            f22061Ilil.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Bitmap m1313iILLL1(IL il2, Bitmap bitmap) {
        Bitmap.Config configM1310IiL = m1310IiL(bitmap);
        if (configM1310IiL.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapMo2723IL = il2.mo2723IL(bitmap.getWidth(), bitmap.getHeight(), configM1310IiL);
        new Canvas(bitmapMo2723IL).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapMo2723IL;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m1314lIiI(int i) {
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m1315llL1ii(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Bitmap m1316lLi1LL(IL il2, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        float fMin = Math.min(i / bitmap.getWidth(), i2 / bitmap.getHeight());
        int iRound = Math.round(bitmap.getWidth() * fMin);
        int iRound2 = Math.round(bitmap.getHeight() * fMin);
        if (bitmap.getWidth() == iRound && bitmap.getHeight() == iRound2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        Bitmap bitmapMo2723IL = il2.mo2723IL((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), ILL(bitmap));
        m1315llL1ii(bitmap, bitmapMo2723IL);
        if (Log.isLoggable("TransformationUtils", 2)) {
            bitmap.getWidth();
            bitmap.getHeight();
            bitmapMo2723IL.getWidth();
            bitmapMo2723IL.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        IL1Iii(bitmap, bitmapMo2723IL, matrix);
        return bitmapMo2723IL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m1317il(int i) {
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
}
