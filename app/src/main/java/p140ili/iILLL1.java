package p140ili;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import p1911ILLL1.IL1Iii;

/* JADX INFO: renamed from: i丨li丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IL1Iii f30865I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Mode f30866IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ErrorCorrectionLevel f30867ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public ILil f30868Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f16622IL = -1;

    public static boolean ILil(int i) {
        return i >= 0 && i < 8;
    }

    public void I1I(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f30867ILil = errorCorrectionLevel;
    }

    public ILil IL1Iii() {
        return this.f30868Ilil;
    }

    public void Ilil(ILil iLil) {
        this.f30868Ilil = iLil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m11128IL(int i) {
        this.f16622IL = i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m11129iILLL1(IL1Iii iL1Iii) {
        this.f30865I1I = iL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m11130lLi1LL(Mode mode) {
        this.f30866IL1Iii = mode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f30866IL1Iii);
        sb.append("\n ecLevel: ");
        sb.append(this.f30867ILil);
        sb.append("\n version: ");
        sb.append(this.f30865I1I);
        sb.append("\n maskPattern: ");
        sb.append(this.f16622IL);
        if (this.f30868Ilil == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f30868Ilil);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
