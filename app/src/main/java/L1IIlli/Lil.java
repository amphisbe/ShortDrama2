package L1IIlli;

import Il1iLLi.C1187il;
import L1IIlli.lIiI;
import LlIII.L11I;
import java.util.ArrayList;
import java.util.Map;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p185lil.C3706ILl;
import p185lil.C3710lL;
import p185lil.C3712i;
import p185lil.IIi;
import p185lil.IL11L;
import p185lil.IiL;
import p185lil.L111;
import p185lil.L1iI1;
import p185lil.LIll;
import p185lil.LL1IL;
import p185lil.Ll1;
import p185lil.iILiiLl;
import p185lil.iILilI;
import p185lil.iIl1il;
import p185lil.iIlLiL;
import p185lil.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public char[][] f22104I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lIiI f22105IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f22106ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f22107Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char[][] f1018IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Map f1019IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1020L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public L11I f1021iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1Iii f1022lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f1023il;

    public class IL1Iii extends L1IIlli.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public IIi f22109IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ArrayList f22110ILil;

        public IL1Iii() {
        }

        @Override // L1IIlli.IL1Iii
        public boolean Ll11(IL11L il11l, C1187il c1187il) {
            Lil.this.ILL(il11l, true, m1583Lii(), this.f22109IL1Iii);
            return false;
        }

        public void Ll11LL11() {
            this.f22110ILil.remove(r0.size() - 1);
        }

        public void l1LIiIl(IL11L il11l) {
            if (this.f22110ILil == null) {
                this.f22110ILil = new ArrayList();
            }
            this.f22110ILil.add(il11l);
        }

        /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
        public IL11L m1583Lii() {
            int size;
            ArrayList arrayList = this.f22110ILil;
            if (arrayList == null || (size = arrayList.size()) == 0) {
                return null;
            }
            return (IL11L) this.f22110ILil.get(size - 1);
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: 丨l丨l */
        public boolean mo1475ll(IL11L il11l, IL il2) {
            Lil.this.ILL(il11l, true, m1583Lii(), this.f22109IL1Iii);
            return false;
        }
    }

    public Object[][] ILil(org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr) {
        int length = i1iArr.length;
        char[][] cArr = new char[length][];
        char[][] cArr2 = new char[length][];
        lIiI.lLi1LL[] lli1llArr = new lIiI.lLi1LL[length];
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I i1i = i1iArr[i];
            cArr[i] = p046LIIi.ILil.Lil(i1i.f17850Ill.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
            char[] cArr3 = i1i.f17851i1i;
            cArr2[i] = cArr3;
            lIiI.lLi1LL lli1ll = new lIiI.lLi1LL();
            lli1ll.f22148ILil = i1i.f31993LIIiL;
            lli1ll.f22146I1I = i1i.f31997liliiL1;
            lli1ll.f1064IL = i1i.f32219ilIlIiI;
            lli1ll.f22149Ilil = i1i.f32218ILiL;
            lli1ll.f22147IL1Iii = i1i.f17849I1l;
            lli1ll.f1065lLi1LL = cArr3;
            lli1llArr[i] = lli1ll;
        }
        return new Object[][]{lli1llArr, new char[][][]{cArr, cArr2}};
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m1574IiL(Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (p046LIIi.ILil.I11li1(annotation.f18144i1i.Ili(), TypeConstants.f18552iIli1[2])) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LlLI1() {
        this.f22104I1I = new char[4][];
        this.f1018IL = new char[4][];
        this.f22107Ilil = 0;
        this.f1021iILLL1 = null;
    }

    public static void Lil(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii[] iL1IiiArr, int i, int i2) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii2 = iL1IiiArr[((i2 - i) / 2) + i];
        int i3 = i;
        int i4 = i2;
        while (true) {
            if (iL1IiiArr[i3].f32219ilIlIiI >= iL1Iii2.f32219ilIlIiI) {
                while (true) {
                    int i5 = iL1Iii2.f32219ilIlIiI;
                    iL1Iii = iL1IiiArr[i4];
                    if (i5 >= iL1Iii.f32219ilIlIiI) {
                        break;
                    } else {
                        i4--;
                    }
                }
                if (i3 <= i4) {
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii3 = iL1IiiArr[i3];
                    iL1IiiArr[i3] = iL1Iii;
                    iL1IiiArr[i4] = iL1Iii3;
                    i3++;
                    i4--;
                }
                if (i3 > i4) {
                    break;
                }
            } else {
                i3++;
            }
        }
        if (i < i4) {
            Lil(iL1IiiArr, i, i4);
        }
        if (i3 < i2) {
            Lil(iL1IiiArr, i3, i2);
        }
    }

    public char[][] I1I(IL11L il11l) {
        char[][] cArr;
        int length;
        iILiiLl iiliill;
        TypeReference typeReference;
        TypeReference[] typeReferenceArr = il11l.f17834iI1II;
        if (typeReferenceArr != null) {
            length = typeReferenceArr.length;
            cArr = new char[length][];
        } else if ((il11l.f18149lILiL & 512) == 0 || (iiliill = il11l.f31981lili) == null || (typeReference = iiliill.f17814I1l) == null) {
            cArr = null;
            length = 0;
        } else {
            TypeReference[] typeReferenceArr2 = {typeReference};
            cArr = new char[1][];
            length = 1;
            typeReferenceArr = typeReferenceArr2;
        }
        if (typeReferenceArr != null) {
            for (int i = 0; i < length; i++) {
                cArr[i] = p046LIIi.ILil.Lil(typeReferenceArr[i].LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
            }
        }
        return cArr;
    }

    public final void IL1Iii(L1iI1 l1iI1, lIiI.I1I i1i) {
        int i = l1iI1.f32017LIL;
        if (i > 0) {
            lIiI.iILLL1[] iilll1Arr = new lIiI.iILLL1[i];
            for (int i2 = 0; i2 < l1iI1.f32017LIL; i2++) {
                lIiI.iILLL1 iilll1 = new lIiI.iILLL1();
                iilll1.f22144IL1Iii = p046LIIi.ILil.Lil(l1iI1.f32027liliiL1[i2].f32100LlIILI.f32096I1LI11, FilenameUtils.EXTENSION_SEPARATOR);
                iilll1.f22145ILil = l1iI1.f32027liliiL1[i2].f17941I1l;
                iilll1Arr[i2] = iilll1;
            }
            i1i.f1034iILLL1 = iilll1Arr;
        }
        int i3 = l1iI1.f17867iI1II;
        if (i3 > 0) {
            lIiI.IL[] ilArr = new lIiI.IL[i3];
            for (int i4 = 0; i4 < l1iI1.f17867iI1II; i4++) {
                lIiI.IL il2 = new lIiI.IL();
                L111 l111 = l1iI1.f32014I1LI11[i4];
                il2.f22133IL1Iii = l111.f17876I1l;
                C3710lL[] c3710lLArr = l111.f32032ii1IlLLL;
                if (c3710lLArr == null) {
                    il2.f22134ILil = p046LIIi.ILil.f22452ILil;
                } else {
                    il2.f22134ILil = new char[c3710lLArr.length][];
                    int i5 = 0;
                    while (true) {
                        char[][] cArr = il2.f22134ILil;
                        if (i5 >= cArr.length) {
                            break;
                        }
                        cArr[i5] = p046LIIi.ILil.Lil(l111.f32032ii1IlLLL[i5].f32096I1LI11, FilenameUtils.EXTENSION_SEPARATOR);
                        i5++;
                    }
                }
                ilArr[i4] = il2;
            }
            i1i.f1031IiL = ilArr;
        }
        int i6 = l1iI1.f17864Ill;
        if (i6 > 0) {
            lIiI.IiL[] iiLArr = new lIiI.IiL[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                lIiI.IiL iiL = new lIiI.IiL();
                iiL.f22135IL1Iii = p046LIIi.ILil.Lil(l1iI1.f32021LlIILI[i7].f32060LlIILI.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
                iiL.f22136ILil = new char[l1iI1.f32021LlIILI[i7].f32061ii1IlLLL.length][];
                int i8 = 0;
                while (true) {
                    char[][] cArr2 = iiL.f22136ILil;
                    if (i8 >= cArr2.length) {
                        break;
                    }
                    cArr2[i8] = p046LIIi.ILil.Lil(l1iI1.f32021LlIILI[i7].f32061ii1IlLLL[i8].LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
                    i8++;
                }
                iiLArr[i7] = iiL;
            }
            i1i.f1033L11I = iiLArr;
        }
        int i9 = l1iI1.f17866i1i;
        if (i9 > 0) {
            char[][] cArr3 = new char[i9][];
            for (int i10 = 0; i10 < i9; i10++) {
                cArr3[i10] = p046LIIi.ILil.Lil(l1iI1.f32016LIIiL[i10].f32046LlIILI.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
            }
            i1i.f22116ILL = cArr3;
        }
        int i11 = l1iI1.f17870I1IlL;
        if (i11 > 0) {
            lIiI.IL[] ilArr2 = new lIiI.IL[i11];
            for (int i12 = 0; i12 < l1iI1.f17870I1IlL; i12++) {
                lIiI.IL il3 = new lIiI.IL();
                iIl1il iil1il = l1iI1.f32023ii1IlLLL[i12];
                il3.f22133IL1Iii = iil1il.f17876I1l;
                C3710lL[] c3710lLArr2 = iil1il.f32032ii1IlLLL;
                if (c3710lLArr2 == null) {
                    il3.f22134ILil = p046LIIi.ILil.f22452ILil;
                } else {
                    il3.f22134ILil = new char[c3710lLArr2.length][];
                    int i13 = 0;
                    while (true) {
                        char[][] cArr4 = il3.f22134ILil;
                        if (i13 >= cArr4.length) {
                            break;
                        }
                        cArr4[i13] = p046LIIi.ILil.Lil(iil1il.f32032ii1IlLLL[i13].f32096I1LI11, FilenameUtils.EXTENSION_SEPARATOR);
                        i13++;
                    }
                }
                ilArr2[i12] = il3;
            }
            i1i.f1037il = ilArr2;
        }
    }

    public void ILL(IL11L il11l, boolean z, IL11L il11l2, IIi iIi) {
        boolean z2;
        C3733ILl[] c3733ILlArr;
        int i;
        C3733ILl c3733ILl;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil;
        int i2;
        IL11L il11l3;
        boolean z3;
        char[] cArrM1573IL;
        boolean z4;
        if (p046LIIi.ILil.I11li1(TypeConstants.f32527LiiLIiIL, il11l.f31977ii1IlLLL)) {
            return;
        }
        boolean z5 = this.f1020L11I <= il11l.f17830ILi && this.f1023il >= il11l.f17835lilIL;
        C3733ILl[] c3733ILlArr2 = il11l.f31971LIL;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil[] iLilArr = il11l.f17833i1i;
        IL11L[] il11lArr = il11l.f17831Ill;
        int length = c3733ILlArr2 == null ? 0 : c3733ILlArr2.length;
        int length2 = iLilArr == null ? 0 : iLilArr.length;
        int length3 = il11lArr == null ? 0 : il11lArr.length;
        if (z) {
            char[][] cArrI1I = I1I(il11l);
            int iLi1l = IL11L.Li1l(il11l.f31968I1LI11);
            char[] cArr = TypeConstants.f18559lL;
            lIiI.L11I l11i = new lIiI.L11I();
            l11i.f22138IL1Iii = (il11l.f18149lILiL & 1048576) != 0;
            if (z5) {
                int i3 = il11l.f31968I1LI11;
                boolean z6 = (i3 & 1048576) != 0 || m1574IiL(il11l.f31975LlIILI);
                z2 = z5;
                iILiiLl iiliill = il11l.f31981lili;
                boolean z7 = (iiliill == null || iiliill.f31965l11IL == null) ? false : true;
                if (z7) {
                    i3 |= 16384;
                    z3 = z7;
                    cArrM1573IL = il11l2.f31977ii1IlLLL;
                } else {
                    z3 = z7;
                    cArrM1573IL = m1573IL(il11l);
                }
                c3733ILlArr = c3733ILlArr2;
                iILiiLl iiliill2 = il11l.f31981lili;
                if (iiliill2 == null) {
                    z4 = z6;
                    l11i.f22140ILil = il11l.f17830ILi;
                } else {
                    z4 = z6;
                    if (z3) {
                        l11i.f22140ILil = iiliill2.f31965l11IL.f32219ilIlIiI;
                    } else {
                        l11i.f22140ILil = iiliill2.f32219ilIlIiI;
                    }
                }
                int i4 = 65535 & i3;
                if (z4) {
                    i4 |= 1048576;
                }
                l11i.f22137I1I = i4;
                l11i.f1056IL = il11l.f31977ii1IlLLL;
                l11i.f22141Ilil = z3 ? iiliill2.f31965l11IL.f32219ilIlIiI : il11l.f32219ilIlIiI;
                l11i.f1062lLi1LL = m1580llL1ii(il11l);
                l11i.f1060iILLL1 = cArrM1573IL;
                l11i.f1057IiL = cArrI1I;
                l11i.f1059L11I = m1577iILLL1(il11l.f31978iii);
                l11i.f1063il = (char[][]) this.f1019IiL.get(il11l);
                l11i.f22139ILL = il11l.L1ii1();
                iILiiLl iiliill3 = il11l.f31981lili;
                l11i.f1058Ll1 = (iiliill3 == null || iiliill3.f17924i1iIiI == null) ? false : true;
                l11i.f1061lIiI = il11l.f31975LlIILI;
                l11i.f1055ILl = IiL.ILil(il11l);
                l11i.f22142Lil = il11l;
                this.f22105IL1Iii.mo1624lIiI(l11i);
                if (iLi1l != 1) {
                    if (iLi1l != 2) {
                        if (iLi1l == 3) {
                            cArr = TypeConstants.f32472I11L;
                        } else if (iLi1l == 4) {
                            cArr = TypeConstants.f32576llliI;
                        }
                    }
                } else if (cArrM1573IL != null) {
                    cArr = cArrM1573IL;
                }
            } else {
                z2 = z5;
                c3733ILlArr = c3733ILlArr2;
            }
            int i5 = this.f22107Ilil;
            char[][] cArr2 = this.f22104I1I;
            if (i5 == cArr2.length) {
                char[][] cArr3 = new char[i5 * 2][];
                this.f22104I1I = cArr3;
                i = 0;
                System.arraycopy(cArr2, 0, cArr3, 0, i5);
                char[][] cArr4 = this.f1018IL;
                int i6 = this.f22107Ilil;
                char[][] cArr5 = new char[i6 * 2][];
                this.f1018IL = cArr5;
                System.arraycopy(cArr4, 0, cArr5, 0, i6);
            } else {
                i = 0;
            }
            char[][] cArr6 = this.f22104I1I;
            int i7 = this.f22107Ilil;
            cArr6[i7] = il11l.f31977ii1IlLLL;
            char[][] cArr7 = this.f1018IL;
            this.f22107Ilil = i7 + 1;
            cArr7[i7] = cArr;
        } else {
            z2 = z5;
            c3733ILlArr = c3733ILlArr2;
            i = 0;
        }
        int i8 = i;
        int i9 = i8;
        int i10 = i9;
        while (true) {
            if (i8 >= length && i9 >= length3 && i10 >= length2) {
                break;
            }
            int i11 = Integer.MAX_VALUE;
            byte b = -1;
            if (i8 < length) {
                c3733ILl = c3733ILlArr[i8];
                int i12 = c3733ILl.f31993LIIiL;
                if (i12 < Integer.MAX_VALUE) {
                    i11 = i12;
                    b = 0;
                }
            } else {
                c3733ILl = null;
            }
            if (i10 < length2) {
                iLil = iLilArr[i10];
                int i13 = iLil.f32226LIIiL;
                if (i13 < i11) {
                    i11 = i13;
                    b = 1;
                }
            } else {
                iLil = null;
            }
            if (i9 < length3) {
                il11l3 = il11lArr[i9];
                i2 = i8;
                if (il11l3.f17830ILi < i11) {
                    b = 2;
                }
            } else {
                i2 = i8;
                il11l3 = null;
            }
            if (b != 0) {
                if (b == 1) {
                    i10++;
                    m1575Ll1(iLil, il11l, iIi);
                } else if (b == 2) {
                    i9++;
                    ILL(il11l3, true, null, iIi);
                }
                i8 = i2;
            } else {
                m1572ILl(c3733ILl, il11l);
                i8 = i2 + 1;
            }
        }
        if (z) {
            if (z2) {
                this.f22105IL1Iii.I11L(il11l.f17835lilIL);
            }
            this.f22107Ilil--;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1572ILl(C3733ILl c3733ILl, IL11L il11l) {
        char[] cArrLil;
        boolean z = this.f1020L11I <= c3733ILl.f31993LIIiL && this.f1023il >= c3733ILl.f31997liliiL1;
        int iMo14089l = c3733ILl.mo14089l();
        if (iMo14089l != 1) {
            if (iMo14089l == 2) {
                if (z) {
                    this.f22105IL1Iii.mo1619IL(c3733ILl.f31993LIIiL, c3733ILl.f17849I1l);
                }
                m1579lIlii((LIll) c3733ILl);
                if (z) {
                    this.f22105IL1Iii.mo16311(c3733ILl.f31997liliiL1);
                    return;
                }
                return;
            }
            if (iMo14089l != 3) {
                return;
            }
            if (this.f22106ILil) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = c3733ILl.f31996ii1IlLLL;
                if (ill instanceof p185lil.I1I) {
                    p185lil.I1I i1i = (p185lil.I1I) ill;
                    lIiI liii = this.f22105IL1Iii;
                    char[] cArr = il11l.f31977ii1IlLLL;
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = i1i.f17818iI1II;
                    liii.ILil(cArr, illArr == null ? 0 : illArr.length, i1i.f32219ilIlIiI);
                }
            }
        }
        int iIL1Iii = this.f1021iILLL1.IL1Iii(c3733ILl);
        int i = -1;
        if (iIL1Iii == -1) {
            iIL1Iii = c3733ILl.f31997liliiL1;
        }
        if (z) {
            int i2 = c3733ILl.f17849I1l;
            boolean z2 = (i2 & 1048576) != 0 || m1574IiL(c3733ILl.f31994LIL);
            TypeReference typeReference = c3733ILl.f17850Ill;
            if (typeReference == null) {
                cArrLil = il11l.f31977ii1IlLLL;
                i2 |= 16384;
            } else {
                cArrLil = p046LIIi.ILil.Lil(typeReference.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
            }
            lIiI.IL1Iii iL1Iii = new lIiI.IL1Iii();
            iL1Iii.f22120IL1Iii = (c3733ILl.f18149lILiL & 1048576) != 0;
            iL1Iii.f22121ILil = c3733ILl.f31993LIIiL;
            iL1Iii.f22122Ilil = c3733ILl.f17851i1i;
            int i3 = 65535 & i2;
            if (z2) {
                i3 |= 1048576;
            }
            iL1Iii.f22119I1I = i3;
            iL1Iii.f1038IL = cArrLil;
            iL1Iii.f1042lLi1LL = c3733ILl.f32219ilIlIiI;
            iL1Iii.f1041iILLL1 = c3733ILl.f32218ILiL;
            iL1Iii.f1039IiL = (char[][]) this.f1019IiL.get(c3733ILl);
            iL1Iii.f1040L11I = c3733ILl.f31994LIL;
            iL1Iii.f1043il = c3733ILl;
            this.f22105IL1Iii.ILL(iL1Iii);
        }
        iIlLiL(c3733ILl, il11l);
        if (z) {
            lIiI liii2 = this.f22105IL1Iii;
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2 = c3733ILl.f31996ii1IlLLL;
            if (ill2 != null && !(ill2 instanceof lLi1LL) && !(ill2 instanceof p185lil.I1I) && !(ill2 instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.IL) && !(ill2 instanceof Ll1) && !(ill2 instanceof iIlLiL) && !(ill2 instanceof iILilI) && !(ill2 instanceof IiL) && !(ill2 instanceof C3712i)) {
                i = ill2.f32219ilIlIiI;
            }
            liii2.mo1626llL1ii(i, iIL1Iii, c3733ILl.f31997liliiL1);
        }
    }

    public char[][] Ilil(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil) {
        TypeReference[] typeReferenceArr = iLil.f18153i1i;
        if (typeReferenceArr == null) {
            return null;
        }
        int length = typeReferenceArr.length;
        char[][] cArr = new char[length][];
        for (int i = 0; i < length; i++) {
            cArr[i] = p046LIIi.ILil.Lil(typeReferenceArr[i].LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
        }
        return cArr;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char[] m1573IL(IL11L il11l) {
        TypeReference typeReference = il11l.f17829I1l;
        if (typeReference != null) {
            return p046LIIi.ILil.Lil(typeReference.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m1575Ll1(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil, IL11L il11l, IIi iIi) {
        char[][] cArr;
        lIiI.lLi1LL[] lli1llArr;
        char[][] cArr2;
        boolean zM14508IL11L;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill;
        LL1IL ll1il;
        LL1IL ll1il2;
        boolean z = this.f1020L11I <= iLil.f32226LIIiL && this.f1023il >= iLil.f32229LlIILI;
        if (iLil.mo14540lIIiIlL()) {
            iIi1(iLil);
            return;
        }
        if (iLil.mo14535iIl1il()) {
            if (!this.f22106ILil || (ll1il2 = ((C3735il) iLil).f18295lilIL) == null) {
                return;
            }
            int i = ll1il2.f32044ii1IlLLL;
            if (i == 1 || i == 2) {
                lIiI liii = this.f22105IL1Iii;
                char[] cArr3 = this.f1018IL[this.f22107Ilil - 1];
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = ll1il2.f32040I1LI11;
                liii.ILil(cArr3, illArr != null ? illArr.length : 0, ll1il2.f32219ilIlIiI);
                return;
            }
            if (i != 3) {
                return;
            }
            lIiI liii2 = this.f22105IL1Iii;
            char[] cArr4 = this.f22104I1I[this.f22107Ilil - 1];
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr2 = ll1il2.f32040I1LI11;
            liii2.ILil(cArr4, illArr2 != null ? illArr2.length : 0, ll1il2.f32219ilIlIiI);
            return;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr = iLil.f32227LIL;
        lIiI.ILil iLil2 = new lIiI.ILil();
        iLil2.f22125IL1Iii = (iLil.f18149lILiL & 1048576) != 0;
        if (i1iArr != null) {
            Object[][] objArrILil = ILil(i1iArr);
            lli1llArr = (lIiI.lLi1LL[]) objArrILil[0];
            Object[] objArr = objArrILil[1];
            cArr2 = (char[][]) objArr[0];
            cArr = (char[][]) objArr[1];
            zM14508IL11L = i1iArr[i1iArr.length - 1].m14508IL11L();
        } else {
            cArr = null;
            lli1llArr = null;
            cArr2 = null;
            zM14508IL11L = false;
        }
        char[][] cArrIlil = Ilil(iLil);
        if (!iLil.mo14544i11LL()) {
            int iIL1Iii = this.f1021iILLL1.IL1Iii(iLil);
            if (z) {
                int i2 = iLil.f32230ii1IlLLL & 1310719;
                if (zM14508IL11L) {
                    i2 |= 128;
                }
                if (m1574IiL(iLil.f18150I1l)) {
                    i2 |= 1048576;
                }
                TypeReference typeReference = iLil instanceof llliI ? ((llliI) iLil).f18287lilIL : null;
                iLil2.f22124I1I = iLil instanceof p185lil.IL;
                iLil2.f1045IL = iLil.f32226LIIiL;
                iLil2.f22128Ilil = i2;
                iLil2.f1053lLi1LL = typeReference == null ? null : p046LIIi.ILil.Lil(typeReference.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
                iLil2.f1049iILLL1 = iLil.f32233liliiL1;
                iLil2.f1046IiL = iLil.f32219ilIlIiI;
                iLil2.f1048L11I = iIL1Iii;
                iLil2.f1054il = cArr2;
                iLil2.f22126ILL = cArr;
                iLil2.f1047Ll1 = cArrIlil;
                iLil2.f1050lIiI = m1577iILLL1(iLil.lI1I1());
                iLil2.f22132iIlLiL = lli1llArr;
                iLil2.f1044ILl = (char[][]) this.f1019IiL.get(iLil);
                iLil2.f22129Lil = iLil.f18150I1l;
                iLil2.f22131iIi1 = iLil;
                iLil2.f22123I11li1 = il11l;
                iLil2.f22130LlLI1 = iIi == null ? p046LIIi.ILil.f22451IL1Iii : p046LIIi.ILil.Lil(iIi.f32001I1LI11, FilenameUtils.EXTENSION_SEPARATOR);
                this.f22105IL1Iii.Lil(iLil2);
            }
            iIi1(iLil);
            if (z) {
                if (!(iLil instanceof p185lil.IL) || (ill = ((p185lil.IL) iLil).f17855II) == null) {
                    this.f22105IL1Iii.I11li1(iLil.f32229LlIILI, null);
                    return;
                } else {
                    this.f22105IL1Iii.I11li1(iLil.f32229LlIILI, ill);
                    return;
                }
            }
            return;
        }
        int iIL1Iii2 = this.f1021iILLL1.IL1Iii(iLil);
        if (z) {
            int i3 = iLil.f32230ii1IlLLL & 1114111;
            if (zM14508IL11L) {
                i3 |= 128;
            }
            if (m1574IiL(iLil.f18150I1l)) {
                i3 |= 1048576;
            }
            iLil2.f22127ILil = true;
            iLil2.f1045IL = iLil.f32226LIIiL;
            iLil2.f22128Ilil = i3;
            iLil2.f1049iILLL1 = iLil.f32233liliiL1;
            iLil2.f1046IiL = iLil.f32219ilIlIiI;
            iLil2.f1048L11I = iIL1Iii2;
            iLil2.f1054il = cArr2;
            iLil2.f22126ILL = cArr;
            iLil2.f1047Ll1 = cArrIlil;
            iLil2.f1050lIiI = m1577iILLL1(iLil.lI1I1());
            iLil2.f22132iIlLiL = lli1llArr;
            iLil2.f1044ILl = (char[][]) this.f1019IiL.get(iLil);
            iLil2.f22129Lil = iLil.f18150I1l;
            iLil2.f22130LlLI1 = iIi == null ? p046LIIi.ILil.f22451IL1Iii : p046LIIi.ILil.Lil(iIi.f32001I1LI11, FilenameUtils.EXTENSION_SEPARATOR);
            iLil2.f1052llL1ii = il11l.f31968I1LI11;
            iLil2.f1051lIlii = IiL.ILil(il11l);
            iLil2.f22131iIi1 = iLil;
            this.f22105IL1Iii.mo1623iILLL1(iLil2);
        }
        if (this.f22106ILil && (ll1il = ((C3735il) iLil).f18295lilIL) != null) {
            int i4 = ll1il.f32044ii1IlLLL;
            if (i4 == 1 || i4 == 2) {
                lIiI liii3 = this.f22105IL1Iii;
                char[] cArr5 = this.f1018IL[this.f22107Ilil - 1];
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr3 = ll1il.f32040I1LI11;
                liii3.ILil(cArr5, illArr3 == null ? 0 : illArr3.length, ll1il.f32219ilIlIiI);
            } else if (i4 == 3) {
                lIiI liii4 = this.f22105IL1Iii;
                char[] cArr6 = this.f22104I1I[this.f22107Ilil - 1];
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr4 = ll1il.f32040I1LI11;
                liii4.ILil(cArr6, illArr4 == null ? 0 : illArr4.length, ll1il.f32219ilIlIiI);
            }
        }
        iIi1(iLil);
        if (z) {
            this.f22105IL1Iii.mo1625lIlii(iLil.f32229LlIILI);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1576L11I(IIi iIi, boolean z) {
        if (z) {
            this.f22105IL1Iii.mo1629lL(iIi);
        } else {
            boolean z2 = (iIi.f18149lILiL & 131072) != 0;
            this.f22105IL1Iii.mo1618ILl(iIi.f32004LlIILI, iIi.f32005ii1IlLLL, iIi.f32219ilIlIiI, z2 ? iIi.f32003LIL : iIi.f32218ILiL, iIi.f32001I1LI11, z2, iIi.f17853I1l);
        }
    }

    public final void iIi1(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil) {
        LL1IL ll1il;
        IL1Iii iL1Iii = this.f1022lLi1LL;
        if (iL1Iii == null || (iLil.f18149lILiL & 2) == 0) {
            return;
        }
        if ((iLil instanceof C3735il) && (ll1il = ((C3735il) iLil).f18295lilIL) != null) {
            ll1il.iI(iL1Iii, iLil.f32225I1LI11);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.L111[] l111Arr = iLil.f18152Ill;
        if (l111Arr != null) {
            int length = l111Arr.length;
            for (int i = 0; i < length; i++) {
                iLil.f18152Ill[i].iI(this.f1022lLi1LL, iLil.f32225I1LI11);
            }
        }
    }

    public final void iIlLiL(C3733ILl c3733ILl, IL11L il11l) {
        IL1Iii iL1Iii = this.f1022lLi1LL;
        if (iL1Iii == null || (c3733ILl.f18149lILiL & 2) == 0 || c3733ILl.f31996ii1IlLLL == null) {
            return;
        }
        try {
            iL1Iii.l1LIiIl(il11l);
            c3733ILl.f31996ii1IlLLL.iI(this.f1022lLi1LL, null);
        } finally {
            this.f1022lLi1LL.Ll11LL11();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final lIiI.C1229il[] m1577iILLL1(iILLl[] iilllArr) {
        if (iilllArr == null) {
            return null;
        }
        int length = iilllArr.length;
        lIiI.C1229il[] c1229ilArr = new lIiI.C1229il[length];
        for (int i = 0; i < length; i++) {
            iILLl iilll = iilllArr[i];
            char[][] cArrM1581lLi1LL = m1581lLi1LL(iilll);
            lIiI.C1229il c1229il = new lIiI.C1229il();
            c1229il.f22151IL1Iii = (iilll.f18149lILiL & 1048576) != 0;
            c1229il.f22152ILil = iilll.f31993LIIiL;
            c1229il.f22150I1I = iilll.f31997liliiL1;
            c1229il.f1066IL = iilll.f17851i1i;
            c1229il.f22153Ilil = iilll.f32219ilIlIiI;
            c1229il.f1068lLi1LL = iilll.f32218ILiL;
            c1229il.f1067iILLL1 = cArrM1581lLi1LL;
            c1229ilArr[i] = c1229il;
        }
        return c1229ilArr;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m1578lIiI(org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i, int i, int i2, boolean z, L11I l11i2, Map map) {
        int i3;
        this.f1020L11I = i;
        this.f1023il = i2;
        this.f22106ILil = z;
        this.f1021iILLL1 = l11i2;
        this.f1019IiL = map;
        try {
            boolean z2 = i <= l11i.f32219ilIlIiI && i2 >= l11i.f32218ILiL;
            if (z2) {
                this.f22105IL1Iii.IL1Iii();
            }
            IIi iIi = l11i.f32300I1LI11;
            IL1Iii iL1Iii = this.f1022lLi1LL;
            if (iL1Iii != null) {
                iL1Iii.f22109IL1Iii = iIi;
            }
            IIi[] iIiArr = l11i.f32312liliiL1;
            IL11L[] il11lArr = l11i.f32302LIIiL;
            int length = (iIi == null ? 0 : 1) + (iIiArr == null ? 0 : iIiArr.length) + (il11lArr == null ? 0 : il11lArr.length) + (l11i.f32307LlIILI == null ? 0 : 1);
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii[] iL1IiiArr = new org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii[length];
            if (iIi != null) {
                iL1IiiArr[0] = iIi;
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (iIiArr != null) {
                int length2 = iIiArr.length;
                int i4 = 0;
                while (i4 < length2) {
                    iL1IiiArr[i3] = iIiArr[i4];
                    i4++;
                    i3++;
                }
            }
            if (il11lArr != null) {
                int length3 = il11lArr.length;
                int i5 = 0;
                while (i5 < length3) {
                    iL1IiiArr[i3] = il11lArr[i5];
                    i5++;
                    i3++;
                }
            }
            L1iI1 l1iI1 = l11i.f32307LlIILI;
            if (l1iI1 != null) {
                iL1IiiArr[i3] = l1iI1;
            }
            if (length > 0) {
                Lil(iL1IiiArr, 0, length - 1);
                for (int i6 = 0; i6 < length; i6++) {
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii2 = iL1IiiArr[i6];
                    if (iL1Iii2 instanceof IIi) {
                        IIi iIi2 = (IIi) iL1Iii2;
                        if (iL1Iii2 == l11i.f32300I1LI11) {
                            m1576L11I(iIi2, true);
                        } else {
                            m1576L11I(iIi2, false);
                        }
                    } else if (iL1Iii2 instanceof IL11L) {
                        ILL((IL11L) iL1Iii2, true, null, iIi);
                    } else if (iL1Iii2 instanceof L1iI1) {
                        m1582il(l11i.f32307LlIILI);
                    }
                }
            }
            if (z2) {
                this.f22105IL1Iii.Ilil(l11i.f32218ILiL);
            }
            LlLI1();
        } catch (Throwable th) {
            LlLI1();
            throw th;
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m1579lIlii(LIll lIll) {
        C3706ILl c3706ILl;
        IL1Iii iL1Iii = this.f1022lLi1LL;
        if (iL1Iii == null || (lIll.f18149lILiL & 2) == 0 || (c3706ILl = lIll.f32039l1LIiIl) == null) {
            return;
        }
        c3706ILl.iI(iL1Iii, null);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final int m1580llL1ii(IL11L il11l) {
        if ((il11l.f18149lILiL & 512) == 0) {
            return il11l.f32218ILiL;
        }
        iILiiLl iiliill = il11l.f31981lili;
        C3733ILl c3733ILl = iiliill.f31965l11IL;
        return c3733ILl != null ? c3733ILl.f32218ILiL : iiliill.f17814I1l.f32218ILiL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public char[][] m1581lLi1LL(iILLl iilll) {
        TypeReference typeReference = iilll.f17850Ill;
        TypeReference[] typeReferenceArr = iilll.f32356l11IL;
        if (typeReference == null) {
            return p046LIIi.ILil.f22452ILil;
        }
        int i = 0;
        if (typeReferenceArr == null) {
            return new char[][]{p046LIIi.ILil.Lil(typeReference.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR)};
        }
        int length = typeReferenceArr.length;
        char[][] cArr = new char[length + 1][];
        cArr[0] = p046LIIi.ILil.Lil(typeReference.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
        while (i < length) {
            int i2 = i + 1;
            cArr[i2] = p046LIIi.ILil.Lil(typeReferenceArr[i].LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
            i = i2;
        }
        return cArr;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m1582il(L1iI1 l1iI1) {
        boolean z = this.f1020L11I <= l1iI1.f17873Lii && this.f1023il >= l1iI1.f32020Ll11LL11;
        lIiI.I1I i1i = new lIiI.I1I();
        if (z) {
            int i = l1iI1.f32019Ll;
            boolean z2 = (i & 1048576) != 0 || m1574IiL(l1iI1.f17862I1l);
            i1i.f22115IL1Iii = l1iI1.f17873Lii;
            int i2 = i & 65535;
            if (z2) {
                i2 |= 1048576;
            }
            i1i.f22117ILil = i2;
            i1i.f22114I1I = TypeConstants.f32535LliLiLl;
            i1i.f1030IL = l1iI1.f32219ilIlIiI;
            i1i.f22118Ilil = l1iI1.f32218ILiL;
            i1i.f1036lLi1LL = l1iI1.f17872II;
            i1i.f1032Ll1 = l1iI1.f17862I1l;
            i1i.f1035lIiI = l1iI1;
            i1i.f1029ILl = (char[][]) this.f1019IiL.get(l1iI1);
            IL1Iii(l1iI1, i1i);
            this.f22105IL1Iii.mo1622L11I(i1i);
            this.f22105IL1Iii.llliI(l1iI1.f32020Ll11LL11);
        }
    }

    public Lil(lIiI liii, boolean z) {
        this.f1022lLi1LL = null;
        this.f22105IL1Iii = liii;
        if (z) {
            this.f1022lLi1LL = new IL1Iii();
        }
        this.f22104I1I = new char[4][];
        this.f1018IL = new char[4][];
        this.f22107Ilil = 0;
    }
}
