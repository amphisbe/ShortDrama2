package p178lLIL;

/* JADX INFO: renamed from: l丨LIL.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31780I1I = 0;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public float[] f31781IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[] f31782ILil;

    public int ILil(float f, int i) {
        if (f == 0.0f) {
            int i2 = this.f31780I1I;
            for (int i3 = 0; i3 < i2; i3++) {
                if (this.f31781IL1Iii[i3] == 0.0f) {
                    int iFloatToIntBits = Float.floatToIntBits(f);
                    int iFloatToIntBits2 = Float.floatToIntBits(this.f31781IL1Iii[i3]);
                    if (iFloatToIntBits == Integer.MIN_VALUE && iFloatToIntBits2 == Integer.MIN_VALUE) {
                        return this.f31782ILil[i3];
                    }
                    if (iFloatToIntBits == 0 && iFloatToIntBits2 == 0) {
                        return this.f31782ILil[i3];
                    }
                }
            }
        } else {
            int i4 = this.f31780I1I;
            for (int i5 = 0; i5 < i4; i5++) {
                if (this.f31781IL1Iii[i5] == f) {
                    return this.f31782ILil[i5];
                }
            }
        }
        int i6 = this.f31780I1I;
        float[] fArr = this.f31781IL1Iii;
        if (i6 == fArr.length) {
            float[] fArr2 = new float[i6 * 2];
            this.f31781IL1Iii = fArr2;
            System.arraycopy(fArr, 0, fArr2, 0, i6);
            int[] iArr = this.f31782ILil;
            int i7 = this.f31780I1I;
            int[] iArr2 = new int[i7 * 2];
            this.f31782ILil = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, i7);
        }
        float[] fArr3 = this.f31781IL1Iii;
        int i8 = this.f31780I1I;
        fArr3[i8] = f;
        this.f31782ILil[i8] = i;
        this.f31780I1I = i8 + 1;
        return -i;
    }

    public void IL1Iii() {
        int length = this.f31781IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31780I1I = 0;
                return;
            } else {
                this.f31781IL1Iii[length] = 0.0f;
                this.f31782ILil[length] = 0;
            }
        }
    }

    public String toString() {
        int i = this.f31780I1I;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        for (int i2 = 0; i2 < i; i2++) {
            float f = this.f31781IL1Iii[i2];
            if (f != 0.0f || (f == 0.0f && this.f31782ILil[i2] != 0)) {
                stringBuffer.append(f);
                stringBuffer.append("->");
                stringBuffer.append(this.f31782ILil[i2]);
            }
            if (i2 < i) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public Ll1(int i) {
        this.f31781IL1Iii = new float[i];
        this.f31782ILil = new int[i];
    }
}
