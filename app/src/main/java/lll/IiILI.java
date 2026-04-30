package lll;

import iI11.LlLI1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL;
import p210IlL.ii1;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3828Ll1;
import p2841.C1;
import p2841.C3827LlIl;
import p2841.C3830iLiLI;
import p2841.C3836l1L;
import p2841.C3838lL;
import p2841.C3839li11;
import p2841.C3842L;
import p2841.C3847lL;
import p2841.C3848l;
import p2841.C3851I;
import p2841.C3854l1L;
import p2841.I;
import p2841.IIi;
import p2841.IiL;
import p2841.IiLi;
import p2841.IliLL1i;
import p2841.L11;
import p2841.L1iI1;
import p2841.LI1l;
import p2841.LIl;
import p2841.LLIIllII;
import p2841.LlLLL;
import p2841.LlLiLL;
import p2841.LllL;
import p2841.i11i;
import p2841.i1I1I1l;
import p2841.iI;
import p2841.iI1L1Ll;
import p2841.iIi1;
import p2841.iiIIi11;
import p2841.il1L;
import p2841.ili11;
import p2841.l1ILIl;
import p2841.lIiILl1;
import p2841.llI;
import p2841.llL1ii;
import p2841.lliiI1;

/* JADX INFO: renamed from: lll.I丨丨iILI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IiILI extends AbstractC3828Ll1 {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Map f31550ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final Map f17394Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final Map f17395lIiI;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f31551I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f31552IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p210IlL.lI11lLL f31553ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final C3689IiIi f17396IL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public List f31554Ilil = new ArrayList();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List f17400lLi1LL = new ArrayList();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List f17399iILLL1 = new ArrayList();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f17397IiL = -1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f17398L11I = -1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f17401il = 0;

    /* JADX INFO: renamed from: lll.I丨丨iILI$I1I */
    public class I1I extends AbstractC3828Ll1 {
        public I1I() {
        }

        @Override // p2841.AbstractC3828Ll1
        public boolean visit(LIl lIl) {
            IiILI.this.f31552IL1Iii.Lil(lIl, -1).m15277LIll(null);
            return true;
        }
    }

    /* JADX INFO: renamed from: lll.I丨丨iILI$IL1Iii */
    public class IL1Iii extends AbstractC3828Ll1 {
        public IL1Iii() {
        }

        @Override // p2841.AbstractC3828Ll1
        public boolean visit(LlLLL llLLL) {
            IiILI iiILI = IiILI.this;
            iiILI.I11li1(llLLL, iiILI.f31552IL1Iii.m15304Ll1(llLLL, -1));
            return false;
        }
    }

    /* JADX INFO: renamed from: lll.I丨丨iILI$ILil */
    public class ILil extends ii1 {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public boolean f31557ILL;

        public ILil() {
            this.f31557ILL = IiILI.this.f31553ILil.f19397L1ll;
        }

        @Override // p210IlL.ii1
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public boolean mo13569il(Token token, int i) {
            int iM13564lL = IiILI.this.m13564lL(Ilil(), token);
            if (iM13564lL > 1 || ((!this.f31557ILL && token.m152971()) || i == 0)) {
                token.m15287lIII(iM13564lL);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: lll.I丨丨iILI$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final I f31558IL1Iii;

        public static boolean I1I(AbstractC3824IiL abstractC3824IiL) {
            return (abstractC3824IiL instanceof i11i) || (abstractC3824IiL instanceof C3842L) || (abstractC3824IiL instanceof IiL) || (abstractC3824IiL instanceof p2841.LIlIlIL);
        }

        public I IL1Iii() {
            I i = this.f31558IL1Iii;
            if (i instanceof i11i) {
                return ((i11i) i).m17771LlLiLL();
            }
            if (i instanceof C3842L) {
                return ((C3842L) i).m17764i11i();
            }
            if (i instanceof IiL) {
                return ((IiL) i).m17275LlLiLL();
            }
            if (i instanceof p2841.LIlIlIL) {
                return ((p2841.LIlIlIL) i).m17378I();
            }
            throw new AssertionError();
        }

        public int ILil(lLi1LL lli1ll) {
            I i = this.f31558IL1Iii;
            if (i instanceof i11i) {
                return lli1ll.m15304Ll1(((i11i) i).m17770I(), 22);
            }
            if (i instanceof C3842L) {
                return lli1ll.m15304Ll1(((C3842L) i).I1(), 22);
            }
            if (i instanceof IiL) {
                return lli1ll.LL1IL(i, 35);
            }
            if (i instanceof p2841.LIlIlIL) {
                return lli1ll.LL1IL(i, 34);
            }
            throw new AssertionError();
        }

        public IL(I i) {
            this.f31558IL1Iii = i;
        }
    }

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        for (C1.IL1Iii iL1Iii : Arrays.asList(C1.IL1Iii.f34401ILil, C1.IL1Iii.f34399I1I, C1.IL1Iii.f20842IL)) {
            map.put(iL1Iii, 1);
            map2.put(iL1Iii, new ToIntFunction() { // from class: lll.IlILI
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19388IiL;
                }
            });
            map3.put(iL1Iii, new Predicate() { // from class: lll.illl
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19469il1Li;
                }
            });
        }
        for (C1.IL1Iii iL1Iii2 : Arrays.asList(C1.IL1Iii.f34402Ilil, C1.IL1Iii.f20850lLi1LL)) {
            map.put(iL1Iii2, 2);
            map2.put(iL1Iii2, new ToIntFunction() { // from class: lll.I1i1LL1
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19422L11I;
                }
            });
            map3.put(iL1Iii2, new Predicate() { // from class: lll.iIL丨
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f33296iLiIi;
                }
            });
        }
        for (C1.IL1Iii iL1Iii3 : Arrays.asList(C1.IL1Iii.f20846iILLL1, C1.IL1Iii.f20843IiL, C1.IL1Iii.f20845L11I)) {
            map.put(iL1Iii3, 3);
            map2.put(iL1Iii3, new ToIntFunction() { // from class: lll.LI1
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f33219ILL;
                }
            });
            map3.put(iL1Iii3, new Predicate() { // from class: lll.ii丨丨LL
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19390Il;
                }
            });
        }
        for (C1.IL1Iii iL1Iii4 : Arrays.asList(C1.IL1Iii.f20851il, C1.IL1Iii.f34400ILL, C1.IL1Iii.f20844Ll1, C1.IL1Iii.f20847lIiI)) {
            map.put(iL1Iii4, 4);
            map2.put(iL1Iii4, new ToIntFunction() { // from class: lll.iL1丨1ll
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19418Ll1;
                }
            });
            map3.put(iL1Iii4, new Predicate() { // from class: lll.Lil丨I丨
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19445iLl11I;
                }
            });
        }
        for (C1.IL1Iii iL1Iii5 : Arrays.asList(C1.IL1Iii.f20841ILl, C1.IL1Iii.f34403Lil)) {
            map.put(iL1Iii5, 5);
            map2.put(iL1Iii5, new ToIntFunction() { // from class: lll.丨iIli1
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19418Ll1;
                }
            });
            map3.put(iL1Iii5, new Predicate() { // from class: lll.IliI
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19445iLl11I;
                }
            });
        }
        C1.IL1Iii iL1Iii6 = C1.IL1Iii.f20848lIlii;
        map.put(iL1Iii6, 6);
        C1.IL1Iii iL1Iii7 = C1.IL1Iii.f34404LlLI1;
        map.put(iL1Iii7, 7);
        C1.IL1Iii iL1Iii8 = C1.IL1Iii.f20849llL1ii;
        map.put(iL1Iii8, 8);
        for (C1.IL1Iii iL1Iii9 : Arrays.asList(iL1Iii6, iL1Iii7, iL1Iii8)) {
            map2.put(iL1Iii9, new ToIntFunction() { // from class: lll.i1iL1
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19477lIiI;
                }
            });
            map3.put(iL1Iii9, new Predicate() { // from class: lll.IlL丨Ll
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19379IlliI;
                }
            });
        }
        C1.IL1Iii iL1Iii10 = C1.IL1Iii.f34406iIlLiL;
        map.put(iL1Iii10, 9);
        C1.IL1Iii iL1Iii11 = C1.IL1Iii.f34405iIi1;
        map.put(iL1Iii11, 10);
        for (C1.IL1Iii iL1Iii12 : Arrays.asList(iL1Iii10, iL1Iii11)) {
            map2.put(iL1Iii12, new ToIntFunction() { // from class: lll.l1L
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f19372ILl;
                }
            });
            map3.put(iL1Iii12, new Predicate() { // from class: lll.LIlIlIL
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((p210IlL.lI11lLL) obj).f33210II1lI;
                }
            });
        }
        f31550ILL = Collections.unmodifiableMap(map);
        f17394Ll1 = Collections.unmodifiableMap(map2);
        f17395lIiI = Collections.unmodifiableMap(map3);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m13556L1l(List list, int i, int i2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) list.get(i3);
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(abstractC3824IiL, -1)));
            if (i3 > 0) {
                this.f17400lLi1LL.add(Integer.valueOf(this.f31552IL1Iii.ILL(abstractC3824IiL, i)));
            }
        }
        if (this.f31554Ilil.isEmpty()) {
            return;
        }
        Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(((Integer) this.f31554Ilil.get(0)).intValue());
        if (this.f17397IiL < 0) {
            this.f17397IiL = this.f31552IL1Iii.m15302IiL(tokenLlLI1.f32804IL1Iii - 1, i2, false);
        }
        if (list.isEmpty() || this.f17398L11I >= 0) {
            return;
        }
        this.f17398L11I = this.f31552IL1Iii.LL1IL((AbstractC3824IiL) list.get(list.size() - 1), -1);
    }

    public final void llI(int i, AbstractC3824IiL abstractC3824IiL) {
        m13559l1IIi1(i, true, abstractC3824IiL);
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(p2841.IL1 il1) {
        m13557LlLLL(this.f31552IL1Iii.m15316il(il1.m17417LlLiLL(), 23), this.f31552IL1Iii.LL1IL(il1, 26), this.f31553ILil.f33317l1Lll);
        llliI(il1.L1iI1(), this.f31553ILil.f33221ILil);
        return true;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int m13564lL(Token token, Token token2) {
        List listM15279Ll1;
        List listM15279Ll12;
        if ((token != null && !token.I11li1()) || (token2 != null && !token2.m15293lL())) {
            return 0;
        }
        if (token != null && (listM15279Ll12 = token.m15279Ll1()) != null && !listM15279Ll12.isEmpty()) {
            token = (Token) listM15279Ll12.get(listM15279Ll12.size() - 1);
        }
        if (token2 != null && (listM15279Ll1 = token2.m15279Ll1()) != null && !listM15279Ll1.isEmpty()) {
            token2 = (Token) listM15279Ll1.get(0);
        }
        int iIlil = this.f31552IL1Iii.Ilil(token, token2);
        int i = this.f31553ILil.f33286iI1ILI;
        if (token != null && token2 != null) {
            i++;
        }
        return Math.min(iIlil, i);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m13567LLlI1(int i) {
        llI(i, null);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static /* synthetic */ boolean m13544ILl(IiILI iiILI, p2841.IlILI ilILI) {
        return iiILI.f31552IL1Iii.Lil(ilILI, -1).m15272ILl() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006c A[PHI: r3
  0x006c: PHI (r3v2 int) = (r3v0 int), (r3v3 int), (r3v3 int) binds: [B:41:0x0060, B:43:0x0064, B:45:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.formatter.Token.IL1Iii I11L(int r17, float r18, boolean r19, p2841.AbstractC3824IiL r20) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lll.IiILI.I11L(int, float, boolean, 丨丨丨1.I丨iL):org.greenrobot.eclipse.jdt.internal.formatter.Token$IL1Iii");
    }

    public void I11li1(AbstractC3824IiL abstractC3824IiL, int i) {
        int iILL = this.f31552IL1Iii.LlLI1(i).ILL();
        int i2 = -iILL;
        int iM15314lLi1LL = this.f31552IL1Iii.m15314lLi1LL(i);
        int i3 = i;
        while (true) {
            if (i3 < iM15314lLi1LL) {
                break;
            }
            int iM15281L11I = this.f31552IL1Iii.LlLI1(i3).m15281L11I();
            if (iM15281L11I > 0) {
                i2 = (iILL * (-2)) + iM15281L11I;
                break;
            }
            i3--;
        }
        int i4 = i2;
        int iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(abstractC3824IiL, -1);
        int iLL1IL = this.f31552IL1Iii.LL1IL(abstractC3824IiL, -1);
        Token token = null;
        while (iM15304Ll1 <= iLL1IL) {
            Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(iM15304Ll1);
            if ((tokenLlLI1.m15272ILl() > 0 || (token != null && token.m15286lIiI() > 0)) && (tokenLlLI1.LlLI1() == null || tokenLlLI1.LlLI1().f32812IL1Iii == Token.WrapMode.BLOCK_INDENT)) {
                int iILL2 = tokenLlLI1.ILL() + i4;
                tokenLlLI1.m15277LIll(new Token.IL1Iii(Token.WrapMode.BLOCK_INDENT, i, iILL2));
                tokenLlLI1.m15296LLlI1(iILL2 + iILL);
            }
            iM15304Ll1++;
            token = tokenLlLI1;
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final boolean m13553IIi(C1 c1, C1 c12) {
        Map map = f31550ILL;
        Integer num = (Integer) map.get(c1.m17747iiIIi11());
        Integer num2 = (Integer) map.get(c12.m17747iiIIi11());
        if (num == null || num2 == null) {
            return false;
        }
        return num.equals(num2);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m13555LIll(int i, Token.IL1Iii iL1Iii, boolean z) {
        int iIntValue = ((Integer) this.f31554Ilil.get(i)).intValue();
        if (z) {
            for (int i2 = iIntValue - 1; i2 >= 0; i2--) {
                Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(i2);
                if (!tokenLlLI1.iIi1() || tokenLlLI1.LlLI1() == Token.IL1Iii.f32810ILL) {
                    break;
                }
                if (tokenLlLI1.m15286lIiI() == 0 && i2 == iIntValue - 1) {
                    iIntValue = i2;
                }
                if (tokenLlLI1.m15272ILl() > 0) {
                    tokenLlLI1.m15277LIll(iL1Iii);
                }
            }
            this.f31554Ilil.set(i, Integer.valueOf(iIntValue));
        }
        Token tokenLlLI12 = this.f31552IL1Iii.LlLI1(iIntValue);
        if (tokenLlLI12.LlLI1() == Token.IL1Iii.f18866L11I) {
            return;
        }
        tokenLlLI12.m15277LIll(iL1Iii);
        if (iL1Iii.f32812IL1Iii == Token.WrapMode.FORCE) {
            tokenLlLI12.ILil();
        } else if (this.f31553ILil.f19397L1ll && tokenLlLI12.f32803I1I == 1002) {
            tokenLlLI12.m15274IL();
        }
    }

    public final void LlLI1(List list) {
        String strI11L = this.f31552IL1Iii.I11L();
        Iterator it = list.iterator();
        int offset = 0;
        while (it.hasNext()) {
            LlLI1 llLI1 = (LlLI1) it.next();
            int iM15302IiL = this.f31552IL1Iii.m15302IiL(offset, -1, true);
            Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(iM15302IiL);
            if (this.f31552IL1Iii.m15301IL(strI11L, offset, Math.min(tokenLlLI1.f32804IL1Iii, llLI1.getOffset())) > 0) {
                tokenLlLI1.ILil();
            }
            int i = iM15302IiL + 1;
            while (true) {
                if (i >= this.f31552IL1Iii.size()) {
                    break;
                }
                Token tokenLlLI12 = this.f31552IL1Iii.LlLI1(i);
                if (tokenLlLI12.f32804IL1Iii <= llLI1.getOffset()) {
                    if (this.f31552IL1Iii.Ilil(tokenLlLI1, tokenLlLI12) > 0) {
                        tokenLlLI12.ILil();
                    }
                    i++;
                    tokenLlLI1 = tokenLlLI12;
                } else if (this.f31552IL1Iii.m15301IL(strI11L, tokenLlLI1.f32806ILil, llLI1.getOffset()) > 0) {
                    tokenLlLI12.ILil();
                }
            }
            offset = (llLI1.getOffset() + llLI1.getLength()) - 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r13.equals("preserve_positions") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        if (r13.equals("separate_lines") != false) goto L27;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m13557LlLLL(int r11, int r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lll.IiILI.m13557LlLLL(int, int, java.lang.String):void");
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(C3839li11 c3839li11) {
        if (!this.f31553ILil.f33264LiI1III || (c3839li11.iI() instanceof LlLLL)) {
            return;
        }
        int iM15316il = this.f31552IL1Iii.m15316il(c3839li11.iI(), 76);
        this.f31554Ilil.add(Integer.valueOf(iM15316il));
        this.f17397IiL = this.f31552IL1Iii.LL1IL(c3839li11.iI(), -1);
        this.f17398L11I = this.f31552IL1Iii.LL1IL(c3839li11, -1);
        int i = this.f31553ILil.f33275LlLI1;
        int iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(c3839li11, -1);
        while (true) {
            iM15304Ll1++;
            if (iM15304Ll1 >= iM15316il) {
                llI(i, c3839li11);
                return;
            }
            Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(iM15304Ll1);
            if (tokenLlLI1.m15272ILl() > 0 || tokenLlLI1.m15286lIiI() > 0) {
                i |= 1;
            }
        }
    }

    public final void iIlLiL(AbstractC3824IiL abstractC3824IiL) {
        if (this.f31553ILil.f33330li1) {
            abstractC3824IiL.ILil(new I1I());
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m13558ill() {
        LIIlL lIIlL = new LIIlL(this.f31552IL1Iii, this.f31553ILil);
        boolean z = false;
        for (int i = 0; i < this.f31552IL1Iii.size(); i++) {
            Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(i);
            if (tokenLlLI1.m15272ILl() > 0 || tokenLlLI1.m15286lIiI() > 0) {
                z = false;
            }
            if (tokenLlLI1.m15289llL1ii()) {
                z = true;
            }
            List listM15279Ll1 = tokenLlLI1.m15279Ll1();
            if (tokenLlLI1.iIi1() && listM15279Ll1 != null && !listM15279Ll1.isEmpty() && !z) {
                int iM15317lL = this.f31552IL1Iii.m15317lL(i);
                if (tokenLlLI1.f32803I1I == 1001) {
                    lIIlL.m13573lIlii(tokenLlLI1, iM15317lL);
                } else {
                    lIIlL.iIi1(tokenLlLI1, iM15317lL, false, false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m13560lIII(p2841.IlILI ilILI, int i) {
        if (ilILI instanceof LlLLL) {
            return;
        }
        this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(ilILI, -1)));
        this.f17397IiL = this.f31552IL1Iii.ILL(ilILI, 26);
        this.f17398L11I = this.f31552IL1Iii.LL1IL(ilILI, -1);
        llI(i, ilILI.m17318lIlii());
        ilILI.ILil(new IL1Iii());
    }

    public final void llliI(List list, int i) {
        this.f17399iILLL1.add(Float.valueOf(1.1428572f));
        m13556L1l(list, 32, 23);
        m13567LLlI1(i);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m13562llL1ii(int i, boolean z, AbstractC3824IiL abstractC3824IiL) {
        int i2;
        if (this.f31554Ilil.isEmpty()) {
            return;
        }
        while (this.f31552IL1Iii.LlLI1(this.f17397IiL).iIi1() && (i2 = this.f17397IiL) > 0) {
            this.f17397IiL = i2 - 1;
        }
        Token.IL1Iii iL1IiiI11L = I11L(i, this.f17399iILLL1.isEmpty() ? 1.0f : ((Float) this.f17399iILLL1.get(0)).floatValue(), true, abstractC3824IiL);
        Token.IL1Iii iL1IiiLlLI1 = this.f31552IL1Iii.LlLI1(((Integer) this.f31554Ilil.get(0)).intValue()).LlLI1();
        if (iL1IiiLlLI1 != null) {
            Token.WrapMode wrapMode = iL1IiiLlLI1.f32812IL1Iii;
            Token.WrapMode wrapMode2 = Token.WrapMode.TOP_PRIORITY;
            if (wrapMode == wrapMode2) {
                this.f17398L11I = iL1IiiLlLI1.f32811I1I;
                iL1IiiI11L = new Token.IL1Iii(wrapMode2, iL1IiiI11L.f32813ILil, this.f17398L11I, iL1IiiI11L.f18868IL, iL1IiiI11L.f32814Ilil, iL1IiiI11L.f18871lLi1LL, true, iL1IiiI11L.f18869IiL);
            }
        }
        m13555LIll(0, iL1IiiI11L, true);
        int i3 = 1;
        while (i3 < this.f31554Ilil.size()) {
            float fFloatValue = this.f17399iILLL1.size() > i3 ? ((Float) this.f17399iILLL1.get(i3)).floatValue() : 1.0f;
            if (fFloatValue != iL1IiiI11L.f18871lLi1LL || i3 == 1) {
                iL1IiiI11L = I11L(i, fFloatValue, false, abstractC3824IiL);
            }
            m13555LIll(i3, iL1IiiI11L, z);
            i3++;
        }
        if (this.f17400lLi1LL.isEmpty()) {
            return;
        }
        Token.IL1Iii iL1IiiI11L2 = I11L(i & (-113), 1.0f, false, abstractC3824IiL);
        Iterator it = this.f17400lLi1LL.iterator();
        while (it.hasNext()) {
            Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(((Integer) it.next()).intValue());
            if (tokenLlLI1.LlLI1() == null) {
                tokenLlLI1.m15277LIll(iL1IiiI11L2);
            }
        }
    }

    @Override // p2841.AbstractC3828Ll1
    public void postVisit(AbstractC3824IiL abstractC3824IiL) {
        this.f17401il--;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean preVisit2(AbstractC3824IiL abstractC3824IiL) {
        this.f17401il++;
        boolean z = (abstractC3824IiL.m17317lIiI() & 1) != 0;
        if (z) {
            lLi1LL lli1ll = this.f31552IL1Iii;
            lli1ll.IL1Iii(lli1ll.Lil(abstractC3824IiL, -1), this.f31552IL1Iii.m15303L111(abstractC3824IiL, -1));
        }
        return !z;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m13563iILLl() {
        Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(0);
        int iM15272ILl = tokenLlLI1.m15272ILl();
        tokenLlLI1.m15274IL();
        tokenLlLI1.m15287lIII(iM15272ILl - 1);
        this.f31552IL1Iii.m15300IIi(0, new ILil());
        Token tokenLlLI12 = this.f31552IL1Iii.LlLI1(r0.size() - 1);
        tokenLlLI12.I1I();
        int iM13564lL = m13564lL(tokenLlLI12, null);
        if (iM13564lL > 0) {
            tokenLlLI12.m15282LlLLL(iM13564lL);
        } else {
            if ((this.f31551I1I & 136) == 0 || !this.f31553ILil.f33283i1iL1) {
                return;
            }
            tokenLlLI12.IL1Iii();
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m13566(int i, float f) {
        this.f17399iILLL1.add(Float.valueOf(f));
        llI(i, null);
    }

    public IiILI(lLi1LL lli1ll, p210IlL.lI11lLL li11lll, int i) {
        this.f31552IL1Iii = lli1ll;
        this.f31553ILil = li11lll;
        this.f31551I1I = i;
        this.f17396IL = new C3689IiIi(lli1ll, li11lll);
    }

    private void LL1IL(List list) {
        if (list.isEmpty()) {
            return;
        }
        m13556L1l(list, 32, 11);
        m13567LLlI1(this.f31553ILil.f19473l1IIi1);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m13554L111(List list) {
        if (list.size() > 1) {
            this.f17397IiL = this.f31552IL1Iii.m15304Ll1((AbstractC3824IiL) list.get(0), -1);
            m13556L1l(list, 32, -1);
            this.f31554Ilil.remove(0);
            m13567LLlI1(this.f31553ILil.f33340llliI);
        }
    }

    public void iIi1(AbstractC3824IiL abstractC3824IiL, List list) {
        m13563iILLl();
        LlLI1(list);
        new C3693Lii(this.f31552IL1Iii, this.f31553ILil).I1I();
        this.f17396IL.iIlLiL();
        m13558ill();
        iIlLiL(abstractC3824IiL);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m13559l1IIi1(int i, boolean z, AbstractC3824IiL abstractC3824IiL) {
        m13562llL1ii(i, z, abstractC3824IiL);
        this.f31554Ilil.clear();
        this.f17400lLi1LL.clear();
        this.f17399iILLL1.clear();
        this.f17398L11I = -1;
        this.f17397IiL = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m13561lIlii(p2841.C1 r10, boolean r11, int r12) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lll.IiILI.m13561lIlii(丨丨丨1.丨1, boolean, int):void");
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m13565l(I i) {
        int iILil;
        if (IL.I1I(i.m17318lIlii())) {
            return;
        }
        IL il2 = null;
        I iIL1Iii = i;
        while (IL.I1I(iIL1Iii)) {
            il2 = new IL(iIL1Iii);
            int iILil2 = il2.ILil(this.f31552IL1Iii);
            for (int i2 = iILil2 - 1; i2 > this.f31552IL1Iii.m15304Ll1(i, -1); i2--) {
                Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(i2);
                if (tokenLlLI1.f32803I1I == 1) {
                    this.f31554Ilil.add(Integer.valueOf(i2));
                    this.f17400lLi1LL.add(Integer.valueOf(iILil2));
                }
                if (tokenLlLI1.iIi1() || tokenLlLI1.f32803I1I == 34) {
                }
            }
            iIL1Iii = il2.IL1Iii();
        }
        Collections.reverse(this.f31554Ilil);
        lLi1LL lli1ll = this.f31552IL1Iii;
        if (iIL1Iii == null) {
            iIL1Iii = il2.f31558IL1Iii;
        }
        this.f17397IiL = lli1ll.LL1IL(iIL1Iii, -1);
        if ((i.m17318lIlii() instanceof C3830iLiLI) && i.Lil() == C3830iLiLI.f20697ILl) {
            iILil = this.f31552IL1Iii.LL1IL(i.m17318lIlii(), -1);
        } else {
            iILil = new IL(i).ILil(this.f31552IL1Iii);
        }
        this.f17398L11I = iILil;
        m13567LLlI1(0);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m135681(List list, int i) {
        if (list.isEmpty()) {
            return;
        }
        int iILL = this.f31552IL1Iii.ILL((AbstractC3824IiL) list.get(0), i);
        this.f17397IiL = this.f31552IL1Iii.ILL((AbstractC3824IiL) list.get(0), 22);
        this.f31554Ilil.add(Integer.valueOf(iILL));
        m13556L1l(list, 32, -1);
        m13566(this.f31553ILil.f33194I11L, 0.875f);
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(p2841.IliI iliI) {
        m13557LlLLL(this.f31552IL1Iii.m15316il(iliI.m17417LlLiLL(), 23), this.f31552IL1Iii.LL1IL(iliI, 26), this.f31553ILil.f33317l1Lll);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3851I c3851i) {
        LllL lllLM178121 = c3851i.m178121();
        if (lllLM178121 != null) {
            this.f17397IiL = this.f31552IL1Iii.LL1IL(c3851i.m17718lIIiIlL(), -1);
            this.f17398L11I = this.f31552IL1Iii.LL1IL(lllLM178121, -1);
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.ILL(lllLM178121, 88)));
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(lllLM178121, -1)));
            m13566(this.f31553ILil.f33253LL1IL, 0.875f);
        }
        List listM17814IillIi = c3851i.m17814IillIi();
        if (!listM17814IillIi.isEmpty()) {
            int i = c3851i.m178131iIl() ? 88 : 125;
            this.f17397IiL = this.f31552IL1Iii.LL1IL(c3851i.m17718lIIiIlL(), -1);
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.ILL((AbstractC3824IiL) listM17814IillIi.get(0), i)));
            m13556L1l(listM17814IillIi, 32, -1);
            m13566(this.f31553ILil.f19565LLlI1, 0.875f);
        }
        m13556L1l(c3851i.iIlL1(), 32, 11);
        m13567LLlI1(this.f31553ILil.f19421L1l);
        this.f17396IL.m13587LlLLL(c3851i.ill1LI1l());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llL1ii lll1ii) {
        this.f17396IL.m13587LlLLL(lll1ii.ill1LI1l());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iIi1 iii1) {
        this.f17396IL.m13587LlLLL(iii1.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI1L1Ll ii1l1ll) {
        int iM15304Ll1;
        int i;
        int iM15316il = this.f31552IL1Iii.m15316il(ii1l1ll.m17449iIl1il(), 23);
        m13557LlLLL(iM15316il, ii1l1ll.m17455lIIiIlL() == null ? this.f31552IL1Iii.LL1IL(ii1l1ll, 26) : this.f31552IL1Iii.ILL(ii1l1ll.m17455lIIiIlL(), 26), this.f31553ILil.f19416LlLiLL);
        List listILI1Ll = ii1l1ll.ILI1Ll();
        AbstractC3824IiL abstractC3824IiLLiL1 = ii1l1ll.LiL1();
        if (!listILI1Ll.isEmpty() || abstractC3824IiLLiL1 != null) {
            if (abstractC3824IiLLiL1 != null) {
                this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(abstractC3824IiLLiL1, -1)));
            }
            int i2 = ii1l1ll.m17454iILiiLl() ? this.f31553ILil.f195711 : this.f31553ILil.f19424LlLLL;
            lLi1LL lli1ll = this.f31552IL1Iii;
            if (!listILI1Ll.isEmpty()) {
                abstractC3824IiLLiL1 = (AbstractC3824IiL) listILI1Ll.get(listILI1Ll.size() - 1);
            }
            this.f17398L11I = lli1ll.LL1IL(abstractC3824IiLLiL1, -1);
            llliI(listILI1Ll, i2);
        }
        List listLLIL1 = ii1l1ll.lLIL1();
        if (!listLLIL1.isEmpty()) {
            if (ii1l1ll.m17454iILiiLl()) {
                i = this.f31553ILil.f19557;
            } else {
                i = this.f31553ILil.f33338llI;
            }
            if ((i & 2) == 0) {
                this.f17397IiL = iM15316il;
            }
            m13556L1l(listLLIL1, 32, 26);
            this.f31554Ilil.set(0, Integer.valueOf(this.f31552IL1Iii.ILL((AbstractC3824IiL) listLLIL1.get(0), 122)));
            m13566(i, 0.5f);
        }
        if (!ii1l1ll.m17454iILiiLl()) {
            lLi1LL lli1ll2 = this.f31552IL1Iii;
            this.f17397IiL = lli1ll2.m15314lLi1LL(lli1ll2.m15304Ll1(ii1l1ll.m17449iIl1il(), -1));
            while (this.f31552IL1Iii.LlLI1(this.f17397IiL).iIi1()) {
                this.f17397IiL++;
            }
            List listM17451iLiLI = ii1l1ll.m17451iLiLI();
            if (!listM17451iLiLI.isEmpty()) {
                this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1((AbstractC3824IiL) listM17451iLiLI.get(0), -1)));
            }
            if (ii1l1ll.LL() != null && (iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(ii1l1ll.LL(), -1)) != this.f17397IiL) {
                this.f31554Ilil.add(Integer.valueOf(iM15304Ll1));
            }
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(ii1l1ll.m17449iIl1il(), -1)));
            this.f17398L11I = this.f31552IL1Iii.LL1IL(ii1l1ll.m17449iIl1il(), -1);
            m13567LLlI1(this.f31553ILil.f19547lL);
        }
        m13556L1l(ii1l1ll.m17451iLiLI(), 32, 11);
        m13567LLlI1(this.f31553ILil.f19421L1l);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(iI iIVar) {
        int iM15316il;
        int iM15304Ll1;
        List listM17445iI1LI = iIVar.m17445iI1LI();
        if (listM17445iI1LI.isEmpty()) {
            iM15316il = -1;
        } else {
            Iterator it = listM17445iI1LI.iterator();
            while (it.hasNext()) {
                this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1((LIl) it.next(), -1)));
            }
            if ((this.f31553ILil.f33288iIi1 & 2) > 0) {
                iM15304Ll1 = this.f31552IL1Iii.ILL((AbstractC3824IiL) listM17445iI1LI.get(0), 49);
            } else {
                iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(iIVar, 72);
            }
            this.f17397IiL = iM15304Ll1;
            iM15316il = this.f31552IL1Iii.LL1IL((AbstractC3824IiL) listM17445iI1LI.get(listM17445iI1LI.size() - 1), -1);
            this.f17398L11I = iM15316il;
            llI(this.f31553ILil.f33288iIi1, iIVar);
        }
        if (!this.f31553ILil.f19397L1ll) {
            if (iM15316il <= 0) {
                iM15316il = this.f31552IL1Iii.m15316il(iIVar.m17718lIIiIlL(), 49);
            }
            int i = -1;
            while (true) {
                iM15316il++;
                if (iM15316il >= this.f31552IL1Iii.size()) {
                    break;
                }
                Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(iM15316il);
                if (!tokenLlLI1.iIi1()) {
                    int i2 = tokenLlLI1.f32803I1I;
                    if (i2 == 32) {
                        i = iM15316il;
                    } else if (i2 == 25 && i >= 0) {
                        lLi1LL lli1ll = this.f31552IL1Iii;
                        if (lli1ll.Ilil(lli1ll.LlLI1(i), tokenLlLI1) == 1) {
                            tokenLlLI1.m15277LIll(new Token.IL1Iii(Token.WrapMode.WHERE_NECESSARY, i, 0));
                        }
                    }
                }
            }
        }
        List listM17446iILiiLl = iIVar.m17446iILiiLl();
        if (!listM17446iILiiLl.isEmpty()) {
            this.f17397IiL = this.f31552IL1Iii.LL1IL(iIVar.m17718lIIiIlL(), -1);
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.ILL((AbstractC3824IiL) listM17446iILiiLl.get(0), 125)));
            m13556L1l(listM17446iILiiLl, 32, -1);
            m13566(this.f31553ILil.f19396L111, 0.875f);
        }
        this.f17396IL.m13587LlLLL(iIVar.ill1LI1l());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LIl lIl) {
        int iM15316il = this.f31552IL1Iii.m15316il(lIl.m17388i11LL(), -1);
        while (this.f31552IL1Iii.LlLI1(iM15316il).iIi1()) {
            iM15316il++;
        }
        if (this.f31552IL1Iii.LlLI1(iM15316il).f32803I1I == 23) {
            m13557LlLLL(iM15316il, lIl.m17387lIIiIlL() == null ? this.f31552IL1Iii.LL1IL(lIl, 26) : this.f31552IL1Iii.ILL(lIl.m17387lIIiIlL(), 26), this.f31553ILil.f19446iiIIi11);
        }
        llliI(lIl.ill1LI1l(), this.f31553ILil.f33196I1I);
        iIi1 iii1M17387lIIiIlL = lIl.m17387lIIiIlL();
        if (iii1M17387lIIiIlL == null) {
            return true;
        }
        I11li1(iii1M17387lIIiIlL, this.f31552IL1Iii.m15304Ll1(lIl.m17388i11LL(), -1));
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LlLLL llLLL) {
        this.f17396IL.m13588lIII(llLLL);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [丨丨丨1.I丨iL] */
    /* JADX WARN: Type inference failed for: r2v8, types: [丨丨丨1.iLiLI丨] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3830iLiLI c3830iLiLI) {
        int iLL1IL;
        m13557LlLLL(this.f31552IL1Iii.m15316il(c3830iLiLI.m17623iiIIi11(), 23), this.f31552IL1Iii.LL1IL(c3830iLiLI, 26), this.f31553ILil.f19381I);
        llliI(c3830iLiLI.m17622LlLiLL(), this.f31553ILil.f33234Ilil);
        LL1IL(c3830iLiLI.L1iI1());
        if (!(c3830iLiLI.m17318lIlii() instanceof C3830iLiLI) || c3830iLiLI.Lil() != C3830iLiLI.f20697ILl) {
            I iM17621I = c3830iLiLI;
            ?? r2 = iM17621I;
            while (iM17621I instanceof C3830iLiLI) {
                r2 = (C3830iLiLI) iM17621I;
                iM17621I = r2.m17621I();
                if (iM17621I != null) {
                    this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.ILL(r2.m17623iiIIi11(), 1)));
                    this.f17400lLi1LL.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(r2.m17623iiIIi11(), 22)));
                }
            }
            Collections.reverse(this.f31554Ilil);
            if (iM17621I != null) {
                iLL1IL = this.f31552IL1Iii.LL1IL(iM17621I, -1);
            } else {
                iLL1IL = this.f31552IL1Iii.LL1IL(r2, -1);
            }
            this.f17397IiL = iLL1IL;
            this.f17398L11I = this.f31552IL1Iii.LL1IL(c3830iLiLI, -1);
            m13567LLlI1(this.f31553ILil.f19478lIII);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(p2841.illl illlVar) {
        m13557LlLLL(this.f31552IL1Iii.m15316il(illlVar.m17652I(), 23), this.f31552IL1Iii.LL1IL(illlVar, 26), this.f31553ILil.f19381I);
        llliI(illlVar.m17653LlLiLL(), this.f31553ILil.f33234Ilil);
        LL1IL(illlVar.L1iI1());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IIi iIi) {
        int i;
        m13557LlLLL(this.f31552IL1Iii.m15316il(iIi.I1(), 23), iIi.m17288I() == null ? this.f31552IL1Iii.LL1IL(iIi, 26) : this.f31552IL1Iii.ILL(iIi.m17288I(), 26), this.f31553ILil.f19381I);
        iIi1 iii1M17288I = iIi.m17288I();
        if (iii1M17288I != null) {
            I11li1(iii1M17288I, this.f31552IL1Iii.m15304Ll1(iIi, 36));
        }
        if (iIi.m17291iiIIi11() != null) {
            i = this.f31553ILil.f19495lLi1LL;
        } else {
            i = this.f31553ILil.f33216IL1Iii;
        }
        llliI(iIi.m17289LlLiLL(), i);
        LL1IL(iIi.m17294i11LL());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3827LlIl c3827LlIl) {
        m13557LlLLL(c3827LlIl.iI().isEmpty() ? this.f31552IL1Iii.LL1IL(c3827LlIl, 23) : this.f31552IL1Iii.ILL((AbstractC3824IiL) c3827LlIl.iI().get(0), 23), this.f31552IL1Iii.LL1IL(c3827LlIl, 26), this.f31553ILil.f19381I);
        llliI(c3827LlIl.iI(), this.f31553ILil.f19387IL);
        LL1IL(c3827LlIl.m17422I());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3836l1L c3836l1L) {
        m13557LlLLL(c3836l1L.iI().isEmpty() ? this.f31552IL1Iii.LL1IL(c3836l1L, 23) : this.f31552IL1Iii.ILL((AbstractC3824IiL) c3836l1L.iI().get(0), 23), this.f31552IL1Iii.LL1IL(c3836l1L, 26), this.f31553ILil.f19381I);
        llliI(c3836l1L.iI(), this.f31553ILil.f19387IL);
        LL1IL(c3836l1L.m17697iILilI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i11i i11iVar) {
        m13565l(i11iVar);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3842L c3842l) {
        m13565l(c3842l);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IiL iiL) {
        m13565l(iiL);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(p2841.LIlIlIL lIlIlIL) {
        m13565l(lIlIlIL);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C1 c1) {
        int i;
        if (((Integer) f31550ILL.get(c1.m17747iiIIi11())) == null) {
            return true;
        }
        AbstractC3824IiL abstractC3824IiLM17318lIlii = c1.m17318lIlii();
        if ((abstractC3824IiLM17318lIlii instanceof C1) && m13553IIi(c1, (C1) abstractC3824IiLM17318lIlii)) {
            return true;
        }
        int iApplyAsInt = ii1.IL1Iii(f17394Ll1.get(c1.m17747iiIIi11())).applyAsInt(this.f31553ILil);
        boolean zTest = p210IlL.Ll1.IL1Iii(f17395lIiI.get(c1.m17747iiIIi11())).test(this.f31553ILil);
        if (this.f31552IL1Iii.m15311lIII(c1)) {
            p210IlL.lI11lLL li11lll = this.f31553ILil;
            int i2 = li11lll.f19541il;
            zTest = li11lll.f19522LI;
            iApplyAsInt = i2;
        }
        m13561lIlii(c1, zTest, 0);
        this.f17397IiL = ((Integer) this.f31554Ilil.remove(0)).intValue();
        this.f17398L11I = this.f31552IL1Iii.LL1IL(c1, -1);
        if ((iApplyAsInt & 2) != 0 && (i = this.f17397IiL) > 0) {
            this.f17397IiL = i - 1;
        }
        int i3 = this.f17397IiL;
        while (true) {
            if (i3 < 0) {
                break;
            }
            if (!this.f31552IL1Iii.LlLI1(i3).iIi1()) {
                this.f17397IiL = i3;
                break;
            }
            i3--;
        }
        m13559l1IIi1(iApplyAsInt, !zTest, c1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L11 l112) {
        boolean z = false;
        boolean z2 = (this.f31553ILil.f19479lIlii & 112) != 0;
        boolean z3 = (l112.m17318lIlii() instanceof L11) && l112 == ((L11) l112.m17318lIlii()).m17340LlLiLL();
        if ((l112.m17340LlLiLL() instanceof L11) && !z3) {
            z = true;
        }
        boolean z4 = this.f31553ILil.f195041LiLi;
        List list = z4 ? this.f31554Ilil : this.f17400lLi1LL;
        List list2 = z4 ? this.f17400lLi1LL : this.f31554Ilil;
        if (!z2 || (!z && !z3)) {
            list.add(Integer.valueOf(this.f31552IL1Iii.m15316il(l112.m17339I(), 29)));
            list.add(Integer.valueOf(this.f31552IL1Iii.m15316il(l112.m17341iiIIi11(), 63)));
            list2.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(l112.m17341iiIIi11(), -1)));
            list2.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(l112.m17340LlLiLL(), -1)));
            this.f17397IiL = this.f31552IL1Iii.LL1IL(l112.m17339I(), -1);
            this.f17398L11I = this.f31552IL1Iii.LL1IL(l112, -1);
            m13567LLlI1(this.f31553ILil.f19491llL1ii);
        } else if (z) {
            ArrayList<L11> arrayList = new ArrayList();
            arrayList.add(l112);
            L11 l113 = l112;
            while (l113.m17340LlLiLL() instanceof L11) {
                l113 = (L11) l113.m17340LlLiLL();
                arrayList.add(l113);
            }
            for (L11 l114 : arrayList) {
                list.add(Integer.valueOf(this.f31552IL1Iii.m15316il(l114.m17341iiIIi11(), 63)));
                list2.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(l114.m17340LlLiLL(), -1)));
            }
            this.f17397IiL = this.f31552IL1Iii.m15304Ll1(l112.m17339I(), -1);
            this.f17398L11I = this.f31552IL1Iii.LL1IL(l112, -1);
            m13567LLlI1(this.f31553ILil.f19479lIlii);
            this.f17401il++;
            for (L11 l115 : arrayList) {
                list.add(Integer.valueOf(this.f31552IL1Iii.m15316il(l115.m17339I(), 29)));
                list2.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(l115.m17341iiIIi11(), -1)));
                this.f17397IiL = this.f31552IL1Iii.m15304Ll1(l115.m17339I(), -1);
                this.f17398L11I = this.f31552IL1Iii.LL1IL(l115.m17341iiIIi11(), -1);
                m13567LLlI1(this.f31553ILil.f19491llL1ii);
            }
            this.f17401il--;
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3847lL c3847lL) {
        List listM17786LlLiLL = c3847lL.m17786LlLiLL();
        if (!listM17786LlLiLL.isEmpty()) {
            m13556L1l(listM17786LlLiLL, 32, 49);
            llI(this.f31553ILil.f33292iIlLiL, c3847lL);
        }
        int iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(c3847lL, 49);
        Token tokenLlLI1 = this.f31552IL1Iii.LlLI1(iM15304Ll1);
        if (tokenLlLI1.iIlLiL() && tokenLlLI1.LlLI1() == null && iM15304Ll1 > 0) {
            tokenLlLI1.m15277LIll(new Token.IL1Iii(Token.WrapMode.DISABLED, iM15304Ll1 - 1, 0));
        }
        p210IlL.lI11lLL li11lll = this.f31553ILil;
        if (!li11lll.f19397L1ll && !li11lll.f33315l1L) {
            int iLL1IL = this.f31552IL1Iii.LL1IL(c3847lL, 33);
            Token tokenLlLI12 = this.f31552IL1Iii.LlLI1(iLL1IL);
            lLi1LL lli1ll = this.f31552IL1Iii;
            if (lli1ll.Ilil(lli1ll.LlLI1(iLL1IL - 1), tokenLlLI12) == 1) {
                tokenLlLI12.m15277LIll(new Token.IL1Iii(Token.WrapMode.WHERE_NECESSARY, iM15304Ll1, iLL1IL, 0, this.f17401il, 1.0f, true, false));
            }
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3848l c3848l) {
        int iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(c3848l.m17795iiIIi11(), -1);
        if (this.f31552IL1Iii.LlLI1(iM15304Ll1).m15272ILl() > 0) {
            return true;
        }
        int iILL = this.f31552IL1Iii.ILL(c3848l.m17795iiIIi11(), -1);
        while (this.f31552IL1Iii.LlLI1(iILL).iIi1()) {
            iILL--;
        }
        this.f31554Ilil.add(Integer.valueOf(this.f31553ILil.f19493lIli1lL ? iILL : iM15304Ll1));
        List list = this.f17400lLi1LL;
        if (!this.f31553ILil.f19493lIli1lL) {
            iM15304Ll1 = iILL;
        }
        list.add(Integer.valueOf(iM15304Ll1));
        this.f17397IiL = iILL - 1;
        this.f17398L11I = this.f31552IL1Iii.LL1IL(c3848l.m17795iiIIi11(), -1);
        m13567LLlI1(this.f31553ILil.f19434iILLL1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lIiILl1 liiill1) {
        if (liiill1.m17336iiIIi11() == null) {
            return true;
        }
        int iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(liiill1.m17336iiIIi11(), -1);
        if (this.f31552IL1Iii.LlLI1(iM15304Ll1).m15272ILl() > 0) {
            return true;
        }
        int iILL = this.f31552IL1Iii.ILL(liiill1.m17336iiIIi11(), 73);
        this.f31554Ilil.add(Integer.valueOf(this.f31553ILil.f19493lIli1lL ? iILL : iM15304Ll1));
        List list = this.f17400lLi1LL;
        if (!this.f31553ILil.f19493lIli1lL) {
            iM15304Ll1 = iILL;
        }
        list.add(Integer.valueOf(iM15304Ll1));
        this.f17397IiL = iILL - 1;
        this.f17398L11I = this.f31552IL1Iii.LL1IL(liiill1.m17336iiIIi11(), -1);
        m13567LLlI1(this.f31553ILil.f19434iILLL1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(i1I1I1l i1i1i1l) {
        m13557LlLLL(this.f31552IL1Iii.m15304Ll1(i1i1i1l, 23), this.f31552IL1Iii.m15316il(i1i1i1l.m17668LlLiLL(), 26), this.f31553ILil.f19435iILilI);
        p2841.IlILI ilILIII = i1i1i1l.iI();
        p210IlL.lI11lLL li11lll = this.f31553ILil;
        if (li11lll.f19448iilIl || (li11lll.f19539iLL && ilILIII == null)) {
            m13560lIII(i1i1i1l.m17667I(), this.f31553ILil.f33269Lil);
        }
        p210IlL.lI11lLL li11lll2 = this.f31553ILil;
        if (!li11lll2.f19367IILLi || ilILIII == null) {
            return true;
        }
        m13560lIII(ilILIII, li11lll2.f33269Lil);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3838lL c3838lL) {
        int iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(c3838lL, 23);
        int iILL = this.f31552IL1Iii.ILL(c3838lL.iI(), 26);
        m13557LlLLL(iM15304Ll1, iILL, this.f31553ILil.f33192I1);
        List listM17724I = c3838lL.m17724I();
        if (!listM17724I.isEmpty()) {
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1((AbstractC3824IiL) listM17724I.get(0), -1)));
        }
        if (c3838lL.m17725LlLiLL() != null) {
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(c3838lL.m17725LlLiLL(), -1)));
        }
        List listM17727i11i = c3838lL.m17727i11i();
        if (!listM17727i11i.isEmpty()) {
            this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1((AbstractC3824IiL) listM17727i11i.get(0), -1)));
        }
        if (!this.f31554Ilil.isEmpty()) {
            this.f17397IiL = iM15304Ll1;
            this.f17398L11I = iILL;
            m13567LLlI1(this.f31553ILil.f33195I11li1);
        }
        if (!this.f31553ILil.f19420L1ILII) {
            return true;
        }
        m13560lIII(c3838lL.iI(), this.f31553ILil.f33275LlLI1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(ili11 ili11Var) {
        m13557LlLLL(this.f31552IL1Iii.m15304Ll1(ili11Var, 23), this.f31552IL1Iii.ILL(ili11Var.iI(), 26), this.f31553ILil.f33192I1);
        if (!this.f31553ILil.f19420L1ILII) {
            return true;
        }
        m13560lIII(ili11Var.iI(), this.f31553ILil.f33275LlLI1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LI1l lI1l) {
        m13557LlLLL(this.f31552IL1Iii.m15304Ll1(lI1l, 23), this.f31552IL1Iii.m15316il(lI1l.m17362LlLiLL(), 26), this.f31553ILil.f19435iILilI);
        if (!this.f31553ILil.f19423Li) {
            return true;
        }
        m13560lIII(lI1l.iI(), this.f31553ILil.f33275LlLI1);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(l1ILIl l1ilil) {
        if (!l1ilil.m17693iILilI().isEmpty()) {
            m13557LlLLL(this.f31552IL1Iii.m15304Ll1(l1ilil, 23), this.f31552IL1Iii.ILL(l1ilil.m17692LlLiLL(), 26), this.f31553ILil.f33237L1iI1);
        }
        m13556L1l(l1ilil.m17693iILilI(), 25, 23);
        m13567LLlI1(this.f31553ILil.f19537iILLl);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IiLi iiLi) {
        List<LllL> listLL = iiLi.lL();
        if (listLL.isEmpty()) {
            return true;
        }
        if (this.f31553ILil.f19455ilL) {
            for (LllL lllL : listLL) {
                if (this.f31554Ilil.isEmpty()) {
                    this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(lllL, -1)));
                } else {
                    this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.ILL(lllL, 27)));
                    this.f17400lLi1LL.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1(lllL, -1)));
                }
            }
            this.f17397IiL = this.f31552IL1Iii.ILL(iiLi, -1);
            while (this.f31552IL1Iii.LlLI1(this.f17397IiL).iIi1()) {
                this.f17397IiL--;
            }
            this.f17398L11I = this.f31552IL1Iii.LL1IL((AbstractC3824IiL) listLL.get(listLL.size() - 1), -1);
            m13567LLlI1(this.f31553ILil.f19385IIi);
        } else {
            m13556L1l(listLL, 27, 23);
            m13567LLlI1(this.f31553ILil.f19385IIi);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(p2841.LIlLi lIlLi) {
        int iM15304Ll1 = this.f31552IL1Iii.m15304Ll1(lIlLi, -1);
        if (this.f31552IL1Iii.LlLI1(iM15304Ll1).f32803I1I == 23) {
            m13557LlLLL(iM15304Ll1, this.f31552IL1Iii.ILL(lIlLi.m17383LlLiLL(), 26), this.f31553ILil.f33199I1IILIIL);
        }
        if (lIlLi.m17383LlLiLL() instanceof LlLLL) {
            I11li1(lIlLi.m17383LlLiLL(), this.f31552IL1Iii.m15304Ll1(lIlLi, -1));
            List listM17437LlLiLL = ((LlLLL) lIlLi.m17383LlLiLL()).m17437LlLiLL();
            if (!listM17437LlLiLL.isEmpty()) {
                int iILL = this.f31552IL1Iii.ILL((AbstractC3824IiL) listM17437LlLiLL.get(0), 49);
                int iM15316il = this.f31552IL1Iii.m15316il((AbstractC3824IiL) listM17437LlLiLL.get(listM17437LlLiLL.size() - 1), 33);
                if (listM17437LlLiLL.stream().allMatch(new Predicate() { // from class: lll.l11
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return IiILI.m13544ILl(this.f31577IL1Iii, (p2841.IlILI) obj);
                    }
                })) {
                    Iterator it = listM17437LlLiLL.iterator();
                    while (it.hasNext()) {
                        this.f31554Ilil.add(Integer.valueOf(this.f31552IL1Iii.m15304Ll1((p2841.IlILI) it.next(), -1)));
                    }
                    this.f17397IiL = iILL;
                    this.f17398L11I = iM15316il;
                    llI(48, lIlLi);
                    this.f31552IL1Iii.LlLI1(iM15316il).m15277LIll(new Token.IL1Iii(Token.WrapMode.TOP_PRIORITY, iILL, iM15316il, 0, this.f17401il, 1.0f, false, false));
                }
            }
        }
        if (lIlLi.m17382I()) {
            List listM17384iiIIi11 = lIlLi.m17384iiIIi11();
            this.f17401il++;
            llliI(listM17384iiIIi11, this.f31553ILil.f19424LlLLL);
            this.f17401il--;
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(L1iI1 l1iI1) {
        m13554L111(l1iI1.ill1LI1l());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(il1L il1l) {
        m13554L111(il1l.iI());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3854l1L c3854l1L) {
        m13556L1l(c3854l1L.I1IILIIL(), 32, 11);
        m13567LLlI1(this.f31553ILil.f19553l);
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
    public boolean visit(p2841.I1i1LL1 i1i1LL1) {
        LL1IL(i1i1LL1.l1Lll());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lliiI1 lliii1) {
        LL1IL(lliii1.L1iI1());
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(LlLiLL llLiLL) {
        m135681(llLiLL.m17791i11i(), 126);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(p2841.lIlIl lilil) {
        m135681(lilil.m17791i11i(), 126);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IliLL1i iliLL1i) {
        m135681(iliLL1i.m17286LlLiLL(), 127);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(llI lli2) {
        m13557LlLLL(this.f31552IL1Iii.m15304Ll1(lli2, 23), this.f31552IL1Iii.ILL(lli2.iI(), 26), this.f31553ILil.f33326lL);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(p2841.IiILI iiILI) {
        m13557LlLLL(this.f31552IL1Iii.m15304Ll1(iiILI, 23), this.f31552IL1Iii.m15316il(iiILI.iI(), 26), this.f31553ILil.f19533i11i);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(p2841.LI1 li12) {
        m13557LlLLL(this.f31552IL1Iii.m15304Ll1(li12, 23), this.f31552IL1Iii.m15316il(li12.m17359LlLiLL(), 26), this.f31553ILil.f19533i11i);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3839li11 c3839li11) {
        m13557LlLLL(this.f31552IL1Iii.ILL(c3839li11.m17741LlLiLL(), 23), this.f31552IL1Iii.m15316il(c3839li11.m17741LlLiLL(), 26), this.f31553ILil.f19435iILilI);
        return true;
    }
}
