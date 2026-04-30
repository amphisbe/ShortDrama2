package Il1iLLi;

import Il1iLLi.AbstractC1188ili;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;

/* JADX INFO: renamed from: Il1iLLi.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IIi extends AbstractC1188ili.iILLL1 implements li1Ii1i {

    /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
    public LIll[] f21571ILiL;

    /* JADX INFO: renamed from: ilIlIiI, reason: collision with root package name */
    public C3742il f21572ilIlIiI;

    /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
    public InterfaceC1178LlIl[] f384lILiL;

    /* JADX INFO: renamed from: Il1iLLi.I丨Ii$IL1Iii */
    public class IL1Iii extends IIi {
        public IL1Iii(C3742il c3742il, LIll[] lIllArr, InterfaceC1178LlIl interfaceC1178LlIl) {
            super(c3742il, lIllArr, interfaceC1178LlIl);
        }

        @Override // Il1iLLi.IIi
        public boolean ILL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil, lil2)) {
                return true;
            }
            if ((lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) && (lil2 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1)) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI12 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil2;
                Object objMo503iILiiLl = llLI1.f18426IIL;
                Object objMo503iILiiLl2 = llLI12.f18426IIL;
                if ((objMo503iILiiLl instanceof I1L11L) && (objMo503iILiiLl2 instanceof I1L11L)) {
                    objMo503iILiiLl = ((I1L11L) objMo503iILiiLl).mo503iILiiLl();
                    objMo503iILiiLl2 = ((I1L11L) objMo503iILiiLl2).mo503iILiiLl();
                }
                if (objMo503iILiiLl == objMo503iILiiLl2 && llLI1.f18431LlI1 == llLI12.f18431LlI1) {
                    return true;
                }
            }
            return false;
        }
    }

    public IIi(C3742il c3742il, LIll[] lIllArr, InterfaceC1178LlIl interfaceC1178LlIl) {
        this.f21572ilIlIiI = c3742il;
        this.f21571ILiL = lIllArr;
        this.f384lILiL = new InterfaceC1178LlIl[]{interfaceC1178LlIl};
    }

    @Override // Il1iLLi.AbstractC1188ili.iILLL1
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil I1I(li1Ii1i li1ii1i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        int i = 0;
        while (true) {
            LIll[] lIllArr = this.f21571ILiL;
            if (i >= lIllArr.length) {
                return super.I1I(li1ii1i, lil);
            }
            LIll lIll = lIllArr[i];
            if (lIll.f21585lii1 && m604il(lIll.f402LL1L11) && ILL(mo602L11I(i), lil)) {
                return (this.f21572ilIlIiI.f18600i1i.f19117iiIIi11 && lil.I1()) ? this.f21572ilIlIiI.m14957lL(lIll.IlILI(), lil.m14856iILilI()) : lIll;
            }
            i++;
        }
    }

    @Override // Il1iLLi.li1Ii1i
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean mo603lLi1LL() {
        return false;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m604il(InterfaceC1178LlIl interfaceC1178LlIl) {
        int i = 0;
        while (true) {
            InterfaceC1178LlIl[] interfaceC1178LlIlArr = this.f384lILiL;
            if (i >= interfaceC1178LlIlArr.length) {
                return false;
            }
            if (IiL.m14806li11(interfaceC1178LlIlArr[i], interfaceC1178LlIl)) {
                return true;
            }
            i++;
        }
    }

    @Override // Il1iLLi.li1Ii1i
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IL1Iii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1) {
        AbstractC3741ILl abstractC3741ILl = llLI1.f18429LLi1;
        AbstractC3741ILl[] abstractC3741ILlArr = llLI1.f32462LIIL;
        int i = 0;
        boolean z = false;
        while (true) {
            LIll[] lIllArr = this.f21571ILiL;
            if (i >= lIllArr.length) {
                if (!z) {
                    return llLI1;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI12 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1(llLI1.f32434iIL, llLI1.f18426IIL, llLI1.f18431LlI1, this.f21572ilIlIiI);
                llLI12.f18429LLi1 = abstractC3741ILl;
                llLI12.f32462LIIL = abstractC3741ILlArr;
                if (abstractC3741ILl == null) {
                    abstractC3741ILl = abstractC3741ILlArr[0];
                }
                llLI12.f18430Lilil = abstractC3741ILl;
                if (abstractC3741ILl.I1()) {
                    llLI12.f18424ILlLl |= 1048576;
                }
                return llLI12;
            }
            LIll lIll = lIllArr[i];
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo602L11I = mo602L11I(i);
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilMo602L11I, llLI1)) {
                return lIll;
            }
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilMo602L11I, abstractC3741ILl)) {
                abstractC3741ILl = lIll;
            } else {
                if (abstractC3741ILlArr != null) {
                    int length = abstractC3741ILlArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilMo602L11I, abstractC3741ILlArr[i2])) {
                            if (abstractC3741ILlArr == llLI1.f32462LIIL) {
                                AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[length];
                                System.arraycopy(abstractC3741ILlArr, 0, abstractC3741ILlArr2, 0, length);
                                abstractC3741ILlArr = abstractC3741ILlArr2;
                            }
                            abstractC3741ILlArr[i2] = lIll;
                        }
                    }
                }
                i++;
            }
            z = true;
            i++;
        }
    }

    @Override // Il1iLLi.li1Ii1i
    public C3742il Ilil() {
        return this.f21572ilIlIiI;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IIi m601IiL(IiL iiL) {
        IL1Iii iL1Iii = new IL1Iii(this.f21572ilIlIiI, null, null);
        int length = this.f384lILiL.length;
        InterfaceC1178LlIl[] interfaceC1178LlIlArr = new InterfaceC1178LlIl[length + 1];
        iL1Iii.f384lILiL = interfaceC1178LlIlArr;
        System.arraycopy(this.f384lILiL, 0, interfaceC1178LlIlArr, 0, length);
        iL1Iii.f384lILiL[length] = iiL.f32438IL1Iii;
        iL1Iii.f21571ILiL = this.f21571ILiL;
        return iL1Iii;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo602L11I(int i) {
        return this.f21571ILiL[i].f398I1ILII1;
    }

    public boolean ILL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil, lil2);
    }

    public IIi(IiL iiL) {
        this(iiL.f18405ILl, iiL.f32437I1I, iiL.f32438IL1Iii);
    }
}
