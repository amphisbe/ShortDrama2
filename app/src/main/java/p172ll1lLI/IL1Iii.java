package p172ll1lLI;

import LlIII.llI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31615I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[][] f31616IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31617ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int[][] f17437IL;

    public IL1Iii() {
        this(null, 10);
    }

    public IL1Iii IL1Iii(char c) {
        ILil(new char[]{c}, 0, 1);
        return this;
    }

    public IL1Iii(char[] cArr, int i) {
        i = i <= 0 ? 10 : i;
        this.f31615I1I = i;
        this.f31616IL1Iii = new char[i][];
        this.f17437IL = new int[i][];
        this.f31617ILil = 0;
        if (cArr != null) {
            ILil(cArr, 0, cArr.length);
        }
    }

    public char[] I1I() {
        if (this.f31617ILil == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f31617ILil; i2++) {
            i += this.f17437IL[i2][1];
        }
        if (i <= 0) {
            return null;
        }
        char[] cArr = new char[i];
        int i3 = 0;
        for (int i4 = 0; i4 < this.f31617ILil; i4++) {
            int[] iArr = this.f17437IL[i4];
            int i5 = iArr[1];
            System.arraycopy(this.f31616IL1Iii[i4], iArr[0], cArr, i3, i5);
            i3 += i5;
        }
        return cArr;
    }

    public IL1Iii ILil(char[] cArr, int i, int i2) {
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (i2 < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (cArr != null) {
            int length = cArr.length;
            if (i > length) {
                throw new ArrayIndexOutOfBoundsException();
            }
            if (i2 + i > length) {
                throw new ArrayIndexOutOfBoundsException();
            }
            if (i2 > 0) {
                int i3 = this.f31617ILil;
                int i4 = this.f31615I1I;
                if (i3 == i4) {
                    int i5 = i4 * 2;
                    char[][] cArr2 = this.f31616IL1Iii;
                    char[][] cArr3 = new char[i5][];
                    this.f31616IL1Iii = cArr3;
                    System.arraycopy(cArr2, 0, cArr3, 0, i4);
                    int[][] iArr = this.f17437IL;
                    int[][] iArr2 = new int[i5][];
                    this.f17437IL = iArr2;
                    System.arraycopy(iArr, 0, iArr2, 0, this.f31615I1I);
                    this.f31615I1I *= 2;
                }
                char[][] cArr4 = this.f31616IL1Iii;
                int i6 = this.f31617ILil;
                cArr4[i6] = cArr;
                this.f17437IL[i6] = new int[]{i, i2};
                this.f31617ILil = i6 + 1;
                return this;
            }
        }
        return this;
    }

    public String toString() {
        char[] cArrI1I = I1I();
        if (cArrI1I != null) {
            return new String(cArrI1I);
        }
        return llI.f2057;
    }
}
