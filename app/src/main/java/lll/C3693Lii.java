package lll;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import lll.C3693Lii;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import p210IlL.ii1;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: renamed from: lll.丨丨Li丨i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C3693Lii {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final int[] f17422iILLL1 = new int[0];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f31589I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final p210IlL.lI11lLL f31592Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL f17423IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final HashMap f31590IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayDeque f31591ILil = new ArrayDeque();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final I1I f17424lLi1LL = new I1I();

    /* JADX INFO: renamed from: lll.丨丨Li丨i$I1I */
    public static class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f31593IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f31594ILil;

        public I1I(int i, int i2) {
            this.f31593IL1Iii = i;
            this.f31594ILil = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            I1I i1i = (I1I) obj;
            return this.f31594ILil == i1i.f31594ILil && this.f31593IL1Iii == i1i.f31593IL1Iii;
        }

        public int hashCode() {
            return ((this.f31594ILil + 31) * 31) + this.f31593IL1Iii;
        }

        public I1I() {
        }
    }

    /* JADX INFO: renamed from: lll.丨丨Li丨i$IL1Iii */
    public class IL1Iii extends ii1 {

        /* JADX INFO: renamed from: I11L, reason: collision with root package name */
        public boolean f31595I11L;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public final org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL f31597ILL;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public int f17425ILl;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public int f31598Lil;

        /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
        public int f31599LlLI1;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final LIIlL f17426Ll1;

        /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
        public boolean f31600iIi1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public int f17427lIiI;

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public int f17428lIlii;

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f17429llL1ii;

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public int f17430lL;

        /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
        public final List f31601iIlLiL = new ArrayList();

        /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
        public final List f31596I11li1 = new ArrayList();

        public IL1Iii(org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL lli1ll, p210IlL.lI11lLL li11lll) {
            this.f31597ILL = C3693Lii.this.f17423IL;
            this.f17426Ll1 = new LIIlL(lli1ll, li11lll);
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static /* synthetic */ void m13601Ll1(IL1Iii iL1Iii, Token token) {
            int i = iL1Iii.f17428lIlii;
            int i2 = iL1Iii.f33183IL1Iii;
            iL1Iii.f17428lIlii = Math.max(i, i2 + iL1Iii.f31597ILL.iIlLiL(token, i2));
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final boolean m13602ILl(int i, Token.IL1Iii iL1Iii) {
            if (this.f31598Lil >= 0) {
                return false;
            }
            for (int i2 = i - 1; i2 > iL1Iii.f32813ILil; i2--) {
                Token tokenLlLI1 = this.f31597ILL.LlLI1(i2);
                if (tokenLlLI1.m152971() && tokenLlLI1.LlLI1().f32813ILil == iL1Iii.f32813ILil && (tokenLlLI1.m15272ILl() > 0 || this.f31597ILL.LlLI1(i2 - 1).m15286lIiI() > 0)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public int m13603lIiI(int i, int i2) {
            this.f33183IL1Iii = this.f31597ILL.llI(i2, this.f31597ILL.LlLI1(i).m152971());
            this.f17427lIiI = i2;
            this.f17425ILl = -1;
            this.f31598Lil = -1;
            this.f31599LlLI1 = Integer.MAX_VALUE;
            this.f17429llL1ii = 0;
            this.f17428lIlii = 0;
            this.f31600iIi1 = false;
            this.f31601iIlLiL.clear();
            this.f31596I11li1.clear();
            this.f17430lL = -1;
            this.f31595I11L = false;
            return this.f31597ILL.m15300IIi(i, this) + (this.f31600iIi1 ? 1 : 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:73:0x018d  */
        @Override // p210IlL.ii1
        /* JADX INFO: renamed from: 丨il */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo13569il(org.greenrobot.eclipse.jdt.internal.formatter.Token r8, int r9) {
            /*
                Method dump skipped, instruction units count: 401
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: lll.C3693Lii.IL1Iii.mo13569il(org.greenrobot.eclipse.jdt.internal.formatter.Token, int):boolean");
        }
    }

    /* JADX INFO: renamed from: lll.丨丨Li丨i$ILil */
    public class ILil extends ii1 {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public final ArrayList f31603ILL = new ArrayList();

        public ILil() {
        }

        @Override // p210IlL.ii1
        /* JADX INFO: renamed from: 丨il */
        public boolean mo13569il(Token token, int i) {
            int i2;
            if (token.m15289llL1ii()) {
                this.f31603ILL.add(token.Lil());
            }
            if (ILil() > 0 || m15665IL() == null) {
                if (token.f32803I1I != 1001) {
                    if (this.f31603ILL.isEmpty()) {
                        return true;
                    }
                    int i3 = token.f32806ILil;
                    Token token2 = new Token(i3 + 1, i3 + 1, 1001);
                    token2.IL1Iii();
                    token2.m15275L11();
                    token2.LL1IL(C3693Lii.this.f17423IL.I11li1(i));
                    token2.m15295(new ArrayList());
                    C3693Lii.this.f17423IL.m153211(i + 1, token2);
                    m15667L11I();
                    return true;
                }
                List listM15279Ll1 = token.m15279Ll1();
                if (listM15279Ll1 == null) {
                    if (this.f31603ILL.isEmpty()) {
                        return true;
                    }
                    listM15279Ll1 = new ArrayList();
                    listM15279Ll1.add(token);
                    token.m15295(listM15279Ll1);
                }
                int i4 = 0;
                boolean z = false;
                while (i4 < listM15279Ll1.size()) {
                    Token token3 = (Token) listM15279Ll1.get(i4);
                    if (token3.m15289llL1ii()) {
                        if (!this.f31603ILL.remove(token3)) {
                            if (i4 == 0) {
                                z = true;
                            }
                            i2 = i4 - 1;
                            listM15279Ll1.remove(i4);
                            i4 = i2;
                        }
                        z = false;
                    } else if (z) {
                        int i5 = token3.f32804IL1Iii;
                        while (i5 <= token3.f32806ILil && AbstractC3814LLlI1.m169431(C3693Lii.this.f17423IL.I1I(i5))) {
                            i5++;
                        }
                        if (i5 > token3.f32806ILil) {
                            i2 = i4 - 1;
                            listM15279Ll1.remove(i4);
                            i4 = i2;
                        } else {
                            if (i5 > token3.f32804IL1Iii) {
                                Token token4 = new Token(i5, token3.f32806ILil, 1001);
                                listM15279Ll1.set(i4, token4);
                                token3 = token4;
                            }
                            if (!C3693Lii.this.f17423IL.m15305L1l(token3).startsWith("//")) {
                                int i6 = token.f32804IL1Iii;
                                Token token5 = new Token(i6, i6 + 1, 1001);
                                token5.m15275L11();
                                listM15279Ll1.add(i4, token5);
                            }
                            z = false;
                        }
                    }
                    i4++;
                }
                listM15279Ll1.addAll(this.f31603ILL);
                if (listM15279Ll1.isEmpty() || (listM15279Ll1.size() == 1 && ((Token) listM15279Ll1.get(0)).f32803I1I == 1000)) {
                    C3693Lii.this.f17423IL.m15320LLlI1(i);
                    m15667L11I();
                }
                this.f31603ILL.clear();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: lll.丨丨Li丨i$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends ii1 {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public final org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL f31607ILL;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public int f17433ILl;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public I1I f31608Lil;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public ArrayDeque f17434Ll1 = new ArrayDeque();

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public int f17435lIiI;

        public lLi1LL() {
            this.f31607ILL = C3693Lii.this.f17423IL;
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final void m13605ILl(Token token, int i) {
            while (!this.f17434Ll1.isEmpty() && i > ((Token) this.f17434Ll1.peek()).LlLI1().f32811I1I) {
                this.f17434Ll1.pop();
            }
            if (token.LlLI1() != null) {
                C3693Lii c3693Lii = C3693Lii.this;
                c3693Lii.m13597L11I(token, c3693Lii.m13598iILLL1(token));
                this.f17434Ll1.push(token);
            } else if (this.f17434Ll1.isEmpty()) {
                this.f17435lIiI = token.ILL();
                C3693Lii.this.f31590IL1Iii.clear();
            }
            int iILL = this.f17434Ll1.isEmpty() ? this.f17435lIiI : ((Token) this.f17434Ll1.peek()).ILL();
            this.f17433ILl = iILL;
            C3693Lii.this.m13597L11I(token, iILL);
            this.f31608Lil = C3693Lii.this.Ilil(i, this.f17433ILl).f31604I1I;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
        
            if (r0.LlLI1(r0.m15314lLi1LL(r4)).m152971() != false) goto L18;
         */
        @Override // p210IlL.ii1
        /* JADX INFO: renamed from: 丨il */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo13569il(org.greenrobot.eclipse.jdt.internal.formatter.Token r3, int r4) {
            /*
                r2 = this;
                if (r4 == 0) goto L44
                int r0 = r2.I1I()
                if (r0 <= 0) goto L9
                goto L44
            L9:
                lll.丨丨Li丨i$I1I r0 = r2.f31608Lil
                if (r0 == 0) goto L11
                int r0 = r0.f31593IL1Iii
                if (r4 == r0) goto L3d
            L11:
                lll.丨丨Li丨i r0 = lll.C3693Lii.this
                int r1 = r2.f17433ILl
                boolean r0 = r0.ILil(r3, r4, r1)
                if (r0 != 0) goto L3d
                boolean r0 = r3.iIlLiL()
                if (r0 == 0) goto L32
                org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL r0 = r2.f31607ILL
                int r1 = r0.m15314lLi1LL(r4)
                org.greenrobot.eclipse.jdt.internal.formatter.Token r0 = r0.LlLI1(r1)
                boolean r0 = r0.m152971()
                if (r0 == 0) goto L32
                goto L3d
            L32:
                r2.m13606lIiI(r3, r4)
                lll.丨丨Li丨i r4 = lll.C3693Lii.this
                int r0 = r2.f17433ILl
                r4.m13597L11I(r3, r0)
                goto L47
            L3d:
                r3.ILil()
                r2.m13605ILl(r3, r4)
                goto L47
            L44:
                r2.m13605ILl(r3, r4)
            L47:
                r3 = 1
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: lll.C3693Lii.lLi1LL.mo13569il(org.greenrobot.eclipse.jdt.internal.formatter.Token, int):boolean");
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static /* synthetic */ boolean m13604Ll1(lLi1LL lli1ll, Token.IL1Iii iL1Iii, int i, Token token, Token token2) {
            lli1ll.getClass();
            Token.IL1Iii iL1IiiLlLI1 = token2.LlLI1();
            if (iL1IiiLlLI1 != null && iL1IiiLlLI1.f18869IiL && iL1IiiLlLI1.f32813ILil == iL1Iii.f32813ILil) {
                int iLlI = lli1ll.f31607ILL.llI(i, true);
                lli1ll.f17433ILl = iLlI;
                token.LL1IL(iLlI);
                lli1ll.f17434Ll1.push(token);
                return true;
            }
            return false;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final void m13606lIiI(final Token token, int i) {
            final Token.IL1Iii iL1IiiLlLI1 = token.LlLI1();
            if (iL1IiiLlLI1 != null && iL1IiiLlLI1.f18869IiL && iL1IiiLlLI1.f18870iILLL1) {
                final int iM15317lL = this.f31607ILL.m15317lL(i);
                if (this.f31607ILL.llI(iM15317lL, true) != iM15317lL) {
                    Predicate predicate = new Predicate() { // from class: lll.i丨丨Ll
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return C3693Lii.lLi1LL.m13604Ll1(this.f31575IL1Iii, iL1IiiLlLI1, iM15317lL, token, (Token) obj);
                        }
                    };
                    I1I i1i = this.f31608Lil;
                    while (i1i != null) {
                        if (!predicate.test(this.f31607ILL.LlLI1(i1i.f31593IL1Iii))) {
                            i1i = ((IL) C3693Lii.this.f31590IL1Iii.get(i1i)).f31604I1I;
                        } else {
                            return;
                        }
                    }
                    while (i <= iL1IiiLlLI1.f32811I1I) {
                        Token tokenLlLI1 = this.f31607ILL.LlLI1(i);
                        if (tokenLlLI1.m15272ILl() <= 0 || !predicate.test(tokenLlLI1)) {
                            i++;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: lll.丨丨Li丨i$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final IL f17432IL = new IL(0.0d, 0, null);

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final I1I f31604I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final double f31605IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f31606ILil;

        public IL(double d, int i, I1I i1i) {
            this.f31605IL1Iii = d;
            this.f31606ILil = i;
            this.f31604I1I = i1i;
        }
    }

    public void I1I() {
        this.f17423IL.m15300IIi(0, new lLi1LL());
        this.f17423IL.m15300IIi(0, new ILil());
    }

    public IL Ilil(int i, int i2) {
        boolean z;
        I1I i1i;
        I1I i1i2 = this.f17424lLi1LL;
        i1i2.f31593IL1Iii = i;
        i1i2.f31594ILil = i2;
        IL il2 = (IL) this.f31590IL1Iii.get(i1i2);
        int i3 = 50;
        IL il3 = il2;
        while (il3 != null && (i1i = il3.f31604I1I) != null) {
            int i4 = i3 - 1;
            if (i3 > 0) {
                Token tokenLlLI1 = this.f17423IL.LlLI1(i1i.f31593IL1Iii);
                if (tokenLlLI1.LlLI1().f32813ILil < i && m13598iILLL1(tokenLlLI1) != i1i.f31594ILil) {
                    z = false;
                    il2 = null;
                    break;
                }
                il3 = (IL) this.f31590IL1Iii.get(i1i);
                i3 = i4;
            } else {
                break;
            }
        }
        z = true;
        if (il2 != null) {
            return il2;
        }
        this.f31591ILil.push(new I1I(i, i2));
        if (this.f31591ILil.size() > 1 && z) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            I1I i1i3 = (I1I) this.f31591ILil.peek();
            Token tokenLlLI12 = this.f17423IL.LlLI1(i1i3.f31593IL1Iii);
            tokenLlLI12.m15284ill(true);
            IL ilM13595IL = m13595IL(i1i3.f31593IL1Iii, i1i3.f31594ILil);
            if (ilM13595IL != null) {
                tokenLlLI12.m15284ill(false);
                this.f31591ILil.pop();
                this.f31590IL1Iii.put(i1i3, ilM13595IL);
                if (i1i3.f31593IL1Iii == i && i1i3.f31594ILil == i2) {
                    return ilM13595IL;
                }
            } else {
                while (this.f31591ILil.peek() != i1i3) {
                    arrayList.add((I1I) this.f31591ILil.pop());
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f31591ILil.push((I1I) it.next());
                }
                arrayList.clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0123  */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final lll.C3693Lii.IL m13595IL(int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lll.C3693Lii.m13595IL(int, int):lll.丨丨Li丨i$I丨L");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final double m13596IiL(int i, int i2, int i3, int i4, IL il2) {
        Token tokenLlLI1;
        int iM13598iILLL1;
        Token.IL1Iii iL1IiiLlLI1;
        int i5;
        if (i3 < this.f17423IL.size()) {
            tokenLlLI1 = this.f17423IL.LlLI1(i3);
            iL1IiiLlLI1 = tokenLlLI1.LlLI1();
            iM13598iILLL1 = i4 < 0 ? m13598iILLL1(this.f17423IL.LlLI1(i3)) : i4;
        } else {
            tokenLlLI1 = null;
            iM13598iILLL1 = i4;
            iL1IiiLlLI1 = null;
        }
        double d = 0.0d;
        double dM13599lLi1LL = (tokenLlLI1 == null || !tokenLlLI1.m152971()) ? 0.0d : m13599lLi1LL(iL1IiiLlLI1);
        if (iM13598iILLL1 > i2) {
            dM13599lLi1LL *= 1.1875d;
        }
        Token tokenLlLI12 = this.f17423IL.LlLI1(i);
        Token.IL1Iii iL1IiiLlLI12 = tokenLlLI12.LlLI1();
        boolean z = true;
        if (tokenLlLI1 != null && tokenLlLI1.m152971() && tokenLlLI12.m152971()) {
            for (int i6 = i + 1; i6 < i3; i6++) {
                Token.IL1Iii iL1IiiLlLI13 = this.f17423IL.LlLI1(i6).LlLI1();
                if (iL1IiiLlLI13 != null && (i5 = iL1IiiLlLI13.f32814Ilil) < iL1IiiLlLI12.f32814Ilil && i5 < iL1IiiLlLI1.f32814Ilil) {
                    dM13599lLi1LL += m13599lLi1LL(iL1IiiLlLI13) * 1.25d;
                }
            }
        }
        I1I i1i = il2.f31604I1I;
        if (tokenLlLI1 == null || !tokenLlLI1.m152971() || (iL1IiiLlLI12 != null && iL1IiiLlLI1.f32814Ilil < iL1IiiLlLI12.f32814Ilil)) {
            z = false;
        }
        double dMax = 0.0d;
        while (z && i1i != null) {
            Token.IL1Iii iL1IiiLlLI14 = this.f17423IL.LlLI1(i1i.f31593IL1Iii).LlLI1();
            if (iL1IiiLlLI14.f32813ILil == iL1IiiLlLI1.f32813ILil || !(dMax == d || iL1IiiLlLI1.f18870iILLL1)) {
                dM13599lLi1LL -= dMax * 1.015625d;
                break;
            }
            if (iL1IiiLlLI14.f32814Ilil <= iL1IiiLlLI1.f32814Ilil) {
                break;
            }
            dMax = Math.max(dMax, m13599lLi1LL(iL1IiiLlLI14));
            i1i = ((IL) this.f31590IL1Iii.get(i1i)).f31604I1I;
            d = 0.0d;
        }
        return dM13599lLi1LL + il2.f31605IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final double m13599lLi1LL(Token.IL1Iii iL1Iii) {
        return Math.exp(iL1Iii.f32814Ilil) * ((double) iL1Iii.f18871lLi1LL);
    }

    public C3693Lii(org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL lli1ll, p210IlL.lI11lLL li11lll) {
        this.f17423IL = lli1ll;
        this.f31592Ilil = li11lll;
        this.f31589I1I = new IL1Iii(lli1ll, li11lll);
    }

    public boolean ILil(Token token, int i, int i2) {
        if (token.m152971() && this.f31592Ilil.f19568l1i1L && m13598iILLL1(token) < i2) {
            org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL lli1ll = this.f17423IL;
            Token.IL1Iii iL1IiiLlLI1 = lli1ll.LlLI1(lli1ll.m15308iILLL1(i, false, true)).LlLI1();
            if (iL1IiiLlLI1 != null && iL1IiiLlLI1.f32812IL1Iii != Token.WrapMode.BLOCK_INDENT) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m13597L11I(Token token, int i) {
        final int iLlI;
        token.m15296LLlI1(i);
        List listM15279Ll1 = token.m15279Ll1();
        if (token.f32803I1I == 48 && listM15279Ll1 != null) {
            p210IlL.lI11lLL li11lll = this.f31592Ilil;
            int i2 = li11lll.f19518L1I;
            if (i2 == 4) {
                iLlI = li11lll.f19462i1lL1l;
            } else if (i2 == 0) {
                iLlI = li11lll.f33309ill1LI1l * li11lll.f19462i1lL1l;
            } else if (i2 == 2) {
                org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL lli1ll = this.f17423IL;
                iLlI = lli1ll.llI(lli1ll.m15317lL(lli1ll.m15318l(token)), true) - i;
            } else {
                iLlI = 0;
            }
            listM15279Ll1.stream().skip(1L).forEach(new Consumer() { // from class: lll.丨L
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((Token) obj).m15296LLlI1(iLlI);
                }
            });
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m13598iILLL1(Token token) {
        Token.IL1Iii iL1IiiLlLI1 = token.LlLI1();
        if (iL1IiiLlLI1 == null) {
            return token.ILL();
        }
        if (iL1IiiLlLI1 == Token.IL1Iii.f32810ILL) {
            return 0;
        }
        Token tokenLlLI1 = this.f17423IL.LlLI1(iL1IiiLlLI1.f32813ILil);
        int iILL = tokenLlLI1.ILL();
        if (iL1IiiLlLI1.f18869IiL) {
            int iM15317lL = this.f17423IL.m15317lL(iL1IiiLlLI1.f32813ILil);
            iILL = iM15317lL + this.f17423IL.iIlLiL(tokenLlLI1, iM15317lL);
            Token tokenLlLI12 = this.f17423IL.LlLI1(iL1IiiLlLI1.f32813ILil + 1);
            if (tokenLlLI1.I11L() || (tokenLlLI12.llliI() && !tokenLlLI12.iIi1())) {
                iILL++;
            }
        }
        return this.f17423IL.llI(iILL + iL1IiiLlLI1.f18868IL, true);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int[] m13600il(List list) {
        if (list.isEmpty()) {
            return f17422iILLL1;
        }
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Integer) it.next()).intValue();
            i++;
        }
        return iArr;
    }
}
