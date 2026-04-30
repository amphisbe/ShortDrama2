package p185lil;

import Il1iLLi.C1187il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3736LLlI1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import p178lLIL.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lI11lLL extends AbstractC3707Lil {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public C3736LLlI1 f17931I1l;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public ILL f32092ii1IlLLL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public boolean f17932iI1II;

    public lI11lLL(ILL ill, int i, int i2) {
        super(null, i, i2);
        this.f32092ii1IlLLL = ill;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092 A[EDGE_INSN: B:38:0x0092->B:30:0x0092 BREAK  A[LOOP:0: B:12:0x0048->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[LOOP:0: B:12:0x0048->B:39:?, LOOP_END, SYNTHETIC] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lLL.iIl1il mo14023I(Il1iLLi.C1187il r6, lLL.i11LL r7, lLL.iIl1il r8) {
        /*
            r5 = this;
            boolean r0 = r5.f17932iI1II
            if (r0 == 0) goto L9
            lLL.丨i1丨1丨LL r0 = r7.Lil()
            goto Ld
        L9:
            lLL.丨i1丨1丨LL r0 = r7.m13015llL1ii()
        Ld:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r1 = r5.f32092ii1IlLLL
            lLL.iIl1il丨 r8 = r1.mo14023I(r6, r7, r8)
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r1 = r5.f32092ii1IlLLL
            r1.lI1I1(r6, r7, r8)
            int r1 = r8.m12953IIiI()
            if (r1 != 0) goto L2b
            丨11.I丨L r1 = r6.m872IiL()
            boolean r1 = r1.f19117iiIIi11
            if (r1 == 0) goto L2b
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r1 = r5.f32092ii1IlLLL
            r5.m14553i11i(r6, r7, r8, r1)
        L2b:
            r0.m13011LlLLL()
            r0.m13007IiL()
            Il1iLLi.ILL丨Ii r6 = r6.m924llI11I()
            int r6 = r6.m556LI1l(r8)
            r5.f32050LlIILI = r6
            l丨LIL.I1I r6 = r0.IL1Iii()
            r5.f32051liliiL1 = r6
            r6 = 5
            l丨丨il.iLiLI丨[] r6 = new p185lil.iLiLI[r6]
            r5.f32049LIIiL = r6
            r6 = 0
            r1 = r6
        L48:
            l丨丨il.iLiLI丨 r2 = r7.mo12943L11()
            if (r2 == 0) goto L6a
            l丨丨il.iLiLI丨[] r3 = r5.f32049LIIiL
            int r4 = r3.length
            if (r1 != r4) goto L5c
            int r4 = r1 * 2
            l丨丨il.iLiLI丨[] r4 = new p185lil.iLiLI[r4]
            r5.f32049LIIiL = r4
            java.lang.System.arraycopy(r3, r6, r4, r6, r1)
        L5c:
            l丨丨il.iLiLI丨[] r3 = r5.f32049LIIiL
            int r4 = r1 + 1
            r3[r1] = r2
            boolean r1 = r2.lI1I1()
            if (r1 == 0) goto L69
            goto L93
        L69:
            r1 = r4
        L6a:
            org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo r2 = r8.i1()
            r7.mo12944iILLl(r2)
            r7.LL1IL(r0)
            boolean r2 = r7 instanceof lLL.LiL1
            if (r2 == 0) goto L86
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii r2 = r7.f31154ilIlIiI
            boolean r3 = r2 instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.L1l
            if (r3 == 0) goto L8c
            org.greenrobot.eclipse.jdt.internal.compiler.ast.L丨1l r2 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.L1l) r2
            org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo r2 = r2.f32287LIL
            r8.IL1Iii(r2)
            goto L8c
        L86:
            if (r7 != r0) goto L8c
            r0.mo12982lIII(r8)
            goto L92
        L8c:
            lLL.丨i1丨1丨LL r7 = r7.m13008Ll1()
            if (r7 != 0) goto L48
        L92:
            r4 = r1
        L93:
            l丨丨il.iLiLI丨[] r7 = r5.f32049LIIiL
            int r8 = r7.length
            if (r4 == r8) goto L9f
            l丨丨il.iLiLI丨[] r8 = new p185lil.iLiLI[r4]
            r5.f32049LIIiL = r8
            java.lang.System.arraycopy(r7, r6, r8, r6, r4)
        L9f:
            org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo r6 = lLL.iIl1il.f31127ILil
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.lI11lLL.mo14023I(Il1iLLi.丨il, lLL.丨i1丨1丨LL, lLL.iIl1il丨):lLL.iIl1il丨");
    }

    @Override // p185lil.AbstractC3707Lil
    /* JADX INFO: renamed from: l丨 */
    public void mo14130l(C1187il c1187il, IiL iiL) {
        ILL ill;
        int i;
        if (this.f32048I1LI11 != null || (ill = this.f32092ii1IlLLL) == null || this.f17931I1l == null || (i = ill.mo14087l1L(c1187il).f18423lilIL) == 6) {
            return;
        }
        if (i == 7 || i == 8) {
            iiL.m13707IIiI(2);
        } else {
            iiL.m13707IIiI(1);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        if (!this.f17932iI1II) {
            IL1Iii.m14511I1L11L(i, stringBuffer).append("yield");
        }
        if (this.f32092ii1IlLLL != null) {
            stringBuffer.append(' ');
            this.f32092ii1IlLLL.mo14032LLil(i, stringBuffer);
        }
        stringBuffer.append(';');
        return stringBuffer;
    }

    @Override // p185lil.AbstractC3707Lil
    /* JADX INFO: renamed from: 丨1丨iIl */
    public void mo141311iIl(C1187il c1187il, IiL iiL) {
        this.f32092ii1IlLLL.mo14025ILI(c1187il, iiL, this.f17931I1l != null);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        ILL ill;
        if (iL1Iii.mo1377LLi(this, c1187il) && (ill = this.f32092ii1IlLLL) != null) {
            ill.iI(iL1Iii, c1187il);
        }
        iL1Iii.Li1l(this, c1187il);
    }

    @Override // p185lil.AbstractC3707Lil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        super.mo14051iILiiLl(c1187il);
        ILL ill = this.f32092ii1IlLLL;
        if (ill == null) {
            return;
        }
        C3736LLlI1 c3736LLlI1 = this.f17931I1l;
        if (c3736LLlI1 == null && !this.f17932iI1II) {
            if (c1187il.m872IiL().f19110L11I >= 3735552) {
                if (c1187il.m872IiL().f19114iI1LI) {
                    c1187il.mo559IlL1ll1().LLLLi(this);
                } else {
                    c1187il.mo559IlL1ll1().iIi111l(this);
                }
            }
        } else if (c3736LLlI1 == null && this.f17932iI1II && !ill.mo14036i1lL1l() && c1187il.m872IiL().f19110L11I >= 3670016 && c1187il.m872IiL().f19114iI1LI) {
            c1187il.mo559IlL1ll1().m16194LlI1(this.f32092ii1IlLLL);
            return;
        }
        this.f32092ii1IlLLL.mo14022IlL1ll1(c1187il);
    }
}
