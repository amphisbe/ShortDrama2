package org.greenrobot.eclipse.jdt.internal.compiler.flow;

import Il1iLLi.IIiI;
import Il1iLLi.LlLLL;
import java.util.Arrays;
import lLL.iIl1il;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class UnconditionalFlowInfo extends iIl1il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f32393I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public long[][] f32394ILL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f32395Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f18341IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long f18342IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f18343Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f18344L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f18345iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f18346lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long f18347il;

    @Override // lLL.iIl1il
    public final boolean I11li1(IIiI iIiI) {
        if ((this.f31128IL1Iii & 4) != 0 && (iIiI.f473ILlLl.f18424ILlLl & 2) == 0) {
            int i = iIiI.f21672Ll + this.f18343Ll1;
            if (i < 64) {
                return ((1 << i) & (this.f18345iILLL1 & ((~this.f32395Ilil) | (~this.f18346lLi1LL)))) != 0;
            }
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                return false;
            }
            int i2 = (i / 64) - 1;
            long[] jArr2 = jArr[2];
            if (i2 >= jArr2.length) {
                return false;
            }
            if ((((~jArr2[i2]) | (~jArr[3][i2])) & jArr[4][i2] & (1 << (i % 64))) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // lLL.iIl1il
    public iIl1il IL1Iii(iIl1il iil1il) {
        return m14708LIl(iil1il, true);
    }

    @Override // lLL.iIl1il
    public iIl1il ILil(iIl1il iil1il) {
        return m14708LIl(iil1il, false);
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: Ll丨1 */
    public iIl1il mo12959Ll1() {
        return this;
    }

    @Override // lLL.iIl1il
    public UnconditionalFlowInfo i1() {
        return this;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: ili丨11 */
    public UnconditionalFlowInfo mo12965ili11() {
        return this;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: lIi丨I */
    public iIl1il mo12967lIiI() {
        return this;
    }

    public static class AssertionFailedException extends RuntimeException {
        private static final long serialVersionUID = 1827352841030089703L;

        public AssertionFailedException(String str) {
            super(str);
        }
    }

    public static boolean L1iI1(boolean z, String str) {
        if (z) {
            return z;
        }
        throw new AssertionFailedException("assertion failed: " + str);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static UnconditionalFlowInfo m14706iILilI(int i, int i2) {
        UnconditionalFlowInfo unconditionalFlowInfo = new UnconditionalFlowInfo();
        unconditionalFlowInfo.f18343Ll1 = i2;
        for (int i3 = 0; i3 < i; i3++) {
            unconditionalFlowInfo.lL(i3 + i2);
        }
        return unconditionalFlowInfo;
    }

    public final boolean I1(int i) {
        if (i < 64) {
            return ((1 << i) & this.f32393I1I) != 0;
        }
        long[][] jArr = this.f32394ILL;
        if (jArr == null) {
            return false;
        }
        int i2 = (i / 64) - 1;
        long[] jArr2 = jArr[0];
        if (i2 >= jArr2.length) {
            return false;
        }
        return ((1 << (i % 64)) & jArr2[i2]) != 0;
    }

    @Override // lLL.iIl1il
    public final boolean I11L(IIiI iIiI) {
        int i = this.f31128IL1Iii;
        if ((i & 3) != 0 || (i & 4) == 0) {
            return false;
        }
        int i2 = iIiI.f21672Ll + this.f18343Ll1;
        if (i2 < 64) {
            long j = this.f18342IiL;
            return (((((~this.f18345iILLL1) & (~this.f18346lLi1LL)) | (~this.f32395Ilil)) & j) & (1 << i2)) != 0;
        }
        long[][] jArr = this.f32394ILL;
        if (jArr == null) {
            return false;
        }
        int i3 = (i2 / 64) - 1;
        long[] jArr2 = jArr[2];
        if (i3 >= jArr2.length) {
            return false;
        }
        return (((((~jArr[3][i3]) & (~jArr[4][i3])) | (~jArr2[i3])) & jArr[5][i3]) & (1 << (i2 % 64))) != 0;
    }

    @Override // lLL.iIl1il
    public iIl1il I1I(iIl1il iil1il) {
        UnconditionalFlowInfo unconditionalFlowInfo = iIl1il.f31127ILil;
        if (this == unconditionalFlowInfo || iil1il == unconditionalFlowInfo) {
            return this;
        }
        UnconditionalFlowInfo unconditionalFlowInfoI1 = iil1il.i1();
        this.f18341IL |= unconditionalFlowInfoI1.f18341IL;
        long[][] jArr = this.f32394ILL;
        int i = 0;
        if (jArr != null) {
            long[][] jArr2 = unconditionalFlowInfoI1.f32394ILL;
            if (jArr2 != null) {
                int length = jArr[0].length;
                int length2 = jArr2[0].length;
                if (length < length2) {
                    for (int i2 = 0; i2 < 8; i2++) {
                        long[][] jArr3 = this.f32394ILL;
                        long[] jArr4 = jArr3[i2];
                        long[] jArr5 = new long[length2];
                        jArr3[i2] = jArr5;
                        System.arraycopy(jArr4, 0, jArr5, 0, length);
                    }
                    while (i < length) {
                        long[] jArr6 = this.f32394ILL[1];
                        jArr6[i] = jArr6[i] | unconditionalFlowInfoI1.f32394ILL[1][i];
                        i++;
                    }
                    while (i < length2) {
                        this.f32394ILL[1][i] = unconditionalFlowInfoI1.f32394ILL[1][i];
                        i++;
                    }
                } else {
                    while (i < length2) {
                        long[] jArr7 = this.f32394ILL[1];
                        jArr7[i] = jArr7[i] | unconditionalFlowInfoI1.f32394ILL[1][i];
                        i++;
                    }
                }
            }
        } else {
            long[][] jArr8 = unconditionalFlowInfoI1.f32394ILL;
            if (jArr8 != null) {
                int length3 = jArr8[0].length;
                m14709LlLiLL(length3);
                System.arraycopy(unconditionalFlowInfoI1.f32394ILL[1], 0, this.f32394ILL[1], 0, length3);
            }
        }
        iI(unconditionalFlowInfoI1);
        return this;
    }

    public void I1IILIIL(int i) {
        if (this != iIl1il.f31127ILil) {
            if (i < 64) {
                long j = this.f32393I1I;
                long j2 = ~(1 << i);
                this.f32393I1I = j & j2;
                this.f18341IL = j2 & this.f18341IL;
                return;
            }
            int i2 = (i / 64) - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr != null) {
                long[] jArr2 = jArr[0];
                if (i2 >= jArr2.length) {
                    return;
                }
                long j3 = jArr2[i2];
                long j4 = ~(1 << (i % 64));
                jArr2[i2] = j3 & j4;
                long[] jArr3 = jArr[1];
                jArr3[i2] = j4 & jArr3[i2];
            }
        }
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: I1L丨11L */
    public iIl1il mo12952I1L11L(int i) {
        if (this == iIl1il.f31127ILil) {
            return this;
        }
        if (i == 0) {
            this.f31128IL1Iii &= -4;
            return this;
        }
        if (i == 2) {
            this.f31128IL1Iii |= 2;
            return this;
        }
        if ((this.f31128IL1Iii & 3) == 0) {
            this.f18341IL = 0L;
            long[][] jArr = this.f32394ILL;
            if (jArr != null) {
                int length = jArr[0].length;
                for (int i2 = 0; i2 < length; i2++) {
                    this.f32394ILL[1][i2] = 0;
                }
            }
        }
        this.f31128IL1Iii = i | this.f31128IL1Iii;
        return this;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: IL丨丨l */
    public final boolean mo12954ILl(LlLLL llLLL) {
        if ((this.f31128IL1Iii & 1) != 0) {
            return true;
        }
        return I1(llLLL.f21672Ll);
    }

    @Override // lLL.iIl1il
    public final boolean Ilil(IIiI iIiI) {
        int i;
        if ((this.f31128IL1Iii & 4) != 0 && (iIiI.f473ILlLl.f18424ILlLl & 2) == 0) {
            int i2 = iIiI.f21672Ll + this.f18343Ll1;
            if (i2 < 64) {
                return ((1 << i2) & ((this.f32395Ilil & this.f18346lLi1LL) & ((~this.f18345iILLL1) | (~this.f18342IiL)))) != 0;
            }
            long[][] jArr = this.f32394ILL;
            if (jArr == null || (i = (i2 / 64) - 1) >= jArr[0].length) {
                return false;
            }
            if ((((~jArr[4][i]) | (~jArr[5][i])) & jArr[2][i] & jArr[3][i] & (1 << (i2 % 64))) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public UnconditionalFlowInfo m14707I() {
        if (this != iIl1il.f31127ILil) {
            this.f18341IL = 0L;
            this.f32393I1I = 0L;
            long[][] jArr = this.f32394ILL;
            if (jArr != null) {
                int length = jArr[0].length;
                for (int i = 0; i < length; i++) {
                    long[][] jArr2 = this.f32394ILL;
                    long[] jArr3 = jArr2[0];
                    jArr2[1][i] = 0;
                    jArr3[i] = 0;
                }
            }
        }
        return this;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: L11丨 */
    public UnconditionalFlowInfo mo12956L11() {
        if (this == iIl1il.f31127ILil) {
            return this;
        }
        UnconditionalFlowInfo unconditionalFlowInfo = new UnconditionalFlowInfo();
        unconditionalFlowInfo.f32393I1I = this.f32393I1I;
        unconditionalFlowInfo.f18341IL = this.f18341IL;
        unconditionalFlowInfo.f18344L11I = -1L;
        unconditionalFlowInfo.f18347il = -1L;
        unconditionalFlowInfo.f31128IL1Iii = (this.f31128IL1Iii & (-5)) | 64;
        unconditionalFlowInfo.f18343Ll1 = this.f18343Ll1;
        if (this.f32394ILL == null) {
            return unconditionalFlowInfo;
        }
        long[][] jArr = new long[8][];
        unconditionalFlowInfo.f32394ILL = jArr;
        long[] jArr2 = this.f32394ILL[0];
        int length = jArr2.length;
        long[] jArr3 = new long[length];
        jArr[0] = jArr3;
        System.arraycopy(jArr2, 0, jArr3, 0, length);
        long[] jArr4 = this.f32394ILL[1];
        long[] jArr5 = new long[length];
        unconditionalFlowInfo.f32394ILL[1] = jArr5;
        System.arraycopy(jArr4, 0, jArr5, 0, length);
        for (int i = 2; i < 8; i++) {
            unconditionalFlowInfo.f32394ILL[i] = new long[length];
        }
        Arrays.fill(unconditionalFlowInfo.f32394ILL[6], -1L);
        Arrays.fill(unconditionalFlowInfo.f32394ILL[7], -1L);
        return unconditionalFlowInfo;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo12957L111(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            if (i < 64) {
                long j = 1 << i;
                this.f32395Ilil |= j;
                this.f18345iILLL1 |= j;
                long j2 = this.f18346lLi1LL;
                long j3 = ~j;
                this.f18346lLi1LL = j2 & j3;
                this.f18342IiL &= j3;
                this.f18344L11I &= j3;
                this.f18347il &= j3;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        long[][] jArr2 = this.f32394ILL;
                        long[] jArr3 = jArr2[i4];
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                    }
                }
            }
            long[][] jArr5 = this.f32394ILL;
            long[] jArr6 = jArr5[2];
            long j4 = 1 << (i % 64);
            jArr6[i3] = jArr6[i3] | j4;
            long[] jArr7 = jArr5[4];
            jArr7[i3] = jArr7[i3] | j4;
            long[] jArr8 = jArr5[3];
            long j5 = jArr8[i3];
            long j6 = ~j4;
            jArr8[i3] = j5 & j6;
            long[] jArr9 = jArr5[5];
            jArr9[i3] = jArr9[i3] & j6;
            long[] jArr10 = jArr5[6];
            jArr10[i3] = jArr10[i3] & j6;
            long[] jArr11 = jArr5[7];
            jArr11[i3] = jArr11[i3] & j6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a0 A[LOOP:3: B:69:0x0285->B:77:0x02a0, LOOP_END] */
    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final lLL.iIl1il m14708LIl(lLL.iIl1il r60, boolean r61) {
        /*
            Method dump skipped, instruction units count: 1018
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo.m14708LIl(lLL.iIl1il丨, boolean):lLL.iIl1il丨");
    }

    @Override // lLL.iIl1il
    public void LL1IL(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            lL(iIiI.f21672Ll + this.f18343Ll1);
        }
    }

    @Override // lLL.iIl1il
    public void LLL(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            if (i < 64) {
                long j = this.f32395Ilil;
                long j2 = ~(1 << i);
                this.f32395Ilil = j & j2;
                this.f18346lLi1LL &= j2;
                this.f18345iILLL1 &= j2;
                this.f18342IiL &= j2;
                this.f18344L11I &= j2;
                this.f18347il &= j2;
                return;
            }
            int i2 = (i / 64) - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr != null) {
                long[] jArr2 = jArr[2];
                if (i2 >= jArr2.length) {
                    return;
                }
                long j3 = jArr2[i2];
                long j4 = ~(1 << (i % 64));
                jArr2[i2] = j3 & j4;
                long[] jArr3 = jArr[3];
                jArr3[i2] = jArr3[i2] & j4;
                long[] jArr4 = jArr[4];
                jArr4[i2] = jArr4[i2] & j4;
                long[] jArr5 = jArr[5];
                jArr5[i2] = jArr5[i2] & j4;
                long[] jArr6 = jArr[6];
                jArr6[i2] = jArr6[i2] & j4;
                long[] jArr7 = jArr[7];
                jArr7[i2] = jArr7[i2] & j4;
            }
        }
    }

    @Override // lLL.iIl1il
    public final boolean Lil(IIiI iIiI) {
        if ((this.f31128IL1Iii & 1) == 0 || (iIiI.f365ilILI.f18149lILiL & 1073741824) == 0) {
            return I1(iIiI.f21672Ll + this.f18343Ll1);
        }
        return true;
    }

    @Override // lLL.iIl1il
    public final boolean LlLI1(IIiI iIiI) {
        int i = this.f31128IL1Iii;
        if ((i & 3) != 0 || (i & 4) == 0) {
            return false;
        }
        if ((iIiI.f473ILlLl.f18424ILlLl & 2) != 0 || iIiI.I11L() != iILLL1.f32995IL1Iii) {
            return true;
        }
        int i2 = iIiI.f21672Ll + this.f18343Ll1;
        if (i2 < 64) {
            return (((this.f32395Ilil & this.f18345iILLL1) & ((~this.f18346lLi1LL) | this.f18342IiL)) & (1 << i2)) != 0;
        }
        long[][] jArr = this.f32394ILL;
        if (jArr == null) {
            return false;
        }
        int i3 = (i2 / 64) - 1;
        long[] jArr2 = jArr[2];
        if (i3 >= jArr2.length) {
            return false;
        }
        return ((((~jArr[3][i3]) | jArr[5][i3]) & (jArr2[i3] & jArr[4][i3])) & (1 << (i2 % 64))) != 0;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m14709LlLiLL(int i) {
        this.f32394ILL = new long[8][];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f32394ILL[i2] = new long[i];
        }
        if ((this.f31128IL1Iii & 64) != 0) {
            Arrays.fill(this.f32394ILL[6], -1L);
            Arrays.fill(this.f32394ILL[7], -1L);
        }
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: L丨1l */
    public void mo12960L1l(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            long j = 0;
            if (i < 64) {
                long j2 = 1 << i;
                L1iI1((this.f32395Ilil & j2) == 0, "Adding 'potentially null' mark in unexpected state");
                this.f18346lLi1LL |= j2;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    int i4 = 0;
                    while (i4 < 8) {
                        long[][] jArr2 = this.f32394ILL;
                        long[] jArr3 = jArr2[i4];
                        long j3 = j;
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                        i4++;
                        j = j3;
                    }
                }
            }
            long j4 = j;
            long j5 = 1 << (i % 64);
            long[][] jArr5 = this.f32394ILL;
            long[] jArr6 = jArr5[3];
            jArr6[i3] = jArr6[i3] | j5;
            L1iI1((j5 & jArr5[2][i3]) == j4, "Adding 'potentially null' mark in unexpected state");
        }
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public iIl1il mo12961L11I() {
        if (this == iIl1il.f31127ILil) {
            return this;
        }
        UnconditionalFlowInfo unconditionalFlowInfo = new UnconditionalFlowInfo();
        unconditionalFlowInfo.f32393I1I = this.f32393I1I;
        unconditionalFlowInfo.f18341IL = this.f18341IL;
        int i = this.f31128IL1Iii;
        boolean z = (i & 4) != 0;
        if (z) {
            unconditionalFlowInfo.f32395Ilil = this.f32395Ilil;
            unconditionalFlowInfo.f18346lLi1LL = this.f18346lLi1LL;
            unconditionalFlowInfo.f18345iILLL1 = this.f18345iILLL1;
            unconditionalFlowInfo.f18342IiL = this.f18342IiL;
        }
        unconditionalFlowInfo.f18344L11I = this.f18344L11I;
        unconditionalFlowInfo.f18347il = this.f18347il;
        unconditionalFlowInfo.f31128IL1Iii = i;
        unconditionalFlowInfo.f18343Ll1 = this.f18343Ll1;
        if (this.f32394ILL == null) {
            return unconditionalFlowInfo;
        }
        long[][] jArr = new long[8][];
        unconditionalFlowInfo.f32394ILL = jArr;
        long[] jArr2 = this.f32394ILL[0];
        int length = jArr2.length;
        long[] jArr3 = new long[length];
        jArr[0] = jArr3;
        System.arraycopy(jArr2, 0, jArr3, 0, length);
        long[] jArr4 = this.f32394ILL[1];
        long[] jArr5 = new long[length];
        unconditionalFlowInfo.f32394ILL[1] = jArr5;
        System.arraycopy(jArr4, 0, jArr5, 0, length);
        int i2 = 2;
        if (z) {
            while (i2 < 6) {
                long[] jArr6 = this.f32394ILL[i2];
                long[] jArr7 = new long[length];
                unconditionalFlowInfo.f32394ILL[i2] = jArr7;
                System.arraycopy(jArr6, 0, jArr7, 0, length);
                i2++;
            }
        } else {
            while (i2 < 6) {
                unconditionalFlowInfo.f32394ILL[i2] = new long[length];
                i2++;
            }
        }
        long[] jArr8 = this.f32394ILL[6];
        long[] jArr9 = new long[length];
        unconditionalFlowInfo.f32394ILL[6] = jArr9;
        System.arraycopy(jArr8, 0, jArr9, 0, length);
        long[] jArr10 = this.f32394ILL[7];
        long[] jArr11 = new long[length];
        unconditionalFlowInfo.f32394ILL[7] = jArr11;
        System.arraycopy(jArr10, 0, jArr11, 0, length);
        return unconditionalFlowInfo;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: L丨lLLL */
    public void mo12962LlLLL(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            if (i < 64) {
                long j = 1 << i;
                long j2 = this.f32395Ilil;
                if ((j & j2) != 0) {
                    long j3 = (~this.f18346lLi1LL) | this.f18345iILLL1;
                    long j4 = this.f18342IiL;
                    if (((j3 | (~j4)) & j) != 0) {
                        this.f18342IiL = (~j) & j4;
                    }
                } else {
                    long j5 = this.f18342IiL;
                    if ((j & j5) != 0) {
                        this.f18345iILLL1 &= ~j;
                    } else if ((this.f18346lLi1LL & j) != 0) {
                        this.f18345iILLL1 &= ~j;
                        this.f18342IiL = j5 | j;
                    } else {
                        this.f18345iILLL1 |= j;
                    }
                }
                this.f32395Ilil = j2 | j;
                this.f18346lLi1LL |= j;
                this.f18347il = (~j) & this.f18347il;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long j6 = 1 << (i % 64);
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        long[][] jArr2 = this.f32394ILL;
                        long[] jArr3 = jArr2[i4];
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                    }
                }
            }
            long[][] jArr5 = this.f32394ILL;
            long[] jArr6 = jArr5[2];
            if ((jArr6[i3] & j6) != 0) {
                long j7 = (~jArr5[3][i3]) | jArr5[4][i3];
                long[] jArr7 = jArr5[5];
                long j8 = jArr7[i3];
                if ((((~j8) | j7) & j6) != 0) {
                    jArr7[i3] = (~j6) & j8;
                }
            } else {
                long[] jArr8 = jArr5[5];
                if ((jArr8[i3] & j6) != 0) {
                    long[] jArr9 = jArr5[4];
                    jArr9[i3] = jArr9[i3] & (~j6);
                } else if ((j6 & jArr5[3][i3]) != 0) {
                    long[] jArr10 = jArr5[4];
                    jArr10[i3] = jArr10[i3] & (~j6);
                    jArr8[i3] = jArr8[i3] | j6;
                } else {
                    long[] jArr11 = jArr5[4];
                    jArr11[i3] = jArr11[i3] | j6;
                }
            }
            jArr6[i3] = jArr6[i3] | j6;
            long[] jArr12 = jArr5[3];
            jArr12[i3] = jArr12[i3] | j6;
            long[] jArr13 = jArr5[7];
            jArr13[i3] = (~j6) & jArr13[i3];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00eb A[PHI: r16 r17 r32
  0x00eb: PHI (r16v3 char) = (r16v0 char), (r16v4 char) binds: [B:18:0x011f, B:15:0x00e9] A[DONT_GENERATE, DONT_INLINE]
  0x00eb: PHI (r17v7 int) = (r17v0 int), (r17v8 int) binds: [B:18:0x011f, B:15:0x00e9] A[DONT_GENERATE, DONT_INLINE]
  0x00eb: PHI (r32v3 boolean) = (r32v0 boolean), (r32v5 boolean) binds: [B:18:0x011f, B:15:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0122 A[PHI: r16 r17 r32
  0x0122: PHI (r16v1 char) = (r16v0 char), (r16v4 char) binds: [B:18:0x011f, B:15:0x00e9] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r17v1 int) = (r17v0 int), (r17v8 int) binds: [B:18:0x011f, B:15:0x00e9] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r32v1 boolean) = (r32v0 boolean), (r32v5 boolean) binds: [B:18:0x011f, B:15:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0160 A[EDGE_INSN: B:56:0x0160->B:40:0x0160 BREAK  A[LOOP:0: B:38:0x015c->B:50:0x02ae], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo iI(org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo r54) {
        /*
            Method dump skipped, instruction units count: 718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo.iI(org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo):org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo");
    }

    @Override // lLL.iIl1il
    public final boolean iIi1(LlLLL llLLL) {
        return m14711i11i(llLLL.f21672Ll);
    }

    @Override // lLL.iIl1il
    public UnconditionalFlowInfo iIilII1() {
        UnconditionalFlowInfo unconditionalFlowInfo = new UnconditionalFlowInfo();
        unconditionalFlowInfo.f31128IL1Iii = this.f31128IL1Iii;
        unconditionalFlowInfo.f18343Ll1 = this.f18343Ll1;
        int i = this.f18343Ll1;
        if (i < 64) {
            long j = this.f32393I1I;
            long j2 = ~((1 << i) - 1);
            unconditionalFlowInfo.f32393I1I = j & j2;
            unconditionalFlowInfo.f18341IL = this.f18341IL & j2;
            unconditionalFlowInfo.f32395Ilil = this.f32395Ilil & j2;
            unconditionalFlowInfo.f18346lLi1LL = this.f18346lLi1LL & j2;
            unconditionalFlowInfo.f18345iILLL1 = this.f18345iILLL1 & j2;
            unconditionalFlowInfo.f18342IiL = this.f18342IiL & j2;
            unconditionalFlowInfo.f18344L11I = this.f18344L11I & j2;
            unconditionalFlowInfo.f18347il = this.f18347il & j2;
        }
        long[][] jArr = this.f32394ILL;
        if (jArr != null) {
            int i2 = i / 64;
            int i3 = i2 - 1;
            int length = jArr[0].length;
            if (i3 < length) {
                unconditionalFlowInfo.f32394ILL = new long[8][];
                if (i2 < length) {
                    int i4 = length - i2;
                    for (int i5 = 0; i5 < 8; i5++) {
                        long[] jArr2 = this.f32394ILL[i5];
                        long[] jArr3 = new long[length];
                        unconditionalFlowInfo.f32394ILL[i5] = jArr3;
                        System.arraycopy(jArr2, i2, jArr3, i2, i4);
                    }
                } else if (i3 >= 0) {
                    unconditionalFlowInfo.m14709LlLiLL(length);
                }
                if (i3 >= 0) {
                    long j3 = ~((1 << (i % 64)) - 1);
                    for (int i6 = 0; i6 < 8; i6++) {
                        unconditionalFlowInfo.f32394ILL[i6][i3] = this.f32394ILL[i6][i3] & j3;
                    }
                }
            }
        }
        return unconditionalFlowInfo;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: iI丨LLL1 */
    public final boolean mo12964iILLL1(IIiI iIiI) {
        int i;
        if ((this.f31128IL1Iii & 4) != 0 && (iIiI.f473ILlLl.f18424ILlLl & 2) == 0) {
            int i2 = iIiI.f21672Ll + this.f18343Ll1;
            if (i2 < 64) {
                long j = this.f32395Ilil & this.f18345iILLL1;
                long j2 = this.f18346lLi1LL;
                return ((1 << i2) & (j & ((~j2) | (this.f18342IiL & j2)))) != 0;
            }
            long[][] jArr = this.f32394ILL;
            if (jArr == null || (i = (i2 / 64) - 1) >= jArr[0].length) {
                return false;
            }
            long j3 = jArr[2][i] & jArr[4][i];
            long j4 = jArr[3][i];
            if ((((~j4) | (jArr[5][i] & j4)) & j3 & (1 << (i2 % 64))) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public UnconditionalFlowInfo m14710iiIIi11() {
        int length;
        int i;
        int i2;
        int i3 = this.f18343Ll1;
        if (i3 < 64) {
            long j = (1 << i3) - 1;
            this.f32393I1I &= j;
            this.f18341IL &= j;
            this.f32395Ilil &= j;
            this.f18346lLi1LL &= j;
            this.f18345iILLL1 &= j;
            this.f18342IiL &= j;
            this.f18344L11I &= j;
            this.f18347il = j & this.f18347il;
        }
        long[][] jArr = this.f32394ILL;
        if (jArr != null && (i3 / 64) - 1 < (length = jArr[0].length)) {
            if (i >= 0) {
                long j2 = (1 << (i3 % 64)) - 1;
                for (int i4 = 0; i4 < 8; i4++) {
                    long[] jArr2 = this.f32394ILL[i4];
                    jArr2[i] = jArr2[i] & j2;
                }
            }
            while (i2 < length) {
                for (int i5 = 0; i5 < 8; i5++) {
                    this.f32394ILL[i5][i2] = 0;
                }
                i2++;
            }
        }
        return this;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: l1IIi1丨 */
    public void mo12966l1IIi1(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            char c = 4;
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            long j = 0;
            if (i < 64) {
                long j2 = 1 << i;
                L1iI1((this.f32395Ilil & j2) == 0, "Adding 'potentially non-null' mark in unexpected state");
                this.f18345iILLL1 = j2 | this.f18345iILLL1;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    int i4 = 0;
                    while (i4 < 8) {
                        long[][] jArr2 = this.f32394ILL;
                        char c2 = c;
                        long[] jArr3 = jArr2[i4];
                        long j3 = j;
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                        i4++;
                        c = c2;
                        j = j3;
                    }
                }
            }
            char c3 = c;
            long j4 = 1 << (i % 64);
            L1iI1((this.f32394ILL[2][i3] & j4) == j, "Adding 'potentially non-null' mark in unexpected state");
            long[] jArr5 = this.f32394ILL[c3];
            jArr5[i3] = j4 | jArr5[i3];
        }
    }

    public UnconditionalFlowInfo l1Lll(UnconditionalFlowInfo unconditionalFlowInfo) {
        if ((unconditionalFlowInfo.f31128IL1Iii & 1) == 0 || this == iIl1il.f31127ILil) {
            if ((this.f31128IL1Iii & 1) != 0) {
                return (UnconditionalFlowInfo) unconditionalFlowInfo.mo12961L11I();
            }
            this.f32393I1I &= unconditionalFlowInfo.f32393I1I;
            long[][] jArr = this.f32394ILL;
            if (jArr != null) {
                long[][] jArr2 = unconditionalFlowInfo.f32394ILL;
                if (jArr2 != null) {
                    int length = jArr[0].length;
                    int length2 = jArr2[0].length;
                    if (length < length2) {
                        for (int i = 0; i < 8; i++) {
                            long[][] jArr3 = this.f32394ILL;
                            long[] jArr4 = jArr3[i];
                            long[] jArr5 = new long[length2];
                            jArr3[i] = jArr5;
                            System.arraycopy(jArr4, 0, jArr5, 0, length);
                        }
                        int i2 = 0;
                        while (i2 < length) {
                            long[] jArr6 = this.f32394ILL[0];
                            jArr6[i2] = jArr6[i2] & unconditionalFlowInfo.f32394ILL[0][i2];
                            i2++;
                        }
                        while (i2 < length2) {
                            this.f32394ILL[0][i2] = unconditionalFlowInfo.f32394ILL[0][i2];
                            i2++;
                        }
                    } else {
                        for (int i3 = 0; i3 < length2; i3++) {
                            long[] jArr7 = this.f32394ILL[0];
                            jArr7[i3] = jArr7[i3] & unconditionalFlowInfo.f32394ILL[0][i3];
                        }
                    }
                } else {
                    int i4 = 0;
                    while (true) {
                        long[] jArr8 = this.f32394ILL[0];
                        if (i4 >= jArr8.length) {
                            break;
                        }
                        jArr8[i4] = 0;
                        i4++;
                    }
                }
            } else {
                long[][] jArr9 = unconditionalFlowInfo.f32394ILL;
                if (jArr9 != null) {
                    int length3 = jArr9[0].length;
                    m14709LlLiLL(length3);
                    System.arraycopy(unconditionalFlowInfo.f32394ILL[0], 0, this.f32394ILL[0], 0, length3);
                }
            }
        }
        return this;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: lI丨II */
    public void mo12968lIII(LlLLL llLLL) {
        if (this != iIl1il.f31127ILil) {
            lL(llLLL.f21672Ll);
        }
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: lI丨lii */
    public final boolean mo12969lIlii(IIiI iIiI) {
        int i = this.f31128IL1Iii;
        if ((i & 3) != 0 || (i & 4) == 0) {
            return false;
        }
        int i2 = iIiI.f21672Ll + this.f18343Ll1;
        if (i2 < 64) {
            return ((1 << i2) & (((this.f32395Ilil & this.f18342IiL) & (~this.f18346lLi1LL)) & (~this.f18345iILLL1))) != 0;
        }
        long[][] jArr = this.f32394ILL;
        if (jArr == null) {
            return false;
        }
        int i3 = (i2 / 64) - 1;
        long[] jArr2 = jArr[2];
        if (i3 >= jArr2.length) {
            return false;
        }
        return ((((~jArr[3][i3]) & (jArr2[i3] & jArr[5][i3])) & (~jArr[4][i3])) & (1 << (i2 % 64))) != 0;
    }

    public final void lL(int i) {
        if (this != iIl1il.f31127ILil) {
            if (i < 64) {
                long j = 1 << i;
                this.f32393I1I |= j;
                this.f18341IL = j | this.f18341IL;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        long[][] jArr2 = this.f32394ILL;
                        long[] jArr3 = jArr2[i4];
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                    }
                }
            }
            long[][] jArr5 = this.f32394ILL;
            long[] jArr6 = jArr5[0];
            long j2 = 1 << (i % 64);
            jArr6[i3] = jArr6[i3] | j2;
            long[] jArr7 = jArr5[1];
            jArr7[i3] = j2 | jArr7[i3];
        }
    }

    @Override // lLL.iIl1il
    public final boolean llliI(IIiI iIiI) {
        int i;
        if ((this.f31128IL1Iii & 4) != 0 && (iIiI.f473ILlLl.f18424ILlLl & 2) == 0) {
            int i2 = iIiI.f21672Ll + this.f18343Ll1;
            if (i2 < 64) {
                return ((1 << i2) & ((this.f32395Ilil & this.f18345iILLL1) & this.f18342IiL)) != 0;
            }
            long[][] jArr = this.f32394ILL;
            if (jArr == null || (i = (i2 / 64) - 1) >= jArr[0].length) {
                return false;
            }
            if (((1 << (i2 % 64)) & jArr[5][i] & jArr[2][i] & jArr[4][i]) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: ll丨L1ii */
    public final boolean mo12970llL1ii(IIiI iIiI) {
        int i = this.f31128IL1Iii;
        if ((i & 3) == 0 && (i & 4) != 0 && (iIiI.f473ILlLl.f18424ILlLl & 2) == 0) {
            int i2 = iIiI.f21672Ll + this.f18343Ll1;
            if (i2 < 64) {
                return ((1 << i2) & ((this.f32395Ilil & this.f18346lLi1LL) & ((~this.f18345iILLL1) | (~this.f18342IiL)))) != 0;
            }
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                return false;
            }
            int i3 = (i2 / 64) - 1;
            long[] jArr2 = jArr[2];
            if (i3 >= jArr2.length) {
                return false;
            }
            if ((((~jArr[4][i3]) | (~jArr[5][i3])) & jArr2[i3] & jArr[3][i3] & (1 << (i2 % 64))) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: l丨Li1LL */
    public final boolean mo12971lLi1LL(IIiI iIiI) {
        int i;
        if ((this.f31128IL1Iii & 4) == 0 || (iIiI.f473ILlLl.f18424ILlLl & 2) != 0) {
            return false;
        }
        int i2 = iIiI.f21672Ll + this.f18343Ll1;
        if (i2 < 64) {
            long j = ~this.f32395Ilil;
            long j2 = this.f18346lLi1LL;
            long j3 = this.f18345iILLL1;
            long j4 = this.f18342IiL;
            return (((j4 & ((~j2) & (~j3))) | (j & ((j2 & j3) | j4))) & (1 << i2)) != 0;
        }
        long[][] jArr = this.f32394ILL;
        if (jArr == null || (i2 / 64) - 1 >= jArr[0].length) {
            return false;
        }
        long j5 = ~jArr[2][i];
        long j6 = jArr[3][i];
        long j7 = jArr[4][i];
        long j8 = jArr[5][i];
        return (((((j6 & j7) | j8) & j5) | (((~j7) & (~j6)) & j8)) & (1 << (i2 % 64))) != 0;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: l丨liiI1 */
    public void mo12972lliiI1(IIiI iIiI) {
        I1IILIIL(iIiI.f21672Ll + this.f18343Ll1);
    }

    @Override // lLL.iIl1il
    public String toString() {
        if (this == iIl1il.f31127ILil) {
            return "FlowInfo.DEAD_END";
        }
        char c = 4;
        String str = "], reachable:";
        if ((this.f31128IL1Iii & 4) == 0) {
            if (this.f32394ILL == null) {
                StringBuilder sb = new StringBuilder("FlowInfo<def: ");
                sb.append(this.f32393I1I);
                sb.append(", pot: ");
                sb.append(this.f18341IL);
                sb.append(", reachable:");
                sb.append((this.f31128IL1Iii & 3) == 0);
                sb.append(", no null info>");
                return sb.toString();
            }
            String str2 = "FlowInfo<def:[" + this.f32393I1I;
            String str3 = "], pot:[" + this.f18341IL;
            long[] jArr = this.f32394ILL[0];
            int length = jArr.length > 3 ? 3 : jArr.length;
            for (int i = 0; i < length; i++) {
                str2 = String.valueOf(str2) + "," + this.f32394ILL[0][i];
                str3 = String.valueOf(str3) + "," + this.f32394ILL[1][i];
            }
            if (length < this.f32394ILL[0].length) {
                str2 = String.valueOf(str2) + ",...";
                str3 = String.valueOf(str3) + ",...";
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2));
            sb2.append(str3);
            sb2.append("], reachable:");
            sb2.append((this.f31128IL1Iii & 3) == 0);
            sb2.append(", no null info>");
            return sb2.toString();
        }
        if (this.f32394ILL == null) {
            StringBuilder sb3 = new StringBuilder("FlowInfo<def: ");
            sb3.append(this.f32393I1I);
            sb3.append(", pot: ");
            sb3.append(this.f18341IL);
            sb3.append(", reachable:");
            sb3.append((this.f31128IL1Iii & 3) == 0);
            sb3.append(", null: ");
            sb3.append(this.f32395Ilil);
            sb3.append(this.f18346lLi1LL);
            sb3.append(this.f18345iILLL1);
            sb3.append(this.f18342IiL);
            sb3.append(", incoming: ");
            sb3.append(this.f18344L11I);
            sb3.append(this.f18347il);
            sb3.append(">");
            return sb3.toString();
        }
        String string = "FlowInfo<def:[" + this.f32393I1I;
        String str4 = "], pot:[" + this.f18341IL;
        String str5 = ", null:[" + this.f32395Ilil + this.f18346lLi1LL + this.f18345iILLL1 + this.f18342IiL;
        long[] jArr2 = this.f32394ILL[0];
        int length2 = jArr2.length > 3 ? 3 : jArr2.length;
        int i2 = 0;
        while (i2 < length2) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(string));
            sb4.append(",");
            char c2 = c;
            sb4.append(this.f32394ILL[0][i2]);
            string = sb4.toString();
            str4 = String.valueOf(str4) + "," + this.f32394ILL[1][i2];
            str5 = String.valueOf(str5) + "," + this.f32394ILL[2][i2] + this.f32394ILL[3][i2] + this.f32394ILL[c2][i2] + this.f32394ILL[5][i2] + ", incoming: " + this.f32394ILL[6][i2] + this.f32394ILL[7];
            i2++;
            c = c2;
            str = str;
        }
        if (length2 < this.f32394ILL[0].length) {
            string = String.valueOf(string) + ",...";
            str4 = String.valueOf(str4) + ",...";
            str5 = String.valueOf(str5) + ",...";
        }
        StringBuilder sb5 = new StringBuilder(String.valueOf(string));
        sb5.append(str4);
        sb5.append(str);
        sb5.append((this.f31128IL1Iii & 3) == 0);
        sb5.append(str5);
        sb5.append("]>");
        return sb5.toString();
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final boolean m14711i11i(int i) {
        int i2;
        if (i < 64) {
            return ((1 << i) & this.f18341IL) != 0;
        }
        long[][] jArr = this.f32394ILL;
        if (jArr != null && (i2 = (i / 64) - 1) < jArr[0].length) {
            return ((1 << (i % 64)) & jArr[1][i2]) != 0;
        }
        return false;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public void mo12974iILLl(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            long j = 0;
            if (i < 64) {
                long j2 = 1 << i;
                L1iI1((this.f32395Ilil & j2) == 0, "Adding 'unknown' mark in unexpected state");
                this.f18342IiL |= j2;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    int i4 = 0;
                    while (i4 < 8) {
                        long[][] jArr2 = this.f32394ILL;
                        long[] jArr3 = jArr2[i4];
                        long j3 = j;
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                        i4++;
                        j = j3;
                    }
                }
            }
            long j4 = j;
            long j5 = 1 << (i % 64);
            L1iI1((this.f32394ILL[2][i3] & j5) == j4, "Adding 'unknown' mark in unexpected state");
            long[] jArr5 = this.f32394ILL[5];
            jArr5[i3] = j5 | jArr5[i3];
        }
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: 丨il */
    public final boolean mo12975il(IIiI iIiI) {
        int i = this.f31128IL1Iii;
        if ((i & 3) == 0 && (i & 4) != 0) {
            int i2 = iIiI.f21672Ll + this.f18343Ll1;
            if (i2 < 64) {
                return ((1 << i2) & (((this.f32395Ilil | this.f18346lLi1LL) | this.f18345iILLL1) | this.f18342IiL)) != 0;
            }
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                return false;
            }
            int i3 = (i2 / 64) - 1;
            long[] jArr2 = jArr[2];
            if (i3 >= jArr2.length) {
                return false;
            }
            if (((1 << (i2 % 64)) & (jArr[5][i3] | jArr2[i3] | jArr[3][i3] | jArr[4][i3])) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: 丨lL */
    public final boolean mo12976lL(IIiI iIiI) {
        if ((this.f31128IL1Iii & 4) != 0 && (iIiI.f473ILlLl.f18424ILlLl & 2) == 0) {
            int i = iIiI.f21672Ll + this.f18343Ll1;
            if (i < 64) {
                return ((1 << i) & (this.f18346lLi1LL & ((~this.f32395Ilil) | (~this.f18345iILLL1)))) != 0;
            }
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                return false;
            }
            int i2 = (i / 64) - 1;
            long[] jArr2 = jArr[2];
            if (i2 >= jArr2.length) {
                return false;
            }
            if ((((~jArr2[i2]) | (~jArr[4][i2])) & jArr[3][i2] & (1 << (i % 64))) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: 丨l丨 */
    public final boolean mo12977l(IIiI iIiI) {
        int i;
        if ((this.f31128IL1Iii & 4) != 0 && (iIiI.f473ILlLl.f18424ILlLl & 2) == 0) {
            int i2 = iIiI.f21672Ll + this.f18343Ll1;
            if (i2 < 64) {
                return ((1 << i2) & ((this.f32395Ilil & this.f18346lLi1LL) & (this.f18345iILLL1 ^ this.f18342IiL))) != 0;
            }
            long[][] jArr = this.f32394ILL;
            if (jArr == null || (i = (i2 / 64) - 1) >= jArr[0].length) {
                return false;
            }
            if (((1 << (i2 % 64)) & (jArr[5][i] ^ jArr[4][i]) & jArr[2][i] & jArr[3][i]) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: 丨丨 */
    public void mo12978(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            if (i < 64) {
                long j = 1 << i;
                this.f32395Ilil |= j;
                this.f18342IiL |= j;
                long j2 = this.f18346lLi1LL;
                long j3 = ~j;
                this.f18346lLi1LL = j2 & j3;
                this.f18345iILLL1 &= j3;
                this.f18344L11I &= j3;
                this.f18347il &= j3;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        long[][] jArr2 = this.f32394ILL;
                        long[] jArr3 = jArr2[i4];
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                    }
                }
            }
            long[][] jArr5 = this.f32394ILL;
            long[] jArr6 = jArr5[2];
            long j4 = 1 << (i % 64);
            jArr6[i3] = jArr6[i3] | j4;
            long[] jArr7 = jArr5[5];
            jArr7[i3] = jArr7[i3] | j4;
            long[] jArr8 = jArr5[3];
            long j5 = jArr8[i3];
            long j6 = ~j4;
            jArr8[i3] = j5 & j6;
            long[] jArr9 = jArr5[4];
            jArr9[i3] = jArr9[i3] & j6;
            long[] jArr10 = jArr5[6];
            jArr10[i3] = jArr10[i3] & j6;
            long[] jArr11 = jArr5[7];
            jArr11[i3] = jArr11[i3] & j6;
        }
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public void mo12979LLlI1(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            if (i < 64) {
                long j = 1 << i;
                this.f32395Ilil |= j;
                this.f18346lLi1LL |= j;
                long j2 = this.f18345iILLL1;
                long j3 = ~j;
                this.f18345iILLL1 = j2 & j3;
                this.f18342IiL &= j3;
                this.f18344L11I &= j3;
                this.f18347il &= j3;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        long[][] jArr2 = this.f32394ILL;
                        long[] jArr3 = jArr2[i4];
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                    }
                }
            }
            long[][] jArr5 = this.f32394ILL;
            long[] jArr6 = jArr5[2];
            long j4 = 1 << (i % 64);
            jArr6[i3] = jArr6[i3] | j4;
            long[] jArr7 = jArr5[3];
            jArr7[i3] = jArr7[i3] | j4;
            long[] jArr8 = jArr5[4];
            long j5 = jArr8[i3];
            long j6 = ~j4;
            jArr8[i3] = j5 & j6;
            long[] jArr9 = jArr5[5];
            jArr9[i3] = jArr9[i3] & j6;
            long[] jArr10 = jArr5[6];
            jArr10[i3] = jArr10[i3] & j6;
            long[] jArr11 = jArr5[7];
            jArr11[i3] = jArr11[i3] & j6;
        }
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public void mo129801(IIiI iIiI) {
        if (this != iIl1il.f31127ILil) {
            this.f31128IL1Iii |= 4;
            int i = iIiI.f21672Ll + this.f18343Ll1;
            if (i < 64) {
                long j = 1 << i;
                long j2 = this.f32395Ilil;
                long j3 = j & j2;
                long j4 = this.f18346lLi1LL;
                long j5 = (~j4) & j3;
                long j6 = this.f18345iILLL1;
                long j7 = (~j6) & j5;
                long j8 = this.f18342IiL;
                if ((j7 & j8) != 0) {
                    this.f18342IiL = j8 & (~j);
                } else if ((j5 & j6) == 0) {
                    this.f18342IiL = j8 | j;
                    if (j3 == 0) {
                        if ((j & j4 & (j6 ^ j8)) != 0) {
                            this.f18346lLi1LL = (~j) & j4;
                        } else if (((j8 | j4 | j6) & j) == 0) {
                            this.f18346lLi1LL = j4 | j;
                        }
                    }
                }
                this.f32395Ilil = j2 | j;
                this.f18345iILLL1 = j6 | j;
                this.f18344L11I = (~j) & this.f18344L11I;
                return;
            }
            int i2 = i / 64;
            int i3 = i2 - 1;
            long[][] jArr = this.f32394ILL;
            if (jArr == null) {
                m14709LlLiLL(i2);
            } else {
                int length = jArr[0].length;
                if (i3 >= length) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        long[][] jArr2 = this.f32394ILL;
                        long[] jArr3 = jArr2[i4];
                        long[] jArr4 = new long[i2];
                        jArr2[i4] = jArr4;
                        System.arraycopy(jArr3, 0, jArr4, 0, length);
                    }
                }
            }
            long j9 = 1 << (i % 64);
            long[][] jArr5 = this.f32394ILL;
            long[] jArr6 = jArr5[2];
            long j10 = jArr6[i3] & j9;
            long[] jArr7 = jArr5[3];
            long j11 = jArr7[i3];
            long j12 = (~j11) & j10;
            long[] jArr8 = jArr5[4];
            long j13 = jArr8[i3];
            long j14 = (~j13) & j12;
            long[] jArr9 = jArr5[5];
            long j15 = jArr9[i3];
            if ((j14 & j15) != 0) {
                jArr9[i3] = j15 & (~j9);
            } else if ((j12 & j13) == 0) {
                jArr9[i3] = j15 | j9;
                if (j10 == 0) {
                    if ((j9 & j11 & (j13 ^ j15)) != 0) {
                        jArr7[i3] = jArr7[i3] & (~j9);
                    } else if (((j11 | j13 | j15) & j9) == 0) {
                        jArr7[i3] = jArr7[i3] | j9;
                    }
                }
            }
            jArr6[i3] = jArr6[i3] | j9;
            jArr8[i3] = jArr8[i3] | j9;
            long[] jArr10 = jArr5[6];
            jArr10[i3] = jArr10[i3] & (~j9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0510 A[LOOP:3: B:69:0x0296->B:122:0x0510, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0526 A[LOOP:2: B:68:0x0294->B:123:0x0526, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0545 A[LOOP:1: B:67:0x0292->B:124:0x0545, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ad A[EDGE_INSN: B:129:0x02ad->B:82:0x02ad BREAK  A[LOOP:4: B:80:0x02aa->B:121:0x04fc], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c0  */
    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: 丨丨丨丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo mo12981(org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo r65) {
        /*
            Method dump skipped, instruction units count: 1397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo.mo12981(org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo):org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo");
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: iI1i丨I */
    public iIl1il mo12963iI1iI() {
        return mo12961L11I();
    }

    @Override // lLL.iIl1il
    public final boolean iIlLiL(IIiI iIiI) {
        if (iIiI.I11L() != iILLL1.f32995IL1Iii) {
            return true;
        }
        return m14711i11i(iIiI.f21672Ll + this.f18343Ll1);
    }

    @Override // lLL.iIl1il
    /* JADX INFO: renamed from: l丨丨i11 */
    public UnconditionalFlowInfo mo12973li11() {
        return (UnconditionalFlowInfo) mo12961L11I();
    }
}
