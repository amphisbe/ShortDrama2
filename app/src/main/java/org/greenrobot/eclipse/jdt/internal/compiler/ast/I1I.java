package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I1I extends I11li1 {

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public static final char[] f32217l11IL = "set".toCharArray();

    /* JADX WARN: Illegal instructions before constructor call */
    public I1I(char[] cArr, long j, TypeReference typeReference, int i) {
        int i2 = (int) (j >>> 32);
        int i3 = (int) j;
        super(cArr, i2, i3);
        this.f31997liliiL1 = i3;
        this.f17849I1l = i;
        this.f17850Ill = typeReference;
        if (typeReference != null) {
            this.f18149lILiL |= typeReference.f18149lILiL & 1048576;
        }
        this.f18149lILiL |= 1073741828;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1
    public boolean iIlL1() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1
    public boolean lLIL1() {
        return false;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IIi1II(ILLIi iLLIi, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        ILil iLilM5611;
        I1L11L i1l11l;
        IIiI iIiI = this.f18146I1IlL;
        if (iIiI == null) {
            this.f18146I1IlL = new IIiI(this, lil, this.f17849I1l, iLLIi);
        } else if (!iIiI.f473ILlLl.Lil() && (iLilM5611 = iLLIi.m5611()) != null && (i1l11l = iLilM5611.f32231l11IL) != null) {
            i1l11l.f358ilILI |= 512;
        }
        IIiI iIiI2 = this.f18146I1IlL;
        if ((iIiI2.f475i1iIiI & 8589934592L) == 0) {
            IL1Iii.i1(iLLIi, this.f31994LIL, iIiI2, true);
            if (iLLIi.m872IiL().f19110L11I >= 3407872) {
                Annotation.lLi(this.f17850Ill, iLLIi, this.f31994LIL);
                iLLIi.m892iL11ll(this.f18146I1IlL.f475i1iIiI, this.f17850Ill, this.f31994LIL);
            }
        }
        IIiI iIiI3 = this.f18146I1IlL;
        iIiI3.f365ilILI = this;
        return iIiI3.f473ILlLl;
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public boolean m14508IL11L() {
        TypeReference typeReference = this.f17850Ill;
        return (typeReference == null || (typeReference.f18149lILiL & 16384) == 0) ? false : true;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil L1ii1(C1187il c1187il) {
        boolean z;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14638LI1l = this.f17850Ill.m14638LI1l(c1187il, true);
        if (lilM14638LI1l != null) {
            int iMo507llL1ii = lilM14638LI1l.mo507llL1ii();
            if (iMo507llL1ii != 260) {
                if (iMo507llL1ii == 4100) {
                    c1187il.mo559IlL1ll1().IiLIl1I(lilM14638LI1l, this);
                    z = true;
                }
                z = false;
            } else {
                if (lilM14638LI1l.mo14859lIIiIlL()) {
                    c1187il.mo559IlL1ll1().lii1(lilM14638LI1l, this);
                    z = true;
                }
                z = false;
            }
            if (lilM14638LI1l.m14860li11(21, true) == null && lilM14638LI1l.Lil()) {
                c1187il.mo559IlL1ll1().LIlLi(this.f17850Ill, lilM14638LI1l);
                z = true;
            }
        } else {
            z = true;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM898ill = c1187il.m898ill(this.f17851i1i, 3, this, false);
        if (i1iM898ill != null && i1iM898ill.Lil()) {
            if ((i1iM898ill instanceof IIiI) && this.f31995LlIILI == 0) {
                c1187il.mo559IlL1ll1().m16236l1(this);
            } else {
                c1187il.mo559IlL1ll1().m15981L1lI(this, i1iM898ill, false);
            }
        }
        if ((this.f17850Ill.f18149lILiL & 536870912) != 0) {
            Il1iLLi.iIlLiL iillil = new Il1iLLi.iIlLiL(this, lilM14638LI1l, this.f17849I1l | 16, false);
            this.f18146I1IlL = iillil;
            iillil.f475i1iIiI |= 4096;
        } else {
            this.f18146I1IlL = new Il1iLLi.iIlLiL(this, lilM14638LI1l, this.f17849I1l, false);
        }
        IL1Iii.i1(c1187il, this.f31994LIL, this.f18146I1IlL, true);
        Annotation.lLi(this.f17850Ill, c1187il, this.f31994LIL);
        if (c1187il.m872IiL().f19117iiIIi11 && (this.f17850Ill.lLi(TypeReference.AnnotationPosition.ANY) || TypeReference.m14633IlLLl(this.f31994LIL))) {
            c1187il.mo559IlL1ll1().m16086lIiII(this.f17850Ill);
        }
        c1187il.IliI(this.f18146I1IlL);
        this.f18146I1IlL.mo774L111(iILLL1.f32995IL1Iii);
        if (z) {
            return null;
        }
        return lilM14638LI1l;
    }

    public boolean L1li1(TypeReference.AnnotationPosition annotationPosition) {
        if (TypeReference.m14633IlLLl(this.f31994LIL)) {
            return true;
        }
        TypeReference typeReference = this.f17850Ill;
        return typeReference != null && typeReference.lLi(annotationPosition);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1, p185lil.ILil
    /* JADX INFO: renamed from: l丨 */
    public int mo14089l() {
        return (this.f18149lILiL & 4) != 0 ? 5 : 4;
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public boolean m14510i() {
        return (this.f18149lILiL & 2) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer);
        IL1Iii.m14512ILLIi(this.f17849I1l, stringBuffer);
        Annotation[] annotationArr = this.f31994LIL;
        if (annotationArr != null) {
            IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
            stringBuffer.append(' ');
        }
        TypeReference typeReference = this.f17850Ill;
        if (typeReference == null) {
            stringBuffer.append("<no type> ");
        } else {
            typeReference.LLL(0, stringBuffer).append(' ');
        }
        stringBuffer.append(this.f17851i1i);
        return stringBuffer;
    }

    public void Li1l(L1IIlli.IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.i11LI(this, il2)) {
            Annotation[] annotationArr = this.f31994LIL;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f31994LIL[i].mo14048ii1(iL1Iii, il2);
                }
            }
            TypeReference typeReference = this.f17850Ill;
            if (typeReference != null) {
                typeReference.mo14048ii1(iL1Iii, il2);
            }
        }
        iL1Iii.m1346I11IIi(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.mo1368L11Li(this, c1187il)) {
            Annotation[] annotationArr = this.f31994LIL;
            if (annotationArr != null) {
                int length = annotationArr.length;
                for (int i = 0; i < length; i++) {
                    this.f31994LIL[i].iI(iL1Iii, c1187il);
                }
            }
            TypeReference typeReference = this.f17850Ill;
            if (typeReference != null) {
                typeReference.iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1471llI11I(this, c1187il);
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14509iliiL(ILLIi iLLIi, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, boolean z) {
        ILil iLilM5611;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIi1II = IIi1II(iLLIi, lil);
        boolean z2 = false;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM898ill = iLLIi.m898ill(this.f17851i1i, 3, this, false);
        if (i1iM898ill != null && i1iM898ill.Lil()) {
            if ((i1iM898ill instanceof IIiI) && this.f31995LlIILI == 0) {
                if ((this.f18149lILiL & 2097152) != 0 && iLLIi.m886iI1L1Ll()) {
                    iLLIi.mo559IlL1ll1().iI1Lll(this);
                } else {
                    iLLIi.mo559IlL1ll1().m16236l1(this);
                }
            } else {
                if ((i1iM898ill instanceof LlLLL) && (iLLIi.LLI() || ((iLilM5611 = iLLIi.m5611()) != null && p046LIIi.ILil.m1941IIiI(f32217l11IL, iLilM5611.f32233liliiL1)))) {
                    z2 = true;
                }
                iLLIi.mo559IlL1ll1().m15981L1lI(this, i1iM898ill, z2);
            }
        }
        iLLIi.IliI(this.f18146I1IlL);
        this.f18146I1IlL.f21556Il1 = z ? 1 : 0;
        return lilIIi1II;
    }

    @Override // p185lil.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferLLL = LLL(i, stringBuffer);
        stringBufferLLL.append(';');
        return stringBufferLLL;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public I1I(char[] cArr, long j, TypeReference typeReference, int i, boolean z) {
        int i2 = (int) (j >>> 32);
        int i3 = (int) j;
        super(cArr, i2, i3);
        this.f31997liliiL1 = i3;
        this.f17849I1l = i;
        this.f17850Ill = typeReference;
        if (typeReference != null) {
            this.f18149lILiL |= typeReference.f18149lILiL & 1048576;
        }
        this.f18149lILiL |= 1073741830;
    }
}
