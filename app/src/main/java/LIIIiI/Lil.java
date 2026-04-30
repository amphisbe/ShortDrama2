package LIIIiI;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Lil extends Number {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final long f1298I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final Unsafe f22435LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final long f1301iI1iI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public volatile transient int f1303L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public volatile transient ILil[] f1304ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public volatile transient long f1305;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final ThreadLocal f1300LlIl = new ThreadLocal();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final Random f1299IIiI = new Random();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final int f1302lliiI1 = Runtime.getRuntime().availableProcessors();

    public class IL1Iii implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final long f22436I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final Unsafe f22437ILil;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public volatile long f22438IL1Iii;

        public final boolean IL1Iii(long j, long j2) {
            return f22437ILil.compareAndSwapLong(this, f22436I1I, j, j2);
        }

        static {
            try {
                Unsafe unsafeM1882IiL = Lil.m1882IiL();
                f22437ILil = unsafeM1882IiL;
                f22436I1I = unsafeM1882IiL.objectFieldOffset(ILil.class.getDeclaredField("IL1Iii"));
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        public ILil(long j) {
            this.f22438IL1Iii = j;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract long mo1884iILLL1(long j, long j2);

    static {
        try {
            Unsafe unsafeM1882IiL = m1882IiL();
            f22435LLL = unsafeM1882IiL;
            f1301iI1iI = unsafeM1882IiL.objectFieldOffset(Lil.class.getDeclaredField("丨丨丨丨"));
            f1298I1L11L = unsafeM1882IiL.objectFieldOffset(Lil.class.getDeclaredField("L11丨"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    public final boolean Ilil(long j, long j2) {
        return f22435LLL.compareAndSwapLong(this, f1301iI1iI, j, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f1 A[SYNTHETIC] */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1883L11I(long r17, int[] r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: LIIIiI.Lil.m1883L11I(long, int[], boolean):void");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m1885lLi1LL() {
        return f22435LLL.compareAndSwapInt(this, f1298I1L11L, 0, 1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Unsafe m1882IiL() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                return (Unsafe) AccessController.doPrivileged(new IL1Iii());
            }
        } catch (PrivilegedActionException e) {
            throw new RuntimeException("Could not initialize intrinsics", e.getCause());
        }
    }
}
