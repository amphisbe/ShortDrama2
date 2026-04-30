package LlILli11;

/* JADX INFO: renamed from: LlILli11.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL extends I1I {

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public llliI[] f2102iiIIi11;

    @Override // LlILli11.lIlii, org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] I1I() {
        return this.f2102iiIIi11;
    }

    @Override // LlILli11.I1I, LlILli11.L11I
    /* JADX INFO: renamed from: I丨Ii */
    public void mo2557IIi() {
        llliI[] llliiArr = this.f2102iiIIi11;
        int length = llliiArr == null ? 0 : llliiArr.length;
        for (int i = 0; i < length; i++) {
            this.f2102iiIIi11[i].mo2557IIi();
        }
        super.mo2557IIi();
    }

    @Override // LlILli11.I1I, LlILli11.lIlii
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public void mo2558iILilI() {
        llliI[] llliiArr = this.f2102iiIIi11;
        int length = llliiArr == null ? 0 : llliiArr.length;
        for (int i = 0; i < length; i++) {
            this.f2102iiIIi11[i].LLL();
        }
        super.mo2558iILilI();
    }

    public IL(lIlii lilii, Object obj, IL1Iii[] iL1IiiArr, llliI[] llliiArr) {
        super(lilii, obj, iL1IiiArr);
        this.f2102iiIIi11 = llliiArr;
    }
}
