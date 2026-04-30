package lll;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL;
import p210IlL.ii1;

/* JADX INFO: renamed from: lll.LIIl丨丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LIIlL extends ii1 {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f31560I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f31561I11li1;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final lLi1LL f31562ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f17403ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f31563Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f31564LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final p210IlL.lI11lLL f17404Ll1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public Token f31565iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public Token f31566iIlLiL;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final ArrayList f17405lIiI = new ArrayList();

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f17406lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f17407llL1ii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f17408lL;

    /* JADX INFO: renamed from: lll.LIIl丨丨L$IL1Iii */
    public class IL1Iii extends ii1 {
        public IL1Iii() {
        }

        @Override // p210IlL.ii1
        /* JADX INFO: renamed from: 丨il */
        public boolean mo13569il(Token token, int i) {
            if (token.f32803I1I != 1003 || token.m15279Ll1() != null) {
                return true;
            }
            if (I1I() > 0) {
                token.LL1IL(token.m15281L11I() + token.ILL());
            }
            token.m15296LLlI1(0);
            return true;
        }
    }

    public int iIi1(Token token, int i, boolean z, boolean z2) {
        int iIIlLiL;
        this.f31560I11L = 1;
        this.f33183IL1Iii = i;
        token.m15296LLlI1(this.f31562ILL.llI(i, true));
        this.f17403ILl = token.ILL();
        this.f31563Lil = m13572lIiI(i);
        this.f31564LlLI1 = z;
        this.f17407llL1ii = z2;
        this.f31566iIlLiL = null;
        this.f31565iIi1 = null;
        this.f17406lIlii = token.f32803I1I == 1003 ? this.f17404Ll1.f19439iLiLI : this.f17404Ll1.f19427iI1L1Ll;
        List listM15279Ll1 = token.m15279Ll1();
        if (listM15279Ll1 == null || listM15279Ll1.isEmpty()) {
            iIIlLiL = this.f31562ILL.iIlLiL(token, i);
        } else {
            int iM13574llL1ii = m13574llL1ii(listM15279Ll1, i, z2);
            if (iM13574llL1ii > 0) {
                return iM13574llL1ii;
            }
            ILL(listM15279Ll1, 0);
            m13571Ll1(listM15279Ll1);
            if (!this.f17406lIlii) {
                return this.f33183IL1Iii;
            }
            i = this.f17403ILl + 1;
            iIIlLiL = this.f31562ILL.iIlLiL((Token) listM15279Ll1.get(listM15279Ll1.size() - 1), 0);
        }
        return i + iIIlLiL;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final int m13574llL1ii(List list, int i, boolean z) {
        boolean zI11L = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Token token = (Token) list.get(i2);
            if (token.m15272ILl() > 0 || token.m15286lIiI() > 0) {
                return -1;
            }
            if (!zI11L && token.llliI()) {
                i++;
            }
            i += this.f31562ILL.iIlLiL(token, i);
            zI11L = token.I11L();
            if (zI11L) {
                i++;
            }
            Token.IL1Iii iL1IiiLlLI1 = token.LlLI1();
            if (i2 > 1 && (iL1IiiLlLI1 == null || iL1IiiLlLI1 == Token.IL1Iii.f18867il)) {
                z2 = true;
            }
        }
        if (i <= this.f31563Lil || z || !z2) {
            return i;
        }
        return -1;
    }

    @Override // p210IlL.ii1
    /* JADX INFO: renamed from: 丨il */
    public boolean mo13569il(Token token, int i) {
        int iLil = Lil(token, true);
        int iI1I = I1I();
        if ((i == 1 || m15665IL() == null) && this.f17406lIlii && iI1I == 0) {
            if (!this.f31564LlLI1) {
                token.ILil();
            }
            iI1I = 1;
        }
        if (iI1I > 0) {
            this.f31560I11L += iI1I;
            this.f33183IL1Iii = iLil;
            this.f31566iIlLiL = null;
            this.f31565iIi1 = null;
            this.f31563Lil = m13572lIiI(this.f17403ILl);
        }
        if (m15665IL() != null && iI1I == 0 && i > 1 && iLil < this.f33183IL1Iii) {
            if (token.LlLI1() == null) {
                this.f31565iIi1 = token;
                this.f31561I11li1 = iLil;
            } else if (token.LlLI1() == Token.IL1Iii.f18867il) {
                this.f31566iIlLiL = token;
                this.f17408lL = iLil;
            }
        }
        if (i > 1 && m15665IL() != null && token.m15281L11I() + token.ILL() > 0) {
            this.f33183IL1Iii = Math.max(this.f33183IL1Iii, Lil(token, I1I() > 0));
        }
        int i2 = this.f33183IL1Iii;
        this.f33183IL1Iii = i2 + this.f31562ILL.iIlLiL(token, i2);
        int i3 = this.f31561I11li1;
        this.f31561I11li1 = i3 + this.f31562ILL.iIlLiL(token, i3);
        int i4 = this.f17408lL;
        this.f17408lL = i4 + this.f31562ILL.iIlLiL(token, i4);
        if (LlLI1()) {
            if (this.f31565iIi1 == null) {
                this.f31565iIi1 = this.f31566iIlLiL;
                this.f31561I11li1 = this.f17408lL;
            }
            if (!this.f31564LlLI1) {
                this.f31565iIi1.ILil();
            }
            this.f33183IL1Iii = this.f31561I11li1;
            this.f31560I11L++;
            this.f31566iIlLiL = null;
            this.f31565iIi1 = null;
            this.f31563Lil = m13572lIiI(this.f17403ILl);
        }
        if (m15668iILLL1()) {
            this.f33183IL1Iii++;
            this.f31561I11li1++;
        }
        return true;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int m13570ILl() {
        return this.f31560I11L;
    }

    public final int Lil(Token token, boolean z) {
        int iM15281L11I = this.f17403ILl + token.m15281L11I() + (z ? token.ILL() : 0);
        return token.f32803I1I != 0 ? iM15281L11I + 3 : iM15281L11I;
    }

    public final boolean LlLI1() {
        int i;
        if (this.f17407llL1ii || this.f33183IL1Iii <= this.f31563Lil) {
            return false;
        }
        if (ILil() == 0 && m15665IL() != null && m15665IL().LlLI1() == Token.IL1Iii.f18866L11I) {
            return false;
        }
        if (this.f31565iIi1 != null && this.f31566iIlLiL != null && (i = this.f31561I11li1) > this.f31563Lil && this.f17408lL < i) {
            this.f31565iIi1 = null;
        }
        return (this.f31565iIi1 == null && this.f31566iIlLiL == null) ? false : true;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m13571Ll1(List list) {
        if (this.f31564LlLI1) {
            return;
        }
        new IL1Iii().ILL(list, 0);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final int m13572lIiI(int i) {
        p210IlL.lI11lLL li11lll = this.f17404Ll1;
        int i2 = li11lll.f19417LllI11;
        if (!li11lll.f33215IL1) {
            return i2;
        }
        int i3 = li11lll.f19425LlllL;
        int i4 = i + i2;
        return (i4 <= i3 || i2 > i3) ? i4 : i3;
    }

    public LIIlL(lLi1LL lli1ll, p210IlL.lI11lLL li11lll) {
        this.f31562ILL = lli1ll;
        this.f17404Ll1 = li11lll;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m13573lIlii(Token token, int i) {
        Token token2;
        int i2;
        List<Token> listM15279Ll1 = token.m15279Ll1();
        if (listM15279Ll1 != null && !listM15279Ll1.isEmpty()) {
            int iM15318l = this.f31562ILL.m15318l(token);
            boolean zM15307LlLLL = this.f31562ILL.m15307LlLLL(iM15318l);
            p210IlL.lI11lLL li11lll = this.f17404Ll1;
            if ((li11lll.f19411Li1IL1 && !zM15307LlLLL) || (li11lll.f19531i && zM15307LlLLL)) {
                int iLlI = this.f31562ILL.llI(i, true);
                int iM13572lIiI = m13572lIiI(i);
                for (Token token3 : listM15279Ll1) {
                    if (token3.m15289llL1ii()) {
                        this.f17405lIiI.add(token3);
                        i += token3.m15283iILLL1() + (token3.llliI() ? 1 : 0);
                    }
                }
                int size = 0;
                Token token4 = (Token) listM15279Ll1.get(0);
                if (token4.f32803I1I == 1000) {
                    token2 = new Token(token4);
                    token2.ILil();
                    token2.m15296LLlI1(iLlI);
                    token2.m15277LIll(new Token.IL1Iii(Token.WrapMode.WHERE_NECESSARY, iM15318l, 0));
                    token4 = (Token) listM15279Ll1.get(1);
                } else {
                    token2 = null;
                }
                int iMax = token.f32804IL1Iii + 1;
                if (!token4.m15289llL1ii()) {
                    iMax = Math.max(iMax, token4.f32806ILil);
                }
                Token token5 = new Token(token.f32804IL1Iii, iMax, 1001);
                if (token2 == null) {
                    token5.ILil();
                    token5.m15277LIll(new Token.IL1Iii(Token.WrapMode.WHERE_NECESSARY, iM15318l, 0));
                }
                if (token2 == null) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                while (size < listM15279Ll1.size()) {
                    Token token6 = (Token) listM15279Ll1.get(size);
                    token6.m15296LLlI1(iLlI);
                    if (token6.m15289llL1ii()) {
                        this.f17405lIiI.remove(token6);
                    } else {
                        if (token6.llliI()) {
                            i++;
                        }
                        if (token6.m15272ILl() > 0) {
                            iM13572lIiI = m13572lIiI(iLlI);
                            if (token2 == null) {
                                i2 = size;
                            } else {
                                i2 = size + 1;
                            }
                            if (token2 != null && token6 != token2) {
                                token6.m15274IL();
                                listM15279Ll1.add(size, token2);
                                i = iLlI;
                                token6 = token2;
                            } else {
                                i = iLlI;
                            }
                        }
                        i += this.f31562ILL.iIlLiL(token6, i);
                        if (token6.f32803I1I == 1000) {
                            iM13572lIiI = m13572lIiI(i);
                        }
                        if (i > iM13572lIiI && size > i2 + 1) {
                            listM15279Ll1.add(size, token5);
                            if (token2 != null) {
                                listM15279Ll1.add(size, token2);
                            }
                            listM15279Ll1.removeAll(this.f17405lIiI);
                            listM15279Ll1.addAll(size, this.f17405lIiI);
                            size = (size + this.f17405lIiI.size()) - 1;
                            this.f17405lIiI.clear();
                        }
                    }
                    size++;
                }
                this.f17405lIiI.clear();
            }
        }
    }
}
