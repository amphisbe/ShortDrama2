package p2841;

import Il1iLLi.C1189lL;
import Il1iLLi.I1L11L;
import Il1iLLi.LL;
import Il1iLLi.LiL1;
import L1IIlli.IL;
import L1IIlli.ILL;
import L1IIlli.InterfaceC1230il;
import L1IIlli.L11I;
import L1IIlli.iILLL1;
import L1IIlli.lLi1LL;
import com.tapjoy.TJAdUnitConstants;
import iiiL.InterfaceC3384l;
import iiiL.Ll1;
import iiiL.lIiI;
import java.util.List;
import java.util.Map;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.i1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119;
import org.greenrobot.eclipse.jdt.internal.compiler.env.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import org.greenrobot.eclipse.jdt.internal.core.C3748LLlI1;
import org.greenrobot.eclipse.jdt.internal.core.llliI;
import p077Li1.l1IIi1;
import p165lil.llI;
import p172ll1lLI.I1I;
import p185lil.IL11L;
import p185lil.LIll;
import p234LI.LlLI1;
import p259llii.L111;
import p2841.iI1iI;

/* JADX INFO: renamed from: 丨丨丨1.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C1152 extends lLi1LL {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f20951I;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f20952LIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public llI f20953LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public p046LIIi.IL1Iii f34480iI;

    /* JADX INFO: renamed from: 丨丨丨1.丨丨丨丨$IL1Iii */
    public class IL1Iii implements InterfaceC1230il {
        @Override // L1IIlli.InterfaceC1230il
        public boolean IL1Iii() {
            return false;
        }

        @Override // L1IIlli.InterfaceC1230il
        public boolean ILil() {
            return false;
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1.丨丨丨丨$ILil */
    public class ILil implements L11I {
        @Override // L1IIlli.L11I
        public void IL1Iii(IL il2) {
        }
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I I11li1(org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i, lIlii lilii, LllI11 lllI11, boolean z, boolean z2, boolean z3) throws Throwable {
        try {
            if (l11i == null) {
                this.f1078li11 = 0;
                m1638iILLL1(new lIlii[]{lilii});
                int i = this.f1070I1L11L;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        break;
                    }
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i2 = this.f1075iI1iI[i2];
                    if (l11i2 != null && l11i2.f18235Ill.f22099Ilil == lilii) {
                        l11i = l11i2;
                        break;
                    }
                    i2++;
                }
                if (l11i == null) {
                    l11i = this.f1075iI1iI[0];
                }
            } else {
                this.f1072ILLIi.m14929iILLL1(l11i, null);
                this.f1072ILLIi.m14955il();
            }
            if (lllI11 == null) {
                this.f1076ill.Il1iLLi(l11i);
            } else {
                int i3 = lllI11.f34235I1I;
                char[] cArrLil = lilii.Lil();
                int length = cArrLil.length;
                if (i3 >= 0 && i3 <= length) {
                    l11i.ILI1Ll(lllI11, l11i.f32303LIL);
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = lllI11.f34236IL1Iii;
                    if (iL1Iii != null) {
                        L111 l111 = this.f1076ill.f33865IL1Iii;
                        int[] iArr = l111.f20085L1l;
                        int i4 = l111.f20103iILLl;
                        l111.m16574iI1LI(cArrLil, l11i.f18235Ill);
                        IL11L il11l = lllI11.f34237ILil;
                        if (iL1Iii instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) {
                            ((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) iL1Iii).mo14100iI1LI(this.f1076ill, l11i);
                        } else if (il11l != null) {
                            if (iL1Iii instanceof LIll) {
                                ((LIll) iL1Iii).lLIL1(this.f1076ill, il11l, l11i);
                            } else if (iL1Iii instanceof IL11L) {
                                ((IL11L) iL1Iii).m14067IL1iLI(this.f1076ill, l11i);
                            }
                        }
                        L111 l1112 = this.f1076ill.f33865IL1Iii;
                        l1112.f20085L1l = iArr;
                        l1112.f20103iILLl = i4;
                    }
                }
            }
            C1189lL c1189lL = l11i.f32303LIL;
            if (c1189lL != null) {
                C3742il c3742il = this.f1072ILLIi;
                org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i3 = c3742il.f18606ILlLl;
                c3742il.f18606ILlLl = l11i;
                try {
                    c1189lL.m939iIL();
                    C1189lL c1189lL2 = l11i.f32303LIL;
                    if (c1189lL2 != null && z) {
                        c1189lL2.lILi1lLl(this.f1072ILLIi.li());
                    }
                    l11i.m14612iILiiLl();
                    if (z2) {
                        l11i.m14606LlLiLL();
                    }
                    if (z3) {
                        l11i.L1iI1();
                    }
                    l11i.m14616i11i();
                    this.f1072ILLIi.f18606ILlLl = l11i3;
                } finally {
                    this.f1072ILLIi.f18606ILlLl = l11i3;
                }
            }
            org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I[] l11iArr = this.f1075iI1iI;
            if (l11iArr != null) {
                l11iArr[0] = null;
            }
            this.f1079.IL1Iii(l11i.f18235Ill.m1568lIlii());
            return l11i;
        } catch (Error e) {
            e = e;
            mo1635IiL(e, l11i, null);
            throw e;
        } catch (AbortCompilation e2) {
            mo1637L11I(e2, l11i);
            return l11i == null ? this.f1075iI1iI[0] : l11i;
        } catch (RuntimeException e3) {
            e = e3;
            mo1635IiL(e, l11i, null);
            throw e;
        }
    }

    @Override // p18811.ILL
    public void IL1Iii(iILLl[] iilllArr, LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        ILil((lIlii) ((C3748LLlI1) iilllArr[0]).m152031iIl().m14463lIiI(), iL1Iii);
    }

    @Override // L1IIlli.lLi1LL, p18811.ILL
    public synchronized void ILil(lIlii lilii, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        super.ILil(lilii, iL1Iii);
    }

    @Override // L1IIlli.lLi1LL
    /* JADX INFO: renamed from: Ll丨1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I mo1636Ll1(org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i, lIlii lilii, boolean z, boolean z2, boolean z3) {
        return I11li1(l11i, lilii, null, z, z2, z3);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static C3832ill m17829ILl(org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i, char[] cArr, int i, Map map, boolean z, i1 i1Var, iI1iI.ILil iLil, int i2, llI lli2, boolean z2) {
        C38551 c38551;
        p2841.IL1Iii iL1IiiM17236lIiI = p2841.IL1Iii.m17236lIiI(i, TJAdUnitConstants.String.ENABLED.equals(map.get("org.greenrobot.eclipse.jdt.core.compiler.problem.enablePreviewFeatures")));
        long jM15572llL1ii = p18811.IL.m15572llL1ii((String) map.get("org.greenrobot.eclipse.jdt.core.compiler.source"));
        if (jM15572llL1ii == 0) {
            jM15572llL1ii = 3080192;
        }
        iL1IiiM17236lIiI.f34138ILL.f33806IL1Iii = jM15572llL1ii;
        long jM15572llL1ii2 = p18811.IL.m15572llL1ii((String) map.get("org.greenrobot.eclipse.jdt.core.compiler.compliance"));
        if (jM15572llL1ii2 != 0) {
            jM15572llL1ii = jM15572llL1ii2;
        }
        iL1IiiM17236lIiI.f34138ILL.f33808ILil = jM15572llL1ii;
        iL1IiiM17236lIiI.m17260li11(2);
        iILLL1 iilll1 = new iILLL1(map, z, lli2);
        if (z) {
            c38551 = new iI1iI(l11i.f32303LIL, i1Var, iLil, (i2 & 4) != 0, z2);
            iL1IiiM17236lIiI.iIilII1(Integer.MIN_VALUE | i2);
        } else {
            c38551 = new C38551();
            iL1IiiM17236lIiI.iIilII1(i2);
        }
        iL1IiiM17236lIiI.m17239ILLIi(c38551);
        iilll1.m17568lIiILl1(iL1IiiM17236lIiI);
        C3832ill c3832illM17606 = iilll1.m17606(l11i, cArr);
        c3832illM17606.m17663lIIiIlL(l11i.f18235Ill.m1563IiL());
        iL1IiiM17236lIiI.m17260li11(0);
        iL1IiiM17236lIiI.i1(iL1IiiM17236lIiI.ILL());
        return c3832illM17606;
    }

    public static p18811.IL Lil(Map map, boolean z) {
        p18811.IL il2 = new p18811.IL(map);
        il2.f19094I1L11L = z;
        il2.f19096ILLIi = z;
        il2.f32975LlLI1 = false;
        il2.f32979iIilII1 = true;
        il2.f19098I = true;
        return il2;
    }

    public static InterfaceC1230il LlLI1() {
        return new IL1Iii();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I m17830lIlii(lIlii lilii, LllI11 lllI11, Map map, int i) {
        if (lilii == null) {
            throw new IllegalStateException();
        }
        p18811.IL il2 = new p18811.IL(map);
        boolean z = (i & 2) != 0;
        il2.f19094I1L11L = z;
        il2.f19096ILLIi = z;
        il2.f19104LIl = (i & 8) != 0;
        I1I i1i = new I1I(new LlLI1(iILLL1.m1617IL(), il2, new p234LI.ILil()), false);
        org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11iM16875Il1 = i1i.m16875Il1(lilii, new IL(lilii, 0, 0, il2.f19126llL1ii));
        if (l11iM16875Il1.f18237iI1II) {
            l11iM16875Il1.f18233I1l = true;
            return l11iM16875Il1;
        }
        if (lllI11 != null) {
            char[] cArrM16565LIll = i1i.f33865IL1Iii.m16565LIll();
            int i2 = lllI11.f34235I1I;
            if (i2 >= 0 && i2 <= cArrM16565LIll.length) {
                l11iM16875Il1.ILI1Ll(lllI11, l11iM16875Il1.f32303LIL);
                org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = lllI11.f34236IL1Iii;
                if (iL1Iii != null) {
                    IL11L il11l = lllI11.f34237ILil;
                    if (iL1Iii instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) {
                        ((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) iL1Iii).mo14100iI1LI(i1i, l11iM16875Il1);
                        return l11iM16875Il1;
                    }
                    if (il11l != null) {
                        if (iL1Iii instanceof LIll) {
                            ((LIll) iL1Iii).lLIL1(i1i, il11l, l11iM16875Il1);
                            return l11iM16875Il1;
                        }
                        if (iL1Iii instanceof IL11L) {
                            ((IL11L) iL1Iii).m14067IL1iLI(i1i, l11iM16875Il1);
                            return l11iM16875Il1;
                        }
                    }
                }
            }
        } else {
            IL11L[] il11lArr = l11iM16875Il1.f32302LIIiL;
            if (il11lArr != null) {
                for (IL11L il11l2 : il11lArr) {
                    il11l2.m14067IL1iLI(i1i, l11iM16875Il1);
                }
            }
        }
        return l11iM16875Il1;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static L11I m17831llL1ii() {
        return new ILil();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I m17832lL(lIlii lilii, LlLLL llLLL, List list, LllI11 lllI11, Map map, i1 i1Var, int i, llI lli2) {
        InterfaceC3384l ll1;
        lIiI liii;
        try {
            if (llLLL == null) {
                l1IIi1.IL1Iii[] iL1IiiArr = new l1IIi1.IL1Iii[list.size()];
                list.toArray(iL1IiiArr);
                ll1 = new li1Ii1i(iL1IiiArr, null, lli2);
            } else {
                ll1 = new Ll1((org.greenrobot.eclipse.jdt.internal.core.lIlii) llLLL, i1Var, lli2);
            }
            try {
                liii = new lIiI(lli2);
            } catch (Throwable th) {
                th = th;
                liii = null;
            }
        } catch (Throwable th2) {
            th = th2;
            ll1 = null;
            liii = null;
        }
        try {
            p18811.IL ilLil = Lil(map, (i & 2) != 0);
            boolean z = (i & 8) != 0;
            ilLil.f19104LIl = z;
            C1152 c1152 = new C1152(ll1, LlLI1(), ilLil, m17831llL1ii(), liii, lli2, llLLL != null);
            boolean z2 = !z;
            org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11iI11li1 = c1152.I11li1(null, lilii, lllI11, true, z2, z2);
            if (c1152.f20952LIl) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11iM17830lIlii = m17830lIlii(lilii, lllI11, map, i);
                if (l11iI11li1 != null) {
                    IL il2 = l11iI11li1.f18235Ill;
                    int i2 = il2.f22095I1I;
                    if (i2 != 0) {
                        p046LIIi.IL1Iii[] iL1IiiArr2 = new p046LIIi.IL1Iii[i2];
                        l11iM17830lIlii.f18235Ill.f22096IL1Iii = iL1IiiArr2;
                        System.arraycopy(il2.f22096IL1Iii, 0, iL1IiiArr2, 0, i2);
                        l11iM17830lIlii.f18235Ill.f22095I1I = i2;
                    }
                } else {
                    p046LIIi.IL1Iii iL1Iii = c1152.f34480iI;
                    if (iL1Iii != null) {
                        IL il3 = l11iM17830lIlii.f18235Ill;
                        il3.f22095I1I = 1;
                        il3.f22096IL1Iii = new p046LIIi.IL1Iii[]{iL1Iii};
                    }
                }
                ll1.ILil(null);
                liii.f15644iILLL1 = null;
                return l11iM17830lIlii;
            }
            if (llliI.f18786ILLIi && (ll1 instanceof Ll1)) {
                Ll1 ll12 = (Ll1) ll1;
                System.out.println(Thread.currentThread() + " TIME SPENT in NameLoopkup#seekTypesInSourcePackage: " + ll12.f18750ill.f18793lliiI1 + "ms");
                System.out.println(Thread.currentThread() + " TIME SPENT in NameLoopkup#seekTypesInBinaryPackage: " + ll12.f18750ill.f32749LLL + "ms");
            }
            ll1.ILil(null);
            liii.f15644iILLL1 = null;
            return l11iI11li1;
        } catch (Throwable th3) {
            th = th3;
            if (ll1 != null) {
                ll1.ILil(null);
            }
            if (liii != null) {
                liii.f15644iILLL1 = null;
            }
            throw th;
        }
    }

    public final void iIi1(IL11L il11l) {
        IL11L[] il11lArr = il11l.f17831Ill;
        if (il11lArr != null) {
            for (IL11L il11l2 : il11lArr) {
                iIi1(il11l2);
            }
        }
        LL ll2 = il11l.f17837I1IlL;
        if (ll2 != null && (ll2.f18398iLLILi & 33554432) != 0) {
            il11l.f17837I1IlL = null;
        }
        C3733ILl[] c3733ILlArr = il11l.f31971LIL;
        if (c3733ILlArr != null) {
            for (C3733ILl c3733ILl : c3733ILlArr) {
                Il1iLLi.LlLLL llLLL = c3733ILl.f18158I1IlL;
                if (llLLL != null && (llLLL.f472lilIL & 33554432) != 0) {
                    c3733ILl.f18158I1IlL = null;
                }
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil[] iLilArr = il11l.f17833i1i;
        if (iLilArr != null) {
            for (org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil : iLilArr) {
                I1L11L i1l11l = iLil.f32231l11IL;
                if (i1l11l != null && (i1l11l.f359lilIL & 33554432) != 0) {
                    iLil.f32231l11IL = null;
                }
            }
        }
    }

    public void iIlLiL(org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i) {
        IL11L[] il11lArr = l11i.f32302LIIiL;
        if (il11lArr != null) {
            for (IL11L il11l : il11lArr) {
                iIi1(il11l);
            }
        }
    }

    @Override // L1IIlli.lLi1LL
    /* JADX INFO: renamed from: 丨il */
    public void mo1641il() {
        this.f1076ill = new I1I(this.f1074LlIl, false);
    }

    public C1152(InterfaceC1119 interfaceC1119, InterfaceC1230il interfaceC1230il, p18811.IL il2, L11I l11i, ILL ill, llI lli2, boolean z) {
        super(interfaceC1119, interfaceC1230il, il2, l11i, ill);
        this.f20952LIl = false;
        this.f20953LlLiLL = lli2;
        this.f20951I = z;
    }

    @Override // L1IIlli.lLi1LL
    /* JADX INFO: renamed from: I丨iL */
    public void mo1635IiL(Throwable th, org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i, IL il2) {
        super.mo1635IiL(th, l11i, il2);
        if (l11i != null) {
            iIlLiL(l11i);
        }
    }

    @Override // L1IIlli.lLi1LL
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public void mo1637L11I(AbortCompilation abortCompilation, org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11i) {
        super.mo1637L11I(abortCompilation, l11i);
        if (l11i != null) {
            iIlLiL(l11i);
        }
        this.f20952LIl = true;
        this.f34480iI = abortCompilation.problem;
    }
}
