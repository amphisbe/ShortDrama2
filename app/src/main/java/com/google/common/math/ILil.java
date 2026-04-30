package com.google.common.math;

import java.math.RoundingMode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final double f26640IL1Iii = Math.log(2.0d);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final double[] f26641ILil = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f26642IL1Iii;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f26642IL1Iii = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26642IL1Iii[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26642IL1Iii[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26642IL1Iii[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26642IL1Iii[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26642IL1Iii[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26642IL1Iii[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26642IL1Iii[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static boolean I1I(double d) {
        if (d > 0.0d && I1I.I1I(d)) {
            long jILil = I1I.ILil(d);
            if ((jILil & (jILil - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean IL1Iii(double d, double d2, double d3) {
        IiL.m6341IL("tolerance", d3);
        if (Math.copySign(d - d2, 1.0d) <= d3 || d == d2) {
            return true;
        }
        return Double.isNaN(d) && Double.isNaN(d2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m6335IL(double r5, java.math.RoundingMode r7) {
        /*
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L10
            boolean r0 = com.google.common.math.I1I.I1I(r5)
            if (r0 == 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            java.lang.String r3 = "x must be positive and finite"
            p016IiL.LlLI1.Ilil(r0, r3)
            int r0 = java.lang.Math.getExponent(r5)
            boolean r3 = com.google.common.math.I1I.m6334IL(r5)
            if (r3 != 0) goto L2a
            r0 = 4841369599423283200(0x4330000000000000, double:4.503599627370496E15)
            double r5 = r5 * r0
            int r5 = m6335IL(r5, r7)
            int r5 = r5 + (-52)
            return r5
        L2a:
            int[] r3 = com.google.common.math.ILil.IL1Iii.f26642IL1Iii
            int r7 = r7.ordinal()
            r7 = r3[r7]
            switch(r7) {
                case 1: goto L61;
                case 2: goto L68;
                case 3: goto L5a;
                case 4: goto L52;
                case 5: goto L48;
                case 6: goto L3b;
                case 7: goto L3b;
                case 8: goto L3b;
                default: goto L35;
            }
        L35:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>()
            throw r5
        L3b:
            double r5 = com.google.common.math.I1I.Ilil(r5)
            double r5 = r5 * r5
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 <= 0) goto L68
            r1 = r2
            goto L68
        L48:
            if (r0 < 0) goto L4b
            r1 = r2
        L4b:
            boolean r5 = I1I(r5)
        L4f:
            r5 = r5 ^ r2
            r1 = r1 & r5
            goto L68
        L52:
            if (r0 >= 0) goto L55
            r1 = r2
        L55:
            boolean r5 = I1I(r5)
            goto L4f
        L5a:
            boolean r5 = I1I(r5)
            r1 = r5 ^ 1
            goto L68
        L61:
            boolean r5 = I1I(r5)
            com.google.common.math.IiL.m6342iILLL1(r5)
        L68:
            if (r1 == 0) goto L6b
            int r0 = r0 + r2
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.math.ILil.m6335IL(double, java.math.RoundingMode):int");
    }

    public static boolean ILil(double d) {
        if (I1I.I1I(d)) {
            if (d == 0.0d || 52 - Long.numberOfTrailingZeros(I1I.ILil(d)) <= Math.getExponent(d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static double Ilil(double d, RoundingMode roundingMode) {
        int i;
        if (I1I.I1I(d)) {
            switch (IL1Iii.f26642IL1Iii[roundingMode.ordinal()]) {
                case 1:
                    IiL.m6342iILLL1(ILil(d));
                    return d;
                case 2:
                    if (d < 0.0d && !ILil(d)) {
                        return ((long) d) - 1;
                    }
                    return d;
                case 3:
                    if (d > 0.0d && !ILil(d)) {
                        return ((long) d) + 1;
                    }
                    return d;
                case 4:
                    return d;
                case 5:
                    if (!ILil(d)) {
                        long j = (long) d;
                        if (d > 0.0d) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        return j + ((long) i);
                    }
                    return d;
                case 6:
                    return Math.rint(d);
                case 7:
                    double dRint = Math.rint(d);
                    if (Math.abs(d - dRint) == 0.5d) {
                        return d + Math.copySign(0.5d, d);
                    }
                    return dRint;
                case 8:
                    double dRint2 = Math.rint(d);
                    if (Math.abs(d - dRint2) != 0.5d) {
                        return dRint2;
                    }
                    return d;
                default:
                    throw new AssertionError();
            }
        }
        throw new ArithmeticException("input is infinite or NaN");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static long m6336lLi1LL(double d, RoundingMode roundingMode) {
        boolean z;
        double dIlil = Ilil(d, roundingMode);
        boolean z2 = false;
        if ((-9.223372036854776E18d) - dIlil < 1.0d) {
            z = true;
        } else {
            z = false;
        }
        if (dIlil < 9.223372036854776E18d) {
            z2 = true;
        }
        IiL.IL1Iii(z & z2, d, roundingMode);
        return (long) dIlil;
    }
}
