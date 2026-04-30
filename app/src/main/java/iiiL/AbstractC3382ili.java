package iiiL;

import org.greenrobot.eclipse.jdt.core.InterfaceC3730lIII;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.lliiI1;
import org.greenrobot.eclipse.jdt.internal.core.C1121;

/* JADX INFO: renamed from: iiiL.丨ili丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC3382ili extends ILil implements org.greenrobot.eclipse.jdt.internal.compiler.env.I11li1 {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public char[][] f15655I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public InterfaceC3730lIII[] f15656ILLIi;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public char[][] f15657iI1iI;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public lliiI1[] f15658li11 = C1121.f18819ili11;

    /* JADX INFO: renamed from: I丨 */
    public abstract boolean mo2614I();

    public abstract boolean LII();

    /* JADX INFO: renamed from: iI丨1LI */
    public abstract char[] mo10379iI1LI();

    /* JADX INFO: renamed from: 丨IillIi */
    public abstract void mo10380IillIi(char[] cArr);

    public char[][][] ILI1Ll() {
        int length = this.f15658li11.length;
        char[][][] cArr = new char[length][][];
        for (int i = 0; i < length; i++) {
            try {
                cArr[i] = ((Li1l) ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15658li11[i]).m15092IIiI()).f15582lliiI1;
            } catch (JavaModelException unused) {
            }
        }
        return cArr;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public char[][] m10498L111() {
        return this.f15655I1L11L;
    }

    public void LIlLi(char[][] cArr) {
        this.f15657iI1iI = cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.I11li1
    public char[][] iIi1() {
        return this.f15657iI1iI;
    }

    public void li(char[][] cArr) {
        this.f15655I1L11L = cArr;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public char[][] m104991iIl() {
        int length = this.f15658li11.length;
        if (length == 0) {
            return p046LIIi.ILil.f22452ILil;
        }
        char[][] cArr = new char[length][];
        for (int i = 0; i < length; i++) {
            cArr[i] = this.f15658li11[i].IL1Iii().toCharArray();
        }
        return cArr;
    }

    @Override // iiiL.ILil, iiiL.L1li1
    /* JADX INFO: renamed from: ILL丨Ii */
    public /* bridge */ /* synthetic */ int mo10349ILLIi() {
        return super.mo10349ILLIi();
    }

    @Override // iiiL.ILil, iiiL.L1li1
    public /* bridge */ /* synthetic */ int LLL() {
        return super.LLL();
    }

    @Override // iiiL.ILil, iiiL.iIilII1
    public /* bridge */ /* synthetic */ int getModifiers() {
        return super.getModifiers();
    }
}
