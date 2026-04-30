package Il1iLLi;

import java.util.ArrayList;
import java.util.List;
import lLL.i11LL;
import lLL.iIl1il;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.L11I;
import p178lLIL.IiL;
import p185lil.IL11L;
import p185lil.IillIi;
import p185lil.llL1ii;
import p18811.iILLL1;

/* JADX INFO: renamed from: Il1iLLi.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C1187il extends AbstractC1188ili {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public C1187il[] f21682ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public llL1ii f487ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f488IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f21683Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public L111 f21684LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC1188ili[] f489Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f490L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f491iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f492lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public iIl1il f493lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public List f494llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IIiI[] f495lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f496il;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final AbstractC1185IiIi[] f21680iIi1 = new AbstractC1185IiIi[0];

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final AbstractC1185IiIi[] f21681iIlLiL = new AbstractC1185IiIi[0];

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final AbstractC1185IiIi[] f21679I11li1 = new AbstractC1185IiIi[0];

    public C1187il(C1187il c1187il) {
        this(c1187il, true);
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I m842IlILil(char[][] cArr, InterfaceC1178LlIl interfaceC1178LlIl) {
        int i;
        int length = cArr.length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM898ill = m898ill(cArr[0], 23, interfaceC1178LlIl, true);
        if (!i1iM898ill.Lil()) {
            return i1iM898ill;
        }
        if (i1iM898ill instanceof LiL1) {
            int i2 = 1;
            while (i2 < length) {
                i = i2 + 1;
                i1iM898ill = ((LiL1) i1iM898ill).m676L11(cArr[i2], mo878LL(), i < length);
                if (i1iM898ill == null) {
                    return i == length ? new IillIi(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i), null, 1) : new C1iIl(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i), 1);
                }
                if (!(i1iM898ill instanceof AbstractC3741ILl)) {
                    i2 = i;
                } else {
                    if (!i1iM898ill.Lil()) {
                        return new IillIi(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i), (AbstractC3741ILl) ((AbstractC3741ILl) i1iM898ill).llI(), i1iM898ill.mo605lIlii());
                    }
                    AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) i1iM898ill;
                    if (!abstractC3741ILl.mo627L111(this)) {
                        return new IillIi(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i), abstractC3741ILl, 2);
                    }
                }
            }
            return i1iM898ill;
        }
        i = 1;
        if (i1iM898ill instanceof AbstractC3741ILl) {
            while (i < length) {
                AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) i1iM898ill;
                int i3 = i + 1;
                char[] cArr2 = cArr[i];
                LlLLL llLLLLL1IL = LL1IL(abstractC3741ILl2.mo773LLlI1(this, interfaceC1178LlIl.I1I(), interfaceC1178LlIl.mo7031()), cArr2, interfaceC1178LlIl, true);
                if (llLLLLL1IL == null) {
                    AbstractC3741ILl abstractC3741ILlM926LLlI1 = m926LLlI1(cArr2, abstractC3741ILl2);
                    if (abstractC3741ILlM926LLlI1 == null) {
                        return new C1iIl(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i3), abstractC3741ILl2, 1);
                    }
                    if (!abstractC3741ILlM926LLlI1.Lil()) {
                        return new IillIi(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i3), (AbstractC3741ILl) abstractC3741ILlM926LLlI1.llI(), abstractC3741ILlM926LLlI1.mo605lIlii());
                    }
                    i1iM898ill = abstractC3741ILlM926LLlI1;
                    i = i3;
                } else {
                    if (!llLLLLL1IL.Lil()) {
                        return new LII(llLLLLL1IL, llLLLLL1IL.f21620lili, p046LIIi.ILil.Lil(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i3), FilenameUtils.EXTENSION_SEPARATOR), llLLLLL1IL.mo605lIlii());
                    }
                    if (!llLLLLL1IL.m711L11()) {
                        return new LII(llLLLLL1IL, llLLLLL1IL.f21620lili, p046LIIi.ILil.Lil(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i3), FilenameUtils.EXTENSION_SEPARATOR), 7);
                    }
                    i = i3;
                    i1iM898ill = llLLLLL1IL;
                }
            }
            return i1iM898ill;
        }
        AbstractC1185IiIi abstractC1185IiIi = (AbstractC1185IiIi) i1iM898ill;
        while (i < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = abstractC1185IiIi.f473ILlLl;
            if (lil == null) {
                return new LII(null, null, p046LIIi.ILil.Lil(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i), FilenameUtils.EXTENSION_SEPARATOR), 1);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo773LLlI1 = lil.mo773LLlI1(this, interfaceC1178LlIl.I1I(), interfaceC1178LlIl.mo7031());
            int i4 = i + 1;
            LlLLL llLLLLL1IL2 = LL1IL(lilMo773LLlI1, cArr[i], interfaceC1178LlIl, true);
            if (llLLLLL1IL2 == null) {
                return new LII(null, lilMo773LLlI1 instanceof AbstractC3741ILl ? (AbstractC3741ILl) lilMo773LLlI1 : null, p046LIIi.ILil.Lil(p046LIIi.ILil.m1953LlLiLL(cArr, 0, i4), FilenameUtils.EXTENSION_SEPARATOR), 1);
            }
            if (!llLLLLL1IL2.Lil()) {
                return llLLLLL1IL2;
            }
            abstractC1185IiIi = llLLLLL1IL2;
            i = i4;
        }
        return abstractC1185IiIi;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0142, code lost:
    
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r6, r10) != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0144, code lost:
    
        if (r11 != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x014a, code lost:
    
        if (r6.iIilII1(r10) == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x014c, code lost:
    
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object[] Ili(org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1187il.Ili(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l, boolean, boolean):java.lang.Object[]");
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public IIiI mo844IIi(char[] cArr) {
        int length = cArr.length;
        for (int i = this.f491iILLL1 - 1; i >= 0; i--) {
            IIiI iIiI = this.f495lLi1LL[i];
            char[] cArr2 = iIiI.f474II;
            if (cArr2.length == length && p046LIIi.ILil.I11li1(cArr2, cArr)) {
                return iIiI;
            }
        }
        return null;
    }

    public AbstractC1185IiIi[] LLii1I(IIiI iIiI) {
        LlLLL llLLLLlIILI;
        lI11lLL li11lllIIL;
        lI11lLL li11lllM14650Lii1ii;
        ILLIi iLLIiM924llI11I = m924llI11I();
        LL llM922lL = iLLIiM924llI11I.m922lL();
        C1187il c1187il = iIiI.f21558iLl;
        if (c1187il == null || iLLIiM924llI11I == c1187il.m924llI11I()) {
            return new AbstractC1185IiIi[]{iIiI};
        }
        if (iLLIiM924llI11I.lLIL1() && (li11lllM14650Lii1ii = ((org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) iLLIiM924llI11I.f370lL).m14650Lii1ii(iIiI)) != null) {
            return new AbstractC1185IiIi[]{li11lllM14650Lii1ii};
        }
        if (iLLIiM924llI11I.m557il1L() && llM922lL.m14865IillIi() && (li11lllIIL = ((iIl1il) llM922lL).iIL(iIiI)) != null) {
            return new AbstractC1185IiIi[]{li11lllIIL};
        }
        if (iLLIiM924llI11I.f21563I11L || (llLLLLlIILI = llM922lL.LlIILI(iIiI)) == null) {
            return null;
        }
        return new AbstractC1185IiIi[]{llLLLLlIILI};
    }

    public final boolean l1L(I1L11L i1l11l, I1L11L i1l11l2, InterfaceC1178LlIl interfaceC1178LlIl) {
        if (i1l11l2 == null || !i1l11l2.Lil() || i1l11l2.mo503iILiiLl() == i1l11l.mo503iILiiLl() || !iIilII1.m730ill(i1l11l2, i1l11l, llliI())) {
            return true;
        }
        mo559IlL1ll1().m16186Li(interfaceC1178LlIl, i1l11l, i1l11l2.f21552lili);
        return false;
    }

    public String toString() {
        return LLIIllII(0);
    }

    public C1187il(C1187il c1187il, boolean z) {
        this(1, c1187il);
        this.f495lLi1LL = new IIiI[5];
        if (z) {
            c1187il.l11(this);
        }
        this.f488IiL = c1187il.f491iILLL1;
    }

    public void I1i1LL1(int i, int i2, IiL iiL) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1 i11li1;
        this.f490L11I = i2;
        this.f496il = i2;
        int i3 = this.f491iILLL1;
        boolean z = i < i3;
        int i4 = this.f492lIiI;
        boolean z2 = i4 > 0;
        int i5 = 0;
        while (true) {
            if (!z && !z2) {
                break;
            }
            if (!z2 || (z && this.f489Ll1[i5].mo849L() > i)) {
                IIiI iIiI = this.f495lLi1LL[i];
                boolean z3 = iIiI.f21556Il1 > 0 && iIiI.I11L() == iILLL1.f32995IL1Iii;
                if (iIiI.f21556Il1 == 0 && (i11li1 = iIiI.f365ilILI) != null && (i11li1.f18149lILiL & 1073741824) != 0) {
                    if (iIiI.mo533()) {
                        mo559IlL1ll1().li11LIL(iIiI.f365ilILI);
                    } else {
                        mo559IlL1ll1().m16060ii1(iIiI.f365ilILI);
                    }
                }
                if (!z3 && iIiI.f365ilILI != null && m872IiL().f32974Lil) {
                    if (iIiI.f21556Il1 == 0) {
                        iIiI.f21556Il1 = 1;
                    }
                    z3 = true;
                }
                if (z3) {
                    if (iIiI.f365ilILI != null) {
                        iiL.m13742LLLlI11(iIiI);
                    }
                    iIiI.f21560lili = this.f490L11I;
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iIiI.f473ILlLl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl) || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iIiI.f473ILlLl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii)) {
                        this.f490L11I += 2;
                    } else {
                        this.f490L11I++;
                    }
                    if (this.f490L11I > 65535) {
                        p234LI.LlLI1 llLI1Mo559IlL1ll1 = mo559IlL1ll1();
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = iIiI.f365ilILI;
                        if (iL1Iii == null) {
                            iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) m924llI11I().f370lL;
                        }
                        llLI1Mo559IlL1ll1.m16252LL1i1(iIiI, iL1Iii);
                    }
                } else {
                    iIiI.f21560lili = -1;
                }
                i++;
                z = i < i3;
            } else {
                AbstractC1188ili abstractC1188ili = this.f489Ll1[i5];
                if (abstractC1188ili instanceof C1187il) {
                    C1187il c1187il = (C1187il) abstractC1188ili;
                    c1187il.I1i1LL1(0, c1187il.f21682ILL == null ? this.f490L11I : c1187il.m841IiL(), iiL);
                    int i6 = c1187il.f496il;
                    if (i6 > this.f496il) {
                        this.f496il = i6;
                    }
                }
                i5++;
                z2 = i5 < i4;
            }
        }
        int i7 = this.f490L11I;
        if (i7 > this.f496il) {
            this.f496il = i7;
        }
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public int m841IiL() {
        int i;
        C1187il[] c1187ilArr = this.f21682ILL;
        int i2 = -1;
        if (c1187ilArr == null) {
            return -1;
        }
        int length = c1187ilArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            C1187il c1187il = this.f21682ILL[i3];
            if (c1187il != null && (i = c1187il.f496il) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final void m843IlLLl(IIiI iIiI) {
        int i = iIiI.f472lilIL;
        if ((4194304 & i) != 0 && iIiI.f365ilILI != null) {
            mo559IlL1ll1().LLii1I(iIiI.f365ilILI, this instanceof ILLIi);
        }
        if ((65519 & i) != 0 && iIiI.f365ilILI != null) {
            mo559IlL1ll1().m16099li1(iIiI.f365ilILI, this instanceof ILLIi);
        }
        iIiI.f472lilIL = i;
    }

    public void LI1(IIiI iIiI) {
        ILLIi iLLIiM924llI11I;
        C1187il c1187il = iIiI.f21558iLl;
        if (c1187il == null) {
            return;
        }
        int i = 0;
        for (AbstractC1188ili abstractC1188ili = this; c1187il != abstractC1188ili; abstractC1188ili = abstractC1188ili.f21688ILil) {
            int i2 = abstractC1188ili.f21687IL1Iii;
            if (i2 != 2) {
                if (i2 == 3) {
                    i++;
                }
            } else if (abstractC1188ili.lLIL1()) {
                ((org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) abstractC1188ili.mo875LIIlL()).illl(iIiI);
            }
        }
        if (i == 0 || c1187il.m924llI11I() == (iLLIiM924llI11I = m924llI11I())) {
            return;
        }
        iIl1il iil1il = (iIl1il) m922lL();
        if (iil1il.lI1I1()) {
            if (iLLIiM924llI11I.m557il1L()) {
                iil1il.m760IlL(iIiI);
            } else {
                iil1il.m759Il1Ll1(iIiI);
            }
        }
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public int m846Lii1ii() {
        if (this instanceof ILLIi) {
            return -1;
        }
        C1187il c1187il = (C1187il) this.f21688ILil;
        AbstractC1188ili[] abstractC1188iliArr = c1187il.f489Ll1;
        int i = c1187il.f492lIiI;
        for (int i2 = 0; i2 < i; i2++) {
            if (abstractC1188iliArr[i2] == this) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public final void m847LilI(IL11L il11l, AbstractC3741ILl abstractC3741ILl) {
        new IL(this, il11l).m14796LilI(m922lL(), abstractC3741ILl);
        for (ILLIi iLLIiM924llI11I = m924llI11I(); iLLIiM924llI11I != null; iLLIiM924llI11I = iLLIiM924llI11I.iIlLiL()) {
            p18811.Lil lil = iLLIiM924llI11I.f370lL;
            if (!(lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL)) {
                return;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL iillil = (org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) lil;
            ILLIi iLLIi = iillil.f32333iLl;
            if (!iLLIi.f21563I11L && !iLLIi.f21565llliI) {
                iillil.f32268l1LIiIl = true;
            }
        }
    }

    public String i1iL1(int i) {
        String str = IOUtils.LINE_SEPARATOR_UNIX;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            str = String.valueOf(str) + "\t";
        }
        String str2 = String.valueOf(str) + "--- Block Scope ---";
        String str3 = String.valueOf(str) + "\t";
        String str4 = String.valueOf(str2) + str3 + "locals:";
        for (int i2 = 0; i2 < this.f491iILLL1; i2++) {
            str4 = String.valueOf(str4) + str3 + "\t" + this.f495lLi1LL[i2].toString();
        }
        return String.valueOf(str4) + str3 + "startIndex = " + this.f488IiL;
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public void m848iIL(iIl1il iil1il, iIl1il iil1il2) {
        int iM12948IIi;
        List list = this.f494llL1ii;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll1 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1) this.f494llL1ii.get(i);
                if (ll1.f18209Lii != null) {
                    if (iil1il.LlLI1(ll1.f18146I1IlL) && iil1il2.mo12970llL1ii(ll1.f18209Lii)) {
                        iil1il2.mo12957L111(ll1.f18146I1IlL);
                    } else if (iil1il2.LlLI1(ll1.f18146I1IlL) && iil1il.mo12970llL1ii(ll1.f18209Lii)) {
                        iil1il.mo12957L111(ll1.f18146I1IlL);
                    } else {
                        UnconditionalFlowInfo unconditionalFlowInfo = iIl1il.f31127ILil;
                        if (iil1il != unconditionalFlowInfo && iil1il2 != unconditionalFlowInfo) {
                            for (int i2 = i + 1; i2 < size; i2++) {
                                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll12 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1) this.f494llL1ii.get(i2);
                                if (ll1.f18209Lii == ll12.f18209Lii) {
                                    boolean zMo12975il = iil1il.mo12975il(ll1.f18146I1IlL);
                                    boolean zMo12975il2 = iil1il2.mo12975il(ll1.f18146I1IlL);
                                    boolean zMo12975il3 = iil1il.mo12975il(ll12.f18146I1IlL);
                                    boolean zMo12975il4 = iil1il2.mo12975il(ll12.f18146I1IlL);
                                    if (!zMo12975il && zMo12975il2 && zMo12975il3 && !zMo12975il4) {
                                        iM12948IIi = iIl1il.m12948IIi(iil1il.m12958LlIl(ll12.f18146I1IlL), iil1il2.m12958LlIl(ll1.f18146I1IlL));
                                    } else if (zMo12975il && !zMo12975il2 && !zMo12975il3 && zMo12975il4) {
                                        iM12948IIi = iIl1il.m12948IIi(iil1il.m12958LlIl(ll1.f18146I1IlL), iil1il2.m12958LlIl(ll12.f18146I1IlL));
                                    }
                                    iil1il.llI(ll1.f18146I1IlL, iM12948IIi);
                                    iil1il2.llI(ll1.f18146I1IlL, iM12948IIi);
                                    ll1.f18209Lii.f21557iIiII = ll1;
                                    iil1il.llI(ll12.f18146I1IlL, 4);
                                    iil1il2.llI(ll12.f18146I1IlL, 4);
                                }
                            }
                        }
                    }
                }
            }
        }
        AbstractC1188ili abstractC1188ili = this.f21688ILil;
        if (abstractC1188ili instanceof C1187il) {
            ((C1187il) abstractC1188ili).m848iIL(iil1il, iil1il2);
        }
    }

    public final void il(org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, int i) {
        if (iL1Iii != null) {
            ll1.m14595Lii(iL1Iii, i);
        } else {
            ll1.m14592iLl(mo559IlL1ll1(), null, i);
        }
    }

    public void l11(AbstractC1188ili abstractC1188ili) {
        int i = this.f492lIiI;
        AbstractC1188ili[] abstractC1188iliArr = this.f489Ll1;
        if (i == abstractC1188iliArr.length) {
            AbstractC1188ili[] abstractC1188iliArr2 = new AbstractC1188ili[i * 2];
            this.f489Ll1 = abstractC1188iliArr2;
            System.arraycopy(abstractC1188iliArr, 0, abstractC1188iliArr2, 0, i);
        }
        AbstractC1188ili[] abstractC1188iliArr3 = this.f489Ll1;
        int i2 = this.f492lIiI;
        this.f492lIiI = i2 + 1;
        abstractC1188iliArr3[i2] = abstractC1188ili;
    }

    public void lLi(org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll1) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll12 = ll1.f32278Ll11LL11;
        if (ll12 != null) {
            ll12.m14589iL11ll();
            ll1.f32278Ll11LL11 = null;
        }
        List list = this.f494llL1ii;
        if (list == null || !list.remove(ll1)) {
            AbstractC1188ili abstractC1188ili = this.f21688ILil;
            if (abstractC1188ili instanceof C1187il) {
                ((C1187il) abstractC1188ili).lLi(ll1);
            }
        }
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public int mo849L() {
        return this.f488IiL;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public final void m850iIli1(IL11L il11l) {
        IL il2 = new IL(this, il11l);
        l11(il2);
        il2.IlILI(m922lL());
        for (ILLIi iLLIiM924llI11I = m924llI11I(); iLLIiM924llI11I != null; iLLIiM924llI11I = iLLIiM924llI11I.iIlLiL()) {
            p18811.Lil lil = iLLIiM924llI11I.f370lL;
            if (!(lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL)) {
                return;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL iillil = (org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) lil;
            ILLIi iLLIi = iillil.f32333iLl;
            if (!iLLIi.f21563I11L && !iLLIi.f21565llliI) {
                iillil.f32268l1LIiIl = true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ee, code lost:
    
        if ((r18 & 1) == 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f2, code lost:
    
        if ((r6 instanceof Il1iLLi.LlLLL) == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f4, code lost:
    
        r2 = (Il1iLLi.LlLLL) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fb, code lost:
    
        if (r2.m711L11() != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010d, code lost:
    
        return new Il1iLLi.LII(r2, r2.f21620lili, p046LIIi.ILil.Lil(p046LIIi.ILil.m1953LlLiLL(r17, 0, r11), org.apache.commons.io.FilenameUtils.EXTENSION_SEPARATOR), 7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010e, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0111, code lost:
    
        if ((r18 & 4) == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0115, code lost:
    
        if ((r6 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0117, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0121, code lost:
    
        return new Il1iLLi.C1iIl(p046LIIi.ILil.m1953LlLiLL(r17, 0, r11), (int) r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I m851IiL(char[][] r17, int r18, Il1iLLi.InterfaceC1178LlIl r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1187il.m851IiL(char[][], int, Il1iLLi.LlIl丨, boolean):org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I");
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public int m852I(org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll1) {
        if (this.f494llL1ii == null) {
            this.f494llL1ii = new ArrayList(3);
        }
        this.f494llL1ii.add(ll1);
        ILLIi iLLIiLl1 = Ll1();
        int i = iLLIiLl1.f368LlLLL;
        iLLIiLl1.f368LlLLL = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public void m853LllL(org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll1) {
        this.f494llL1ii.remove(ll1);
    }

    public final boolean IlILI(LlLLL llLLL) {
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(I11li1(), llLLL.f21620lili)) {
            return false;
        }
        ILLIi iLLIiM924llI11I = m924llI11I();
        if (iLLIiM924llI11I.f21563I11L != llLLL.m711L11() || iLLIiM924llI11I.lLIL1()) {
            return false;
        }
        if (!iLLIiM924llI11I.m558lIiILl1() && !((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) iLLIiM924llI11I.f370lL).LiL1()) {
            return false;
        }
        return true;
    }

    public final void IliI(IIiI iIiI) {
        m843IlLLl(iIiI);
        int i = this.f491iILLL1;
        IIiI[] iIiIArr = this.f495lLi1LL;
        if (i == iIiIArr.length) {
            IIiI[] iIiIArr2 = new IIiI[i * 2];
            this.f495lLi1LL = iIiIArr2;
            System.arraycopy(iIiIArr, 0, iIiIArr2, 0, i);
        }
        IIiI[] iIiIArr3 = this.f495lLi1LL;
        int i2 = this.f491iILLL1;
        this.f491iILLL1 = i2 + 1;
        iIiIArr3[i2] = iIiI;
        iIiI.f21558iLl = this;
        ILLIi iLLIiLl1 = Ll1();
        int i3 = iLLIiLl1.f368LlLLL;
        iLLIiLl1.f368LlLLL = i3 + 1;
        iIiI.f21672Ll = i3;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public final AbstractC3741ILl m845IiILI(char[] cArr) {
        llL1ii lll1ii;
        long j = m872IiL().f19115iILLL1;
        for (int i = this.f492lIiI - 1; i >= 0; i--) {
            AbstractC1188ili abstractC1188ili = this.f489Ll1[i];
            if (abstractC1188ili instanceof IL) {
                L11I l11i = (L11I) ((IL) abstractC1188ili).f18404lLi1LL.f17837I1IlL;
                if ((j < 3145728 || (lll1ii = l11i.f32470l1i) == null || iIlL1(lll1ii)) && p046LIIi.ILil.I11li1(l11i.mo550LIIlL(), cArr)) {
                    return l11i;
                }
            }
        }
        return null;
    }

    public final boolean LIIIiI(LlLLL llLLL) {
        boolean zM711L11 = llLLL.m711L11();
        AbstractC3741ILl abstractC3741ILl = llLLL.f21620lili;
        for (ILLIi iLLIiM900iLI = m900iLI(); iLLIiM900iLI != null && iLLIiM900iLI.f21563I11L == zM711L11; iLLIiM900iLI = iLLIiM900iLI.iIlLiL().m900iLI()) {
            if (!iLLIiM900iLI.m558lIiILl1() && !((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) iLLIiM900iLI.f370lL).LiL1()) {
                return false;
            }
            AbstractC3741ILl abstractC3741ILlI11li1 = iLLIiM900iLI.I11li1();
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlI11li1, abstractC3741ILl)) {
                return true;
            }
            if (!abstractC3741ILlI11li1.mo569I1L11L().l1Lll()) {
                return false;
            }
        }
        return false;
    }

    public void LIlIlIL(char[] cArr, I1L11L i1l11l, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, InterfaceC1178LlIl interfaceC1178LlIl) {
        AbstractC3741ILl[] abstractC3741ILlArrMo589L;
        AbstractC3741ILl abstractC3741ILlI11li1 = I11li1();
        if (l1L(i1l11l, m917i11LL(abstractC3741ILlI11li1.mo581i1lL1l(), cArr, lilArr, interfaceC1178LlIl), interfaceC1178LlIl) && (abstractC3741ILlArrMo589L = abstractC3741ILlI11li1.mo589L()) != null) {
            for (int i = 0; i < abstractC3741ILlArrMo589L.length && l1L(i1l11l, m917i11LL(abstractC3741ILlArrMo589L[i], cArr, lilArr, interfaceC1178LlIl), interfaceC1178LlIl); i++) {
            }
        }
    }

    public String LLIIllII(int i) {
        String strI1iL1 = i1iL1(i);
        for (int i2 = 0; i2 < this.f492lIiI; i2++) {
            if (this.f489Ll1[i2] instanceof C1187il) {
                strI1iL1 = String.valueOf(strI1iL1) + ((C1187il) this.f489Ll1[i2]).LLIIllII(i + 1) + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return strI1iL1;
    }

    public void illl(iIl1il iil1il, i11LL i11ll, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, C1187il c1187il) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll1M14585llI11I;
        boolean z;
        boolean z2;
        if (m872IiL().f32981ill1LI1l) {
            if (this.f494llL1ii == null) {
                if (iL1Iii != null && (this.f21688ILil instanceof C1187il) && !lLIL1()) {
                    ((C1187il) this.f21688ILil).illl(iil1il, i11ll, iL1Iii, c1187il);
                    return;
                }
                return;
            }
            if (iL1Iii != null && iil1il.m12953IIiI() != 0) {
                return;
            }
            if (iL1Iii instanceof IillIi) {
                ll1M14585llI11I = org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.m14585llI11I(((IillIi) iL1Iii).f32114I1LI11, iil1il, i11ll);
            } else {
                ll1M14585llI11I = null;
            }
            List list = this.f494llL1ii;
            if (iL1Iii != null) {
                z = true;
            } else {
                z = false;
            }
            Ll1.IL1Iii iL1Iii2 = new Ll1.IL1Iii(list, this, z);
            while (iL1Iii2.hasNext()) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 ll1 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1) iL1Iii2.next();
                if (ll1M14585llI11I == null || !ll1.IL1(ll1M14585llI11I)) {
                    if (iL1Iii == null || !ll1.m14594li1Ii1i(iil1il)) {
                        if (iL1Iii == null || i11ll == null || !i11ll.mo12994LLlI1(this, iil1il, ll1, iL1Iii)) {
                            int iLi1l = ll1.Li1l(iil1il, this, c1187il);
                            if (iLi1l == 2) {
                                il(ll1, iL1Iii, iLi1l);
                            } else {
                                if (iL1Iii == null) {
                                    if (iil1il.m12953IIiI() != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (ll1.m14591iiLL(this, iLi1l, z2)) {
                                    }
                                }
                                if (iLi1l == 16) {
                                    il(ll1, iL1Iii, iLi1l);
                                } else if (iLi1l == 4 && llliI().f18600i1i.f19115iILLL1 >= 3342336) {
                                    ll1.m14590ii1(mo559IlL1ll1());
                                }
                            }
                        }
                    }
                }
            }
            if (iL1Iii == null) {
                for (int i = 0; i < this.f491iILLL1; i++) {
                    this.f495lLi1LL[i].f21557iIiII = null;
                }
                this.f494llL1ii = null;
            }
        }
    }

    public void l1ILIl(AbstractC3741ILl abstractC3741ILl, boolean z) {
        lI11lLL[] li11lllArrMo763iLl = abstractC3741ILl.mo763iLl();
        if (li11lllArrMo763iLl != null) {
            for (lI11lLL li11lll : li11lllArrMo763iLl) {
                if (!z || !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(li11lll.f473ILlLl, abstractC3741ILl.mo764lliiI1())) {
                    LI1(li11lll.f21646l1);
                }
            }
        }
    }

    public IL11L lILIlI() {
        return m924llI11I().lILIlI();
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public p234LI.LlLI1 mo559IlL1ll1() {
        return m924llI11I().mo559IlL1ll1();
    }

    public C1187il(C1187il c1187il, int i) {
        this(1, c1187il);
        this.f495lLi1LL = new IIiI[i];
        c1187il.l11(this);
        this.f488IiL = c1187il.f491iILLL1;
    }

    public C1187il(int i, AbstractC1188ili abstractC1188ili) {
        super(i, abstractC1188ili);
        this.f489Ll1 = new AbstractC1188ili[1];
        this.f492lIiI = 0;
        this.f21683Lil = false;
    }
}
