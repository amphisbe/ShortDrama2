package freemarker.core;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import li1.IIi;
import li1.L111;

/* JADX INFO: renamed from: freemarker.core.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class IL {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final IL1Iii f14639IL = new IL1Iii();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final ILil f29527Ilil = new ILil();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f29529IL1Iii = 12;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29530ILil = 12;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f29528I1I = 4;

    /* JADX INFO: renamed from: freemarker.core.I丨L$ILil */
    public static class ILil extends IL {

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final Map f14640lLi1LL = m9505Ll1();

        public static BigInteger Lil(Number number) {
            return number instanceof BigInteger ? (BigInteger) number : new BigInteger(number.toString());
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static Map m9505Ll1() {
            HashMap map = new HashMap(17);
            map.put(Byte.class, 0);
            map.put(Short.class, 0);
            map.put(Integer.class, 0);
            map.put(Long.class, 1);
            map.put(Float.class, 2);
            map.put(Double.class, 3);
            map.put(BigInteger.class, 4);
            map.put(BigDecimal.class, 5);
            return map;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public static int m9506lIiI(Number number) throws _MiscTemplateException {
            try {
                return ((Integer) f14640lLi1LL.get(number.getClass())).intValue();
            } catch (NullPointerException unused) {
                if (number == null) {
                    throw new _MiscTemplateException("The Number object was null.");
                }
                throw new _MiscTemplateException("Unknown number type ", number.getClass().getName());
            }
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public static int m9504ILl(Number number, Number number2) throws _MiscTemplateException {
            int i;
            int iM9506lIiI = m9506lIiI(number);
            int iM9506lIiI2 = m9506lIiI(number2);
            if (iM9506lIiI > iM9506lIiI2) {
                i = iM9506lIiI;
            } else {
                i = iM9506lIiI2;
            }
            if (i != 2) {
                if (i == 4) {
                    if (iM9506lIiI >= iM9506lIiI2) {
                        iM9506lIiI = iM9506lIiI2;
                    }
                    if (iM9506lIiI == 3 || iM9506lIiI == 2) {
                        return 5;
                    }
                }
            } else {
                if (iM9506lIiI >= iM9506lIiI2) {
                    iM9506lIiI = iM9506lIiI2;
                }
                if (iM9506lIiI == 1) {
                    return 3;
                }
            }
            return i;
        }

        @Override // freemarker.core.IL
        public Number I1I(Number number, Number number2) throws _MiscTemplateException {
            long j;
            int iM9504ILl = m9504ILl(number, number2);
            if (iM9504ILl != 0) {
                if (iM9504ILl != 1) {
                    if (iM9504ILl != 2) {
                        if (iM9504ILl != 3) {
                            if (iM9504ILl != 4) {
                                if (iM9504ILl == 5) {
                                    return IL.m9497L11I(number).add(IL.m9497L11I(number2));
                                }
                                throw new Error();
                            }
                            return Lil(number).add(Lil(number2));
                        }
                        return Double.valueOf(number.doubleValue() + number2.doubleValue());
                    }
                    return Float.valueOf(number.floatValue() + number2.floatValue());
                }
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                long j2 = jLongValue + jLongValue2;
                if ((jLongValue ^ j2) < 0 && (j2 ^ jLongValue2) < 0) {
                    return Lil(number).add(Lil(number2));
                }
                return Long.valueOf(j2);
            }
            int iIntValue = number.intValue();
            int iIntValue2 = number2.intValue();
            int i = iIntValue + iIntValue2;
            if ((i ^ iIntValue) < 0 && (i ^ iIntValue2) < 0) {
                j = ((long) iIntValue) + ((long) iIntValue2);
            } else {
                j = i;
            }
            return Long.valueOf(j);
        }

        @Override // freemarker.core.IL
        public Number ILL(String str) {
            Number numberM9498il = IL.m9498il(str);
            if (numberM9498il instanceof BigDecimal) {
                return li1.llI.IL1Iii(numberM9498il);
            }
            return numberM9498il;
        }

        @Override // freemarker.core.IL
        public Number Ilil(Number number, Number number2) throws _MiscTemplateException {
            int iM9504ILl = m9504ILl(number, number2);
            if (iM9504ILl != 0) {
                if (iM9504ILl != 1) {
                    if (iM9504ILl != 2) {
                        if (iM9504ILl != 3) {
                            if (iM9504ILl != 4) {
                                if (iM9504ILl == 5) {
                                    BigDecimal bigDecimalM9497L11I = IL.m9497L11I(number);
                                    BigDecimal bigDecimalM9497L11I2 = IL.m9497L11I(number2);
                                    return bigDecimalM9497L11I.divide(bigDecimalM9497L11I2, Math.max(this.f29529IL1Iii, Math.max(bigDecimalM9497L11I.scale(), bigDecimalM9497L11I2.scale())), this.f29528I1I);
                                }
                                throw new Error();
                            }
                            BigInteger bigIntegerLil = Lil(number);
                            BigInteger bigIntegerLil2 = Lil(number2);
                            BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerLil.divideAndRemainder(bigIntegerLil2);
                            if (bigIntegerArrDivideAndRemainder[1].equals(BigInteger.ZERO)) {
                                return bigIntegerArrDivideAndRemainder[0];
                            }
                            return new BigDecimal(bigIntegerLil).divide(new BigDecimal(bigIntegerLil2), this.f29529IL1Iii, this.f29528I1I);
                        }
                        return Double.valueOf(number.doubleValue() / number2.doubleValue());
                    }
                    return Float.valueOf(number.floatValue() / number2.floatValue());
                }
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                if (jLongValue % jLongValue2 == 0) {
                    return Long.valueOf(jLongValue / jLongValue2);
                }
                return Double.valueOf(jLongValue / jLongValue2);
            }
            int iIntValue = number.intValue();
            int iIntValue2 = number2.intValue();
            if (iIntValue % iIntValue2 == 0) {
                return Integer.valueOf(iIntValue / iIntValue2);
            }
            return Double.valueOf(((double) iIntValue) / ((double) iIntValue2));
        }

        @Override // freemarker.core.IL
        /* JADX INFO: renamed from: I丨L */
        public int mo9499IL(Number number, Number number2) throws _MiscTemplateException {
            int iM9504ILl = m9504ILl(number, number2);
            if (iM9504ILl != 0) {
                if (iM9504ILl != 1) {
                    if (iM9504ILl != 2) {
                        if (iM9504ILl != 3) {
                            if (iM9504ILl != 4) {
                                if (iM9504ILl == 5) {
                                    return IL.m9497L11I(number).compareTo(IL.m9497L11I(number2));
                                }
                                throw new Error();
                            }
                            return Lil(number).compareTo(Lil(number2));
                        }
                        double dDoubleValue = number.doubleValue();
                        double dDoubleValue2 = number2.doubleValue();
                        if (dDoubleValue < dDoubleValue2) {
                            return -1;
                        }
                        if (dDoubleValue == dDoubleValue2) {
                            return 0;
                        }
                        return 1;
                    }
                    float fFloatValue = number.floatValue();
                    float fFloatValue2 = number2.floatValue();
                    if (fFloatValue < fFloatValue2) {
                        return -1;
                    }
                    if (fFloatValue == fFloatValue2) {
                        return 0;
                    }
                    return 1;
                }
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                if (jLongValue < jLongValue2) {
                    return -1;
                }
                if (jLongValue == jLongValue2) {
                    return 0;
                }
                return 1;
            }
            int iIntValue = number.intValue();
            int iIntValue2 = number2.intValue();
            if (iIntValue < iIntValue2) {
                return -1;
            }
            if (iIntValue == iIntValue2) {
                return 0;
            }
            return 1;
        }

        @Override // freemarker.core.IL
        /* JADX INFO: renamed from: I丨iL */
        public Number mo9500IiL(Number number, Number number2) throws _MiscTemplateException {
            int iM9504ILl = m9504ILl(number, number2);
            if (iM9504ILl != 0) {
                if (iM9504ILl != 1) {
                    if (iM9504ILl != 2) {
                        if (iM9504ILl != 3) {
                            if (iM9504ILl != 4) {
                                if (iM9504ILl == 5) {
                                    return IL.m9497L11I(number).subtract(IL.m9497L11I(number2));
                                }
                                throw new Error();
                            }
                            return Lil(number).subtract(Lil(number2));
                        }
                        return Double.valueOf(number.doubleValue() - number2.doubleValue());
                    }
                    return Float.valueOf(number.floatValue() - number2.floatValue());
                }
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                long j = jLongValue - jLongValue2;
                if ((jLongValue ^ j) < 0 && ((~jLongValue2) ^ j) < 0) {
                    return Lil(number).subtract(Lil(number2));
                }
                return Long.valueOf(j);
            }
            int iIntValue = number.intValue();
            int iIntValue2 = number2.intValue();
            int i = iIntValue - iIntValue2;
            if ((i ^ iIntValue) < 0 && ((~iIntValue2) ^ i) < 0) {
                return Long.valueOf(((long) iIntValue) - ((long) iIntValue2));
            }
            return Integer.valueOf(i);
        }

        @Override // freemarker.core.IL
        /* JADX INFO: renamed from: iI丨LLL1 */
        public Number mo9501iILLL1(Number number, Number number2) throws _MiscTemplateException {
            int iM9504ILl = m9504ILl(number, number2);
            if (iM9504ILl != 0) {
                if (iM9504ILl != 1) {
                    if (iM9504ILl != 2) {
                        if (iM9504ILl != 3) {
                            if (iM9504ILl != 4) {
                                if (iM9504ILl == 5) {
                                    BigDecimal bigDecimalMultiply = IL.m9497L11I(number).multiply(IL.m9497L11I(number2));
                                    int iScale = bigDecimalMultiply.scale();
                                    int i = this.f29530ILil;
                                    if (iScale > i) {
                                        return bigDecimalMultiply.setScale(i, this.f29528I1I);
                                    }
                                    return bigDecimalMultiply;
                                }
                                throw new Error();
                            }
                            return Lil(number).multiply(Lil(number2));
                        }
                        return Double.valueOf(number.doubleValue() * number2.doubleValue());
                    }
                    return Float.valueOf(number.floatValue() * number2.floatValue());
                }
                long jLongValue = number.longValue();
                long jLongValue2 = number2.longValue();
                long j = jLongValue * jLongValue2;
                if (jLongValue != 0 && j / jLongValue != jLongValue2) {
                    return Lil(number).multiply(Lil(number2));
                }
                return Long.valueOf(j);
            }
            int iIntValue = number.intValue();
            int iIntValue2 = number2.intValue();
            int i2 = iIntValue * iIntValue2;
            if (iIntValue != 0 && i2 / iIntValue != iIntValue2) {
                return Long.valueOf(((long) iIntValue) * ((long) iIntValue2));
            }
            return Integer.valueOf(i2);
        }

        @Override // freemarker.core.IL
        /* JADX INFO: renamed from: l丨Li1LL */
        public Number mo9502lLi1LL(Number number, Number number2) throws _MiscTemplateException {
            int iM9504ILl = m9504ILl(number, number2);
            if (iM9504ILl != 0) {
                if (iM9504ILl != 1) {
                    if (iM9504ILl != 2) {
                        if (iM9504ILl != 3) {
                            if (iM9504ILl != 4) {
                                if (iM9504ILl != 5) {
                                    throw new BugException();
                                }
                                throw new _MiscTemplateException("Can't calculate remainder on BigDecimals");
                            }
                            return Lil(number).mod(Lil(number2));
                        }
                        return Double.valueOf(number.doubleValue() % number2.doubleValue());
                    }
                    return Float.valueOf(number.floatValue() % number2.floatValue());
                }
                return Long.valueOf(number.longValue() % number2.longValue());
            }
            return Integer.valueOf(number.intValue() % number2.intValue());
        }
    }

    public abstract Number I1I(Number number, Number number2);

    public abstract Number ILL(String str);

    public abstract Number Ilil(Number number, Number number2);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract int mo9499IL(Number number, Number number2);

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract Number mo9500IiL(Number number, Number number2);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract Number mo9501iILLL1(Number number, Number number2);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract Number mo9502lLi1LL(Number number, Number number2);

    /* JADX INFO: renamed from: freemarker.core.I丨L$IL1Iii */
    public static class IL1Iii extends IL {
        @Override // freemarker.core.IL
        public Number I1I(Number number, Number number2) {
            return IL.m9497L11I(number).add(IL.m9497L11I(number2));
        }

        @Override // freemarker.core.IL
        public Number ILL(String str) {
            return IL.m9498il(str);
        }

        @Override // freemarker.core.IL
        public Number Ilil(Number number, Number number2) {
            return m9503Ll1(IL.m9497L11I(number), IL.m9497L11I(number2));
        }

        @Override // freemarker.core.IL
        /* JADX INFO: renamed from: I丨L */
        public int mo9499IL(Number number, Number number2) {
            int iIL1Iii = L111.IL1Iii(number);
            int iIL1Iii2 = L111.IL1Iii(number2);
            if (iIL1Iii != iIL1Iii2) {
                if (iIL1Iii < iIL1Iii2) {
                    return -1;
                }
                if (iIL1Iii <= iIL1Iii2) {
                    return 0;
                }
                return 1;
            }
            if (iIL1Iii == 0 && iIL1Iii2 == 0) {
                return 0;
            }
            if (number.getClass() == number2.getClass()) {
                if (number instanceof BigDecimal) {
                    return ((BigDecimal) number).compareTo((BigDecimal) number2);
                }
                if (number instanceof Integer) {
                    return ((Integer) number).compareTo((Integer) number2);
                }
                if (number instanceof Long) {
                    return ((Long) number).compareTo((Long) number2);
                }
                if (number instanceof Double) {
                    return ((Double) number).compareTo((Double) number2);
                }
                if (number instanceof Float) {
                    return ((Float) number).compareTo((Float) number2);
                }
                if (number instanceof Byte) {
                    return ((Byte) number).compareTo((Byte) number2);
                }
                if (number instanceof Short) {
                    return ((Short) number).compareTo((Short) number2);
                }
            }
            boolean z = number instanceof Double;
            if (z) {
                double dDoubleValue = number.doubleValue();
                if (Double.isInfinite(dDoubleValue)) {
                    if (L111.ILil(number2)) {
                        if (dDoubleValue != Double.NEGATIVE_INFINITY) {
                            return 1;
                        }
                        return -1;
                    }
                    if (number2 instanceof Float) {
                        return Double.compare(dDoubleValue, number2.doubleValue());
                    }
                }
            }
            boolean z2 = number instanceof Float;
            if (z2) {
                float fFloatValue = number.floatValue();
                if (Float.isInfinite(fFloatValue)) {
                    if (L111.ILil(number2)) {
                        if (fFloatValue != Float.NEGATIVE_INFINITY) {
                            return 1;
                        }
                        return -1;
                    }
                    if (number2 instanceof Double) {
                        return Double.compare(fFloatValue, number2.doubleValue());
                    }
                }
            }
            if (number2 instanceof Double) {
                double dDoubleValue2 = number2.doubleValue();
                if (Double.isInfinite(dDoubleValue2)) {
                    if (L111.ILil(number)) {
                        if (dDoubleValue2 == Double.NEGATIVE_INFINITY) {
                            return 1;
                        }
                        return -1;
                    }
                    if (z2) {
                        return Double.compare(number.doubleValue(), dDoubleValue2);
                    }
                }
            }
            if (number2 instanceof Float) {
                float fFloatValue2 = number2.floatValue();
                if (Float.isInfinite(fFloatValue2)) {
                    if (L111.ILil(number)) {
                        if (fFloatValue2 == Float.NEGATIVE_INFINITY) {
                            return 1;
                        }
                        return -1;
                    }
                    if (z) {
                        return Double.compare(number.doubleValue(), fFloatValue2);
                    }
                }
            }
            return IL.m9497L11I(number).compareTo(IL.m9497L11I(number2));
        }

        @Override // freemarker.core.IL
        /* JADX INFO: renamed from: I丨iL */
        public Number mo9500IiL(Number number, Number number2) {
            return IL.m9497L11I(number).subtract(IL.m9497L11I(number2));
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final BigDecimal m9503Ll1(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
            return bigDecimal.divide(bigDecimal2, Math.max(this.f29529IL1Iii, Math.max(bigDecimal.scale(), bigDecimal2.scale())), this.f29528I1I);
        }

        @Override // freemarker.core.IL
        /* JADX INFO: renamed from: iI丨LLL1 */
        public Number mo9501iILLL1(Number number, Number number2) {
            BigDecimal bigDecimalMultiply = IL.m9497L11I(number).multiply(IL.m9497L11I(number2));
            int iScale = bigDecimalMultiply.scale();
            int i = this.f29530ILil;
            if (iScale > i) {
                return bigDecimalMultiply.setScale(i, this.f29528I1I);
            }
            return bigDecimalMultiply;
        }

        @Override // freemarker.core.IL
        /* JADX INFO: renamed from: l丨Li1LL */
        public Number mo9502lLi1LL(Number number, Number number2) {
            return Long.valueOf(number.longValue() % number2.longValue());
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static BigDecimal m9497L11I(Number number) {
        if (number instanceof BigDecimal) {
            return (BigDecimal) number;
        }
        if ((number instanceof Integer) || (number instanceof Long) || (number instanceof Byte) || (number instanceof Short)) {
            return BigDecimal.valueOf(number.longValue());
        }
        if (number instanceof BigInteger) {
            return new BigDecimal((BigInteger) number);
        }
        try {
            return new BigDecimal(number.toString());
        } catch (NumberFormatException unused) {
            if (!L111.I1I(number)) {
                throw new NumberFormatException("Can't parse this as BigDecimal number: " + IIi.m13058(number));
            }
            throw new NumberFormatException("It's impossible to convert an infinte value (" + number.getClass().getSimpleName() + " " + number + ") to BigDecimal.");
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Number m9498il(String str) {
        if (str.length() > 2) {
            char cCharAt = str.charAt(0);
            if (cCharAt == 'I' && (str.equals("INF") || str.equals("Infinity"))) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            if (cCharAt == 'N' && str.equals("NaN")) {
                return Double.valueOf(Double.NaN);
            }
            if (cCharAt == '-' && str.charAt(1) == 'I' && (str.equals("-INF") || str.equals("-Infinity"))) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
        }
        return new BigDecimal(str);
    }
}
