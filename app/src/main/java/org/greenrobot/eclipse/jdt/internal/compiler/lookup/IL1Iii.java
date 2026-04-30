package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C0018;
import Il1iLLi.I1L11L;
import Il1iLLi.IlL1ll1;
import Il1iLLi.IliLL1i;
import Il1iLLi.LIll;
import Il1iLLi.LiL1;
import Il1iLLi.LlLLL;
import Il1iLLi.iILLl;
import Il1iLLi.iIi1;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import p18811.IL;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL1Iii extends Lil {

    /* JADX INFO: renamed from: 丨丨lLILiL, reason: contains not printable characters */
    public static final LlLLL f18372lLILiL = new LlLLL(TypeConstants.f18485L11I, Lil.f32457Ll, 17, null, iILLL1.f32995IL1Iii);

    /* JADX INFO: renamed from: I1iIi, reason: collision with root package name */
    public I1L11L f32410I1iIi;

    /* JADX INFO: renamed from: I丨Ii丨I, reason: contains not printable characters */
    public long[] f18373IIiI;

    /* JADX INFO: renamed from: i1丨l丨il, reason: contains not printable characters */
    public char[] f18374i1lil;

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public int f32411iIL;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public C3742il f18375iLLILi;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public Lil f32412l1;

    /* JADX INFO: renamed from: l丨ll, reason: contains not printable characters */
    public char[] f18376lll;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1120IL1Iii extends I1L11L {

        /* JADX INFO: renamed from: iIL, reason: collision with root package name */
        public final /* synthetic */ I1L11L f32413iIL;

        public C1120IL1Iii(I1L11L i1l11l) {
            this.f32413iIL = i1l11l;
        }

        @Override // Il1iLLi.I1L11L
        /* JADX INFO: renamed from: iil1丨 */
        public char[] mo499iil1(L1IIlli.ILil iLil) {
            return this.f32413iIL.m514IillIi();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean I11L() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return 68;
    }

    public static boolean LIlIlIL(Lil lil, I1L11L i1l11l) {
        I1L11L i1l11l2;
        return (lil instanceof IL1Iii) && (i1l11l2 = ((IL1Iii) lil).f32410I1iIi) != null && i1l11l == i1l11l2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I1L丨11L */
    public Lil mo569I1L11L() {
        Lil lilMo569I1L11L = this.f32412l1.mo569I1L11L();
        return Lil.lIlIl(this.f32412l1, lilMo569I1L11L) ? this.f18375iLLILi.m14958l(lilMo569I1L11L, this.f32411iIL) : this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public Lil IL1() {
        return this.f32412l1;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public Lil m14732IlLLl() {
        if (this.f32411iIL == 1) {
            return this.f32412l1;
        }
        Il1iLLi.ILil[] iLilArrM14856iILilI = m14856iILilI();
        Il1iLLi.ILil[] iLilArr = I1I.f18364Ill;
        int length = iLilArrM14856iILilI == null ? 0 : iLilArrM14856iILilI.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (iLilArrM14856iILilI[i] == null) {
                int i2 = i + 1;
                int i3 = (length - i) - 1;
                Il1iLLi.ILil[] iLilArr2 = new Il1iLLi.ILil[i3];
                System.arraycopy(iLilArrM14856iILilI, i2, iLilArr2, 0, i3);
                iLilArr = iLilArr2;
                break;
            }
            i++;
        }
        return this.f18375iLLILi.m149611(this.f32412l1, this.f32411iIL - 1, iLilArr);
    }

    public C3742il Ilil() {
        return this.f18375iLLILi;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Il丨iLL1i */
    public Lil mo571IliLL1i(LIll lIll, Lil lil) {
        Lil lilMo571IliLL1i = this.f32412l1.mo571IliLL1i(lIll, lil);
        return Lil.lIlIl(lilMo571IliLL1i, this.f32412l1) ? this.f18375iLLILi.m149611(lilMo571IliLL1i, this.f32411iIL, this.f18425II) : this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨 */
    public LiL1 mo548I() {
        return this.f32412l1.mo548I();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        char[] cArr = this.f18376lll;
        if (cArr != null) {
            return cArr;
        }
        int i = this.f32411iIL;
        char[] cArr2 = new char[i];
        for (int i2 = i - 1; i2 >= 0; i2--) {
            cArr2[i2] = AbstractJsonLexerKt.BEGIN_LIST;
        }
        char[] cArrM1954Ll1 = p046LIIi.ILil.m1954Ll1(cArr2, this.f32412l1.Li());
        this.f18376lll = cArrM1954Ll1;
        return cArrM1954Ll1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        int i = this.f32411iIL;
        char[] cArr = new char[i];
        for (int i2 = i - 1; i2 >= 0; i2--) {
            cArr[i2] = AbstractJsonLexerKt.BEGIN_LIST;
        }
        return p046LIIi.ILil.m1954Ll1(cArr, this.f32412l1.mo482IiL(z));
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int mo14733L11() {
        return this.f32411iIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIl丨丨L */
    public char[] mo550LIIlL() {
        int i = this.f32411iIL;
        char[] cArr = new char[i * 2];
        for (int i2 = (i * 2) - 1; i2 >= 0; i2 -= 2) {
            cArr[i2] = AbstractJsonLexerKt.END_LIST;
            cArr[i2 - 1] = AbstractJsonLexerKt.BEGIN_LIST;
        }
        return p046LIIi.ILil.m1954Ll1(this.f32412l1.mo550LIIlL(), cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Lil丨I丨 */
    public Lil mo573LilI(AbstractC1188ili abstractC1188ili) {
        if ((this.f18424ILlLl & LockFreeTaskQueueCore.CLOSED_MASK) == 0) {
            return this;
        }
        return abstractC1188ili.llliI().m149611(this.f32412l1.mo573LilI(abstractC1188ili), this.f32411iIL, this.f18425II);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean Ll1(Lil[] lilArr, int i) {
        return this.f32412l1.Ll1(lilArr, i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L丨1l */
    public List mo575L1l(List list) {
        return (this.f18424ILlLl & 128) != 0 ? this.f32412l1.mo575L1l(list) : list;
    }

    public int hashCode() {
        Lil lil = this.f32412l1;
        return lil == null ? super.hashCode() : lil.hashCode();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i1iL1, reason: merged with bridge method [inline-methods] */
    public IL1Iii mo725LlIl(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        return abstractC1188ili.llliI().m149611(this.f32412l1.mo725LlIl(abstractC1188ili, lilArr), this.f32411iIL, this.f18425II);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        int i = this.f32411iIL;
        char[] cArr = new char[i * 2];
        for (int i2 = (i * 2) - 1; i2 >= 0; i2 -= 2) {
            cArr[i2] = AbstractJsonLexerKt.END_LIST;
            cArr[i2 - 1] = AbstractJsonLexerKt.BEGIN_LIST;
        }
        return p046LIIi.ILil.m1954Ll1(this.f32412l1.iIi1(), cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ili丨11 */
    public char[] mo578ili11() {
        if (this.f18374i1lil == null) {
            int i = this.f32411iIL;
            char[] cArr = new char[i];
            for (int i2 = i - 1; i2 >= 0; i2--) {
                cArr[i2] = AbstractJsonLexerKt.BEGIN_LIST;
            }
            this.f18374i1lil = p046LIIi.ILil.m1954Ll1(cArr, this.f32412l1.mo578ili11());
        }
        return this.f18374i1lil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: illl, reason: merged with bridge method [inline-methods] */
    public IL1Iii IliI(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        return abstractC1188ili.llliI().m149611(this.f32412l1.IliI(abstractC1188ili, lilArr), this.f32411iIL, this.f18425II);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨iiL丨 */
    public boolean mo579iliiL(boolean z) {
        return this.f32412l1.mo579iliiL(z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l1IIi1丨 */
    public void mo584l1IIi1(Set set) {
        this.f32412l1.mo584l1IIi1(set);
    }

    public I1L11L l1L(I1L11L i1l11l) {
        I1L11L i1l11l2 = this.f32410I1iIi;
        if (i1l11l2 != null) {
            return i1l11l2;
        }
        C1120IL1Iii c1120IL1Iii = new C1120IL1Iii(i1l11l);
        c1120IL1Iii.f359lilIL = i1l11l.f359lilIL;
        c1120IL1Iii.f360ILlLl = i1l11l.f360ILlLl;
        c1120IL1Iii.f21552lili = i1l11l.f21552lili;
        c1120IL1Iii.f21546Il1 = I1I.f18365i1i;
        c1120IL1Iii.f21547LLl = i1l11l.f21547LLl;
        c1120IL1Iii.f362i1iIiI = I1I.f32401LIIiL;
        c1120IL1Iii.f358ilILI = i1l11l.f358ilILI;
        C3742il c3742il = this.f18375iLLILi;
        IL il2 = c3742il.f18600i1i;
        c1120IL1Iii.f361II = il2.f19110L11I >= 3211264 ? this : i1l11l.f361II;
        if (il2.f19117iiIIi11) {
            if (c3742il.m14956ili()) {
                C3742il c3742il2 = this.f18375iLLILi;
                c1120IL1Iii.f361II = c3742il2.m14957lL(c1120IL1Iii.f361II, new Il1iLLi.ILil[]{c3742il2.m14911I()});
            } else {
                c1120IL1Iii.f358ilILI |= 72057594037927936L;
            }
        }
        if ((c1120IL1Iii.f361II.f18424ILlLl & 128) != 0) {
            c1120IL1Iii.f358ilILI |= 128;
        }
        this.f32410I1iIi = c1120IL1Iii;
        return c1120IL1Iii;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: lI丨lii */
    public int mo605lIlii() {
        return this.f32412l1.mo605lIlii();
    }

    public String toString() {
        return this.f32412l1 != null ? mo580ill() : "NULL TYPE ARRAY";
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IiIi */
    public void mo587IiIi(Il1iLLi.ILil[] iLilArr, boolean z) {
        this.f18424ILlLl |= 2097152;
        if (iLilArr == null || iLilArr.length == 0) {
            return;
        }
        this.f18425II = iLilArr;
        if (z) {
            if (this.f18373IIiI == null) {
                this.f18373IIiI = new long[this.f32411iIL + 1];
            }
            int i = 0;
            long j = 0;
            for (Il1iLLi.ILil iLil : iLilArr) {
                if (iLil == null) {
                    if (j != 0) {
                        this.f18373IIiI[i] = j;
                        j = 0;
                    }
                    i++;
                } else if (iLil.f21567IL1Iii.m14773LII1(64)) {
                    j |= 36028797018963968L;
                    this.f18424ILlLl |= 1048576;
                } else if (iLil.f21567IL1Iii.m14773LII1(32)) {
                    j |= 72057594037927936L;
                    this.f18424ILlLl |= 1048576;
                }
            }
            this.f18424ILlLl |= this.f18373IIiI[0];
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iIli1 */
    public long mo590iIli1() {
        Lil lil = this.f32412l1;
        if (lil != null) {
            this.f18424ILlLl |= lil.mo590iIli1();
        }
        return super.mo590iIli1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public char[] mo591iIIi1(IL il2, boolean z) {
        if (this.f18373IIiI == null) {
            return z ? mo520lL() : iIi1();
        }
        char[][] cArr = new char[this.f32411iIL][];
        for (int i = 0; i < this.f32411iIL; i++) {
            long j = this.f18373IIiI[i];
            if ((108086391056891904L & j) != 0) {
                char[][] cArr2 = (j & 72057594037927936L) != 0 ? il2.f32958I1 : il2.f19116iILilI;
                char[] cArrLil = z ? cArr2[cArr2.length - 1] : p046LIIi.ILil.Lil(cArr2, FilenameUtils.EXTENSION_SEPARATOR);
                char[] cArr3 = new char[cArrLil.length + 3];
                cArr[i] = cArr3;
                cArr3[0] = '@';
                System.arraycopy(cArrLil, 0, cArr3, 1, cArrLil.length);
                char[] cArr4 = cArr[i];
                cArr4[cArrLil.length + 1] = AbstractJsonLexerKt.BEGIN_LIST;
                cArr4[cArrLil.length + 2] = AbstractJsonLexerKt.END_LIST;
            } else {
                cArr[i] = new char[]{AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.END_LIST};
            }
        }
        return p046LIIi.ILil.m1965lIiI(this.f32412l1.mo591iIIi1(il2, z), p046LIIi.ILil.Lil(cArr, ' '), ' ');
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public void mo592iILLl(AbstractC1188ili abstractC1188ili, Lil lil, iILLl iilll, int i) {
        if ((this.f18424ILlLl & 536870912) == 0 || lil == Lil.f32458iIiII || lil.mo507llL1ii() == 65540 || lil.mo507llL1ii() != 68) {
            return;
        }
        int iMo14733L11 = lil.mo14733L11();
        int i2 = this.f32411iIL;
        if (iMo14733L11 == i2) {
            this.f32412l1.mo592iILLl(abstractC1188ili, lil.IL1(), iilll, i);
        } else if (iMo14733L11 > i2) {
            this.f32412l1.mo592iILLl(abstractC1188ili, this.f18375iLLILi.m14958l(lil.IL1(), iMo14733L11 - this.f32411iIL), iilll, i);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        int i = this.f32411iIL;
        char[] cArr = new char[i * 2];
        for (int i2 = (i * 2) - 1; i2 >= 0; i2 -= 2) {
            cArr[i2] = AbstractJsonLexerKt.END_LIST;
            cArr[i2 - 1] = AbstractJsonLexerKt.BEGIN_LIST;
        }
        return p046LIIi.ILil.m1954Ll1(this.f32412l1.mo520lL(), cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨Li丨i */
    public void mo599Lii(IlL1ll1 ilL1ll1, AbstractC3741ILl abstractC3741ILl, C3742il c3742il) {
        if (this.f32412l1 == ilL1ll1) {
            Lil lilIIlLiL = c3742il.iIlLiL(abstractC3741ILl);
            this.f32412l1 = lilIIlLiL;
            if (lilIIlLiL != abstractC3741ILl) {
                this.f18423lilIL = c3742il.m149611(lilIIlLiL, this.f32411iIL, this.f18425II).f18423lilIL;
            }
            this.f18424ILlLl |= this.f32412l1.f18424ILlLl & 2305843010824306816L;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public String mo6001() {
        Il1iLLi.ILil iLil;
        StringBuffer stringBuffer = new StringBuffer(this.f32411iIL * 2);
        stringBuffer.append(this.f32412l1.mo6001());
        stringBuffer.append(' ');
        Il1iLLi.ILil[] iLilArrM14856iILilI = m14856iILilI();
        int i = -1;
        for (int i2 = 0; i2 < this.f32411iIL; i2++) {
            if (iLilArrM14856iILilI != null) {
                if (i2 != 0) {
                    stringBuffer.append(' ');
                }
                while (true) {
                    i++;
                    if (i >= iLilArrM14856iILilI.length || (iLil = iLilArrM14856iILilI[i]) == null) {
                        break;
                    }
                    stringBuffer.append(iLil);
                    stringBuffer.append(' ');
                }
            }
            stringBuffer.append("[]");
        }
        return stringBuffer.toString();
    }

    public IL1Iii(Lil lil, int i, C3742il c3742il) {
        long j = this.f18424ILlLl | 1;
        this.f18424ILlLl = j;
        this.f32412l1 = lil;
        this.f32411iIL = i;
        this.f18375iLLILi = c3742il;
        if (lil instanceof IlL1ll1) {
            ((IlL1ll1) lil).m8391ILLL1(this, c3742il);
        } else {
            this.f18424ILlLl = (lil.f18424ILlLl & 2305843010824308864L) | j;
        }
        long j2 = lil.f18424ILlLl & 108086391056891904L;
        if (j2 != 0) {
            int i2 = this.f32411iIL;
            long[] jArr = new long[i2 + 1];
            this.f18373IIiI = jArr;
            jArr[i2] = j2;
            this.f18424ILlLl |= 1048576;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I11II丨i */
    public boolean mo769I11IIi(Lil lil, boolean z) {
        Lil lil2;
        if (Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 68) {
            if (iMo507llL1ii == 132) {
                return false;
            }
            if (iMo507llL1ii != 4100) {
                if (iMo507llL1ii == 32772) {
                    AbstractC3741ILl[] abstractC3741ILlArr = ((C0018) lil).f526IIL;
                    for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArr) {
                        if (!mo769I11IIi(abstractC3741ILl, z)) {
                            return false;
                        }
                    }
                    return true;
                }
            } else if (lil.LI11() && (lil2 = ((iIi1) lil).f439LL1L11) != null) {
                if (!lil2.I1IILIIL()) {
                    return false;
                }
                return mo769I11IIi(lil2, z);
            }
        } else {
            IL1Iii iL1Iii = (IL1Iii) lil;
            if (iL1Iii.f32412l1.ill1LI1l()) {
                return false;
            }
            int i = this.f32411iIL;
            int i2 = iL1Iii.f32411iIL;
            if (i == i2) {
                return this.f32412l1.mo769I11IIi(iL1Iii.f32412l1, z);
            }
            if (i < i2) {
                return false;
            }
        }
        int i3 = lil.IL1().f18423lilIL;
        if (i3 == 1 || i3 == 36 || i3 == 37) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public Lil IlILI() {
        if (!I1()) {
            return this;
        }
        return this.f18375iLLILi.m149611(this.f32412l1, this.f32411iIL, this.f18375iLLILi.m14908I1L11L(this.f18425II));
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LL(Lil lil, AbstractC1188ili abstractC1188ili) {
        Lil lil2;
        if (Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 68) {
            if (iMo507llL1ii == 132) {
                return false;
            }
            if (iMo507llL1ii != 516) {
                if (iMo507llL1ii != 4100) {
                    if (iMo507llL1ii != 8196) {
                        if (iMo507llL1ii == 32772) {
                            AbstractC3741ILl[] abstractC3741ILlArr = ((C0018) lil).f526IIL;
                            for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArr) {
                                if (!LL(abstractC3741ILl, abstractC1188ili)) {
                                    return false;
                                }
                            }
                            return true;
                        }
                    }
                } else {
                    if (!lil.LI11() || (lil2 = ((iIi1) lil).f439LL1L11) == null || !lil2.I1IILIIL()) {
                        return false;
                    }
                    return LL(lil2, abstractC1188ili);
                }
            }
            return ((IliLL1i) lil).m583ili(this);
        }
        IL1Iii iL1Iii = (IL1Iii) lil;
        if (iL1Iii.f32412l1.ill1LI1l()) {
            return false;
        }
        int i = this.f32411iIL;
        int i2 = iL1Iii.f32411iIL;
        if (i == i2) {
            return this.f32412l1.Liil1L1l(iL1Iii.f32412l1);
        }
        if (i < i2) {
            return false;
        }
        int i3 = lil.IL1().f18423lilIL;
        if (i3 == 1 || i3 == 36 || i3 == 37) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo577iL11ll() {
        if (m14866i11i()) {
            return this.f18375iLLILi.ILI1Ll(this);
        }
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        if (m14866i11i()) {
            return mo6001();
        }
        StringBuffer stringBuffer = new StringBuffer(this.f32411iIL * 2);
        int i = this.f32411iIL;
        while (true) {
            i--;
            if (i < 0) {
                return String.valueOf(this.f32412l1.mo580ill()) + stringBuffer.toString();
            }
            stringBuffer.append("[]");
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public Lil llI() {
        if (Lil()) {
            return this;
        }
        if (this.f32412l1.llI() == null) {
            return null;
        }
        return this.f18375iLLILi.m14958l(this.f32412l1.llI(), this.f32411iIL);
    }
}
