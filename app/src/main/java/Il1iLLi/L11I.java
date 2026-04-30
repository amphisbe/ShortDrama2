package Il1iLLi;

import Il1iLLi.L11I;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIiI;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: renamed from: Il1iLLi.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class L11I extends org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL {

    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public char[][] f428IIL;

    /* JADX INFO: renamed from: LLLlI11丨, reason: contains not printable characters */
    public l.ILil[] f429LLLlI11;

    /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
    public l.I1I[] f430LlI1;

    /* JADX INFO: renamed from: 丨丨ILI, reason: contains not printable characters */
    public l.ILil[] f431ILI;

    /* JADX INFO: renamed from: Il1iLLi.L丨1丨1丨I$IL1Iii */
    public static class IL1Iii extends org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL {

        /* JADX INFO: renamed from: LLLlI11丨, reason: contains not printable characters */
        public boolean f432LLLlI11;

        /* JADX INFO: renamed from: 丨丨ILI, reason: contains not printable characters */
        public boolean f433ILI;

        /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
        public static /* synthetic */ boolean m706i1I1I1l(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
            return ill != null;
        }

        public static /* synthetic */ org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] LL(int i) {
            return new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[i];
        }

        public static /* synthetic */ boolean Liil1L1l(IL1Iii iL1Iii, char[] cArr) {
            return !p046LIIi.ILil.I11li1(cArr, iL1Iii.f18385lilIL);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        /* JADX INFO: renamed from: IIi丨丨I */
        public C1 mo704IIiI(char[] cArr) {
            if (!this.f433ILI) {
                for (char[] cArr2 : ((IModuleAwareNameEnvironment) this.f18379Il1Ll1.f32594LIL).LlLI1(mo707i11i())) {
                    m14747iI1iI(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, cArr2));
                }
                this.f433ILI = true;
            }
            return (C1) this.f18390lLILiL.IL1Iii(cArr);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        public char[] L1iI1() {
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f32417IlLlL;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        public boolean iI() {
            return !this.f432LLLlI11;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] iIilII1() {
            if (this.f18388II == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32406ilIlIiI) {
                this.f18388II = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[]) Stream.of((Object[]) ((IModuleAwareNameEnvironment) this.f18379Il1Ll1.f32594LIL).mo2820llL1ii()).filter(new Predicate() { // from class: Il1iLLi.I丨L
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return L11I.IL1Iii.Liil1L1l(this.f21573IL1Iii, (char[]) obj);
                    }
                }).map(new Function() { // from class: Il1iLLi.l丨Li1LL
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return this.f21667IL1Iii.f18379Il1Ll1.iI((char[]) obj);
                    }
                }).filter(new Predicate() { // from class: Il1iLLi.iI丨LLL1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return L11I.IL1Iii.m706i1I1I1l((org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) obj);
                    }
                }).toArray(new IntFunction() { // from class: Il1iLLi.I丨iL
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i) {
                        return L11I.IL1Iii.LL(i);
                    }
                });
            }
            return this.f18388II;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
        public char[] mo707i11i() {
            return this.f18385lilIL;
        }

        public IL1Iii(l lVar, C3742il c3742il) {
            super(lVar.name(), c3742il);
            c3742il.f18611lILiL.f18602lilIL.ILil(this.f18385lilIL, this);
            this.f18386lll = true;
            this.f432LLLlI11 = lVar.mo2633iiIIi11();
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] illArr = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32406ilIlIiI;
            this.f18387ILlLl = illArr;
            this.f18388II = illArr;
            this.f32420LLl = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18371lILiL;
            this.f433ILI = false;
        }
    }

    public final void LL() {
        this.f32420LLl = new C1[this.f429LLLlI11.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            l.ILil[] iLilArr = this.f429LLLlI11;
            if (i >= iLilArr.length) {
                break;
            }
            l.ILil iLil = iLilArr[i];
            C1 c1M14747iI1iI = m14747iI1iI(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, iLil.name()));
            this.f32420LLl[i2] = c1M14747iI1iI;
            c1M14747iI1iI.f423ilILI = Boolean.TRUE;
            l1Lll(c1M14747iI1iI, iLil.mo2637IIi());
            i++;
            i2++;
        }
        C1[] c1Arr = this.f32420LLl;
        if (i2 < c1Arr.length) {
            C1[] c1Arr2 = new C1[i2];
            this.f32420LLl = c1Arr2;
            System.arraycopy(c1Arr, 0, c1Arr2, 0, i2);
        }
        this.f18389i1iIiI = new C1[this.f431ILI.length];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            l.ILil[] iLilArr2 = this.f431ILI;
            if (i3 >= iLilArr2.length) {
                break;
            }
            l.ILil iLil2 = iLilArr2[i3];
            C1 c1M14747iI1iI2 = m14747iI1iI(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, iLil2.name()));
            this.f18389i1iIiI[i4] = c1M14747iI1iI2;
            I1IILIIL(c1M14747iI1iI2, iLil2.mo2637IIi());
            i3++;
            i4++;
        }
        C1[] c1Arr3 = this.f18389i1iIiI;
        if (i4 < c1Arr3.length) {
            C1[] c1Arr4 = new C1[i4];
            this.f18389i1iIiI = c1Arr4;
            System.arraycopy(c1Arr3, 0, c1Arr4, 0, i4);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
    public C1[] LLL() {
        if (this.f32420LLl == null && this.f429LLLlI11 != null) {
            LL();
        }
        return super.LLL();
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final void m705i1I1I1l(lIiI liii) {
        org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[] annotations;
        if (this.f18379Il1Ll1.m14930iILilI() == null || (annotations = liii.getAnnotations()) == null) {
            return;
        }
        int length = annotations.length;
        int iI11LI = 0;
        for (int i = 0; i < length; i++) {
            char[] typeName = annotations[i].getTypeName();
            if (typeName[0] == 'L' && this.f18379Il1Ll1.I1(BinaryTypeBinding.m14716lILiL(typeName)) == 128) {
                iI11LI |= BinaryTypeBinding.i11LI(annotations[i], this.f18379Il1Ll1);
            }
        }
        this.f32422iIL = iI11LI;
    }

    public L11I(lIiI liii, C3742il c3742il) {
        super(liii.name(), c3742il);
        c3742il.f18611lILiL.f18602lilIL.ILil(this.f18385lilIL, this);
        LiL1(liii);
    }

    public static org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL Liil1L1l(l lVar, C3742il c3742il) {
        if (lVar.mo2635()) {
            return new IL1Iii(lVar, c3742il);
        }
        return new L11I((lIiI) lVar, c3742il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public C1 mo704IIiI(char[] cArr) {
        LLL();
        m14741IIi(IUpdatableModule.UpdateKind.PACKAGE);
        return super.mo704IIiI(cArr);
    }

    public void LiL1(lIiI liii) {
        if (liii.isOpen()) {
            this.f32423iIiII |= 32;
        }
        this.f32426l1 |= liii.ILil();
        l.IL1Iii[] iL1IiiArrLlliI = liii.llliI();
        this.f18387ILlLl = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[iL1IiiArrLlliI.length];
        this.f18388II = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[iL1IiiArrLlliI.length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < iL1IiiArrLlliI.length; i3++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL illII = this.f18379Il1Ll1.iI(iL1IiiArrLlliI[i3].name());
            if (illII != null) {
                int i4 = i + 1;
                this.f18387ILlLl[i] = illII;
                if (iL1IiiArrLlliI[i3].mo2636L1l()) {
                    this.f18388II[i2] = illII;
                    i2++;
                }
                i = i4;
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] illArr = this.f18387ILlLl;
        if (i < illArr.length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] illArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[i];
            this.f18387ILlLl = illArr2;
            System.arraycopy(illArr, 0, illArr2, 0, i);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] illArr3 = this.f18388II;
        if (i2 < illArr3.length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] illArr4 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[i2];
            this.f18388II = illArr4;
            System.arraycopy(illArr3, 0, illArr4, 0, i2);
        }
        this.f429LLLlI11 = liii.mo2631L11I();
        this.f431ILI = liii.IL1Iii();
        this.f428IIL = liii.mo2632iI1iI();
        this.f430LlI1 = liii.I11L();
        if (this.f18379Il1Ll1.f18600i1i.f19117iiIIi11) {
            m705i1I1I1l(liii);
        }
        if ((this.f32426l1 & 70368744177664L) == 0 && !this.f18379Il1Ll1.f18600i1i.f32979iIilII1) {
            return;
        }
        I11li1(BinaryTypeBinding.m14715il(liii.getAnnotations(), this.f18379Il1Ll1, null), true);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨il */
    public ILil[] mo518il() {
        return m14754lIIiIlL(this);
    }
}
