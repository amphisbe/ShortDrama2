package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.C3385LLlI1;
import iiiL.IL11L;
import iiiL.L111;
import iiiL.Li1l;
import iiiL.iIlL1;
import iiiL.iLiLI;
import java.util.HashMap;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.lliiI1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l1IIi1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class C3748LLlI1 extends iiiL.ILil implements iILLl {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public char[] f18824I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public char[][] f18825ILLIi;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public HashMap f32773i1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final l1IIi1[] f18823ili11 = new l1IIi1[0];

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final C3385LLlI1[] f18821LIl = new C3385LLlI1[0];

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final iIlL1[] f32772iI = new iIlL1[0];

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final iLiLI[] f18822LlLiLL = new iLiLI[0];

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final IL11L[] f18820I = new IL11L[0];

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.I11L[] f18826iI1iI = LlLI1.f18735iI1iI;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public IIiI f18827li11 = null;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public lliiI1[] f32774iIilII1 = C1121.f18819ili11;

    public boolean iIlL1() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.llL1ii
    public org.greenrobot.eclipse.jdt.core.I11L[] I1IILIIL() {
        return this.f18826iI1iI;
    }

    public iIlL1[] ILI1Ll() {
        int length = this.f18826iI1iI.length;
        if (length == 0) {
            return f32772iI;
        }
        iIlL1[] iill1Arr = new iIlL1[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            org.greenrobot.eclipse.jdt.core.I11L i11l = this.f18826iI1iI[i2];
            if (i11l instanceof iIlL1) {
                iill1Arr[i] = (iIlL1) i11l;
                i++;
            }
        }
        if (i == 0) {
            return f32772iI;
        }
        if (i >= length) {
            return iill1Arr;
        }
        iIlL1[] iill1Arr2 = new iIlL1[i];
        System.arraycopy(iill1Arr, 0, iill1Arr2, 0, i);
        return iill1Arr2;
    }

    public boolean Ilil() {
        try {
            return this.f18827li11.Ilil();
        } catch (JavaModelException unused) {
            return false;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.iILLl
    public iILLl LI11() {
        org.greenrobot.eclipse.jdt.core.I11L parent = this.f18827li11.getParent();
        if (parent != null && parent.mo103301iIl() == 7) {
            try {
                return (iILLl) ((LlLI1) parent).m15092IIiI();
            } catch (JavaModelException unused) {
            }
        }
        return null;
    }

    public C3385LLlI1[] LII() {
        int length = this.f18826iI1iI.length;
        if (length == 0) {
            return f18821LIl;
        }
        C3385LLlI1[] c3385LLlI1Arr = new C3385LLlI1[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            org.greenrobot.eclipse.jdt.core.I11L i11l = this.f18826iI1iI[i2];
            if (i11l instanceof L111) {
                try {
                    int i3 = i + 1;
                    try {
                        c3385LLlI1Arr[i] = (C3385LLlI1) ((L111) i11l).m15092IIiI();
                    } catch (JavaModelException unused) {
                    }
                    i = i3;
                } catch (JavaModelException unused2) {
                }
            }
        }
        if (i == 0) {
            return f18821LIl;
        }
        C3385LLlI1[] c3385LLlI1Arr2 = new C3385LLlI1[i];
        System.arraycopy(c3385LLlI1Arr, 0, c3385LLlI1Arr2, 0, i);
        return c3385LLlI1Arr2;
    }

    public IL11L[] LIlLi() {
        int length = this.f18826iI1iI.length;
        if (length == 0) {
            return f18820I;
        }
        IL11L[] il11lArr = new IL11L[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            org.greenrobot.eclipse.jdt.core.I11L i11l = this.f18826iI1iI[i2];
            if (i11l instanceof IL11L) {
                il11lArr[i] = (IL11L) i11l;
                i++;
            }
        }
        if (i == 0) {
            return f18820I;
        }
        if (i >= length) {
            return il11lArr;
        }
        IL11L[] il11lArr2 = new IL11L[i];
        System.arraycopy(il11lArr, 0, il11lArr2, 0, i);
        return il11lArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.iIi1
    public char[] getFileName() {
        return this.f18827li11.getPath().toString().toCharArray();
    }

    public char[] getName() {
        return this.f18827li11.IL1Iii().toCharArray();
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public void m15199iI1L1Ll(char[] cArr) {
        this.f18824I1L11L = cArr;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public void m15200iI1LI(org.greenrobot.eclipse.jdt.core.I11L i11l, char[][] cArr) {
        if (cArr == null) {
            return;
        }
        if (this.f32773i1 == null) {
            this.f32773i1 = new HashMap();
        }
        this.f32773i1.put(i11l, p046LIIi.ILil.I1(cArr));
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public char[][] m15201iil1() {
        int length = this.f32774iIilII1.length;
        if (length == 0) {
            return p046LIIi.ILil.f22452ILil;
        }
        char[][] cArr = new char[length][];
        for (int i = 0; i < length; i++) {
            cArr[i] = this.f32774iIilII1[i].IL1Iii().toCharArray();
        }
        return cArr;
    }

    public void lLIL1(char[][] cArr) {
        this.f18825ILLIi = cArr;
    }

    public iLiLI[] li() {
        int length = this.f18826iI1iI.length;
        if (length == 0) {
            return f18822LlLiLL;
        }
        iLiLI[] ililiArr = new iLiLI[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            org.greenrobot.eclipse.jdt.core.I11L i11l = this.f18826iI1iI[i2];
            if (i11l instanceof iLiLI) {
                ililiArr[i] = (iLiLI) i11l;
                i++;
            }
        }
        if (i == 0) {
            return f18822LlLiLL;
        }
        if (i >= length) {
            return ililiArr;
        }
        iLiLI[] ililiArr2 = new iLiLI[i];
        System.arraycopy(ililiArr, 0, ililiArr2, 0, i);
        return ililiArr2;
    }

    public String toString() {
        return "Info for " + this.f18827li11.toString();
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public IIiI m152031iIl() {
        return this.f18827li11;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public void m15204ILI(IIiI iIiI) {
        this.f18827li11 = iIiI;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public char[][][] m15205IillIi() {
        int length = this.f32774iIilII1.length;
        char[][][] cArr = new char[length][][];
        for (int i = 0; i < length; i++) {
            try {
                cArr[i] = ((Li1l) ((LlLI1) this.f32774iIilII1[i]).m15092IIiI()).f15582lliiI1;
            } catch (JavaModelException unused) {
            }
        }
        return cArr;
    }

    public char[] I11li1() {
        char[][] cArr;
        if (Ilil() && (cArr = this.f18825ILLIi) != null && cArr.length > 0) {
            return cArr[0];
        }
        return this.f18824I1L11L;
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

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public char[][] m15202l() {
        if (Ilil()) {
            return null;
        }
        return this.f18825ILLIi;
    }
}
