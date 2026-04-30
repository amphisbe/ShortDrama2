package p042L1ll;

import freemarker.core.C3259i1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class I11li1 extends LL1IL {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final I11li1 f1126IL = new I11li1("No compatible overloaded variation was found; wrong number of arguments.", true, null);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Object[] f22250I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f22251IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f22252ILil;

    public static I11li1 IL1Iii(Object[] objArr) {
        return new I11li1("Multiple compatible overloaded variations were found with the same priority.", false, objArr);
    }

    public static LL1IL ILil(iIlLiL iillil, Object[] objArr) {
        if (iillil == iIlLiL.f22287IL1Iii) {
            return m1686iILLL1(objArr);
        }
        if (iillil == iIlLiL.f22288ILil) {
            return IL1Iii(objArr);
        }
        throw new IllegalArgumentException("Unrecognized constant: " + iillil);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static I11li1 m1686iILLL1(Object[] objArr) {
        return new I11li1("No compatible overloaded variation was found; declared parameter types and argument value types mismatch.", false, objArr);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static I11li1 m1687lLi1LL(int i) {
        return new I11li1(new Object[]{"No compatible overloaded variation was found; can't convert (unwrap) the ", new C3259i1l(Integer.valueOf(i)), " argument to the desired Java type."}, false, null);
    }

    public Object I1I() {
        return this.f22251IL1Iii;
    }

    public boolean Ilil() {
        return this.f22252ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object[] m1688IL() {
        return this.f22250I1I;
    }

    public I11li1(Object obj, boolean z, Object[] objArr) {
        this.f22251IL1Iii = obj;
        this.f22252ILil = z;
        this.f22250I1I = objArr;
    }
}
