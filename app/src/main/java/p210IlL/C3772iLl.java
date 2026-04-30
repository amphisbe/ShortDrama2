package p210IlL;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL;
import p259llii.AbstractC3814LLlI1;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3826Lil;
import p2841.AbstractC3828Ll1;
import p2841.C1;
import p2841.C1151;
import p2841.C3827LlIl;
import p2841.C3829iIL;
import p2841.C3830iLiLI;
import p2841.C3835l11;
import p2841.C3836l1L;
import p2841.C3838lL;
import p2841.C3839li11;
import p2841.C3841IiIi;
import p2841.C3843L1l;
import p2841.C3847lL;
import p2841.C3848l;
import p2841.C38491;
import p2841.C3850IiL;
import p2841.C3851I;
import p2841.C3854l1L;
import p2841.I;
import p2841.I11L;
import p2841.I11li1;
import p2841.I1i1LL1;
import p2841.IIi;
import p2841.IL1;
import p2841.ILI1Ll;
import p2841.ILLIi;
import p2841.IiILI;
import p2841.IiLi;
import p2841.IlILI;
import p2841.IlL1ll1;
import p2841.IliI;
import p2841.IliLL1i;
import p2841.L11;
import p2841.L1iI1;
import p2841.L1li1;
import p2841.LI1;
import p2841.LI1l;
import p2841.LII;
import p2841.LIIIiI;
import p2841.LIl;
import p2841.LIlLi;
import p2841.LLIIllII;
import p2841.LLil;
import p2841.LLlIiil;
import p2841.LlLLL;
import p2841.LlLiLL;
import p2841.LllL;
import p2841.i1;
import p2841.i1I1I1l;
import p2841.iI;
import p2841.iI1L1Ll;
import p2841.iI1LI;
import p2841.iIIi1;
import p2841.iILilI;
import p2841.iIi1;
import p2841.iIlLiL;
import p2841.iL11ll;
import p2841.iiIIi11;
import p2841.iiLL;
import p2841.iil1;
import p2841.il1L;
import p2841.ili11;
import p2841.illl;
import p2841.l;
import p2841.l1ILIl;
import p2841.lILi1lLl;
import p2841.lIiILl1;
import p2841.lIlIl;
import p2841.lIlii;
import p2841.li;
import p2841.llI;
import p2841.llL1ii;
import p2841.lliiI1;
import p2841.llliI;

