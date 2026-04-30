package ll1i;

import java.util.Arrays;

/* JADX INFO: renamed from: ll1i.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f31473I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final CharSequence f31474IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f31475ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final byte[] f17329IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m13437IiL() {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 4;
        while (true) {
            if (i5 == this.f31475ILil && i3 == 0) {
                IL1Iii(i4);
                i4++;
            }
            if (i5 == this.f31475ILil - 2 && i3 == 0 && this.f31473I1I % 4 != 0) {
                ILil(i4);
                i4++;
            }
            if (i5 == this.f31475ILil - 2 && i3 == 0 && this.f31473I1I % 8 == 4) {
                I1I(i4);
                i4++;
            }
            if (i5 == this.f31475ILil + 4 && i3 == 2 && this.f31473I1I % 8 == 0) {
                m13436IL(i4);
                i4++;
            }
            while (true) {
                if (i5 < this.f31475ILil && i3 >= 0 && !m13440lLi1LL(i3, i5)) {
                    m13441il(i5, i3, i4);
                    i4++;
                }
                int i6 = i5 - 2;
                int i7 = i3 + 2;
                if (i6 < 0 || i7 >= this.f31473I1I) {
                    break;
                }
                i5 = i6;
                i3 = i7;
            }
            int i8 = i5 - 1;
            int i9 = i3 + 5;
            while (true) {
                if (i8 >= 0 && i9 < this.f31473I1I && !m13440lLi1LL(i9, i8)) {
                    m13441il(i8, i9, i4);
                    i4++;
                }
                int i10 = i8 + 2;
                int i11 = i9 - 2;
                i = this.f31475ILil;
                if (i10 >= i || i11 < 0) {
                    break;
                }
                i8 = i10;
                i9 = i11;
            }
            i5 = i8 + 5;
            i3 = i9 - 1;
            if (i5 >= i && i3 >= (i2 = this.f31473I1I)) {
                break;
            }
        }
        if (m13440lLi1LL(i2 - 1, i - 1)) {
            return;
        }
        m13438L11I(this.f31473I1I - 1, this.f31475ILil - 1, true);
        m13438L11I(this.f31473I1I - 2, this.f31475ILil - 2, true);
    }

    public final void I1I(int i) {
        m13439iILLL1(this.f31475ILil - 3, 0, i, 1);
        m13439iILLL1(this.f31475ILil - 2, 0, i, 2);
        m13439iILLL1(this.f31475ILil - 1, 0, i, 3);
        m13439iILLL1(0, this.f31473I1I - 2, i, 4);
        m13439iILLL1(0, this.f31473I1I - 1, i, 5);
        m13439iILLL1(1, this.f31473I1I - 1, i, 6);
        m13439iILLL1(2, this.f31473I1I - 1, i, 7);
        m13439iILLL1(3, this.f31473I1I - 1, i, 8);
    }

    public final void IL1Iii(int i) {
        m13439iILLL1(this.f31475ILil - 1, 0, i, 1);
        m13439iILLL1(this.f31475ILil - 1, 1, i, 2);
        m13439iILLL1(this.f31475ILil - 1, 2, i, 3);
        m13439iILLL1(0, this.f31473I1I - 2, i, 4);
        m13439iILLL1(0, this.f31473I1I - 1, i, 5);
        m13439iILLL1(1, this.f31473I1I - 1, i, 6);
        m13439iILLL1(2, this.f31473I1I - 1, i, 7);
        m13439iILLL1(3, this.f31473I1I - 1, i, 8);
    }

    public final void ILil(int i) {
        m13439iILLL1(this.f31475ILil - 3, 0, i, 1);
        m13439iILLL1(this.f31475ILil - 2, 0, i, 2);
        m13439iILLL1(this.f31475ILil - 1, 0, i, 3);
        m13439iILLL1(0, this.f31473I1I - 4, i, 4);
        m13439iILLL1(0, this.f31473I1I - 3, i, 5);
        m13439iILLL1(0, this.f31473I1I - 2, i, 6);
        m13439iILLL1(0, this.f31473I1I - 1, i, 7);
        m13439iILLL1(1, this.f31473I1I - 1, i, 8);
    }

    public final boolean Ilil(int i, int i2) {
        return this.f17329IL[(i2 * this.f31473I1I) + i] == 1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m13436IL(int i) {
        m13439iILLL1(this.f31475ILil - 1, 0, i, 1);
        m13439iILLL1(this.f31475ILil - 1, this.f31473I1I - 1, i, 2);
        m13439iILLL1(0, this.f31473I1I - 3, i, 3);
        m13439iILLL1(0, this.f31473I1I - 2, i, 4);
        m13439iILLL1(0, this.f31473I1I - 1, i, 5);
        m13439iILLL1(1, this.f31473I1I - 3, i, 6);
        m13439iILLL1(1, this.f31473I1I - 2, i, 7);
        m13439iILLL1(1, this.f31473I1I - 1, i, 8);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m13438L11I(int i, int i2, boolean z) {
        this.f17329IL[(i2 * this.f31473I1I) + i] = z ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m13439iILLL1(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.f31475ILil;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.f31473I1I;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        m13438L11I(i2, i, (this.f31474IL1Iii.charAt(i3) & (1 << (8 - i4))) != 0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m13440lLi1LL(int i, int i2) {
        return this.f17329IL[(i2 * this.f31473I1I) + i] >= 0;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m13441il(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        m13439iILLL1(i4, i5, i3, 1);
        int i6 = i2 - 1;
        m13439iILLL1(i4, i6, i3, 2);
        int i7 = i - 1;
        m13439iILLL1(i7, i5, i3, 3);
        m13439iILLL1(i7, i6, i3, 4);
        m13439iILLL1(i7, i2, i3, 5);
        m13439iILLL1(i, i5, i3, 6);
        m13439iILLL1(i, i6, i3, 7);
        m13439iILLL1(i, i2, i3, 8);
    }

    public lLi1LL(CharSequence charSequence, int i, int i2) {
        this.f31474IL1Iii = charSequence;
        this.f31473I1I = i;
        this.f31475ILil = i2;
        byte[] bArr = new byte[i * i2];
        this.f17329IL = bArr;
        Arrays.fill(bArr, (byte) -1);
    }
}
