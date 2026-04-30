package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.IillIi;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p18811.IL;

/* JADX INFO: renamed from: l丨丨il.l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class l extends C1iIl {
    @Override // p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    /* JADX INFO: renamed from: L11丨 */
    public boolean mo14046L11() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: Ll丨1 */
    public boolean mo696Ll1() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean mo14191() {
        return true;
    }

    @Override // p185lil.C1iIl, p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferLLL = this.f17948I1l.LLL(0, stringBuffer);
        stringBufferLLL.append(".super");
        return stringBufferLLL;
    }

    @Override // p185lil.C1iIl, p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        if ((this.f18149lILiL & 534773760) != 0) {
            c1187il.mo559IlL1ll1().m16218ii1(this);
            return null;
        }
        super.mo14022IlL1ll1(c1187il);
        Lil lil = this.f32223LlIILI;
        if (lil != null && !lil.Lil()) {
            c1187il.mo559IlL1ll1().m16233lILiL(this.f17948I1l.f32223LlIILI, this.f32223LlIILI, this);
            return null;
        }
        AbstractC3741ILl abstractC3741ILl = this.f17949iI1II;
        if (abstractC3741ILl == null) {
            return null;
        }
        if (abstractC3741ILl.f18423lilIL == 1) {
            c1187il.mo559IlL1ll1().li(this);
            return null;
        }
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = abstractC3741ILl.LII() ? this.f17949iI1II : this.f17949iI1II.mo581i1lL1l();
        this.f32223LlIILI = abstractC3741ILlMo581i1lL1l;
        return abstractC3741ILlMo581i1lL1l;
    }

    public l(TypeReference typeReference, int i, int i2) {
        super(typeReference, i, i2);
    }

    @Override // p185lil.C1iIl, p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.Ii(this, c1187il)) {
            this.f17948I1l.iI(iL1Iii, c1187il);
        }
        iL1Iii.Liil1L1l(this, c1187il);
    }

    @Override // p185lil.C1iIl
    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public int mo14190iIL(AbstractC3741ILl abstractC3741ILl, Lil lil, C1187il c1187il) {
        boolean z;
        int i;
        if (lil.LII()) {
            IL ilM872IiL = c1187il.m872IiL();
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = abstractC3741ILl.mo589L();
            int length = abstractC3741ILlArrMo589L.length;
            long j = ilM872IiL.f19115iILLL1;
            boolean z2 = true;
            if (j >= 3407872) {
                z = true;
            } else {
                z = false;
            }
            AbstractC3741ILl abstractC3741ILl2 = null;
            char[][] cArr = null;
            for (int i2 = 0; i2 < length; i2++) {
                if (Lil.m14849iI1iI(abstractC3741ILlArrMo589L[i2].mo569I1L11L(), lil)) {
                    abstractC3741ILl2 = abstractC3741ILlArrMo589L[i2];
                    this.f17949iI1II = abstractC3741ILl2;
                } else if (abstractC3741ILlArrMo589L[i2].mo569I1L11L().Liil1L1l(lil)) {
                    AbstractC3741ILl abstractC3741ILl3 = abstractC3741ILlArrMo589L[i2];
                    cArr = abstractC3741ILl3.f32435l1;
                    if (abstractC3741ILl2 == null) {
                        abstractC3741ILl2 = abstractC3741ILl3;
                    }
                    z2 = false;
                }
            }
            if (!z2 || !z) {
                this.f17949iI1II = null;
                if (z) {
                    i = 21;
                } else {
                    i = 29;
                }
                this.f32223LlIILI = new IillIi(cArr, abstractC3741ILl2, i);
            }
            return 0;
        }
        return super.mo14190iIL(abstractC3741ILl, lil, c1187il);
    }

    @Override // p185lil.C1iIl, p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL il2) {
        if (iL1Iii.m1388L(this, il2)) {
            this.f17948I1l.mo14048ii1(iL1Iii, il2);
        }
        iL1Iii.LL(this, il2);
    }
}
