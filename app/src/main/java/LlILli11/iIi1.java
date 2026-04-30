package LlILli11;

import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iIi1 extends lIlii {

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public IL1Iii[] f2151LlLiLL;

    public iIi1(lIlii lilii, IL1Iii[] iL1IiiArr) {
        super(lilii.f2149ill, lilii.f2150, lilii.f2148L11, lilii.f23216i1);
        this.f2151LlLiLL = iL1IiiArr;
        this.f2165LlIl = lilii.f2165LlIl;
        this.f2163IIiI = lilii.f2163IIiI;
        this.f2167lliiI1 = lilii.f2167lliiI1;
        this.f23215LLL = lilii.f23215LLL;
        this.f2166iI1iI = lilii.f2166iI1iI;
        this.f2162I1L11L = lilii.f2162I1L11L;
        this.f2164ILLIi = lilii.f2164ILLIi;
        this.f2168li11 = lilii.f2168li11;
    }

    @Override // LlILli11.L11I
    /* JADX INFO: renamed from: I丨Ii */
    public void mo2557IIi() {
        IL1Iii[] iL1IiiArr = this.f2151LlLiLL;
        int length = iL1IiiArr == null ? 0 : iL1IiiArr.length;
        for (int i = 0; i < length; i++) {
            IL1Iii iL1Iii = this.f2151LlLiLL[i];
            if (iL1Iii != null) {
                iL1Iii.mo2557IIi();
            }
        }
        super.mo2557IIi();
    }

    @Override // LlILli11.lIlii, org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public L11I[] getAnnotations() {
        return this.f2151LlLiLL;
    }

    @Override // LlILli11.lIlii
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public void mo2558iILilI() {
        IL1Iii[] iL1IiiArr = this.f2151LlLiLL;
        int length = iL1IiiArr == null ? 0 : iL1IiiArr.length;
        for (int i = 0; i < length; i++) {
            IL1Iii iL1Iii = this.f2151LlLiLL[i];
            if (iL1Iii != null) {
                iL1Iii.m2560ILLIi();
            }
        }
        super.mo2558iILilI();
    }
}
