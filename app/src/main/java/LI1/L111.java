package li1;

import freemarker.template.utility.UnsupportedNumberClassException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: li1.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class L111 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final BigInteger f31181I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final BigDecimal f31182IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final BigDecimal f31183ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final BigInteger f17007IL;

    public static boolean I1I(Number number) {
        if (number instanceof Double) {
            return ((Double) number).isInfinite();
        }
        if (number instanceof Float) {
            return ((Float) number).isInfinite();
        }
        if (ILil(number)) {
            return false;
        }
        throw new UnsupportedNumberClassException(number.getClass());
    }

    public static int IL1Iii(Number number) {
        if (number instanceof Integer) {
            int iIntValue = ((Integer) number).intValue();
            if (iIntValue > 0) {
                return 1;
            }
            return iIntValue == 0 ? 0 : -1;
        }
        if (number instanceof BigDecimal) {
            return ((BigDecimal) number).signum();
        }
        if (number instanceof Double) {
            double dDoubleValue = ((Double) number).doubleValue();
            if (dDoubleValue > 0.0d) {
                return 1;
            }
            if (dDoubleValue == 0.0d) {
                return 0;
            }
            if (dDoubleValue < 0.0d) {
                return -1;
            }
            throw new ArithmeticException("The signum of " + dDoubleValue + " is not defined.");
        }
        if (number instanceof Float) {
            float fFloatValue = ((Float) number).floatValue();
            if (fFloatValue > 0.0f) {
                return 1;
            }
            if (fFloatValue == 0.0f) {
                return 0;
            }
            if (fFloatValue < 0.0f) {
                return -1;
            }
            throw new ArithmeticException("The signum of " + fFloatValue + " is not defined.");
        }
        if (number instanceof Long) {
            long jLongValue = ((Long) number).longValue();
            if (jLongValue > 0) {
                return 1;
            }
            return jLongValue == 0 ? 0 : -1;
        }
        if (number instanceof Short) {
            short sShortValue = ((Short) number).shortValue();
            if (sShortValue > 0) {
                return 1;
            }
            return sShortValue == 0 ? 0 : -1;
        }
        if (!(number instanceof Byte)) {
            if (number instanceof BigInteger) {
                return ((BigInteger) number).signum();
            }
            throw new UnsupportedNumberClassException(number.getClass());
        }
        byte bByteValue = ((Byte) number).byteValue();
        if (bByteValue > 0) {
            return 1;
        }
        return bByteValue == 0 ? 0 : -1;
    }

    public static boolean ILil(Number number) {
        return (number instanceof Integer) || (number instanceof BigDecimal) || (number instanceof Long) || (number instanceof Short) || (number instanceof Byte) || (number instanceof BigInteger);
    }

    public static boolean Ilil(Number number) {
        if (number instanceof Double) {
            return ((Double) number).isNaN();
        }
        if (number instanceof Float) {
            return ((Float) number).isNaN();
        }
        if (ILil(number)) {
            return false;
        }
        throw new UnsupportedNumberClassException(number.getClass());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m13063iILLL1(Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return number.intValue();
        }
        if (number instanceof Long) {
            long jLongValue = number.longValue();
            int i = (int) jLongValue;
            if (jLongValue == i) {
                return i;
            }
            throw m13064lLi1LL(number, Integer.class);
        }
        if ((number instanceof Double) || (number instanceof Float)) {
            double dDoubleValue = number.doubleValue();
            if (dDoubleValue % 1.0d != 0.0d || dDoubleValue < -2.147483648E9d || dDoubleValue > 2.147483647E9d) {
                throw m13064lLi1LL(number, Integer.class);
            }
            return (int) dDoubleValue;
        }
        if (number instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) number;
            if (!m13062IL(bigDecimal) || bigDecimal.compareTo(f31183ILil) > 0 || bigDecimal.compareTo(f31182IL1Iii) < 0) {
                throw m13064lLi1LL(number, Integer.class);
            }
            return bigDecimal.intValue();
        }
        if (!(number instanceof BigInteger)) {
            throw new UnsupportedNumberClassException(number.getClass());
        }
        BigInteger bigInteger = (BigInteger) number;
        if (bigInteger.compareTo(f17007IL) > 0 || bigInteger.compareTo(f31181I1I) < 0) {
            throw m13064lLi1LL(number, Integer.class);
        }
        return bigInteger.intValue();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ArithmeticException m13064lLi1LL(Number number, Class cls) {
        return new ArithmeticException("Can't convert " + number + " to type " + lL.m13074iILLL1(cls) + " without loss.");
    }

    static {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(-2147483648L);
        f31182IL1Iii = bigDecimalValueOf;
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(2147483647L);
        f31183ILil = bigDecimalValueOf2;
        f31181I1I = bigDecimalValueOf.toBigInteger();
        f17007IL = bigDecimalValueOf2.toBigInteger();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m13062IL(BigDecimal bigDecimal) {
        if (bigDecimal.scale() <= 0 || bigDecimal.setScale(0, 1).compareTo(bigDecimal) == 0) {
            return true;
        }
        return false;
    }
}
