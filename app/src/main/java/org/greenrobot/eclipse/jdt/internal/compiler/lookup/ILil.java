package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.LiL1;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil extends Lil {

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public static final int[] f18392iLLILi = i1iL1();

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public char[] f32428iIL;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public char[] f32429l1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨 */
    public LiL1 mo548I() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IiIi */
    public void mo587IiIi(Il1iLLi.ILil[] iLilArr, boolean z) {
        super.mo587IiIi(iLilArr, false);
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public static final boolean m14762IlLLl(int i, int i2) {
        int i3 = i2 + (i << 4);
        return i3 >= 0 && i3 < 256 && (f18392iLLILi[i3] & 5) != 0;
    }

    public static final int[] i1iL1() {
        int[] iArr = new int[256];
        iArr[85] = 1;
        iArr[51] = 1;
        iArr[67] = 2;
        iArr[35] = 4;
        iArr[163] = 2;
        iArr[115] = 2;
        iArr[147] = 2;
        iArr[131] = 2;
        iArr[52] = 4;
        iArr[68] = 1;
        iArr[36] = 4;
        iArr[164] = 2;
        iArr[116] = 2;
        iArr[148] = 2;
        iArr[132] = 2;
        iArr[50] = 4;
        iArr[66] = 4;
        iArr[34] = 1;
        iArr[162] = 2;
        iArr[114] = 2;
        iArr[146] = 2;
        iArr[130] = 2;
        iArr[58] = 4;
        iArr[74] = 4;
        iArr[42] = 4;
        iArr[170] = 1;
        iArr[122] = 2;
        iArr[154] = 2;
        iArr[138] = 2;
        iArr[55] = 4;
        iArr[71] = 4;
        iArr[39] = 4;
        iArr[167] = 4;
        iArr[119] = 1;
        iArr[151] = 2;
        iArr[135] = 2;
        iArr[57] = 4;
        iArr[73] = 4;
        iArr[41] = 4;
        iArr[169] = 4;
        iArr[121] = 4;
        iArr[153] = 1;
        iArr[137] = 2;
        iArr[56] = 4;
        iArr[72] = 4;
        iArr[40] = 4;
        iArr[168] = 4;
        iArr[120] = 4;
        iArr[152] = 4;
        iArr[136] = 1;
        return iArr;
    }

    public static final boolean l1L(int i, int i2) {
        int i3 = i2 + (i << 4);
        return i3 >= 0 && i3 < 256 && (f18392iLLILi[i3] & 3) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        return this.f32428iIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIl丨丨L */
    public char[] mo550LIIlL() {
        return this.f32429l1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return this.f32429l1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean lI11lLL(boolean z) {
        return this == Lil.f32458iIiII;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        return this.f32429l1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public Lil mo598(Lil lil) {
        return new ILil(this.f18423lilIL, this.f32429l1, this.f32428iIL);
    }

    public ILil(int i, char[] cArr, char[] cArr2) {
        this.f18424ILlLl |= 2;
        this.f18423lilIL = i;
        this.f32429l1 = cArr;
        this.f32428iIL = cArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        return mo549IIi();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public final boolean LL(Lil lil, AbstractC1188ili abstractC1188ili) {
        if (Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        int i = this.f18423lilIL + (lil.f18423lilIL << 4);
        if (i >= 0 && i < 256 && (f18392iLLILi[i] & 3) != 0) {
            return true;
        }
        if (this == Lil.f32458iIiII && !lil.ill1LI1l()) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo577iL11ll() {
        if (!m14866i11i()) {
            return this;
        }
        switch (this.f18423lilIL) {
            case 2:
                return Lil.f32455Il1;
            case 3:
                return Lil.f18422i1iIiI;
            case 4:
                return Lil.f32461lili;
            case 5:
                return Lil.f18420IlL;
            case 6:
            default:
                throw new IllegalStateException();
            case 7:
                return Lil.f32459iLl;
            case 8:
                return Lil.f32460iii;
            case 9:
                return Lil.f18421ilILI;
            case 10:
                return Lil.f32457Ll;
        }
    }

    public String toString() {
        if (m14866i11i()) {
            return mo6001();
        }
        return new String(iIi1());
    }
}
