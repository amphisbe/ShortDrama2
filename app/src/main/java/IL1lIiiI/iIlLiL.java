package IL1lIiiI;

import org.greenrobot.eclipse.jdt.internal.core.nd.db.IndexException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iIlLiL implements lIlii {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final int f21314Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int f228IL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f21315I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final C1163ILl f21316IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f21317ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        try {
            if (!(obj instanceof iIlLiL)) {
                return obj instanceof char[] ? I1I((char[]) obj, true) == 0 : (obj instanceof String) && m317lLi1LL((String) obj, true) == 0;
            }
            iIlLiL iillil = (iIlLiL) obj;
            return (this.f21316IL1Iii == iillil.f21316IL1Iii && this.f21317ILil == iillil.f21317ILil) || IL1Iii(iillil, true) == 0;
        } catch (IndexException e) {
            I11L.I1I(e);
        }
        return false;
    }

    static {
        int i = C1163ILl.f2111;
        f228IL = (i - 8) / 2;
        f21314Ilil = (i - 4) / 2;
    }

    @Override // IL1lIiiI.lIlii
    /* JADX INFO: renamed from: I丨L */
    public char[] mo316IL() {
        int iLlLI1 = this.f21316IL1Iii.LlLI1(this.f21317ILil);
        boolean z = iLlLI1 < 0;
        int i = f228IL;
        int i2 = f21314Ilil;
        if (z) {
            iLlLI1 = -iLlLI1;
            i *= 2;
            i2 *= 2;
        }
        int i3 = i;
        int i4 = i2;
        char[] cArr = new char[iLlLI1];
        long j = this.f21317ILil;
        ILil iLilLil = this.f21316IL1Iii.Lil(j);
        if (z) {
            iLilLil.m290lLi1LL(j + 8, cArr, 0, i3);
        } else {
            iLilLil.Ilil(j + 8, cArr, 0, i3);
        }
        long jIIi1 = this.f21317ILil + 4;
        int i5 = i3;
        while (i5 < iLlLI1) {
            jIIi1 = this.f21316IL1Iii.iIi1(jIIi1);
            int iMin = Math.min(iLlLI1 - i5, i4);
            ILil iLilLil2 = this.f21316IL1Iii.Lil(jIIi1);
            if (z) {
                iLilLil2.m290lLi1LL(jIIi1 + 4, cArr, i5, iMin);
            } else {
                iLilLil2.Ilil(jIIi1 + 4, cArr, i5, iMin);
            }
            i5 += iMin;
        }
        return cArr;
    }

    @Override // IL1lIiiI.lIlii
    public String getString() {
        return new String(mo316IL());
    }

    public int hashCode() {
        int i = this.f21315I1I;
        if (i != 0) {
            return i;
        }
        for (char c : mo316IL()) {
            i = (i * 31) + c;
        }
        this.f21315I1I = i;
        return i;
    }

    @Override // IL1lIiiI.lIlii
    public int length() {
        return this.f21316IL1Iii.LlLI1(this.f21317ILil);
    }

    public iIlLiL(C1163ILl c1163ILl, long j) {
        this.f21316IL1Iii = c1163ILl;
        this.f21317ILil = j;
    }

    @Override // IL1lIiiI.lIlii
    public int I1I(char[] cArr, boolean z) {
        return l.m328lLi1LL(mo316IL(), cArr, z);
    }

    @Override // IL1lIiiI.lIlii
    public int IL1Iii(lIlii lilii, boolean z) {
        return l.m328lLi1LL(mo316IL(), lilii.mo316IL(), z);
    }

    @Override // IL1lIiiI.lIlii
    public int ILil(char[] cArr) {
        return l.m325IiL(mo316IL(), cArr);
    }

    @Override // IL1lIiiI.lIlii
    public int Ilil(char[] cArr, boolean z) {
        return l.m326L11I(mo316IL(), cArr, z);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m317lLi1LL(String str, boolean z) {
        return l.m328lLi1LL(mo316IL(), str.toCharArray(), z);
    }
}
