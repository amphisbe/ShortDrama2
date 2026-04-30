package IL1lIiiI;

import org.greenrobot.eclipse.jdt.internal.core.nd.db.IndexException;

/* JADX INFO: renamed from: IL1lIiiI.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class l implements lIlii {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int f240IL = C1163ILl.f2111 - 4;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f21338I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final C1163ILl f21339IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f21340ILil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m325IiL(char[] cArr, char[] cArr2) {
        int iMin = Math.min(cArr.length, cArr2.length);
        int i = 0;
        for (int i2 = 0; i2 < iMin; i2++) {
            char c = cArr[i2];
            char c2 = cArr2[i2];
            if (c != c2) {
                int iM327iILLL1 = m327iILLL1(c, c2, false);
                if (iM327iILLL1 != 0) {
                    return iM327iILLL1;
                }
                if (i == 0) {
                    i = c < c2 ? -1 : 1;
                }
            }
        }
        int length = cArr.length - cArr2.length;
        return length != 0 ? length : i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m326L11I(char[] cArr, char[] cArr2, boolean z) {
        int iMin = Math.min(cArr.length, cArr2.length);
        for (int i = 0; i < iMin; i++) {
            int iM327iILLL1 = m327iILLL1(cArr[i], cArr2[i], z);
            if (iM327iILLL1 != 0) {
                return iM327iILLL1;
            }
        }
        return cArr.length < cArr2.length ? -1 : 0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m327iILLL1(char c, char c2, boolean z) {
        if (z) {
            if (c < c2) {
                return -1;
            }
            return c > c2 ? 1 : 0;
        }
        if (c == c2) {
            return 0;
        }
        if (c >= 'a' && c <= 'z') {
            c = (char) (c - ' ');
        }
        if (c2 >= 'a' && c2 <= 'z') {
            c2 = (char) (c2 - ' ');
        }
        if (c < c2) {
            return -1;
        }
        return c > c2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m328lLi1LL(char[] cArr, char[] cArr2, boolean z) {
        int iMin = Math.min(cArr.length, cArr2.length);
        for (int i = 0; i < iMin; i++) {
            int iM327iILLL1 = m327iILLL1(cArr[i], cArr2[i], z);
            if (iM327iILLL1 != 0) {
                return iM327iILLL1;
            }
        }
        return cArr.length - cArr2.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        try {
        } catch (IndexException e) {
            I11L.I1I(e);
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            C1163ILl c1163ILl = this.f21339IL1Iii;
            if (c1163ILl == lVar.f21339IL1Iii && this.f21340ILil == lVar.f21340ILil) {
                return true;
            }
            if (c1163ILl.Lil(this.f21340ILil).m288iILLL1(this.f21340ILil) != lVar.f21339IL1Iii.Lil(lVar.f21340ILil).m288iILLL1(lVar.f21340ILil)) {
                return false;
            }
            return p220L1LLL.IL1Iii.I1I(mo316IL(), lVar.mo316IL());
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            if (length() != cArr.length) {
                return false;
            }
            return p220L1LLL.IL1Iii.I1I(mo316IL(), cArr);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (length() != str.length()) {
                return false;
            }
            return p220L1LLL.IL1Iii.I1I(mo316IL(), str.toCharArray());
        }
        return false;
    }

    @Override // IL1lIiiI.lIlii
    /* JADX INFO: renamed from: I丨L */
    public char[] mo316IL() {
        ILil iLilLil = this.f21339IL1Iii.Lil(this.f21340ILil);
        int iM288iILLL1 = iLilLil.m288iILLL1(this.f21340ILil);
        int iAbs = Math.abs(iM288iILLL1);
        char[] cArr = new char[iAbs];
        if (iM288iILLL1 < 0) {
            iLilLil.m290lLi1LL(this.f21340ILil + 4, cArr, 0, iAbs);
            return cArr;
        }
        iLilLil.Ilil(this.f21340ILil + 4, cArr, 0, iAbs);
        return cArr;
    }

    @Override // IL1lIiiI.lIlii
    public String getString() {
        return new String(mo316IL());
    }

    public int hashCode() {
        int i = this.f21338I1I;
        if (i != 0) {
            return i;
        }
        for (char c : mo316IL()) {
            i = (i * 31) + c;
        }
        this.f21338I1I = i;
        return i;
    }

    @Override // IL1lIiiI.lIlii
    public int length() {
        return Math.abs(this.f21339IL1Iii.LlLI1(this.f21340ILil));
    }

    public l(C1163ILl c1163ILl, long j) {
        this.f21339IL1Iii = c1163ILl;
        this.f21340ILil = j;
    }

    @Override // IL1lIiiI.lIlii
    public int I1I(char[] cArr, boolean z) {
        return m328lLi1LL(mo316IL(), cArr, z);
    }

    @Override // IL1lIiiI.lIlii
    public int IL1Iii(lIlii lilii, boolean z) {
        return m328lLi1LL(mo316IL(), lilii.mo316IL(), z);
    }

    @Override // IL1lIiiI.lIlii
    public int ILil(char[] cArr) {
        return m325IiL(mo316IL(), cArr);
    }

    @Override // IL1lIiiI.lIlii
    public int Ilil(char[] cArr, boolean z) {
        return m326L11I(mo316IL(), cArr, z);
    }

    public String toString() {
        try {
            return getString();
        } catch (IndexException unused) {
            return super.toString();
        }
    }
}
