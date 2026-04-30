package iiiL;

import java.util.ArrayList;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1;
import org.greenrobot.eclipse.jdt.core.lIlii;

/* JADX INFO: renamed from: iiiL.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class L11 implements llliI {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final lIlii[] f15559L11I = new lIlii[0];

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.I11li1[] f15561il = new org.greenrobot.eclipse.jdt.core.I11li1[0];

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final IIiI[] f30208ILL = new IIiI[0];

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final IIi[] f15558Ll1 = new IIi[0];

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final InterfaceC3732LLlI1[] f15560lIiI = new InterfaceC3732LLlI1[0];

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.llI[] f15557ILl = new org.greenrobot.eclipse.jdt.core.llI[0];

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f30210IL1Iii = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ArrayList f30211ILil = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ArrayList f30209I1I = null;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ArrayList f15562IL = null;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public ArrayList f30212Ilil = null;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ArrayList f15565lLi1LL = null;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ArrayList f15564iILLL1 = null;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ArrayList f15563IiL = null;

    @Override // iiiL.llliI
    public void I1I(IIiI iIiI) {
        if (this.f15564iILLL1 == null) {
            this.f15564iILLL1 = new ArrayList();
        }
        this.f15564iILLL1.add(iIiI);
    }

    @Override // iiiL.llliI
    public void IL1Iii(IIiI iIiI) {
        if (this.f15562IL == null) {
            this.f15562IL = new ArrayList();
        }
        this.f15562IL.add(iIiI);
    }

    @Override // iiiL.llliI
    public void ILil(org.greenrobot.eclipse.jdt.core.llI lli2) {
        if (this.f15563IiL == null) {
            this.f15563IiL = new ArrayList();
        }
        this.f15563IiL.add(lli2);
    }

    public org.greenrobot.eclipse.jdt.core.llI[] Ilil() {
        ArrayList arrayList = this.f15563IiL;
        if (arrayList == null) {
            return f15557ILl;
        }
        org.greenrobot.eclipse.jdt.core.llI[] lliArr = new org.greenrobot.eclipse.jdt.core.llI[arrayList.size()];
        this.f15563IiL.toArray(lliArr);
        return lliArr;
    }

    @Override // iiiL.llliI
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo10361IL(IIi iIi) {
        if (this.f15565lLi1LL == null) {
            this.f15565lLi1LL = new ArrayList();
        }
        this.f15565lLi1LL.add(iIi);
    }

    @Override // iiiL.llliI
    public boolean isCanceled() {
        return this.f30210IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IIi[] m10362lLi1LL() {
        ArrayList arrayList = this.f15565lLi1LL;
        if (arrayList == null) {
            return f15558Ll1;
        }
        IIi[] iIiArr = new IIi[arrayList.size()];
        this.f15565lLi1LL.toArray(iIiArr);
        return iIiArr;
    }
}
