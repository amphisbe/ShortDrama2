package org.htmlcleaner;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f32892I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f32893IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f32894ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f32895Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f18954IL;

    public String I1I() {
        return "&" + this.f32893IL1Iii + ";";
    }

    public String IL1Iii() {
        return "&#" + this.f32894ILil + ";";
    }

    public String ILil(boolean z) {
        return z ? m15415lLi1LL() : m15411IL();
    }

    public String Ilil() {
        return "&#x" + Integer.toHexString(this.f32894ILil) + ";";
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m15411IL() {
        return this.f32895Ilil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m15412IiL() {
        return this.f32894ILil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m15413L11I() {
        return this.f18954IL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m15414iILLL1() {
        return this.f32893IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m15415lLi1LL() {
        return this.f32892I1I;
    }

    public iIlLiL(String str, int i, String str2, boolean z) {
        this.f32893IL1Iii = str;
        this.f32894ILil = i;
        String str3 = "&" + str + ";";
        if (str2 != null) {
            this.f32892I1I = str2;
        } else {
            this.f32892I1I = str3;
        }
        if (z) {
            this.f32895Ilil = String.valueOf((char) i);
        } else {
            this.f32895Ilil = str3;
        }
        this.f18954IL = z;
    }
}
