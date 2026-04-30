package p178lLIL;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I extends AbstractC3702ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int[] f31738I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public I1I f31739Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17529IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f17530lLi1LL;

    public I1I() {
        this.f31738I1I = new int[10];
        this.f17529IL = 0;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo13695IiL() {
        return true;
    }

    public void I1I() {
        this.f17530lLi1LL |= 2;
        I1I i1i = this.f31739Ilil;
        if (i1i != null) {
            i1i.I1I();
            return;
        }
        if (this.f31760ILil != -1) {
            this.f31759IL1Iii.l1i(this);
            return;
        }
        IL1Iii(this.f31759IL1Iii.f31764I11L);
        IiL iiL = this.f31759IL1Iii;
        iiL.f31764I11L += 2;
        iiL.f17559IL += 2;
    }

    public void IL1Iii(int i) {
        I1I i1i = this.f31739Ilil;
        if (i1i != null) {
            i1i.IL1Iii(i);
            return;
        }
        int i2 = this.f17529IL;
        if (i2 < 1) {
            int[] iArr = this.f31738I1I;
            int length = iArr.length;
            if (i2 >= length) {
                int[] iArr2 = new int[length * 2];
                this.f31738I1I = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, length);
            }
            int[] iArr3 = this.f31738I1I;
            int i3 = this.f17529IL;
            this.f17529IL = i3 + 1;
            iArr3[i3] = i;
            return;
        }
        int[] iArr4 = this.f31738I1I;
        int i4 = iArr4[i2 - 1];
        if (i4 < i) {
            int length2 = iArr4.length;
            if (i2 >= length2) {
                int[] iArr5 = new int[length2 * 2];
                this.f31738I1I = iArr5;
                System.arraycopy(iArr4, 0, iArr5, 0, length2);
            }
            int[] iArr6 = this.f31738I1I;
            int i5 = this.f17529IL;
            this.f17529IL = i5 + 1;
            iArr6[i5] = i;
            return;
        }
        if (i4 > i) {
            for (int i6 = 0; i6 < i2; i6++) {
                if (iArr4[i6] == i) {
                    return;
                }
            }
            int length3 = iArr4.length;
            if (i2 >= length3) {
                int[] iArr7 = new int[length3 * 2];
                this.f31738I1I = iArr7;
                System.arraycopy(iArr4, 0, iArr7, 0, length3);
            }
            int[] iArr8 = this.f31738I1I;
            int i7 = this.f17529IL;
            int i8 = i7 + 1;
            this.f17529IL = i8;
            iArr8[i7] = i;
            Arrays.sort(iArr8, 0, i8);
        }
    }

    public void ILil(I1I i1i) {
        int i;
        i1i.f31739Ilil = this;
        int i2 = i1i.f17529IL;
        if (i2 == 0) {
            return;
        }
        int i3 = this.f17529IL;
        int[] iArr = new int[i3 + i2];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = this.f31738I1I[i6];
            while (true) {
                if (i5 >= i2) {
                    i = i4 + 1;
                    iArr[i4] = i7;
                    break;
                }
                int i8 = i1i.f31738I1I[i5];
                if (i7 < i8) {
                    i = i4 + 1;
                    iArr[i4] = i7;
                    break;
                } else if (i7 == i8) {
                    i = i4 + 1;
                    iArr[i4] = i7;
                    i5++;
                    break;
                } else {
                    iArr[i4] = i8;
                    i5++;
                    i4++;
                }
            }
            i4 = i;
        }
        while (i5 < i2) {
            iArr[i4] = i1i.f31738I1I[i5];
            i5++;
            i4++;
        }
        this.f31738I1I = iArr;
        this.f17529IL = i4;
    }

    public int Ilil() {
        I1I i1i = this.f31739Ilil;
        if (i1i != null) {
            i1i.Ilil();
        }
        return this.f17529IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo13694IL() {
        this.f17530lLi1LL |= 2;
        I1I i1i = this.f31739Ilil;
        if (i1i != null) {
            i1i.mo13694IL();
            return;
        }
        if (this.f31760ILil != -1) {
            this.f31759IL1Iii.mo13776iL1(this);
            return;
        }
        IL1Iii(this.f31759IL1Iii.f31764I11L);
        this.f17530lLi1LL |= 1;
        IiL iiL = this.f31759IL1Iii;
        iiL.f31764I11L += 4;
        iiL.f17559IL += 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo13696L11I() {
        /*
            r11 = this;
            int r0 = r11.f31760ILil
            r1 = -1
            if (r0 != r1) goto Lad
            l丨LIL.I丨iL r0 = r11.f31759IL1Iii
            int r2 = r0.f31764I11L
            r11.f31760ILil = r2
            r0.Ilil(r11)
            int r0 = r11.f31760ILil
            int r2 = r11.f17529IL
            r3 = 0
            if (r2 == 0) goto L94
            int[] r4 = r11.f31738I1I
            int r5 = r2 + (-1)
            r4 = r4[r5]
            int r4 = r4 + 2
            r5 = 1
            if (r4 != r0) goto L30
            l丨LIL.I丨iL r4 = r11.f31759IL1Iii
            byte[] r6 = r4.f31769ILil
            int r4 = r4.f17559IL
            int r4 = r4 + (-3)
            r4 = r6[r4]
            r6 = -89
            if (r4 != r6) goto L30
            r4 = r5
            goto L31
        L30:
            r4 = r3
        L31:
            if (r4 == 0) goto L95
            l丨LIL.I丨iL r6 = r11.f31759IL1Iii
            int r7 = r6.f17562Ll1
            if (r7 != r0) goto L3b
            r6.f17562Ll1 = r1
        L3b:
            int r1 = r0 + (-3)
            r11.f31760ILil = r1
            r6.f31764I11L = r1
            int r7 = r6.f17559IL
            int r7 = r7 + (-3)
            r6.f17559IL = r7
            int r2 = r2 - r5
            r11.f17529IL = r2
            int r2 = r6.f31768ILL
            if (r2 != r0) goto L50
            r6.f31768ILL = r1
        L50:
            int r1 = r6.f17563L11I
            r1 = r1 & 28
            if (r1 == 0) goto L88
            Il1iLLi.IIi丨丨I[] r1 = r6.f31773LlLI1
            int r2 = r1.length
            r6 = r3
        L5a:
            if (r6 < r2) goto L5d
            goto L88
        L5d:
            r7 = r1[r6]
            if (r7 == 0) goto L85
            int r8 = r7.f364IlL
            if (r8 <= 0) goto L85
            int[] r7 = r7.f21559iii
            int r9 = r8 + (-1)
            int r9 = r9 << r5
            int r9 = r9 + r5
            r9 = r7[r9]
            if (r9 != r0) goto L77
            int r9 = r8 + (-1)
            int r9 = r9 << r5
            int r9 = r9 + r5
            int r10 = r11.f31760ILil
            r7[r9] = r10
        L77:
            int r9 = r8 + (-1)
            int r9 = r9 << r5
            r9 = r7[r9]
            if (r9 != r0) goto L85
            int r8 = r8 + (-1)
            int r8 = r8 << r5
            int r9 = r11.f31760ILil
            r7[r8] = r9
        L85:
            int r6 = r6 + 1
            goto L5a
        L88:
            l丨LIL.I丨iL r1 = r11.f31759IL1Iii
            int r2 = r1.f17563L11I
            r2 = r2 & 2
            if (r2 == 0) goto L95
            r1.m13747LLil1iI()
            goto L95
        L94:
            r4 = r3
        L95:
            int r1 = r11.f17529IL
            if (r3 < r1) goto La1
            if (r4 == 0) goto Lad
            l丨LIL.I丨iL r1 = r11.f31759IL1Iii
            r1.IiIllLI(r0, r11)
            return
        La1:
            l丨LIL.I丨iL r1 = r11.f31759IL1Iii
            int[] r2 = r11.f31738I1I
            r2 = r2[r3]
            r1.mo13778iLi(r11, r2)
            int r3 = r3 + 1
            goto L95
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p178lLIL.I1I.mo13696L11I():void");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13697iILLL1(IiL iiL) {
        this.f31759IL1Iii = iiL;
        this.f31760ILil = -1;
        this.f17529IL = 0;
        this.f31739Ilil = null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int[] m13698lLi1LL() {
        I1I i1i = this.f31739Ilil;
        if (i1i != null) {
            i1i.m13698lLi1LL();
        }
        return this.f31738I1I;
    }

    public String toString() {
        int i;
        String name = getClass().getName();
        StringBuffer stringBuffer = new StringBuffer(name.substring(name.lastIndexOf(46) + 1));
        stringBuffer.append('@');
        stringBuffer.append(Integer.toHexString(hashCode()));
        stringBuffer.append("(position=");
        stringBuffer.append(this.f31760ILil);
        if (this.f31739Ilil != null) {
            stringBuffer.append("delegate=");
            stringBuffer.append(this.f31739Ilil);
        }
        stringBuffer.append(", forwards = [");
        int i2 = 0;
        while (true) {
            i = this.f17529IL;
            if (i2 >= i - 1) {
                break;
            }
            stringBuffer.append(String.valueOf(this.f31738I1I[i2]) + ", ");
            i2++;
        }
        if (i >= 1) {
            stringBuffer.append(this.f31738I1I[i - 1]);
        }
        stringBuffer.append("] )");
        return stringBuffer.toString();
    }

    public I1I(IiL iiL) {
        super(iiL);
        this.f31738I1I = new int[10];
        this.f17529IL = 0;
    }
}
