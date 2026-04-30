package p042L1ll;

import com.thinkup.core.common.oo0.on;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: L1丨ll.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class AbstractC1237ill {

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$I11L */
    public static class I11L extends llliI {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final short f1191;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public short shortValue() {
            return this.f1191;
        }

        public I11L(Integer num, short s) {
            super(num);
            this.f1191 = s;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$I11li1 */
    public static final class I11li1 extends LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final BigDecimal f1192ill;

        @Override // p042L1ll.AbstractC1237ill.LL1IL
        public Number IL1Iii() {
            return this.f1192ill;
        }

        public BigInteger ILil() {
            return this.f1192ill.toBigInteger();
        }

        public I11li1(BigDecimal bigDecimal) {
            this.f1192ill = bigDecimal;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$I1I */
    public static abstract class I1I extends IiL {
        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public double doubleValue() {
            return this.f1195ill.longValue();
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public float floatValue() {
            return this.f1195ill.longValue();
        }

        public I1I(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$ILL */
    public static final class ILL extends LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Double f1193ill;

        @Override // p042L1ll.AbstractC1237ill.LL1IL
        public Number IL1Iii() {
            return this.f1193ill;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public double doubleValue() {
            return this.f1193ill.doubleValue();
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public float floatValue() {
            return this.f1193ill.floatValue();
        }

        public ILL(Double d) {
            this.f1193ill = d;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static final class C1238ILl extends LlLI1 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final long f1194;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1194;
        }

        public C1238ILl(Double d, long j) {
            super(d);
            this.f1194 = j;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$I丨iL, reason: invalid class name */
    public static abstract class IiL extends LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final BigInteger f1195ill;

        @Override // p042L1ll.AbstractC1237ill.LL1IL
        public Number IL1Iii() {
            return this.f1195ill;
        }

        public IiL(BigInteger bigInteger) {
            this.f1195ill = bigInteger;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$L11丨丨丨1, reason: invalid class name */
    public static class L111 extends LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Short f1196ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final byte f1197;

        @Override // p042L1ll.AbstractC1237ill.LL1IL
        public Number IL1Iii() {
            return this.f1196ill;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public byte byteValue() {
            return this.f1197;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public short shortValue() {
            return this.f1196ill.shortValue();
        }

        public L111(Short sh, byte b) {
            this.f1196ill = sh;
            this.f1197 = b;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$LL1IL */
    public static abstract class LL1IL extends Number implements Comparable {
        public abstract Number IL1Iii();

        public boolean equals(Object obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return IL1Iii().equals(((LL1IL) obj).IL1Iii());
        }

        @Override // java.lang.Number
        public byte byteValue() {
            return IL1Iii().byteValue();
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            Object objIL1Iii = IL1Iii();
            if (objIL1Iii instanceof Comparable) {
                return ((Comparable) objIL1Iii).compareTo(obj);
            }
            throw new ClassCastException(objIL1Iii.getClass().getName() + " is not Comparable.");
        }

        @Override // java.lang.Number
        public double doubleValue() {
            return IL1Iii().doubleValue();
        }

        @Override // java.lang.Number
        public float floatValue() {
            return IL1Iii().floatValue();
        }

        public int hashCode() {
            return IL1Iii().hashCode();
        }

        @Override // java.lang.Number
        public int intValue() {
            return IL1Iii().intValue();
        }

        @Override // java.lang.Number
        public long longValue() {
            return IL1Iii().longValue();
        }

        @Override // java.lang.Number
        public short shortValue() {
            return IL1Iii().shortValue();
        }

        public String toString() {
            return IL1Iii().toString();
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$Lil */
    public static final class Lil extends LlLI1 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final short f1198;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1198;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1198;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public short shortValue() {
            return this.f1198;
        }

        public Lil(Double d, short s) {
            super(d);
            this.f1198 = s;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$LlLI1 */
    public static abstract class LlLI1 extends LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Double f1199ill;

        @Override // p042L1ll.AbstractC1237ill.LL1IL
        public Number IL1Iii() {
            return this.f1199ill;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public double doubleValue() {
            return this.f1199ill.doubleValue();
        }

        public LlLI1(Double d) {
            this.f1199ill = d;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$Ll丨1, reason: invalid class name */
    public static final class Ll1 extends LlLI1 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f1200;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1200;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1200;
        }

        public Ll1(Double d, int i) {
            super(d);
            this.f1200 = i;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$L丨lLLL, reason: invalid class name */
    public static class LlLLL extends AbstractC1239lIII {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final short f1201;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public short shortValue() {
            return this.f1201;
        }

        public LlLLL(Long l, short s) {
            super(l);
            this.f1201 = s;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$iIi1 */
    public static final class iIi1 extends iIlLiL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final short f1202;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1202;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1202;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public short shortValue() {
            return this.f1202;
        }

        public iIi1(Float f, short s) {
            super(f);
            this.f1202 = s;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$iIlLiL */
    public static abstract class iIlLiL extends LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Float f1203ill;

        @Override // p042L1ll.AbstractC1237ill.LL1IL
        public Number IL1Iii() {
            return this.f1203ill;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public float floatValue() {
            return this.f1203ill.floatValue();
        }

        public iIlLiL(Float f) {
            this.f1203ill = f;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$lIi丨I, reason: invalid class name */
    public static final class lIiI extends LlLI1 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f1204;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1204;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1204;
        }

        public lIiI(Double d, int i) {
            super(d);
            this.f1204 = i;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$lI丨II, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC1239lIII extends LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Long f1205ill;

        @Override // p042L1ll.AbstractC1237ill.LL1IL
        public Number IL1Iii() {
            return this.f1205ill;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1205ill.longValue();
        }

        public AbstractC1239lIII(Long l) {
            this.f1205ill = l;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$lI丨lii, reason: invalid class name */
    public static final class lIlii extends iIlLiL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f1206;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1206;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1206;
        }

        public lIlii(Float f, int i) {
            super(f);
            this.f1206 = i;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$llliI */
    public static abstract class llliI extends LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Integer f1207ill;

        @Override // p042L1ll.AbstractC1237ill.LL1IL
        public Number IL1Iii() {
            return this.f1207ill;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1207ill.intValue();
        }

        public llliI(Integer num) {
            this.f1207ill = num;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$ll丨L1ii, reason: invalid class name */
    public static final class llL1ii extends iIlLiL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final byte f1208;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public byte byteValue() {
            return this.f1208;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1208;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1208;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public short shortValue() {
            return this.f1208;
        }

        public llL1ii(Float f, byte b) {
            super(f);
            this.f1208 = b;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$丨il, reason: invalid class name and case insensitive filesystem */
    public static final class C1240il extends LlLI1 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final byte f1209;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public byte byteValue() {
            return this.f1209;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1209;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public long longValue() {
            return this.f1209;
        }

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public short shortValue() {
            return this.f1209;
        }

        public C1240il(Double d, byte b) {
            super(d);
            this.f1209 = b;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$丨lL, reason: invalid class name */
    public static class lL extends llliI {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final byte f1210;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public byte byteValue() {
            return this.f1210;
        }

        public lL(Integer num, byte b) {
            super(num);
            this.f1210 = b;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$丨l丨, reason: invalid class name */
    public static class l extends AbstractC1239lIII {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final byte f1211;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public byte byteValue() {
            return this.f1211;
        }

        public l(Long l, byte b) {
            super(l);
            this.f1211 = b;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$丨丨丨1丨, reason: invalid class name */
    public static class C1 extends AbstractC1239lIII {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f1212;

        @Override // p042L1ll.AbstractC1237ill.LL1IL, java.lang.Number
        public int intValue() {
            return this.f1212;
        }

        public C1(Long l, int i) {
            super(l);
            this.f1212 = i;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$IL1Iii */
    public static final class IL1Iii extends IiL {
        public IL1Iii(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$ILil */
    public static final class ILil extends I1I {
        public ILil(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$I丨L, reason: invalid class name */
    public static final class IL extends I1I {
        public IL(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends IiL {
        public L11I(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 extends IiL {
        public iILLL1(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.il丨l丨$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL extends IiL {
        public lLi1LL(BigInteger bigInteger) {
            super(bigInteger);
        }
    }

    public static int I1I(Class cls, Class cls2) {
        if (cls2 == cls) {
            return 0;
        }
        if (cls2 == Integer.class) {
            if (cls == I11li1.class) {
                return 31003;
            }
            if (cls == BigDecimal.class) {
                return 41003;
            }
            if (cls == Long.class || cls == Double.class || cls == Float.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class) {
                return on.n;
            }
            if (cls == BigInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == C1.class) {
                return 21003;
            }
            if (cls == ILL.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == lIiI.class || cls == Ll1.class) {
                return 22003;
            }
            if (cls == C1238ILl.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == lL.class) {
                return 0;
            }
            if (cls == C1240il.class) {
                return 22003;
            }
            if (cls == l.class) {
                return 21003;
            }
            if (cls == Short.class) {
                return on.n;
            }
            if (cls == LlLLL.class) {
                return 21003;
            }
            if (cls == L111.class) {
                return on.n;
            }
            if (cls == lIlii.class || cls == llL1ii.class || cls == iIi1.class) {
                return 21003;
            }
            if (cls == lLi1LL.class) {
                return 16003;
            }
            if (cls == iILLL1.class || cls == ILil.class || cls == IL.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == IL1Iii.class) {
                return 16003;
            }
            if (cls == I11L.class) {
                return 0;
            }
            if (cls == Lil.class) {
                return 22003;
            }
            return cls == L11I.class ? 16003 : Integer.MAX_VALUE;
        }
        if (cls2 == Long.class) {
            if (cls == Integer.class) {
                return 10004;
            }
            if (cls == I11li1.class) {
                return 31004;
            }
            if (cls == BigDecimal.class) {
                return 41004;
            }
            if (cls == Double.class || cls == Float.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class) {
                return 10004;
            }
            if (cls == BigInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == C1.class) {
                return 0;
            }
            if (cls == ILL.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == lIiI.class || cls == Ll1.class || cls == C1238ILl.class) {
                return 21004;
            }
            if (cls == lL.class) {
                return 10004;
            }
            if (cls == C1240il.class) {
                return 21004;
            }
            if (cls == l.class) {
                return 0;
            }
            if (cls == Short.class) {
                return 10004;
            }
            if (cls == LlLLL.class) {
                return 0;
            }
            if (cls == L111.class) {
                return 10004;
            }
            if (cls == lIlii.class || cls == llL1ii.class || cls == iIi1.class) {
                return 21004;
            }
            if (cls == lLi1LL.class || cls == iILLL1.class) {
                return 15004;
            }
            if (cls == ILil.class || cls == IL.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == IL1Iii.class) {
                return 15004;
            }
            if (cls == I11L.class) {
                return 10004;
            }
            if (cls == Lil.class) {
                return 21004;
            }
            return cls == L11I.class ? 15004 : Integer.MAX_VALUE;
        }
        if (cls2 == Double.class) {
            if (cls == Integer.class) {
                return 20007;
            }
            if (cls == I11li1.class || cls == BigDecimal.class) {
                return 32007;
            }
            if (cls == Long.class) {
                return 30007;
            }
            if (cls == Float.class) {
                return 10007;
            }
            if (cls == Byte.class) {
                return 20007;
            }
            if (cls == BigInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == C1.class) {
                return 21007;
            }
            if (cls == ILL.class || cls == lIiI.class || cls == Ll1.class || cls == C1238ILl.class) {
                return 0;
            }
            if (cls == lL.class) {
                return 20007;
            }
            if (cls == C1240il.class) {
                return 0;
            }
            if (cls == l.class) {
                return 21007;
            }
            if (cls == Short.class) {
                return 20007;
            }
            if (cls == LlLLL.class) {
                return 21007;
            }
            if (cls == L111.class) {
                return 20007;
            }
            if (cls == lIlii.class || cls == llL1ii.class || cls == iIi1.class) {
                return 10007;
            }
            if (cls == lLi1LL.class) {
                return 20007;
            }
            if (cls == iILLL1.class) {
                return 30007;
            }
            if (cls == ILil.class || cls == IL.class || cls == IL1Iii.class || cls == I11L.class) {
                return 20007;
            }
            if (cls == Lil.class) {
                return 0;
            }
            return cls == L11I.class ? 20007 : Integer.MAX_VALUE;
        }
        if (cls2 == Float.class) {
            if (cls == Integer.class) {
                return 30006;
            }
            if (cls == I11li1.class || cls == BigDecimal.class) {
                return 33006;
            }
            if (cls == Long.class) {
                return 40006;
            }
            if (cls == Double.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class) {
                return 20006;
            }
            if (cls == BigInteger.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == C1.class || cls == ILL.class) {
                return 30006;
            }
            if (cls == lIiI.class) {
                return 23006;
            }
            if (cls == Ll1.class) {
                return 30006;
            }
            if (cls == C1238ILl.class) {
                return 40006;
            }
            if (cls == lL.class) {
                return 24006;
            }
            if (cls == C1240il.class) {
                return 23006;
            }
            if (cls == l.class) {
                return 24006;
            }
            if (cls == Short.class) {
                return 20006;
            }
            if (cls == LlLLL.class) {
                return 24006;
            }
            if (cls == L111.class) {
                return 20006;
            }
            if (cls == lIlii.class || cls == llL1ii.class || cls == iIi1.class) {
                return 0;
            }
            if (cls == lLi1LL.class) {
                return 30006;
            }
            if (cls == iILLL1.class || cls == ILil.class) {
                return 40006;
            }
            if (cls == IL.class || cls == IL1Iii.class || cls == I11L.class) {
                return 24006;
            }
            if (cls == Lil.class) {
                return 23006;
            }
            return cls == L11I.class ? 24006 : Integer.MAX_VALUE;
        }
        if (cls2 == Byte.class) {
            if (cls == Integer.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == I11li1.class) {
                return 35001;
            }
            if (cls == BigDecimal.class) {
                return 45001;
            }
            if (cls == Long.class || cls == Double.class || cls == Float.class || cls == BigInteger.class || cls == C1.class || cls == ILL.class || cls == lIiI.class || cls == Ll1.class || cls == C1238ILl.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == lL.class) {
                return 22001;
            }
            if (cls == C1240il.class) {
                return 25001;
            }
            if (cls == l.class) {
                return 23001;
            }
            if (cls == Short.class || cls == LlLLL.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == L111.class) {
                return 21001;
            }
            if (cls == lIlii.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == llL1ii.class) {
                return 23001;
            }
            return (cls == iIi1.class || cls == lLi1LL.class || cls == iILLL1.class || cls == ILil.class || cls == IL.class || cls != IL1Iii.class) ? Integer.MAX_VALUE : 18001;
        }
        if (cls2 == Short.class) {
            if (cls == Integer.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == I11li1.class) {
                return 34002;
            }
            if (cls == BigDecimal.class) {
                return 44002;
            }
            if (cls == Long.class || cls == Double.class || cls == Float.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class) {
                return 10002;
            }
            if (cls == BigInteger.class || cls == C1.class || cls == ILL.class || cls == lIiI.class || cls == Ll1.class || cls == C1238ILl.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == lL.class) {
                return 21002;
            }
            if (cls == C1240il.class) {
                return 24002;
            }
            if (cls == l.class || cls == LlLLL.class) {
                return 22002;
            }
            if (cls == L111.class) {
                return 0;
            }
            if (cls == lIlii.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == llL1ii.class || cls == iIi1.class) {
                return 22002;
            }
            if (cls == lLi1LL.class || cls == iILLL1.class || cls == ILil.class || cls == IL.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == IL1Iii.class) {
                return 17002;
            }
            if (cls == I11L.class) {
                return 21002;
            }
            if (cls == Lil.class) {
                return 24002;
            }
            return cls == L11I.class ? 17002 : Integer.MAX_VALUE;
        }
        if (cls2 == BigDecimal.class) {
            if (cls == Integer.class) {
                return 20008;
            }
            if (cls == I11li1.class) {
                return 0;
            }
            if (cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class) {
                return 20008;
            }
            if (cls == BigInteger.class) {
                return 10008;
            }
            if (cls == C1.class || cls == ILL.class || cls == lIiI.class || cls == Ll1.class || cls == C1238ILl.class || cls == lL.class || cls == C1240il.class || cls == l.class || cls == Short.class || cls == LlLLL.class || cls == L111.class || cls == lIlii.class || cls == llL1ii.class || cls == iIi1.class) {
                return 20008;
            }
            if (cls == lLi1LL.class || cls == iILLL1.class || cls == ILil.class || cls == IL.class || cls == IL1Iii.class) {
                return 10008;
            }
            if (cls == I11L.class || cls == Lil.class) {
                return 20008;
            }
            return cls == L11I.class ? 10008 : Integer.MAX_VALUE;
        }
        if (cls2 == BigInteger.class) {
            if (cls == Integer.class || cls == I11li1.class) {
                return 10005;
            }
            if (cls == BigDecimal.class) {
                return 40005;
            }
            if (cls == Long.class) {
                return 10005;
            }
            if (cls == Double.class || cls == Float.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == Byte.class || cls == C1.class) {
                return 10005;
            }
            if (cls == ILL.class) {
                return Integer.MAX_VALUE;
            }
            if (cls == lIiI.class || cls == Ll1.class || cls == C1238ILl.class) {
                return 21005;
            }
            if (cls == lL.class) {
                return 10005;
            }
            if (cls == C1240il.class) {
                return 21005;
            }
            if (cls == l.class || cls == Short.class || cls == LlLLL.class || cls == L111.class) {
                return 10005;
            }
            if (cls == lIlii.class || cls == llL1ii.class || cls == iIi1.class) {
                return 25005;
            }
            if (cls == lLi1LL.class || cls == iILLL1.class || cls == ILil.class || cls == IL.class || cls == IL1Iii.class) {
                return 0;
            }
            if (cls == I11L.class) {
                return 10005;
            }
            if (cls == Lil.class) {
                return 21005;
            }
            if (cls == L11I.class) {
                return 0;
            }
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Number IL1Iii(java.lang.Number r25, int r26) {
        /*
            Method dump skipped, instruction units count: 761
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p042L1ll.AbstractC1237ill.IL1Iii(java.lang.Number, int):java.lang.Number");
    }

    public static int ILil(Class cls, Class cls2) {
        Class clsM13069ILl = li1.lL.m13069ILl(cls);
        Class clsM13069ILl2 = li1.lL.m13069ILl(cls2);
        if (clsM13069ILl == clsM13069ILl2) {
            return 0;
        }
        if (clsM13069ILl == Integer.class) {
            if (clsM13069ILl2 == Long.class) {
                return 1;
            }
            if (clsM13069ILl2 == Double.class) {
                return 4;
            }
            if (clsM13069ILl2 == Float.class) {
                return 3;
            }
            if (clsM13069ILl2 == Byte.class) {
                return -2;
            }
            if (clsM13069ILl2 == Short.class) {
                return -1;
            }
            if (clsM13069ILl2 == BigDecimal.class) {
                return 5;
            }
            if (clsM13069ILl2 != BigInteger.class) {
                return 0;
            }
            return 2;
        }
        if (clsM13069ILl == Long.class) {
            if (clsM13069ILl2 == Integer.class) {
                return -1;
            }
            if (clsM13069ILl2 == Double.class) {
                return 3;
            }
            if (clsM13069ILl2 == Float.class) {
                return 2;
            }
            if (clsM13069ILl2 == Byte.class) {
                return -3;
            }
            if (clsM13069ILl2 == Short.class) {
                return -2;
            }
            if (clsM13069ILl2 == BigDecimal.class) {
                return 4;
            }
            if (clsM13069ILl2 != BigInteger.class) {
                return 0;
            }
            return 1;
        }
        if (clsM13069ILl == Double.class) {
            if (clsM13069ILl2 == Integer.class) {
                return -4;
            }
            if (clsM13069ILl2 == Long.class) {
                return -3;
            }
            if (clsM13069ILl2 == Float.class) {
                return -1;
            }
            if (clsM13069ILl2 == Byte.class) {
                return -6;
            }
            if (clsM13069ILl2 == Short.class) {
                return -5;
            }
            if (clsM13069ILl2 == BigDecimal.class) {
                return 1;
            }
            if (clsM13069ILl2 != BigInteger.class) {
                return 0;
            }
            return -2;
        }
        if (clsM13069ILl == Float.class) {
            if (clsM13069ILl2 == Integer.class) {
                return -3;
            }
            if (clsM13069ILl2 == Long.class) {
                return -2;
            }
            if (clsM13069ILl2 == Double.class) {
                return 1;
            }
            if (clsM13069ILl2 == Byte.class) {
                return -5;
            }
            if (clsM13069ILl2 == Short.class) {
                return -4;
            }
            if (clsM13069ILl2 == BigDecimal.class) {
                return 2;
            }
            if (clsM13069ILl2 != BigInteger.class) {
                return 0;
            }
            return -1;
        }
        if (clsM13069ILl == Byte.class) {
            if (clsM13069ILl2 == Integer.class) {
                return 2;
            }
            if (clsM13069ILl2 == Long.class) {
                return 3;
            }
            if (clsM13069ILl2 == Double.class) {
                return 6;
            }
            if (clsM13069ILl2 == Float.class) {
                return 5;
            }
            if (clsM13069ILl2 == Short.class) {
                return 1;
            }
            if (clsM13069ILl2 == BigDecimal.class) {
                return 7;
            }
            if (clsM13069ILl2 != BigInteger.class) {
                return 0;
            }
            return 4;
        }
        if (clsM13069ILl == Short.class) {
            if (clsM13069ILl2 == Integer.class) {
                return 1;
            }
            if (clsM13069ILl2 == Long.class) {
                return 2;
            }
            if (clsM13069ILl2 == Double.class) {
                return 5;
            }
            if (clsM13069ILl2 == Float.class) {
                return 4;
            }
            if (clsM13069ILl2 == Byte.class) {
                return -1;
            }
            if (clsM13069ILl2 == BigDecimal.class) {
                return 6;
            }
            if (clsM13069ILl2 != BigInteger.class) {
                return 0;
            }
            return 3;
        }
        if (clsM13069ILl == BigDecimal.class) {
            if (clsM13069ILl2 == Integer.class) {
                return -5;
            }
            if (clsM13069ILl2 == Long.class) {
                return -4;
            }
            if (clsM13069ILl2 == Double.class) {
                return -1;
            }
            if (clsM13069ILl2 == Float.class) {
                return -2;
            }
            if (clsM13069ILl2 == Byte.class) {
                return -7;
            }
            if (clsM13069ILl2 == Short.class) {
                return -6;
            }
            if (clsM13069ILl2 != BigInteger.class) {
                return 0;
            }
            return -3;
        }
        if (clsM13069ILl == BigInteger.class) {
            if (clsM13069ILl2 == Integer.class) {
                return -2;
            }
            if (clsM13069ILl2 == Long.class) {
                return -1;
            }
            if (clsM13069ILl2 == Double.class) {
                return 2;
            }
            if (clsM13069ILl2 == Float.class) {
                return 1;
            }
            if (clsM13069ILl2 == Byte.class) {
                return -4;
            }
            if (clsM13069ILl2 == Short.class) {
                return -3;
            }
            if (clsM13069ILl2 == BigDecimal.class) {
                return 3;
            }
        }
        return 0;
    }
}
