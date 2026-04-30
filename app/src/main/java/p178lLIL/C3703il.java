package p178lLIL;

/* JADX INFO: renamed from: l丨LIL.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C3703il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31907I1I = 0;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public double[] f31908IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[] f31909ILil;

    public void IL1Iii() {
        int length = this.f31908IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31907I1I = 0;
                return;
            } else {
                this.f31908IL1Iii[length] = 0.0d;
                this.f31909ILil[length] = 0;
            }
        }
    }

    public int ILil(double d, int i) {
        if (d == 0.0d) {
            int i2 = this.f31907I1I;
            for (int i3 = 0; i3 < i2; i3++) {
                if (this.f31908IL1Iii[i3] == 0.0d) {
                    long jDoubleToLongBits = Double.doubleToLongBits(d);
                    long jDoubleToLongBits2 = Double.doubleToLongBits(this.f31908IL1Iii[i3]);
                    if (jDoubleToLongBits == Long.MIN_VALUE && jDoubleToLongBits2 == Long.MIN_VALUE) {
                        return this.f31909ILil[i3];
                    }
                    if (jDoubleToLongBits == 0 && jDoubleToLongBits2 == 0) {
                        return this.f31909ILil[i3];
                    }
                }
            }
        } else {
            int i4 = this.f31907I1I;
            for (int i5 = 0; i5 < i4; i5++) {
                if (this.f31908IL1Iii[i5] == d) {
                    return this.f31909ILil[i5];
                }
            }
        }
        int i6 = this.f31907I1I;
        double[] dArr = this.f31908IL1Iii;
        if (i6 == dArr.length) {
            double[] dArr2 = new double[i6 * 2];
            this.f31908IL1Iii = dArr2;
            System.arraycopy(dArr, 0, dArr2, 0, i6);
            int[] iArr = this.f31909ILil;
            int i7 = this.f31907I1I;
            int[] iArr2 = new int[i7 * 2];
            this.f31909ILil = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, i7);
        }
        double[] dArr3 = this.f31908IL1Iii;
        int i8 = this.f31907I1I;
        dArr3[i8] = d;
        this.f31909ILil[i8] = i;
        this.f31907I1I = i8 + 1;
        return -i;
    }

    public String toString() {
        int i = this.f31907I1I;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        for (int i2 = 0; i2 < i; i2++) {
            double d = this.f31908IL1Iii[i2];
            if (d != 0.0d || (d == 0.0d && this.f31909ILil[i2] != 0)) {
                stringBuffer.append(d);
                stringBuffer.append("->");
                stringBuffer.append(this.f31909ILil[i2]);
            }
            if (i2 < i) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public C3703il(int i) {
        this.f31908IL1Iii = new double[i];
        this.f31909ILil = new int[i];
    }
}
