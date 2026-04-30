package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.InterfaceC1178LlIl;
import Il1iLLi.L11;
import Il1iLLi.LL;
import Il1iLLi.iI1LI;
import Il1iLLi.lI11lLL;
import L1IIlli.IL;
import L1IIlli.InterfaceC1230il;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.text.Typography;
import lLL.iIl1il;
import lLL.ill1LI1l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p178lLIL.L11I;
import p185lil.ILI;
import p185lil.ILI1Ll;
import p185lil.InterfaceC1111;
import p185lil.LII;
import p185lil.iILilI;
import p185lil.iIlL1;
import p185lil.l;
import p259llii.L111;
import p259llii.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LL1IL extends LlLI1 implements InterfaceC1178LlIl {

    /* JADX INFO: renamed from: 丨I, reason: contains not printable characters */
    public static final char[] f18166I = " arg".toCharArray();

    /* JADX INFO: renamed from: I1iIi, reason: collision with root package name */
    public HashMap f32243I1iIi;

    /* JADX INFO: renamed from: IiIllLI, reason: collision with root package name */
    public HashMap f32244IiIllLI;

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public int f32245Il1;

    /* JADX INFO: renamed from: Il1丨Ll丨1, reason: contains not printable characters */
    public int f18167Il1Ll1;

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public boolean f18169IlL;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public IIiI f32246LLl;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public ILL f32247Ll;

    /* JADX INFO: renamed from: iIiII, reason: collision with root package name */
    public I1L11L f32249iIiII;

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f32250iLl;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f18171iLLILi;

    /* JADX INFO: renamed from: iii, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f32251iii;

    /* JADX INFO: renamed from: ilI丨L丨I, reason: contains not printable characters */
    public boolean f18172ilILI;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public I1L11L f32252l1;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public char[] f32253lili;

    /* JADX INFO: renamed from: l丨ll, reason: contains not printable characters */
    public boolean f18173lll;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public TypeReference[] f18174i1iIiI;

    /* JADX INFO: renamed from: 丨l, reason: contains not printable characters */
    public L111 f18175l;

    /* JADX INFO: renamed from: 丨丨lLILiL, reason: contains not printable characters */
    public char[] f18176lLILiL;

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public boolean f32248iIL = false;

    /* JADX INFO: renamed from: i1丨l丨il, reason: contains not printable characters */
    public I1L11L[] f18170i1lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l;

    /* JADX INFO: renamed from: I丨Ii丨I, reason: contains not printable characters */
    public LL1IL f18168IIiI = this;

    public class IL1Iii extends L1IIlli.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f32254IL1Iii;

        public IL1Iii() {
        }

        /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
        public boolean m14566Lii() {
            LL1IL ll1il = LL1IL.this;
            ll1il.f32247Ll.iI(this, ll1il.f18198Lii);
            return this.f32254IL1Iii;
        }

        @Override // L1IIlli.IL1Iii
        public boolean IIllLll1(iIlL1 iill1, C1187il c1187il) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM842IlILil = c1187il.m842IlILil(iill1.I1i1LL1(), LL1IL.this);
            if (i1iM842IlILil instanceof IIiI) {
                IIiI iIiI = (IIiI) i1iM842IlILil;
                if (!iIiI.m831LlLLL() && !iIiI.m8341()) {
                    this.f32254IL1Iii = true;
                    return false;
                }
                return false;
            }
            return false;
        }
    }

    public class ILil extends AbstractC3741ILl {
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
        public boolean LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili) {
            return true;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil iIilII1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
            return lil;
        }

        public ILil() {
            this.f32435l1 = p046LIIi.ILil.f22452ILil;
        }

        public String toString() {
            return "(wildcard)";
        }
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: I丨iL */
    public void mo694IiL(AbstractC3741ILl abstractC3741ILl) {
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo695L111(int i) {
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public ILL[] m14561iIL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        ILL[] illArr = new ILL[lilArr.length];
        long j = (((long) this.f32219ilIlIiI) << 32) + ((long) this.f32218ILiL);
        for (int i = 0; i < lilArr.length; i++) {
            iIlL1 iill1 = new iIlL1(("fakeArg" + i).toCharArray(), j);
            illArr[i] = iill1;
            iill1.f32223LlIILI = lilArr[i];
        }
        return illArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void illl(Il1iLLi.C1187il r14) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL.illl(Il1iLLi.丨il):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0072, code lost:
    
        if (r7.f18172ilILI != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
    
        if (r8 != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0077, code lost:
    
        r8 = r8 - 1;
        r1 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[r8];
        java.lang.System.arraycopy(r4, 1, r1, 0, r8);
        r7.f18171iLLILi = r1;
        r7.f18170i1lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l;
        r8 = m14563IiL(r9, false, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0087, code lost:
    
        if (r8 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r8.Lil() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008f, code lost:
    
        r7.f18170i1lil = new Il1iLLi.I1L11L[]{r8};
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0095, code lost:
    
        r8 = r7.f18170i1lil.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0099, code lost:
    
        if (r9 < r8) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009b, code lost:
    
        r7.f18173lll = false;
        r7.f18170i1lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a1, code lost:
    
        r7.f18171iLLILi = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a3, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ac, code lost:
    
        if (r7.f18170i1lil[r9].m516i11LL() != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b6, code lost:
    
        if (r7.f18170i1lil[r9].i1() != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b8, code lost:
    
        r7.f18173lll = false;
        r7.f18170i1lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c1, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c3, code lost:
    
        r7.f18173lll = false;
        r7.f18170i1lil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l;
     */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean lI11lLL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r8, Il1iLLi.AbstractC1188ili r9) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL.lI11lLL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, Il1iLLi.丨ili丨):boolean");
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨II */
    public /* synthetic */ int mo698lIII() {
        return L11.ILil(this);
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public /* synthetic */ int llliI() {
        return L11.IL1Iii(this);
    }

    public IiL I11li1(iI1LI ii1li) {
        HashMap map = this.f32244IiIllLI;
        if (map == null) {
            return null;
        }
        return (IiL) map.get(ii1li);
    }

    public final LL1IL I1i1LL1() {
        iILLL1 iilll1 = new iILLL1(this.f18198Lii.mo559IlL1ll1(), false);
        lIlii liliiIlil = this.f32267l11IL.Ilil();
        char[] cArrLil = liliiIlil != null ? liliiIlil.Lil() : this.f18176lLILiL;
        iilll1.f33865IL1Iii = this.f18175l;
        LL1IL ll1il = (LL1IL) iilll1.lli(cArrLil, liliiIlil != null ? this.f32219ilIlIiI : 0, (this.f32218ILiL - this.f32219ilIlIiI) + 1, this.f18198Lii.Li(), false);
        ll1il.f18168IIiI = this;
        ll1il.f32219ilIlIiI = this.f32219ilIlIiI;
        ll1il.f32218ILiL = this.f32218ILiL;
        return ll1il;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean IL1Iii() {
        return !this.f18172ilILI;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m14557ILl(Ll1 ll1, IiL iiL) {
        if (this.f32244IiIllLI == null) {
            this.f32244IiIllLI = new HashMap();
        }
        this.f32244IiIllLI.put(ll1, iiL);
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public I1L11L m14559IlILil() {
        return this.f32252l1;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public IiL Ilil(AbstractC1188ili abstractC1188ili) {
        if (this.f18196I1IlL != ExpressionContext.VANILLA_CONTEXT) {
            return new IiL(abstractC1188ili, m14561iIL(this.f18171iLLILi), this, null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lLL.iIl1il mo14023I(Il1iLLi.C1187il r8, lLL.i11LL r9, lLL.iIl1il r10) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL.mo14023I(Il1iLLi.丨il, lLL.丨i1丨1丨LL, lLL.iIl1il丨):lLL.iIl1il丨");
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public void m14560IiILI(C1187il c1187il, p178lLIL.IiL iiL, boolean z) {
        C1187il c1187il2;
        LL1IL ll1ilI1i1LL1 = I1i1LL1();
        int length = this.f18193iI1II.f21547LLl.length;
        iIlLiL iillil = new iIlLiL(this.f32267l11IL, false, (this.f32265LIL.f359lilIL & 1073741824) != 0);
        I1I[] i1iArr = new I1I[length];
        for (int i = 0; i < length; i++) {
            i1iArr[i] = new I1I(p046LIIi.ILil.ILil(f18166I, Integer.toString(i).toCharArray()), 0L, null, 0, true);
        }
        iillil.m14655L1l(i1iArr);
        iillil.mo14038L(this.f18196I1IlL);
        iillil.mo14030IliLL1i(this.f18189I1l);
        boolean z2 = this.f32248iIL;
        int i2 = length - (z2 ? 1 : 0);
        iIlL1[] iill1Arr = new iIlL1[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iill1Arr[i3] = new iIlL1(p046LIIi.ILil.ILil(f18166I, Integer.toString(i3 + (z2 ? 1 : 0)).toCharArray()), 0L);
        }
        boolean zIl = il();
        if (m14565LllL()) {
            if (zIl) {
                c1187il2 = c1187il;
                this.f32247Ll.mo14025ILI(c1187il2, iiL, true);
                iiL.m138261L1il(this.f32246LLl, false);
                iiL.mo13819lLi1LL(this.f32246LLl);
            } else {
                c1187il2 = c1187il;
            }
            iILilI iilili = new iILilI();
            iilili.f17906iI1II = this.f32253lili;
            ILL iill1 = zIl ? new iIlL1(this.f32246LLl.f474II, 0L) : ll1ilI1i1LL1.f32247Ll;
            if (this.f32248iIL) {
                iill1 = new iIlL1(p046LIIi.ILil.ILil(f18166I, Integer.toString(0).toCharArray()), 0L);
            }
            iilili.f17902I1l = iill1;
            iilili.f32068l1LIiIl = ll1ilI1i1LL1.f18174i1iIiI;
            iilili.f32063LIL = iill1Arr;
            iillil.m14657I11(iilili);
        } else {
            c1187il2 = c1187il;
            if (m14558IiL()) {
                IL il2 = new IL();
                il2.f18162iI1II = new ILL[]{iill1Arr[0]};
                ILL ill = this.f32247Ll;
                if (ill instanceof lLi1LL) {
                    lLi1LL lli1ll = (lLi1LL) ill;
                    il2.f18160I1l = lli1ll.f18291i1i == 1 ? new ILI(lli1ll.f32113LIL, 0L) : new lLi1LL(lli1ll.f32113LIL, lli1ll.f18291i1i - 1, 0L);
                } else {
                    p185lil.iILLL1 iilll1 = (p185lil.iILLL1) ill;
                    il2.f18160I1l = iilll1.f17900Ill == 1 ? new LII(iilll1.f32033LIL, iilll1.f17878i1i) : new p185lil.iILLL1(iilll1.f32033LIL, iilll1.f17900Ill - 1, iilll1.f17878i1i);
                }
                iillil.m14657I11(il2);
            } else {
                p185lil.I1I i1i = new p185lil.I1I();
                ILL ill2 = this.f32247Ll;
                if (ill2 instanceof TypeReference) {
                    i1i.f17814I1l = (TypeReference) ill2;
                } else if (ill2 instanceof iIlL1) {
                    i1i.f17814I1l = new ILI(((iIlL1) this.f32247Ll).f32058LIL, 0L);
                } else {
                    if (!(ill2 instanceof ILI1Ll)) {
                        throw new IllegalStateException("Unexpected node type");
                    }
                    ILL ill3 = this.f32247Ll;
                    i1i.f17814I1l = new LII(((ILI1Ll) ill3).f31983LIL, new long[((ILI1Ll) ill3).f31983LIL.length]);
                }
                i1i.f17816Ill = ll1ilI1i1LL1.f18174i1iIiI;
                i1i.f17818iI1II = iill1Arr;
                iillil.m14657I11(i1i);
            }
        }
        IIiI iIiI = this.f32246LLl;
        C1187il c1187il3 = iIiI != null ? iIiI.f21558iLl : c1187il2;
        InterfaceC1230il interfaceC1230ilM15853L11I = c1187il3.mo559IlL1ll1().m15853L11I(LlLI1.f18188II);
        try {
            iillil.mo14568IlLLl(c1187il3, true);
            iillil.mo14023I(c1187il3, new ill1LI1l(null, this, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL, null, c1187il3, iIl1il.f31127ILil), UnconditionalFlowInfo.m14706iILilI(c1187il3.Ll1().f368LlLLL, c1187il3.lILIlI().f17836lIliI));
            c1187il3.mo559IlL1ll1().m15853L11I(interfaceC1230ilM15853L11I);
            lI11lLL[] li11lllArrMo763iLl = this.f32250iLl.mo763iLl();
            int length2 = li11lllArrMo763iLl == null ? 0 : li11lllArrMo763iLl.length;
            for (int i4 = 0; i4 < length2; i4++) {
                iillil.illl(li11lllArrMo763iLl[i4].f21646l1);
            }
            iillil.mo14025ILI(c1187il3, iiL, z);
            if (zIl) {
                iiL.m13868lilli(this.f32246LLl);
            }
        } catch (Throwable th) {
            c1187il3.mo559IlL1ll1().m15853L11I(interfaceC1230ilM15853L11I);
            throw th;
        }
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] LI1() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr;
        I1L11L i1l11l = this.f18193iI1II;
        return (i1l11l == null || (lilArr = i1l11l.f21547LLl) == null || lilArr.length == 0) ? org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32409liliiL1 : this.f18189I1l.iIlL1() ? ((lIiI) this.f18189I1l).m14895il(this.f18198Lii, true, this.f32219ilIlIiI, this.f32218ILiL).f21547LLl : this.f18193iI1II.f21547LLl;
    }

    public boolean LIIIiI() {
        return p046LIIi.ILil.I11li1(this.f32253lili, L11I.f17607Li1IL1);
    }

    public final LL1IL LIlIlIL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        HashMap map = this.f32243I1iIi;
        LL1IL ll1il = map != null ? (LL1IL) map.get(lil) : null;
        if (ll1il != null) {
            return ll1il;
        }
        InterfaceC1230il interfaceC1230ilM15853L11I = this.f18198Lii.mo559IlL1ll1().m15853L11I(LlLI1.f18188II);
        try {
            LL1IL ll1ilI1i1LL1 = I1i1LL1();
            if (ll1ilI1i1LL1 == null) {
                this.f18198Lii.mo559IlL1ll1().m15853L11I(interfaceC1230ilM15853L11I);
                return null;
            }
            ll1ilI1i1LL1.mo14038L(this.f18196I1IlL);
            ll1ilI1i1LL1.mo14030IliLL1i(lil);
            ll1ilI1i1LL1.mo14022IlL1ll1(this.f18198Lii);
            if (this.f32243I1iIi == null) {
                this.f32243I1iIi = new HashMap();
            }
            this.f32243I1iIi.put(lil, ll1ilI1i1LL1);
            this.f18198Lii.mo559IlL1ll1().m15853L11I(interfaceC1230ilM15853L11I);
            return ll1ilI1i1LL1;
        } catch (Throwable th) {
            this.f18198Lii.mo559IlL1ll1().m15853L11I(interfaceC1230ilM15853L11I);
            throw th;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, Il1iLLi.InterfaceC1178LlIl
    public void LL1IL(I1L11L[] i1l11lArr) {
        if (this.f18173lll) {
            this.f18170i1lil = i1l11lArr;
        }
    }

    public I1L11L LLii1I() {
        if (this.f18192i1i == null) {
            this.f18192i1i = this.f32265LIL;
        }
        return this.f18192i1i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        this.f32247Ll.LLL(0, stringBuffer);
        stringBuffer.append("::");
        if (this.f18174i1iIiI != null) {
            stringBuffer.append(Typography.less);
            int length = this.f18174i1iIiI.length - 1;
            for (int i2 = 0; i2 < length; i2++) {
                this.f18174i1iIiI[i2].LLL(0, stringBuffer);
                stringBuffer.append(", ");
            }
            this.f18174i1iIiI[length].LLL(0, stringBuffer);
            stringBuffer.append(Typography.greater);
        }
        if (LIIIiI()) {
            stringBuffer.append("new");
            return stringBuffer;
        }
        stringBuffer.append(this.f32253lili);
        return stringBuffer;
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    public boolean iIlLiL() {
        return this.f32247Ll.mo14191();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: iI丨LLL1 */
    public boolean mo697iILLL1() {
        return this.f18173lll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1
    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public void mo14562iL11ll() {
        HashMap map = this.f32243I1iIi;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((LL1IL) it.next()).f18175l = null;
            }
        }
        LL1IL ll1il = this.f18168IIiI;
        if (ll1il != null && ll1il != this) {
            ll1il.mo14562iL11ll();
        }
        this.f18175l = null;
        this.f32246LLl = null;
    }

    public final boolean l1ILIl() {
        if (this.f32265LIL != null) {
            if (m14565LllL() && this.f32249iIiII == null && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(this.f32265LIL.f21552lili, this.f32247Ll.f32223LlIILI.mo569I1L11L()) && !this.f32265LIL.f21552lili.mo627L111(this.f18198Lii)) {
                return (this.f32265LIL.m480I() || this.f32265LIL.m516i11LL()) ? false : true;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f18193iI1II.f21547LLl;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f32265LIL.mo503iILiiLl().f21547LLl;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = this.f18193iI1II.mo503iILiiLl().f21547LLl;
            boolean z = this.f32248iIL;
            for (int i = 0; i < lilArr.length - (z ? 1 : 0); i++) {
                int i2 = i + (z ? 1 : 0);
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i2];
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr3[i2];
                if (lil.LIlLi() || (lil.mo14863IL1iLI() && ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil).Ll11() > 1)) {
                    return p046LIIi.ILil.I11li1(lil2.Li(), lilArr2[i].Li());
                }
            }
        }
        return true;
    }

    public void lILIlI(C1187il c1187il, iIl1il iil1il) {
        I1L11L i1l11l;
        if ((iil1il.f31128IL1Iii & 1) == 0 && (i1l11l = this.f32265LIL) != null && i1l11l.Lil()) {
            I1L11L i1l11lMo503iILiiLl = this.f32265LIL.mo503iILiiLl();
            if (i1l11lMo503iILiiLl.LL()) {
                return;
            }
            LL llM922lL = c1187il.m922lL();
            if (LIIIiI()) {
                if (i1l11lMo503iILiiLl.I1IILIIL()) {
                    AbstractC3741ILl abstractC3741ILl = i1l11lMo503iILiiLl.f21552lili;
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(llM922lL, abstractC3741ILl)) {
                        if ((abstractC3741ILl.f18424ILlLl & 16) != 0) {
                            i1l11lMo503iILiiLl.f358ilILI |= 512;
                            return;
                        } else if (c1187il.m922lL().iIli(this.f32265LIL.f21552lili)) {
                            this.f32249iIiII = i1l11lMo503iILiiLl;
                            return;
                        } else {
                            this.f32249iIiII = ((LL) abstractC3741ILl).m643liIlil(i1l11lMo503iILiiLl, false);
                            c1187il.mo559IlL1ll1().i1I(i1l11lMo503iILiiLl, this);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (this.f32265LIL.I1IILIIL()) {
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(llM922lL, i1l11lMo503iILiiLl.f21552lili)) {
                    this.f32249iIiII = ((LL) i1l11lMo503iILiiLl.f21552lili).m643liIlil(i1l11lMo503iILiiLl, false);
                    c1187il.mo559IlL1ll1().i1I(i1l11lMo503iILiiLl, this);
                    return;
                }
                return;
            }
            if (!this.f32247Ll.mo14191()) {
                if (!this.f32265LIL.ill1LI1l() || (this.f18149lILiL & 8160) == 0 || i1l11lMo503iILiiLl.f21552lili.mo548I() == llM922lL.mo548I()) {
                    return;
                }
                this.f32249iIiII = ((LL) llM922lL.l1ILIl((this.f18149lILiL & 8160) >> 5)).m643liIlil(i1l11lMo503iILiiLl, iIlLiL());
                c1187il.mo559IlL1ll1().i1I(i1l11lMo503iILiiLl, this);
                return;
            }
            ILL ill = this.f32247Ll;
            if (ill instanceof l) {
                l lVar = (l) ill;
                if (!lVar.f17948I1l.f32223LlIILI.LII()) {
                    llM922lL = (LL) lVar.f17949iI1II;
                }
            }
            this.f32249iIiII = llM922lL.m643liIlil(i1l11lMo503iILiiLl, true);
            c1187il.mo559IlL1ll1().i1I(i1l11lMo503iILiiLl, this);
        }
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: lI丨lii */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] mo699lIlii() {
        return this.f32251iii;
    }

    public final boolean lLi(C1187il c1187il) {
        if (this.f32265LIL.LL()) {
            return true;
        }
        return (LIIIiI() && this.f32250iLl.mo763iLl() != null && this.f32268l1LIiIl) || i1iL1() || !l1ILIl();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x017d  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo14025ILI(Il1iLLi.C1187il r13, p178lLIL.IiL r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL.mo14025ILI(Il1iLLi.丨il, l丨LIL.I丨iL, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x032a  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(Il1iLLi.C1187il r16) {
        /*
            Method dump skipped, instruction units count: 1347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL.mo14022IlL1ll1(Il1iLLi.丨il):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    @Override // Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: 丨lL */
    public void mo701lL(int i) {
        this.f18167Il1Ll1 = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ll丨I11I */
    public boolean mo14531llI11I() {
        return this.f32252l1 != null;
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public I1L11L m14563IiL(AbstractC1188ili abstractC1188ili, boolean z, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        I1L11L i1l11l = this.f32252l1;
        return i1l11l != null ? i1l11l : this.f32250iLl.I1IILIIL() ? abstractC1188ili.m901l1IIi1((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) this.f32250iLl, this.f32253lili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32409liliiL1, this) : z ? abstractC1188ili.m929((AbstractC3741ILl) this.f32250iLl, lilArr, this) : abstractC1188ili.m917i11LL(this.f32250iLl, this.f32253lili, lilArr, this);
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public LL1IL m14564I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili, IiL iiL) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2;
        I1L11L i1l11l;
        if (this.f32252l1 == null) {
            LL1IL ll1ilLIlIlIL = LIlIlIL(lil);
            if (ll1ilLIlIlIL == null || (lil2 = ll1ilLIlIlIL.f32223LlIILI) == null || !lil2.Lil() || (i1l11l = ll1ilLIlIlIL.f32265LIL) == null || !i1l11l.Lil()) {
                return null;
            }
            return ll1ilLIlIlIL;
        }
        I1L11L i1l11lMo770iiIIi11 = lil.mo770iiIIi11(abstractC1188ili, true);
        if (i1l11lMo770iiIIi11 != null && i1l11lMo770iiIIi11.mo605lIlii() != 17) {
            int length = i1l11lMo770iiIIi11.f21547LLl.length;
            int length2 = this.f32252l1.f21547LLl.length;
            if (!this.f18172ilILI && m14565LllL() && !this.f32252l1.m516i11LL()) {
                length2++;
            }
            if (length == length2) {
                return this;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public boolean m14565LllL() {
        return !p046LIIi.ILil.I11li1(this.f32253lili, L11I.f17607Li1IL1);
    }

    public LL1IL(L111 l111) {
        this.f18175l = l111;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: IL11L丨 */
    public boolean mo14027IL11L(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2;
        I1L11L i1l11l;
        LL1IL ll1ilLIlIlIL = LIlIlIL(lil);
        if (ll1ilLIlIlIL != null && (lil2 = ll1ilLIlIlIL.f32223LlIILI) != null && lil2.Lil() && (i1l11l = ll1ilLIlIlIL.f32265LIL) != null && i1l11l.Lil()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public boolean m14558IiL() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        if (LIIIiI() && (lil = this.f32247Ll.f32223LlIILI) != null && lil.I1IILIIL()) {
            return true;
        }
        return false;
    }

    public void Ili(IL il2, ILL ill, TypeReference[] typeReferenceArr, char[] cArr, int i) {
        super.l1L(il2);
        this.f32247Ll = ill;
        this.f18174i1iIiI = typeReferenceArr;
        this.f32253lili = cArr;
        this.f32219ilIlIiI = ill.f32219ilIlIiI;
        this.f32218ILiL = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LIIl丨丨L */
    public boolean mo14148LIIlL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, AbstractC1188ili abstractC1188ili) {
        I1L11L i1l11lMo770iiIIi11;
        if (super.mo14148LIIlL(lil, lil2, abstractC1188ili)) {
            return true;
        }
        if (this.f32252l1 != null && lil2.iIilII1(lil) == null && (i1l11lMo770iiIIi11 = lil.mo773LLlI1(this.f18198Lii, this.f32219ilIlIiI, this.f32218ILiL).mo770iiIIi11(this.f18198Lii, true)) != null && i1l11lMo770iiIIi11.Lil()) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = i1l11lMo770iiIIi11.f361II;
            I1L11L i1l11lMo770iiIIi112 = lil2.mo770iiIIi11(this.f18198Lii, true);
            if (i1l11lMo770iiIIi112 != null && i1l11lMo770iiIIi112.Lil()) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = i1l11lMo770iiIIi112.f361II;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11lMo770iiIIi11.f21547LLl;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = i1l11lMo770iiIIi112.f21547LLl;
                for (int i = 0; i < lilArr.length; i++) {
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lilArr[i], lilArr2[i])) {
                        return false;
                    }
                }
                if (lil4.f18423lilIL == 6) {
                    return true;
                }
                if (lil3.f18423lilIL == 6) {
                    return false;
                }
                if (lil3.LL(lil4, abstractC1188ili)) {
                    return true;
                }
                if (lil3.ill1LI1l() != lil4.ill1LI1l() && lil3.ill1LI1l() == this.f32252l1.f361II.ill1LI1l()) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LL丨 */
    public boolean mo14202LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, I1L11L i1l11l) {
        if (!mo14531llI11I()) {
            return false;
        }
        return super.mo14202LL(lil, i1l11l);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        int length;
        if (iL1Iii.ii1IlLLL(this, c1187il)) {
            this.f32247Ll.iI(iL1Iii, c1187il);
            TypeReference[] typeReferenceArr = this.f18174i1iIiI;
            if (typeReferenceArr == null) {
                length = 0;
            } else {
                length = typeReferenceArr.length;
            }
            for (int i = 0; i < length; i++) {
                this.f18174i1iIiI[i].iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1414i1lL1l(this, c1187il);
    }

    public final boolean il() {
        if (m14565LllL() && this.f18172ilILI) {
            if (this.f32247Ll instanceof InterfaceC1111) {
                return true;
            }
            return new IL1Iii().m14566Lii();
        }
        return false;
    }
}
