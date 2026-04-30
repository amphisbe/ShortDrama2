package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.LiL1;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.l丨丨i11, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3711li11 extends LII implements L1l {

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public int f17946Ill;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public LiL1 f32107l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public int f17947I1IlL;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public Lil mo14194L1l(IL il2, int i) {
        return m14193II1LL(il2, false);
    }

    /* JADX INFO: renamed from: II丨丨1LL, reason: contains not printable characters */
    public final Lil m14193II1LL(AbstractC1188ili abstractC1188ili, boolean z) {
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        Lil lil = this.f32223LlIILI;
        if (lil != null) {
            return lil.Lil() ? this.f32223LlIILI : this.f32223LlIILI.llI();
        }
        Lil lilMo14049LllL = mo14049LllL(abstractC1188ili);
        this.f32223LlIILI = lilMo14049LllL;
        if (lilMo14049LllL == null) {
            return null;
        }
        if (lilMo14049LllL.Lil()) {
            if (lilMo14049LllL.mo646l() || lilMo14049LllL.iIlL1()) {
                this.f32223LlIILI = abstractC1188ili.llliI().m14942lIlii(lilMo14049LllL, true);
            }
            return this.f32223LlIILI;
        }
        I1I i1iM889iI1LI = abstractC1188ili.m889iI1LI(this.f32033LIL);
        if (i1iM889iI1LI instanceof LiL1) {
            this.f32107l11IL = (LiL1) i1iM889iI1LI;
        } else {
            lILi1lLl(abstractC1188ili);
        }
        return null;
    }

    @Override // p185lil.L1l
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public int mo14135L11I() {
        return this.f17947I1IlL;
    }

    @Override // p185lil.L1l
    /* JADX INFO: renamed from: L丨lLLL */
    public int mo14136LlLLL() {
        return this.f17946Ill;
    }

    public C3711li11(char[][] cArr, long[] jArr, int i, int i2) {
        super(cArr, jArr);
        this.f17946Ill = i;
        this.f17947I1IlL = i2;
        this.f18149lILiL |= 32768;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public void L11LlL(Lil lil, AbstractC1188ili abstractC1188ili, int i) {
        abstractC1188ili.mo559IlL1ll1().LiI1III(lil, this, abstractC1188ili.m867IIiI(), i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public void Li1iLi(Lil lil, AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().m15987Li(lil, this, abstractC1188ili.m867IIiI());
    }

    @Override // p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.ii(this, c1187il);
        iL1Iii.m1439li11(this, c1187il);
    }

    @Override // p185lil.LII, org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        iL1Iii.LlLl111l(this, il2);
        iL1Iii.iIilII1(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public void lILi1lLl(AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().m16261l1i1L(this, this.f32223LlIILI, abstractC1188ili.m867IIiI());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨1 */
    public Lil mo141581(C1187il c1187il, boolean z, int i) {
        return m14193II1LL(c1187il, z);
    }
}
