package p259llii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LL1IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int[] f33834I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int[] f33836ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[][] f33837ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean[] f20121IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int[] f20122IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int[] f20123Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean[] f20124L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int[] f20125iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean[] f20126lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int[][] f20127lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f33835IL1Iii = -1;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f33838Ilil = -1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f20128il = -1;

    public LL1IL IL1Iii() {
        int i = -1;
        if (this.f33837ILil != null) {
            int i2 = -1;
            for (int i3 = 0; i3 <= this.f33835IL1Iii; i3++) {
                boolean[] zArr = this.f20121IL;
                boolean z = zArr[i3];
                if (z) {
                    i2++;
                    int[][] iArr = this.f33837ILil;
                    iArr[i2] = iArr[i3];
                    int[] iArr2 = this.f33834I1I;
                    iArr2[i2] = iArr2[i3];
                    zArr[i2] = z;
                }
            }
            this.f33835IL1Iii = i2;
        }
        if (this.f20127lLi1LL != null) {
            int i4 = -1;
            for (int i5 = 0; i5 <= this.f33838Ilil; i5++) {
                boolean[] zArr2 = this.f20124L11I;
                boolean z2 = zArr2[i5];
                if (z2) {
                    i4++;
                    int[][] iArr3 = this.f20127lLi1LL;
                    iArr3[i4] = iArr3[i5];
                    int[] iArr4 = this.f20125iILLL1;
                    iArr4[i4] = iArr4[i5];
                    int[] iArr5 = this.f20122IiL;
                    iArr5[i4] = iArr5[i5];
                    zArr2[i4] = z2;
                }
            }
            this.f33838Ilil = i4;
        }
        if (this.f33836ILL == null) {
            return this;
        }
        for (int i6 = 0; i6 <= this.f20128il; i6++) {
            boolean[] zArr3 = this.f20126lIiI;
            boolean z3 = zArr3[i6];
            if (z3) {
                i++;
                int[] iArr6 = this.f33836ILL;
                iArr6[i] = iArr6[i6];
                int[] iArr7 = this.f20123Ll1;
                iArr7[i] = iArr7[i6];
                zArr3[i] = z3;
            }
        }
        this.f20128il = i;
        return this;
    }
}
