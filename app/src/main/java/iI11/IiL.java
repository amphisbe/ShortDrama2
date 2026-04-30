package iI11;

import p165lil.LlLLL;

/* JADX INFO: renamed from: iI11.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IiL {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final boolean f15168lLi1LL = Boolean.getBoolean("org.eclipse.text/debug/DocumentEvent/assertTextNotNull");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f29892I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILL f29893IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29894ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f29895Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f15169IL;

    public int I1I() {
        return this.f29894ILil;
    }

    public ILL IL1Iii() {
        return this.f29893IL1Iii;
    }

    public int ILil() {
        return this.f29892I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m10052IL() {
        return this.f15169IL;
    }

    public String toString() {
        return "offset: " + this.f29894ILil + ", length: " + this.f29892I1I + ", timestamp: " + this.f29895Ilil + "\ntext:>" + this.f15169IL + "<\n";
    }

    public IiL(ILL ill, int i, int i2, String str) {
        boolean z;
        this.f15169IL = "";
        LlLLL.I1I(ill);
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        LlLLL.Ilil(z);
        LlLLL.Ilil(i2 >= 0);
        if (f15168lLi1LL) {
            LlLLL.I1I(str);
        }
        this.f29893IL1Iii = ill;
        this.f29894ILil = i;
        this.f29892I1I = i2;
        this.f15169IL = str;
        if (ill instanceof Ll1) {
            this.f29895Ilil = ((Ll1) ill).ILL();
        } else {
            this.f29895Ilil = -1L;
        }
    }
}