/* JADX INFO: renamed from: 丨IlL丨.i丨丨Ll, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class C3772iLl extends AbstractC3828Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Map f33186I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Map f19355IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lLi1LL f33187IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public lI11lLL f33188ILil;

    /* JADX INFO: renamed from: 丨IlL丨.i丨丨Ll$IL1Iii */
    public class IL1Iii extends ii1 {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public boolean f33189ILL = false;

        public IL1Iii() {
        }

        @Override // p210IlL.ii1
        /* JADX INFO: renamed from: 丨il */
        public boolean mo13569il(Token token, int i) {
            char cI1I = C3772iLl.this.f33187IL1Iii.I1I(token.f32804IL1Iii);
            boolean zM16928ILl = AbstractC3814LLlI1.m16928ILl(cI1I);
            if ((zM16928ILl || cI1I == '@') && this.f33189ILL) {
                Ilil().m15298();
            }
            this.f33189ILL = zM16928ILl;
            int i2 = token.f32803I1I;
            if (i2 == 4) {
                if (m15665IL().f32803I1I != 4 && m15665IL().f32803I1I != 2) {
                    return true;
                }
                token.m15298();
                return true;
            }
            if (i2 != 5) {
                return true;
            }
            if (m15665IL().f32803I1I != 5 && m15665IL().f32803I1I != 3) {
                return true;
            }
            token.m15298();
            return true;
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m15682lIlii(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2) {
        iIi1(abstractC3824IiL, abstractC3824IiL2, null);
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIIi1 iiii1) {
        llliI(iiii1);
        return true;
    }

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (C1.IL1Iii iL1Iii : Arrays.asList(C1.IL1Iii.f34401ILil, C1.IL1Iii.f34399I1I, C1.IL1Iii.f20842IL)) {
            map.put(iL1Iii, new Predicate() { // from class: 丨IlL丨.丨丨l丨1L
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f19519L1I1Ll;
                }
            });
            map2.put(iL1Iii, new Predicate() { // from class: 丨IlL丨.丨IiIi
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f33260LLlIiil;
                }
            });
        }
        for (C1.IL1Iii iL1Iii2 : Arrays.asList(C1.IL1Iii.f34402Ilil, C1.IL1Iii.f20850lLi1LL)) {
            map.put(iL1Iii2, new Predicate() { // from class: 丨IlL丨.LIIl丨丨L
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f33218ILIIiI;
                }
            });
            map2.put(iL1Iii2, new Predicate() { // from class: 丨IlL丨.Il丨iLL1i
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f19375IiLi;
                }
            });
        }
        for (C1.IL1Iii iL1Iii3 : Arrays.asList(C1.IL1Iii.f20846iILLL1, C1.IL1Iii.f20843IiL, C1.IL1Iii.f20845L11I)) {
            map.put(iL1Iii3, new Predicate() { // from class: 丨IlL丨.丨L
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f19394L11Li;
                }
            });
            map2.put(iL1Iii3, new Predicate() { // from class: 丨IlL丨.i丨1lL1l
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f33262Li1iLi;
                }
            });
        }
        for (C1.IL1Iii iL1Iii4 : Arrays.asList(C1.IL1Iii.f20851il, C1.IL1Iii.f34400ILL, C1.IL1Iii.f20844Ll1, C1.IL1Iii.f20847lIiI, C1.IL1Iii.f20841ILl, C1.IL1Iii.f34403Lil)) {
            map.put(iL1Iii4, new Predicate() { // from class: 丨IlL丨.丨丨Li丨i
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f33280i11LI;
                }
            });
            map2.put(iL1Iii4, new Predicate() { // from class: 丨IlL丨.LIiiILi
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f33236L11LlL;
                }
            });
        }
        for (C1.IL1Iii iL1Iii5 : Arrays.asList(C1.IL1Iii.f20848lIlii, C1.IL1Iii.f34404LlLI1, C1.IL1Iii.f20849llL1ii)) {
            map.put(iL1Iii5, new Predicate() { // from class: 丨IlL丨.lIlIl
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f19530L;
                }
            });
            map2.put(iL1Iii5, new Predicate() { // from class: 丨IlL丨.丨iI丨Ii丨1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f33324lILi1lLl;
                }
            });
        }
        for (C1.IL1Iii iL1Iii6 : Arrays.asList(C1.IL1Iii.f34406iIlLiL, C1.IL1Iii.f34405iIi1)) {
            map.put(iL1Iii6, new Predicate() { // from class: 丨IlL丨.LLi丨l
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f19485li1;
                }
            });
            map2.put(iL1Iii6, new Predicate() { // from class: 丨IlL丨.丨IlL1ll1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((lI11lLL) obj).f33254LLI;
                }
            });
        }
        f33186I1I = Collections.unmodifiableMap(map);
        f19355IL = Collections.unmodifiableMap(map2);
    }

    private void iIlLiL(IlILI ilILI) {
        int iM15304Ll1 = this.f33187IL1Iii.m15304Ll1(ilILI, -1);
        if ((ilILI instanceof LlLLL) || (ilILI instanceof i1) || this.f33187IL1Iii.LlLI1(iM15304Ll1 - 1).iIi1()) {
            return;
        }
        this.f33187IL1Iii.LlLI1(iM15304Ll1).m15275L11();
    }

    public final void I11L(List list) {
        if (this.f33188ILil.f19403LL111l) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                llliI((AbstractC3824IiL) it.next());
            }
        }
    }

    public final void I11li1(List list) {
        lI11lLL li11lll = this.f33188ILil;
        Lil(list, li11lll.f33297iLl, li11lll.f19466iLiiI);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m15677ILl(AbstractC3826Lil abstractC3826Lil, boolean z) {
        m156861(abstractC3826Lil, 37, false, this.f33188ILil.f19412Lii1ii);
        if (z) {
            lI11lLL li11lll = this.f33188ILil;
            m156861(abstractC3826Lil, 23, li11lll.f19551lilli, li11lll.f33222Ii);
            if (this.f33188ILil.f33278LliLiLl) {
                this.f33187IL1Iii.m15303L111(abstractC3826Lil, 26).m15275L11();
            }
        }
        AbstractC3824IiL abstractC3824IiLM17318lIlii = abstractC3826Lil.m17318lIlii();
        if ((abstractC3824IiLM17318lIlii instanceof AbstractC3826Lil) || (abstractC3824IiLM17318lIlii instanceof iil1)) {
            return;
        }
        if (((abstractC3824IiLM17318lIlii instanceof lIlii) && ((lIlii) abstractC3824IiLM17318lIlii).ill1LI1l() == abstractC3826Lil) || (abstractC3824IiLM17318lIlii instanceof C3847lL)) {
            return;
        }
        this.f33187IL1Iii.m15303L111(abstractC3826Lil, -1).m15298();
    }

    public final void Lil(List list, boolean z, boolean z2) {
        if (z || z2) {
            for (int i = 1; i < list.size(); i++) {
                m15681lIII((AbstractC3824IiL) list.get(i), 32, z, z2);
            }
        }
    }

    public final boolean LlLI1(AbstractC3824IiL abstractC3824IiL, boolean z) {
        int iM15304Ll1 = this.f33187IL1Iii.m15304Ll1(abstractC3824IiL, 6);
        if (this.f33187IL1Iii.LlLI1(iM15304Ll1 + 1).f32803I1I != 67) {
            return false;
        }
        if (!z) {
            return true;
        }
        this.f33187IL1Iii.LlLI1(iM15304Ll1).m15298();
        return true;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m15679LlLLL(AbstractC3824IiL abstractC3824IiL, int i, boolean z, boolean z2) {
        if (i == 15) {
            int iLL1IL = this.f33187IL1Iii.LL1IL(abstractC3824IiL, -1);
            int i2 = iLL1IL;
            while (true) {
                int i3 = 2;
                if (i2 >= iLL1IL + 2) {
                    break;
                }
                Token tokenLlLI1 = this.f33187IL1Iii.LlLI1(i2);
                int i4 = tokenLlLI1.f32803I1I;
                if (i4 == 14 || i4 == 16) {
                    this.f33187IL1Iii.m15320LLlI1(i2);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= (tokenLlLI1.f32803I1I == 14 ? i3 : 3)) {
                            break;
                        }
                        int i6 = tokenLlLI1.f32804IL1Iii;
                        this.f33187IL1Iii.m153211(i2 + i5, new Token(i6 + i5, i6 + i5, 15));
                        i5++;
                        i3 = 2;
                    }
                }
                i2++;
            }
        }
        if (z || z2) {
            m15685l(this.f33187IL1Iii.m15310lIiI(abstractC3824IiL, i), z, z2);
        }
    }

    public final void iIi1(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, AbstractC3824IiL abstractC3824IiL3) {
        if (m15683llL1ii(abstractC3824IiL2, this.f33188ILil.f33320lI1)) {
            m156861(abstractC3824IiL2, 23, this.f33188ILil.f19408LLllil, false);
            return;
        }
        lI11lLL li11lll = this.f33188ILil;
        m156861(abstractC3824IiL2, 23, li11lll.f19408LLllil, li11lll.f33319lI);
        if (this.f33188ILil.f33201I1LI11) {
            (abstractC3824IiL3 == null ? this.f33187IL1Iii.m15303L111(abstractC3824IiL, 26) : this.f33187IL1Iii.m15299ILl(abstractC3824IiL3, 26)).m15275L11();
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m15680lIiI() {
        this.f33187IL1Iii.m15300IIi(0, new IL1Iii());
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m15681lIII(AbstractC3824IiL abstractC3824IiL, int i, boolean z, boolean z2) {
        if (z || z2) {
            m15685l(this.f33187IL1Iii.m15299ILl(abstractC3824IiL, i), z, z2);
        }
    }

    public final void llliI(AbstractC3824IiL abstractC3824IiL) {
        if (this.f33188ILil.f19403LL111l) {
            Token tokenM15303L111 = this.f33187IL1Iii.m15303L111(abstractC3824IiL, -1);
            if (tokenM15303L111.f32803I1I == 25) {
                tokenM15303L111.m15275L11();
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m15683llL1ii(AbstractC3824IiL abstractC3824IiL, boolean z) {
        int iM15302IiL = this.f33187IL1Iii.m15302IiL(abstractC3824IiL.I11li1(), 23, true);
        if (this.f33187IL1Iii.LlLI1(iM15302IiL + 1).f32803I1I != 26) {
            return false;
        }
        if (z) {
            this.f33187IL1Iii.LlLI1(iM15302IiL).m15298();
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI1LI ii1li) {
        llliI(ii1li);
        return true;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m15684lL(String str, AbstractC3824IiL abstractC3824IiL, boolean z, boolean z2) {
        if (z || z2) {
            int iILL = this.f33187IL1Iii.ILL(abstractC3824IiL, -1);
            while (!str.equals(this.f33187IL1Iii.m15309l1IIi1(iILL))) {
                iILL--;
            }
            m15685l(this.f33187IL1Iii.LlLI1(iILL), z, z2);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m15685l(Token token, boolean z, boolean z2) {
        if (z) {
            token.m15275L11();
        }
        if (z2) {
            token.m15298();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m156861(AbstractC3824IiL abstractC3824IiL, int i, boolean z, boolean z2) {
        if (z || z2) {
            lLi1LL lli1ll = this.f33187IL1Iii;
            m15685l(lli1ll.LlLI1(lli1ll.m15302IiL(abstractC3824IiL.I11li1(), i, true)), z, z2);
        }
    }

    public C3772iLl(lLi1LL lli1ll, lI11lLL li11lll) {
        this.f33187IL1Iii = lli1ll;
        this.f33188ILil = li11lll;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m15678L111(List list) {
        if (!list.isEmpty()) {
            AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) list.get(0);
            lI11lLL li11lll = this.f33188ILil;
            m15681lIII(abstractC3824IiL, 11, li11lll.f33225IiIllLI, li11lll.f33339llIl);
            AbstractC3824IiL abstractC3824IiL2 = (AbstractC3824IiL) list.get(list.size() - 1);
            lI11lLL li11lll2 = this.f33188ILil;
            m15679LlLLL(abstractC3824IiL2, 15, li11lll2.f33211III, li11lll2.f19451il1L);
            lI11lLL li11lll3 = this.f33188ILil;
            Lil(list, li11lll3.f33311l1, li11lll3.f19550lilI);
        }
    }

    public final void LL1IL(List list) {
        if (list.isEmpty()) {
            return;
        }
        AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) list.get(0);
        lI11lLL li11lll = this.f33188ILil;
        m15681lIII(abstractC3824IiL, 11, li11lll.f19569lLILiL, li11lll.f33302iiLl);
        AbstractC3824IiL abstractC3824IiL2 = (AbstractC3824IiL) list.get(list.size() - 1);
        lI11lLL li11lll2 = this.f33188ILil;
        m15679LlLLL(abstractC3824IiL2, 15, li11lll2.f19382I1L, li11lll2.f19476lIiILl1);
        lI11lLL li11lll3 = this.f33188ILil;
        Lil(list, li11lll3.f19376Il1Ll1, li11lll3.f19440iLiliI);
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(C3835l11 c3835l11) {
        if (c3835l11.m176841()) {
            iL11ll il11llM17335iILilI = c3835l11.m17335iILilI();
            lI11lLL li11lll = this.f33188ILil;
            m15681lIII(il11llM17335iILilI, 124, li11lll.f33287iIL, li11lll.f33337ll1l);
            List listLIlLi = c3835l11.LIlLi();
            if (!listLIlLi.isEmpty()) {
                this.f33187IL1Iii.Lil((AbstractC3824IiL) listLIlLi.get(0), 37).m15275L11();
                this.f33187IL1Iii.m15303L111((AbstractC3824IiL) listLIlLi.get(listLIlLi.size() - 1), -1).Ilil();
                return;
            }
            return;
        }
        m156861(c3835l11.m17335iILilI(), 22, true, false);
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean preVisit2(AbstractC3824IiL abstractC3824IiL) {
        boolean z;
        if ((abstractC3824IiL.m17317lIiI() & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3851I c3851i) {
        if (c3851i.m17718lIIiIlL().I11li1() == -1) {
            return true;
        }
        m156861(c3851i.m17718lIIiIlL(), 22, true, false);
        m15678L111(c3851i.iIlL1());
        if (!c3851i.m178131iIl() && !c3851i.m17814IillIi().isEmpty()) {
            m156861(c3851i.m17718lIIiIlL(), 125, true, false);
        }
        m156861(c3851i.m17718lIIiIlL(), 49, this.f33188ILil.f19528Lilil, false);
        List listM17814IillIi = c3851i.m17814IillIi();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listM17814IillIi, li11lll.f19391IlL, li11lll.f19474l1iII);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI iIVar) {
        m156861(iIVar.m17718lIIiIlL(), 49, this.f33188ILil.f19366IIL, false);
        List listM17446iILiiLl = iIVar.m17446iILiiLl();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listM17446iILiiLl, li11lll.f19391IlL, li11lll.f19474l1iII);
        List listM17445iI1LI = iIVar.m17445iI1LI();
        lI11lLL li11lll2 = this.f33188ILil;
        Lil(listM17445iI1LI, li11lll2.f19511ILlLl, li11lll2.f33298ii);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIl lIl) {
        int iLL1IL;
        Token tokenLlLI1;
        List listIll1LI1l = lIl.ill1LI1l();
        if (!listIll1LI1l.isEmpty()) {
            tokenLlLI1 = this.f33187IL1Iii.Lil(lIl, 23);
            if (this.f33188ILil.f33224Ii1I1LlI) {
                tokenLlLI1.m15298();
            }
            m15679LlLLL((AbstractC3824IiL) listIll1LI1l.get(listIll1LI1l.size() - 1), 26, this.f33188ILil.f33306ilIlIiI, false);
        } else {
            int iM15304Ll1 = this.f33187IL1Iii.m15304Ll1(lIl.m17388i11LL(), 22) + 1;
            iIi1 iii1M17387lIIiIlL = lIl.m17387lIIiIlL();
            if (iii1M17387lIIiIlL != null) {
                iLL1IL = this.f33187IL1Iii.ILL(iii1M17387lIIiIlL, -1);
            } else {
                iLL1IL = this.f33187IL1Iii.LL1IL(lIl, -1);
            }
            while (true) {
                if (iM15304Ll1 > iLL1IL) {
                    tokenLlLI1 = null;
                    break;
                }
                if (this.f33187IL1Iii.LlLI1(iM15304Ll1).f32803I1I == 23) {
                    tokenLlLI1 = this.f33187IL1Iii.LlLI1(iM15304Ll1);
                    if (this.f33188ILil.f19442iL1) {
                        tokenLlLI1.m15298();
                    }
                } else {
                    iM15304Ll1++;
                }
            }
        }
        if (tokenLlLI1 != null && this.f33188ILil.f19361I1ILII1) {
            tokenLlLI1.m15275L11();
        }
        lI11lLL li11lll = this.f33188ILil;
        Lil(listIll1LI1l, li11lll.f19487lilIL, li11lll.f33266LiiLI);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIi1 iii1) {
        boolean z = this.f33188ILil.f19506I;
        if (iii1.m17318lIlii() instanceof LIl) {
            z = this.f33188ILil.f19562ILI;
        }
        m156861(iii1, 49, z, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI1L1Ll ii1l1ll) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        m156861(ii1l1ll.m17449iIl1il(), 22, true, false);
        if (ii1l1ll.m17454iILiiLl()) {
            z = this.f33188ILil.f19523LL1L11;
        } else {
            z = this.f33188ILil.f33332lii1;
        }
        if (ii1l1ll.m17454iILiiLl()) {
            z2 = this.f33188ILil.f33282i1iI;
        } else {
            z2 = this.f33188ILil.f33229IlLLII1I;
        }
        if (ii1l1ll.m17454iILiiLl()) {
            z3 = this.f33188ILil.f19438iLLII;
        } else {
            z3 = this.f33188ILil.f19480lL1i;
        }
        if (m15683llL1ii(ii1l1ll.m17449iIl1il(), z3)) {
            m156861(ii1l1ll.m17449iIl1il(), 23, z, false);
        } else {
            m156861(ii1l1ll.m17449iIl1il(), 23, z, z2);
            if (ii1l1ll.m17454iILiiLl()) {
                z4 = this.f33188ILil.f33281i1IlIiLI;
            } else {
                z4 = this.f33188ILil.f19525Li;
            }
            if (z4) {
                List listILI1Ll = ii1l1ll.ILI1Ll();
                m15679LlLLL(listILI1Ll.isEmpty() ? ii1l1ll.m17449iIl1il() : (AbstractC3824IiL) listILI1Ll.get(listILI1Ll.size() - 1), 26, true, false);
            }
        }
        if (!ii1l1ll.m17454iILiiLl() ? this.f33188ILil.f19529LlI1 : this.f33188ILil.f19405LLLlI11) {
            if (ii1l1ll.m17455lIIiIlL() != null) {
                this.f33187IL1Iii.Lil(ii1l1ll.m17455lIIiIlL(), 49).m15275L11();
            }
        }
        if (ii1l1ll.LiL1() != null) {
            this.f33187IL1Iii.m15303L111(ii1l1ll.LiL1(), -1).m15298();
        }
        if (ii1l1ll.m17454iILiiLl()) {
            z5 = this.f33188ILil.f19494lIliI;
        } else {
            z5 = this.f33188ILil.f33333lili;
        }
        if (ii1l1ll.m17454iILiiLl()) {
            z6 = this.f33188ILil.f19368II1LL;
        } else {
            z6 = this.f33188ILil.f19383I1ii;
        }
        List listILI1Ll2 = ii1l1ll.ILI1Ll();
        if (ii1l1ll.LiL1() != null) {
            ArrayList arrayList = new ArrayList(listILI1Ll2);
            arrayList.add(0, null);
            listILI1Ll2 = arrayList;
        }
        Lil(listILI1Ll2, z5, z6);
        List listLLIL1 = ii1l1ll.lLIL1();
        if (!listLLIL1.isEmpty()) {
            this.f33187IL1Iii.m15299ILl((AbstractC3824IiL) listLLIL1.get(0), 122).m15275L11();
            if (ii1l1ll.m17454iILiiLl()) {
                z7 = this.f33188ILil.f19371ILi;
            } else {
                z7 = this.f33188ILil.f33227Il1;
            }
            if (ii1l1ll.m17454iILiiLl()) {
                z8 = this.f33188ILil.f19430iIi;
            } else {
                z8 = this.f33188ILil.f33293iIli;
            }
            Lil(listLLIL1, z7, z8);
        }
        List listM17451iLiLI = ii1l1ll.m17451iLiLI();
        if (!listM17451iLiLI.isEmpty()) {
            m15678L111(listM17451iLiLI);
            m15681lIII((AbstractC3824IiL) listM17451iLiLI.get(0), 11, true, false);
            m15679LlLLL((AbstractC3824IiL) listM17451iLiLI.get(listM17451iLiLI.size() - 1), 15, false, true);
        }
        llliI(ii1l1ll);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L1iI1 l1iI1) {
        m156861((AbstractC3824IiL) l1iI1.ill1LI1l().get(0), 22, true, false);
        List listIll1LI1l = l1iI1.ill1LI1l();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listIll1LI1l, li11lll.f33297iLl, li11lll.f19466iLiiI);
        llliI(l1iI1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(il1L il1l) {
        m156861((AbstractC3824IiL) il1l.iI().get(0), 22, true, false);
        List listII = il1l.iI();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listII, li11lll.f19453ilILI, li11lll.f19521LIL1li);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lIiILl1 liiill1) {
        if (liiill1.m17336iiIIi11() == null) {
            return true;
        }
        iL11ll il11llM17335iILilI = liiill1.m17335iILilI();
        lI11lLL li11lll = this.f33188ILil;
        m156861(il11llM17335iILilI, 73, li11lll.f195601lIii, li11lll.f33305il);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IiILI iiILI) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(iiILI, 23, li11lll.f19544ii1, li11lll.f33208II1);
        m15679LlLLL(iiILI.iI(), 26, this.f33188ILil.f33245LIIiL, false);
        m15679LlLLL(iiILI.iI(), 49, this.f33188ILil.f19508II, false);
        I11L(iiILI.m17329iiIIi11());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LI1 li12) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(li12, 23, li11lll.f19544ii1, li11lll.f33208II1);
        m15679LlLLL(li12.m17359LlLiLL(), 26, this.f33188ILil.f33245LIIiL, false);
        m15679LlLLL(li12.m17359LlLiLL(), 49, this.f33188ILil.f19508II, false);
        I11L(li12.I1());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3829iIL c3829iIL) {
        if (c3829iIL.m17309Ll1().IL1Iii() == 13 && c3829iIL.m17482iiIIi11()) {
            m15685l(this.f33187IL1Iii.m15303L111(c3829iIL, 100), c3829iIL.m17480I() ? this.f33188ILil.f19548li : this.f33188ILil.f19468il, c3829iIL.m17480I() ? this.f33188ILil.f33328lLi : this.f33188ILil.f19564I);
        } else {
            m15685l(this.f33187IL1Iii.m15303L111(c3829iIL, 63), c3829iIL.m17480I() ? this.f33188ILil.f19392Ill : this.f33188ILil.f33246LIL, false);
        }
        if (!c3829iIL.m17480I()) {
            m156861(c3829iIL, 103, false, true);
            if (c3829iIL.m17309Ll1().IL1Iii() == 13) {
                List listII = c3829iIL.iI();
                lI11lLL li11lll = this.f33188ILil;
                Lil(listII, li11lll.f33289iIiII, li11lll.f33233Ilii);
            }
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3843L1l c3843L1l) {
        if (c3843L1l.iI() == null || c3843L1l.m17767LlLiLL()) {
            return true;
        }
        this.f33187IL1Iii.Lil(c3843L1l, -1).m15298();
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3839li11 c3839li11) {
        I iM17741LlLiLL = c3839li11.m17741LlLiLL();
        lI11lLL li11lll = this.f33188ILil;
        m15681lIII(iM17741LlLiLL, 23, li11lll.f19488ll1111i, li11lll.f19517L1);
        m15681lIII(c3839li11.m17741LlLiLL(), 76, !(c3839li11.iI() instanceof LlLLL) || this.f33188ILil.f195581, false);
        m15679LlLLL(c3839li11.m17741LlLiLL(), 26, this.f33188ILil.f19363I1l, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LI1l lI1l) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(lI1l, 23, li11lll.f19488ll1111i, li11lll.f19517L1);
        m15681lIII(lI1l.iI(), 26, this.f33188ILil.f19363I1l, false);
        iIlLiL(lI1l.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3850IiL c3850IiL) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(c3850IiL, 23, li11lll.f33209II1l, li11lll.f33304iiilI);
        m15681lIII(c3850IiL.iI(), 26, this.f33188ILil.f33274LlIILI, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(l1ILIl l1ilil) {
        List listM17693iILilI = l1ilil.m17693iILilI();
        if (!listM17693iILilI.isEmpty()) {
            lI11lLL li11lll = this.f33188ILil;
            m156861(l1ilil, 23, li11lll.f19458i, li11lll.f33336ll1i);
            m15681lIII(l1ilil.m17692LlLiLL(), 26, this.f33188ILil.f33300ii1IlLLL, false);
            for (int i = 1; i < listM17693iILilI.size(); i++) {
                AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) listM17693iILilI.get(i);
                lI11lLL li11lll2 = this.f33188ILil;
                m15681lIII(abstractC3824IiL, 25, li11lll2.f33318l1i, li11lll2.f33272Ll11);
            }
            int iM15316il = this.f33187IL1Iii.m15316il((AbstractC3824IiL) listM17693iILilI.get(listM17693iILilI.size() - 1), -1);
            while (iM15316il < this.f33187IL1Iii.size()) {
                int i2 = iM15316il + 1;
                Token tokenLlLI1 = this.f33187IL1Iii.LlLI1(iM15316il);
                int i3 = tokenLlLI1.f32803I1I;
                if (i3 != 25) {
                    if (i3 == 26) {
                        break;
                    }
                } else {
                    m15685l(tokenLlLI1, this.f33188ILil.f33318l1i, false);
                }
                iM15316il = i2;
            }
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llI lli2) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(lli2, 23, li11lll.f19389IilL, li11lll.f33223Ii11i);
        m15681lIII(lli2.iI(), 26, this.f33188ILil.f19404LLIl11l, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llliI lllii) {
        this.f33187IL1Iii.Lil(lllii, 78).m15298();
        if (lllii.m17734LlLiLL() == null) {
            return true;
        }
        I iM17734LlLiLL = lllii.m17734LlLiLL();
        lI11lLL li11lll = this.f33188ILil;
        m15681lIII(iM17734LlLiLL, 63, li11lll.f19463iI1II, li11lll.f19520L1l);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iiLL iill) {
        if (iill.iI() == null) {
            return true;
        }
        int iM15304Ll1 = this.f33187IL1Iii.m15304Ll1(iill, 84);
        if ((iill.iI() instanceof LLil) && !this.f33188ILil.f19498lll) {
            return true;
        }
        this.f33187IL1Iii.LlLI1(iM15304Ll1).m15298();
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIIIiI lIIIiI) {
        int iM15304Ll1 = this.f33187IL1Iii.m15304Ll1(lIIIiI, 75);
        if (this.f33187IL1Iii.LlLI1(iM15304Ll1 + 1).f32803I1I == 23 && !this.f33188ILil.f19426i1lil) {
            return true;
        }
        this.f33187IL1Iii.LlLI1(iM15304Ll1).m15298();
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LII lii) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(lii, 63, li11lll.f33313l11IL, li11lll.f33203I1i);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llL1ii lll1ii) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(lll1ii, 37, li11lll.f33247LIii, li11lll.f33255LLIIllII);
        m156861(lll1ii.m17718lIIiIlL(), 49, this.f33188ILil.f19545l, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lIlii lilii) {
        m156861(lilii.m17721lIIiIlL(), 22, true, false);
        m156861(lilii.m17721lIIiIlL(), 23, this.f33188ILil.f33248LIii1II, false);
        m15683llL1ii(lilii.m17721lIIiIlL(), this.f33188ILil.f19481lL1lLI);
        if (lilii.ill1LI1l() != null) {
            m15681lIII(lilii.ill1LI1l(), 74, true, true);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IL1 il1) {
        m15677ILl(il1, true);
        List listL1iI1 = il1.L1iI1();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listL1iI1, li11lll.f33273Ll11LL11, li11lll.f33198I1II);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iil1 iil1Var) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(iil1Var, 73, li11lll.f195601lIii, li11lll.f33305il);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IliI iliI) {
        m15677ILl(iliI, true);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(li liVar) {
        m15677ILl(liVar, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIlLi lIlLi) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(lIlLi, 100, li11lll.f19443iLLILi, li11lll.f33214IL);
        List listM17384iiIIi11 = lIlLi.m17384iiIIi11();
        if (!lIlLi.m17382I()) {
            return true;
        }
        if (m15683llL1ii(lIlLi, this.f33188ILil.f19480lL1i)) {
            m156861(lIlLi, 23, this.f33188ILil.f33332lii1, false);
        } else {
            lI11lLL li11lll2 = this.f33188ILil;
            m156861(lIlLi, 23, li11lll2.f33332lii1, li11lll2.f33229IlLLII1I);
            m15681lIII(lIlLi.m17383LlLiLL(), 26, this.f33188ILil.f19525Li, false);
        }
        lI11lLL li11lll3 = this.f33188ILil;
        Lil(listM17384iiIIi11, li11lll3.f33333lili, li11lll3.f19383I1ii);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LlLLL llLLL) {
        I11L(llLLL.m17437LlLiLL());
        AbstractC3824IiL abstractC3824IiLM17318lIlii = llLLL.m17318lIlii();
        if (abstractC3824IiLM17318lIlii.m17302ILl() == 0 || (abstractC3824IiLM17318lIlii instanceof iI1L1Ll)) {
            return true;
        }
        m156861(llLLL, 49, this.f33188ILil.f33197I1I1LL1, false);
        if (this.f33188ILil.f195581 && ((abstractC3824IiLM17318lIlii instanceof IlILI) || (abstractC3824IiLM17318lIlii instanceof llI))) {
            this.f33187IL1Iii.LlLI1(this.f33187IL1Iii.LL1IL(llLLL, 33)).m15298();
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i1I1I1l i1i1i1l) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(i1i1i1l, 23, li11lll.f19452ilI1ILI, li11lll.f19384IILLI);
        IlILI ilILIM17667I = i1i1i1l.m17667I();
        m15681lIII(ilILIM17667I, 26, this.f33188ILil.f19554lILiL, false);
        iIlLiL(ilILIM17667I);
        llliI(ilILIM17667I);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3838lL c3838lL) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(c3838lL, 23, li11lll.f19364I1IL, li11lll.f33301iiLIL);
        boolean z = false;
        m15681lIII(c3838lL.iI(), 26, this.f33188ILil.f33220ILiL, false);
        List listM17724I = c3838lL.m17724I();
        lI11lLL li11lll2 = this.f33188ILil;
        Lil(listM17724I, li11lll2.f33270Ll, li11lll2.f33257LLL1);
        List listM17727i11i = c3838lL.m17727i11i();
        lI11lLL li11lll3 = this.f33188ILil;
        Lil(listM17727i11i, li11lll3.f33259LLl, li11lll3.f33308ililL1L1);
        boolean zIsEmpty = c3838lL.m17724I().isEmpty();
        boolean z2 = c3838lL.m17725LlLiLL() == null;
        boolean zIsEmpty2 = c3838lL.m17727i11i().isEmpty();
        lI11lLL li11lll4 = this.f33188ILil;
        m156861(c3838lL, 25, li11lll4.f195021IlI && !zIsEmpty, li11lll4.f19470ili && !z2);
        IlILI ilILIII = c3838lL.iI();
        lI11lLL li11lll5 = this.f33188ILil;
        boolean z3 = li11lll5.f195021IlI && !z2;
        if (li11lll5.f19470ili && !zIsEmpty2) {
            z = true;
        }
        m15681lIII(ilILIII, 25, z3, z);
        iIlLiL(c3838lL.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lILi1lLl lili1lll) {
        AbstractC3824IiL abstractC3824IiLM17318lIlii = lili1lll.m17318lIlii();
        if (abstractC3824IiLM17318lIlii instanceof C3838lL) {
            List listM17713LlLiLL = lili1lll.m17713LlLiLL();
            lI11lLL li11lll = this.f33188ILil;
            Lil(listM17713LlLiLL, li11lll.f33270Ll, li11lll.f33257LLL1);
        } else if (abstractC3824IiLM17318lIlii instanceof iILilI) {
            List listM17713LlLiLL2 = lili1lll.m17713LlLiLL();
            lI11lLL li11lll2 = this.f33188ILil;
            Lil(listM17713LlLiLL2, li11lll2.f19453ilILI, li11lll2.f19521LIL1li);
        }
        this.f33187IL1Iii.m15310lIiI(lili1lll.m17715iiIIi11(), -1).m15275L11();
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ili11 ili11Var) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(ili11Var, 23, li11lll.f19364I1IL, li11lll.f33301iiLIL);
        m15681lIII(ili11Var.iI(), 26, this.f33188ILil.f33220ILiL, false);
        C3835l11 c3835l11M17647I = ili11Var.m17647I();
        lI11lLL li11lll2 = this.f33188ILil;
        m15679LlLLL(c3835l11M17647I, 63, li11lll2.f19507I1IlL, li11lll2.f19400LII1);
        iIlLiL(ili11Var.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3830iLiLI c3830iLiLI) {
        LL1IL(c3830iLiLI.L1iI1());
        m15682lIlii(c3830iLiLI, c3830iLiLI.m17623iiIIi11());
        List listM17622LlLiLL = c3830iLiLI.m17622LlLiLL();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listM17622LlLiLL, li11lll.f19532i1iIiI, li11lll.f19540ii111i);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(illl illlVar) {
        LL1IL(illlVar.L1iI1());
        m15682lIlii(illlVar, illlVar.m17652I());
        List listM17653LlLiLL = illlVar.m17653LlLiLL();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listM17653LlLiLL, li11lll.f19532i1iIiI, li11lll.f19540ii111i);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IIi iIi) {
        List listM17294i11LL = iIi.m17294i11LL();
        LL1IL(listM17294i11LL);
        iIi1(iIi, iIi.I1(), iIi.m17288I());
        if (!listM17294i11LL.isEmpty()) {
            m15681lIII((AbstractC3824IiL) listM17294i11LL.get(0), 36, false, true);
        }
        List listM17289LlLiLL = iIi.m17289LlLiLL();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listM17289LlLiLL, li11lll.f19526Lii, li11lll.f19489llL1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3827LlIl c3827LlIl) {
        LL1IL(c3827LlIl.m17422I());
        m15682lIlii(c3827LlIl, c3827LlIl);
        List listII = c3827LlIl.iI();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listII, li11lll.f19515II, li11lll.f33276LlLl111l);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3836l1L c3836l1L) {
        LL1IL(c3836l1L.m17697iILilI());
        m15682lIlii(c3836l1L, c3836l1L);
        List listII = c3836l1L.iI();
        lI11lLL li11lll = this.f33188ILil;
        Lil(listII, li11lll.f19515II, li11lll.f33276LlLl111l);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3848l c3848l) {
        String string = c3848l.m17793I().toString();
        I iM17795iiIIi11 = c3848l.m17795iiIIi11();
        lI11lLL li11lll = this.f33188ILil;
        m15684lL(string, iM17795iiIIi11, li11lll.f195601lIii, li11lll.f33305il);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C1 c1) {
        C1.IL1Iii iL1IiiM17747iiIIi11 = c1.m17747iiIIi11();
        boolean zTest = Ll1.IL1Iii(f33186I1I.get(iL1IiiM17747iiIIi11)).test(this.f33188ILil);
        boolean zTest2 = Ll1.IL1Iii(f19355IL.get(iL1IiiM17747iiIIi11)).test(this.f33188ILil);
        if (this.f33187IL1Iii.m15311lIII(c1)) {
            lI11lLL li11lll = this.f33188ILil;
            boolean z = li11lll.f19406LLi;
            zTest2 = li11lll.f33202I1LilL;
            zTest = z;
        }
        m15684lL(iL1IiiM17747iiIIi11.toString(), c1.m17746iILilI(), zTest, zTest2);
        Iterator it = c1.m17745LlLiLL().iterator();
        while (it.hasNext()) {
            m15684lL(iL1IiiM17747iiIIi11.toString(), (I) it.next(), zTest, zTest2);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3841IiIi c3841IiIi) {
        C3841IiIi.IL1Iii iL1IiiM17753I = c3841IiIi.m17753I();
        if (!iL1IiiM17753I.equals(C3841IiIi.IL1Iii.f34414ILil) && !iL1IiiM17753I.equals(C3841IiIi.IL1Iii.f34413I1I)) {
            if (iL1IiiM17753I.equals(C3841IiIi.IL1Iii.f20861iILLL1)) {
                String string = iL1IiiM17753I.toString();
                I iM17754LlLiLL = c3841IiIi.m17754LlLiLL();
                lI11lLL li11lll = this.f33188ILil;
                m15684lL(string, iM17754LlLiLL, li11lll.f19444iLi, li11lll.f19527LillIL);
                return true;
            }
            String string2 = iL1IiiM17753I.toString();
            I iM17754LlLiLL2 = c3841IiIi.m17754LlLiLL();
            lI11lLL li11lll2 = this.f33188ILil;
            m15684lL(string2, iM17754LlLiLL2, li11lll2.f19444iLi, li11lll2.f33307ilii);
            return true;
        }
        String string3 = iL1IiiM17753I.toString();
        I iM17754LlLiLL3 = c3841IiIi.m17754LlLiLL();
        lI11lLL li11lll3 = this.f33188ILil;
        m15684lL(string3, iM17754LlLiLL3, li11lll3.f33226IiLIl1I, li11lll3.f33207II);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IlL1ll1 ilL1ll1) {
        lI11lLL li11lll = this.f33188ILil;
        if (!li11lll.f195031L1il && !li11lll.f195591l1) {
            return true;
        }
        String string = ilL1ll1.m17761I().toString();
        int iM15316il = this.f33187IL1Iii.m15316il(ilL1ll1.m17762LlLiLL(), -1);
        while (!string.equals(this.f33187IL1Iii.m15309l1IIi1(iM15316il))) {
            iM15316il++;
        }
        Token tokenLlLI1 = this.f33187IL1Iii.LlLI1(iM15316il);
        lI11lLL li11lll2 = this.f33188ILil;
        m15685l(tokenLlLI1, li11lll2.f195031L1il, li11lll2.f195591l1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LLil lLil) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(lLil, 23, li11lll.f19542il1, li11lll.f33213IIllLll1);
        m15679LlLLL(lLil.m17399LlLiLL(), 26, this.f33188ILil.f33334liliiL1, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C1151 c1151) {
        m156861(c1151, 23, false, this.f33188ILil.f19419L);
        I iM17799LlLiLL = c1151.m17799LlLiLL();
        lI11lLL li11lll = this.f33188ILil;
        m15681lIII(iM17799LlLiLL, 26, li11lll.f19471iL, li11lll.f19398LI1l);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(l lVar) {
        List listLL = lVar.lL();
        for (int i = 1; i < listLL.size(); i++) {
            AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) listLL.get(i);
            lI11lLL li11lll = this.f33188ILil;
            m15681lIII(abstractC3824IiL, 21, li11lll.f19530L, li11lll.f33324lILi1lLl);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L11 l112) {
        I iM17341iiIIi11 = l112.m17341iiIIi11();
        lI11lLL li11lll = this.f33188ILil;
        m15681lIII(iM17341iiIIi11, 29, li11lll.f33193I11IIL1, li11lll.f19546lI);
        I iM17340LlLiLL = l112.m17340LlLiLL();
        lI11lLL li11lll2 = this.f33188ILil;
        m15681lIII(iM17340LlLiLL, 63, li11lll2.f19461i1i, li11lll2.f19561I11);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(I11L i11l) {
        boolean z;
        boolean z2;
        if (i11l.m17318lIlii() instanceof I11li1) {
            lI11lLL li11lll = this.f33188ILil;
            z = li11lll.f19524LLi1;
            z2 = li11lll.f19441iL;
        } else {
            lI11lLL li11lll2 = this.f33188ILil;
            z = li11lll2.f19410LLil1iI;
            z2 = li11lll2.f19436iL11l;
        }
        for (ILLIi iLLIi : i11l.L1iI1()) {
            m156861(iLLIi, 6, z, false);
            LlLI1(iLLIi, z2);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIlLiL iillil) {
        I iM17494I = iillil.m17494I();
        lI11lLL li11lll = this.f33188ILil;
        m15681lIII(iM17494I, 6, li11lll.f33244LIIL, li11lll.f19414LiI1);
        m15679LlLLL(iillil.m17494I(), 67, this.f33188ILil.f33267LiiLIiIL, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(I11li1 i11li1) {
        for (I i : i11li1.m17209LlLiLL()) {
            m15681lIII(i, 6, false, this.f33188ILil.f19484li);
            m15679LlLLL(i, 67, this.f33188ILil.f19432iIlI, false);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3847lL c3847lL) {
        int iM15304Ll1 = this.f33187IL1Iii.m15304Ll1(c3847lL, 49);
        int iLL1IL = this.f33187IL1Iii.LL1IL(c3847lL, 33);
        Token tokenLlLI1 = this.f33187IL1Iii.LlLI1(iLL1IL - 1);
        int i = tokenLlLI1.f32803I1I;
        boolean z = false;
        if (i == 49) {
            Token tokenLlLI12 = this.f33187IL1Iii.LlLI1(iM15304Ll1);
            if (this.f33188ILil.f33230IlLlL && !(c3847lL.m17318lIlii() instanceof C3847lL) && !(c3847lL.m17318lIlii() instanceof IliI)) {
                z = true;
            }
            m15685l(tokenLlLI12, z, this.f33188ILil.f33206I1iIl);
        } else {
            boolean z2 = i == 32;
            m15685l(this.f33187IL1Iii.LlLI1(iM15304Ll1), (!this.f33188ILil.f33230IlLlL || (c3847lL.m17318lIlii() instanceof C3847lL) || (c3847lL.m17318lIlii() instanceof IliI)) ? false : true, this.f33188ILil.f33200I1Iili1 && !(z2 && c3847lL.m17786LlLiLL().isEmpty()));
            List listM17786LlLiLL = c3847lL.m17786LlLiLL();
            lI11lLL li11lll = this.f33188ILil;
            Lil(listM17786LlLiLL, li11lll.f33316l1LIiIl, li11lll.f19486lilI1);
            if (z2) {
                m15685l(tokenLlLI1, this.f33188ILil.f33316l1LIiIl, false);
            }
            m15685l(this.f33187IL1Iii.LlLI1(iLL1IL), this.f33188ILil.f19467iiIiiL && !(z2 && c3847lL.m17786LlLiLL().isEmpty()), false);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3854l1L c3854l1L) {
        List listI1IILIIL = c3854l1L.I1IILIIL();
        boolean zIsEmpty = listI1IILIIL.isEmpty();
        LllL lllLL1iI1 = c3854l1L.L1iI1();
        lI11lLL li11lll = this.f33188ILil;
        m15679LlLLL(lllLL1iI1, 11, li11lll.f33205I1iIi, !zIsEmpty && li11lll.f33331liIi);
        if (!zIsEmpty) {
            m15679LlLLL((AbstractC3824IiL) listI1IILIIL.get(listI1IILIIL.size() - 1), 15, this.f33188ILil.f19482liIlil, false);
            List listI1IILIIL2 = c3854l1L.I1IILIIL();
            lI11lLL li11lll2 = this.f33188ILil;
            Lil(listI1IILIIL2, li11lll2.f33303iii, li11lll2.f19555lL1);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LLlIiil lLlIiil) {
        List listI1 = lLlIiil.I1();
        for (int i = 1; i < listI1.size(); i++) {
            AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) listI1.get(i);
            lI11lLL li11lll = this.f33188ILil;
            m15681lIII(abstractC3824IiL, 21, li11lll.f19556ll, li11lll.f33323lILIlI);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C38491 c38491) {
        lI11lLL li11lll = this.f33188ILil;
        m156861(c38491, 29, li11lll.f19386IIiI, li11lll.f195011ILLL1 || c38491.ill1LI1l() != null);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IiLi iiLi) {
        List listLL = iiLi.lL();
        for (int i = 1; i < listLL.size(); i++) {
            AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) listLL.get(i);
            lI11lLL li11lll = this.f33188ILil;
            m15681lIII(abstractC3824IiL, 27, li11lll.f19530L, li11lll.f33324lILi1lLl);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ILLIi iLLIi) {
        List listII = iLLIi.iI();
        if (!listII.isEmpty()) {
            m156861((AbstractC3824IiL) listII.get(0), 37, true, false);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LLIIllII lLIIllII) {
        LL1IL(lLIIllII.l1Lll());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iiIIi11 iiiii11) {
        LL1IL(iiiii11.l1Lll());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(I1i1LL1 i1i1LL1) {
        LL1IL(i1i1LL1.l1Lll());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lliiI1 lliii1) {
        LL1IL(lliii1.L1iI1());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ILI1Ll iLI1Ll) {
        m15679LlLLL(iLI1Ll.m17271LlLiLL(), 17, true, true);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L1li1 l1li1) {
        m156861(l1li1.m17352I(), 49, this.f33188ILil.f19528Lilil, false);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LlLiLL llLiLL) {
        I11li1(llLiLL.m17791i11i());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lIlIl lilil) {
        I11li1(lilil.m17791i11i());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IliLL1i iliLL1i) {
        I11li1(iliLL1i.m17286LlLiLL());
        return true;
    }
}
