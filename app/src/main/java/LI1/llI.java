package li1;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class llI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final BigInteger f31195IL1Iii = new BigInteger(Integer.toString(Integer.MIN_VALUE));

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final BigInteger f31196ILil = new BigInteger(Integer.toString(Integer.MAX_VALUE));

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final BigInteger f31194I1I = new BigInteger(Long.toString(Long.MIN_VALUE));

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final BigInteger f17018IL = new BigInteger(Long.toString(Long.MAX_VALUE));

    public static Number IL1Iii(Number number) {
        if (number instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) number;
            if (bigDecimal.scale() == 0) {
                number = bigDecimal.unscaledValue();
            } else {
                double dDoubleValue = bigDecimal.doubleValue();
                if (dDoubleValue != Double.POSITIVE_INFINITY && dDoubleValue != Double.NEGATIVE_INFINITY) {
                    return Double.valueOf(dDoubleValue);
                }
            }
        }
        if (!(number instanceof BigInteger)) {
            return number;
        }
        BigInteger bigInteger = (BigInteger) number;
        return (bigInteger.compareTo(f31196ILil) > 0 || bigInteger.compareTo(f31195IL1Iii) < 0) ? (bigInteger.compareTo(f17018IL) > 0 || bigInteger.compareTo(f31194I1I) < 0) ? number : Long.valueOf(bigInteger.longValue()) : Integer.valueOf(bigInteger.intValue());
    }
}
