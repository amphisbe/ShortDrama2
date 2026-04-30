package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.IillIi;
import Il1iLLi.LiL1;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.ili丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ili11 extends ILI implements L1l {

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public int f17921Ill;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public int f17922i1i;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public LiL1 f17923I1IlL;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public Lil il(AbstractC1188ili abstractC1188ili, int i) {
        Lil lilLlI;
        L11I l11i;
        IL il2;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        Lil lil = this.f32223LlIILI;
        if (lil != null) {
            if (lil.Lil()) {
                return this.f32223LlIILI;
            }
            int iMo605lIlii = this.f32223LlIILI.mo605lIlii();
            if (iMo605lIlii == 1 || iMo605lIlii == 2 || iMo605lIlii == 5) {
                return this.f32223LlIILI.llI();
            }
            return null;
        }
        Lil lilMo14049LllL = mo14049LllL(abstractC1188ili);
        this.f32223LlIILI = lilMo14049LllL;
        if ((lilMo14049LllL instanceof L11I) && (il2 = (l11i = (L11I) lilMo14049LllL).f419lilli) != null && il2.f21688ILil == abstractC1188ili) {
            this.f32223LlIILI = new IillIi(new char[][]{l11i.f32434iIL}, (AbstractC3741ILl) this.f32223LlIILI, 1);
        }
        Lil lil2 = this.f32223LlIILI;
        if (lil2 == null) {
            return null;
        }
        if (lil2.Lil()) {
            if (m14522LlIl(this.f32223LlIILI, abstractC1188ili)) {
                Li1iLi(this.f32223LlIILI, abstractC1188ili);
            }
            if (this.f32223LlIILI.mo646l() || this.f32223LlIILI.iIlL1()) {
                this.f32223LlIILI = abstractC1188ili.llliI().m14942lIlii(this.f32223LlIILI, true);
            }
            return this.f32223LlIILI;
        }
        I1I i1iM889iI1LI = abstractC1188ili.m889iI1LI(new char[][]{this.f32113LIL});
        if (i1iM889iI1LI instanceof LiL1) {
            this.f17923I1IlL = (LiL1) i1iM889iI1LI;
        } else {
            if (this.f32223LlIILI.mo605lIlii() == 7 && (lilLlI = this.f32223LlIILI.llI()) != null && lilLlI.mo14863IL1iLI()) {
                this.f32223LlIILI = lilLlI;
                return lilLlI;
            }
            lILi1lLl(abstractC1188ili);
        }
        return null;
    }

    @Override // p185lil.L1l
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public int mo14135L11I() {
        return this.f17921Ill;
    }

    @Override // p185lil.L1l
    /* JADX INFO: renamed from: L丨lLLL */
    public int mo14136LlLLL() {
        return this.f17922i1i;
    }

    public ili11(char[] cArr, long j, int i, int i2) {
        super(cArr, j);
        this.f17922i1i = i;
        this.f17921Ill = i2;
        this.f18149lILiL |= 32768;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public void Li1iLi(Lil lil, AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().m15987Li(lil, this, abstractC1188ili.m867IIiI());
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.iIli(this, c1187il);
        iL1Iii.m1385LlLiLL(this, c1187il);
    }

    @Override // p185lil.ILI, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        iL1Iii.m1418iLiiI(this, il2);
        iL1Iii.m1359I(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public void lILi1lLl(AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().m16261l1i1L(this, this.f32223LlIILI, abstractC1188ili.m867IIiI());
    }
}
