package p081LllI;

import android.graphics.Typeface;

/* JADX INFO: renamed from: L丨llI.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IiL implements I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil f23503IL1Iii = new ILil("default", Typeface.DEFAULT);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ILil f23504ILil = new ILil("serif", Typeface.SERIF);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ILil f23502I1I = new ILil("sans-serif", Typeface.SANS_SERIF);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ILil f2427IL = new ILil("monospace", Typeface.MONOSPACE);

    @Override // p081LllI.I1I
    public ILil I1I(String str) {
        if (str != null && str.length() > 0) {
            String[] strArrSplit = str.split(",(\\s)*");
            for (int i = 0; i < strArrSplit.length; i++) {
                String strSubstring = strArrSplit[i];
                if (strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                if (strSubstring.startsWith("'") && strSubstring.endsWith("'")) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                ILil iLilM2862lLi1LL = m2862lLi1LL(strSubstring);
                if (iLilM2862lLi1LL != null) {
                    return iLilM2862lLi1LL;
                }
            }
        }
        return IL1Iii();
    }

    @Override // p081LllI.I1I
    public ILil IL1Iii() {
        return this.f23503IL1Iii;
    }

    @Override // p081LllI.I1I
    public ILil ILil() {
        return this.f2427IL;
    }

    public ILil Ilil() {
        return this.f23504ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ILil m2861IL() {
        return this.f23502I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil m2862lLi1LL(String str) {
        if (str.equalsIgnoreCase("serif")) {
            return Ilil();
        }
        if (str.equalsIgnoreCase("sans-serif")) {
            return m2861IL();
        }
        if (str.equalsIgnoreCase("monospace")) {
            return this.f2427IL;
        }
        return null;
    }
}
