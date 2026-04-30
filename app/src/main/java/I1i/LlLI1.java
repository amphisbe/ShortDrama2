package i1I;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteOrder;
import java.util.NoSuchElementException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class LlLI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final LlLI1 f29835IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final LlLI1 f29836ILil;

    public static class I1I extends LlLI1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final boolean f29837I1I = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final Unsafe f29838Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final boolean f15138IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static final long f15139iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final long f15140lLi1LL;

        public I1I() {
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static Unsafe m9984lLi1LL() {
            Field declaredField;
            Unsafe unsafe;
            int i;
            try {
                try {
                    declaredField = Unsafe.class.getDeclaredField("theUnsafe");
                } catch (NoSuchElementException unused) {
                    declaredField = Unsafe.class.getDeclaredField("THE_ONE");
                }
                declaredField.setAccessible(true);
                unsafe = (Unsafe) declaredField.get(null);
                i = unsafe.getInt(new byte[]{-54, -2, -70, -66}, unsafe.arrayBaseOffset(byte[].class));
            } catch (Throwable unused2) {
            }
            if (i == -889275714) {
                if (f29837I1I) {
                    return unsafe;
                }
                System.err.println("Big endian confusion");
                return null;
            }
            if (i == -1095041334) {
                if (f29837I1I) {
                    System.err.println("Little endian confusion");
                }
                return unsafe;
            }
            return null;
        }

        public static boolean Ilil() {
            String property = System.getProperty("java.vendor");
            if (property != null ? property.contains("Android") : false) {
                return m9983IL();
            }
            try {
                Method declaredMethod = Class.forName("java.nio.Bits", false, ClassLoader.getSystemClassLoader()).getDeclaredMethod("unaligned", null);
                declaredMethod.setAccessible(true);
                return Boolean.TRUE.equals(declaredMethod.invoke(null, null));
            } catch (Throwable unused) {
                return m9983IL();
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static boolean m9983IL() {
            String property = System.getProperty("os.arch");
            return property != null && property.matches("^(i[3-6]86|x86(_64)?|x64|amd64)$");
        }

        @Override // i1I.LlLI1
        public long ILil(byte[] bArr, int i) {
            long j = f29838Ilil.getLong(bArr, f15140lLi1LL + ((long) i));
            return f29837I1I ? Long.reverseBytes(j) : j;
        }

        static {
            boolean zIlil = Ilil();
            f15138IL = zIlil;
            if (zIlil) {
                f29838Ilil = m9984lLi1LL();
                f15140lLi1LL = r0.arrayBaseOffset(byte[].class);
                f15139iILLL1 = r0.arrayBaseOffset(char[].class);
                return;
            }
            f29838Ilil = null;
            f15140lLi1LL = 0L;
            f15139iILLL1 = 0L;
        }
    }

    public static class ILil extends LlLI1 {
        public ILil() {
        }

        @Override // i1I.LlLI1
        public long ILil(byte[] bArr, int i) {
            return (((long) bArr[i + 7]) << 56) | ((long) ((bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16))) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }
    }

    public abstract long ILil(byte[] bArr, int i);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    static {
        LlLI1 i1i = 0;
        i1i = 0;
        f29836ILil = new ILil();
        try {
            if (I1I.f29838Ilil != null) {
                i1i = new I1I();
            }
        } catch (Throwable unused) {
        }
        if (i1i == 0) {
            i1i = f29836ILil;
        }
        f29835IL1Iii = i1i;
    }

    public static LlLI1 IL1Iii() {
        return f29835IL1Iii;
    }
}
