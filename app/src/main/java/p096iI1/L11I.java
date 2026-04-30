package p096iI1;

import p074L1lI.ILil;

/* JADX INFO: renamed from: iI丨1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L11I extends IiL implements ILil {

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public String f30055iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f15300lIlii;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m10214I() {
        this.f15300lIlii = true;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static ILil m10213LlLiLL() {
        return new L11I(null, "");
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m10215iiIIi11(String str) {
        this.f30055iIi1 = str;
    }

    @Override // p096iI1.IiL
    public IiL llI(IiL iiL, String str, Object obj) {
        return new L11I(iiL, str);
    }

    @Override // p096iI1.IiL
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f15300lIlii) {
            sb.append("* ");
        }
        sb.append(mo10190IiL());
        if (this.f30055iIi1 != null) {
            sb.append(" (" + this.f30055iIi1 + ')');
        }
        return sb.toString();
    }

    public L11I(IiL iiL, String str) {
        super(iiL, str);
        this.f15300lIlii = false;
    }
}
