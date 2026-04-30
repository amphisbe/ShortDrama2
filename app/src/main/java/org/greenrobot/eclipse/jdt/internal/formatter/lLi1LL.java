package org.greenrobot.eclipse.jdt.internal.formatter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lll.LIIlL;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import p210IlL.ii1;
import p210IlL.lI11lLL;
import p2841.AbstractC3824IiL;
import p2841.C1;
import p2841.I;
import p2841.i1iL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lLi1LL implements Iterable {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final /* synthetic */ boolean f32815iIilII1 = false;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final Pattern f18872li11 = Pattern.compile("^(\\s*\\*?\\s*)(@)");

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final boolean f18874IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int f18876L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public HashMap f32816LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final int f18877LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f18879ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LIIlL f18880lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f18881;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public List f18878iI1iI = new ArrayList();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f18873I1L11L = 0;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ii1 f18875ILLIi = new IL1Iii();

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL$IL1Iii */
    public class IL1Iii extends ii1 {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public boolean f32817ILL = false;

        public IL1Iii() {
        }

        @Override // p210IlL.ii1
        /* JADX INFO: renamed from: 丨il */
        public boolean mo13569il(Token token, int i) {
            if (i == this.f33184ILil) {
                this.f32817ILL = false;
                return false;
            }
            if (token.m15289llL1ii()) {
                if (!lLi1LL.f32815iIilII1 && token.f32803I1I != 47) {
                    throw new AssertionError();
                }
                this.f32817ILL = true;
            }
            if (token.m15281L11I() > 0) {
                this.f33183IL1Iii = token.m15281L11I();
            }
            if (token.f32803I1I == 48) {
                List listM15279Ll1 = token.m15279Ll1();
                if (listM15279Ll1 == null) {
                    this.f33183IL1Iii = lLi1LL.this.iIlLiL(token, 0);
                } else {
                    int iILL = token.ILL() + ((Token) listM15279Ll1.get(1)).ILL();
                    this.f33183IL1Iii = iILL;
                    this.f33183IL1Iii = iILL + lLi1LL.this.iIlLiL((Token) listM15279Ll1.get(listM15279Ll1.size() - 1), this.f33183IL1Iii);
                }
            } else if (!token.iIi1()) {
                int i2 = this.f33183IL1Iii;
                this.f33183IL1Iii = i2 + lLi1LL.this.iIlLiL(token, i2);
            } else {
                if (!lLi1LL.f32815iIilII1 && token.f32803I1I == 1001) {
                    throw new AssertionError();
                }
                this.f33183IL1Iii = lLi1LL.this.f18880lliiI1.iIi1(token, this.f33183IL1Iii, true, this.f32817ILL);
            }
            if (m15668iILLL1()) {
                this.f33183IL1Iii++;
            }
            return true;
        }
    }

    public lLi1LL(List list, String str, lI11lLL li11lll) {
        this.f18879ill = list;
        this.f18881 = str;
        this.f18876L11 = li11lll.f19373Ii11I1;
        this.f18877LlIl = li11lll.f33294iL;
        this.f18874IIiI = li11lll.f33330li1;
        this.f18880lliiI1 = new LIIlL(this, li11lll);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[PHI: r0 r1
  0x001d: PHI (r0v4 int) = (r0v2 int), (r0v5 int) binds: [B:17:0x0029, B:12:0x001b] A[DONT_GENERATE, DONT_INLINE]
  0x001d: PHI (r1v2 int) = (r1v1 int), (r1v3 int) binds: [B:17:0x0029, B:12:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m15301IL(java.lang.String r5, int r6, int r7) {
        /*
            r4 = this;
            r0 = 0
        L1:
            if (r6 < r7) goto L4
            return r0
        L4:
            char r1 = r5.charAt(r6)
            r2 = 13
            r3 = 10
            if (r1 == r3) goto L1f
            if (r1 == r2) goto L11
            goto L2c
        L11:
            int r0 = r0 + 1
            int r1 = r6 + 1
            if (r1 >= r7) goto L2c
            char r2 = r5.charAt(r1)
            if (r2 != r3) goto L2c
        L1d:
            r6 = r1
            goto L2c
        L1f:
            int r0 = r0 + 1
            int r1 = r6 + 1
            if (r1 >= r7) goto L2c
            char r3 = r5.charAt(r1)
            if (r3 != r2) goto L2c
            goto L1d
        L2c:
            int r6 = r6 + 1
            goto L1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL.m15301IL(java.lang.String, int, int):int");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m15306L11I(int i) {
        int i2 = i;
        while (i2 > 0) {
            char cI1I = I1I(i2);
            if (cI1I == '\r' || cI1I == '\n') {
                break;
            }
            i2--;
        }
        return iIi1(i2, i - 1, 0);
    }

    public int iIi1(int i, int i2, int i3) {
        int i4 = i3;
        while (i <= i2) {
            char cCharAt = this.f18881.charAt(i);
            if (cCharAt != '\t') {
                i4 = (cCharAt == '\n' || cCharAt == '\r') ? 0 : i4 + 1;
            } else {
                int i5 = this.f18876L11;
                if (i5 > 0) {
                    i4 += i5 - (i4 % i5);
                }
            }
            i++;
        }
        return i4 - i3;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m15314lLi1LL(int i) {
        return m15308iILLL1(i, false, false);
    }

    public String I11L() {
        return this.f18881;
    }

    public int I11li1(int i) {
        Integer num;
        HashMap map = this.f32816LLL;
        if (map == null || (num = (Integer) map.get(Integer.valueOf(i))) == null) {
            return 0;
        }
        return num.intValue();
    }

    public char I1I(int i) {
        return this.f18881.charAt(i);
    }

    public void IL1Iii(Token token, Token token2) {
        this.f18878iI1iI.add(new Token[]{token, token2});
    }

    public void ILil(int i, int i2) {
        if (this.f32816LLL == null) {
            this.f32816LLL = new HashMap();
        }
        this.f32816LLL.put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public int Ilil(Token token, Token token2) {
        return m15301IL(this.f18881, token != null ? token.f32806ILil + 1 : 0, token2 != null ? token2.f32804IL1Iii : this.f18881.length());
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public int m15300IIi(int i, ii1 ii1Var) {
        return ii1Var.ILL(this.f18879ill, i);
    }

    public Token LlLI1(int i) {
        return (Token) this.f18879ill.get(i);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m15307LlLLL(int i) {
        return i < this.f18873I1L11L;
    }

    public int iIlLiL(Token token, int i) {
        int iIIi1 = iIi1(token.f32804IL1Iii, token.f32806ILil, i);
        return token.m15294l() ? (token.m15272ILl() <= 0 || I1I(token.f32804IL1Iii) != '@') ? (token.f32803I1I == 0 && f18872li11.matcher(token.m15278LlIl(this.f18881)).find()) ? iIIi1 + 4 : iIIi1 : iIIi1 + 4 : iIIi1;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f18879ill.iterator();
    }

    public int llI(int i, boolean z) {
        if (this.f18877LlIl != 1) {
            return i;
        }
        if (z && this.f18874IIiI) {
            return i;
        }
        int i2 = this.f18876L11;
        if (i2 <= 0) {
            return 0;
        }
        return (((i + i2) - 1) / i2) * i2;
    }

    public int llliI() {
        return this.f18881.length();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public List m15313llL1ii() {
        return this.f18878iI1iI;
    }

    public int size() {
        return this.f18879ill.size();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public String m15315iILLl(AbstractC3824IiL abstractC3824IiL) {
        return this.f18881.substring(abstractC3824IiL.I11li1(), abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl());
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int m15318l(Token token) {
        int iM15302IiL = m15302IiL(token.f32804IL1Iii, -1, false);
        if (LlLI1(iM15302IiL) != token) {
            return -1;
        }
        return iM15302IiL;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m15319(int i) {
        this.f18873I1L11L = i;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m15320LLlI1(int i) {
        this.f18879ill.remove(i);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m153211(int i, Token token) {
        this.f18879ill.add(i, token);
    }

    public int ILL(AbstractC3824IiL abstractC3824IiL, int i) {
        return m15302IiL(abstractC3824IiL.I11li1() - 1, i, false);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public Token m15299ILl(AbstractC3824IiL abstractC3824IiL, int i) {
        return LlLI1(ILL(abstractC3824IiL, i));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m15302IiL(int i, int i2, boolean z) {
        int i3;
        int size = size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 < size) {
                int i5 = (size + i4) / 2;
                Token tokenLlLI1 = LlLI1(i5);
                if (tokenLlLI1.f32804IL1Iii <= i && i <= tokenLlLI1.f32806ILil) {
                    i4 = i5;
                    break;
                }
                if (tokenLlLI1.f32806ILil < i) {
                    i4 = i5 + 1;
                } else {
                    size = i5 - 1;
                }
            } else {
                break;
            }
        }
        if (!z && LlLI1(i4).f32804IL1Iii > i) {
            i4--;
        }
        if (z && LlLI1(i4).f32806ILil < i) {
            i4++;
        }
        while (i2 >= 0 && LlLI1(i4).f32803I1I != i2) {
            if (z) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            i4 += i3;
        }
        return i4;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public Token m15303L111(AbstractC3824IiL abstractC3824IiL, int i) {
        return LlLI1(LL1IL(abstractC3824IiL, i));
    }

    public int LL1IL(AbstractC3824IiL abstractC3824IiL, int i) {
        return m15302IiL((abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl()) - 1, i, false);
    }

    public Token Lil(AbstractC3824IiL abstractC3824IiL, int i) {
        return LlLI1(m15304Ll1(abstractC3824IiL, i));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int m15304Ll1(AbstractC3824IiL abstractC3824IiL, int i) {
        return m15302IiL(abstractC3824IiL.I11li1(), i, true);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public String m15305L1l(Token token) {
        if (token.m15294l()) {
            return m15312lIlii(token);
        }
        return token.m15278LlIl(this.f18881);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m15308iILLL1(int i, boolean z, boolean z2) {
        Token tokenLlLI1 = LlLI1(i);
        int i2 = i - 1;
        while (i2 >= 0) {
            Token tokenLlLI12 = LlLI1(i2);
            if (tokenLlLI12.m15286lIiI() > 0 || tokenLlLI1.m15272ILl() > 0) {
                if (tokenLlLI1.LlLI1() != null) {
                    if (tokenLlLI1.LlLI1().f32812IL1Iii == Token.WrapMode.BLOCK_INDENT) {
                        if (z2) {
                        }
                    } else if (z) {
                    }
                }
                return i2 + 1;
            }
            i2--;
            tokenLlLI1 = tokenLlLI12;
        }
        return 0;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public String m15309l1IIi1(int i) {
        return m15305L1l(LlLI1(i));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Token m15310lIiI(AbstractC3824IiL abstractC3824IiL, int i) {
        return LlLI1(m15316il(abstractC3824IiL, i));
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean m15311lIII(C1 c1) {
        if (!c1.m17747iiIIi11().equals(C1.IL1Iii.f34402Ilil)) {
            return false;
        }
        ArrayList<I> arrayList = new ArrayList(c1.m17745LlLiLL());
        arrayList.add(c1.m17744I());
        arrayList.add(c1.m17746iILilI());
        for (I i : arrayList) {
            if (i instanceof i1iL1) {
                return true;
            }
            if ((i instanceof C1) && m15311lIII((C1) i)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final String m15312lIlii(Token token) {
        if (token.m15272ILl() > 0 && I1I(token.f32804IL1Iii) == '@') {
            return "&#64;" + this.f18881.substring(token.f32804IL1Iii + 1, token.f32806ILil + 1);
        }
        if (token.f32803I1I == 0) {
            String strM15278LlIl = token.m15278LlIl(this.f18881);
            Matcher matcher = f18872li11.matcher(strM15278LlIl);
            if (matcher.find()) {
                return String.valueOf(matcher.group(1)) + "&#64;" + strM15278LlIl.substring(matcher.end(2));
            }
        }
        return token.m15278LlIl(this.f18881);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m15316il(AbstractC3824IiL abstractC3824IiL, int i) {
        return m15302IiL(abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl(), i, true);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int m15317lL(int i) {
        int iM15314lLi1LL;
        boolean z;
        Token tokenLlLI1 = LlLI1(i);
        if (tokenLlLI1.m15272ILl() > 0) {
            iM15314lLi1LL = i;
        } else {
            iM15314lLi1LL = m15314lLi1LL(i);
        }
        Token tokenLlLI12 = LlLI1(iM15314lLi1LL);
        int iILL = tokenLlLI12.ILL();
        if (tokenLlLI12.LlLI1() != null) {
            z = true;
        } else {
            z = false;
        }
        int iLlI = llI(iILL, z);
        ii1 ii1Var = this.f18875ILLIi;
        ii1Var.f33184ILil = i;
        ii1Var.f33183IL1Iii = iLlI;
        m15300IIi(iM15314lLi1LL, ii1Var);
        return Math.max(this.f18875ILLIi.f33183IL1Iii, tokenLlLI1.m15281L11I());
    }

    public lLi1LL(List list, lLi1LL lli1ll) {
        this.f18879ill = list;
        this.f18881 = lli1ll.f18881;
        this.f18876L11 = lli1ll.f18876L11;
        this.f18877LlIl = lli1ll.f18877LlIl;
        this.f18874IIiI = lli1ll.f18874IIiI;
        this.f18880lliiI1 = lli1ll.f18880lliiI1;
    }
}
