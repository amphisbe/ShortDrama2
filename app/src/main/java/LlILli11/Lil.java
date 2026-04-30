package LlILli11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class Lil extends C1295ILl {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public llliI[] f2120LIl;

    @Override // LlILli11.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.env.ILL
    public org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] I1I() {
        return this.f2120LIl;
    }

    @Override // LlILli11.C1295ILl, LlILli11.L11I
    /* JADX INFO: renamed from: I丨Ii */
    public void mo2557IIi() {
        llliI[] llliiArr = this.f2120LIl;
        if (llliiArr != null) {
            int length = llliiArr.length;
            for (int i = 0; i < length; i++) {
                this.f2120LIl[i].mo2557IIi();
            }
        }
        super.mo2557IIi();
    }

    @Override // LlILli11.C1295ILl, LlILli11.lIiI
    /* JADX INFO: renamed from: l丨丨i11 */
    public void mo2577li11() {
        int length = this.f2120LIl.length;
        for (int i = 0; i < length; i++) {
            this.f2120LIl[i].LLL();
        }
        super.mo2577li11();
    }

    @Override // LlILli11.C1295ILl, LlILli11.lIiI
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(Lil.class.getName());
        if (this.f2120LIl != null) {
            stringBuffer.append('\n');
            stringBuffer.append("type annotations:");
            int i = 0;
            while (true) {
                llliI[] llliiArr = this.f2120LIl;
                if (i >= llliiArr.length) {
                    break;
                }
                stringBuffer.append(llliiArr[i]);
                stringBuffer.append('\n');
                i++;
            }
        }
        m2609LlLiLL(stringBuffer);
        return stringBuffer.toString();
    }

    public Lil(lIiI liii, IL1Iii[] iL1IiiArr, llliI[] llliiArr) {
        super(liii, iL1IiiArr);
        this.f2120LIl = llliiArr;
    }
}
