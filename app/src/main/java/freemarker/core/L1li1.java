package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.template.IIi;
import freemarker.template.L111;
import freemarker.template.SimpleNumber;
import freemarker.template.SimpleScalar;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class L1li1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final BigDecimal f29538IL1Iii = new BigDecimal("1");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final BigDecimal f29539ILil = BigDecimal.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final BigDecimal f29537I1I = BigDecimal.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final BigInteger f14644IL = BigInteger.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final BigInteger f29540Ilil = BigInteger.valueOf(Long.MAX_VALUE);

    public static class I1I extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
        public L111 mo9513iliiL(Number number, L111 l111) throws _TemplateModelException {
            if (number instanceof Integer) {
                int iIntValue = ((Integer) number).intValue();
                return iIntValue < 0 ? new SimpleNumber(-iIntValue) : l111;
            }
            if (number instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) number;
                return bigDecimal.signum() < 0 ? new SimpleNumber(bigDecimal.negate()) : l111;
            }
            if (number instanceof Double) {
                double dDoubleValue = ((Double) number).doubleValue();
                return dDoubleValue < 0.0d ? new SimpleNumber(-dDoubleValue) : l111;
            }
            if (number instanceof Float) {
                float fFloatValue = ((Float) number).floatValue();
                return fFloatValue < 0.0f ? new SimpleNumber(-fFloatValue) : l111;
            }
            if (number instanceof Long) {
                long jLongValue = ((Long) number).longValue();
                return jLongValue < 0 ? new SimpleNumber(-jLongValue) : l111;
            }
            if (number instanceof Short) {
                short sShortValue = ((Short) number).shortValue();
                return sShortValue < 0 ? new SimpleNumber(-sShortValue) : l111;
            }
            if (number instanceof Byte) {
                byte bByteValue = ((Byte) number).byteValue();
                return bByteValue < 0 ? new SimpleNumber(-bByteValue) : l111;
            }
            if (!(number instanceof BigInteger)) {
                throw new _TemplateModelException("Unsupported number class: ", number.getClass());
            }
            BigInteger bigInteger = (BigInteger) number;
            return bigInteger.signum() < 0 ? new SimpleNumber(bigInteger.negate()) : l111;
        }
    }

    public static abstract class ILil extends AbstractC3291lIII {
        public ILil() {
        }

        public abstract String IIi1II(int i);

        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) throws _TemplateModelException {
            try {
                int iM13063iILLL1 = li1.L111.m13063iILLL1(number);
                if (iM13063iILLL1 > 0) {
                    return new SimpleScalar(IIi1II(iM13063iILLL1));
                }
                throw new _TemplateModelException(this.f29568LLL, "The left side operand of to ?", this.f14705iI1iI, " must be at least 1, but was ", Integer.valueOf(iM13063iILLL1), mo.ono);
            } catch (ArithmeticException e) {
                throw new _TemplateModelException(this.f29568LLL, "The left side operand value isn't compatible with ?", this.f14705iI1iI, ": ", e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$I丨L, reason: invalid class name */
    public static class IL extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return number instanceof Byte ? l111 : new SimpleNumber(Byte.valueOf(number.byteValue()));
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$I丨iL, reason: invalid class name */
    public static class IiL extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return number instanceof Float ? l111 : new SimpleNumber(number.floatValue());
        }
    }

    public static class Lil extends AbstractC3291lIII {

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public final int f29541iIilII1;

        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return new freemarker.template.LlLI1(new Date(L1li1.I1I(number)), this.f29541iIilII1);
        }

        public Lil(int i) {
            this.f29541iIilII1 = i;
        }
    }

    public static class LlLI1 extends AbstractC3291lIII {

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public static final BigDecimal f29542iIilII1 = new BigDecimal("0.5");

        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return new SimpleNumber(new BigDecimal(number.doubleValue()).add(f29542iIilII1).divide(L1li1.f29538IL1Iii, 0, 3));
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$L丨1丨1丨I, reason: invalid class name */
    public static class L11I extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return new SimpleNumber(new BigDecimal(number.doubleValue()).divide(L1li1.f29538IL1Iii, 0, 3));
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return number instanceof Double ? l111 : new SimpleNumber(number.doubleValue());
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$lIi丨I, reason: invalid class name */
    public static class lIiI extends iIi1 {
        @Override // freemarker.core.ii111i
        public L111 I1(Environment environment) throws NonNumericalException {
            L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
            if (!(l111M9833i11LL instanceof IIi) && (l111M9833i11LL instanceof freemarker.template.I11li1)) {
                return new SimpleNumber(ililL1L1.Lil((freemarker.template.I11li1) l111M9833i11LL, this.f29568LLL).getTime());
            }
            Number numberLII = this.f29568LLL.LII(l111M9833i11LL, environment);
            return numberLII instanceof Long ? l111M9833i11LL : new SimpleNumber(numberLII.longValue());
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$ll丨L1ii, reason: invalid class name */
    public static class llL1ii extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return number instanceof Short ? l111 : new SimpleNumber(Short.valueOf(number.shortValue()));
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return new SimpleNumber(new BigDecimal(number.doubleValue()).divide(L1li1.f29538IL1Iii, 0, 2));
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$丨il, reason: invalid class name and case insensitive filesystem */
    public static class C3253il extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            return number instanceof Integer ? l111 : new SimpleNumber(number.intValue());
        }
    }

    public static final long I1I(Number number) throws _TemplateModelException {
        if (number instanceof Double) {
            double dRound = Math.round(((Double) number).doubleValue());
            if (dRound > 9.223372036854776E18d || dRound < -9.223372036854776E18d) {
                throw new _TemplateModelException("Number doesn't fit into a 64 bit signed integer (long): ", Double.valueOf(dRound));
            }
            return (long) dRound;
        }
        if (number instanceof Float) {
            float fRound = Math.round(((Float) number).floatValue());
            if (fRound > 9.223372E18f || fRound < -9.223372E18f) {
                throw new _TemplateModelException("Number doesn't fit into a 64 bit signed integer (long): ", Float.valueOf(fRound));
            }
            return (long) fRound;
        }
        if (number instanceof BigDecimal) {
            BigDecimal scale = ((BigDecimal) number).setScale(0, 4);
            if (scale.compareTo(f29537I1I) > 0 || scale.compareTo(f29539ILil) < 0) {
                throw new _TemplateModelException("Number doesn't fit into a 64 bit signed integer (long): ", scale);
            }
            return scale.longValue();
        }
        if (number instanceof BigInteger) {
            BigInteger bigInteger = (BigInteger) number;
            if (bigInteger.compareTo(f29540Ilil) > 0 || bigInteger.compareTo(f14644IL) < 0) {
                throw new _TemplateModelException("Number doesn't fit into a 64 bit signed integer (long): ", bigInteger);
            }
            return bigInteger.longValue();
        }
        if ((number instanceof Long) || (number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            return number.longValue();
        }
        throw new _TemplateModelException("Unsupported number type: ", number.getClass());
    }

    public static class ILL extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            if (li1.L111.I1I(number)) {
                return freemarker.template.lIlii.f15111iILLL1;
            }
            return freemarker.template.lIlii.f15112lLi1LL;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static class C3252ILl extends ILil {
        public C3252ILl() {
            super();
        }

        @Override // freemarker.core.L1li1.ILil
        public String IIi1II(int i) {
            return li1.IIi.m13035LlLiLL(i);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$Ll丨1, reason: invalid class name */
    public static class Ll1 extends AbstractC3291lIII {
        @Override // freemarker.core.AbstractC3291lIII
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9513iliiL(Number number, L111 l111) {
            if (li1.L111.Ilil(number)) {
                return freemarker.template.lIlii.f15111iILLL1;
            }
            return freemarker.template.lIlii.f15112lLi1LL;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.L1li1$lI丨lii, reason: invalid class name */
    public static class lIlii extends ILil {
        public lIlii() {
            super();
        }

        @Override // freemarker.core.L1li1.ILil
        public String IIi1II(int i) {
            return li1.IIi.m13026I(i);
        }
    }
}
