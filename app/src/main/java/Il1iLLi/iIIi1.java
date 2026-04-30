package Il1iLLi;

/* JADX INFO: renamed from: Il1iLLi.丨iI丨Ii丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iIIi1 extends iIlL1 {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public LIll f21674Ilil;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f481iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f482lLi1LL;

    public iIIi1(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i) {
        this(lIll, lil, i, false);
    }

    public iIIi1(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, boolean z) {
        this.f21674Ilil = lIll;
        this.f21626IL1Iii = lil;
        long j = lIll.f18424ILlLl;
        long j2 = lil.f18424ILlLl;
        long j3 = 108086391056891904L;
        if (((j | j2) & 108086391056891904L) != 0) {
            if ((j & 108086391056891904L) == (j2 & 108086391056891904L)) {
                this.f21674Ilil = (LIll) lIll.IlILI();
                this.f21626IL1Iii = this.f21626IL1Iii.IlILI();
            } else {
                if (i == 2) {
                    j3 = 72057594037927936L;
                } else if (i == 3) {
                    j3 = 36028797018963968L;
                } else if (i != 4) {
                    j3 = 0;
                }
                lIll.mo609LLil().f399I1IL |= this.f21626IL1Iii.f18424ILlLl & j3;
            }
        }
        this.f21627ILil = i;
        this.f482lLi1LL = z;
    }

    public static iIIi1 ILil(IIi iIi, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, LIll lIll) {
        return new iIIi1(lIll, iIi.I1I(iIi, lil), 2, true);
    }

    public boolean I1I() {
        return this.f21626IL1Iii.mo579iliiL(true);
    }

    public boolean equals(Object obj) {
        if (obj instanceof iIIi1) {
            iIIi1 iiii1 = (iIIi1) obj;
            if (this.f21627ILil == iiii1.f21627ILil && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f21674Ilil, iiii1.f21674Ilil) && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f21626IL1Iii, iiii1.f21626IL1Iii)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f21674Ilil.hashCode() + this.f21626IL1Iii.hashCode() + this.f21627ILil;
    }

    public String toString() {
        boolean zMo579iliiL = this.f21626IL1Iii.mo579iliiL(true);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(zMo579iliiL ? "TypeBound  " : "Dependency ");
        stringBuffer.append(this.f21674Ilil.f32434iIL);
        stringBuffer.append(iIlL1.IL1Iii(this.f21627ILil));
        stringBuffer.append(this.f21626IL1Iii.iIi1());
        return stringBuffer.toString();
    }
}
