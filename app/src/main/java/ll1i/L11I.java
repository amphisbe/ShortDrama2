package ll1i;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: ll1i.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final StringBuilder f31469I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f31470IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public SymbolShapeHint f31471ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f31472Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17326IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f17327iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Ll1 f17328lLi1LL;

    public void ILL() {
        this.f17328lLi1LL = null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m13427Ll1(com.google.zxing.IL1Iii iL1Iii, com.google.zxing.IL1Iii iL1Iii2) {
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m13434il() {
        this.f31472Ilil = -1;
    }

    public char I1I() {
        return this.f31470IL1Iii.charAt(this.f17326IL);
    }

    public int IL1Iii() {
        return this.f31469I1I.length();
    }

    public StringBuilder ILil() {
        return this.f31469I1I;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m13424ILl(SymbolShapeHint symbolShapeHint) {
        this.f31471ILil = symbolShapeHint;
    }

    public int Ilil() {
        return this.f31472Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m13425IL() {
        return this.f31470IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m13426IiL() {
        return this.f31470IL1Iii.length() - this.f17327iILLL1;
    }

    public void Lil(int i) {
        this.f31472Ilil = i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m13428L11I() {
        return this.f17326IL < m13426IiL();
    }

    public void iIi1(String str) {
        this.f31469I1I.append(str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Ll1 m13429iILLL1() {
        return this.f17328lLi1LL;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m13430lIiI(int i) {
        this.f17327iILLL1 = i;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m13431lIlii(char c) {
        this.f31469I1I.append(c);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m13432llL1ii(int i) {
        Ll1 ll1 = this.f17328lLi1LL;
        if (ll1 == null || i > ll1.IL1Iii()) {
            this.f17328lLi1LL = Ll1.m13418Ll1(i, this.f31471ILil, null, null, true);
        }
    }

    public L11I(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & 255);
            if (c == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.f31470IL1Iii = sb.toString();
        this.f31471ILil = SymbolShapeHint.FORCE_NONE;
        this.f31469I1I = new StringBuilder(str.length());
        this.f31472Ilil = -1;
    }

    public void LlLI1() {
        m13432llL1ii(IL1Iii());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m13433lLi1LL() {
        return m13426IiL() - this.f17326IL;
    }
}
