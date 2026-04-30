package p048LIl;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* JADX INFO: renamed from: LI丨l.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static volatile Handler f22563I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f22564IL1Iii = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final char[] f22565ILil = new char[64];

    public static String Ilil(byte[] bArr, char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = f22564IL1Iii;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m2067iILLL1(int i, int i2, Bitmap.Config config) {
        return i * i2 * m2066L11I(config);
    }

    /* JADX INFO: renamed from: LI丨l.Ll丨1$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f22566IL1Iii;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f22566IL1Iii = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22566IL1Iii[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22566IL1Iii[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22566IL1Iii[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22566IL1Iii[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static boolean I1I(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static Handler ILL() {
        if (f22563I1I == null) {
            synchronized (Ll1.class) {
                try {
                    if (f22563I1I == null) {
                        f22563I1I = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f22563I1I;
    }

    public static boolean ILil(p184li11.IL1Iii iL1Iii, p184li11.IL1Iii iL1Iii2) {
        return iL1Iii == null ? iL1Iii2 == null : iL1Iii.iI(iL1Iii2);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static int m2062ILl(int i) {
        return Lil(i, 17);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m2063IL(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int Lil(int i, int i2) {
        return (i2 * 31) + i;
    }

    public static int LlLI1(Object obj, int i) {
        return Lil(obj == null ? 0 : obj.hashCode(), i);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m2065Ll1(float f) {
        return m2068lIiI(f, 17);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m2066L11I(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = IL1Iii.f22566IL1Iii[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                return i != 4 ? 4 : 8;
            }
        }
        return i2;
    }

    public static boolean iIlLiL(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    public static String llliI(byte[] bArr) {
        String strIlil;
        char[] cArr = f22565ILil;
        synchronized (cArr) {
            strIlil = Ilil(bArr, cArr);
        }
        return strIlil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Queue m2071lLi1LL(int i) {
        return new ArrayDeque(i);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static List m2072il(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void I11L(Runnable runnable) {
        ILL().removeCallbacks(runnable);
    }

    public static boolean I11li1(int i, int i2) {
        if (iIlLiL(i) && iIlLiL(i2)) {
            return true;
        }
        return false;
    }

    public static void IL1Iii() {
        if (iIi1()) {
        } else {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m2064IiL(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    public static boolean iIi1() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m2068lIiI(float f, int i) {
        return Lil(Float.floatToIntBits(f), i);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m2069lIlii() {
        return !iIi1();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static int m2070llL1ii(boolean z, int i) {
        return Lil(z ? 1 : 0, i);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m2073lL(Runnable runnable) {
        ILL().post(runnable);
    }
}
