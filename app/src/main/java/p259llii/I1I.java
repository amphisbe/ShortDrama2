package p259llii;

import LlIII.llI;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import p046LIIi.ILil;
import p185lil.C3711li11;
import p185lil.I1L11L;
import p185lil.IIiI;
import p185lil.IL11L;
import p185lil.ILLIi;
import p185lil.L11;
import p185lil.L1l;
import p185lil.LLL;
import p185lil.LlIl;
import p185lil.i1;
import p185lil.iI1iI;
import p185lil.iIilII1;
import p185lil.ili11;
import p185lil.lliiI1;
import p18811.IL;
import p234LI.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I1I extends IL1Iii {

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public boolean f19960LilI;

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public long f19961iL11ll;

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public IL1Iii[] f19962ii1;

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public long f19963iiLL;

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public int f19964iLl;

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public int f19965iIli1;

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public L11 f19966Lii;

    /* JADX INFO: renamed from: IliI, reason: collision with root package name */
    public static final i1[] f33734IliI = new i1[0];

    /* JADX INFO: renamed from: l11, reason: collision with root package name */
    public static final ili11[] f33736l11 = new ili11[0];

    /* JADX INFO: renamed from: IlILI, reason: collision with root package name */
    public static final C3711li11[] f33733IlILI = new C3711li11[0];

    /* JADX INFO: renamed from: i1iL1, reason: collision with root package name */
    public static final TypeReference[] f33735i1iL1 = new TypeReference[0];

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public static final ILL[] f19959IlLLl = new ILL[0];

    @Override // p259llii.IL1Iii
    public Object I1I(char[] cArr, int i, boolean z, Object obj, long[] jArr, long j) throws InvalidInputException {
        try {
            TypeReference lll2 = (TypeReference) obj;
            if (i > 0) {
                lll2 = obj instanceof ili11 ? new LLL(((ili11) obj).f32113LIL, i, (((long) lll2.f32219ilIlIiI) << 32) + ((long) lll2.f32218ILiL)) : new lliiI1((C3711li11) obj, i);
            }
            int i2 = lll2.f32218ILiL;
            if (i > 0) {
                i2 = (int) jArr[i - 1];
                if (z) {
                    lll2.f18149lILiL |= 16384;
                }
            }
            if (j >= 0) {
                i2 = (int) j;
            }
            return new IIiI(cArr, lll2.f32219ilIlIiI, i2, lll2);
        } catch (ClassCastException unused) {
            throw new InvalidInputException();
        }
    }

    public void LLL() {
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void mo16513LlLLL(int i, int i2) {
        this.f19965iIli1 = 0;
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object mo16519lLi1LL(Object obj, List list) throws InvalidInputException {
        boolean zI11li1;
        try {
            TypeReference i1l11l = (TypeReference) obj;
            int i = this.f19998l1L[0];
            if (i1l11l == null) {
                char[] cArrL1Lll = this.f199851.f20203iILLL1.l1Lll();
                IL11L il11lM16520lliiI1 = m16520lliiI1();
                if (il11lM16520lliiI1 != null) {
                    cArrL1Lll = il11lM16520lliiI1.f31977ii1IlLLL;
                }
                zI11li1 = ILil.I11li1(this.f33752lIlIl[i - 1], cArrL1Lll);
                i1l11l = new I1L11L(cArrL1Lll, this.f19968IL11L);
            } else if (i1l11l instanceof ili11) {
                zI11li1 = ILil.I11li1(this.f33752lIlIl[i - 1], ((ili11) i1l11l).f32113LIL);
            } else {
                if (!(i1l11l instanceof C3711li11)) {
                    throw new InvalidInputException();
                }
                char[][] cArr = ((C3711li11) i1l11l).f32033LIL;
                int i2 = i - 1;
                boolean zI11li12 = ILil.I11li1(this.f33752lIlIl[i2], cArr[cArr.length - 1]);
                if (zI11li12) {
                    boolean zI11li13 = true;
                    for (int i3 = 0; i3 < i2 && zI11li13; i3++) {
                        zI11li13 = ILil.I11li1(this.f33752lIlIl[i3], cArr[i3]);
                    }
                    if (!zI11li13) {
                        if (!this.f199861iIl) {
                            return null;
                        }
                        LlLI1 llLI1LILlIL = this.f199851.LILlIL();
                        long[] jArr = this.f19971LLil;
                        llLI1LILlIL.li1((int) (jArr[0] >>> 32), (int) jArr[i2], -1);
                        return null;
                    }
                }
                zI11li1 = zI11li12;
            }
            if (list == null) {
                if (!zI11li1) {
                    int i4 = i - 1;
                    ILLIi iLLIi = new ILLIi(this.f33752lIlIl[i4], this.f19971LLil[i4]);
                    iLLIi.f17902I1l = i1l11l;
                    iLLIi.f31991Il1 = this.f19983iLI;
                    iLLIi.f32218ILiL = this.f19980i1I1I1l.LlLI1();
                    return iLLIi;
                }
                LlIl llIl2 = new LlIl(this.f19971LLil[i - 1]);
                llIl2.f17814I1l = i1l11l;
                llIl2.f17888i1iIiI = this.f19983iLI;
                llIl2.f32218ILiL = this.f19980i1I1I1l.LlLI1();
                if (i == 1) {
                    llIl2.f32052Il1 = new char[][]{this.f33752lIlIl[0]};
                } else {
                    char[][] cArr2 = this.f33752lIlIl;
                    char[][] cArr3 = new char[i][];
                    llIl2.f32052Il1 = cArr3;
                    System.arraycopy(cArr2, 0, cArr3, 0, i);
                    llIl2.f32219ilIlIiI = (int) (this.f19971LLil[0] >>> 32);
                }
                llIl2.f32053lili = this.f19968IL11L;
                return llIl2;
            }
            IIiI[] iIiIArr = new IIiI[list.size()];
            list.toArray(iIiIArr);
            if (!zI11li1) {
                int i5 = i - 1;
                ILLIi iLLIi2 = new ILLIi(this.f33752lIlIl[i5], this.f19971LLil[i5], iIiIArr);
                iLLIi2.f17902I1l = i1l11l;
                iLLIi2.f31991Il1 = this.f19983iLI;
                iLLIi2.f32218ILiL = this.f19980i1I1I1l.LlLI1();
                return iLLIi2;
            }
            LlIl llIl3 = new LlIl(this.f19971LLil[i - 1]);
            llIl3.f17818iI1II = iIiIArr;
            llIl3.f17814I1l = i1l11l;
            llIl3.f17888i1iIiI = this.f19983iLI;
            llIl3.f32218ILiL = this.f19980i1I1I1l.LlLI1();
            if (i == 1) {
                llIl3.f32052Il1 = new char[][]{this.f33752lIlIl[0]};
            } else {
                char[][] cArr4 = this.f33752lIlIl;
                char[][] cArr5 = new char[i][];
                llIl3.f32052Il1 = cArr5;
                System.arraycopy(cArr4, 0, cArr5, 0, i);
                llIl3.f32219ilIlIiI = (int) (this.f19971LLil[0] >>> 32);
            }
            llIl3.f32053lili = this.f19968IL11L;
            return llIl3;
        } catch (ClassCastException unused) {
            throw new InvalidInputException();
        }
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean mo16522l(boolean z) {
        IL1Iii ili11Var = z ? new ili11(this.f33752lIlIl[1], this.f19971LLil[1], this.f33740L1ii1, this.f33746Li1l) : new i1(this.f33752lIlIl[0], this.f19971LLil[0], this.f33740L1ii1, this.f33746Li1l);
        if (this.f19989IiIi == -1) {
            llliI(ili11Var, true);
        } else {
            if (!z) {
                for (int i = 1; i <= this.f19989IiIi; i += 3) {
                    if (this.f33745Li[i] != 0) {
                        if (this.f199861iIl) {
                            this.f199851.LILlIL().ilLlL(this.f33740L1ii1, this.f33746Li1l);
                        }
                        int i2 = this.f19964iLl;
                        if (i2 == -1) {
                            this.f19962ii1 = new i1[10];
                        }
                        IL1Iii[] iL1IiiArr = this.f19962ii1;
                        int length = iL1IiiArr.length;
                        int i3 = i2 + 1;
                        this.f19964iLl = i3;
                        if (i3 >= length) {
                            i1[] i1VarArr = new i1[length + 10];
                            this.f19962ii1 = i1VarArr;
                            System.arraycopy(iL1IiiArr, 0, i1VarArr, 0, length);
                        }
                        this.f19962ii1[this.f19964iLl] = ili11Var;
                        return false;
                    }
                }
            }
            int i4 = this.f19989IiIi % 3;
            if (i4 == 0) {
                llliI(ili11Var, false);
            } else {
                if (i4 != 2) {
                    return false;
                }
                llliI(ili11Var, true);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean m16508I1L11L() {
        if (this.f19978iil1 == null) {
            this.f19978iil1 = m16509IIiI();
            return true;
        }
        if (!this.f199861iIl) {
            return false;
        }
        this.f199851.LILlIL().iI1ILI(this.f19980i1I1I1l.iIi1(), this.f19980i1I1I1l.LlLI1());
        return false;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Object m16509IIiI() {
        return new iIilII1(this.f19980i1I1I1l.iIi1(), this.f19980i1I1I1l.LlLI1());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX INFO: renamed from: ILL丨Ii */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1632ILLIi() {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.I1I.mo1632ILLIi():void");
    }

    @Override // p259llii.IL1Iii
    public Object Ilil(Object obj) throws InvalidInputException {
        try {
            TypeReference i1l11l = (TypeReference) obj;
            if (i1l11l == null) {
                i1l11l = new I1L11L(this.f199851.f20203iILLL1.l1Lll(), this.f19968IL11L);
            }
            iI1iI ii1ii = new iI1iI(this.f33752lIlIl[0], this.f19971LLil[0]);
            ii1ii.f17970I1l = i1l11l;
            ii1ii.f17894Lii = this.f33740L1ii1;
            ii1ii.f32056Ll11LL11 = this.f33746Li1l;
            ii1ii.f32057l1LIiIl = this.f19983iLI;
            return ii1ii;
        } catch (ClassCastException unused) {
            throw new InvalidInputException();
        }
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object mo16510IiL(int i) {
        int i2 = this.f19998l1L[this.f19994iIIi1];
        if (i2 == 1) {
            char[][] cArr = this.f33752lIlIl;
            int i3 = this.f33743LIiiILi;
            return new ili11(cArr[i3], this.f19971LLil[i3], this.f33740L1ii1, this.f33746Li1l);
        }
        if (i2 <= 1) {
            return null;
        }
        char[][] cArr2 = new char[i2][];
        System.arraycopy(this.f33752lIlIl, (this.f33743LIiiILi - i2) + 1, cArr2, 0, i2);
        long[] jArr = new long[i2];
        System.arraycopy(this.f19971LLil, (this.f33743LIiiILi - i2) + 1, jArr, 0, i2);
        return new C3711li11(cArr2, jArr, this.f33740L1ii1, this.f33746Li1l);
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void mo16511LIll() {
        int i;
        int i2 = this.f19965iIli1;
        if (i2 != 0) {
            if (i2 == 2 || i2 == 4) {
                if (!this.f19987IL1iLI) {
                    long[] jArr = this.f19971LLil;
                    this.f199851.LILlIL().LI((int) (jArr[0] >>> 32), (int) jArr[this.f33743LIiiILi], this.f199851.f33887iIilII1);
                }
            } else if (!this.f19987IL1iLI) {
                this.f199851.LILlIL().m15994LllI(IL.f33759I1[this.f19965iIli1], this.f33740L1ii1, this.f33746Li1l, this.f199851.f33887iIilII1);
            }
        }
        this.f19965iIli1 = 0;
        long[] jArr2 = this.f33751lI1I1;
        if (jArr2 != null && (i = this.f33754li) != jArr2.length) {
            long[] jArr3 = new long[i];
            this.f33751lI1I1 = jArr3;
            System.arraycopy(jArr2, 0, jArr3, 0, i);
        }
        L11 l112 = this.f19966Lii;
        l112.f32010LIL = this.f33751lI1I1;
        long j = this.f19963iiLL;
        if (j == -1) {
            j = this.f19961iL11ll;
        }
        l112.f17859Ill = j;
        Object obj = this.f19978iil1;
        if (obj != null) {
            l112.f32011LlIILI = (iIilII1) obj;
        }
        int i3 = this.f19964iLl;
        if (i3 >= 0) {
            i1[] i1VarArr = new i1[i3 + 1];
            l112.f17860i1i = i1VarArr;
            System.arraycopy(this.f19962ii1, 0, i1VarArr, 0, i3 + 1);
        }
        L11 l113 = this.f19966Lii;
        int i4 = this.f19970LIIlL;
        l113.f17858I1l = i4 >= 0 ? new L1l[i4 + 1] : f33733IlILI;
        for (int i5 = 0; i5 <= this.f19970LIIlL; i5++) {
            this.f19966Lii.f17858I1l[i5] = (L1l) this.f19969IliLL1i[i5];
        }
        L11 l114 = this.f19966Lii;
        int i6 = this.f19992L;
        l114.f17861iI1II = i6 >= 0 ? new L1l[i6 + 1] : f33733IlILI;
        for (int i7 = 0; i7 <= this.f19992L; i7++) {
            this.f19966Lii.f17861iI1II[i7] = (L1l) this.f19981i1lL1l[i7];
        }
        if (this.f19989IiIi == -1) {
            return;
        }
        int[] iArr = new int[3];
        for (int i8 = 0; i8 <= this.f19989IiIi; i8++) {
            int i9 = i8 % 3;
            iArr[i9] = iArr[i9] + this.f33745Li[i8];
        }
        L11 l115 = this.f19966Lii;
        int i10 = iArr[2];
        l115.f32012ii1IlLLL = i10 > 0 ? new ILL[i10] : f19959IlLLl;
        int i11 = iArr[1];
        l115.f32009LIIiL = i11 > 0 ? new TypeReference[i11] : f33735i1iL1;
        int i12 = iArr[0];
        l115.f32008I1LI11 = i12 > 0 ? new i1[i12] : f33734IliI;
        l115.f32013liliiL1 = i12 > 0 ? new ili11[i12] : f33736l11;
        int i13 = i12;
        while (true) {
            int i14 = this.f19989IiIi;
            if (i14 < 0) {
                break;
            }
            int i15 = i14 % 3;
            if (i15 == 0) {
                int[] iArr2 = this.f33745Li;
                this.f19989IiIi = i14 - 1;
                int i16 = iArr2[i14];
                for (int i17 = 0; i17 < i16; i17++) {
                    Object[] objArr = this.f33748Lli;
                    int i18 = this.f19991IlL1ll1;
                    this.f19991IlL1ll1 = i18 - 1;
                    ILL ill = (ILL) objArr[i18];
                    if (ill instanceof i1) {
                        i12--;
                        this.f19966Lii.f32008I1LI11[i12] = (i1) ill;
                    } else if (ill instanceof ili11) {
                        i13--;
                        this.f19966Lii.f32013liliiL1[i13] = (ili11) ill;
                    }
                }
            } else if (i15 == 1) {
                int[] iArr3 = this.f33745Li;
                this.f19989IiIi = i14 - 1;
                int i19 = iArr3[i14];
                for (int i20 = 0; i20 < i19; i20++) {
                    TypeReference[] typeReferenceArr = this.f19966Lii.f32009LIIiL;
                    int i21 = iArr[i15] - 1;
                    iArr[i15] = i21;
                    Object[] objArr2 = this.f33748Lli;
                    int i22 = this.f19991IlL1ll1;
                    this.f19991IlL1ll1 = i22 - 1;
                    typeReferenceArr[i21] = (TypeReference) objArr2[i22];
                }
            } else if (i15 == 2) {
                int[] iArr4 = this.f33745Li;
                this.f19989IiIi = i14 - 1;
                int i23 = iArr4[i14];
                for (int i24 = 0; i24 < i23; i24++) {
                    ILL[] illArr = this.f19966Lii.f32012ii1IlLLL;
                    int i25 = iArr[i15] - 1;
                    iArr[i15] = i25;
                    Object[] objArr3 = this.f33748Lli;
                    int i26 = this.f19991IlL1ll1;
                    this.f19991IlL1ll1 = i26 - 1;
                    illArr[i25] = (ILL) objArr3[i26];
                }
            }
        }
        if (i12 == 0) {
            this.f19966Lii.f32013liliiL1 = null;
            return;
        }
        if (i13 == 0) {
            this.f19966Lii.f32008I1LI11 = null;
            return;
        }
        int i27 = iArr[0];
        L11 l116 = this.f19966Lii;
        i1[] i1VarArr2 = l116.f32008I1LI11;
        int i28 = i27 - i12;
        i1[] i1VarArr3 = new i1[i28];
        l116.f32008I1LI11 = i1VarArr3;
        System.arraycopy(i1VarArr2, i12, i1VarArr3, 0, i28);
        L11 l117 = this.f19966Lii;
        ili11[] ili11VarArr = l117.f32013liliiL1;
        int i29 = i27 - i13;
        ili11[] ili11VarArr2 = new ili11[i29];
        l117.f32013liliiL1 = ili11VarArr2;
        System.arraycopy(ili11VarArr, i13, ili11VarArr2, 0, i29);
    }

    /* JADX INFO: renamed from: LlIl丨 */
    public boolean mo1633LlIl(int i) {
        int i2;
        L111 l111 = this.f199851.f33865IL1Iii;
        this.f33749iIlL1 = l111.f20105lL[i];
        this.f19988ILI = l111.f33803I11li1[i] - 1;
        this.f19977iLiLI = l111.f33802I11L[i];
        this.f19963iiLL = -1L;
        this.f19961iL11ll = -1L;
        this.f19965iIli1 = 0;
        if (this.f33739ILI1Ll) {
            this.f19966Lii = new L11(this.f33749iIlL1, this.f19988ILI);
        } else if (this.f19984l) {
            L11 l112 = new L11(this.f33749iIlL1, this.f19988ILI);
            this.f19966Lii = l112;
            l112.f18149lILiL &= -65537;
        } else {
            this.f19966Lii = null;
        }
        if (this.f19977iLiLI == 0 && ((i2 = this.f33750lI11lLL & 255) == 1 || i2 == 16)) {
            return false;
        }
        try {
            char[] cArr = this.f199851.f33865IL1Iii.f33814LlLI1;
            this.f19976iI1LI = cArr;
            this.f19980i1I1I1l.m16580i1I1I1l(cArr);
            if (this.f33739ILI1Ll) {
                L111 l1112 = this.f19980i1I1I1l;
                L111 l1113 = this.f199851.f33865IL1Iii;
                int[] iArr = l1113.f20085L1l;
                l1112.f20085L1l = iArr;
                l1112.f20103iILLl = l1113.f20103iILLl;
                this.f19967I11IIi = iArr;
                IL1Iii();
                this.f19976iI1LI = null;
                this.f19980i1I1I1l.m16580i1I1I1l(null);
                return this.f19990IillIi;
            }
            L111 l1114 = this.f199851.f33865IL1Iii;
            int iLil = llI.Lil(this.f33749iIlL1, l1114.f20085L1l, 0, l1114.f20103iILLl);
            int iLil2 = llI.Lil(this.f19988ILI, l1114.f20085L1l, 0, l1114.f20103iILLl);
            this.f19995ili = this.f33749iIlL1 + 3;
            this.f19990IillIi = false;
            int i3 = iLil;
            while (i3 <= iLil2) {
                this.f19995ili = i3 == iLil ? this.f33749iIlL1 + 3 : this.f199851.f33865IL1Iii.I11L(i3);
                this.f19973Li1IL1 = i3 == iLil2 ? this.f19988ILI - 2 : this.f199851.f33865IL1Iii.I11li1(i3);
                while (true) {
                    if (this.f19995ili < this.f19973Li1IL1) {
                        char cLL1IL = LL1IL();
                        if (cLL1IL != '\t' && cLL1IL != '\n' && cLL1IL != '\f' && cLL1IL != '\r' && cLL1IL != ' ' && cLL1IL != '*') {
                            if (cLL1IL == '@') {
                                mo1632ILLIi();
                            }
                        }
                    }
                }
                i3++;
            }
            return this.f19990IillIi;
        } finally {
            this.f19976iI1LI = null;
            this.f19980i1I1I1l.m16580i1I1I1l(null);
        }
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void mo16512L1l() {
        ((iIilII1) this.f19978iil1).f18149lILiL &= -262145;
    }

    public boolean i1(Object obj) {
        int i = this.f19970LIIlL;
        if (i == -1) {
            this.f19969IliLL1i = new TypeReference[10];
        }
        TypeReference[] typeReferenceArr = this.f19969IliLL1i;
        int length = typeReferenceArr.length;
        int i2 = i + 1;
        this.f19970LIIlL = i2;
        if (i2 >= length) {
            TypeReference[] typeReferenceArr2 = new TypeReference[length + 10];
            this.f19969IliLL1i = typeReferenceArr2;
            System.arraycopy(typeReferenceArr, 0, typeReferenceArr2, 0, length);
        }
        this.f19969IliLL1i[this.f19970LIIlL] = (TypeReference) obj;
        return true;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean m16514iI1iI() {
        Object objM16533lIlii;
        int i = this.f19980i1I1I1l.f20104il;
        try {
            objM16533lIlii = m16533lIlii(true);
        } catch (InvalidInputException unused) {
            if (this.f199861iIl) {
                this.f199851.LILlIL().m16181LI(i, ILL());
            }
        }
        if (this.f19996li1Ii1i) {
            return false;
        }
        if (objM16533lIlii != null) {
            return iIilII1(objM16533lIlii);
        }
        if (this.f199861iIl) {
            this.f199851.LILlIL().m15974Lli1l(this.f33740L1ii1, this.f33746Li1l, this.f199851.f33887iIilII1);
        }
        return false;
    }

    public boolean iIilII1(Object obj) {
        int i = this.f19992L;
        if (i == -1) {
            this.f19981i1lL1l = new TypeReference[10];
        }
        TypeReference[] typeReferenceArr = this.f19981i1lL1l;
        int length = typeReferenceArr.length;
        int i2 = i + 1;
        this.f19992L = i2;
        if (i2 >= length) {
            TypeReference[] typeReferenceArr2 = new TypeReference[length + 10];
            this.f19981i1lL1l = typeReferenceArr2;
            System.arraycopy(typeReferenceArr, 0, typeReferenceArr2, 0, length);
        }
        this.f19981i1lL1l[this.f19992L] = (TypeReference) obj;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:263:0x03f6  */
    @Override // p259llii.IL1Iii
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean iIlLiL(int r17) {
        /*
            Method dump skipped, instruction units count: 1142
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.I1I.iIlLiL(int):boolean");
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void mo16515iILLL1() {
        this.f19983iLI = 100;
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void mo16516l1IIi1(int i) {
        if (this.f19965iIli1 != 0) {
            this.f199851.LILlIL().m15994LllI(IL.f33759I1[this.f19965iIli1], this.f33740L1ii1, this.f33746Li1l, this.f199851.f33887iIilII1);
            this.f19965iIli1 = 0;
        }
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean mo16517lIII(Object obj) {
        int i = this.f19989IiIi;
        if (i == -1) {
            llliI(null, true);
            llliI(obj, true);
        } else {
            int i2 = i % 3;
            if (i2 == 0) {
                llliI(obj, true);
            } else if (i2 == 1) {
                llliI(obj, false);
            } else {
                if (i2 != 2) {
                    return false;
                }
                llliI(null, true);
                llliI(obj, true);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public IL11L m16520lliiI1() {
        for (int i = this.f199851.f33869Ilil; i >= 0; i--) {
            IL1Iii iL1Iii = this.f199851.f20220lLi1LL[i];
            if (iL1Iii instanceof IL11L) {
                IL11L il11l = (IL11L) iL1Iii;
                if (il11l.f17839II == 0) {
                    return il11l;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean m16521li11() {
        Object objM16533lIlii;
        int i = this.f19980i1I1I1l.f20104il;
        try {
            objM16533lIlii = m16533lIlii(true);
        } catch (InvalidInputException unused) {
            if (this.f199861iIl) {
                this.f199851.LILlIL().m16107ll1IL1(i, ILL());
            }
        }
        if (this.f19996li1Ii1i) {
            return false;
        }
        if (objM16533lIlii != null) {
            return i1(objM16533lIlii);
        }
        if (this.f199861iIl) {
            this.f199851.LILlIL().m16050i1(this.f33740L1ii1, this.f33746Li1l, this.f199851.f33887iIilII1);
        }
        return false;
    }

    @Override // p259llii.IL1Iii
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("check javadoc: ");
        stringBuffer.append(this.f33739ILI1Ll);
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        stringBuffer.append("javadoc: ");
        stringBuffer.append(this.f19966Lii);
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        stringBuffer.append(super.toString());
        return stringBuffer.toString();
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean mo165231(Object obj) {
        int i = this.f19989IiIi;
        if (i == -1) {
            llliI(null, true);
            llliI(null, true);
            llliI(obj, true);
        } else {
            int i2 = i % 3;
            if (i2 == 0) {
                llliI(null, true);
                llliI(obj, true);
            } else if (i2 == 1) {
                llliI(obj, true);
            } else {
                if (i2 != 2) {
                    return false;
                }
                llliI(obj, false);
            }
        }
        return true;
    }

    public I1I(iILLL1 iilll1) {
        IL il2;
        super(iilll1);
        this.f19964iLl = -1;
        this.f19960LilI = true;
        this.f33750lI11lLL = 513;
        if (iilll1 != null && (il2 = iilll1.f33870L1iI1) != null) {
            this.f19984l = il2.f19129li11;
        }
    }

    @Override // p259llii.IL1Iii
    public boolean I11li1() {
        int i;
        boolean zI11li1 = super.I11li1();
        if (zI11li1 && this.f199861iIl) {
            i = 4;
        } else {
            i = 0;
        }
        this.f19965iIli1 = i;
        return zI11li1;
    }

    @Override // p259llii.IL1Iii
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean mo16518llL1ii() {
        int i;
        boolean zMo16518llL1ii = super.mo16518llL1ii();
        if (zMo16518llL1ii && this.f199861iIl) {
            i = 2;
        } else {
            i = 0;
        }
        this.f19965iIli1 = i;
        return zMo16518llL1ii;
    }
}
