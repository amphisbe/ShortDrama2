package iI11;

import org.greenrobot.eclipse.jface.text.BadPositionCategoryException;

/* JADX INFO: renamed from: iI11.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lLi1LL implements Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public iIlLiL f29906I1I = new iIlLiL(0, 0);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f29907IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public iIlLiL f29908ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f29909Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f15170IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILL f15171iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f15172lLi1LL;

    @Override // iI11.Lil
    public void IL1Iii(IiL iiL) {
        try {
            this.f15170IL = iiL.I1I();
            this.f29909Ilil = iiL.ILil();
            this.f15172lLi1LL = iiL.m10052IL() == null ? 0 : iiL.m10052IL().length();
            ILL illIL1Iii = iiL.IL1Iii();
            this.f15171iILLL1 = illIL1Iii;
            for (iIlLiL iillil : illIL1Iii.mo10041il(this.f29907IL1Iii)) {
                this.f29908ILil = iillil;
                iIlLiL iillil2 = this.f29906I1I;
                iillil2.f29901IL1Iii = iillil.f29901IL1Iii;
                iillil2.f29902ILil = iillil.f29902ILil;
                if (Ilil()) {
                    m10054IL();
                }
            }
        } catch (BadPositionCategoryException unused) {
        } finally {
            this.f15171iILLL1 = null;
        }
    }

    public void I1I() {
        int i = this.f29908ILil.f29901IL1Iii;
        int iMax = Math.max(i, (r0.f29902ILil + i) - 1);
        int i2 = this.f15170IL;
        int iMax2 = Math.max(i2, (this.f29909Ilil + i2) - 1);
        if (iMax < i2) {
            return;
        }
        if (i <= i2) {
            if (iMax2 <= iMax) {
                this.f29908ILil.f29902ILil -= this.f29909Ilil;
            } else {
                this.f29908ILil.f29902ILil -= (iMax - i2) + 1;
            }
        } else if (i2 < i) {
            if (iMax2 < i) {
                this.f29908ILil.f29901IL1Iii -= this.f29909Ilil;
            } else {
                iIlLiL iillil = this.f29908ILil;
                iillil.f29901IL1Iii -= i - i2;
                iillil.f29902ILil -= (iMax2 - i) + 1;
            }
        }
        iIlLiL iillil2 = this.f29908ILil;
        if (iillil2.f29901IL1Iii < 0) {
            iillil2.f29901IL1Iii = 0;
        }
        if (iillil2.f29902ILil < 0) {
            iillil2.f29902ILil = 0;
        }
    }

    public void ILil() {
        int i = this.f29908ILil.f29901IL1Iii;
        int iMax = Math.max(i, (r0.f29902ILil + i) - 1);
        int i2 = this.f15170IL;
        if (iMax < i2) {
            return;
        }
        if (i < i2) {
            this.f29908ILil.f29902ILil += this.f15172lLi1LL;
        } else {
            this.f29908ILil.f29901IL1Iii += this.f15172lLi1LL;
        }
    }

    public boolean Ilil() {
        int i = this.f15170IL;
        iIlLiL iillil = this.f29908ILil;
        int i2 = iillil.f29901IL1Iii;
        if (i >= i2 || i2 + iillil.f29902ILil >= i + this.f29909Ilil) {
            return true;
        }
        iillil.IL1Iii();
        try {
            this.f15171iILLL1.mo10028Ll1(this.f29907IL1Iii, this.f29908ILil);
            return false;
        } catch (BadPositionCategoryException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m10054IL() {
        iIlLiL iillil;
        int i;
        int i2;
        int i3 = this.f29909Ilil;
        if (i3 > 0 && (i = (iillil = this.f29908ILil).f29901IL1Iii) <= (i2 = this.f15170IL)) {
            int i4 = i2 + i3;
            int i5 = iillil.f29902ILil;
            if (i4 <= i + i5) {
                iillil.f29902ILil = i5 + (this.f15172lLi1LL - i3);
                return;
            }
        }
        if (i3 > 0) {
            I1I();
        }
        if (this.f15172lLi1LL > 0) {
            ILil();
        }
    }

    public lLi1LL(String str) {
        this.f29907IL1Iii = str;
    }
}
