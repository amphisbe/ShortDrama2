package p233L1;

import iI11.ILL;
import iI11.IiL;
import iI11.lIiI;
import org.greenrobot.eclipse.jface.text.BadLocationException;
import p165lil.LlLLL;

/* JADX INFO: renamed from: 丨L丨1.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3795il implements lIiI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f33447I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILL f33448IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f33449ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f19715IL;

    @Override // iI11.lIiI
    public void IL1Iii(IiL iiL) {
        this.f33447I1I += Ilil(iiL);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15850IL(ILL ill) {
        if (this.f33448IL1Iii != null) {
            ill.mo10030L11I(this);
            this.f33448IL1Iii.m15823LlIl(this.f33449ILil, this.f33447I1I);
        }
    }

    public C3795il(lLi1LL lli1ll) {
        this.f33449ILil = lli1ll.iIlLiL();
        this.f33447I1I = lli1ll.iIi1();
    }

    public static int Ilil(IiL iiL) {
        String strM10052IL = iiL.m10052IL();
        if (strM10052IL == null) {
            return -iiL.ILil();
        }
        return strM10052IL.length() - iiL.ILil();
    }

    public void I1I(ILL ill) {
        ill.mo10025IiL(this);
        this.f33448IL1Iii = new ILL();
    }

    @Override // iI11.lIiI
    public void ILil(IiL iiL) {
        String strILil;
        int iI1I = iiL.I1I();
        int length = 0;
        try {
            strILil = iiL.IL1Iii().ILil(iI1I, iiL.ILil());
        } catch (BadLocationException unused) {
            LlLLL.m13237lLi1LL(false, "Can't happen");
            strILil = null;
        }
        String str = this.f19715IL;
        if (str != null && str.equals(strILil)) {
            strILil = this.f19715IL;
        } else {
            this.f19715IL = strILil;
        }
        String strM10052IL = iiL.m10052IL();
        ILL ill = this.f33448IL1Iii;
        if (strM10052IL != null) {
            length = strM10052IL.length();
        }
        ill.m15822L11(new IL(iI1I, length, strILil));
    }
}
