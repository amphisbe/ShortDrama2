package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.丨1丨iIl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C1iIl extends C3712i {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public TypeReference f17948I1l;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public AbstractC3741ILl f17949iI1II;

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: l丨 */
    public iIl1il mo14082l(C1187il c1187il, i11LL i11ll, iIl1il iil1il, boolean z) {
        return iil1il;
    }

    @Override // p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferLLL = this.f17948I1l.LLL(0, stringBuffer);
        stringBufferLLL.append(".this");
        return stringBufferLLL;
    }

    /* JADX INFO: renamed from: iIL丨 */
    public int mo14190iIL(AbstractC3741ILl abstractC3741ILl, Lil lil, C1187il c1187il) {
        this.f17949iI1II = abstractC3741ILl;
        int i = 0;
        while (true) {
            AbstractC3741ILl abstractC3741ILl2 = this.f17949iI1II;
            if (abstractC3741ILl2 == null || !Lil.lIlIl(abstractC3741ILl2, lil)) {
                break;
            }
            i++;
            this.f17949iI1II = this.f17949iI1II.mo14788llI11I() ? null : this.f17949iI1II.mo764lliiI1();
        }
        return i;
    }

    @Override // p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        if (z) {
            if ((this.f18149lILiL & 8160) != 0) {
                iiL.LIiiILi(c1187il.Ili(this.f17949iI1II, true, false), this, this.f17949iI1II, c1187il);
            } else {
                iiL.m13758L11I();
            }
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        I1L11L i1l11lM560L1l;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        Lil lilM14638LI1l = this.f17948I1l.m14638LI1l(c1187il, true);
        if (lilM14638LI1l == null || !lilM14638LI1l.Lil()) {
            return null;
        }
        Lil lilMo569I1L11L = lilM14638LI1l.mo569I1L11L();
        if (lilMo569I1L11L instanceof AbstractC3741ILl) {
            this.f32223LlIILI = c1187il.llliI().m14943llL1ii((AbstractC3741ILl) lilMo569I1L11L);
        } else {
            this.f32223LlIILI = lilMo569I1L11L;
        }
        int iMo14190iIL = mo14190iIL(c1187il.lILIlI().f17837I1IlL, lilMo569I1L11L, c1187il);
        this.f18149lILiL = (this.f18149lILiL & (-8161)) | ((iMo14190iIL & 255) << 5);
        AbstractC3741ILl abstractC3741ILl = this.f17949iI1II;
        if (abstractC3741ILl == null) {
            if (this.f32223LlIILI.Lil()) {
                c1187il.mo559IlL1ll1().m16272I1(lilMo569I1L11L, this, false);
            }
            return this.f32223LlIILI;
        }
        c1187il.m895ii1(abstractC3741ILl, false);
        if (iMo14190iIL == 0) {
            illl(c1187il, null);
        }
        ILLIi iLLIiM900iLI = c1187il.m900iLI();
        if (iLLIiM900iLI != null && (i1l11lM560L1l = iLLIiM900iLI.m560L1l()) != null) {
            for (Lil lilMo764lliiI1 = i1l11lM560L1l.f21548Ll; lilMo764lliiI1 != null; lilMo764lliiI1 = lilMo764lliiI1.mo764lliiI1()) {
                if (Lil.m14849iI1iI(lilMo764lliiI1, this.f32223LlIILI)) {
                    this.f32223LlIILI = lilMo764lliiI1;
                    return lilMo764lliiI1;
                }
            }
        }
        return this.f32223LlIILI;
    }

    public C1iIl(TypeReference typeReference, int i, int i2) {
        super(i, i2);
        this.f17948I1l = typeReference;
        typeReference.f18149lILiL |= 1073741824;
        this.f32219ilIlIiI = typeReference.f32219ilIlIiI;
    }

    @Override // p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.Ii11i(this, c1187il)) {
            this.f17948I1l.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1412i1I1I1l(this, c1187il);
    }

    @Override // p185lil.C3712i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.i1iI(this, il2)) {
            this.f17948I1l.mo14048ii1(iL1Iii, il2);
        }
        iL1Iii.m1398iI1LI(this, il2);
    }
}
