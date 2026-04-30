package p172ll1lLI;

import LlIII.llI;
import java.lang.reflect.Array;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import p18811.IL;
import p234LI.LlLI1;
import p259llii.AbstractC3813il;
import p259llii.L111;
import p259llii.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class I1I extends iILLL1 {

    /* JADX INFO: renamed from: I1i1LL1, reason: collision with root package name */
    public int[] f31613I1i1LL1;

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public int f17436iIL;

    /* JADX INFO: renamed from: illl, reason: collision with root package name */
    public int[] f31614illl;

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public void mo13607IlILil() {
        m13616IlIli(0, this.f33865IL1Iii.f33823llliI);
        super.mo13607IlILil();
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public void mo13609LilI(boolean z) {
        m13616IlIli(0, this.f33865IL1Iii.f33823llliI);
        super.mo13609LilI(z);
    }

    @Override // p259llii.iILLL1
    public void LlLI1() {
        boolean zMo1633LlIl;
        boolean z;
        int i;
        int i2;
        if ((!this.f20197L11I || this.f20232il != 0) && this.f33865IL1Iii.f33823llliI >= 0) {
            LlILli11(this.f20195Ll1);
        }
        int i3 = this.f33865IL1Iii.f33823llliI;
        while (true) {
            if (i3 < 0) {
                z = false;
                break;
            }
            L111 l111 = this.f33865IL1Iii;
            int i4 = l111.f20105lL[i3];
            if (i4 < 0 || (((i = this.f33884i1) != -1 && i < i4) || (i2 = l111.f33803I11li1[i3]) < 0)) {
                i3--;
            } else {
                z = true;
                int i5 = i2 - 1;
                p259llii.I1I i1i = this.f20199iI1L1Ll;
                if (i1i.f19960LilI) {
                    i1i.f199861iIl = this.f20186IiL == null || i5 > this.f20205iLiLI;
                } else {
                    i1i.f199861iIl = false;
                }
                zMo1633LlIl = i1i.mo1633LlIl(i3);
                this.f33895lLIL1 = this.f20199iI1L1Ll.f19966Lii;
                if (this.f20186IiL == null) {
                    this.f20205iLiLI = i5;
                }
            }
        }
        if (zMo1633LlIl) {
            Lil(1048576);
        }
        if (i3 < 0 || !z) {
            return;
        }
        int i6 = this.f33865IL1Iii.f20105lL[i3];
        if (i6 < 0) {
            i6 = -i6;
        }
        int i7 = this.f33885iI;
        if (i7 == 0 || i7 < i6) {
            this.f33884i1 = i6;
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: iILI丨i丨, reason: contains not printable characters */
    public void mo13610iILIi() {
        m13616IlIli(0, this.f33865IL1Iii.f33823llliI);
        super.mo13610iILIi();
    }

    @Override // p259llii.iILLL1
    public void ililL1L1() {
        m13616IlIli(0, this.f33865IL1Iii.f33823llliI);
        super.ililL1L1();
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void mo13611i1I1I1l() {
        m13616IlIli(0, this.f33865IL1Iii.f33823llliI);
        super.mo13611i1I1I1l();
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: i丨i1丨LI1, reason: contains not printable characters */
    public void mo13612ii1LI1() {
        boolean z = this.f33870L1iI1.m15575IL(256) != 256;
        IL il2 = this.f33870L1iI1;
        this.f33865IL1Iii = new L111(false, false, z, il2.f19110L11I, il2.f19125lIlii, il2.f32978iIi1, il2.f32980iIlLiL, il2.f19114iI1LI);
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public void mo13613iLl() {
        m13616IlIli(0, this.f33865IL1Iii.f33823llliI);
        super.mo13613iLl();
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void mo13614l1IIi1() {
        m13616IlIli(0, this.f33865IL1Iii.f33823llliI);
        super.mo13614l1IIi1();
    }

    /* JADX INFO: renamed from: 丨1I丨Lll, reason: contains not printable characters */
    public int m136151ILll() {
        AbstractC3813il abstractC3813il;
        int i;
        L111 l111 = this.f33865IL1Iii;
        int i2 = l111.f33823llliI;
        if (i2 == -1 && (abstractC3813il = this.f20186IiL) != null && (i2 = this.f17436iIL) >= 0) {
            int[] iArr = l111.f20105lL;
            if (i2 >= iArr.length || (i = iArr[i2]) <= 0) {
                return -1;
            }
            int iLlLI1 = abstractC3813il.LlLI1();
            if (iLlLI1 == -1) {
                iLlLI1 = this.f33865IL1Iii.f20104il;
            }
            if (i > iLlLI1) {
                return -1;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: 丨IlI丨li, reason: contains not printable characters */
    public final void m13616IlIli(int i, int i2) {
        int i3;
        while (i <= i2) {
            L111 l111 = this.f33865IL1Iii;
            if (l111.f33823llliI < i) {
                return;
            }
            int i4 = l111.f20105lL[i];
            if (i4 < 0) {
                i4 = -i4;
            }
            int i5 = this.f17436iIL;
            if (i5 == -1) {
                i3 = -1;
            } else {
                i3 = this.f31613I1i1LL1[i5];
                if (i3 < 0) {
                    i3 = -i3;
                }
            }
            if (i3 == -1 || i4 > i3) {
                int[] iArr = this.f31613I1i1LL1;
                int length = iArr.length;
                int i6 = i5 + 1;
                this.f17436iIL = i6;
                if (i6 >= length) {
                    int i7 = length + 100;
                    int[] iArr2 = new int[i7];
                    this.f31613I1i1LL1 = iArr2;
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                    int[] iArr3 = this.f31614illl;
                    int[] iArr4 = new int[i7];
                    this.f31614illl = iArr4;
                    System.arraycopy(iArr3, 0, iArr4, 0, length);
                }
                int[] iArr5 = this.f31613I1i1LL1;
                int i8 = this.f17436iIL;
                L111 l1112 = this.f33865IL1Iii;
                iArr5[i8] = l1112.f20105lL[i];
                this.f31614illl[i8] = l1112.f33803I11li1[i];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 丨iL1, reason: contains not printable characters */
    public int[][] m13618iL1() {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, this.f17436iIL + 1, 2);
        int i = this.f17436iIL;
        for (int i2 = 0; i2 <= i; i2++) {
            int[] iArr2 = iArr[i2];
            iArr2[0] = this.f31613I1i1LL1[i2];
            iArr2[1] = this.f31614illl[i2];
        }
        return iArr;
    }

    public I1I(LlLI1 llLI1, boolean z) {
        super(llLI1, z);
        this.f31614illl = new int[10];
        this.f31613I1i1LL1 = new int[10];
        this.f17436iIL = -1;
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: LLi丨II, reason: contains not printable characters */
    public void mo13608LLiII(boolean z) {
        super.mo13608LLiII(z);
        this.f17436iIL = -1;
    }

    @Override // p259llii.iILLL1
    public int LlILli11(int i) {
        int iM136151ILll = m136151ILll();
        if (iM136151ILll < 0) {
            return i;
        }
        int i2 = iM136151ILll;
        int i3 = 0;
        while (i2 >= 0) {
            int i4 = this.f33865IL1Iii.f33803I11li1[i2];
            if (i4 < 0) {
                i4 = -i4;
            }
            if (i4 <= i) {
                break;
            }
            i2--;
            i3++;
        }
        if (i3 > 0) {
            while (i2 < iM136151ILll) {
                L111 l111 = this.f33865IL1Iii;
                int i5 = i2 + 1;
                int i6 = -l111.f33803I11li1[i5];
                if (i6 <= 0) {
                    break;
                }
                int i7 = i6 - 1;
                int iLil = llI.Lil(i, l111.f20085L1l, 0, l111.f20103iILLl);
                L111 l1112 = this.f33865IL1Iii;
                if (iLil != llI.Lil(i7, l1112.f20085L1l, 0, l1112.f20103iILLl)) {
                    break;
                }
                i3--;
                i = i7;
                i2 = i5;
            }
        }
        if (i2 < 0) {
            return i;
        }
        m13616IlIli(0, i2);
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    int[] iArr = this.f33865IL1Iii.f20105lL;
                    int i8 = i2 + 1;
                    System.arraycopy(iArr, i8, iArr, 0, i3);
                    int[] iArr2 = this.f33865IL1Iii.f33803I11li1;
                    System.arraycopy(iArr2, i8, iArr2, 0, i3);
                    int[] iArr3 = this.f33865IL1Iii.f33802I11L;
                    System.arraycopy(iArr3, i8, iArr3, 0, i3);
                } else {
                    L111 l1113 = this.f33865IL1Iii;
                    int[] iArr4 = l1113.f20105lL;
                    int i9 = i2 + 1;
                    iArr4[0] = iArr4[i9];
                    int[] iArr5 = l1113.f33803I11li1;
                    iArr5[0] = iArr5[i9];
                    int[] iArr6 = l1113.f33802I11L;
                    iArr6[0] = iArr6[i9];
                    int i10 = i2 + 2;
                    iArr4[1] = iArr4[i10];
                    iArr5[1] = iArr5[i10];
                    iArr6[1] = iArr6[i10];
                }
            } else {
                L111 l1114 = this.f33865IL1Iii;
                int[] iArr7 = l1114.f20105lL;
                int i11 = i2 + 1;
                iArr7[0] = iArr7[i11];
                int[] iArr8 = l1114.f33803I11li1;
                iArr8[0] = iArr8[i11];
                int[] iArr9 = l1114.f33802I11L;
                iArr9[0] = iArr9[i11];
            }
        }
        this.f33865IL1Iii.f33823llliI = i3 - 1;
        return i;
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: L丨i1 */
    public L11I mo1591Li1(int i) {
        L11I l11iMo1591Li1 = super.mo1591Li1(i);
        if (l11iMo1591Li1.f32308ii1IlLLL == null) {
            m13616IlIli(0, this.f33865IL1Iii.f33823llliI);
            l11iMo1591Li1.f32308ii1IlLLL = m13618iL1();
        }
        return l11iMo1591Li1;
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨L1丨LLL丨, reason: contains not printable characters */
    public void mo13617L1LLL() {
        super.mo13617L1LLL();
        this.f17436iIL = -1;
    }
}
