package freemarker.core;

/* JADX INFO: renamed from: freemarker.core.丨li丨lli, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3330lilli {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final C3330lilli f29728I1I = new C3330lilli(null, 0);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LLil1iI[] f29729IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29730ILil;

    public int I1I() {
        return this.f29730ILil;
    }

    public LLil1iI IL1Iii() {
        int i = this.f29730ILil;
        if (i == 0) {
            return new C3324il1(li1.I11L.f31173I1I, false);
        }
        LLil1iI lLil1iI = this.f29729IL1Iii[0];
        if (i == 1) {
            return lLil1iI;
        }
        liliiL1 liliil1 = new liliiL1();
        liliil1.m9535ili(this);
        liliil1.m9612ili11(lLil1iI.m9610iI1iI(), lLil1iI, m9842IL());
        return liliil1;
    }

    public LLil1iI[] ILil() {
        return this.f29729IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public LLil1iI m9842IL() {
        LLil1iI[] lLil1iIArr = this.f29729IL1Iii;
        if (lLil1iIArr != null) {
            return lLil1iIArr[this.f29730ILil - 1];
        }
        return null;
    }

    public C3330lilli(LLil1iI[] lLil1iIArr, int i) {
        this.f29729IL1Iii = lLil1iIArr;
        this.f29730ILil = i;
    }
}
