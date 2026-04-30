package p259llii;

import java.util.HashSet;
import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import p185lil.C3706ILl;
import p185lil.IL11L;
import p185lil.LIll;
import p185lil.iILiiLl;

/* JADX INFO: renamed from: 丨llii丨.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class l extends llliI {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f33926I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public boolean f33927I11li1;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f33928ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f20266ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IL11L f20267IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public Ll1[] f33929Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f33930LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f20268Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IiL[] f20269L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int f20270LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public boolean f33931iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public int f33932iIlLiL;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public l[] f20271lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f20272lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public int f33933llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public LlLI1[] f20273llL1ii;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f20274il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public iILLl[] f20275lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int f20276l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public IiL[] f202771;

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    public AbstractC3813il IL1Iii(C3706ILl c3706ILl, int i) {
        this.f20275lL = null;
        iIlLiL();
        return mo16545iILLL1(new LIll(c3706ILl, m16916lIlii().f20201iIl1il != 0 ? 8 : 0), i);
    }

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il Ilil(IL11L il11l, int i) {
        this.f20275lL = null;
        int i2 = this.f20267IiL.f17835lilIL;
        if (i2 != 0 && il11l.f17830ILi > i2) {
            iIlLiL();
            return this.f33923IL1Iii.Ilil(il11l, i);
        }
        this.f33927I11li1 = false;
        if ((il11l.f18149lILiL & 512) != 0) {
            int i3 = this.f20272lIlii;
            if (i3 > 0) {
                LlLI1 llLI1 = this.f20273llL1ii[i3 - 1];
                ILil iLil = llLI1.f20142lLi1LL;
                iLil.f18155lIliI = 0;
                iLil.f32229LlIILI = 0;
                llLI1.f33924ILil++;
                iIlLiL();
                return llLI1.Ilil(il11l, i);
            }
        } else {
            l[] lVarArr = this.f20271lIiI;
            if (lVarArr == null) {
                this.f20271lIiI = new l[5];
                this.f20266ILl = 0;
            } else {
                int i4 = this.f20266ILl;
                if (i4 == lVarArr.length) {
                    l[] lVarArr2 = new l[i4 * 2];
                    this.f20271lIiI = lVarArr2;
                    System.arraycopy(lVarArr, 0, lVarArr2, 0, i4);
                }
            }
            l lVar = new l(il11l, this, i);
            l[] lVarArr3 = this.f20271lIiI;
            int i5 = this.f20266ILl;
            this.f20266ILl = i5 + 1;
            lVarArr3[i5] = lVar;
            int i6 = this.f20270LlLLL;
            if (i6 > 0) {
                lVar.m16920l1IIi1(this.f202771, i6, this.f33933llliI, this.f20276l);
            }
            iIlLiL();
            if (!this.f33922I1I) {
                this.f33922I1I = true;
                this.f33924ILil++;
            }
            if (il11l.f17835lilIL == 0) {
                return lVar;
            }
        }
        return this;
    }

    @Override // p259llii.AbstractC3813il
    public void iIlLiL() {
        this.f202771 = null;
        this.f20270LlLLL = 0;
        this.f33933llliI = 0;
        this.f20276l = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r0 != 3) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074 A[RETURN] */
    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: iI丨LLL1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p259llii.AbstractC3813il mo16545iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl r6, int r7) {
        /*
            r5 = this;
            r0 = 0
            r5.f20275lL = r0
            l丨丨il.IL11L丨 r0 = r5.f20267IiL
            int r0 = r0.f17835lilIL
            if (r0 == 0) goto L17
            int r1 = r6.f31993LIIiL
            if (r1 <= r0) goto L17
            r5.iIlLiL()
            丨llii丨.丨il r0 = r5.f33923IL1Iii
            丨llii丨.丨il r6 = r0.mo16545iILLL1(r6, r7)
            return r6
        L17:
            丨llii丨.Ll丨1[] r0 = r5.f33929Lil
            r1 = 0
            if (r0 != 0) goto L24
            r0 = 5
            丨llii丨.Ll丨1[] r0 = new p259llii.Ll1[r0]
            r5.f33929Lil = r0
            r5.f33930LlLI1 = r1
            goto L32
        L24:
            int r2 = r5.f33930LlLI1
            int r3 = r0.length
            if (r2 != r3) goto L32
            int r3 = r2 * 2
            丨llii丨.Ll丨1[] r3 = new p259llii.Ll1[r3]
            r5.f33929Lil = r3
            java.lang.System.arraycopy(r0, r1, r3, r1, r2)
        L32:
            int r0 = r6.mo14089l()
            r1 = 1
            if (r0 == r1) goto L46
            r2 = 2
            if (r0 == r2) goto L40
            r2 = 3
            if (r0 == r2) goto L46
            goto L75
        L40:
            丨llii丨.IL丨丨l r0 = new 丨llii丨.IL丨丨l
            r0.<init>(r6, r5, r7)
            goto L4b
        L46:
            丨llii丨.Ll丨1 r0 = new 丨llii丨.Ll丨1
            r0.<init>(r6, r5, r7)
        L4b:
            丨llii丨.Ll丨1[] r7 = r5.f33929Lil
            int r2 = r5.f33930LlLI1
            int r3 = r2 + 1
            r5.f33930LlLI1 = r3
            r7[r2] = r0
            int r7 = r5.f20270LlLLL
            if (r7 <= 0) goto L62
            丨llii丨.I丨iL[] r2 = r5.f202771
            int r3 = r5.f33933llliI
            int r4 = r5.f20276l
            r0.m16611LLlI1(r2, r7, r3, r4)
        L62:
            r5.iIlLiL()
            boolean r7 = r5.f33922I1I
            if (r7 != 0) goto L70
            r5.f33922I1I = r1
            int r7 = r5.f33924ILil
            int r7 = r7 + r1
            r5.f33924ILil = r7
        L70:
            int r6 = r6.f31997liliiL1
            if (r6 != 0) goto L75
            return r0
        L75:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.l.mo16545iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL丨丨l, int):丨llii丨.丨il");
    }

    @Override // p259llii.AbstractC3813il
    public void llliI(int i) {
        this.f33922I1I = true;
        this.f20267IiL.f17838ILlLl = i;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public IL11L m16918IIi(int i, Set set) {
        boolean zM14069IillIi;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        if (i >= 256 || set.contains(this.f20267IiL)) {
            return null;
        }
        set.add(this.f20267IiL);
        IL11L il11l = this.f20267IiL;
        int i5 = il11l.f17838ILlLl;
        int i6 = this.f33928ILL;
        if (i6 != 0) {
            il11l.f31968I1LI11 = i6 | il11l.f31968I1LI11;
            int i7 = this.f20268Ll1;
            if (i7 < il11l.f17830ILi) {
                il11l.f17830ILi = i7;
            }
        }
        int i8 = this.f20274il;
        if (i8 > 0) {
            Annotation[] annotationArr = il11l.f31975LlIILI;
            int length = annotationArr == null ? 0 : annotationArr.length;
            Annotation[] annotationArr2 = new Annotation[length + i8];
            if (length > 0) {
                System.arraycopy(annotationArr, 0, annotationArr2, i8, length);
            }
            for (int i9 = 0; i9 < this.f20274il; i9++) {
                annotationArr2[i9] = this.f20269L11I[i9].llI();
            }
            IL11L il11l2 = this.f20267IiL;
            il11l2.f31975LlIILI = annotationArr2;
            int i10 = this.f20269L11I[0].f20047Ll1.f32219ilIlIiI;
            if (i10 < il11l2.f17830ILi) {
                il11l2.f17830ILi = i10;
            }
        }
        int i11 = this.f20266ILl;
        if (i11 > 0) {
            IL11L[] il11lArr = this.f20267IiL.f17831Ill;
            int length2 = il11lArr == null ? 0 : il11lArr.length;
            IL11L[] il11lArr2 = new IL11L[i11 + length2];
            if (length2 > 0) {
                System.arraycopy(il11lArr, 0, il11lArr2, 0, length2);
            }
            if (this.f20271lIiI[this.f20266ILl - 1].f20267IiL.f17835lilIL == 0) {
                int iM16919L1l = m16919L1l();
                l[] lVarArr = this.f20271lIiI;
                int i12 = this.f20266ILl;
                lVarArr[i12 - 1].f20267IiL.f17835lilIL = iM16919L1l;
                lVarArr[i12 - 1].f20267IiL.f17839II = iM16919L1l;
            }
            int i13 = 0;
            int i14 = 0;
            while (true) {
                i4 = this.f20266ILl;
                if (i13 >= i4) {
                    break;
                }
                IL11L il11lM16918IIi = this.f20271lIiI[i13].m16918IIi(i + 1, set);
                if (il11lM16918IIi != null) {
                    il11lArr2[i14 + length2] = il11lM16918IIi;
                    i14++;
                }
                i13++;
            }
            if (i14 < i4) {
                int i15 = length2 + i14;
                IL11L[] il11lArr3 = new IL11L[i15];
                System.arraycopy(il11lArr2, 0, il11lArr3, 0, i15);
                il11lArr2 = il11lArr3;
            }
            if (il11lArr2.length > 0) {
                this.f20267IiL.f17831Ill = il11lArr2;
                if (il11lArr2[il11lArr2.length - 1].f17835lilIL > i5) {
                    i5 = il11lArr2[il11lArr2.length - 1].f17835lilIL;
                }
            }
        }
        int i16 = this.f33930LlLI1;
        if (i16 > 0) {
            C3733ILl[] c3733ILlArr = this.f20267IiL.f31971LIL;
            int length3 = c3733ILlArr == null ? 0 : c3733ILlArr.length;
            int i17 = i16 + length3;
            C3733ILl[] c3733ILlArr2 = new C3733ILl[i17];
            if (length3 > 0) {
                System.arraycopy(c3733ILlArr, 0, c3733ILlArr2, 0, length3);
            }
            if (this.f33929Lil[this.f33930LlLI1 - 1].f20149lLi1LL.f31997liliiL1 == 0) {
                int iM16919L1l2 = m16919L1l();
                C3733ILl c3733ILl = this.f33929Lil[this.f33930LlLI1 - 1].f20149lLi1LL;
                if (iM16919L1l2 == 0 && (i3 = c3733ILl.f32218ILiL) > 0) {
                    if (i5 > i3) {
                        i5 = i3;
                        iM16919L1l2 = i5;
                    } else {
                        iM16919L1l2 = i3;
                    }
                }
                c3733ILl.f31997liliiL1 = iM16919L1l2;
                c3733ILl.f31992I1LI11 = iM16919L1l2;
            }
            int i18 = i5;
            int i19 = 0;
            while (true) {
                i2 = this.f33930LlLI1;
                if (i19 >= i2) {
                    break;
                }
                c3733ILlArr2[length3 + i19] = this.f33929Lil[i19].mo16547(i, set);
                i19++;
            }
            for (int i20 = i2 - 1; i20 > 0; i20--) {
                int i21 = length3 + i20;
                C3733ILl c3733ILl2 = c3733ILlArr2[i21 - 1];
                int i22 = c3733ILl2.f31993LIIiL;
                C3733ILl c3733ILl3 = c3733ILlArr2[i21];
                if (i22 == c3733ILl3.f31993LIIiL) {
                    c3733ILl2.f31997liliiL1 = c3733ILl3.f31997liliiL1;
                    c3733ILl2.f31992I1LI11 = c3733ILl3.f31992I1LI11;
                }
            }
            this.f20267IiL.f31971LIL = c3733ILlArr2;
            i5 = c3733ILlArr2[i17 - 1].f31997liliiL1;
            if (i5 <= i18) {
                i5 = i18;
            }
        }
        ILil[] iLilArr = this.f20267IiL.f17833i1i;
        int length4 = iLilArr == null ? 0 : iLilArr.length;
        int i23 = this.f20272lIlii;
        int i24 = -1;
        if (i23 > 0) {
            int i25 = i23 + length4;
            ILil[] iLilArr2 = new ILil[i25];
            boolean z3 = false;
            for (int i26 = 0; i26 < length4; i26++) {
                ILil iLil = this.f20267IiL.f17833i1i[i26];
                if (iLil.mo14535iIl1il()) {
                    i24 = i26;
                }
                if (iLil.I1IILIIL()) {
                    z3 = true;
                }
                iLilArr2[i26] = iLil;
            }
            if (this.f20273llL1ii[this.f20272lIlii - 1].f20142lLi1LL.f32229LlIILI == 0) {
                int iM16919L1l3 = m16919L1l();
                LlLI1[] llLI1Arr = this.f20273llL1ii;
                int i27 = this.f20272lIlii;
                llLI1Arr[i27 - 1].f20142lLi1LL.f32229LlIILI = iM16919L1l3;
                llLI1Arr[i27 - 1].f20142lLi1LL.f18155lIliI = iM16919L1l3;
            }
            int i28 = length4;
            z = false;
            boolean z4 = z3;
            for (int i29 = 0; i29 < this.f20272lIlii; i29++) {
                int i30 = 0;
                while (true) {
                    if (i30 >= length4) {
                        ILil iLilM16607L1l = this.f20273llL1ii[i29].m16607L1l(i, set);
                        if (iLilM16607L1l.mo14544i11LL()) {
                            z = true;
                        }
                        if (iLilM16607L1l.I1IILIIL()) {
                            z4 = true;
                        }
                        iLilArr2[i28] = iLilM16607L1l;
                        i28++;
                    } else {
                        if (iLilArr2[i30] == this.f20273llL1ii[i29].f20142lLi1LL) {
                            break;
                        }
                        i30++;
                    }
                }
            }
            if (i28 != i25) {
                ILil[] iLilArr3 = new ILil[i28];
                System.arraycopy(iLilArr2, 0, iLilArr3, 0, i28);
                iLilArr2 = iLilArr3;
            }
            IL11L il11l3 = this.f20267IiL;
            il11l3.f17833i1i = iLilArr2;
            if (iLilArr2[iLilArr2.length - 1].f32229LlIILI > i5) {
                i5 = iLilArr2[iLilArr2.length - 1].f32229LlIILI;
            }
            if (z4) {
                il11l3.f18149lILiL |= 2048;
            }
            zM14069IillIi = il11l3.m14069IillIi(m16916lIlii());
        } else {
            zM14069IillIi = false;
            for (int i31 = 0; i31 < length4; i31++) {
                if (this.f20267IiL.f17833i1i[i31].mo14544i11LL()) {
                    zM14069IillIi = true;
                }
            }
            z = false;
        }
        if (this.f20267IiL.m14054LL()) {
            int i32 = 0;
            while (true) {
                if (i32 >= length4) {
                    this.f20267IiL.m14063l();
                    break;
                }
                if (this.f20267IiL.f17833i1i[i32].mo14540lIIiIlL()) {
                    break;
                }
                i32++;
            }
        }
        if (i24 < 0 || !z) {
            int iLi1l = IL11L.Li1l(this.f20267IiL.f31968I1LI11);
            if (!zM14069IillIi && iLi1l != 2 && iLi1l != 4 && this.f20267IiL.f31981lili == null) {
                AbstractC3813il abstractC3813il = this.f33923IL1Iii;
                while (true) {
                    if (abstractC3813il == null) {
                        z2 = false;
                        break;
                    }
                    if (abstractC3813il instanceof Ll1) {
                        z2 = true;
                        break;
                    }
                    abstractC3813il = abstractC3813il.f33923IL1Iii;
                }
                this.f20267IiL.iIlL1(!m16916lIlii().f20197L11I || z2, true);
            }
        } else {
            ILil[] iLilArr4 = this.f20267IiL.f17833i1i;
            ILil[] iLilArr5 = new ILil[iLilArr4.length - 1];
            if (i24 != 0) {
                System.arraycopy(iLilArr4, 0, iLilArr5, 0, i24);
            }
            ILil[] iLilArr6 = this.f20267IiL.f17833i1i;
            if (i24 != iLilArr6.length - 1) {
                System.arraycopy(iLilArr6, i24 + 1, iLilArr5, i24, (iLilArr6.length - i24) - 1);
            }
            this.f20267IiL.f17833i1i = iLilArr5;
        }
        AbstractC3813il abstractC3813il2 = this.f33923IL1Iii;
        if (abstractC3813il2 instanceof l) {
            this.f20267IiL.f18149lILiL |= 1024;
        } else if (abstractC3813il2 instanceof LlLI1) {
            this.f20267IiL.f18149lILiL |= 256;
        }
        IL11L il11l4 = this.f20267IiL;
        if (il11l4.f17835lilIL == 0) {
            il11l4.f17835lilIL = i5;
            il11l4.f17839II = i5;
        }
        return il11l4;
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo16541L111(int i, int i2) {
        IL11L il11l = this.f20267IiL;
        if (il11l.f17835lilIL == 0) {
            this.f33932iIlLiL = 0;
            il11l.f17835lilIL = i2;
            il11l.f17839II = i2;
        }
    }

    @Override // p259llii.AbstractC3813il
    public l Lil() {
        for (AbstractC3813il abstractC3813il = this.f33923IL1Iii; abstractC3813il != null; abstractC3813il = abstractC3813il.f33923IL1Iii) {
            if (abstractC3813il instanceof l) {
                return (l) abstractC3813il;
            }
        }
        return null;
    }

    @Override // p259llii.AbstractC3813il
    public int LlLI1() {
        int i;
        int i2;
        int i3;
        int i4 = this.f20267IiL.f17838ILlLl;
        int i5 = this.f33930LlLI1;
        if (i5 > 0 && i4 < (i3 = this.f33929Lil[i5 - 1].f20149lLi1LL.f31993LIIiL) && i3 != 0) {
            i4 = i3;
        }
        int i6 = this.f20272lIlii;
        if (i6 > 0 && i4 < (i2 = this.f20273llL1ii[i6 - 1].f20142lLi1LL.f32226LIIiL) && i2 != 0) {
            i4 = i2;
        }
        int i7 = this.f20266ILl;
        return (i7 <= 0 || i4 >= (i = this.f20271lIiI[i7 + (-1)].f20267IiL.f17830ILi) || i == 0) ? i4 : i;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo16542Ll1(int i, int i2) {
        this.f33933llliI = i | this.f33933llliI;
        if (this.f20276l < 0) {
            this.f20276l = i2;
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public int m16919L1l() {
        int i = this.f33932iIlLiL;
        return i == 0 ? this.f20267IiL.f17835lilIL : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x001f A[FALL_THROUGH] */
    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨lLLL */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p259llii.AbstractC3813il mo16544LlLLL(int r5, int r6) {
        /*
            r4 = this;
            int r0 = r4.f33924ILil
            r1 = 1
            if (r0 != 0) goto L23
            丨llii丨.iI丨LLL1 r0 = r4.m16916lIlii()
            int r2 = r0.f20221lliiI1
            r3 = -1
            if (r2 == r3) goto L1a
            r3 = 88
            if (r2 == r3) goto L1a
            r3 = 125(0x7d, float:1.75E-43)
            if (r2 == r3) goto L1a
            switch(r2) {
                case 14: goto L1a;
                case 15: goto L1a;
                case 16: goto L1a;
                default: goto L19;
            }
        L19:
            goto L1f
        L1a:
            int r0 = r0.f20201iIl1il
            if (r0 != 0) goto L1f
            goto L23
        L1f:
            r4.f33922I1I = r1
            r4.f33924ILil = r1
        L23:
            int r0 = r4.f33924ILil
            if (r0 != r1) goto L57
            l丨丨il.IL丨丨l r5 = new l丨丨il.IL丨丨l
            r6 = 0
            r5.<init>(r6)
            丨llii丨.iI丨LLL1 r0 = r4.m16916lIlii()
            丨llii丨.L11丨丨丨1 r2 = r0.f33865IL1Iii
            int r2 = r2.f20086L11I
            r5.f32219ilIlIiI = r2
            int r2 = r0.f20201iIl1il
            if (r2 != 0) goto L41
            l丨丨il.LI丨丨l丨l r2 = new l丨丨il.LI丨丨l丨l
            r2.<init>(r5, r6)
            goto L4c
        L41:
            l丨丨il.LI丨丨l丨l r2 = new l丨丨il.LI丨丨l丨l
            r6 = 8
            r2.<init>(r5, r6)
            int r5 = r0.f20201iIl1il
            r2.f31993LIIiL = r5
        L4c:
            丨llii丨.L11丨丨丨1 r5 = r0.f33865IL1Iii
            int r5 = r5.f20104il
            r2.f17880ILi = r5
            丨llii丨.丨il r5 = r4.mo16545iILLL1(r2, r1)
            return r5
        L57:
            丨llii丨.丨il r5 = super.mo16544LlLLL(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.l.mo16544LlLLL(int, int):丨llii丨.丨il");
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m16920l1IIi1(IiL[] iiLArr, int i, int i2, int i3) {
        if (i > 0) {
            Annotation[] annotationArr = this.f20267IiL.f31975LlIILI;
            if (annotationArr != null) {
                this.f20269L11I = new IiL[i];
                this.f20274il = 0;
                for (int i4 = 0; i4 < i; i4++) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= annotationArr.length) {
                            IiL[] iiLArr2 = this.f20269L11I;
                            int i6 = this.f20274il;
                            this.f20274il = i6 + 1;
                            iiLArr2[i6] = iiLArr[i4];
                            break;
                        }
                        if (iiLArr[i4].f20047Ll1 == annotationArr[i5]) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            } else {
                this.f20269L11I = iiLArr;
                this.f20274il = i;
            }
        }
        if (i2 != 0) {
            this.f33928ILL = i2;
            this.f20268Ll1 = i3;
        }
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        m16918IIi(0, new HashSet());
    }

    public void llI(Annotation[] annotationArr) {
        int i = this.f20270LlLLL;
        IiL[] iiLArr = new IiL[i];
        int length = annotationArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Annotation annotation = this.f202771[i3].f20047Ll1;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    iiLArr[i2] = this.f202771[i3];
                    i2++;
                    break;
                } else if (annotationArr[i4] == annotation) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (i2 != this.f20270LlLLL) {
            this.f202771 = iiLArr;
            this.f20270LlLLL = i2;
        }
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: ll丨L1ii */
    public IL1Iii mo16549llL1ii() {
        return this.f20267IiL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: l丨Li1LL */
    public AbstractC3813il mo16616lLi1LL(ILil iLil, int i) {
        int i2 = this.f20267IiL.f17835lilIL;
        if (i2 != 0 && iLil.f32226LIIiL > i2) {
            this.f20275lL = null;
            iIlLiL();
            return this.f33923IL1Iii.mo16616lLi1LL(iLil, i);
        }
        LlLI1[] llLI1Arr = this.f20273llL1ii;
        if (llLI1Arr == null) {
            this.f20273llL1ii = new LlLI1[5];
            this.f20272lIlii = 0;
        } else {
            int i3 = this.f20272lIlii;
            if (i3 == llLI1Arr.length) {
                LlLI1[] llLI1Arr2 = new LlLI1[i3 * 2];
                this.f20273llL1ii = llLI1Arr2;
                System.arraycopy(llLI1Arr, 0, llLI1Arr2, 0, i3);
            }
        }
        LlLI1 llLI1 = new LlLI1(iLil, this, i, this.f20264IL);
        LlLI1[] llLI1Arr3 = this.f20273llL1ii;
        int i4 = this.f20272lIlii;
        this.f20272lIlii = i4 + 1;
        llLI1Arr3[i4] = llLI1;
        iILLl[] iilllArr = this.f20275lL;
        if (iilllArr != null) {
            llLI1.m16609(iilllArr, this.f33926I11L);
            this.f20275lL = null;
        }
        int i5 = this.f20270LlLLL;
        if (i5 > 0 || this.f33933llliI != 0) {
            llLI1.llI(this.f202771, i5, this.f33933llliI, this.f20276l);
        }
        iIlLiL();
        this.f33927I11li1 = false;
        if (!this.f33922I1I) {
            this.f33922I1I = true;
            this.f33924ILil++;
        }
        return iLil.f32229LlIILI == 0 ? llLI1 : this;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean m16921iILLl() {
        IL11L il11l = this.f20267IiL;
        TypeReference[] typeReferenceArr = il11l.f17834iI1II;
        if (typeReferenceArr != null) {
            return il11l.f17838ILlLl == typeReferenceArr[typeReferenceArr.length - 1].f32218ILiL + 1;
        }
        TypeReference typeReference = il11l.f17829I1l;
        if (typeReference != null) {
            return il11l.f17838ILlLl == typeReference.f32218ILiL + 1;
        }
        iILLl[] iilllArr = il11l.f31978iii;
        return iilllArr == null ? il11l.f17838ILlLl == il11l.f32218ILiL + 1 : il11l.f17838ILlLl == iilllArr[iilllArr.length - 1].f32218ILiL + 1;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨il */
    public AbstractC3813il mo16546il(int i, int i2, int i3, int i4) {
        IiL[] iiLArr = this.f202771;
        if (iiLArr == null) {
            this.f202771 = new IiL[5];
            this.f20270LlLLL = 0;
        } else {
            int i5 = this.f20270LlLLL;
            if (i5 == iiLArr.length) {
                IiL[] iiLArr2 = new IiL[i5 * 2];
                this.f202771 = iiLArr2;
                System.arraycopy(iiLArr, 0, iiLArr2, 0, i5);
            }
        }
        IiL iiL = new IiL(i, i2, i3, this, i4);
        IiL[] iiLArr3 = this.f202771;
        int i6 = this.f20270LlLLL;
        this.f20270LlLLL = i6 + 1;
        iiLArr3[i6] = iiL;
        return iiL;
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        StringBuffer stringBuffer = new StringBuffer(I11li1(i));
        stringBuffer.append("Recovered type:\n");
        if ((this.f20267IiL.f18149lILiL & 512) != 0) {
            stringBuffer.append(I11li1(i));
            stringBuffer.append(" ");
        }
        int i2 = i + 1;
        this.f20267IiL.LLL(i2, stringBuffer);
        if (this.f20269L11I != null) {
            for (int i3 = 0; i3 < this.f20274il; i3++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20269L11I[i3].mo16504lL(i2));
            }
        }
        if (this.f20271lIiI != null) {
            for (int i4 = 0; i4 < this.f20266ILl; i4++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20271lIiI[i4].mo16504lL(i2));
            }
        }
        if (this.f33929Lil != null) {
            for (int i5 = 0; i5 < this.f33930LlLI1; i5++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f33929Lil[i5].mo16504lL(i2));
            }
        }
        if (this.f20273llL1ii != null) {
            for (int i6 = 0; i6 < this.f20272lIlii; i6++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20273llL1ii[i6].mo16504lL(i2));
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m16922(iILLl[] iilllArr, int i) {
        this.f20275lL = iilllArr;
        this.f33926I11L = i;
    }

    @Override // p259llii.llliI
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public L111 mo16606LLlI1(int i, Set set) {
        if ((this.f20267IiL.f18149lILiL & 512) != 0 && !this.f33931iIi1) {
            return null;
        }
        IL11L il11lM16918IIi = m16918IIi(i + 1, set);
        if (il11lM16918IIi == null || (il11lM16918IIi.f18149lILiL & 512) == 0) {
            return il11lM16918IIi;
        }
        iILiiLl iiliill = il11lM16918IIi.f31981lili;
        if (iiliill.f32224liliiL1 == -1) {
            iiliill.f32224liliiL1 = il11lM16918IIi.f17835lilIL;
        }
        return iiliill;
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public AbstractC3813il mo165481(int i, int i2) {
        int i3 = this.f33924ILil - 1;
        this.f33924ILil = i3;
        if (i3 > 0 || this.f33923IL1Iii == null) {
            return this;
        }
        mo16541L111(i, i2);
        this.f33932iIlLiL = i - 1;
        return this.f33923IL1Iii;
    }

    public l(IL11L il11l, AbstractC3813il abstractC3813il, int i) {
        boolean z;
        super(il11l, abstractC3813il, i);
        this.f33931iIi1 = false;
        this.f33927I11li1 = false;
        this.f20276l = -1;
        this.f20267IiL = il11l;
        iILiiLl iiliill = il11l.f31981lili;
        if (iiliill != null && iiliill.f17814I1l == null) {
            this.f33922I1I = true;
        } else {
            this.f33922I1I = !m16921iILLl();
        }
        if (IL11L.Li1l(il11l.f31968I1LI11) == 3) {
            z = true;
        } else {
            z = false;
        }
        this.f33927I11li1 = z;
        if (this.f33922I1I) {
            this.f33924ILil++;
        }
        this.f33931iIi1 = m16916lIlii().f202231 || m16916lIlii().f20212iILiiLl;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨l丨 */
    public void mo16550l() {
        boolean z;
        int i;
        boolean z2;
        if (m16921iILLl() && this.f20267IiL.f31981lili == null) {
            iILLL1 iilll1M16916lIlii = m16916lIlii();
            if (iilll1M16916lIlii.f20200iI1iI > 0 && (i = iilll1M16916lIlii.f33862I1I) > 0) {
                int i2 = iilll1M16916lIlii.f20185IL[i];
                int i3 = iilll1M16916lIlii.f33869Ilil - i2;
                if (i3 >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (!(iilll1M16916lIlii.f20220lLi1LL[i3] instanceof IL11L)) {
                        z2 = false;
                    }
                    int i4 = i2 + 1;
                    for (int i5 = 1; i5 < i4; i5++) {
                        if (!(iilll1M16916lIlii.f20220lLi1LL[i3 + i5] instanceof TypeReference)) {
                            z2 = false;
                        }
                    }
                }
                if (z2) {
                    iilll1M16916lIlii.m168011();
                    return;
                }
                return;
            }
            int i6 = iilll1M16916lIlii.f20178I1L11L;
            if (i6 > 0) {
                int i7 = iilll1M16916lIlii.f20198LlLLL;
                if (i7 + 1 >= i6 && iilll1M16916lIlii.f33869Ilil > -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (!(iilll1M16916lIlii.f20220lLi1LL[iilll1M16916lIlii.f33869Ilil] instanceof IL11L)) {
                        z = false;
                    }
                    int i8 = i7;
                    while (i8 + 1 > i6 && !(iilll1M16916lIlii.f20216lIII[i8] instanceof iILLl)) {
                        i8--;
                    }
                    for (int i9 = 0; i9 < i6; i9++) {
                        if (!(iilll1M16916lIlii.f20216lIII[i8 - i9] instanceof iILLl)) {
                            z = false;
                        }
                    }
                    i7 = i8;
                }
                if (z) {
                    IL11L il11l = (IL11L) iilll1M16916lIlii.f20220lLi1LL[iilll1M16916lIlii.f33869Ilil];
                    iILLl[] iilllArr = new iILLl[i6];
                    il11l.f31978iii = iilllArr;
                    System.arraycopy(iilll1M16916lIlii.f20216lIII, (i7 - i6) + 1, iilllArr, 0, i6);
                    int i10 = il11l.f31978iii[i6 - 1].f31997liliiL1 + 1;
                    il11l.f17838ILlLl = i10;
                    iilll1M16916lIlii.f20178I1L11L = 0;
                    iilll1M16916lIlii.f20187L11 = i10;
                }
            }
        }
    }
}
