package org.greenrobot.eclipse.jdt.internal.formatter;

import iI11.I11li1;
import iI11.LlLI1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import p210IlL.ii1;
import p210IlL.lI11lLL;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.formatter.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL extends ii1 {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f32796I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f32797I11li1;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final String f32798ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final StringBuilder f18849ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final List f32799Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final List f32800LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public lLi1LL f18850Ll1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public IL f32801iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final IL f32802iIlLiL;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final lI11lLL f18851lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f18852lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final List f18853llL1ii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f18854lL;

    public IL(String str, List list, lLi1LL lli1ll, lI11lLL li11lll) {
        this.f32799Lil = new ArrayList();
        this.f32800LlLI1 = new ArrayList();
        this.f18852lIlii = 0;
        this.f32798ILL = str;
        this.f18850Ll1 = lli1ll;
        this.f18851lIiI = li11lll;
        this.f18853llL1ii = m15262Ll1(list);
        this.f32797I11li1 = li11lll.f19395L11 ? 2 : li11lll.f33294iL;
        this.f18854lL = str.length();
        this.f32802iIlLiL = null;
        this.f18849ILl = new StringBuilder();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m15261ILl(StringBuilder sb, int i, int i2, int i3, int i4) {
        int i5;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    throw new IllegalStateException("Unrecognized tab char: " + i);
                }
                if (i2 > 0) {
                    i5 = i3 / i2;
                    i4 += i3 % i2;
                }
            }
            i4 += i3;
            i5 = 0;
        } else if (i2 > 0) {
            i5 = i3 / i2;
            if (i3 % i2 > 0) {
                i5++;
            }
        } else {
            i5 = 0;
        }
        int i6 = i4 + i5;
        char[] cArr = new char[i6];
        Arrays.fill(cArr, 0, i5, '\t');
        Arrays.fill(cArr, i5, i6, ' ');
        sb.append(cArr);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final String m15264lIiI(String str, int i, boolean z, int i2) {
        char cCharAt;
        int length = z ? 0 : str.length() - 1;
        int i3 = z ? 1 : -1;
        int i4 = 0;
        while (length >= 0 && length < str.length()) {
            char cCharAt2 = str.charAt(length);
            if (cCharAt2 == '\r' || cCharAt2 == '\n') {
                if (i4 >= i) {
                    break;
                }
                i4++;
                int i5 = length + i3;
                if (i5 >= 0 && i5 < str.length() && (((cCharAt = str.charAt(i5)) == '\r' || cCharAt == '\n') && cCharAt != cCharAt2)) {
                    length = i5;
                }
            }
            length += i3;
        }
        String strSubstring = z ? str.substring(0, length) : str.substring(length + 1);
        int length2 = z ? strSubstring.length() - 1 : 0;
        while (length2 >= 0 && length2 < strSubstring.length() && i2 >= 0 && i2 < this.f32798ILL.length()) {
            char cCharAt3 = strSubstring.charAt(length2);
            char cCharAt4 = this.f32798ILL.charAt(i2);
            if (cCharAt3 == cCharAt4 && (cCharAt3 == ' ' || cCharAt3 == '\t')) {
                length2 -= i3;
                i2 += i3;
            } else if (cCharAt3 == '\t' && cCharAt4 == ' ') {
                int i6 = 0;
                while (true) {
                    int i7 = this.f18851lIiI.f19373Ii11I1;
                    if (i6 >= i7) {
                        length2 -= i3;
                        break;
                    }
                    i2 += i3;
                    if (i6 >= i7 - 1 || (i2 >= 0 && i2 < this.f32798ILL.length() && this.f32798ILL.charAt(i2) == ' ')) {
                        i6++;
                    }
                }
            } else {
                if (cCharAt4 != '\t' || cCharAt3 != ' ') {
                    break;
                }
                int i8 = 0;
                while (true) {
                    int i9 = this.f18851lIiI.f19373Ii11I1;
                    if (i8 >= i9) {
                        break;
                    }
                    length2 -= i3;
                    if (i8 >= i9 - 1 || (length2 >= 0 && length2 < strSubstring.length() && strSubstring.charAt(length2) == ' ')) {
                        i8++;
                    }
                }
            }
        }
        return z ? strSubstring.substring(0, length2 + 1) : strSubstring.substring(length2);
    }

    public final boolean llliI(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!AbstractC3814LLlI1.m169431(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public final void I11L(Token token, int i) {
        iIi1(token.f32804IL1Iii);
        if (this.f32801iIi1 == null) {
            this.f32801iIi1 = new IL(this);
        }
        this.f32801iIi1.m15263LlLLL(token, i);
        this.f32800LlLI1.addAll(this.f32801iIi1.f32800LlLI1);
        this.f32801iIi1.f32800LlLI1.clear();
        this.f33183IL1Iii = this.f32801iIi1.f18854lL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final List m15262Ll1(List list) {
        int i;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        I11li1 i11li1 = null;
        while (it.hasNext()) {
            LlLI1 llLI1 = (LlLI1) it.next();
            int offset = llLI1.getOffset();
            int length = (llLI1.getLength() + offset) - 1;
            int i2 = this.f18850Ll1.LlLI1(0).f32804IL1Iii;
            if (offset > i2) {
                lLi1LL lli1ll = this.f18850Ll1;
                Token tokenLlLI1 = lli1ll.LlLI1(lli1ll.m15302IiL(offset, -1, false));
                int i3 = tokenLlLI1.f32803I1I;
                if ((i3 == 1002 || i3 == 1003) && offset <= tokenLlLI1.f32806ILil) {
                    offset = tokenLlLI1.f32804IL1Iii;
                }
            }
            if (length > offset && length > i2) {
                lLi1LL lli1ll2 = this.f18850Ll1;
                Token tokenLlLI12 = lli1ll2.LlLI1(lli1ll2.m15302IiL(length, -1, false));
                int i4 = tokenLlLI12.f32803I1I;
                if ((i4 == 1002 || i4 == 1003) && length < (i = tokenLlLI12.f32806ILil)) {
                    length = i;
                }
            }
            if (i11li1 != null && i11li1.getOffset() + i11li1.getLength() >= offset) {
                arrayList.remove(arrayList.size() - 1);
                offset = i11li1.getOffset();
            }
            int i5 = length + 1;
            if (i5 == this.f32798ILL.length()) {
                length = i5;
            }
            i11li1 = new I11li1(offset, (length - offset) + 1);
            arrayList.add(i11li1);
        }
        return arrayList;
    }

    public final void iIi1(int i) {
        String string = this.f18849ILl.toString();
        boolean z = this.f32798ILL.startsWith(string, this.f33183IL1Iii) && this.f33183IL1Iii + string.length() == i;
        while (!z && this.f18852lIlii < this.f18853llL1ii.size()) {
            LlLI1 llLI1 = (LlLI1) this.f18853llL1ii.get(this.f18852lIlii);
            if (i < llLI1.getOffset()) {
                break;
            }
            int offset = llLI1.getOffset() + llLI1.getLength();
            if (this.f33183IL1Iii >= offset) {
                this.f18852lIlii++;
            } else {
                if (this.f18852lIlii == this.f18853llL1ii.size() - 1 || ((LlLI1) this.f18853llL1ii.get(this.f18852lIlii + 1)).getOffset() > i) {
                    this.f32800LlLI1.add(I11li1(this.f33183IL1Iii, i, string, llLI1));
                    break;
                }
                LlLI1 llLI12 = (LlLI1) this.f18853llL1ii.get(this.f18852lIlii + 1);
                int i2 = Integer.MAX_VALUE;
                int i3 = 0;
                for (int i4 = 0; i4 < string.length(); i4++) {
                    p233L1.IL ilI11li1 = I11li1(this.f33183IL1Iii, offset, string.substring(0, i4), llLI1);
                    p233L1.IL ilI11li12 = I11li1(offset, i, string.substring(i4), llLI12);
                    int iIIi1 = ilI11li1.iIi1() + ilI11li1.m15825L11().length() + ilI11li12.iIi1() + ilI11li12.m15825L11().length();
                    if (iIIi1 < i2) {
                        i3 = i4;
                        i2 = iIIi1;
                    }
                }
                this.f32800LlLI1.add(I11li1(this.f33183IL1Iii, offset, string.substring(0, i3), llLI1));
                string = string.substring(i3);
                this.f33183IL1Iii = offset;
            }
        }
        this.f18849ILl.setLength(0);
        this.f33183IL1Iii = i;
    }

    public List iIlLiL() {
        return this.f32800LlLI1;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m15266llL1ii(Token token, boolean z) {
        IL il2 = this.f32802iIlLiL;
        if (il2 == null) {
            this.f18849ILl.append(this.f18851lIiI.f19483liiIi);
            return;
        }
        boolean z2 = token != null && token.f32803I1I == 48;
        il2.f33183IL1Iii = this.f33183IL1Iii;
        il2.m15266llL1ii(null, false);
        if (!z2 || !z || this.f18851lIiI.f19399LIIlL) {
            IL il3 = this.f32802iIlLiL;
            il3.LlLI1(il3.f18850Ll1.LlLI1(this.f32796I11L), this.f32796I11L);
        }
        this.f33183IL1Iii = this.f32802iIlLiL.f33183IL1Iii;
        if (z2) {
            return;
        }
        if (token == null || token.f32803I1I != 0) {
            if (m15665IL() != null || z) {
                int i = token != null ? token.f32804IL1Iii : this.f18854lL;
                int i2 = this.f33183IL1Iii;
                while (i2 < i) {
                    char cCharAt = this.f32798ILL.charAt(i2);
                    if (cCharAt == '*') {
                        this.f18849ILl.append(' ');
                        iIi1(i2);
                        do {
                            i2++;
                            if (i2 >= this.f18854lL) {
                                break;
                            }
                        } while (this.f32798ILL.charAt(i2) == '*');
                        this.f33183IL1Iii = i2;
                        char cCharAt2 = this.f32798ILL.charAt(i2);
                        if ((cCharAt2 == '\r' || cCharAt2 == '\n') && z) {
                            return;
                        }
                        this.f18849ILl.append(' ');
                        return;
                    }
                    if (!AbstractC3814LLlI1.m169431(cCharAt)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                this.f18849ILl.append(" * ");
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m15268l(Token token) {
        if (token.f32803I1I == 1001) {
            m15267lL(token, this.f18850Ll1.m15318l(token));
        } else {
            I11L(token, this.f18850Ll1.m15318l(token));
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m152691(int i) {
        this.f32797I11li1 = i;
    }

    public final p233L1.IL I11li1(int i, int i2, String str, LlLI1 llLI1) {
        int offset = llLI1.getOffset() + llLI1.getLength();
        if (i < llLI1.getOffset() && offset < i2) {
            if (this.f18850Ll1.m15301IL(this.f32798ILL, i, llLI1.getOffset()) + this.f18850Ll1.m15301IL(this.f32798ILL, offset, i2) > this.f18850Ll1.m15301IL(str, 0, str.length())) {
                i = llLI1.getOffset();
                str = "";
                i2 = offset;
            }
        }
        if (llLI1.getOffset() > i && llliI(str)) {
            str = m15264lIiI(str, this.f18850Ll1.m15301IL(str, 0, str.length()) - this.f18850Ll1.m15301IL(this.f32798ILL, i, llLI1.getOffset()), false, llLI1.getOffset() - 1);
            i = llLI1.getOffset();
        }
        if (offset < i2 && llliI(str)) {
            str = m15264lIiI(str, this.f18850Ll1.m15301IL(str, 0, str.length()) - this.f18850Ll1.m15301IL(this.f32798ILL, offset, i2), true, offset);
        } else {
            offset = i2;
        }
        return new p233L1.IL(i, offset - i, str);
    }

    public final boolean Lil(Token token, int i) {
        int iIIlLiL;
        boolean z;
        int iM15281L11I = token.m15281L11I();
        int i2 = this.f32797I11li1;
        if (iM15281L11I == 0 && I1I() == 0 && this.f32802iIlLiL != null) {
            iM15281L11I = token.ILL();
            token.LL1IL(iM15281L11I);
            i2 = 2;
        }
        if (iM15281L11I == 0) {
            return false;
        }
        if (I1I() > 0) {
            if (this.f32802iIlLiL == null) {
                lLi1LL lli1ll = this.f18850Ll1;
                int iILL = token.ILL();
                if (token.LlLI1() != null) {
                    z = true;
                } else {
                    z = false;
                }
                iIIlLiL = lli1ll.llI(iILL, z);
            } else {
                iIIlLiL = 0;
            }
        } else {
            int i3 = i - 1;
            int iM15317lL = this.f18850Ll1.m15317lL(i3);
            lLi1LL lli1ll2 = this.f18850Ll1;
            iIIlLiL = iM15317lL + lli1ll2.iIlLiL(lli1ll2.LlLI1(i3), iM15317lL);
        }
        if (iIIlLiL >= iM15281L11I) {
            return false;
        }
        int i4 = this.f18851lIiI.f19373Ii11I1;
        if (i2 != 1) {
            if (i2 == 2) {
                while (true) {
                    int i5 = iIIlLiL + 1;
                    if (iIIlLiL >= iM15281L11I) {
                        break;
                    }
                    this.f18849ILl.append(' ');
                    iIIlLiL = i5;
                }
            } else if (i2 == 4) {
                while (i4 > 0) {
                    int i6 = iIIlLiL % i4;
                    if ((iIIlLiL + i4) - i6 > iM15281L11I) {
                        break;
                    }
                    this.f18849ILl.append('\t');
                    iIIlLiL += i4 - i6;
                }
                while (true) {
                    int i7 = iIIlLiL + 1;
                    if (iIIlLiL >= iM15281L11I) {
                        break;
                    }
                    this.f18849ILl.append(' ');
                    iIIlLiL = i7;
                }
            } else {
                throw new IllegalStateException("Unrecognized align char: " + i2);
            }
        } else {
            while (iIIlLiL < iM15281L11I && i4 > 0) {
                this.f18849ILl.append('\t');
                iIIlLiL += i4 - (iIIlLiL % i4);
            }
        }
        return true;
    }

    public final void LlLI1(Token token, int i) {
        int iILL = token.ILL();
        if (IL1Iii() != null && IL1Iii() != token) {
            iILL += IL1Iii().m15292il();
        }
        lI11lLL li11lll = this.f18851lIiI;
        int iILL2 = 0;
        if (li11lll.f33330li1 && li11lll.f33294iL != 2) {
            Token.IL1Iii iL1IiiLlLI1 = token.LlLI1();
            IL il2 = this.f32801iIi1;
            if (il2 != null && il2.f32796I11L == i) {
                lLi1LL lli1ll = this.f18850Ll1;
                Token tokenLlLI1 = lli1ll.LlLI1(lli1ll.m15314lLi1LL(i));
                iILL2 = token.ILL() - tokenLlLI1.ILL();
                iL1IiiLlLI1 = tokenLlLI1.LlLI1();
                token = tokenLlLI1;
            }
            while (iL1IiiLlLI1 != null) {
                lLi1LL lli1ll2 = this.f18850Ll1;
                Token tokenLlLI12 = lli1ll2.LlLI1(lli1ll2.m15314lLi1LL(iL1IiiLlLI1.f32813ILil));
                if (iL1IiiLlLI1.f32812IL1Iii != Token.WrapMode.BLOCK_INDENT) {
                    iILL2 += token.ILL() - tokenLlLI12.ILL();
                }
                if (iL1IiiLlLI1 == tokenLlLI12.LlLI1()) {
                    break;
                }
                iL1IiiLlLI1 = tokenLlLI12.LlLI1();
                token = tokenLlLI12;
            }
        }
        StringBuilder sb = this.f18849ILl;
        lI11lLL li11lll2 = this.f18851lIiI;
        m15261ILl(sb, li11lll2.f33294iL, li11lll2.f19373Ii11I1, iILL - iILL2, iILL2);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m15263LlLLL(Token token, int i) {
        List listM15279Ll1 = token.m15279Ll1();
        this.f18850Ll1 = new lLi1LL(listM15279Ll1, this.f32802iIlLiL.f18850Ll1);
        this.f33183IL1Iii = token.f32804IL1Iii;
        this.f18854lL = token.f32806ILil + 1;
        this.f32796I11L = i;
        ILL(listM15279Ll1, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15265lIlii(org.greenrobot.eclipse.jdt.internal.formatter.Token r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.I1I()
            if (r0 <= 0) goto L6a
            java.util.List r0 = r5.f32799Lil
            r0.clear()
            int r0 = r5.I1I()
            r1 = 0
            r2 = 1
            if (r0 <= r2) goto L60
            丨IlL丨.lI11lLL r0 = r5.f18851lIiI
            boolean r0 = r0.f19399LIIlL
            if (r0 == 0) goto L4c
            int r0 = r6.f32803I1I
            if (r0 == 0) goto L4c
            if (r7 != 0) goto L21
        L1f:
            r0 = r6
            goto L4d
        L21:
            org.greenrobot.eclipse.jdt.internal.formatter.Token$IL1Iii r0 = r6.LlLI1()
            if (r0 == 0) goto L33
            org.greenrobot.eclipse.jdt.internal.formatter.Token$IL1Iii r0 = r6.LlLI1()
            org.greenrobot.eclipse.jdt.internal.formatter.Token$WrapMode r0 = r0.f32812IL1Iii
            org.greenrobot.eclipse.jdt.internal.formatter.Token$WrapMode r3 = org.greenrobot.eclipse.jdt.internal.formatter.Token.WrapMode.BLOCK_INDENT
            if (r0 != r3) goto L33
            r0 = r2
            goto L34
        L33:
            r0 = r1
        L34:
            org.greenrobot.eclipse.jdt.internal.formatter.l丨Li1LL r3 = r5.f18850Ll1
            int r4 = r7 + (-1)
            r0 = r0 ^ r2
            int r0 = r3.m15308iILLL1(r4, r2, r0)
            org.greenrobot.eclipse.jdt.internal.formatter.Token r0 = r3.LlLI1(r0)
            int r3 = r6.ILL()
            int r4 = r0.ILL()
            if (r3 <= r4) goto L4d
            goto L1f
        L4c:
            r0 = 0
        L4d:
            r3 = r2
        L4e:
            int r4 = r5.I1I()
            if (r3 < r4) goto L55
            goto L60
        L55:
            r5.m15266llL1ii(r6, r2)
            if (r0 == 0) goto L5d
            r5.LlLI1(r0, r7)
        L5d:
            int r3 = r3 + 1
            goto L4e
        L60:
            r5.m15266llL1ii(r6, r1)
            r5.Lil(r6, r7)
            r5.LlLI1(r6, r7)
            return
        L6a:
            if (r7 != 0) goto L74
            org.greenrobot.eclipse.jdt.internal.formatter.I丨L r0 = r5.f32802iIlLiL
            if (r0 != 0) goto L74
            r5.LlLI1(r6, r7)
            return
        L74:
            boolean r6 = r5.Lil(r6, r7)
            if (r6 != 0) goto L87
            boolean r6 = r5.m15666IiL()
            if (r6 == 0) goto L87
            java.lang.StringBuilder r6 = r5.f18849ILl
            r7 = 32
            r6.append(r7)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.formatter.IL.m15265lIlii(org.greenrobot.eclipse.jdt.internal.formatter.Token, int):void");
    }

    @Override // p210IlL.ii1
    /* JADX INFO: renamed from: 丨il */
    public boolean mo13569il(Token token, int i) {
        boolean z;
        m15265lIlii(token, i);
        List listM15279Ll1 = token.m15279Ll1();
        if (token.f32803I1I == 1001) {
            m15267lL(token, i);
        } else if (listM15279Ll1 != null && !listM15279Ll1.isEmpty()) {
            I11L(token, i);
        } else {
            iIi1(token.f32804IL1Iii);
            if (token.m15294l()) {
                this.f18849ILl.append(this.f18850Ll1.m15305L1l(token));
                iIi1(token.f32806ILil + 1);
            } else {
                this.f33183IL1Iii = token.f32806ILil + 1;
            }
        }
        if (token.f32803I1I == 47) {
            this.f32799Lil.add(token);
        }
        if (m15665IL() == null) {
            int i2 = 0;
            while (i2 < token.m15286lIiI()) {
                i2++;
                if (i2 == token.m15286lIiI()) {
                    z = true;
                } else {
                    z = false;
                }
                m15266llL1ii(null, z);
            }
            char cCharAt = this.f32798ILL.charAt(this.f18854lL - 1);
            if (token.m15286lIiI() == 0 && (cCharAt == '\r' || cCharAt == '\n')) {
                m15266llL1ii(null, false);
            }
            iIi1(this.f18854lL);
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m15267lL(Token token, int i) {
        List listM15279Ll1 = token.m15279Ll1();
        if (listM15279Ll1 == null) {
            iIi1(token.f32804IL1Iii);
            this.f33183IL1Iii = token.f32806ILil + 1;
            return;
        }
        if (((Token) listM15279Ll1.get(0)).f32803I1I == 1000) {
            iIi1(((Token) listM15279Ll1.get(0)).f32804IL1Iii);
        } else {
            iIi1(token.f32804IL1Iii);
        }
        for (int i2 = 0; i2 < listM15279Ll1.size(); i2++) {
            Token token2 = (Token) listM15279Ll1.get(i2);
            if (token2.m15272ILl() > 0) {
                m15266llL1ii(token2, false);
                if (this.f32802iIlLiL != null) {
                    Lil(token, i);
                }
                LlLI1(token2, i);
            } else if (token2.llliI() && i2 > 0) {
                this.f18849ILl.append(' ');
            }
            if (token2.m15289llL1ii()) {
                int iIndexOf = this.f32799Lil.indexOf(token2.Lil());
                StringBuilder sb = this.f18849ILl;
                sb.append("//$NON-NLS-");
                sb.append(iIndexOf + 1);
                sb.append("$");
            } else {
                int i3 = token2.f32804IL1Iii;
                if (i3 < this.f33183IL1Iii) {
                    this.f18849ILl.append(this.f18850Ll1.m15305L1l(token2));
                } else {
                    iIi1(i3);
                    this.f33183IL1Iii = token2.f32806ILil + 1;
                }
            }
        }
        int i4 = token.f32806ILil;
        if (i4 > token.f32804IL1Iii) {
            iIi1(i4 + 1);
        }
    }

    public IL(IL il2) {
        this.f32799Lil = new ArrayList();
        this.f32800LlLI1 = new ArrayList();
        this.f18852lIlii = 0;
        this.f18849ILl = il2.f18849ILl;
        this.f32802iIlLiL = il2;
        this.f32798ILL = il2.f32798ILL;
        this.f18851lIiI = il2.f18851lIiI;
        this.f18853llL1ii = il2.f18853llL1ii;
        this.f32797I11li1 = 2;
    }
}
