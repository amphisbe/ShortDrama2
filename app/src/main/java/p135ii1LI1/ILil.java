package p135ii1LI1;

import iI1Lll.IiL;
import p165lil.InterfaceC1101;
import p165lil.llI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILil extends lIiI {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public char[][] f30721Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InterfaceC1101 f16062IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public char[][] f16063lLi1LL;

    @Override // liLi.ILil
    public boolean I1I(llI lli2) {
        if (this.f30744IL1Iii) {
            return true;
        }
        if (lli2 == null || !lli2.isCanceled()) {
            throw null;
        }
        return true;
    }

    public String toString() {
        return "adding " + this.f16062IL + " to index " + this.f30745ILil;
    }

    public ILil(InterfaceC1101 interfaceC1101, IiL iiL, char[][] cArr, char[][] cArr2, C3408il c3408il) {
        super(iiL.IL1Iii(), c3408il);
        this.f16062IL = interfaceC1101;
        this.f30721Ilil = cArr;
        this.f16063lLi1LL = cArr2;
    }
}
