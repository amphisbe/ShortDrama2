package p178lLIL;

/* JADX INFO: renamed from: l丨LIL.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lLi1LL extends I1I {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f17731iILLL1;

    @Override // p178lLIL.I1I
    /* JADX INFO: renamed from: I丨iL */
    public boolean mo13695IiL() {
        return false;
    }

    @Override // p178lLIL.I1I
    public void I1I() {
        int i = this.f31760ILil;
        if (i != -1) {
            this.f31759IL1Iii.m13775iL(i - this.f17731iILLL1);
            return;
        }
        IL1Iii(this.f31759IL1Iii.f31764I11L);
        IiL iiL = this.f31759IL1Iii;
        iiL.f31764I11L += 4;
        iiL.f17559IL += 4;
    }

    @Override // p178lLIL.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public void mo13696L11I() {
        if ((this.f17530lLi1LL & 2) != 0) {
            this.f31760ILil = this.f31759IL1Iii.l11();
        } else {
            this.f31760ILil = this.f31759IL1Iii.f31764I11L;
        }
        int i = this.f17731iILLL1;
        if (i != -1) {
            int i2 = this.f31760ILil - i;
            int[] iArrM13698lLi1LL = m13698lLi1LL();
            int iIlil = Ilil();
            for (int i3 = 0; i3 < iIlil; i3++) {
                this.f31759IL1Iii.mo13809lL1lLI(iArrM13698lLi1LL[i3], i2);
            }
            this.f31759IL1Iii.Ilil(this);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m13933il() {
        if (this.f17731iILLL1 == -1) {
            this.f17731iILLL1 = this.f31759IL1Iii.f31764I11L;
        }
    }

    public lLi1LL(IiL iiL) {
        super(iiL);
        this.f17731iILLL1 = -1;
    }

    @Override // p178lLIL.I1I
    /* JADX INFO: renamed from: I丨L */
    public void mo13694IL() {
        I1I();
    }
}
