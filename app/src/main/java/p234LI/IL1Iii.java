package p234LI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL1Iii extends p046LIIi.IL1Iii {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final Object[] f19718il = new Object[0];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f33454I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[] f33455IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f33456ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f33457Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f19719IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String[] f19720IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f19721L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f19722iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f19723lLi1LL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15855L11I() {
    }

    @Override // p046LIIi.IL
    public void I1I(int i) {
        this.f19719IL = i;
    }

    @Override // p046LIIi.IL
    public void IL1Iii(int i) {
        this.f33454I1I = i;
    }

    @Override // p046LIIi.IL
    public int ILil() {
        return this.f33456ILil;
    }

    @Override // p046LIIi.IL
    public boolean Ilil() {
        return (this.f19722iILLL1 & 1) != 0;
    }

    @Override // p046LIIi.IL
    /* JADX INFO: renamed from: I丨L */
    public int mo1980IL() {
        return this.f19719IL;
    }

    @Override // p046LIIi.IL
    /* JADX INFO: renamed from: I丨iL */
    public int mo1981IiL() {
        return this.f33457Ilil;
    }

    @Override // p046LIIi.IL
    public String getMessage() {
        return this.f19721L11I;
    }

    @Override // p046LIIi.IL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public int mo1982iILLL1() {
        return this.f33454I1I;
    }

    @Override // p046LIIi.IL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo1983lLi1LL(int i) {
        this.f33457Ilil = i;
    }

    public String toString() {
        String str = "Pb(" + (this.f33456ILil & 2097151) + ") ";
        if (this.f19721L11I != null) {
            return String.valueOf(str) + this.f19721L11I;
        }
        if (this.f19720IiL == null) {
            return str;
        }
        for (int i = 0; i < this.f19720IiL.length; i++) {
            str = String.valueOf(str) + " " + this.f19720IiL[i];
        }
        return str;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15856il(char[] cArr) {
        this.f33455IL1Iii = cArr;
    }

    public IL1Iii(char[] cArr, String str, int i, String[] strArr, int i2, int i3, int i4, int i5, int i6) {
        this.f33455IL1Iii = cArr;
        this.f19721L11I = str;
        this.f33456ILil = i;
        this.f19720IiL = strArr;
        this.f19722iILLL1 = i2;
        this.f33454I1I = i3;
        this.f19719IL = i4;
        this.f33457Ilil = i5;
        this.f19723lLi1LL = i6;
    }
}
