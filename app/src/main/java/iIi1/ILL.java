package iIi1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p075L11I.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ThreadLocal f29978IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ThreadLocal f29979ILil = new ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ThreadLocal f29977I1I = new I1I();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final ThreadLocal f15216IL = new IL();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final float f29980Ilil = (float) (Math.sqrt(2.0d) / 2.0d);

    public class I1I extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    public class IL1Iii extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    public class ILil extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: iIi1.ILL$I丨L, reason: invalid class name */
    public class IL extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m10116L11I(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (527 * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m10120il(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    public static void I1I(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static void IL1Iii(Path path, float f, float f2, float f3) {
        com.airbnb.lottie.I1I.IL1Iii("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = (PathMeasure) f29978IL1Iii.get();
        Path path2 = (Path) f29979ILil.get();
        Path path3 = (Path) f29977I1I.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            com.airbnb.lottie.I1I.ILil("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            com.airbnb.lottie.I1I.ILil("applyTrimPathIfNeeded");
            return;
        }
        float f4 = f * length;
        float f5 = f2 * length;
        float f6 = f3 * length;
        float fMin = Math.min(f4, f5) + f6;
        float fMax = Math.max(f4, f5) + f6;
        if (fMin >= length && fMax >= length) {
            fMin = AbstractC3359il.m10143lLi1LL(fMin, length);
            fMax = AbstractC3359il.m10143lLi1LL(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = AbstractC3359il.m10143lLi1LL(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = AbstractC3359il.m10143lLi1LL(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            com.airbnb.lottie.I1I.ILil("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        com.airbnb.lottie.I1I.ILil("applyTrimPathIfNeeded");
    }

    public static boolean ILL(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    public static void ILil(Path path, lL lLVar) {
        if (lLVar == null || lLVar.ILL()) {
            return;
        }
        IL1Iii(path, ((p247il.IL) lLVar.m2773L11I()).LlLI1() / 100.0f, ((p247il.IL) lLVar.m2775lLi1LL()).LlLI1() / 100.0f, ((p247il.IL) lLVar.m2774iILLL1()).LlLI1() / 360.0f);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m10112ILl(Canvas canvas, RectF rectF, Paint paint, int i) {
        com.airbnb.lottie.I1I.IL1Iii("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        com.airbnb.lottie.I1I.ILil("Utils#saveLayer");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Path m10113IL(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f = pointF.x + pointF3.x;
        float f2 = pointF.y + pointF3.y;
        float f3 = pointF2.x;
        float f4 = f3 + pointF4.x;
        float f5 = pointF2.y;
        path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        return path;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m10114IiL(Matrix matrix) {
        float[] fArr = (float[]) f15216IL.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static float m10117iILLL1(Matrix matrix) {
        float[] fArr = (float[]) f15216IL.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = f29980Ilil;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m10118lIiI(Canvas canvas, RectF rectF, Paint paint) {
        m10112ILl(canvas, rectF, paint, 31);
    }

    public static float Ilil() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Bitmap m10115Ll1(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static float m10119lLi1LL(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }
}
