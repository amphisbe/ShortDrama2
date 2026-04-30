package lLLL1;

import org.jdom2.output.Format;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Format.TextMode f31156I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final I1IiLiI.IL1Iii f31158ILL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f31160Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f16981IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f16982IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean f16984L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f16985iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f16989lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean f16990il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31157IL1Iii = 16;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31159ILil = 0;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String[] f16983Ll1 = new String[16];

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String[] f16986lIiI = new String[16];

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String[] f16980ILl = new String[16];

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public String[] f31161Lil = new String[16];

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean[] f31162LlLI1 = new boolean[16];

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Format.TextMode[] f16988llL1ii = new Format.TextMode[16];

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean[] f16987lIlii = new boolean[16];

    public void I1I(boolean z) {
        this.f16987lIlii[this.f31159ILil] = z;
    }

    public String IL1Iii() {
        return this.f16989lLi1LL;
    }

    public boolean ILil() {
        return this.f31162LlLI1[this.f31159ILil];
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m13016IL(boolean z) {
        this.f31162LlLI1[this.f31159ILil] = z;
    }

    public I1I(Format format) {
        String str;
        this.f16981IL = format.m15535il();
        this.f16989lLi1LL = format.m15532lIiI();
        this.f31160Ilil = format.m15530IL();
        this.f16985iILLL1 = format.Lil();
        this.f16982IiL = format.m15533llL1ii();
        this.f16984L11I = format.m15534lLi1LL();
        this.f31158ILL = format.Ilil();
        this.f31156I1I = format.I11li1();
        this.f16990il = format.m15536lL();
        String[] strArr = this.f16983Ll1;
        int i = this.f31159ILil;
        if (format.m15535il() == null) {
            str = null;
        } else {
            str = "";
        }
        strArr[i] = str;
        this.f16986lIiI[this.f31159ILil] = format.m15532lIiI();
        String[] strArr2 = this.f16980ILl;
        int i2 = this.f31159ILil;
        String str2 = this.f16983Ll1[i2] != null ? this.f16986lIiI[i2] : null;
        strArr2[i2] = str2;
        this.f31161Lil[i2] = str2;
        this.f31162LlLI1[i2] = format.m15531L11I();
        this.f16988llL1ii[this.f31159ILil] = format.I11li1();
        this.f16987lIlii[this.f31159ILil] = true;
    }
}
