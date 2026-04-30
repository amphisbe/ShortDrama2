package org.greenrobot.eclipse.jdt.internal.formatter;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import org.greenrobot.eclipse.jdt.internal.formatter.I1I;
import p210IlL.lI11lLL;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3828Ll1;
import p2841.C3829iIL;
import p2841.C3832ill;
import p2841.C3835l11;
import p2841.C3838lL;
import p2841.C3839li11;
import p2841.C3843L1l;
import p2841.C3847lL;
import p2841.C3851I;
import p2841.C3852LLlI1;
import p2841.I;
import p2841.I11IIi;
import p2841.IIi1II;
import p2841.IIiI;
import p2841.IL1;
import p2841.IL11L;
import p2841.IiILI;
import p2841.IlILI;
import p2841.IliI;
import p2841.L1iI1;
import p2841.L1li1;
import p2841.LI1;
import p2841.LI1l;
import p2841.LII;
import p2841.LIIIiI;
import p2841.LIl;
import p2841.LIlLi;
import p2841.LL1IL;
import p2841.LlLLL;
import p2841.i1;
import p2841.i1I1I1l;
import p2841.iI;
import p2841.iI1L1Ll;
import p2841.iI1LI;
import p2841.iIIi1;
import p2841.iILiiLl;
import p2841.iIi1;
import p2841.iL11ll;
import p2841.iiLL;
import p2841.il1L;
import p2841.ili11;
import p2841.l1ILIl;
import p2841.lILi1lLl;
import p2841.lIiI;
import p2841.lIlii;
import p2841.li;
import p2841.llI;
import p2841.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I1I extends AbstractC3828Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f32775I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f32776IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lI11lLL f32777ILil;

    public final void ILL(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, String str, boolean z) {
        m15215Ll1(abstractC3824IiL, abstractC3824IiL2, str, z, 0, 0);
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3832ill c3832ill) {
        List listLL = c3832ill.lL();
        if (!listLL.isEmpty() && this.f32776IL1Iii.m15304Ll1((AbstractC3824IiL) listLL.get(0), -1) > 0) {
            m15219lIlii((AbstractC3824IiL) listLL.get(0), this.f32777ILil.f33252LL);
        }
        for (int i = 1; i < listLL.size(); i++) {
            int iLL1IL = this.f32776IL1Iii.LL1IL((AbstractC3824IiL) listLL.get(i - 1), -1);
            int iM15304Ll1 = this.f32776IL1Iii.m15304Ll1((AbstractC3824IiL) listLL.get(i), -1);
            while (iLL1IL < iM15304Ll1) {
                Token tokenLlLI1 = this.f32776IL1Iii.LlLI1(iLL1IL);
                iLL1IL++;
                if (this.f32776IL1Iii.Ilil(tokenLlLI1, this.f32776IL1Iii.LlLI1(iLL1IL)) > 1) {
                    LlLI1(tokenLlLI1, this.f32777ILil.f19492l);
                }
            }
        }
        List listLL2 = c3832ill.LL();
        if (!listLL2.isEmpty()) {
            if (!listLL.isEmpty()) {
                m15219lIlii((AbstractC3824IiL) listLL2.get(0), this.f32777ILil.f19534i11LL);
            }
            for (int i2 = 1; i2 < listLL2.size(); i2++) {
                m15219lIlii((AbstractC3824IiL) listLL2.get(i2), this.f32777ILil.f195051iIl);
            }
        }
        return true;
    }

    public static /* synthetic */ boolean IL1Iii(IlILI ilILI) {
        return (ilILI instanceof C3829iIL) && ((C3829iIL) ilILI).m17482iiIIi11();
    }

    public final void I1I(AbstractC3824IiL abstractC3824IiL, List list) {
        int iIndexOf;
        m15219lIlii(abstractC3824IiL, this.f32777ILil.f19513IillIi);
        if (this.f32777ILil.f33335ll11IIi || (iIndexOf = list.indexOf(abstractC3824IiL) + 1) >= list.size() || !(list.get(iIndexOf) instanceof i1)) {
            LlLI1(this.f32776IL1Iii.m15303L111(abstractC3824IiL, -1), this.f32777ILil.f19447iil1);
        }
    }

    public final void ILil(int i, int i2) {
        int i3 = i + 1;
        if (i3 >= this.f32776IL1Iii.size()) {
            return;
        }
        Token tokenLlLI1 = this.f32776IL1Iii.LlLI1(i);
        Token tokenLlLI12 = this.f32776IL1Iii.LlLI1(i3);
        if (this.f32776IL1Iii.Ilil(tokenLlLI1, tokenLlLI12) >= 2) {
            lI11lLL li11lll = this.f32777ILil;
            if (li11lll.f19399LIIlL) {
                tokenLlLI12.m15276L111(i2 * li11lll.f19462i1lL1l);
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m15212ILl(AbstractC3824IiL abstractC3824IiL) {
        int iM15304Ll1 = this.f32776IL1Iii.m15304Ll1(abstractC3824IiL, -1);
        while (iM15304Ll1 > 0 && this.f32776IL1Iii.LlLI1(iM15304Ll1 - 1).iIi1()) {
            iM15304Ll1--;
        }
        this.f32776IL1Iii.LlLI1(iM15304Ll1).m15288lIlii();
        int iLL1IL = this.f32776IL1Iii.LL1IL(abstractC3824IiL, -1) + 1;
        if (iLL1IL < this.f32776IL1Iii.size()) {
            this.f32776IL1Iii.LlLI1(iLL1IL).m15271IIiI();
        }
    }

    public final void Ilil(AbstractC3824IiL abstractC3824IiL, List list) {
        int iLL1IL;
        if (this.f32777ILil.f19380IliLL1i) {
            Iterator it = list.iterator();
            loop0: while (true) {
                iLL1IL = -1;
                while (it.hasNext()) {
                    IlILI ilILI = (IlILI) it.next();
                    boolean zLil = Lil(ilILI);
                    if (zLil && !(ilILI instanceof LlLLL)) {
                        ILil(this.f32776IL1Iii.LL1IL(ilILI, -1), -1);
                    }
                    if (ilILI instanceof C3829iIL) {
                        if (iLL1IL >= 0) {
                            this.f32776IL1Iii.LlLI1(iLL1IL + 1).m15288lIlii();
                            this.f32776IL1Iii.Lil(ilILI, -1).m15271IIiI();
                        }
                    } else if (!(ilILI instanceof C3852LLlI1) && !(ilILI instanceof C3843L1l) && !(ilILI instanceof LlLLL)) {
                        m15212ILl(ilILI);
                    }
                    if (zLil) {
                        break;
                    } else {
                        iLL1IL = this.f32776IL1Iii.LL1IL(ilILI, -1);
                    }
                }
            }
            if (iLL1IL >= 0) {
                this.f32776IL1Iii.LlLI1(iLL1IL + 1).m15288lIlii();
                this.f32776IL1Iii.m15303L111(abstractC3824IiL, 33).m15271IIiI();
            }
        }
        if (this.f32777ILil.f33261Li) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                IlILI ilILI2 = (IlILI) it2.next();
                if ((ilILI2 instanceof C3852LLlI1) || (ilILI2 instanceof C3843L1l)) {
                    m15212ILl(ilILI2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m15213IL(AbstractC3824IiL abstractC3824IiL) {
        this.f32776IL1Iii.Lil(abstractC3824IiL, -1).ILil();
    }

    public final boolean Lil(IlILI ilILI) {
        return (ilILI instanceof C3852LLlI1) || (ilILI instanceof iiLL) || (ilILI instanceof IIiI) || (ilILI instanceof LIIIiI) || (ilILI instanceof C3843L1l) || (ilILI instanceof LlLLL);
    }

    public final void LlLI1(Token token, int i) {
        if (i >= 0) {
            token.m15282LlLLL(i + 1);
        } else {
            token.m15282LlLLL((~i) + 1);
            token.m15280L1l(false);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m15215Ll1(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, String str, boolean z, int i, int i2) {
        int iM15304Ll1 = abstractC3824IiL2 == null ? this.f32776IL1Iii.m15304Ll1(abstractC3824IiL, 49) : this.f32776IL1Iii.m15316il(abstractC3824IiL2, 49);
        int iLL1IL = this.f32776IL1Iii.LL1IL(abstractC3824IiL, 33);
        Token tokenLlLI1 = this.f32776IL1Iii.LlLI1(iM15304Ll1);
        Token tokenLlLI12 = this.f32776IL1Iii.LlLI1(iLL1IL);
        m15222il(tokenLlLI1, iLL1IL, str);
        LlLI1(tokenLlLI1, i);
        m15220llL1ii(tokenLlLI12, i2);
        if (z) {
            ILil(iM15304Ll1, 1);
            this.f32776IL1Iii.LlLI1(iM15304Ll1 + 1).m15288lIlii();
            tokenLlLI12.m15271IIiI();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15217iILLL1() {
        int iILL = this.f32777ILil.f19490ll1IL1;
        for (Token token : this.f32776IL1Iii) {
            iILL += token.ILL();
            token.m15296LLlI1(this.f32777ILil.f19462i1lL1l * iILL);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m15218lIiI(IlILI ilILI) {
        if (ilILI instanceof LlLLL) {
            return;
        }
        if (!(ilILI instanceof i1) || this.f32777ILil.f33335ll11IIi || (ilILI.m17318lIlii() instanceof i1I1I1l)) {
            m15213IL(ilILI);
            ILil(this.f32776IL1Iii.LL1IL(ilILI, -1), -1);
            m15212ILl(ilILI);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m15219lIlii(AbstractC3824IiL abstractC3824IiL, int i) {
        int iM15304Ll1 = this.f32776IL1Iii.m15304Ll1(abstractC3824IiL, -1);
        while (iM15304Ll1 > 0 && this.f32776IL1Iii.LlLI1(iM15304Ll1 - 1).f32803I1I == 1003) {
            iM15304Ll1--;
        }
        m15220llL1ii(this.f32776IL1Iii.LlLI1(iM15304Ll1), i);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m15220llL1ii(Token token, int i) {
        if (i >= 0) {
            token.m15287lIII(i + 1);
        } else {
            token.m15287lIII((~i) + 1);
            token.m15291iILLl(false);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m15222il(Token token, int i, String str) {
        if (str.equals("next_line")) {
            token.ILil();
            return;
        }
        if (!str.equals("next_line_shifted")) {
            if (str.equals("next_line_on_wrap")) {
                token.m15285l1IIi1();
            }
        } else {
            token.ILil();
            token.m15288lIlii();
            int i2 = i + 1;
            if (i2 < this.f32776IL1Iii.size()) {
                this.f32776IL1Iii.LlLI1(i2).m15271IIiI();
            }
        }
    }

    public I1I(lLi1LL lli1ll, lI11lLL li11lll) {
        this.f32776IL1Iii = lli1ll;
        this.f32777ILil = li11lll;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15214IiL(p2841.AbstractC3826Lil r4) {
        /*
            r3 = this;
            丨丨丨1.I丨iL r0 = r4.m17318lIlii()
            boolean r1 = r3.f32775I1I
            if (r1 == 0) goto Le
            丨IlL丨.lI11lLL r0 = r3.f32777ILil
            boolean r0 = r0.f19472iLl
            goto L77
        Le:
            boolean r1 = r0 instanceof p2841.iIIi1
            if (r1 == 0) goto L18
            丨IlL丨.lI11lLL r0 = r3.f32777ILil
            boolean r0 = r0.f19413LilI
            goto L77
        L18:
            boolean r1 = r0 instanceof p2841.lIiI
            if (r1 == 0) goto L21
            丨IlL丨.lI11lLL r0 = r3.f32777ILil
            boolean r0 = r0.f19566Lii
            goto L77
        L21:
            boolean r1 = r0 instanceof p2841.LIl
            if (r1 == 0) goto L2a
            丨IlL丨.lI11lLL r0 = r3.f32777ILil
            boolean r0 = r0.f19449ii1
            goto L77
        L2a:
            boolean r1 = r0 instanceof p2841.L1iI1
            if (r1 == 0) goto L33
            丨IlL丨.lI11lLL r0 = r3.f32777ILil
            boolean r0 = r0.f19450iiLL
            goto L77
        L33:
            boolean r1 = r0 instanceof p2841.iI1L1Ll
            if (r1 == 0) goto L3c
            丨IlL丨.lI11lLL r0 = r3.f32777ILil
            boolean r0 = r0.f19437iL11ll
            goto L77
        L3c:
            boolean r1 = r0 instanceof p2841.lIlii
            r2 = 0
            if (r1 == 0) goto L51
            丨IlL丨.lI11lLL r1 = r3.f32777ILil
            boolean r1 = r1.f19437iL11ll
            if (r1 == 0) goto L71
            丨丨丨1.lI丨lii r0 = (p2841.lIlii) r0
            丨丨丨1.I丨 r0 = r0.ill1LI1l()
            if (r0 == r4) goto L71
            r0 = 1
            goto L77
        L51:
            boolean r1 = r0 instanceof p2841.il1L
            if (r1 != 0) goto L73
            boolean r1 = r0 instanceof p2841.lILi1lLl
            if (r1 == 0) goto L5a
            goto L73
        L5a:
            boolean r1 = r0 instanceof p2841.C3835l11
            if (r1 == 0) goto L71
            丨IlL丨.lI11lLL r1 = r3.f32777ILil
            boolean r1 = r1.f19535iIli1
            丨丨丨1.I丨iL r0 = r0.m17318lIlii()
            boolean r0 = r0 instanceof p2841.ili11
            if (r0 == 0) goto L6f
            丨IlL丨.lI11lLL r0 = r3.f32777ILil
            boolean r0 = r0.f33232IliI
            goto L77
        L6f:
            r0 = r1
            goto L77
        L71:
            r0 = r2
            goto L77
        L73:
            丨IlL丨.lI11lLL r0 = r3.f32777ILil
            boolean r0 = r0.f33232IliI
        L77:
            if (r0 == 0) goto L83
            org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL r0 = r3.f32776IL1Iii
            r1 = -1
            org.greenrobot.eclipse.jdt.internal.formatter.Token r4 = r0.m15303L111(r4, r1)
            r4.IL1Iii()
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.formatter.I1I.m15214IiL(丨丨丨1.Lil):void");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m15216L11I(List list) {
        int i;
        Iterator it = list.iterator();
        LL1IL ll1il = null;
        while (it.hasNext()) {
            LL1IL ll1il2 = (LL1IL) it.next();
            if (ll1il == null) {
                i = this.f32777ILil.f33265LiL1;
            } else if (!iIi1(ll1il, ll1il2)) {
                i = this.f32777ILil.f19464iILiiLl;
            } else if (ll1il2 instanceof L1iI1) {
                i = this.f32777ILil.f33241LI11;
            } else if (ll1il2 instanceof lIiI) {
                i = this.f32777ILil.f19459i1I1I1l;
            } else if (ll1il2 instanceof iI1L1Ll) {
                if (((iI1L1Ll) ll1il2).m17455lIIiIlL() == null && ((iI1L1Ll) ll1il).m17455lIIiIlL() == null) {
                    i = this.f32777ILil.f19433iI1LI;
                } else {
                    i = this.f32777ILil.f195001;
                }
            } else if (ll1il2 instanceof lIlii) {
                i = this.f32777ILil.f195001;
            } else {
                i = 0;
            }
            m15219lIlii(ll1il2, i);
            ll1il = ll1il2;
        }
        if (ll1il != null) {
            Token tokenM15303L111 = this.f32776IL1Iii.m15303L111(ll1il.m17318lIlii(), -1);
            if (tokenM15303L111.f32803I1I == 33) {
                m15220llL1ii(tokenM15303L111, this.f32777ILil.f33268Liil1L1l);
            }
        }
    }

    public final boolean iIi1(LL1IL ll1il, LL1IL ll1il2) {
        if (ll1il.getClass().equals(ll1il2.getClass())) {
            return true;
        }
        if ((ll1il instanceof lIiI) && (ll1il2 instanceof lIiI)) {
            return true;
        }
        if ((ll1il instanceof L1iI1) || (ll1il instanceof iILiiLl)) {
            if ((ll1il2 instanceof L1iI1) || (ll1il2 instanceof iILiiLl)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m15221lLi1LL(List list) {
        int i;
        boolean zAnyMatch = list.stream().anyMatch(new Predicate() { // from class: 丨IlL丨.i丨LI
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return I1I.IL1Iii((IlILI) obj);
            }
        });
        Iterator it = list.iterator();
        IlILI ilILI = null;
        while (it.hasNext()) {
            IlILI ilILI2 = (IlILI) it.next();
            if (!(ilILI2 instanceof LlLLL) && ((!zAnyMatch || (ilILI2 instanceof C3829iIL)) && (!(ilILI2 instanceof i1) || this.f32777ILil.f33335ll11IIi))) {
                if (!zAnyMatch && (ilILI2 instanceof C3829iIL) && Lil(ilILI)) {
                    i = this.f32777ILil.f33291iIlL1;
                } else {
                    i = 0;
                }
                m15219lIlii(ilILI2, i);
            }
            ilILI = ilILI2;
        }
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
    public boolean visit(iIIi1 iiii1) {
        if (iiii1.m17777LlLiLL() == null) {
            m15219lIlii(iiii1, this.f32777ILil.f33217ILI1Ll);
        } else {
            LlLI1(this.f32776IL1Iii.m15303L111(iiii1.m17777LlLiLL(), -1), this.f32777ILil.f33217ILI1Ll);
        }
        LlLI1(this.f32776IL1Iii.m15303L111(iiii1, -1), this.f32777ILil.f19431iIl1il);
        this.f32775I1I = false;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI1LI ii1li) {
        m15213IL(ii1li);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3851I c3851i) {
        m15216L11I(c3851i.ill1LI1l());
        if (c3851i.m17718lIIiIlL().I11li1() == -1) {
            return true;
        }
        m15213IL(c3851i);
        iL11ll il11llM17718lIIiIlL = c3851i.m17718lIIiIlL();
        lI11lLL li11lll = this.f32777ILil;
        ILL(c3851i, il11llM17718lIIiIlL, li11lll.f19401LIl, li11lll.f19512IiIi);
        this.f32775I1I = false;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI iIVar) {
        iL11ll il11llM17718lIIiIlL = iIVar.m17718lIIiIlL();
        lI11lLL li11lll = this.f32777ILil;
        ILL(iIVar, il11llM17718lIIiIlL, li11lll.f33290iIilII1, li11lll.f33277Lli);
        List listIll1LI1l = iIVar.ill1LI1l();
        List listM17445iI1LI = iIVar.m17445iI1LI();
        if (!listIll1LI1l.isEmpty()) {
            if (!listM17445iI1LI.isEmpty()) {
                ArrayList arrayList = new ArrayList(listIll1LI1l);
                arrayList.add(0, (LL1IL) listM17445iI1LI.get(0));
                listIll1LI1l = arrayList;
            }
            m15216L11I(listIll1LI1l);
        }
        for (int i = 0; i < listM17445iI1LI.size(); i++) {
            LIl lIl = (LIl) listM17445iI1LI.get(i);
            if (lIl.iI() != null) {
                this.f32776IL1Iii.Lil(lIl, 1003).ILil();
            }
            if (lIl.m17387lIIiIlL() != null && i < listM17445iI1LI.size() - 1) {
                this.f32776IL1Iii.m15310lIiI(lIl, 32).IL1Iii();
            }
        }
        int iM15316il = listM17445iI1LI.isEmpty() ? this.f32776IL1Iii.m15316il(iIVar.m17718lIIiIlL(), 49) + 1 : this.f32776IL1Iii.m15316il((AbstractC3824IiL) listM17445iI1LI.get(listM17445iI1LI.size() - 1), -1);
        while (true) {
            Token tokenLlLI1 = this.f32776IL1Iii.LlLI1(iM15316il);
            if (!tokenLlLI1.iIi1()) {
                if (tokenLlLI1.f32803I1I == 25) {
                    tokenLlLI1.IL1Iii();
                } else {
                    this.f32775I1I = false;
                    return true;
                }
            }
            iM15316il++;
        }
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llL1ii lll1ii) {
        iL11ll il11llM17718lIIiIlL = lll1ii.m17718lIIiIlL();
        lI11lLL li11lll = this.f32777ILil;
        ILL(lll1ii, il11llM17718lIIiIlL, li11lll.f19365IIiI, li11lll.f19407LLil);
        m15216L11I(lll1ii.ill1LI1l());
        if (lll1ii.m17391LlLiLL() == 0) {
            this.f32776IL1Iii.m15299ILl(lll1ii.m17718lIIiIlL(), 37).ILil();
        }
        this.f32775I1I = false;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIi1 iii1) {
        if (iii1.m17318lIlii() instanceof LIl) {
            lI11lLL li11lll = this.f32777ILil;
            ILL(iii1, null, li11lll.f19499li11, li11lll.f19514IlL1ll1);
        } else {
            lI11lLL li11lll2 = this.f32777ILil;
            ILL(iii1, null, li11lll2.f19497lliiI1, li11lll2.f19512IiIi);
        }
        m15216L11I(iii1.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI1L1Ll ii1l1ll) {
        this.f32775I1I = false;
        if (ii1l1ll.m17455lIIiIlL() == null) {
            return true;
        }
        String str = ii1l1ll.m17454iILiiLl() ? this.f32777ILil.f19370ILLIi : this.f32777ILil.f19454ili11;
        LlLLL llLLLM17455lIIiIlL = ii1l1ll.m17455lIIiIlL();
        lI11lLL li11lll = this.f32777ILil;
        m15215Ll1(llLLLM17455lIIiIlL, null, str, li11lll.f19570l1L, li11lll.f33242LII, li11lll.f33251LIlLi);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LlLLL llLLL) {
        for (IlILI ilILI : llLLL.m17437LlLiLL()) {
            LlLLL llLLL2 = llLLL;
            if (this.f32777ILil.f33335ll11IIi || !(ilILI instanceof i1)) {
                m15213IL(ilILI);
            }
            llLLL = llLLL2;
        }
        AbstractC3824IiL abstractC3824IiLM17318lIlii = llLLL.m17318lIlii();
        if (abstractC3824IiLM17318lIlii.m17302ILl() == 0 || (abstractC3824IiLM17318lIlii instanceof iI1L1Ll)) {
            return true;
        }
        lI11lLL li11lll = this.f32777ILil;
        String str = li11lll.f19428iI1iI;
        if (abstractC3824IiLM17318lIlii instanceof IiILI) {
            List listM17329iiIIi11 = ((IiILI) abstractC3824IiLM17318lIlii).m17329iiIIi11();
            int iIndexOf = listM17329iiIIi11.indexOf(llLLL);
            if (iIndexOf > 0 && (listM17329iiIIi11.get(iIndexOf - 1) instanceof C3829iIL)) {
                str = this.f32777ILil.f19362I1L11L;
            }
        } else if (abstractC3824IiLM17318lIlii instanceof LIlLi) {
            str = li11lll.f33279i1;
        }
        String str2 = str;
        lI11lLL li11lll2 = this.f32777ILil;
        LlLLL llLLL3 = llLLL;
        m15215Ll1(llLLL3, null, str2, li11lll2.f19536iIIi1, li11lll2.f33322lI1I1, li11lll2.f33329li);
        if (abstractC3824IiLM17318lIlii instanceof LlLLL) {
            I1I(llLLL3, ((LlLLL) abstractC3824IiLM17318lIlii).m17437LlLiLL());
        } else if ((abstractC3824IiLM17318lIlii instanceof IlILI) && (abstractC3824IiLM17318lIlii.m17318lIlii() instanceof LlLLL)) {
            I1I(abstractC3824IiLM17318lIlii, ((LlLLL) abstractC3824IiLM17318lIlii.m17318lIlii()).m17437LlLiLL());
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IiILI iiILI) {
        I iII = iiILI.iI();
        lI11lLL li11lll = this.f32777ILil;
        m15215Ll1(iiILI, iII, li11lll.f33285iI, li11lll.f19516L, li11lll.f33322lI1I1, li11lll.f33329li);
        List listM17329iiIIi11 = iiILI.m17329iiIIi11();
        Ilil(iiILI, listM17329iiIIi11);
        m15221lLi1LL(listM17329iiIIi11);
        if (!(iiILI.m17318lIlii() instanceof LlLLL)) {
            return true;
        }
        I1I(iiILI, ((LlLLL) iiILI.m17318lIlii()).m17437LlLiLL());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LI1 li12) {
        I iM17359LlLiLL = li12.m17359LlLiLL();
        lI11lLL li11lll = this.f32777ILil;
        m15215Ll1(li12, iM17359LlLiLL, li11lll.f33285iI, li11lll.f19516L, li11lll.f33322lI1I1, li11lll.f33329li);
        List listI1 = li12.I1();
        Ilil(li12, listI1);
        m15221lLi1LL(listI1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3839li11 c3839li11) {
        IlILI ilILIII = c3839li11.iI();
        boolean z = this.f32777ILil.f33264LiI1III;
        if (!z) {
            m15218lIiI(ilILIII);
        }
        if (!this.f32777ILil.f33204I1i1LL1 && ((ilILIII instanceof LlLLL) || (ilILIII instanceof i1) || z)) {
            return true;
        }
        this.f32776IL1Iii.m15299ILl(c3839li11.m17741LlLiLL(), 76).ILil();
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LII lii) {
        if (!this.f32777ILil.f33312l11) {
            return true;
        }
        this.f32776IL1Iii.Lil(lii, 63).IL1Iii();
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3847lL c3847lL) {
        int iM15304Ll1 = this.f32776IL1Iii.m15304Ll1(c3847lL, 49);
        int iLL1IL = this.f32776IL1Iii.LL1IL(c3847lL, 33);
        int i = iM15304Ll1 + 1;
        boolean z = i == iLL1IL;
        if (z) {
            ILil(iM15304Ll1, this.f32777ILil.f19475lIIiIlL);
            iLL1IL = this.f32776IL1Iii.LL1IL(c3847lL, 33);
        }
        Token tokenLlLI1 = this.f32776IL1Iii.LlLI1(iM15304Ll1);
        Token tokenLlLI12 = this.f32776IL1Iii.LlLI1(iLL1IL);
        if (!(c3847lL.m17318lIlii() instanceof C3847lL)) {
            Token tokenLlLI13 = this.f32776IL1Iii.LlLI1(i);
            for (int i2 = 0; i2 < this.f32777ILil.f19475lIIiIlL; i2++) {
                tokenLlLI13.m15288lIlii();
                tokenLlLI12.m15271IIiI();
            }
        }
        if (!z || !this.f32777ILil.f19538iL1II) {
            m15222il(tokenLlLI1, iLL1IL, this.f32777ILil.f33256LLL);
        }
        if (!z) {
            if (this.f32777ILil.f33228IlILI) {
                tokenLlLI1.IL1Iii();
            }
            if (this.f32777ILil.f33315l1L) {
                tokenLlLI12.ILil();
            }
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IL1 il1) {
        m15214IiL(il1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IliI iliI) {
        m15214IiL(iliI);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(li liVar) {
        m15214IiL(liVar);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(il1L il1l) {
        this.f32775I1I = false;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3835l11 c3835l11) {
        this.f32775I1I = false;
        if (c3835l11.m17318lIlii() instanceof iI1L1Ll) {
            this.f32775I1I = c3835l11.LL() == 0;
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lILi1lLl lili1lll) {
        this.f32775I1I = false;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L1iI1 l1iI1) {
        this.f32775I1I = false;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lIlii lilii) {
        this.f32775I1I = false;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIl lIl) {
        this.f32775I1I = false;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IIi1II iIi1II) {
        this.f32775I1I = true;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LI1l lI1l) {
        if (this.f32777ILil.f19423Li) {
            return true;
        }
        m15218lIiI(lI1l.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3838lL c3838lL) {
        if (this.f32777ILil.f19420L1ILII) {
            return true;
        }
        m15218lIiI(c3838lL.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ili11 ili11Var) {
        if (this.f32777ILil.f19420L1ILII) {
            return true;
        }
        m15218lIiI(ili11Var.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i1I1I1l i1i1i1l) {
        IlILI ilILIII = i1i1i1l.iI();
        IlILI ilILIM17667I = i1i1i1l.m17667I();
        if (ilILIII != null) {
            if (this.f32777ILil.f33250LIlIlIL || !(ilILIM17667I instanceof LlLLL)) {
                this.f32776IL1Iii.m15299ILl(ilILIII, 114).ILil();
            }
            lI11lLL li11lll = this.f32777ILil;
            if (!li11lll.f19367IILLi && (!li11lll.f19460i1Ii11l || !(ilILIII instanceof i1I1I1l))) {
                m15218lIiI(ilILIII);
            }
        }
        lI11lLL li11lll2 = this.f32777ILil;
        if (li11lll2.f19448iilIl) {
            return true;
        }
        if (li11lll2.f19539iLL && ilILIII == null) {
            return true;
        }
        m15218lIiI(ilILIM17667I);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(l1ILIl l1ilil) {
        if (l1ilil.m17691I() == null || !this.f32777ILil.f33310illl) {
            return true;
        }
        this.f32776IL1Iii.m15299ILl(l1ilil.m17691I(), 113).ILil();
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llI lli2) {
        if (!this.f32777ILil.f19378IlLLl) {
            return true;
        }
        m15213IL(lli2);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L1li1 l1li1) {
        int i;
        L1li1 l1li12;
        I1I i1i;
        m15213IL(l1li1);
        List<IL11L> listM17354iILilI = l1li1.m17354iILilI();
        I11IIi i11IIiM17352I = l1li1.m17352I();
        lI11lLL li11lll = this.f32777ILil;
        String str = li11lll.f19401LIl;
        boolean z = li11lll.f19512IiIi;
        int i2 = listM17354iILilI.isEmpty() ? 0 : this.f32777ILil.f33265LiL1;
        if (listM17354iILilI.isEmpty()) {
            i = 0;
            i1i = this;
            l1li12 = l1li1;
        } else {
            i = this.f32777ILil.f33268Liil1L1l;
            l1li12 = l1li1;
            i1i = this;
        }
        i1i.m15215Ll1(l1li12, i11IIiM17352I, str, z, i2, i);
        IL11L il11l = null;
        for (IL11L il11l2 : listM17354iILilI) {
            if (il11l != null) {
                m15219lIlii(il11l2, il11l.getClass().equals(il11l2.getClass()) ? i1i.f32777ILil.f33241LI11 : i1i.f32777ILil.f19464iILiiLl);
            }
            il11l = il11l2;
        }
        i1i.f32775I1I = false;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Type inference failed for: r1v3, types: [org.greenrobot.eclipse.jdt.internal.formatter.Token] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // p2841.AbstractC3828Ll1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean visit(p2841.LLii1I r21) {
        /*
            r20 = this;
            r0 = r20
            丨IlL丨.lI11lLL r1 = r0.f32777ILil
            int r1 = r1.f19518L1I
            r2 = 8
            r3 = 1
            if (r1 != r2) goto Lc
            return r3
        Lc:
            org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL r1 = r0.f32776IL1Iii
            r2 = 48
            r4 = r21
            org.greenrobot.eclipse.jdt.internal.formatter.Token r1 = r1.Lil(r4, r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            org.greenrobot.eclipse.jdt.internal.formatter.Token r5 = new org.greenrobot.eclipse.jdt.internal.formatter.Token
            int r6 = r1.f32804IL1Iii
            int r7 = r6 + 2
            r8 = 0
            r5.<init>(r6, r7, r8)
            r4.add(r5)
            int r5 = r1.f32804IL1Iii
            int r5 = r5 + 3
            r6 = -1
            r7 = 2147483647(0x7fffffff, float:NaN)
            r9 = r6
        L31:
            int r10 = r1.f32806ILil
            if (r5 <= r10) goto L6b
            org.greenrobot.eclipse.jdt.internal.formatter.Token$IL1Iii r11 = new org.greenrobot.eclipse.jdt.internal.formatter.Token$IL1Iii
            org.greenrobot.eclipse.jdt.internal.formatter.Token$WrapMode r12 = org.greenrobot.eclipse.jdt.internal.formatter.Token.WrapMode.DISABLED
            r18 = 0
            r19 = 0
            r13 = 0
            r14 = -1
            r15 = 0
            r16 = 0
            r17 = 1065353216(0x3f800000, float:1.0)
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            r5 = r3
        L48:
            int r6 = r4.size()
            if (r5 < r6) goto L52
            r1.m15295(r4)
            return r3
        L52:
            java.lang.Object r6 = r4.get(r5)
            org.greenrobot.eclipse.jdt.internal.formatter.Token r6 = (org.greenrobot.eclipse.jdt.internal.formatter.Token) r6
            org.greenrobot.eclipse.jdt.internal.formatter.Token r8 = new org.greenrobot.eclipse.jdt.internal.formatter.Token
            int r9 = r6.f32804IL1Iii
            int r9 = r9 + r7
            int r10 = r6.f32806ILil
            r8.<init>(r6, r9, r10, r2)
            r8.m15277LIll(r11)
            r4.set(r5, r8)
            int r5 = r5 + 1
            goto L48
        L6b:
            r10 = r5
            r11 = r6
            r12 = r11
        L6e:
            int r13 = r1.f32806ILil
            if (r10 <= r13) goto L73
            goto La4
        L73:
            org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL r13 = r0.f32776IL1Iii
            int r14 = r10 + 1
            char r13 = r13.I1I(r10)
            r15 = 10
            r2 = 13
            if (r13 == r2) goto L94
            if (r13 != r15) goto L84
            goto L94
        L84:
            r2 = 32
            if (r13 == r2) goto L90
            r2 = 9
            if (r13 == r2) goto L90
            if (r11 != r6) goto L8f
            r11 = r10
        L8f:
            r12 = r10
        L90:
            r10 = r14
            r2 = 48
            goto L6e
        L94:
            org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL r3 = r0.f32776IL1Iii
            char r3 = r3.I1I(r14)
            if (r3 == r2) goto L9e
            if (r3 != r15) goto La3
        L9e:
            if (r3 == r13) goto La3
            int r10 = r10 + 2
            goto La4
        La3:
            r10 = r14
        La4:
            if (r11 == r6) goto Lbf
            org.greenrobot.eclipse.jdt.internal.formatter.Token r2 = new org.greenrobot.eclipse.jdt.internal.formatter.Token
            r2.<init>(r5, r12, r8)
            int r9 = r9 + 1
            r2.m15287lIII(r9)
            r4.add(r2)
            int r11 = r11 - r5
            int r7 = java.lang.Math.min(r7, r11)
            r9 = r8
        Lb9:
            r5 = r10
            r2 = 48
            r3 = 1
            goto L31
        Lbf:
            int r9 = r9 + 1
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.formatter.I1I.visit(丨丨丨1.LLii1I):boolean");
    }
}
