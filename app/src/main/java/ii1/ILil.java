package II1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f21195IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int[] f21196ILil;

    public int I1I(int i) {
        return this.f21196ILil[(r0.length - 1) - i];
    }

    public ILil IL1Iii(ILil iLil) {
        if (!this.f21195IL1Iii.equals(iLil.f21195IL1Iii)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m219lLi1LL()) {
            return iLil;
        }
        if (iLil.m219lLi1LL()) {
            return this;
        }
        int[] iArr = this.f21196ILil;
        int[] iArr2 = iLil.f21196ILil;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = IL1Iii.IL1Iii(iArr2[i - length], iArr[i]);
        }
        return new ILil(this.f21195IL1Iii, iArr3);
    }

    public ILil[] ILil(ILil iLil) {
        if (!this.f21195IL1Iii.equals(iLil.f21195IL1Iii)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (iLil.m219lLi1LL()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        ILil Ilil2 = this.f21195IL1Iii.Ilil();
        int iM215lLi1LL = this.f21195IL1Iii.m215lLi1LL(iLil.I1I(iLil.Ilil()));
        ILil iLilIL1Iii = this;
        while (iLilIL1Iii.Ilil() >= iLil.Ilil() && !iLilIL1Iii.m219lLi1LL()) {
            int iIlil = iLilIL1Iii.Ilil() - iLil.Ilil();
            int iM213IiL = this.f21195IL1Iii.m213IiL(iLilIL1Iii.I1I(iLilIL1Iii.Ilil()), iM215lLi1LL);
            ILil iLilM217IiL = iLil.m217IiL(iIlil, iM213IiL);
            Ilil2 = Ilil2.IL1Iii(this.f21195IL1Iii.ILil(iIlil, iM213IiL));
            iLilIL1Iii = iLilIL1Iii.IL1Iii(iLilM217IiL);
        }
        return new ILil[]{Ilil2, iLilIL1Iii};
    }

    public int Ilil() {
        return this.f21196ILil.length - 1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int[] m216IL() {
        return this.f21196ILil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ILil m217IiL(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f21195IL1Iii.Ilil();
        }
        int length = this.f21196ILil.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.f21195IL1Iii.m213IiL(this.f21196ILil[i3], i2);
        }
        return new ILil(this.f21195IL1Iii, iArr);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILil m218iILLL1(ILil iLil) {
        if (!this.f21195IL1Iii.equals(iLil.f21195IL1Iii)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m219lLi1LL() || iLil.m219lLi1LL()) {
            return this.f21195IL1Iii.Ilil();
        }
        int[] iArr = this.f21196ILil;
        int length = iArr.length;
        int[] iArr2 = iLil.f21196ILil;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = IL1Iii.IL1Iii(iArr3[i4], this.f21195IL1Iii.m213IiL(i2, iArr2[i3]));
            }
        }
        return new ILil(this.f21195IL1Iii, iArr3);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m219lLi1LL() {
        return this.f21196ILil[0] == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(Ilil() * 8);
        for (int iIlil = Ilil(); iIlil >= 0; iIlil--) {
            int iI1I = I1I(iIlil);
            if (iI1I != 0) {
                if (iI1I < 0) {
                    sb.append(" - ");
                    iI1I = -iI1I;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iIlil == 0 || iI1I != 1) {
                    int iM214iILLL1 = this.f21195IL1Iii.m214iILLL1(iI1I);
                    if (iM214iILLL1 == 0) {
                        sb.append('1');
                    } else if (iM214iILLL1 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iM214iILLL1);
                    }
                }
                if (iIlil != 0) {
                    if (iIlil == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iIlil);
                    }
                }
            }
        }
        return sb.toString();
    }

    public ILil(IL1Iii iL1Iii, int[] iArr) {
        if (iArr.length != 0) {
            this.f21195IL1Iii = iL1Iii;
            int length = iArr.length;
            int i = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i < length && iArr[i] == 0) {
                    i++;
                }
                if (i == length) {
                    this.f21196ILil = new int[]{0};
                    return;
                }
                int[] iArr2 = new int[length - i];
                this.f21196ILil = iArr2;
                System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
                return;
            }
            this.f21196ILil = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }
}
