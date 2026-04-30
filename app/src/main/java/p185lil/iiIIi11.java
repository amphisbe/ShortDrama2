package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;
import p234LI.LlLI1;

/* JADX INFO: renamed from: l丨丨il.iiIIi丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iiIIi11 extends org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public char[] f32071I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public I1L11L f32072LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public iILLL1 f32073LlIILI = null;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public ILL f32074liliiL1;

    /* JADX INFO: renamed from: l丨丨il.iiIIi丨11$IL1Iii */
    public class IL1Iii extends L1IIlli.IL1Iii {
        public IL1Iii() {
        }

        @Override // L1IIlli.IL1Iii
        public boolean IIllLll1(iIlL1 iill1, C1187il c1187il) {
            I1I i1i = iill1.f17825I1l;
            if (i1i instanceof IIiI) {
                ((IIiI) i1i).f21556Il1 = 1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: l丨丨il.iiIIi丨11$ILil */
    public class ILil implements Runnable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ C1187il f17914IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ Lil f17915L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Lil f17916LlIl;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ boolean[] f17918lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Lil f17919;

        public ILil(Lil lil, Lil lil2, Lil lil3, C1187il c1187il, boolean[] zArr) {
            this.f17919 = lil;
            this.f17915L11 = lil2;
            this.f17916LlIl = lil3;
            this.f17914IIiI = c1187il;
            this.f17918lliiI1 = zArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (iiIIi11.this.f32074liliiL1.L1ii1(this.f17919, this.f17915L11) || this.f17919.Liil1L1l(this.f17915L11)) {
                this.f17914IIiI.m890iILLL1().LLIIllII(this.f17915L11.IL1(), this.f17919.IL1());
                iiIIi11.this.f32074liliiL1.mo14083IillIi(this.f17914IIiI, this.f17915L11, this.f17919);
                return;
            }
            if (this.f17915L11.I1IILIIL() && this.f17915L11.mo14733L11() == 1 && (iiIIi11.this.f32074liliiL1.L1ii1(this.f17919, this.f17916LlIl) || this.f17919.Liil1L1l(this.f17916LlIl))) {
                return;
            }
            if (!this.f17916LlIl.mo14730Ll1() || this.f17919.mo14730Ll1()) {
                this.f17914IIiI.mo559IlL1ll1().m15915II11L(this.f17919, this.f17915L11, iiIIi11.this.f32074liliiL1, null);
            } else {
                LlLI1 llLI1Mo559IlL1ll1 = this.f17914IIiI.mo559IlL1ll1();
                iiIIi11 iiiii11 = iiIIi11.this;
                llLI1Mo559IlL1ll1.m15947LIll(iiiii11.f32072LIIiL.f21552lili, iiiii11.f32071I1LI11, iiiii11.f32074liliiL1, this.f17916LlIl);
            }
            this.f17918lliiI1[0] = true;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        stringBuffer.append(this.f32071I1LI11);
        stringBuffer.append(" = ");
        this.f32074liliiL1.LLL(0, stringBuffer);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m14157LlLiLL(C1187il c1187il, Lil lil) {
        if (this.f32073LlIILI == null) {
            ILL ill = this.f32074liliiL1;
            if (ill == null) {
                this.f32073LlIILI = new iILLL1(this.f32071I1LI11, ill, this.f32072LIIiL);
                return;
            }
            Lil lilMo14022IlL1ll1 = null;
            if (lil == null) {
                if (ill instanceof lLi1LL) {
                    ill.mo14134IiIi(c1187il, null);
                } else {
                    ill.mo14022IlL1ll1(c1187il);
                }
                this.f32073LlIILI = new iILLL1(this.f32071I1LI11, this.f32074liliiL1, this.f32072LIIiL);
                return;
            }
            ill.mo14030IliLL1i(lil);
            ILL ill2 = this.f32074liliiL1;
            if (ill2 instanceof lLi1LL) {
                lilMo14022IlL1ll1 = ((lLi1LL) ill2).mo14134IiIi(c1187il, this.f32072LIIiL.f361II);
            } else if (ill2 instanceof IL) {
                c1187il.mo559IlL1ll1().m16048ill(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1);
                this.f32074liliiL1.mo14022IlL1ll1(c1187il);
            } else {
                lilMo14022IlL1ll1 = ill2.mo14022IlL1ll1(c1187il);
                this.f32074liliiL1.iI(new IL1Iii(), c1187il);
            }
            Lil lil2 = lilMo14022IlL1ll1;
            this.f32073LlIILI = new iILLL1(this.f32071I1LI11, this.f32074liliiL1, this.f32072LIIiL);
            if (lil2 != null) {
                Lil lilIL1 = lil.IL1();
                boolean[] zArr = new boolean[1];
                ILil iLil = new ILil(lil2, lil, lilIL1, c1187il, zArr);
                int i = 0;
                if (!c1187il.mo906llL1ii(iLil)) {
                    iLil.run();
                    if (zArr[0]) {
                        return;
                    }
                }
                int i2 = lilIL1.mo569I1L11L().f18423lilIL;
                if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                    if (i2 == 16) {
                        ILL ill3 = this.f32074liliiL1;
                        if (!(ill3 instanceof lLi1LL)) {
                            if (ill3 instanceof iIlLiL) {
                                return;
                            }
                            c1187il.mo559IlL1ll1().m16271(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1);
                            return;
                        }
                        ILL[] illArr = ((lLi1LL) ill3).f17944I1l;
                        if (illArr != null) {
                            int length = illArr.length;
                            while (i < length) {
                                ILL ill4 = illArr[i];
                                if (!(ill4 instanceof iIlLiL)) {
                                    c1187il.mo559IlL1ll1().m16271(this.f32072LIIiL.f21552lili, this.f32071I1LI11, ill4);
                                }
                                i++;
                            }
                            return;
                        }
                        return;
                    }
                    switch (i2) {
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                            break;
                        default:
                            if (lilIL1.mo14778i1I1I1l()) {
                                ILL ill5 = this.f32074liliiL1;
                                if (ill5 instanceof l) {
                                    c1187il.mo559IlL1ll1().m15929L11(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1, true);
                                } else if (ill5 instanceof lLi1LL) {
                                    ILL[] illArr2 = ((lLi1LL) ill5).f17944I1l;
                                    if (illArr2 != null) {
                                        int length2 = illArr2.length;
                                        while (i < length2) {
                                            ILL ill6 = illArr2[i];
                                            if (ill6 instanceof l) {
                                                c1187il.mo559IlL1ll1().m15929L11(this.f32072LIIiL.f21552lili, this.f32071I1LI11, ill6, true);
                                            } else if (ill6 instanceof I1IILIIL) {
                                                I1I i1i = ((I1IILIIL) ill6).f17825I1l;
                                                if (i1i.mo507llL1ii() == 1 && !((LlLLL) i1i).f21620lili.mo14778i1I1I1l()) {
                                                    c1187il.mo559IlL1ll1().m15929L11(this.f32072LIIiL.f21552lili, this.f32071I1LI11, ill6, true);
                                                }
                                            }
                                            i++;
                                        }
                                    }
                                } else if (ill5 instanceof I1IILIIL) {
                                    I1I i1i2 = ((I1IILIIL) ill5).f17825I1l;
                                    if (i1i2.mo507llL1ii() == 1) {
                                        LlLLL llLLL = (LlLLL) i1i2;
                                        if (!llLLL.f21620lili.mo14778i1I1I1l()) {
                                            if (llLLL.f473ILlLl.I1IILIIL()) {
                                                c1187il.mo559IlL1ll1().m16048ill(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1);
                                            } else {
                                                c1187il.mo559IlL1ll1().m15929L11(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1, true);
                                            }
                                        }
                                    }
                                } else {
                                    c1187il.mo559IlL1ll1().m15929L11(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1, true);
                                }
                            } else if (lilIL1.mo14730Ll1()) {
                                if (lil2.IL1().mo14730Ll1()) {
                                    ILL ill7 = this.f32074liliiL1;
                                    if (ill7 instanceof lLi1LL) {
                                        ILL[] illArr3 = ((lLi1LL) ill7).f17944I1l;
                                        if (illArr3 != null) {
                                            int length3 = illArr3.length;
                                            while (i < length3) {
                                                ILL ill8 = illArr3[i];
                                                if ((ill8 instanceof l) || !(ill8 instanceof Annotation)) {
                                                    c1187il.mo559IlL1ll1().m15947LIll(this.f32072LIIiL.f21552lili, this.f32071I1LI11, ill8, lilIL1);
                                                }
                                                i++;
                                            }
                                        }
                                    } else if (!(ill7 instanceof Annotation)) {
                                        c1187il.mo559IlL1ll1().m15947LIll(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1, lilIL1);
                                    }
                                } else {
                                    c1187il.mo559IlL1ll1().m15947LIll(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1, lilIL1);
                                }
                            }
                            break;
                    }
                    return;
                }
                ILL ill9 = this.f32074liliiL1;
                if (!(ill9 instanceof lLi1LL)) {
                    if (ill9.f32221I1LI11 == p18811.iILLL1.f32995IL1Iii) {
                        if (lil2.I1IILIIL()) {
                            c1187il.mo559IlL1ll1().m16048ill(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1);
                            return;
                        } else {
                            c1187il.mo559IlL1ll1().m15929L11(this.f32072LIIiL.f21552lili, this.f32071I1LI11, this.f32074liliiL1, false);
                            return;
                        }
                    }
                    return;
                }
                ILL[] illArr4 = ((lLi1LL) ill9).f17944I1l;
                if (illArr4 != null) {
                    int length4 = illArr4.length;
                    for (int i3 = 0; i3 < length4; i3++) {
                        ILL ill10 = illArr4[i3];
                        if (ill10.f32223LlIILI != null && ill10.f32221I1LI11 == p18811.iILLL1.f32995IL1Iii) {
                            c1187il.mo559IlL1ll1().m15929L11(this.f32072LIIiL.f21552lili, this.f32071I1LI11, illArr4[i3], false);
                        }
                    }
                }
            }
        }
    }

    public iiIIi11(char[] cArr, int i, int i2, ILL ill) {
        this.f32071I1LI11 = cArr;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
        this.f32074liliiL1 = ill;
        if (ill instanceof lLi1LL) {
            ill.f18149lILiL |= 1;
        }
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m14156I(L1IIlli.IL1Iii iL1Iii, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL il2) {
        ILL ill;
        if (iL1Iii.m1403iLiliI(this, il2) && (ill = this.f32074liliiL1) != null) {
            ill.mo14048ii1(iL1Iii, il2);
        }
        iL1Iii.L1iI1(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        ILL ill;
        if (iL1Iii.Ilii(this, c1187il) && (ill = this.f32074liliiL1) != null) {
            ill.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1458i11i(this, c1187il);
    }
}
