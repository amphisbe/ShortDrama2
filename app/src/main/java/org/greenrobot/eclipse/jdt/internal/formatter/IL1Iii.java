package org.greenrobot.eclipse.jdt.internal.formatter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.greenrobot.eclipse.jdt.internal.formatter.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import p210IlL.lI11lLL;
import p259llii.AbstractC3814LLlI1;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3828Ll1;
import p2841.C1iIl;
import p2841.C3837lIII;
import p2841.C3842L;
import p2841.C3846ili;
import p2841.IillIi;
import p2841.IlILil;
import p2841.lI1I1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii extends AbstractC3828Ll1 {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final Pattern f32779I11li1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final Pattern f32781iIlLiL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f32783I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f32784IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f32785ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lI11lLL f32786ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f32787Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f18831IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Token f18832IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean[] f18833Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lLi1LL f18834L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f18835iILLL1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public ILil f18837llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Token f18838lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List f18839il;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final Pattern f18828lIlii = Pattern.compile("//\\$NON-NLS-([0-9]+)\\$");

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final Pattern f32780iIi1 = Pattern.compile("\".*?(\\\\(\\\\\\\\)*\".*?)*\"");

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final Pattern f18829lL = Pattern.compile("&(#x[0-9a-fA-F]+)?(#[0-9]+)?(lt)?(gt)?(nbsp)?(amp)?(circ)?(tilde)?(quot)?;");

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static final List f32778I11L = Arrays.asList("@param", "@exception", "@serialField", "@throws");

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static final List f32782llliI = Arrays.asList("@code", "@literal");

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f18836lIiI = -1;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f18830ILl = -1;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f32788Lil = -1;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public ArrayList f32789LlLI1 = new ArrayList();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m15225IL(List list, int i, int i2) {
        boolean z = true;
        Token token = (Token) list.get(1);
        if (token != null) {
            token.LL1IL(i);
            if (this.f32786ILil.f33321lI11lLL && list.size() > 2) {
                ((Token) list.get(2)).ILil();
            }
        }
        if ((token == null || !this.f32786ILil.f33238L1ii1) && (token != null || !this.f32786ILil.f33263Li1l)) {
            z = false;
        }
        for (int i3 = 2; i3 < list.size(); i3++) {
            Token token2 = (Token) list.get(i3);
            token2.LL1IL(i2);
            token2.m15296LLlI1(z ? this.f32786ILil.f19462i1lL1l : 0);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final List m15228LIll(Token token) {
        List listM15279Ll1 = token.m15279Ll1();
        if (listM15279Ll1 == null) {
            listM15279Ll1 = Arrays.asList(token);
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listM15279Ll1.size(); i++) {
            Token token2 = (Token) listM15279Ll1.get(i);
            if (token2.m15289llL1ii()) {
                if (AbstractC3814LLlI1.m169431(this.f32784IL1Iii.I1I(token2.f32804IL1Iii - 1))) {
                    token2.m15275L11();
                }
                arrayList.add(token2);
            } else {
                int i2 = token2.f32804IL1Iii;
                if (i2 == token.f32804IL1Iii) {
                    while (i2 <= token2.f32806ILil && this.f32784IL1Iii.I1I(i2) == '/') {
                        i2++;
                    }
                    arrayList.add(new Token(token.f32804IL1Iii, i2 - 1, 1001));
                }
                int i3 = i2;
                while (true) {
                    int i4 = token2.f32806ILil;
                    if (i2 > i4 + 1) {
                        break;
                    }
                    if (i2 == i4 + 1 || AbstractC3814LLlI1.m169431(this.f32784IL1Iii.I1I(i2))) {
                        if (i3 < i2) {
                            Token token3 = new Token(i3, i2 - 1, 1001);
                            token3.m15275L11();
                            arrayList.add(token3);
                        }
                        i3 = i2 + 1;
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(C1iIl c1iIl) {
        if (this.f18834L11I == null) {
            return;
        }
        I1I();
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(lI1I1 li1i1) {
        m15244l(this.f32784IL1Iii.m15304Ll1(li1i1, 1001));
        return true;
    }

    static {
        String str = "(?>(?>[ \\t]++|[\\r\\n]++[ \\t]*+\\*?)+[\\S&&[^=]]+(?>[ \\t]++|[\\r\\n]++[ \\t]*+\\*?)*(=)(?>[ \\t]++|[\\r\\n]++[ \\t]*+\\*?)*(?>(?>\"[^\"]*\")|(?>'[^']*')|[\\S&&[^/>\"']]++))";
        f32781iIlLiL = Pattern.compile("<(/)?+(?:(pre)|(dl|hr|nl|p|ul|ol|table|tr)|(dd|dt|li|td|th|h1|h2|h3|h4|h5|h6|q)|(br)|(code|tt)|([\\S&&[^<>]]++))(" + str + "*)(?>[ \\t]++|[\\r\\n]++[ \\t]*+\\*?)*/?>", 2);
        f32779I11li1 = Pattern.compile(str);
    }

    public final boolean I11li1(Token token) {
        if (!this.f32786ILil.f33271Ll1) {
            return false;
        }
        String strM15305L1l = this.f32784IL1Iii.m15305L1l(token);
        String str = this.f18831IL;
        int iLastIndexOf = str != null ? strM15305L1l.lastIndexOf(str) : -1;
        String str2 = this.f32787Ilil;
        int iLastIndexOf2 = str2 != null ? strM15305L1l.lastIndexOf(str2) : -1;
        Token token2 = this.f18832IiL;
        if (token2 == null) {
            if (iLastIndexOf > iLastIndexOf2) {
                this.f18832IiL = token;
            }
        } else if (iLastIndexOf2 > iLastIndexOf) {
            this.f32784IL1Iii.IL1Iii(token2, token);
            this.f18832IiL = null;
        }
        return iLastIndexOf >= 0 || iLastIndexOf2 >= 0;
    }

    public final void I1I() {
        Token tokenLlLI1 = this.f18834L11I.LlLI1(0);
        int i = tokenLlLI1.f32804IL1Iii;
        int i2 = 1;
        while (i2 < this.f18834L11I.size() - 1) {
            Token tokenLlLI12 = this.f18834L11I.LlLI1(i2);
            if (tokenLlLI12.f32804IL1Iii == this.f18834L11I.LlLI1(i2 - 1).f32806ILil + 1 && tokenLlLI12.m15272ILl() == 0 && tokenLlLI1.m15286lIiI() == 0 && tokenLlLI12.LlLI1() == null) {
                tokenLlLI12.m15277LIll(this.f18833Ll1[tokenLlLI12.f32804IL1Iii - i] ? Token.IL1Iii.f18867il : Token.IL1Iii.f18866L11I);
            }
            for (int i3 = tokenLlLI12.f32804IL1Iii + 1; i3 < tokenLlLI12.f32806ILil; i3++) {
                if (this.f18833Ll1[i3 - i] && !AbstractC3814LLlI1.m16928ILl(this.f18834L11I.I1I(i3))) {
                    Token tokenLlLI13 = this.f18834L11I.LlLI1(m15224IIi(i3));
                    Token.IL1Iii iL1Iii = Token.IL1Iii.f18867il;
                    tokenLlLI13.m15277LIll(iL1Iii);
                    this.f18834L11I.LlLI1(m15224IIi(i3 + 1)).m15277LIll(iL1Iii);
                }
            }
            i2++;
            tokenLlLI1 = tokenLlLI12;
        }
    }

    public final void ILL(Token token, int i) {
        while (i < this.f18834L11I.size() - 1) {
            Token tokenLlLI1 = this.f18834L11I.LlLI1(i);
            if (tokenLlLI1.m15281L11I() == 0 && tokenLlLI1.ILL() == 0) {
                return;
            }
            tokenLlLI1.LL1IL(token.m15281L11I());
            tokenLlLI1.m15296LLlI1(token.ILL());
            i++;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final ILil m15223ILl() {
        if (this.f18837llL1ii == null) {
            Map mapM15748I11IIi = this.f32786ILil.m15748I11IIi();
            mapM15748I11IIi.put("org.greenrobot.eclipse.jdt.core.formatter.comment.line_length", String.valueOf((this.f32786ILil.f19417LllI11 - this.f32785ILL) - 3));
            mapM15748I11IIi.put("org.greenrobot.eclipse.jdt.core.formatter.lineSplit", String.valueOf((this.f32786ILil.f19425LlllL - this.f32785ILL) - 3));
            mapM15748I11IIi.put("org.greenrobot.eclipse.jdt.core.compiler.source", this.f32783I1I);
            this.f18837llL1ii = new ILil(mapM15748I11IIi);
        }
        return this.f18837llL1ii;
    }

    public final List Ilil(Token token, int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = this.f32786ILil.f19373Ii11I1;
        String strM15305L1l = this.f32784IL1Iii.m15305L1l(token);
        int iM15306L11I = i < 0 ? this.f32784IL1Iii.m15306L11I(token.f32804IL1Iii) : i;
        int i3 = iM15306L11I;
        boolean z = true;
        boolean z2 = true;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < strM15305L1l.length()) {
            char cCharAt = strM15305L1l.charAt(i4);
            if (cCharAt != '\t') {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    if (i5 < i4) {
                        int i7 = token.f32804IL1Iii;
                        Token token2 = new Token(i5 + i7, (i7 + i4) - 1, z ? token.f32803I1I : 0);
                        token2.IL1Iii();
                        if (arrayList.isEmpty()) {
                            token2.m15287lIII(i6);
                        }
                        arrayList.add(token2);
                    } else if (arrayList.isEmpty()) {
                        i6++;
                    } else {
                        Token token3 = (Token) arrayList.get(arrayList.size() - 1);
                        token3.m15282LlLLL(token3.m15286lIiI() + 1);
                    }
                    int i8 = i4 + 1;
                    if (i8 < strM15305L1l.length()) {
                        if (strM15305L1l.charAt(i8) == (cCharAt != '\r' ? '\r' : '\n')) {
                            i4 = i8;
                        }
                    }
                    i5 = i4 + 1;
                    z2 = true;
                    i3 = 0;
                    z = false;
                } else if (cCharAt != ' ') {
                    i3++;
                    z2 = false;
                } else {
                    if ((i5 == i4 && i3 < iM15306L11I) || (z2 && i3 == token.ILL() - 1)) {
                        i5 = i4 + 1;
                    }
                    i3++;
                }
            } else {
                if ((i5 == i4 && i3 < iM15306L11I) || (z2 && i3 == token.ILL() - 1)) {
                    i5 = i4 + 1;
                }
                if (i2 > 0) {
                    i3 += i2 - (i3 % i2);
                }
            }
            i4++;
        }
        if (i5 < strM15305L1l.length()) {
            Token token4 = new Token(token.f32804IL1Iii + i5, token.f32806ILil, z ? token.f32803I1I : 0);
            token4.m15277LIll(Token.IL1Iii.f18866L11I);
            arrayList.add(token4);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final int m15224IIi(int i) {
        int iM15302IiL = this.f18834L11I.m15302IiL(i, -1, false);
        Token tokenLlLI1 = this.f18834L11I.LlLI1(iM15302IiL);
        if (tokenLlLI1.f32804IL1Iii == i) {
            return iM15302IiL;
        }
        m15230L1l(tokenLlLI1, iM15302IiL, i);
        return iM15302IiL + 1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m15226IiL(int i) {
        int i2;
        char cI1I;
        int i3 = this.f18834L11I.LlLI1(i).f32804IL1Iii;
        loop0: while (true) {
            i2 = i3;
            do {
                i3--;
                if (i3 <= 0 || (cI1I = this.f18834L11I.I1I(i3)) == '\r' || cI1I == '\n') {
                    break loop0;
                }
            } while (AbstractC3814LLlI1.m169431(cI1I));
        }
        if (i2 > 0 && this.f18834L11I.I1I(i2 - 1) == ' ') {
            i2--;
        }
        return this.f18834L11I.iIi1(i3, i2 - 1, 0);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m15227L111(String str, int i) {
        Matcher matcher = f32780iIi1.matcher(str);
        while (matcher.find()) {
            int iStart = matcher.start() + i;
            int iM15302IiL = this.f18834L11I.m15302IiL(iStart, -1, false);
            int iEnd = (matcher.end() + i) - 1;
            if (iM15302IiL != this.f18834L11I.m15302IiL(iEnd, -1, false)) {
                m15240lLi1LL(m15224IIi(iStart), m15241iILLl(iEnd), false);
            }
            llI(iStart, iEnd);
        }
    }

    public final char Lil(String str) {
        int i;
        Matcher matcher = f18829lL.matcher(str);
        if (!matcher.find()) {
            return (char) 0;
        }
        char cCharAt = 0;
        for (int i2 = 1; i2 < 10; i2++) {
            int iStart = matcher.start(i2);
            int iEnd = matcher.end(i2);
            if (iStart != iEnd) {
                if (cCharAt != 0) {
                    return (char) 0;
                }
                if (i2 == 1) {
                    i = Integer.parseInt(str.substring(iStart + 2, iEnd), 16);
                } else if (i2 != 2) {
                    cCharAt = "   <> &^~\"".charAt(i2);
                } else {
                    i = Integer.parseInt(str.substring(iStart + 1, iEnd), 10);
                }
                cCharAt = (char) i;
            }
        }
        return cCharAt;
    }

    public void LlLI1(int i) {
        Token tokenLlLI1 = this.f32784IL1Iii.LlLI1(i);
        boolean zM15246LLlI1 = m15246LLlI1(i);
        if (I11li1(tokenLlLI1)) {
            return;
        }
        boolean zM15307LlLLL = this.f32784IL1Iii.m15307LlLLL(i);
        lI11lLL li11lll = this.f32786ILil;
        if (((!li11lll.f33212IIi1II || zM15307LlLLL) && !(li11lll.f19531i && zM15307LlLLL)) || this.f32784IL1Iii.I1I(tokenLlLI1.f32804IL1Iii + 2) == '-' || !m15234ill(tokenLlLI1)) {
            tokenLlLI1.m15295(Ilil(tokenLlLI1, -1));
        } else {
            this.f18839il = tokenLlLI1.m15279Ll1();
            this.f18834L11I = new lLi1LL(this.f18839il, this.f32784IL1Iii);
            m15227L111(this.f32784IL1Iii.m15305L1l(tokenLlLI1), tokenLlLI1.f32804IL1Iii);
            I1I();
        }
        if (this.f32786ILil.f33235IllIli1 && zM15246LLlI1) {
            tokenLlLI1.m15296LLlI1(0);
            tokenLlLI1.m15277LIll(Token.IL1Iii.f32810ILL);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m15229Ll1(int i, int i2) {
        int iM15241iILLl = m15241iILLl(this.f18830ILl);
        int iM15224IIi = m15224IIi(i);
        int i3 = this.f18830ILl + 1;
        int i4 = i - 1;
        int i5 = (i4 - i3) + 1;
        StringBuilder sb = new StringBuilder(i5);
        int[] iArr = new int[i5];
        m15236lIiI(i3, i4, sb, iArr);
        List listLlLI1 = m15223ILl().LlLI1(sb.toString());
        if (listLlLI1 == null) {
            m15233iILLL1(iM15241iILLl, iM15224IIi);
            return;
        }
        List<Token> listM15248 = m15248(i3, listLlLI1, iArr, null);
        Token tokenLlLI1 = this.f18834L11I.LlLI1(iM15241iILLl);
        for (Token token : listM15248) {
            token.LL1IL(token.m15281L11I() + tokenLlLI1.m15281L11I() + tokenLlLI1.ILL());
        }
        ILL(tokenLlLI1, iM15224IIi);
        Token token2 = (Token) listM15248.get(0);
        token2.m15287lIII(token2.m15272ILl() + 1);
        Token token3 = (Token) listM15248.get(listM15248.size() - 1);
        token3.m15282LlLLL(token3.m15286lIiI() + 1);
        this.f18834L11I.LlLI1(iM15224IIi).m15274IL();
        List listSubList = this.f18839il.subList(iM15241iILLl + 1, iM15224IIi);
        listSubList.clear();
        listSubList.addAll(listM15248);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m15230L1l(Token token, int i, int i2) {
        Token token2 = new Token(token.f32804IL1Iii, i2 - 1, token.f32803I1I);
        Token token3 = new Token(i2, token.f32806ILil, token.f32803I1I);
        if (token.llliI()) {
            token2.m15275L11();
        }
        token2.m15287lIII(token.m15272ILl());
        token3.m15282LlLLL(token.m15286lIiI());
        token2.m15296LLlI1(token.ILL());
        token3.m15296LLlI1(token.ILL());
        token2.LL1IL(token.m15281L11I());
        token3.LL1IL(token.m15281L11I());
        token2.m15277LIll(token.LlLI1());
        this.f18839il.set(i, token2);
        this.f18839il.add(i + 1, token3);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List m15231L11I(int i) {
        ArrayList arrayList = new ArrayList();
        Token tokenLlLI1 = this.f32784IL1Iii.LlLI1(i);
        int i2 = i - 1;
        while (i2 >= 0) {
            Token tokenLlLI12 = this.f32784IL1Iii.LlLI1(i2);
            if (this.f32784IL1Iii.Ilil(tokenLlLI12, tokenLlLI1) > 0) {
                break;
            }
            if (tokenLlLI12.f32803I1I == 47) {
                arrayList.add(tokenLlLI12);
            }
            i2--;
            tokenLlLI1 = tokenLlLI12;
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m15232LlLLL(int i, int i2, boolean z) {
        if (z) {
            if (this.f18836lIiI < 0) {
                this.f18836lIiI = i;
                return;
            }
            return;
        }
        int i3 = this.f18836lIiI;
        if (i3 >= 0) {
            int iM15224IIi = m15224IIi(i3);
            int iM15241iILLl = m15241iILLl(i2);
            if (iM15224IIi < iM15241iILLl) {
                m15240lLi1LL(iM15224IIi, iM15241iILLl, true);
            }
            this.f18836lIiI = -1;
        }
    }

    public final void iIi1(Token token, int i) {
        String strM15305L1l = this.f32784IL1Iii.m15305L1l(token);
        List listM15279Ll1 = token.m15279Ll1();
        if (strM15305L1l.startsWith("//$FALL-THROUGH$") || strM15305L1l.startsWith("//$IDENTITY-COMPARISON$")) {
            ((Token) listM15279Ll1.get(1)).m15290lLi1LL();
        }
        if (strM15305L1l.contains("//$IDENTITY-COMPARISON$")) {
            while (i > 0) {
                Token tokenLlLI1 = this.f32784IL1Iii.LlLI1(i - 1);
                if (this.f32784IL1Iii.Ilil(tokenLlLI1, token) > 0) {
                    return;
                }
                token.m15274IL();
                tokenLlLI1.I1I();
                token.m15277LIll(Token.IL1Iii.f18866L11I);
                i--;
                token = tokenLlLI1;
            }
        }
    }

    public final void iIlLiL(int i, int i2, boolean z) {
        if (!this.f32786ILil.f19369IL11L) {
            m15232LlLLL(i, i2, z);
            return;
        }
        LL1IL(i, i2);
        if (z) {
            int iM15224IIi = m15224IIi(i);
            if (iM15224IIi > 1) {
                this.f18834L11I.LlLI1(iM15224IIi).m15287lIII(2);
            }
            if (this.f18830ILl < 0) {
                this.f18830ILl = i2;
                return;
            }
            return;
        }
        if (this.f18830ILl >= 0) {
            int iM15241iILLl = m15241iILLl(i2);
            if (iM15241iILLl < this.f18834L11I.size() - 2) {
                this.f18834L11I.LlLI1(iM15241iILLl).m15282LlLLL(2);
            }
            m15229Ll1(i, i2);
            this.f18830ILl = -1;
            this.f32788Lil = this.f18834L11I.m15302IiL(i, -1, true);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m15233iILLL1(int i, int i2) {
        Token tokenLlLI1 = this.f18834L11I.LlLI1(i);
        int i3 = tokenLlLI1.f32806ILil + 1;
        int i4 = this.f18834L11I.LlLI1(i2 - 1).f32806ILil;
        if (i3 > i4) {
            this.f18839il.subList(i + 1, i2).clear();
            Token tokenLlLI12 = this.f18834L11I.LlLI1(i2);
            if (this.f18834L11I.Ilil(tokenLlLI1, tokenLlLI12) == 0) {
                tokenLlLI1.I1I();
                tokenLlLI12.m15274IL();
                return;
            }
            return;
        }
        List listIlil = Ilil(new Token(i3, i4, 1003), m15226IiL(i));
        Iterator it = listIlil.iterator();
        while (it.hasNext()) {
            ((Token) it.next()).m15273IIi(true);
        }
        ILL(tokenLlLI1, i2);
        List listSubList = this.f18839il.subList(i + 1, i2);
        listSubList.clear();
        listSubList.addAll(listIlil);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final boolean m15234ill(Token token) {
        char c;
        char cI1I;
        boolean[] zArr = this.f18833Ll1;
        if (zArr == null || zArr.length < token.m15283iILLL1()) {
            this.f18833Ll1 = new boolean[token.m15283iILLL1()];
        }
        int i = 1003;
        boolean z = false;
        boolean z2 = token.f32803I1I == 1003;
        Arrays.fill(this.f18833Ll1, 0, token.m15283iILLL1(), !z2);
        boolean z3 = z2 ? this.f32786ILil.f19510ILI : this.f32786ILil.f33327lLIL1;
        ArrayList arrayList = new ArrayList();
        int i2 = token.f32804IL1Iii + 1;
        while (true) {
            c = '*';
            if (i2 >= token.f32806ILil - 1) {
                break;
            }
            int i3 = i2 + 1;
            if (this.f32784IL1Iii.I1I(i3) != '*') {
                break;
            }
            i2 = i3;
        }
        Token token2 = new Token(token.f32804IL1Iii, i2, token.f32803I1I);
        token2.m15298();
        arrayList.add(token2);
        int i4 = token.f32806ILil - 1;
        while (true) {
            int i5 = i4 - 1;
            if (i5 <= i2 || this.f32784IL1Iii.I1I(i5) != '*') {
                break;
            }
            i4--;
        }
        int i6 = i2 + 1;
        int i7 = 0;
        while (i6 <= token.f32806ILil) {
            int i8 = i7;
            int i9 = i6;
            while (true) {
                if (i6 >= i4) {
                    break;
                }
                char cI1I2 = this.f32784IL1Iii.I1I(i6);
                if (cI1I2 == '\r' || cI1I2 == '\n') {
                    i8++;
                    int i10 = i6 + 1;
                    char cI1I3 = this.f32784IL1Iii.I1I(i10);
                    if ((cI1I3 == '\r' || cI1I3 == '\n') && cI1I3 != cI1I2) {
                        i6 = i10;
                    }
                    i9 = i6 + 1;
                } else if (!AbstractC3814LLlI1.m169431(cI1I2)) {
                    while (this.f32784IL1Iii.I1I(i6) == c && i8 > 0) {
                        i6++;
                    }
                    i9 = i6;
                }
                i6++;
                c = '*';
            }
            int i11 = i9;
            i6 = i11;
            i7 = i8;
            while (true) {
                int i12 = token.f32806ILil;
                if (i6 > i12 + 1) {
                    i = 1003;
                    z = false;
                    break;
                }
                if (i6 == i12 + 1 || i6 == i4) {
                    cI1I = 0;
                } else {
                    cI1I = this.f32784IL1Iii.I1I(i6);
                    if (!AbstractC3814LLlI1.m169431(cI1I)) {
                        continue;
                    }
                    i6++;
                    c = '*';
                }
                if (i11 < i6) {
                    Token token3 = new Token(i11, i6 - 1, token.f32803I1I);
                    token3.m15275L11();
                    if (i7 > 0) {
                        if (z3) {
                            i7 = 1;
                        }
                        if (i7 > 1 || !this.f32786ILil.f19496ll) {
                            token3.m15287lIII(i7);
                        }
                    }
                    if (this.f32784IL1Iii.I1I(i11) == '@') {
                        token3.m15277LIll(Token.IL1Iii.f18866L11I);
                        if (token.f32803I1I == 1002 && i7 == 1 && arrayList.size() > 1) {
                            token3.m15287lIII(z3 ? 1 : 2);
                        }
                        if (i7 > 0 && m15245(this.f32784IL1Iii.m15305L1l(token3))) {
                            token3.ILil();
                            this.f32789LlLI1.add(Integer.valueOf(arrayList.size()));
                        }
                    }
                    arrayList.add(token3);
                    i7 = 0;
                }
                if (cI1I == '\r' || cI1I == '\n') {
                    break;
                }
                i11 = i6 == i4 ? i6 : i6 + 1;
                i6++;
                c = '*';
            }
            i = 1003;
            z = false;
            c = '*';
        }
        Token token4 = (Token) arrayList.get(arrayList.size() - 1);
        if (!(token.f32803I1I == i ? this.f32786ILil.f19439iLiLI : this.f32786ILil.f19427iI1L1Ll)) {
            ((Token) arrayList.get(1)).m15274IL();
            token4.m15274IL();
        } else if (this.f32784IL1Iii.Ilil(token2, token4) > 0) {
            token2.IL1Iii();
            token4.ILil();
        }
        token4.LL1IL(1);
        if (arrayList.size() == 2) {
            return z;
        }
        token.m15295(arrayList);
        return true;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m15235l1IIi1(Token token, int i) {
        if (this.f32786ILil.f19465iLI && token.m15272ILl() == 0 && i > 0) {
            token.m15290lLi1LL();
            List listM15279Ll1 = token.m15279Ll1();
            if (listM15279Ll1 != null && !listM15279Ll1.isEmpty()) {
                ((Token) listM15279Ll1.get(0)).m15290lLi1LL();
            }
            Token tokenLlLI1 = this.f32784IL1Iii.LlLI1(i - 1);
            tokenLlLI1.Ilil();
            if (tokenLlLI1.f32806ILil + 1 >= token.f32804IL1Iii) {
                return;
            }
            if (listM15279Ll1 != null && !listM15279Ll1.isEmpty()) {
                listM15279Ll1.add(0, new Token(tokenLlLI1.f32806ILil + 1, token.f32804IL1Iii - 1, 1000));
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Token(tokenLlLI1.f32806ILil + 1, token.f32806ILil, 1001));
            token.m15295(arrayList);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m15236lIiI(int i, int i2, StringBuilder sb, int[] iArr) {
        char cCharAt;
        char cI1I;
        char cI1I2 = this.f18834L11I.I1I(i);
        int i3 = 0;
        if (cI1I2 == '\r' || cI1I2 == '\n') {
            iArr[0] = sb.length() - 1;
            char cI1I3 = this.f18834L11I.I1I(1 + i);
            if ((cI1I3 == '\r' || cI1I3 == '\n') && cI1I3 != cI1I2) {
                iArr[1] = sb.length() - 1;
                i3 = 2;
            } else {
                i3 = 1;
            }
        }
        while (true) {
            int i4 = i3 + i;
            if (i4 > i2) {
                break;
            }
            int i5 = i4;
            while (true) {
                cI1I = this.f18834L11I.I1I(i4);
                if (cI1I != '\r' && cI1I != '\n') {
                    if (!AbstractC3814LLlI1.m169431(cI1I)) {
                        break;
                    }
                } else {
                    sb.append(cI1I);
                    i5 = i4 + 1;
                }
                i4++;
            }
            if (cI1I == '*') {
                int i6 = i4 + 1;
                i5 = this.f18834L11I.I1I(i6) == ' ' ? i4 + 2 : i6;
            }
            int i7 = i5;
            int i8 = i2 + 1;
            for (int i9 = i7; i9 <= i2; i9++) {
                char cI1I4 = this.f18834L11I.I1I(i9);
                if (cI1I4 == '\r' || cI1I4 == '\n') {
                    i8 = i9;
                    break;
                }
            }
            while (i3 + i < i7) {
                iArr[i3] = sb.length() - 1;
                i3++;
            }
            int i10 = -1;
            while (i7 < i8) {
                char cI1I5 = this.f18834L11I.I1I(i7);
                sb.append(cI1I5);
                int i11 = i3 + 1;
                iArr[i3] = sb.length() - 1;
                if (cI1I5 == '&') {
                    i10 = i7;
                } else if (cI1I5 == ';' && i10 >= 0) {
                    int i12 = i7 + 1;
                    char cLil = Lil(this.f18834L11I.I11L().substring(i10, i12));
                    if (cLil != 0) {
                        int i13 = i12 - i10;
                        sb.setLength(sb.length() - i13);
                        sb.append(cLil);
                        for (int i14 = i11 - i13; i14 < i11; i14++) {
                            iArr[i14] = sb.length() - 1;
                        }
                    }
                    i10 = -1;
                }
                i7++;
                i3 = i11;
            }
        }
        while (sb.length() > 0 && ((cCharAt = sb.charAt(sb.length() - 1)) == ' ' || cCharAt == '\t')) {
            sb.deleteCharAt(sb.length() - 1);
        }
        if (sb.length() > 0) {
            char cCharAt2 = sb.charAt(sb.length() - 1);
            if (cCharAt2 == '\r' || cCharAt2 == '\n') {
                sb.deleteCharAt(sb.length() - 1);
                if (sb.length() > 0) {
                    char cCharAt3 = sb.charAt(sb.length() - 1);
                    if ((cCharAt3 == '\r' || cCharAt3 == '\n') && cCharAt3 != cCharAt2) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                }
            }
        }
    }

    public final void llI(int i, int i2) {
        int i3 = this.f18834L11I.LlLI1(0).f32804IL1Iii;
        Arrays.fill(this.f18833Ll1, i - i3, (i2 - i3) + 1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    public final void llliI(C1iIl c1iIl) {
        ?? r2;
        ArrayList<List> arrayList = new ArrayList();
        Iterator it = c1iIl.I1().iterator();
        while (true) {
            r2 = 0;
            if (!it.hasNext()) {
                break;
            }
            IlILil ilILil = (IlILil) it.next();
            String strM17279LlLiLL = ilILil.m17279LlLiLL();
            if (strM17279LlLiLL != null && strM17279LlLiLL.length() > 1) {
                int iM15224IIi = m15224IIi(ilILil.I11li1());
                int iI11li1 = (ilILil.I11li1() + ilILil.m17302ILl()) - 1;
                while (AbstractC3814LLlI1.m169431(this.f18834L11I.I1I(iI11li1))) {
                    iI11li1--;
                }
                int iM15241iILLl = m15241iILLl(iI11li1);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.f18834L11I.LlLI1(iM15224IIi));
                if (!f32778I11L.contains(strM17279LlLiLL) || iM15224IIi == iM15241iILLl) {
                    arrayList2.add(null);
                }
                while (true) {
                    iM15224IIi++;
                    if (iM15224IIi > iM15241iILLl) {
                        break;
                    } else {
                        arrayList2.add(this.f18834L11I.LlLI1(iM15224IIi));
                    }
                }
                arrayList.add(arrayList2);
            }
        }
        lI11lLL li11lll = this.f32786ILil;
        if (li11lll.f19360I11IIi) {
            int iMax = 0;
            int iMax2 = 0;
            for (List list : arrayList) {
                Token token = (Token) list.get(0);
                Token token2 = (Token) list.get(1);
                iMax = Math.max(iMax, this.f32784IL1Iii.iIlLiL(token, 0));
                if (token2 != null) {
                    iMax2 = Math.max(iMax2, this.f32784IL1Iii.iIlLiL(token2, 0));
                }
            }
            int i = iMax + 1;
            int i2 = iMax2 > 0 ? iMax2 + 1 + i : i;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                m15225IL((List) it2.next(), i, i2);
            }
            return;
        }
        if (!li11lll.f19409LL) {
            for (List list2 : arrayList) {
                m15225IL(list2, 0, this.f32786ILil.f19552llI11I ? this.f18834L11I.iIlLiL((Token) list2.get(0), 0) + 1 : 0);
            }
            return;
        }
        int i3 = 0;
        int i4 = 0;
        int iMax3 = 0;
        while (i3 < arrayList.size()) {
            List list3 = (List) arrayList.get(i3);
            ?? M15305L1l = this.f18834L11I.m15305L1l((Token) list3.get(0));
            boolean zEquals = M15305L1l.equals(r2);
            ?? r22 = r2;
            if (!zEquals) {
                while (i4 < i3) {
                    m15225IL((List) arrayList.get(i4), 0, iMax3);
                    i4++;
                }
                i4 = i3;
                iMax3 = 0;
                r22 = M15305L1l;
            }
            int length = M15305L1l.length() + 1;
            if (list3.get(1) != null) {
                length += this.f18834L11I.iIlLiL((Token) list3.get(1), 0) + 1;
            }
            iMax3 = Math.max(iMax3, length);
            i3++;
            r2 = r22;
        }
        while (i4 < arrayList.size()) {
            m15225IL((List) arrayList.get(i4), 0, iMax3);
            i4++;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m15240lLi1LL(int i, int i2, boolean z) {
        Token tokenLlLI1 = this.f18834L11I.LlLI1(i);
        Token tokenLlLI12 = this.f18834L11I.LlLI1(i2);
        List listIlil = Ilil(new Token(tokenLlLI1.f32804IL1Iii, tokenLlLI12.f32806ILil, 1003), m15226IiL(i));
        Iterator it = listIlil.iterator();
        while (it.hasNext()) {
            ((Token) it.next()).m15273IIi(z);
        }
        Token token = (Token) listIlil.get(0);
        if (tokenLlLI1.llliI()) {
            token.m15275L11();
        }
        token.LL1IL(tokenLlLI1.m15281L11I());
        token.m15296LLlI1(tokenLlLI1.ILL());
        token.m15287lIII(tokenLlLI1.m15272ILl());
        token.m15277LIll(tokenLlLI1.LlLI1());
        ((Token) listIlil.get(listIlil.size() - 1)).m15282LlLLL(tokenLlLI12.m15286lIiI());
        int i3 = i2 + 1;
        ILL(tokenLlLI1, i3);
        List listSubList = this.f18839il.subList(i, i3);
        listSubList.clear();
        listSubList.addAll(listIlil);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final int m15241iILLl(int i) {
        int iM15302IiL = this.f18834L11I.m15302IiL(i, -1, true);
        Token tokenLlLI1 = this.f18834L11I.LlLI1(iM15302IiL);
        if (tokenLlLI1.f32806ILil == i) {
            return iM15302IiL;
        }
        m15230L1l(tokenLlLI1, iM15302IiL, i + 1);
        return iM15302IiL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15242il() {
        Token token = this.f18832IiL;
        if (token != null) {
            lLi1LL lli1ll = this.f32784IL1Iii;
            lli1ll.IL1Iii(token, lli1ll.LlLI1(lli1ll.size() - 1));
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m15243lL(IlILil ilILil) {
        lI11lLL li11lll = this.f32786ILil;
        if (li11lll.f33239L1li1 || li11lll.f19369IL11L) {
            Matcher matcher = f32781iIlLiL.matcher(this.f32784IL1Iii.m15315iILLl(ilILil));
            while (matcher.find()) {
                int iStart = matcher.start() + ilILil.I11li1();
                int iEnd = (matcher.end() - 1) + ilILil.I11li1();
                boolean z = matcher.start(1) == matcher.end(1);
                if (this.f32786ILil.f33239L1li1) {
                    int iM15224IIi = m15224IIi(iStart);
                    int iM15241iILLl = m15241iILLl(iEnd);
                    for (int i = iM15224IIi + 1; i <= iM15241iILLl; i++) {
                        Token tokenLlLI1 = this.f18834L11I.LlLI1(i);
                        if (tokenLlLI1.LlLI1() == null) {
                            tokenLlLI1.m15277LIll(Token.IL1Iii.f18867il);
                        }
                    }
                    Matcher matcher2 = f32779I11li1.matcher(matcher.group(8));
                    int i2 = this.f18834L11I.LlLI1(0).f32804IL1Iii;
                    while (matcher2.find()) {
                        this.f18833Ll1[((ilILil.I11li1() + matcher.start(8)) + matcher2.start(1)) - i2] = true;
                    }
                }
                int i3 = 0;
                for (int i4 = 2; i4 <= 7; i4++) {
                    if (matcher.start(i4) < matcher.end(i4)) {
                        i3++;
                    }
                }
                if (i3 == 1) {
                    if (matcher.start(2) < matcher.end(2)) {
                        iIlLiL(iStart, iEnd, z);
                    }
                    if (this.f32786ILil.f33239L1li1 && (!"@param".equals(ilILil.m17279LlLiLL()) || this.f18834L11I.m15302IiL(iStart, -1, false) != this.f18834L11I.m15304Ll1(ilILil, -1) + 1)) {
                        if (matcher.start(3) < matcher.end(3)) {
                            LL1IL(iStart, iEnd);
                        } else if (matcher.start(4) < matcher.end(4)) {
                            m15238lIlii(iStart, iEnd, z);
                        } else if (matcher.start(5) < matcher.end(5)) {
                            m15239llL1ii(iStart, iEnd);
                        } else if (matcher.start(6) < matcher.end(6)) {
                            m15232LlLLL(iStart, iEnd, z);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m15244l(int r9) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.formatter.IL1Iii.m15244l(int):void");
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final boolean m15245(String str) {
        return str.startsWith("@@");
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m15246LLlI1(int i) {
        Token tokenLlLI1;
        int iIlil;
        int iIlil2;
        int i2;
        char cI1I;
        Token tokenLlLI12 = this.f32784IL1Iii.LlLI1(i);
        int i3 = tokenLlLI12.f32804IL1Iii;
        char cI1I2 = i3 > 0 ? this.f32784IL1Iii.I1I(i3 - 1) : (char) 0;
        if (cI1I2 == ' ' || cI1I2 == '\t') {
            tokenLlLI12.m15275L11();
        }
        if (tokenLlLI12.f32806ILil < this.f32784IL1Iii.llliI() - 1 && ((cI1I = this.f32784IL1Iii.I1I(tokenLlLI12.f32806ILil + 1)) == ' ' || cI1I == '\t')) {
            tokenLlLI12.m15298();
        }
        Token tokenLlLI13 = null;
        if (i > 0) {
            tokenLlLI1 = this.f32784IL1Iii.LlLI1(i - 1);
            iIlil = this.f32784IL1Iii.Ilil(tokenLlLI1, tokenLlLI12);
            if (iIlil > 0) {
                tokenLlLI12.ILil();
                tokenLlLI12.m15290lLi1LL();
            }
        } else {
            tokenLlLI1 = null;
            iIlil = 2;
        }
        if (i < this.f32784IL1Iii.size() - 1) {
            tokenLlLI13 = this.f32784IL1Iii.LlLI1(i + 1);
            iIlil2 = this.f32784IL1Iii.Ilil(tokenLlLI12, tokenLlLI13);
            if (iIlil2 > 0) {
                tokenLlLI12.IL1Iii();
            }
        } else {
            iIlil2 = 2;
        }
        if (iIlil > 1 || !((i2 = tokenLlLI1.f32803I1I) == 1001 || i2 == 1002)) {
            int i4 = i + 2;
            while (iIlil2 <= 1 && i4 < this.f32784IL1Iii.size()) {
                int i5 = tokenLlLI13.f32803I1I;
                if (i5 != 1001 && i5 != 1002) {
                    break;
                }
                int i6 = i4 + 1;
                Token tokenLlLI14 = this.f32784IL1Iii.LlLI1(i4);
                iIlil2 = this.f32784IL1Iii.Ilil(tokenLlLI13, tokenLlLI14);
                tokenLlLI13 = tokenLlLI14;
                i4 = i6;
            }
            if (iIlil >= iIlil2 || tokenLlLI1 == null) {
                if (iIlil2 < 2 && iIlil2 <= iIlil && tokenLlLI13 != null && tokenLlLI13.f32803I1I != 87 && (tokenLlLI13.m15293lL() || tokenLlLI13.m15272ILl() >= 2 || iIlil < 2)) {
                    tokenLlLI12.m15287lIII(tokenLlLI13.m15272ILl());
                    tokenLlLI12.m15291iILLl(tokenLlLI13.m15293lL());
                    tokenLlLI13.m15274IL();
                    tokenLlLI13.m15291iILLl(true);
                }
            } else if (tokenLlLI1.I11li1() || tokenLlLI1.m15286lIiI() >= 2 || iIlil2 < 2) {
                tokenLlLI12.m15282LlLLL(tokenLlLI1.m15286lIiI());
                tokenLlLI12.m15280L1l(tokenLlLI1.I11li1());
                tokenLlLI1.I1I();
                tokenLlLI1.m15280L1l(true);
            }
        } else if (tokenLlLI1.LlLI1() != Token.IL1Iii.f32810ILL) {
            tokenLlLI12.m15277LIll(tokenLlLI1.LlLI1());
        }
        return cI1I2 == '\r' || cI1I2 == '\n' || tokenLlLI12.f32804IL1Iii == 0;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final List m15248(int i, List list, int[] iArr, HashMap map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int iM15286lIiI = 0;
        while (it.hasNext()) {
            Token token = (Token) it.next();
            int iBinarySearch = Arrays.binarySearch(iArr, token.f32804IL1Iii);
            while (iBinarySearch > 0 && iArr[iBinarySearch - 1] == token.f32804IL1Iii) {
                iBinarySearch--;
            }
            int iBinarySearch2 = Arrays.binarySearch(iArr, token.f32806ILil);
            while (true) {
                int i2 = iBinarySearch2 + 1;
                if (i2 >= iArr.length || iArr[i2] != token.f32806ILil) {
                    break;
                }
                iBinarySearch2 = i2;
            }
            Token token2 = new Token(token, iBinarySearch + i, iBinarySearch2 + i, token.f32803I1I);
            if (token2.LlLI1() == null) {
                token2.m15277LIll(Token.IL1Iii.f18866L11I);
            }
            if (token.m15289llL1ii()) {
                if (map == null) {
                    map = new HashMap();
                }
                Token token3 = (Token) map.get(token.Lil());
                if (token3 != null) {
                    token3.llI(token2);
                    token2.llI(token3);
                } else {
                    map.put(token, token2);
                }
            }
            int iMax = Math.max(iM15286lIiI, token.m15272ILl());
            List listM15279Ll1 = token.m15279Ll1();
            if (listM15279Ll1 != null && !listM15279Ll1.isEmpty()) {
                token2.m15295(m15248(i, listM15279Ll1, iArr, map));
            }
            token2.m15287lIII(iMax);
            token2.m15273IIi(true);
            arrayList.add(token2);
            iM15286lIiI = token.m15286lIiI();
        }
        ((Token) arrayList.get(arrayList.size() - 1)).m15282LlLLL(iM15286lIiI);
        return arrayList;
    }

    public IL1Iii(lLi1LL lli1ll, lI11lLL li11lll, String str) {
        String str2;
        this.f32784IL1Iii = lli1ll;
        this.f32786ILil = li11lll;
        this.f32783I1I = str;
        char[] cArr = li11lll.f33249LIiiILi;
        if (cArr != null) {
            str2 = new String(cArr);
        } else {
            str2 = null;
        }
        this.f18831IL = str2;
        char[] cArr2 = li11lll.f33325lIlIl;
        this.f32787Ilil = cArr2 != null ? new String(cArr2) : null;
    }

    public static /* synthetic */ boolean IL1Iii(IlILil ilILil) {
        if (!ilILil.m17278I() && ilILil.m17279LlLiLL() != null && ilILil.m17279LlLiLL().length() > 1) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ Integer ILil(IL1Iii iL1Iii, IlILil ilILil) {
        iL1Iii.getClass();
        return Integer.valueOf(iL1Iii.m15224IIi(ilILil.I11li1()));
    }

    public final void I11L(C1iIl c1iIl) {
        String strM15309l1IIi1;
        List list = (List) c1iIl.I1().stream().filter(new Predicate() { // from class: 丨IlL丨.IL1Iii
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return org.greenrobot.eclipse.jdt.internal.formatter.IL1Iii.IL1Iii((IlILil) obj);
            }
        }).map(new Function() { // from class: 丨IlL丨.ILil
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IL1Iii.ILil(this.f33168IL1Iii, (IlILil) obj);
            }
        }).collect(Collectors.toList());
        list.addAll(this.f32789LlLI1);
        Collections.sort(list);
        int i = 1;
        if (!list.isEmpty()) {
            int iIntValue = ((Integer) list.get(0)).intValue();
            strM15309l1IIi1 = this.f18834L11I.m15309l1IIi1(iIntValue);
            if (this.f32786ILil.f19509IL1iLI && iIntValue > 1) {
                this.f18834L11I.LlLI1(iIntValue).m15287lIII(2);
            }
        } else {
            strM15309l1IIi1 = null;
        }
        if (this.f32786ILil.f19549li1Ii1i) {
            while (i < list.size()) {
                Token tokenLlLI1 = this.f18834L11I.LlLI1(((Integer) list.get(i)).intValue());
                String strM15305L1l = this.f32784IL1Iii.m15305L1l(tokenLlLI1);
                if (!strM15309l1IIi1.equals(strM15305L1l) && (!m15245(strM15309l1IIi1) || !m15245(strM15305L1l))) {
                    tokenLlLI1.m15287lIII(2);
                }
                i++;
                strM15309l1IIi1 = strM15305L1l;
            }
        }
    }

    public final void LL1IL(int i, int i2) {
        int i3;
        int iM15224IIi = m15224IIi(i);
        if (iM15224IIi > 1 && this.f32788Lil == (i3 = iM15224IIi - 1)) {
            Token tokenLlLI1 = this.f18834L11I.LlLI1(i3);
            tokenLlLI1.I1I();
            tokenLlLI1.IL1Iii();
        }
        m15238lIlii(i, i2, true);
        m15239llL1ii(i, i2);
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(IlILil ilILil) {
        String strM17279LlLiLL = ilILil.m17279LlLiLL();
        if (strM17279LlLiLL != null && strM17279LlLiLL.length() > 1) {
            if ("@see".equals(strM17279LlLiLL)) {
                m15227L111(this.f32784IL1Iii.m15315iILLl(ilILil), ilILil.I11li1());
                return;
            }
            return;
        }
        m15243lL(ilILil);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m15237lIII(AbstractC3824IiL abstractC3824IiL) {
        AbstractC3824IiL abstractC3824IiLM17318lIlii = abstractC3824IiL.m17318lIlii();
        if ((abstractC3824IiLM17318lIlii instanceof IlILil) && ((IlILil) abstractC3824IiLM17318lIlii).m17278I()) {
            int iM15241iILLl = m15241iILLl((abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl()) - 1);
            lLi1LL lli1ll = this.f18834L11I;
            int i = iM15241iILLl + 1;
            if (lli1ll.I1I(lli1ll.LlLI1(i).f32804IL1Iii) == '}') {
                iM15241iILLl = i;
            }
            for (int iM15224IIi = m15224IIi(abstractC3824IiL.I11li1()); iM15224IIi <= iM15241iILLl; iM15224IIi++) {
                this.f18834L11I.LlLI1(iM15224IIi).m15277LIll(Token.IL1Iii.f18866L11I);
            }
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m15238lIlii(int i, int i2, boolean z) {
        int iM15224IIi = m15224IIi(i);
        int iM15241iILLl = m15241iILLl(i2);
        Token tokenLlLI1 = this.f18834L11I.LlLI1(iM15224IIi);
        tokenLlLI1.m15277LIll(null);
        if (z) {
            tokenLlLI1.ILil();
            this.f18834L11I.LlLI1(iM15241iILLl + 1).m15290lLi1LL();
        } else {
            tokenLlLI1.m15290lLi1LL();
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m15239llL1ii(int i, int i2) {
        this.f18834L11I.LlLI1(m15241iILLl(i2)).IL1Iii();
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
    public boolean visit(C3837lIII c3837lIII) {
        LlLI1(this.f32784IL1Iii.m15304Ll1(c3837lIII, 1002));
        return true;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m152471(Token token, int i) {
        List listM15231L11I = m15231L11I(i);
        if (!listM15231L11I.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Matcher matcher = f18828lIlii.matcher(this.f32784IL1Iii.m15305L1l(token));
            boolean z = false;
            int iEnd = 0;
            while (matcher.find()) {
                int i2 = Integer.parseInt(matcher.group(1));
                if (i2 > 0 && i2 <= listM15231L11I.size()) {
                    if (matcher.start() > iEnd) {
                        int i3 = token.f32804IL1Iii;
                        arrayList.add(new Token(iEnd + i3, (i3 + matcher.start()) - 1, 1001));
                    }
                    Token token2 = new Token(token.f32804IL1Iii + matcher.start(), (token.f32804IL1Iii + matcher.end()) - 1, 1001);
                    int i4 = i2 - 1;
                    ((Token) listM15231L11I.get(i4)).llI(token2);
                    token2.llI((Token) listM15231L11I.get(i4));
                    arrayList.add(token2);
                    iEnd = matcher.end();
                    z = true;
                }
            }
            if (z) {
                token.m15295(arrayList);
                if (token.f32804IL1Iii + iEnd <= token.f32806ILil) {
                    arrayList.add(new Token(token.f32804IL1Iii + iEnd, token.f32806ILil, 1001));
                }
            }
        }
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C1iIl c1iIl) {
        this.f18836lIiI = -1;
        this.f18830ILl = -1;
        this.f32788Lil = -1;
        this.f32789LlLI1.clear();
        this.f18834L11I = null;
        int iM15304Ll1 = this.f32784IL1Iii.m15304Ll1(c1iIl, 1003);
        Token tokenLlLI1 = this.f32784IL1Iii.LlLI1(iM15304Ll1);
        if (c1iIl.m17318lIlii() == null) {
            m15246LLlI1(iM15304Ll1);
        }
        if (iM15304Ll1 < this.f32784IL1Iii.size() - 1) {
            tokenLlLI1.IL1Iii();
        }
        if (I11li1(tokenLlLI1)) {
            return false;
        }
        boolean zM15307LlLLL = this.f32784IL1Iii.m15307LlLLL(iM15304Ll1);
        lI11lLL li11lll = this.f32786ILil;
        if (((li11lll.f19543ili && !zM15307LlLLL) || (li11lll.f19531i && zM15307LlLLL)) && m15234ill(tokenLlLI1)) {
            this.f18839il = tokenLlLI1.m15279Ll1();
            this.f32785ILL = this.f32784IL1Iii.llI(tokenLlLI1.ILL(), true);
            this.f18834L11I = new lLi1LL(tokenLlLI1.m15279Ll1(), this.f32784IL1Iii);
            llliI(c1iIl);
            I11L(c1iIl);
            return true;
        }
        tokenLlLI1.m15295(Ilil(tokenLlLI1, -1));
        return false;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IlILil ilILil) {
        String strM17279LlLiLL = ilILil.m17279LlLiLL();
        if (strM17279LlLiLL == null || strM17279LlLiLL.length() <= 1) {
            return true;
        }
        int iM15224IIi = m15224IIi(ilILil.I11li1());
        int iI11li1 = (ilILil.I11li1() + ilILil.m17302ILl()) - 1;
        while (AbstractC3814LLlI1.m169431(this.f18834L11I.I1I(iI11li1))) {
            iI11li1--;
        }
        int iM15241iILLl = m15241iILLl(iI11li1);
        this.f18834L11I.LlLI1(iM15224IIi + 1).m15277LIll(Token.IL1Iii.f18866L11I);
        if (ilILil.m17318lIlii() instanceof C1iIl) {
            Token tokenLlLI1 = this.f18834L11I.LlLI1(iM15224IIi);
            if (iM15224IIi > 1) {
                tokenLlLI1.ILil();
            }
            m15243lL(ilILil);
        }
        if (ilILil.m17278I() && f32782llliI.contains(strM17279LlLiLL) && iM15224IIi < iM15241iILLl) {
            m15240lLi1LL(iM15224IIi, iM15241iILLl, false);
        }
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3846ili c3846ili) {
        m15237lIII(c3846ili);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(IillIi iillIi) {
        m15237lIII(iillIi);
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public boolean visit(C3842L c3842l) {
        m15237lIII(c3842l);
        return false;
    }
}
