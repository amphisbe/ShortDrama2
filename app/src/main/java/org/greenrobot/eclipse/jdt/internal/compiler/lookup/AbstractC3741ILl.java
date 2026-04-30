package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C0018;
import Il1iLLi.C1189lL;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import Il1iLLi.LIlLi;
import Il1iLLi.LIll;
import Il1iLLi.LL;
import Il1iLLi.LL1IL;
import Il1iLLi.LiL1;
import Il1iLLi.LlLLL;
import Il1iLLi.iIi1;
import Il1iLLi.iIilII1;
import LlIII.l;
import androidx.media3.common.C;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import p18811.IL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class AbstractC3741ILl extends Lil {

    /* JADX INFO: renamed from: I1iIi, reason: collision with root package name */
    public char[] f32432I1iIi;

    /* JADX INFO: renamed from: IiIllLI, reason: collision with root package name */
    public int f32433IiIllLI;

    /* JADX INFO: renamed from: I丨Ii丨I, reason: contains not printable characters */
    public char[] f18396IIiI;

    /* JADX INFO: renamed from: i1丨l丨il, reason: contains not printable characters */
    public char[] f18397i1lil;

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public char[] f32434iIL;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public int f18398iLLILi;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public char[][] f32435l1;

    /* JADX INFO: renamed from: l丨ll, reason: contains not printable characters */
    public LiL1 f18399lll;

    /* JADX INFO: renamed from: 丨l, reason: contains not printable characters */
    public I1L11L[] f18400l;

    /* JADX INFO: renamed from: 丨丨lLILiL, reason: contains not printable characters */
    public l f18401lLILiL;

    /* JADX INFO: renamed from: 丨I, reason: contains not printable characters */
    public static final AbstractC3741ILl f18394I = new IL1Iii();

    /* JADX INFO: renamed from: IlLlL, reason: collision with root package name */
    public static final Comparator f32431IlLlL = new ILil();

    /* JADX INFO: renamed from: I1I1LL1, reason: collision with root package name */
    public static final Comparator f32430I1I1LL1 = new I1I();

    /* JADX INFO: renamed from: LLLlI11丨, reason: contains not printable characters */
    public static LIlLi f18393LLLlI11 = new LIlLi(TypeConstants.f18551i11LL, null, 17);

    /* JADX INFO: renamed from: 丨丨ILI, reason: contains not printable characters */
    public static final Comparator f18395ILI = new Comparator() { // from class: Il1iLLi.丨ILI
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC3741ILl.i1iL1((AbstractC3741ILl) obj, (AbstractC3741ILl) obj2);
        }
    };

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l$I1I */
    public class I1I implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(I1L11L i1l11l, I1L11L i1l11l2) {
            char[] cArr = i1l11l.f360ILlLl;
            char[] cArr2 = i1l11l2.f360ILlLl;
            int iM14766IiL = AbstractC3741ILl.m14766IiL(cArr, cArr2, cArr.length, cArr2.length);
            return iM14766IiL == 0 ? i1l11l.f21547LLl.length - i1l11l2.f21547LLl.length : iM14766IiL;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l$ILil */
    public class ILil implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(LlLLL llLLL, LlLLL llLLL2) {
            char[] cArr = llLLL.f474II;
            char[] cArr2 = llLLL2.f474II;
            return AbstractC3741ILl.m14766IiL(cArr, cArr2, cArr.length, cArr2.length);
        }
    }

    public AbstractC3741ILl(AbstractC3741ILl abstractC3741ILl) {
        super(abstractC3741ILl);
        this.f32435l1 = abstractC3741ILl.f32435l1;
        this.f32434iIL = abstractC3741ILl.f32434iIL;
        this.f18398iLLILi = abstractC3741ILl.f18398iLLILi;
        this.f18399lll = abstractC3741ILl.f18399lll;
        this.f18397i1lil = abstractC3741ILl.f18397i1lil;
        this.f18396IIiI = abstractC3741ILl.f18396IIiI;
        this.f32432I1iIi = abstractC3741ILl.f32432I1iIi;
        this.f18401lLILiL = abstractC3741ILl.f18401lLILiL;
        this.f32433IiIllLI = abstractC3741ILl.f32433IiIllLI;
        this.f18400l = abstractC3741ILl.f18400l;
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public static LlLLL m14764iIL(char[] cArr, LlLLL[] llLLLArr) {
        int length;
        if (llLLLArr == null || (length = llLLLArr.length) == 0) {
            return null;
        }
        int i = length - 1;
        int length2 = cArr.length;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = ((i - i2) / 2) + i2;
            char[] cArr2 = llLLLArr[i3].f474II;
            int iM14766IiL = m14766IiL(cArr, cArr2, length2, cArr2.length);
            if (iM14766IiL < 0) {
                i = i3 - 1;
            } else {
                if (iM14766IiL <= 0) {
                    return llLLLArr[i3];
                }
                i2 = i3 + 1;
            }
        }
        return null;
    }

    public static boolean ii(Lil[] lilArr) {
        int length = lilArr.length;
        Lil[] lilArr2 = new Lil[length];
        for (int i = 0; i < length; i++) {
            Lil lilMo581i1lL1l = lilArr[i];
            if (!lilMo581i1lL1l.LiL1() && !lilMo581i1lL1l.I1IILIIL()) {
                lilMo581i1lL1l = lilMo581i1lL1l.mo581i1lL1l();
            }
            lilArr2[i] = lilMo581i1lL1l;
        }
        Lil lil = lilArr2[0];
        for (int i2 = 1; i2 < length; i2++) {
            Lil lil2 = lilArr2[i2];
            if (!lil2.mo14863IL1iLI() && !lil2.mo574LllI11() && lil2.mo579iliiL(true) && !lil.mo769I11IIi(lil2, false)) {
                if (!lil2.mo769I11IIi(lil, false)) {
                    return false;
                }
                lil = lil2;
            }
        }
        return true;
    }

    public static int illl(char[] cArr, AbstractC3741ILl[] abstractC3741ILlArr) {
        if (abstractC3741ILlArr == null) {
            return -1;
        }
        int length = abstractC3741ILlArr.length;
        int length2 = cArr.length;
        if (length == 0) {
            return -1;
        }
        int i = length - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = ((i - i2) / 2) + i2;
            char[] cArr2 = abstractC3741ILlArr[i3].f32434iIL;
            int iM14766IiL = cArr2 == null ? 1 : m14766IiL(cArr, cArr2, length2, cArr2.length);
            if (iM14766IiL < 0) {
                i = i3 - 1;
            } else {
                if (iM14766IiL <= 0) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean I11L() {
        return true;
    }

    public void IIllLll1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i, Il1iLLi.I1I i1i2) {
        if (i1i2 == null) {
            l lVarIiilI = iiilI(false, false);
            if (lVarIiilI != null) {
                lVarIiilI.m2530L11I(i1i);
                return;
            }
            return;
        }
        l lVarIiilI2 = iiilI(true, false);
        if (lVarIiilI2 != null) {
            lVarIiilI2.Ilil(i1i, i1i2);
        }
    }

    public Il1iLLi.ILil[] Ii11i(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i) {
        Il1iLLi.I1I i1iMo633L = mo633L(i1i, true);
        return i1iMo633L == null ? org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill : i1iMo633L.IL1Iii();
    }

    public void Ii1I1LlI() {
    }

    /* JADX INFO: renamed from: I丨1丨丨丨ii */
    public boolean mo572I1ii() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIIiI, reason: merged with bridge method [inline-methods] */
    public AbstractC3741ILl mo725LlIl(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        return this;
    }

    public int LLI() {
        return 0;
    }

    public I1L11L LLIIllII(char[] cArr, Lil[] lilArr, C1189lL c1189lL) {
        return null;
    }

    public LlLLL LLlIiil(char[] cArr, boolean z) {
        return null;
    }

    /* JADX INFO: renamed from: Lii1i丨i */
    public I1L11L mo631Lii1ii(Lil[] lilArr) {
        return null;
    }

    /* JADX INFO: renamed from: Li丨I1, reason: contains not printable characters */
    public final AbstractC3741ILl m14774LiI1() {
        AbstractC3741ILl abstractC3741ILl = this;
        while (true) {
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILl.mo764lliiI1();
            if (abstractC3741ILlMo764lliiI1 == null) {
                return abstractC3741ILl;
            }
            abstractC3741ILl = abstractC3741ILlMo764lliiI1;
        }
    }

    /* JADX INFO: renamed from: L丨 */
    public Il1iLLi.I1I mo633L(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i, boolean z) {
        l lVarIiilI = iiilI(z, false);
        if (lVarIiilI == null) {
            return null;
        }
        return (Il1iLLi.I1I) lVarIiilI.ILil(i1i);
    }

    public void i1iI(AbstractC3741ILl abstractC3741ILl) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return Ii(true);
    }

    public boolean ii1() {
        return false;
    }

    public l iiilI(boolean z, boolean z2) {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨1lL1l */
    public AbstractC3741ILl mo581i1lL1l() {
        return null;
    }

    public final AbstractC3741ILl l1ILIl(int i) {
        AbstractC3741ILl abstractC3741ILlMo764lliiI1 = this;
        while (true) {
            int i2 = i - 1;
            if (i <= 0 || abstractC3741ILlMo764lliiI1 == null) {
                break;
            }
            abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
            i = i2;
        }
        return abstractC3741ILlMo764lliiI1;
    }

    public int lILi1lLl() {
        return 0;
    }

    /* JADX INFO: renamed from: 丨L1 */
    public void mo650L1() {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨lI, reason: merged with bridge method [inline-methods] */
    public AbstractC3741ILl IliI(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        return iiLIL(true);
    }

    /* JADX INFO: renamed from: 丨丨I11 */
    public boolean mo662I11(int i, int i2) {
        for (AbstractC3741ILl abstractC3741ILlMo764lliiI1 = this; abstractC3741ILlMo764lliiI1 != null; abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1()) {
            int iLILi1lLl = ((AbstractC3741ILl) abstractC3741ILlMo764lliiI1.m14868l1L()).lILi1lLl();
            if (iLILi1lLl != 0) {
                return (i & iLILi1lLl) != 0;
            }
        }
        return (i & mo548I().m684l1IIi1()) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public int mo840() {
        int i = 0;
        AbstractC3741ILl abstractC3741ILlMo764lliiI1 = this;
        while (true) {
            abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
            if (abstractC3741ILlMo764lliiI1 == null) {
                return i;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l$IL1Iii */
    public class IL1Iii extends AbstractC3741ILl {
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
        public boolean L1iI1(int i) {
            return false;
        }

        public IL1Iii() {
            this.f18423lilIL = 0;
        }
    }

    public static long I1i1LL1(char[] cArr, I1L11L[] i1l11lArr) {
        int length;
        if (i1l11lArr == null || (length = i1l11lArr.length) == 0) {
            return -1L;
        }
        int i = length - 1;
        int length2 = cArr.length;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = ((i - i2) / 2) + i2;
            char[] cArr2 = i1l11lArr[i3].f360ILlLl;
            int iM14766IiL = m14766IiL(cArr, cArr2, length2, cArr2.length);
            if (iM14766IiL < 0) {
                i = i3 - 1;
            } else {
                if (iM14766IiL <= 0) {
                    int i4 = i3;
                    while (i4 > i2 && p046LIIi.ILil.I11li1(i1l11lArr[i4 - 1].f360ILlLl, cArr)) {
                        i4--;
                    }
                    while (i3 < i) {
                        int i5 = i3 + 1;
                        if (!p046LIIi.ILil.I11li1(i1l11lArr[i5].f360ILlLl, cArr)) {
                            break;
                        }
                        i3 = i5;
                    }
                    return ((long) i4) + (((long) i3) << 32);
                }
                i2 = i3 + 1;
            }
        }
        return -1L;
    }

    public static void IlLLII1I(AbstractC3741ILl[] abstractC3741ILlArr, int i, int i2) {
        Arrays.sort(abstractC3741ILlArr, i, i2, f18395ILI);
    }

    /* JADX INFO: renamed from: I丨ILLI, reason: contains not printable characters */
    public static void m14763IILLI(LlLLL[] llLLLArr, int i, int i2) {
        Arrays.sort(llLLLArr, i, i2, f32431IlLlL);
    }

    public static /* synthetic */ int i1iL1(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        char[] cArr = abstractC3741ILl.f32434iIL;
        char[] cArr2 = abstractC3741ILl2.f32434iIL;
        if (cArr == null) {
            return cArr2 == null ? 0 : -1;
        }
        if (cArr2 == null) {
            return 1;
        }
        return m14766IiL(cArr, cArr2, cArr.length, cArr2.length);
    }

    public static void lI(I1L11L[] i1l11lArr, int i, int i2) {
        Arrays.sort(i1l11lArr, i, i2, f32430I1I1LL1);
    }

    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public static LL m14765lIiILl1(AbstractC3741ILl abstractC3741ILl) {
        if (abstractC3741ILl instanceof LL) {
            return (LL) abstractC3741ILl;
        }
        if (abstractC3741ILl instanceof lIiI) {
            AbstractC3741ILl abstractC3741ILl2 = ((lIiI) abstractC3741ILl).f18580IIL;
            if (abstractC3741ILl2 instanceof LL) {
                return (LL) abstractC3741ILl2;
            }
        }
        return null;
    }

    public final boolean I1i() {
        return (this.f18398iLLILi & 262144) != 0;
    }

    public void II1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i, Il1iLLi.ILil[] iLilArr, boolean z) {
        Il1iLLi.I1I i1i2;
        if (iLilArr == null || iLilArr.length == 0) {
            l lVarIiilI = iiilI(false, z);
            i1i2 = lVarIiilI != null ? (Il1iLLi.I1I) lVarIiilI.ILil(i1i) : null;
            if (i1i2 == null) {
                return;
            }
        } else {
            l lVarIiilI2 = iiilI(true, z);
            if (lVarIiilI2 == null) {
                return;
            }
            i1i2 = (Il1iLLi.I1I) lVarIiilI2.ILil(i1i);
            if (i1i2 == null) {
                i1i2 = new Il1iLLi.I1I();
            }
        }
        IIllLll1(i1i, i1i2.mo475IL(iLilArr));
    }

    /* JADX INFO: renamed from: II丨丨1LL, reason: contains not printable characters */
    public final boolean m14767II1LL() {
        return (this.f18398iLLILi & 1024) != 0;
    }

    public final boolean IL() {
        if ((this.f18398iLLILi & 3145728) != 0) {
            return true;
        }
        if (!mo548I().m687li11()) {
            return false;
        }
        this.f18424ILlLl |= mo548I().f424lilIL & 4611686018427387904L;
        return true;
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public boolean m14768IiL() {
        long j = this.f18424ILlLl;
        if ((j & 4294967296L) != 0) {
            return false;
        }
        if ((j & 2147483648L) != 0) {
            return true;
        }
        this.f18424ILlLl = j | 2147483648L;
        I1L11L[] i1l11lArrLiIi = liIi();
        int length = i1l11lArrLiIi.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            Lil lilMo569I1L11L = i1l11lArrLiIi[i].f361II.IL1().mo569I1L11L();
            if (Lil.m14849iI1iI(this, lilMo569I1L11L)) {
                if (this instanceof LL) {
                    llliI lllii = (llliI) i1l11lArrLiIi[i].lLIL1();
                    ((LL) this).f419lilli.mo559IlL1ll1().m16254LLlI1(this, this, lllii != null ? lllii.f18287lilIL : null);
                }
            } else if (lilMo569I1L11L.mo14730Ll1() && ((AbstractC3741ILl) lilMo569I1L11L).m14768IiL()) {
                if (this instanceof LL) {
                    llliI lllii2 = (llliI) i1l11lArrLiIi[i].lLIL1();
                    ((LL) this).f419lilli.mo559IlL1ll1().m16254LLlI1(this, lilMo569I1L11L, lllii2 != null ? lllii2.f18287lilIL : null);
                }
                z = true;
            }
        }
        if (z) {
            return true;
        }
        this.f18424ILlLl |= 4294967296L;
        return false;
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public char[] m14769IiLi() {
        return this.f18397i1lil;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public void mo14771IlLLl(StringBuffer stringBuffer, IL il2) {
        if (il2.f19117iiIIi11) {
            if (il2.Lil()) {
                for (Il1iLLi.ILil iLil : this.f18425II) {
                    AbstractC3741ILl abstractC3741ILlMo568lLi1LL = iLil.mo568lLi1LL();
                    if (abstractC3741ILlMo568lLi1LL.m14773LII1(96)) {
                        stringBuffer.append('@');
                        stringBuffer.append(abstractC3741ILlMo568lLi1LL.mo520lL());
                        stringBuffer.append(' ');
                    }
                }
                return;
            }
            if ((this.f18424ILlLl & 72057594037927936L) != 0) {
                char[][] cArr = il2.f32958I1;
                stringBuffer.append('@');
                stringBuffer.append(cArr[cArr.length - 1]);
                stringBuffer.append(' ');
            }
            if ((this.f18424ILlLl & 36028797018963968L) != 0) {
                char[][] cArr2 = il2.f19116iILilI;
                stringBuffer.append('@');
                stringBuffer.append(cArr2[cArr2.length - 1]);
                stringBuffer.append(' ');
            }
        }
    }

    public final boolean Ilii() {
        return (this.f18398iLLILi & 2048) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨 */
    public LiL1 mo548I() {
        return this.f18399lll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        char[] cArr = this.f18396IIiI;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrLil = p046LIIi.ILil.Lil(this.f32435l1, IOUtils.DIR_SEPARATOR_UNIX);
        this.f18396IIiI = cArrLil;
        return cArrLil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        return !z ? Li() : mo578ili11();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LII() {
        return (this.f18398iLLILi & 512) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIl丨丨L */
    public char[] mo550LIIlL() {
        return this.f32434iIL;
    }

    public int LIlIlIL() {
        if (this.f32435l1.length == 4) {
            for (int i = 0; i < 2; i++) {
                if (!p046LIIi.ILil.I11li1(this.f32435l1[i], TypeConstants.f18468LII1[i])) {
                    return 0;
                }
            }
            for (char[] cArr : TypeConstants.f32479I1i) {
                if (p046LIIi.ILil.I11li1(this.f32435l1[3], cArr)) {
                    return 8;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: LI丨I1, reason: contains not printable characters */
    public boolean m14773LII1(int i) {
        return (i & this.f32433IiIllLI) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LL1IL() {
        return (this.f18398iLLILi & 26112) == 0;
    }

    public boolean LLL1() {
        long j = this.f18424ILlLl;
        return (512 & j) == 0 && (256 & j) != 0 && (j & 524288) == 0;
    }

    public void LLii1I() {
        char[][] cArr = this.f32435l1;
        int length = cArr.length;
        if (length != 3) {
            if (length == 4) {
                if (p046LIIi.ILil.m1975l(TypeConstants.f32494Ii11i, cArr)) {
                    this.f18423lilIL = 81;
                    return;
                }
                if (p046LIIi.ILil.I11li1(TypeConstants.f32488IL1Iii, this.f32435l1[0])) {
                    char[][] cArr2 = this.f32435l1;
                    if (cArr2[1].length == 0) {
                        return;
                    }
                    char[] cArr3 = cArr2[2];
                    if (cArr3.length == 0) {
                        return;
                    }
                    char[] cArr4 = cArr2[3];
                    if (cArr4.length == 0) {
                        return;
                    }
                    char c = cArr3[0];
                    if (c != 'a') {
                        if (c == 'i') {
                            if (p046LIIi.ILil.I11li1(cArr3, TypeConstants.f32552il) && cArr4.length != 0 && cArr4[0] == 'M' && p046LIIi.ILil.I11li1(cArr4, TypeConstants.f32517LLIIllII[3])) {
                                this.f18423lilIL = 61;
                                return;
                            }
                            return;
                        }
                        if (c == 'r' && p046LIIi.ILil.I11li1(cArr3, TypeConstants.f18461IiL)) {
                            char c2 = cArr4[0];
                            if (c2 == 'C') {
                                if (p046LIIi.ILil.I11li1(cArr4, TypeConstants.f18577l1L[2])) {
                                    this.f18423lilIL = 20;
                                    return;
                                }
                                return;
                            } else if (c2 == 'F') {
                                if (p046LIIi.ILil.I11li1(cArr4, TypeConstants.f18572IiL[2])) {
                                    this.f18423lilIL = 54;
                                    return;
                                }
                                return;
                            } else {
                                if (c2 == 'M' && p046LIIi.ILil.I11li1(cArr4, TypeConstants.f18452IlILil[2])) {
                                    this.f18423lilIL = 55;
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    if (p046LIIi.ILil.I11li1(cArr3, TypeConstants.f18494iILLL1)) {
                        char c3 = cArr4[0];
                        if (c3 == 'A') {
                            if (p046LIIi.ILil.I11li1(cArr4, TypeConstants.f32484IIi1II[3])) {
                                this.f18423lilIL = 43;
                                return;
                            }
                            return;
                        }
                        if (c3 == 'I') {
                            if (p046LIIi.ILil.I11li1(cArr4, TypeConstants.f32540i1iL1[3])) {
                                this.f18423lilIL = 46;
                                return;
                            }
                            return;
                        }
                        if (c3 != 'R') {
                            if (c3 == 'T') {
                                if (p046LIIi.ILil.I11li1(cArr4, TypeConstants.f18489iIL[3])) {
                                    this.f18423lilIL = 50;
                                    return;
                                }
                                return;
                            } else if (c3 == 'D') {
                                if (p046LIIi.ILil.I11li1(cArr4, TypeConstants.f32496IlILI[3])) {
                                    this.f18423lilIL = 45;
                                    return;
                                }
                                return;
                            } else {
                                if (c3 == 'E' && p046LIIi.ILil.I11li1(cArr4, TypeConstants.f18462IiILI[3])) {
                                    this.f18423lilIL = 52;
                                    return;
                                }
                                return;
                            }
                        }
                        int length2 = cArr4.length;
                        if (length2 == 9) {
                            if (p046LIIi.ILil.I11li1(cArr4, TypeConstants.f32556illl[3])) {
                                this.f18423lilIL = 48;
                                return;
                            }
                            return;
                        } else if (length2 == 10) {
                            if (p046LIIi.ILil.I11li1(cArr4, TypeConstants.f18453IlLLl[3])) {
                                this.f18423lilIL = 90;
                                return;
                            }
                            return;
                        } else {
                            if (length2 == 15 && p046LIIi.ILil.I11li1(cArr4, TypeConstants.f32506LI1[3])) {
                                this.f18423lilIL = 51;
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (length != 5) {
                if (length != 6) {
                    if (length == 7 && p046LIIi.ILil.I11li1(TypeConstants.f32570li, cArr[2]) && p046LIIi.ILil.I11li1(TypeConstants.f18538ILI, this.f32435l1[6]) && p046LIIi.ILil.m1975l(TypeConstants.f18562lilI, this.f32435l1)) {
                        this.f32433IiIllLI |= 16;
                    }
                    return;
                }
                if (p046LIIi.ILil.I11li1(TypeConstants.f18493iI1LI, cArr[0])) {
                    if (p046LIIi.ILil.I11li1(TypeConstants.f18497iLiLI, this.f32435l1[1])) {
                        if (p046LIIi.ILil.I11li1(TypeConstants.f32481II, this.f32435l1[5]) && p046LIIi.ILil.m1975l(TypeConstants.f18514ili, this.f32435l1)) {
                            this.f18423lilIL = 82;
                            return;
                        }
                        return;
                    }
                    if (p046LIIi.ILil.I11li1(TypeConstants.f18446II1LL, this.f32435l1[1])) {
                        if (p046LIIi.ILil.I11li1(TypeConstants.f18546LIL1li, this.f32435l1[5]) && p046LIIi.ILil.m1975l(TypeConstants.f18565lL1, this.f32435l1)) {
                            this.f18423lilIL = 93;
                            return;
                        }
                        return;
                    }
                    if (p046LIIi.ILil.I11li1(TypeConstants.f32570li, this.f32435l1[2]) && p046LIIi.ILil.I11li1(TypeConstants.f18487iI1L1Ll, this.f32435l1[5]) && p046LIIi.ILil.m1975l(TypeConstants.f32573ll1l, this.f32435l1)) {
                        this.f32433IiIllLI |= 16;
                        return;
                    }
                    return;
                }
                return;
            }
            char[] cArr5 = cArr[0];
            char c4 = cArr5[0];
            if (c4 == 'c') {
                if (p046LIIi.ILil.I11li1(TypeConstants.f32513LIlLi, cArr5) && p046LIIi.ILil.m1975l(TypeConstants.f32571liIi, this.f32435l1)) {
                    this.f18423lilIL = 73;
                    return;
                }
                return;
            }
            if (c4 == 'j') {
                if (p046LIIi.ILil.I11li1(TypeConstants.f32488IL1Iii, cArr5)) {
                    char[] cArr6 = this.f32435l1[1];
                    if (cArr6.length != 0 && p046LIIi.ILil.I11li1(TypeConstants.f32474I1I, cArr6)) {
                        char[] cArr7 = this.f32435l1[2];
                        if (cArr7.length != 0 && cArr7[0] == 'i' && p046LIIi.ILil.I11li1(cArr7, TypeConstants.f32552il)) {
                            char[][] cArr8 = this.f32435l1;
                            char[] cArr9 = cArr8[3];
                            if (cArr9.length != 0 && cArr9[0] == 'M') {
                                char[] cArr10 = cArr8[4];
                                if (cArr10.length == 0) {
                                    return;
                                }
                                char[][] cArr11 = TypeConstants.f18476Lii1ii;
                                if (p046LIIi.ILil.I11li1(cArr9, cArr11[3]) && p046LIIi.ILil.I11li1(cArr10, cArr11[4])) {
                                    this.f18423lilIL = 61;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (c4 == 'o' && p046LIIi.ILil.I11li1(TypeConstants.f18493iI1LI, cArr5)) {
                char[] cArr12 = this.f32435l1[1];
                if (cArr12.length == 0) {
                    return;
                }
                char c5 = cArr12[0];
                if (c5 == 'a') {
                    if (p046LIIi.ILil.I11li1(TypeConstants.f18530l, cArr12) && p046LIIi.ILil.I11li1(TypeConstants.f185361iIl, this.f32435l1[2])) {
                        if (p046LIIi.ILil.m1975l(TypeConstants.f32500Ilii, this.f32435l1)) {
                            this.f18423lilIL = 71;
                            return;
                        } else {
                            if (p046LIIi.ILil.m1975l(TypeConstants.f18498iLiliI, this.f32435l1)) {
                                this.f18423lilIL = 72;
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                if (c5 == 'e' && p046LIIi.ILil.I11li1(TypeConstants.f185341, cArr12)) {
                    char[] cArr13 = this.f32435l1[2];
                    if (cArr13.length != 0 && cArr13[0] == 'c' && p046LIIi.ILil.I11li1(cArr13, TypeConstants.f18509iILiiLl)) {
                        char[][] cArr14 = this.f32435l1;
                        char[] cArr15 = cArr14[3];
                        if (cArr15.length != 0 && cArr15[0] == 'r') {
                            char[] cArr16 = cArr14[4];
                            if (cArr16.length == 0) {
                                return;
                            }
                            char[][] cArr17 = TypeConstants.f32475I1II;
                            if (p046LIIi.ILil.I11li1(cArr15, cArr17[3]) && p046LIIi.ILil.I11li1(cArr16, cArr17[4])) {
                                this.f18423lilIL = 68;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        char[] cArr18 = cArr[0];
        int length3 = cArr18.length;
        if (length3 == 3) {
            if (p046LIIi.ILil.m1975l(TypeConstants.f32519LLL1, cArr)) {
                this.f18423lilIL = 70;
                return;
            }
            return;
        }
        if (length3 != 4) {
            if (length3 != 5) {
                return;
            }
            char c6 = cArr18[1];
            if (c6 == 'a') {
                if (p046LIIi.ILil.m1975l(TypeConstants.f18483L, cArr)) {
                    this.f18423lilIL = 80;
                    return;
                }
                return;
            } else {
                if (c6 == 'u' && p046LIIi.ILil.m1975l(TypeConstants.f32554ililL1L1, cArr)) {
                    this.f18423lilIL = 69;
                    return;
                }
                return;
            }
        }
        if (p046LIIi.ILil.I11li1(TypeConstants.f32488IL1Iii, cArr18)) {
            char[][] cArr19 = this.f32435l1;
            char[] cArr20 = cArr19[1];
            if (cArr20.length == 0) {
                return;
            }
            char[] cArr21 = cArr19[2];
            if (cArr21.length == 0) {
                return;
            }
            if (!p046LIIi.ILil.I11li1(TypeConstants.f32474I1I, cArr20)) {
                char c7 = cArr20[0];
                if (c7 != 'i') {
                    if (c7 == 'u' && p046LIIi.ILil.I11li1(cArr20, TypeConstants.f32501Ilil)) {
                        char c8 = cArr21[0];
                        if (c8 == 'C') {
                            if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18501ii1[2])) {
                                this.f18423lilIL = 59;
                                this.f32433IiIllLI |= 512;
                                return;
                            }
                            return;
                        }
                        if (c8 == 'I') {
                            if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18502iiLL[2])) {
                                this.f18423lilIL = 39;
                                return;
                            }
                            return;
                        }
                        if (c8 == 'O') {
                            if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18496iL11ll[2])) {
                                this.f18423lilIL = 74;
                                return;
                            }
                            return;
                        } else {
                            if (c8 == 'L') {
                                if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18477LilI[2])) {
                                    this.f18423lilIL = 92;
                                    this.f32433IiIllLI |= 1024;
                                    return;
                                }
                                return;
                            }
                            if (c8 == 'M' && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32495Ii1I1LlI[2])) {
                                this.f18423lilIL = 91;
                                this.f32433IiIllLI |= 256;
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                if (p046LIIi.ILil.I11li1(cArr20, TypeConstants.f18460IL)) {
                    char c9 = cArr21[0];
                    if (c9 == 'C') {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32520LLii1I[2])) {
                            this.f32433IiIllLI |= 2;
                            return;
                        }
                        return;
                    }
                    if (c9 == 'E') {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18450IiL[2])) {
                            this.f18423lilIL = 56;
                            return;
                        }
                        return;
                    }
                    if (c9 == 'I') {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32509LIIIiI[2])) {
                            this.f18423lilIL = 58;
                            return;
                        }
                        return;
                    } else if (c9 == 'S') {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18541IlL1ll1[2])) {
                            this.f18423lilIL = 37;
                            return;
                        }
                        return;
                    } else if (c9 == 'O') {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32498Ili[2])) {
                            this.f18423lilIL = 57;
                            return;
                        }
                        return;
                    } else {
                        if (c9 == 'P' && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18473LLil[2])) {
                            this.f18423lilIL = 53;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            switch (cArr21[0]) {
                case 'A':
                    int length4 = cArr21.length;
                    if (length4 == 13) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32523Li1iLi[2])) {
                            this.f18423lilIL = 62;
                            this.f32433IiIllLI |= 1;
                        }
                    } else if (length4 == 14 && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18549i[2])) {
                        this.f18423lilIL = 35;
                    }
                    break;
                case 'B':
                    int length5 = cArr21.length;
                    if (length5 == 4) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32534Lli[2])) {
                            this.f18423lilIL = 26;
                        }
                    } else if (length5 == 7 && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18575Lii[2])) {
                        this.f18423lilIL = 33;
                    }
                    break;
                case 'C':
                    int length6 = cArr21.length;
                    if (length6 == 5) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32505L1li1[2])) {
                            this.f18423lilIL = 16;
                        }
                    } else if (length6 == 9) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32522Li[2])) {
                            this.f18423lilIL = 28;
                        } else if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32524Li1l[2])) {
                            this.f18423lilIL = 36;
                        }
                    } else if (length6 == 22 && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18447IL11L[2])) {
                        this.f18423lilIL = 23;
                    }
                    break;
                case 'D':
                    int length7 = cArr21.length;
                    if (length7 == 6) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18508i1lL1l[2])) {
                            this.f18423lilIL = 32;
                        }
                    } else if (length7 == 10 && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18552iIli1[2])) {
                        this.f18423lilIL = 44;
                    }
                    break;
                case 'E':
                    int length8 = cArr21.length;
                    if (length8 == 4) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18563llI11I[2])) {
                            this.f18423lilIL = 41;
                        }
                    } else if (length8 == 5) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18474LL[2])) {
                            this.f18423lilIL = 19;
                        }
                    } else if (length8 == 9 && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18443I11IIi[2])) {
                        this.f18423lilIL = 25;
                    }
                    break;
                case 'F':
                    if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18542L[2])) {
                        this.f18423lilIL = 31;
                    } else if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32512LIlIlIL[2])) {
                        this.f18423lilIL = 77;
                    }
                    break;
                case 'I':
                    int length9 = cArr21.length;
                    if (length9 == 7) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18467LIIlL[2])) {
                            this.f18423lilIL = 29;
                        }
                    } else if (length9 == 8) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18561li1Ii1i[2])) {
                            this.f18423lilIL = 38;
                        }
                    } else if (length9 == 24 && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18537IL1iLI[2])) {
                        this.f18423lilIL = 42;
                    }
                    break;
                case 'L':
                    if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18454IliLL1i[2])) {
                        this.f18423lilIL = 30;
                    }
                    break;
                case 'N':
                    if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32562lI11lLL[2])) {
                        this.f18423lilIL = 22;
                    }
                    break;
                case 'O':
                    int length10 = cArr21.length;
                    if (length10 == 6) {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18510iLI[2])) {
                            this.f18423lilIL = 1;
                        }
                    } else if (length10 == 8 && p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32559l1L[2])) {
                        this.f18423lilIL = 47;
                    }
                    break;
                case 'R':
                    if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32566lIlIl[2])) {
                        this.f18423lilIL = 24;
                    }
                    break;
                case 'S':
                    int length11 = cArr21.length;
                    if (length11 != 5) {
                        if (length11 != 6) {
                            if (length11 != 16) {
                                switch (length11) {
                                    case 11:
                                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32569lLi[2])) {
                                            this.f18423lilIL = 60;
                                        }
                                        break;
                                    case 12:
                                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32487IL1[2])) {
                                            this.f18423lilIL = 17;
                                        }
                                        break;
                                    case 13:
                                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32530Ll1[2])) {
                                            this.f18423lilIL = 40;
                                        }
                                        break;
                                }
                            } else {
                                if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32480I1i1LL1[2])) {
                                    this.f18423lilIL = 49;
                                }
                                break;
                            }
                        } else {
                            if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18481LllI11[2])) {
                                this.f18423lilIL = 11;
                            } else if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f32511LIiiILi[2])) {
                                this.f18423lilIL = 18;
                            }
                            break;
                        }
                    } else {
                        if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18539IiIi[2])) {
                            this.f18423lilIL = 27;
                        }
                        break;
                    }
                    break;
                case 'T':
                    if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18553iIIi1[2])) {
                        this.f18423lilIL = 21;
                    }
                    break;
                case 'V':
                    if (p046LIIi.ILil.I11li1(cArr21, TypeConstants.f18516iLl[2])) {
                        this.f18423lilIL = 34;
                    }
                    break;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public char[] Li() {
        char[] cArr = this.f32432I1iIi;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrM1973il = p046LIIi.ILil.m1973il('L', mo549IIi(), ';');
        this.f32432I1iIi = cArrM1973il;
        return cArrM1973il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LiL1() {
        return (this.f18398iLLILi & 25088) == 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public I1L11L[] mo632LlLiLL(char[] cArr) {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l;
    }

    public final boolean LlLl111l() {
        return (this.f18398iLLILi & 1048576) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: Ll丨1 */
    public boolean mo14730Ll1() {
        return (this.f18398iLLILi & 8192) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public long mo490L11I() {
        return this.f18424ILlLl;
    }

    public int hashCode() {
        char[][] cArr = this.f32435l1;
        return (cArr == null || cArr.length == 0) ? super.hashCode() : p046LIIi.ILil.m1966lIII(cArr[cArr.length - 1]);
    }

    /* JADX INFO: renamed from: iIi丨, reason: contains not printable characters */
    public final boolean m14775iIi() {
        return (this.f18424ILlLl & 64) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x01fc, code lost:
    
        r4 = r4 - 1;
        r5 = r2;
        r1 = r18;
        r2 = r20;
        r11 = r21;
        r6 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b9 A[PHI: r2
  0x01b9: PHI (r2v29 int) = (r2v23 int), (r2v24 int) binds: [B:109:0x01b7, B:124:0x01de] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iiIIi丨11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Il1iLLi.I1L11L mo770iiIIi11(Il1iLLi.AbstractC1188ili r29, boolean r30) {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl.mo770iiIIi11(Il1iLLi.丨ili丨, boolean):Il1iLLi.I1L丨11L");
    }

    public ILL iiLl() {
        LiL1 liL1 = this.f18399lll;
        if (liL1 != null) {
            return liL1.f21610iLl;
        }
        return null;
    }

    public final boolean ililL1L1() {
        return (this.f18398iLLILi & 16) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        return this.f32435l1 != null ? m14866i11i() ? mo6001() : new String(iIi1()) : "UNNAMED TYPE";
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean mo14778i1I1I1l() {
        return (this.f18398iLLILi & 16384) != 0;
    }

    public int l1L() {
        char[][] cArr = this.f32435l1;
        int length = cArr.length;
        if (length != 3) {
            if (length == 4 && p046LIIi.ILil.I11li1(TypeConstants.f32488IL1Iii, cArr[0]) && p046LIIi.ILil.I11li1(TypeConstants.f32501Ilil, this.f32435l1[1]) && p046LIIi.ILil.I11li1(TypeConstants.f18531lLi1LL, this.f32435l1[2])) {
                char[] cArr2 = this.f32435l1[3];
                int length2 = TypeConstants.f18545L1l.length;
                for (int i = 0; i < length2; i++) {
                    if (p046LIIi.ILil.I11li1(cArr2, TypeConstants.f18545L1l[i])) {
                        return 4;
                    }
                }
            }
        } else if (p046LIIi.ILil.I11li1(TypeConstants.f32488IL1Iii, cArr[0]) && p046LIIi.ILil.I11li1(TypeConstants.f18460IL, this.f32435l1[1])) {
            char[] cArr3 = this.f32435l1[2];
            int length3 = TypeConstants.f185681.length;
            for (int i2 = 0; i2 < length3; i2++) {
                if (p046LIIi.ILil.I11li1(cArr3, TypeConstants.f185681[i2])) {
                    return 4;
                }
            }
            int length4 = TypeConstants.f18571I11.length;
            for (int i3 = 0; i3 < length4; i3++) {
                if (p046LIIi.ILil.I11li1(cArr3, TypeConstants.f18571I11[i3])) {
                    return 8;
                }
            }
        }
        int length5 = TypeConstants.f32548ii1.length;
        for (int i4 = 0; i4 < length5; i4++) {
            if (p046LIIi.ILil.m1975l(this.f32435l1, TypeConstants.f32548ii1[i4])) {
                return 4;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: l1i丨I丨I丨, reason: contains not printable characters */
    public final boolean m14781l1iII() {
        return (this.f18398iLLILi & 1) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean lI11lLL(boolean z) {
        int i;
        int i2 = this.f18423lilIL;
        if (i2 != 19) {
            if (i2 != 21) {
                if (i2 != 24) {
                    if (i2 != 25) {
                        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this;
                        do {
                            abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
                            if (abstractC3741ILlMo581i1lL1l == null) {
                                return false;
                            }
                            i = abstractC3741ILlMo581i1lL1l.f18423lilIL;
                            if (i != 19) {
                                if (i == 21) {
                                    break;
                                }
                                if (i != 24) {
                                }
                            }
                            return true;
                        } while (i != 25);
                        return false;
                    }
                }
            }
            return z;
        }
        return true;
    }

    public final int lLi() {
        return this.f18398iLLILi & 65535;
    }

    public I1L11L[] liIi() {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l;
    }

    /* JADX INFO: renamed from: li丨, reason: contains not printable characters */
    public char[] mo14782li(IL il2) {
        StringBuffer stringBuffer = new StringBuffer(10);
        if (li()) {
            stringBuffer.append(mo764lliiI1().mo591iIIi1(il2, true));
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            mo14771IlLLl(stringBuffer, il2);
            stringBuffer.append(this.f32434iIL);
        } else {
            mo14771IlLLl(stringBuffer, il2);
            char[] cArr = this.f32434iIL;
            if (cArr != null) {
                stringBuffer.append(cArr);
            } else {
                stringBuffer.append(mo520lL());
            }
        }
        Lil[] lilArrMo14858ii1 = mo14858ii1();
        if (lilArrMo14858ii1 != null && lilArrMo14858ii1.length > 0) {
            stringBuffer.append(Typography.less);
            int length = lilArrMo14858ii1.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(lilArrMo14858ii1[i].mo591iIIi1(il2, true));
            }
            stringBuffer.append(Typography.greater);
        }
        int length2 = stringBuffer.length();
        char[] cArr2 = new char[length2];
        stringBuffer.getChars(0, length2, cArr2, 0);
        return cArr2;
    }

    /* JADX INFO: renamed from: li丨lI丨1, reason: contains not printable characters */
    public boolean m14783lilI1(I1L11L i1l11l) {
        char[] cArr = i1l11l.f360ILlLl;
        for (AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this; abstractC3741ILlMo581i1lL1l != null; abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l()) {
            I1L11L[] i1l11lArrLiIi = abstractC3741ILlMo581i1lL1l.liIi();
            long jI1i1LL1 = I1i1LL1(cArr, i1l11lArrLiIi);
            if (jI1i1LL1 >= 0) {
                int i = (int) (jI1i1LL1 >> 32);
                for (int i2 = (int) jI1i1LL1; i2 <= i; i2++) {
                    if (i1l11lArrLiIi[i2].m521l(i1l11l)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean ll1l() {
        return (this.f18398iLLILi & C.BUFFER_FLAG_FIRST_SAMPLE) != 0;
    }

    public char[] llIl(IL il2) {
        StringBuffer stringBuffer = new StringBuffer(10);
        if (li()) {
            stringBuffer.append(mo764lliiI1().mo591iIIi1(il2, false));
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            mo14771IlLLl(stringBuffer, il2);
            stringBuffer.append(this.f32434iIL);
        } else {
            char[][] cArr = this.f32435l1;
            if (cArr != null) {
                int length = cArr.length;
                int i = 0;
                while (i < length - 1) {
                    stringBuffer.append(this.f32435l1[i]);
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    i++;
                }
                mo14771IlLLl(stringBuffer, il2);
                stringBuffer.append(this.f32435l1[i]);
            } else {
                mo14771IlLLl(stringBuffer, il2);
                char[] cArr2 = this.f32434iIL;
                if (cArr2 != null) {
                    stringBuffer.append(cArr2);
                } else {
                    stringBuffer.append(iIi1());
                }
            }
        }
        Lil[] lilArrMo14858ii1 = mo14858ii1();
        if (lilArrMo14858ii1 != null && lilArrMo14858ii1.length > 0) {
            stringBuffer.append(Typography.less);
            int length2 = lilArrMo14858ii1.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (i2 > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(lilArrMo14858ii1[i2].mo591iIIi1(il2, false));
            }
            stringBuffer.append(Typography.greater);
        }
        int length3 = stringBuffer.length();
        char[] cArr3 = new char[length3];
        stringBuffer.getChars(0, length3, cArr3, 0);
        return cArr3;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨L */
    public AbstractC3741ILl[] mo589L() {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II;
    }

    /* JADX INFO: renamed from: 丨LIL1li, reason: contains not printable characters */
    public final boolean m14786LIL1li() {
        return (this.f18398iLLILi & 2) != 0;
    }

    /* JADX INFO: renamed from: 丨Lill丨IL */
    public AbstractC3741ILl[] mo654LillIL() {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32402LIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public char[] mo591iIIi1(IL il2, boolean z) {
        return z ? mo14782li(il2) : llIl(il2);
    }

    /* JADX INFO: renamed from: 丨ii丨111i, reason: contains not printable characters */
    public boolean m14787ii111i() {
        long j = this.f18424ILlLl;
        return (512 & j) == 0 && (j & 256) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final boolean mo14788llI11I() {
        return (this.f18398iLLILi & 520) != 0 || (this.f18424ILlLl & 4) == 0;
    }

    /* JADX INFO: renamed from: 丨l丨L1, reason: contains not printable characters */
    public final boolean m14789lL1() {
        return (this.f18398iLLILi & 4) != 0;
    }

    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    public boolean m147901() {
        return (this.f18424ILlLl & 256) != 0;
    }

    /* JADX INFO: renamed from: 丨丨1l1丨 */
    public LlLLL[] mo6601l1() {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32405ii1IlLLL;
    }

    /* JADX INFO: renamed from: 丨丨I丨 */
    public LlLLL[] mo663I() {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32405ii1IlLLL;
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public static int m14766IiL(char[] cArr, char[] cArr2, int i, int i2) {
        int iMin = Math.min(i, i2);
        int i3 = 0;
        while (true) {
            int i4 = iMin - 1;
            if (iMin == 0) {
                return i - i2;
            }
            char c = cArr[i3];
            int i5 = i3 + 1;
            char c2 = cArr2[i3];
            if (c != c2) {
                return c - c2;
            }
            iMin = i4;
            i3 = i5;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I11II丨i */
    public boolean mo769I11IIi(Lil lil, boolean z) {
        if (m14776iLiliI(lil)) {
            return true;
        }
        Lil lilIIilII1 = iIilII1(lil);
        if (lilIIilII1 == null) {
            return false;
        }
        if (Lil.m14849iI1iI(lilIIilII1, lil)) {
            return true;
        }
        if (lil.m14851IL11L() && Lil.m14849iI1iI(lilIIilII1.mo569I1L11L(), lil.mo569I1L11L())) {
            return true;
        }
        Lil[] lilArrMo14858ii1 = lil.mo14858ii1();
        Lil[] lilArrMo14858ii12 = lilIIilII1.mo14858ii1();
        if (lilArrMo14858ii12 == null || lilArrMo14858ii1 == null || lilArrMo14858ii1.length != lilArrMo14858ii12.length) {
            return false;
        }
        for (int i = 0; i < lilArrMo14858ii1.length; i++) {
            if (!lilArrMo14858ii12[i].m14853LL(lilArrMo14858ii1[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public void I11li1(Il1iLLi.ILil[] iLilArr, boolean z) {
        II1(this, iLilArr, z);
    }

    public boolean I1II(AbstractC3741ILl abstractC3741ILl, boolean z) {
        AbstractC3741ILl[] abstractC3741ILlArr;
        AbstractC3741ILl[] abstractC3741ILlArr2;
        if (Lil.m14849iI1iI(this, abstractC3741ILl)) {
            return true;
        }
        AbstractC3741ILl[] abstractC3741ILlArr3 = null;
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this;
        int length = 0;
        do {
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = abstractC3741ILlMo581i1lL1l.mo589L();
            if (abstractC3741ILlArrMo589L != null && abstractC3741ILlArrMo589L != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                if (abstractC3741ILlArr3 == null) {
                    length = abstractC3741ILlArrMo589L.length;
                    abstractC3741ILlArr3 = abstractC3741ILlArrMo589L;
                } else {
                    int length2 = length + abstractC3741ILlArrMo589L.length;
                    if (length2 >= abstractC3741ILlArr3.length) {
                        abstractC3741ILlArr2 = new AbstractC3741ILl[length2 + 5];
                        System.arraycopy(abstractC3741ILlArr3, 0, abstractC3741ILlArr2, 0, length);
                    } else {
                        abstractC3741ILlArr2 = abstractC3741ILlArr3;
                    }
                    int i = length;
                    for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILlArrMo589L) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= i) {
                                abstractC3741ILlArr2[i] = abstractC3741ILl2;
                                i++;
                                break;
                            }
                            if (Lil.m14849iI1iI(abstractC3741ILl2, abstractC3741ILlArr2[i2])) {
                                break;
                            }
                            i2++;
                        }
                    }
                    abstractC3741ILlArr3 = abstractC3741ILlArr2;
                    length = i;
                }
            }
            if (!z) {
                break;
            }
            abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
        } while (abstractC3741ILlMo581i1lL1l != null);
        for (int i3 = 0; i3 < length; i3++) {
            AbstractC3741ILl abstractC3741ILl3 = abstractC3741ILlArr3[i3];
            if (abstractC3741ILl3.mo635iI1LI(abstractC3741ILl)) {
                return true;
            }
            AbstractC3741ILl[] abstractC3741ILlArrMo589L2 = abstractC3741ILl3.mo589L();
            if (abstractC3741ILlArrMo589L2 != null && abstractC3741ILlArrMo589L2 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                int length3 = length + abstractC3741ILlArrMo589L2.length;
                if (length3 >= abstractC3741ILlArr3.length) {
                    abstractC3741ILlArr = new AbstractC3741ILl[length3 + 5];
                    System.arraycopy(abstractC3741ILlArr3, 0, abstractC3741ILlArr, 0, length);
                } else {
                    abstractC3741ILlArr = abstractC3741ILlArr3;
                }
                int i4 = length;
                for (AbstractC3741ILl abstractC3741ILl4 : abstractC3741ILlArrMo589L2) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            abstractC3741ILlArr[i4] = abstractC3741ILl4;
                            i4++;
                            break;
                        }
                        if (Lil.m14849iI1iI(abstractC3741ILl4, abstractC3741ILlArr[i5])) {
                            break;
                        }
                        i5++;
                    }
                }
                abstractC3741ILlArr3 = abstractC3741ILlArr;
                length = i4;
            }
        }
        return false;
    }

    public char[] I1Iili1() {
        if (li()) {
            return p046LIIi.ILil.m1965lIiI(mo764lliiI1().I1Iili1(), mo550LIIlL(), FilenameUtils.EXTENSION_SEPARATOR);
        }
        return mo550LIIlL();
    }

    public I1L11L[] I1LilL(AbstractC1188ili abstractC1188ili, boolean z, boolean z2) throws InvalidInputException {
        int length;
        int length2;
        if (LII() && Lil()) {
            I1L11L[] i1l11lArrLiIi = liIi();
            I1L11L[] i1l11lArr = new I1L11L[0];
            int i = 0;
            int i2 = 0;
            for (AbstractC3741ILl abstractC3741ILl : mo589L()) {
                I1L11L[] i1l11lArrI1LilL = abstractC3741ILl.I1LilL(abstractC1188ili, z, false);
                if (i1l11lArrI1LilL == null) {
                    length2 = 0;
                } else {
                    length2 = i1l11lArrI1LilL.length;
                }
                if (length2 != 0) {
                    int i3 = i2 + length2;
                    if (i < i3) {
                        I1L11L[] i1l11lArr2 = new I1L11L[i3];
                        System.arraycopy(i1l11lArr, 0, i1l11lArr2, 0, i2);
                        i1l11lArr = i1l11lArr2;
                        i = i3;
                    }
                    System.arraycopy(i1l11lArrI1LilL, 0, i1l11lArr, i2, length2);
                    i2 = i3;
                }
            }
            C3742il c3742ilLlliI = abstractC1188ili.llliI();
            if (i1l11lArrLiIi == null) {
                length = 0;
            } else {
                length = i1l11lArrLiIi.length;
            }
            for (int i4 = 0; i4 < length; i4++) {
                I1L11L i1l11l = i1l11lArrLiIi[i4];
                if (i1l11l != null && !i1l11l.m516i11LL() && !i1l11l.ILI1Ll(abstractC1188ili) && !i1l11l.I1IILIIL()) {
                    if (i1l11l.Lil()) {
                        int i5 = 0;
                        while (i5 < i2) {
                            I1L11L i1l11l2 = i1l11lArr[i5];
                            if (i1l11l2 != null && iIilII1.m730ill(i1l11l, i1l11l2, c3742ilLlliI) && i5 < i2 - 1) {
                                System.arraycopy(i1l11lArr, i5 + 1, i1l11lArr, i5, i2 - i5);
                            } else {
                                i5++;
                            }
                        }
                        if (!z2 || !i1l11l.iI()) {
                            if (i2 == i) {
                                i += 16;
                                I1L11L[] i1l11lArr3 = new I1L11L[i];
                                System.arraycopy(i1l11lArr, 0, i1l11lArr3, 0, i2);
                                i1l11lArr = i1l11lArr3;
                            }
                            if (c3742ilLlliI.f18600i1i.f19117iiIIi11) {
                                LL1IL.m610iILLL1(i1l11l, abstractC1188ili);
                            }
                            i1l11lArr[i2] = i1l11l;
                            i2++;
                        }
                    } else {
                        throw new InvalidInputException("Not a functional interface");
                    }
                }
            }
            int i6 = 0;
            while (i6 < i2) {
                I1L11L i1l11l3 = i1l11lArr[i6];
                if (!Lil.m14849iI1iI(i1l11l3.f21552lili, this)) {
                    int i7 = 0;
                    while (i7 < i2) {
                        I1L11L i1l11l4 = i1l11lArr[i7];
                        if (i6 != i7 && !Lil.m14849iI1iI(i1l11l4.f21552lili, this) && (i1l11l3 == i1l11l4 || iIilII1.m730ill(i1l11l3, i1l11l4, c3742ilLlliI))) {
                            i2--;
                            if (i7 < i2) {
                                System.arraycopy(i1l11lArr, i7 + 1, i1l11lArr, i7, i2 - i7);
                            }
                            i7--;
                            if (i7 < i6) {
                                i6--;
                            }
                        }
                        i7++;
                    }
                    if (z2 && i1l11l3.iI()) {
                        i2--;
                        if (i6 < i2) {
                            System.arraycopy(i1l11lArr, i6 + 1, i1l11lArr, i6, i2 - i6);
                        }
                        i6--;
                    }
                }
                i6++;
            }
            if (i2 < i) {
                I1L11L[] i1l11lArr4 = new I1L11L[i2];
                System.arraycopy(i1l11lArr, 0, i1l11lArr4, 0, i2);
                return i1l11lArr4;
            }
            return i1l11lArr;
        }
        throw new InvalidInputException("Not a functional interface");
    }

    public I1L11L[] II() {
        return liIi();
    }

    public char[] Ii(boolean z) {
        char[] cArrLil;
        LlLI1[] llLI1ArrMo636iiLL;
        boolean z2;
        if (li()) {
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
            if (z && m14772LI1l()) {
                z2 = true;
            } else {
                z2 = false;
            }
            cArrLil = p046LIIi.ILil.m1965lIiI(abstractC3741ILlMo764lliiI1.Ii(z2), this.f32434iIL, FilenameUtils.EXTENSION_SEPARATOR);
        } else {
            cArrLil = p046LIIi.ILil.Lil(this.f32435l1, FilenameUtils.EXTENSION_SEPARATOR);
        }
        if (z && (llLI1ArrMo636iiLL = mo636iiLL()) != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i) {
            StringBuffer stringBuffer = new StringBuffer(10);
            stringBuffer.append(cArrLil);
            stringBuffer.append(Typography.less);
            int length = llLI1ArrMo636iiLL.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(llLI1ArrMo636iiLL[i].iIi1());
            }
            stringBuffer.append(Typography.greater);
            int length2 = stringBuffer.length();
            char[] cArr = new char[length2];
            stringBuffer.getChars(0, length2, cArr, 0);
            return cArr;
        }
        return cArrLil;
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public char[] m14770IlILil(LlLI1[] llLI1Arr) {
        boolean z;
        if (li() && m14772LI1l() && (mo764lliiI1().f18398iLLILi & 1073741824) != 0) {
            z = true;
        } else {
            z = false;
        }
        LlLI1[] llLI1Arr2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i;
        if (llLI1Arr == llLI1Arr2 && !z) {
            return Li();
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        if (z) {
            char[] cArrMo578ili11 = mo764lliiI1().mo578ili11();
            stringBuffer.append(cArrMo578ili11, 0, cArrMo578ili11.length - 1);
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            stringBuffer.append(this.f32434iIL);
        } else {
            char[] cArrLi = Li();
            stringBuffer.append(cArrLi, 0, cArrLi.length - 1);
        }
        if (llLI1Arr == llLI1Arr2) {
            stringBuffer.append(';');
        } else {
            stringBuffer.append(Typography.less);
            for (LlLI1 llLI1 : llLI1Arr) {
                stringBuffer.append(llLI1.mo578ili11());
            }
            stringBuffer.append(">;");
        }
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    public void Ili(C3742il c3742il) {
        c3742il.ILI1Ll(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a5, code lost:
    
        if (r9.m14879li1(mo764lliiI1().mo569I1L11L()) != false) goto L52;
     */
    /* JADX INFO: renamed from: I丨丨iILI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo960IiILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl r9, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl r10) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl.mo960IiILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l):boolean");
    }

    public I1L11L[] L11LlL(char[] cArr, int i) {
        return mo632LlLiLL(cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public boolean mo627L111(AbstractC1188ili abstractC1188ili) {
        AbstractC3741ILl abstractC3741ILl;
        if (m14781l1iII()) {
            return true;
        }
        AbstractC3741ILl abstractC3741ILlM922lL = abstractC1188ili.m922lL();
        if (Lil.m14849iI1iI(abstractC3741ILlM922lL, this)) {
            return true;
        }
        if (abstractC3741ILlM922lL == null) {
            if (!m14786LIL1li() && abstractC1188ili.m880LlIl() == this.f18399lll) {
                return true;
            }
            return false;
        }
        if (m14789lL1()) {
            if (abstractC3741ILlM922lL.f18399lll == this.f18399lll) {
                return true;
            }
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
            if (abstractC3741ILlMo764lliiI1 == null) {
                return false;
            }
            Lil lilMo569I1L11L = abstractC3741ILlMo764lliiI1.mo569I1L11L();
            Lil lilMo569I1L11L2 = abstractC3741ILlM922lL.mo569I1L11L();
            while (!Lil.m14849iI1iI(lilMo569I1L11L, abstractC3741ILlM922lL) && lilMo569I1L11L2.iIilII1(lilMo569I1L11L) == null) {
                lilMo569I1L11L2 = lilMo569I1L11L2.mo764lliiI1();
                if (lilMo569I1L11L2 == null) {
                    return false;
                }
            }
            return true;
        }
        if (m14786LIL1li()) {
            AbstractC3741ILl abstractC3741ILlMo764lliiI12 = abstractC3741ILlM922lL.mo764lliiI1();
            while (true) {
                abstractC3741ILl = abstractC3741ILlM922lL;
                abstractC3741ILlM922lL = abstractC3741ILlMo764lliiI12;
                if (abstractC3741ILlM922lL == null) {
                    break;
                }
                abstractC3741ILlMo764lliiI12 = abstractC3741ILlM922lL.mo764lliiI1();
            }
            AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) mo569I1L11L();
            AbstractC3741ILl abstractC3741ILlMo764lliiI13 = abstractC3741ILl2.mo764lliiI1();
            while (true) {
                AbstractC3741ILl abstractC3741ILl3 = abstractC3741ILlMo764lliiI13;
                AbstractC3741ILl abstractC3741ILl4 = abstractC3741ILl2;
                abstractC3741ILl2 = abstractC3741ILl3;
                if (abstractC3741ILl2 == null) {
                    return Lil.m14849iI1iI(abstractC3741ILl, abstractC3741ILl4);
                }
                abstractC3741ILlMo764lliiI13 = abstractC3741ILl2.mo764lliiI1();
            }
        } else {
            if (abstractC3741ILlM922lL.f18399lll == this.f18399lll) {
                return true;
            }
            return false;
        }
    }

    public boolean LI1(LiL1 liL1) {
        if (m14781l1iII()) {
            return true;
        }
        if (!m14786LIL1li() && liL1 == this.f18399lll) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public boolean m14772LI1l() {
        if (li() && !mo14788llI11I()) {
            return true;
        }
        if (mo14850IIiI() != null) {
            return !r0.m516i11LL();
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LL(Lil lil, AbstractC1188ili abstractC1188ili) {
        if (Lil.m14849iI1iI(lil, this) || lil.f18423lilIL == 1) {
            return true;
        }
        l lVar = this.f18401lLILiL;
        if (lVar == null) {
            this.f18401lLILiL = new l(3);
        } else {
            Object objILil = lVar.ILil(lil);
            if (objILil != null) {
                if (objILil == Boolean.TRUE) {
                    return true;
                }
                return false;
            }
        }
        this.f18401lLILiL.Ilil(lil, Boolean.FALSE);
        if (LiiLI(lil, abstractC1188ili)) {
            this.f18401lLILiL.Ilil(lil, Boolean.TRUE);
            return true;
        }
        if (abstractC1188ili == null && (this instanceof LlLI1) && (((LlLI1) this).f18430Lilil instanceof lIiI)) {
            this.f18401lLILiL.Ilil(lil, null);
        }
        return false;
    }

    public AbstractC3741ILl Li1iLi(char[] cArr) {
        AbstractC3741ILl[] abstractC3741ILlArrMo654LillIL = mo654LillIL();
        int iIlll = illl(cArr, abstractC3741ILlArrMo654LillIL);
        if (iIlll >= 0) {
            return abstractC3741ILlArrMo654LillIL[iIlll];
        }
        return null;
    }

    public final boolean LiiLI(Lil lil, AbstractC1188ili abstractC1188ili) {
        ILLIi iLLIiM924llI11I;
        Lil lil2;
        if (Lil.m14849iI1iI(lil, this) || lil.f18423lilIL == 1 || mo635iI1LI(lil)) {
            return true;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 4 && iMo507llL1ii != 260 && iMo507llL1ii != 1028 && iMo507llL1ii != 2052) {
            if (iMo507llL1ii != 4100) {
                if (iMo507llL1ii != 32772) {
                    return false;
                }
            } else {
                if (lil.LI11() && (lil2 = ((iIi1) lil).f439LL1L11) != null) {
                    if (lil2.I1IILIIL()) {
                        return false;
                    }
                    return Liil1L1l(lil2);
                }
                if ((lil instanceof LIll) && abstractC1188ili != null && (iLLIiM924llI11I = abstractC1188ili.m924llI11I()) != null) {
                    p18811.Lil lil3 = iLLIiM924llI11I.f370lL;
                    if ((lil3 instanceof iIlLiL) && ((iIlLiL) lil3).f18269l != null) {
                        return true;
                    }
                }
            }
        }
        int iMo507llL1ii2 = mo507llL1ii();
        if ((iMo507llL1ii2 == 260 || iMo507llL1ii2 == 1028 || iMo507llL1ii2 == 2052) && Lil.m14849iI1iI(mo569I1L11L(), lil.mo569I1L11L())) {
            return false;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil;
        if (abstractC3741ILl.LIlLi()) {
            AbstractC3741ILl[] abstractC3741ILlArr = ((C0018) abstractC3741ILl).f526IIL;
            for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILlArr) {
                if (!Liil1L1l(abstractC3741ILl2)) {
                    return false;
                }
            }
            return true;
        }
        if (abstractC3741ILl.LII()) {
            if (I1II(abstractC3741ILl, true)) {
                return true;
            }
            if ((this instanceof LlLI1) && abstractC1188ili != null) {
                Lil lil4 = ((LlLI1) this).f18430Lilil;
                if (lil4 instanceof lIiI) {
                    return lil4.mo773LLlI1(abstractC1188ili, -1, -1).Liil1L1l(abstractC3741ILl);
                }
            }
        }
        if (LII()) {
            return false;
        }
        return abstractC3741ILl.mo595lilI(this);
    }

    public boolean iIli(AbstractC3741ILl abstractC3741ILl) {
        LL llM14765lIiILl1 = m14765lIiILl1(this);
        LL llM14765lIiILl12 = m14765lIiILl1(abstractC3741ILl);
        if (llM14765lIiILl1 != null && llM14765lIiILl12 != null) {
            return llM14765lIiILl1.LIL(llM14765lIiILl12);
        }
        return false;
    }

    /* JADX INFO: renamed from: iLiliI丨, reason: contains not printable characters */
    public boolean m14776iLiliI(Lil lil) {
        AbstractC3741ILl[] abstractC3741ILlArrII;
        if (Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        if (lil instanceof iIi1) {
            Lil lil2 = ((iIi1) lil).f439LL1L11;
            if (lil2 != null && mo769I11IIi(lil2, false)) {
                return true;
            }
            return false;
        }
        if (!(lil instanceof AbstractC3741ILl) || (abstractC3741ILlArrII = ((AbstractC3741ILl) lil).iI()) == null) {
            return false;
        }
        for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArrII) {
            if (!mo769I11IIi(abstractC3741ILl, false)) {
                return false;
            }
        }
        return true;
    }

    public char[] iiLIL(boolean z) {
        char[] cArrM1965lIiI;
        LlLI1[] llLI1ArrMo636iiLL;
        boolean z2;
        if (li()) {
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
            if (z && m14772LI1l()) {
                z2 = true;
            } else {
                z2 = false;
            }
            cArrM1965lIiI = p046LIIi.ILil.m1965lIiI(abstractC3741ILlMo764lliiI1.iiLIL(z2), this.f32434iIL, FilenameUtils.EXTENSION_SEPARATOR);
        } else {
            cArrM1965lIiI = this.f32434iIL;
        }
        if (z && (llLI1ArrMo636iiLL = mo636iiLL()) != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i) {
            StringBuffer stringBuffer = new StringBuffer(10);
            stringBuffer.append(cArrM1965lIiI);
            stringBuffer.append(Typography.less);
            int length = llLI1ArrMo636iiLL.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(llLI1ArrMo636iiLL[i].mo520lL());
            }
            stringBuffer.append(Typography.greater);
            int length2 = stringBuffer.length();
            char[] cArr = new char[length2];
            stringBuffer.getChars(0, length2, cArr, 0);
            return cArr;
        }
        return cArrM1965lIiI;
    }

    public int il() {
        if (mo14788llI11I() || mo764lliiI1() == null) {
            return 0;
        }
        return 1;
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public LlLI1 m14777il1L(char[] cArr) {
        LlLI1[] llLI1ArrMo636iiLL = mo636iiLL();
        int length = llLI1ArrMo636iiLL.length;
        do {
            length--;
            if (length < 0) {
                return null;
            }
        } while (!p046LIIi.ILil.I11li1(llLI1ArrMo636iiLL[length].f32434iIL, cArr));
        return llLI1ArrMo636iiLL[length];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨iiL丨 */
    public boolean mo579iliiL(boolean z) {
        AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
        if (abstractC3741ILlMo764lliiI1 != null && !abstractC3741ILlMo764lliiI1.mo579iliiL(z)) {
            return false;
        }
        return super.mo579iliiL(z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public boolean mo14779iILiiLl(AbstractC1188ili abstractC1188ili) {
        I1L11L i1l11lMo770iiIIi11;
        if (LII() && (i1l11lMo770iiIIi11 = mo770iiIIi11(abstractC1188ili, true)) != null && i1l11lMo770iiIIi11.Lil()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i丨L丨iiI, reason: contains not printable characters */
    public final boolean m14780iLiiI() {
        if (lI1I1()) {
            return true;
        }
        for (AbstractC3741ILl abstractC3741ILlMo764lliiI1 = this; abstractC3741ILlMo764lliiI1 != null; abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1()) {
            if ((abstractC3741ILlMo764lliiI1.f18398iLLILi & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    public int lILIlI() {
        return mo663I().length;
    }

    public AbstractC3741ILl[] ll1i() {
        AbstractC3741ILl abstractC3741ILlMo764lliiI1;
        if (mo14788llI11I() || (abstractC3741ILlMo764lliiI1 = mo764lliiI1()) == null) {
            return null;
        }
        return new AbstractC3741ILl[]{abstractC3741ILlMo764lliiI1};
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public final int m14784llL1() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public boolean m14785L1l(AbstractC3741ILl abstractC3741ILl) {
        AbstractC3741ILl[] abstractC3741ILlArr;
        AbstractC3741ILl[] abstractC3741ILlArr2;
        if (Lil.m14849iI1iI(this, abstractC3741ILl)) {
            return false;
        }
        AbstractC3741ILl[] abstractC3741ILlArr3 = null;
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = this;
        int length = 0;
        do {
            Lil lilIIilII1 = abstractC3741ILl.iIilII1(abstractC3741ILlMo581i1lL1l);
            if (lilIIilII1 != null && lilIIilII1.mo772i(abstractC3741ILlMo581i1lL1l)) {
                return true;
            }
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = abstractC3741ILlMo581i1lL1l.mo589L();
            if (abstractC3741ILlArrMo589L != null && abstractC3741ILlArrMo589L != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                if (abstractC3741ILlArr3 == null) {
                    length = abstractC3741ILlArrMo589L.length;
                    abstractC3741ILlArr3 = abstractC3741ILlArrMo589L;
                } else {
                    int length2 = length + abstractC3741ILlArrMo589L.length;
                    if (length2 >= abstractC3741ILlArr3.length) {
                        abstractC3741ILlArr2 = new AbstractC3741ILl[length2 + 5];
                        System.arraycopy(abstractC3741ILlArr3, 0, abstractC3741ILlArr2, 0, length);
                    } else {
                        abstractC3741ILlArr2 = abstractC3741ILlArr3;
                    }
                    int i = length;
                    for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILlArrMo589L) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= i) {
                                abstractC3741ILlArr2[i] = abstractC3741ILl2;
                                i++;
                                break;
                            }
                            if (Lil.m14849iI1iI(abstractC3741ILl2, abstractC3741ILlArr2[i2])) {
                                break;
                            }
                            i2++;
                        }
                    }
                    abstractC3741ILlArr3 = abstractC3741ILlArr2;
                    length = i;
                }
            }
            abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
        } while (abstractC3741ILlMo581i1lL1l != null);
        for (int i3 = 0; i3 < length; i3++) {
            AbstractC3741ILl abstractC3741ILl3 = abstractC3741ILlArr3[i3];
            if (Lil.m14849iI1iI(abstractC3741ILl3, abstractC3741ILl)) {
                return false;
            }
            Lil lilIIilII12 = abstractC3741ILl.iIilII1(abstractC3741ILl3);
            if (lilIIilII12 != null && lilIIilII12.mo772i(abstractC3741ILl3)) {
                return true;
            }
            AbstractC3741ILl[] abstractC3741ILlArrMo589L2 = abstractC3741ILl3.mo589L();
            if (abstractC3741ILlArrMo589L2 != null && abstractC3741ILlArrMo589L2 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                int length3 = length + abstractC3741ILlArrMo589L2.length;
                if (length3 >= abstractC3741ILlArr3.length) {
                    abstractC3741ILlArr = new AbstractC3741ILl[length3 + 5];
                    System.arraycopy(abstractC3741ILlArr3, 0, abstractC3741ILlArr, 0, length);
                } else {
                    abstractC3741ILlArr = abstractC3741ILlArr3;
                }
                int i4 = length;
                for (AbstractC3741ILl abstractC3741ILl4 : abstractC3741ILlArrMo589L2) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            abstractC3741ILlArr[i4] = abstractC3741ILl4;
                            i4++;
                            break;
                        }
                        if (Lil.m14849iI1iI(abstractC3741ILl4, abstractC3741ILlArr[i5])) {
                            break;
                        }
                        i5++;
                    }
                }
                abstractC3741ILlArr3 = abstractC3741ILlArr;
                length = i4;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨il */
    public Il1iLLi.ILil[] mo518il() {
        return Ii11i(this);
    }

    /* JADX INFO: renamed from: 丨lilI */
    public boolean mo595lilI(AbstractC3741ILl abstractC3741ILl) {
        do {
            abstractC3741ILl = abstractC3741ILl.mo581i1lL1l();
            if (abstractC3741ILl == null) {
                return false;
            }
        } while (!abstractC3741ILl.mo635iI1LI(this));
        return true;
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public int m14791LllL() {
        int i = 0;
        for (LlLLL llLLL : mo663I()) {
            if ((llLLL.f472lilIL & 16384) != 0) {
                i++;
            }
        }
        return i;
    }

    public AbstractC3741ILl() {
    }
}
