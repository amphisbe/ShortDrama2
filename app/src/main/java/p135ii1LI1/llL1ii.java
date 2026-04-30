package p135ii1LI1;

import p165lil.InterfaceC1101;
import p165lil.llI;
import p167liiLIL.IL;

/* JADX INFO: renamed from: i丨i1丨LI1.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class llL1ii extends lIiI {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f16105IL;

    @Override // liLi.ILil
    public boolean I1I(llI lli2) {
        IL ilM11063lL;
        Lil lil;
        if (this.f30744IL1Iii || ((lli2 != null && lli2.isCanceled()) || (ilM11063lL = this.f30743I1I.m11063lL(this.f30745ILil, true, false)) == null || (lil = ilM11063lL.f31373ILil) == null)) {
            return true;
        }
        try {
            lil.ILil();
            ilM11063lL.m13292il(this.f16105IL);
            return true;
        } finally {
            lil.Ilil();
        }
    }

    public String toString() {
        return "removing " + this.f16105IL + " from index " + this.f30745ILil;
    }

    public llL1ii(String str, InterfaceC1101 interfaceC1101, C3408il c3408il) {
        super(interfaceC1101, c3408il);
        this.f16105IL = str;
    }
}
