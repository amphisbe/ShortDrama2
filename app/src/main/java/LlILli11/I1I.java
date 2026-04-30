package LlILli11;

import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I1I extends ILil {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IL1Iii[] f2091I;

    @Override // LlILli11.L11I
    /* JADX INFO: renamed from: I丨Ii */
    public void mo2557IIi() {
        IL1Iii[] iL1IiiArr = this.f2091I;
        int length = iL1IiiArr == null ? 0 : iL1IiiArr.length;
        for (int i = 0; i < length; i++) {
            IL1Iii iL1Iii = this.f2091I[i];
            if (iL1Iii != null) {
                iL1Iii.mo2557IIi();
            }
        }
        super.mo2557IIi();
    }

    @Override // LlILli11.lIlii, org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public L11I[] getAnnotations() {
        return this.f2091I;
    }

    @Override // LlILli11.lIlii
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public void mo2558iILilI() {
        IL1Iii[] iL1IiiArr = this.f2091I;
        int length = iL1IiiArr == null ? 0 : iL1IiiArr.length;
        for (int i = 0; i < length; i++) {
            IL1Iii iL1Iii = this.f2091I[i];
            if (iL1Iii != null) {
                iL1Iii.m2560ILLIi();
            }
        }
        super.mo2558iILilI();
    }

    public I1I(lIlii lilii, Object obj, IL1Iii[] iL1IiiArr) {
        super(lilii, obj);
        this.f2091I = iL1IiiArr;
    }
}
