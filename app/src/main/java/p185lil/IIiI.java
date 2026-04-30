package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IIiI extends ILL {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public char[] f17827I1l;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public I1I f17828iI1II;

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    private Lil m14050iiLL(AbstractC1188ili abstractC1188ili) {
        TypeReference typeReference;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        Lil lil = this.f32223LlIILI;
        if (lil != null) {
            if (lil.Lil()) {
                return this.f32223LlIILI;
            }
            return null;
        }
        I1I i1i = this.f17828iI1II;
        if (i1i == null || (typeReference = i1i.f17850Ill) == null) {
            return null;
        }
        Lil lilMo14049LllL = typeReference.mo14049LllL(abstractC1188ili);
        this.f32223LlIILI = lilMo14049LllL;
        typeReference.f32223LlIILI = lilMo14049LllL;
        Lil lil2 = this.f32223LlIILI;
        if (lil2 == null) {
            return null;
        }
        if ((typeReference instanceof ILI) && lil2.IL1().mo764lliiI1() != null && abstractC1188ili.m872IiL().f19115iILLL1 <= 3145728) {
            abstractC1188ili.mo559IlL1ll1().li1(this.f32219ilIlIiI, this.f32218ILiL, abstractC1188ili.m867IIiI());
        } else if ((typeReference instanceof LII) && (abstractC3741ILlMo764lliiI1 = this.f32223LlIILI.IL1().mo764lliiI1()) != null) {
            int i = 2;
            while (true) {
                AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
                if (abstractC3741ILlMo764lliiI1 == null) {
                    break;
                }
                i++;
            }
            int length = typeReference.lILIlI().length;
            if (length != i && length != i + this.f32223LlIILI.mo548I().f425ILlLl.length) {
                abstractC1188ili.mo559IlL1ll1().li1(typeReference.f32219ilIlIiI, typeReference.f32218ILiL, abstractC1188ili.m867IIiI());
            }
        }
        if (!this.f32223LlIILI.Lil()) {
            abstractC1188ili.mo559IlL1ll1().m16261l1i1L(typeReference, this.f32223LlIILI, abstractC1188ili.m867IIiI());
            return null;
        }
        if (m14522LlIl(this.f32223LlIILI, abstractC1188ili)) {
            abstractC1188ili.mo559IlL1ll1().m15987Li(this.f32223LlIILI, typeReference, abstractC1188ili.m867IIiI());
        }
        Lil lilM14942lIlii = abstractC1188ili.llliI().m14942lIlii(this.f32223LlIILI, true);
        this.f32223LlIILI = lilM14942lIlii;
        return lilM14942lIlii;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        I1I i1i = this.f17828iI1II;
        if (i1i != null) {
            i1i.LLL(i, stringBuffer);
            return stringBuffer;
        }
        char[] cArr = this.f17827I1l;
        if (cArr != null) {
            stringBuffer.append(cArr);
        }
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void mo14051iILiiLl(C1187il c1187il) {
        I1I i1i = this.f17828iI1II;
        if (i1i != null) {
            i1i.mo14051iILiiLl(c1187il);
        }
    }

    public IIiI(char[] cArr, int i, int i2, TypeReference typeReference) {
        this.f17827I1l = cArr;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
        this.f17828iI1II = new I1I(cArr, (((long) i) << 32) + ((long) i2), typeReference, 0);
        this.f18149lILiL |= 32768;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public Lil Lli(IL il2) {
        return m14050iiLL(il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        I1I i1i;
        if (iL1Iii.m14771(this, c1187il) && (i1i = this.f17828iI1II) != null) {
            i1i.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1363IIi(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        I1I i1i;
        if (iL1Iii.m1452L1l(this, il2) && (i1i = this.f17828iI1II) != null) {
            i1i.Li1l(iL1Iii, il2);
        }
        iL1Iii.m1375LIll(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        return m14050iiLL(c1187il);
    }
}
