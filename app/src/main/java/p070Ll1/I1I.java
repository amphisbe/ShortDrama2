package p070Ll1;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final double f23313I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f23314IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final char f23315ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f23316Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final double f2266IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f2267lLi1LL;

    public static int I1I(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List IL1Iii() {
        return this.f23314IL1Iii;
    }

    public double ILil() {
        return this.f2266IL;
    }

    public int hashCode() {
        return I1I(this.f23315ILil, this.f2267lLi1LL, this.f23316Ilil);
    }

    public I1I(List list, char c, double d, double d2, String str, String str2) {
        this.f23314IL1Iii = list;
        this.f23315ILil = c;
        this.f23313I1I = d;
        this.f2266IL = d2;
        this.f23316Ilil = str;
        this.f2267lLi1LL = str2;
    }
}
