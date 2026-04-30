package Il1iLLi;

import androidx.media3.common.C;
import java.util.List;
import java.util.Set;
import kotlin.text.Typography;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p185lil.li1Ii1i;
import p18811.IL;

/* JADX INFO: renamed from: Il1iLLi.Il丨iLL1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IliLL1i extends AbstractC3741ILl {

    /* JADX INFO: renamed from: I1IL丨II1, reason: contains not printable characters */
    public boolean f375I1ILII1 = false;

    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public AbstractC3741ILl f376IIL;

    /* JADX INFO: renamed from: I丨ilL丨丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 f377IilL;

    /* JADX INFO: renamed from: LIIL, reason: collision with root package name */
    public char[] f21569LIIL;

    /* JADX INFO: renamed from: LIii1II, reason: collision with root package name */
    public AbstractC3741ILl[] f21570LIii1II;

    /* JADX INFO: renamed from: LL丨il1iI, reason: contains not printable characters */
    public int f378LLil1iI;

    /* JADX INFO: renamed from: 丨LL1L11丨, reason: contains not printable characters */
    public C3742il f379LL1L11;

    /* JADX INFO: renamed from: 丨LLi1丨丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f380LLi1;

    /* JADX INFO: renamed from: 丨Li丨lil, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f381Lilil;

    /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
    public int f382LlI1;

    /* JADX INFO: renamed from: 丨li丨lli, reason: contains not printable characters */
    public AbstractC3741ILl f383lilli;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean I11L() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void mo570ILLIi() {
        this.f375I1ILII1 = false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LL1IL() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public boolean mo574LllI11() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo569I1L11L() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
        if (lilArr != null) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f381Lilil;
            return lil.f18423lilIL == 1 ? lilArr[0].mo569I1L11L() : lil.mo569I1L11L();
        }
        if (this.f378LLil1iI == 1) {
            return this.f381Lilil.mo569I1L11L();
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1LIii = LIii();
        return llLI1LIii != null ? llLI1LIii.mo569I1L11L() : this.f376IIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo571IliLL1i(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        boolean zLIlIl;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo571IliLL1i = this.f381Lilil;
        if (lilMo571IliLL1i != null) {
            lilMo571IliLL1i = lilMo571IliLL1i.mo571IliLL1i(lIll, lil);
            zLIlIl = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lilMo571IliLL1i, this.f381Lilil);
        } else {
            zLIlIl = false;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilMo571IliLL1i;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = null;
        if (lilArr != null) {
            int length = lilArr.length;
            if (zLIlIl) {
                lilArr2 = new AbstractC3741ILl[length];
                System.arraycopy(lilArr, 0, lilArr2, 0, length);
            }
            for (int i = 0; i < length; i++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = this.f380LLi1[i];
                if (lil3 != null) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo571IliLL1i2 = lil3.mo571IliLL1i(lIll, lil);
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lilMo571IliLL1i2, this.f380LLi1[i])) {
                        if (lilArr2 == null) {
                            AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[length];
                            System.arraycopy(this.f380LLi1, 0, abstractC3741ILlArr, 0, length);
                            lilArr2 = abstractC3741ILlArr;
                        }
                        lilArr2[i] = lilMo571IliLL1i2;
                    }
                }
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr2;
        return zLIlIl | (lilArr3 != null) ? this.f379LL1L11.LLL(this.f376IIL, this.f382LlI1, lil2, lilArr3, this.f378LLil1iI) : this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: I丨1丨丨丨ii, reason: contains not printable characters */
    public boolean mo572I1ii() {
        return (this.f383lilli == null || this.f21570LIii1II == null) ? false : true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        char[] cArrMo482IiL = this.f376IIL.mo482IiL(false);
        char[] charArray = (String.valueOf(AbstractJsonLexerKt.BEGIN_OBJ) + String.valueOf(this.f382LlI1) + AbstractJsonLexerKt.END_OBJ).toCharArray();
        int i = this.f378LLil1iI;
        return p046LIIi.ILil.m1943ILl(cArrMo482IiL, charArray, i != 0 ? i != 1 ? p046LIIi.ILil.m1954Ll1(TypeConstants.f32574llI, this.f381Lilil.mo482IiL(false)) : p046LIIi.ILil.m1954Ll1(TypeConstants.f18484L1l, this.f381Lilil.mo482IiL(false)) : TypeConstants.f18517l1IIi1);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean L1iI1(int i) {
        if (this.f32433IiIllLI == 134217728) {
            this.f32433IiIllLI = 0;
            AbstractC3741ILl abstractC3741ILl = this.f383lilli;
            if (abstractC3741ILl != null && abstractC3741ILl.L1iI1(-134217729)) {
                this.f32433IiIllLI |= this.f383lilli.f32433IiIllLI & 1811;
            }
            AbstractC3741ILl[] abstractC3741ILlArr = this.f21570LIii1II;
            if (abstractC3741ILlArr != null) {
                int length = abstractC3741ILlArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f21570LIii1II[i2].L1iI1(-134217729)) {
                        this.f32433IiIllLI |= this.f21570LIii1II[i2].f32433IiIllLI & 1811;
                    }
                }
            }
        }
        return (i & this.f32433IiIllLI) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIl丨丨L */
    public char[] mo550LIIlL() {
        int i = this.f378LLil1iI;
        return i != 0 ? i != 1 ? p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18574LLlI1, this.f381Lilil.mo550LIIlL()) : p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18567, this.f381Lilil.mo550LIIlL()) : TypeConstants.f18465L111;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 LIii() {
        if (this.f377IilL == null) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1ArrMo636iiLL = this.f376IIL.mo636iiLL();
            int i = this.f382LlI1;
            if (i < llLI1ArrMo636iiLL.length) {
                this.f377IilL = llLI1ArrMo636iiLL[i];
            }
        }
        return this.f377IilL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LLL() {
        if (this.f375I1ILII1) {
            return false;
        }
        this.f375I1ILII1 = true;
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public char[] Li() {
        char[] cArr = this.f32432I1iIi;
        return cArr == null ? this.f378LLil1iI != 1 ? LIii().Li() : this.f381Lilil.Li() : cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo573LilI(AbstractC1188ili abstractC1188ili) {
        int length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr;
        if ((this.f18424ILlLl & LockFreeTaskQueueCore.CLOSED_MASK) == 0) {
            return this;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f381Lilil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo573LilI = lil != null ? lil.mo573LilI(abstractC1188ili) : null;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f380LLi1;
        if (lilArr2 == null) {
            lilArr = null;
            length = 0;
        } else {
            length = lilArr2.length;
            lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
        }
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f380LLi1[i];
            lilArr[i] = lil2 == null ? null : lil2.mo573LilI(abstractC1188ili);
        }
        return abstractC1188ili.llliI().m14926iI1iI(this.f376IIL, this.f382LlI1, lilMo573LilI, lilArr, this.f378LLil1iI, m14856iILilI());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean Ll1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i) {
        if (this.f375I1ILII1) {
            return false;
        }
        this.f375I1ILII1 = true;
        try {
            if (super.Ll1(lilArr, i)) {
                return true;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f381Lilil;
            if (lil != null && lil.Ll1(lilArr, -1)) {
                return true;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f380LLi1;
            if (lilArr2 != null) {
                int length = lilArr2.length;
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f380LLi1[i2].Ll1(lilArr, -1)) {
                        return true;
                    }
                }
            }
            return false;
        } finally {
            this.f375I1ILII1 = false;
        }
    }

    public long Ll11(AbstractC1188ili abstractC1188ili, li1Ii1i li1ii1i) {
        long j;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr;
        Annotation annotationIlll;
        Annotation annotationIlll2;
        ILil[] iLilArr = this.f18425II;
        if (iLilArr != null) {
            j = 0;
            for (ILil iLil : iLilArr) {
                if (iLil != null) {
                    if (iLil.f21567IL1Iii.m14773LII1(64)) {
                        if ((j & 72057594037927936L) == 0) {
                            j |= 36028797018963968L;
                        } else if (li1ii1i != null && (annotationIlll2 = li1ii1i.illl(36028797018963968L)) != null) {
                            abstractC1188ili.mo559IlL1ll1().m15868I11IIi(annotationIlll2);
                        }
                    } else if (iLil.f21567IL1Iii.m14773LII1(32)) {
                        if ((j & 36028797018963968L) == 0) {
                            j |= 72057594037927936L;
                        } else if (li1ii1i != null && (annotationIlll = li1ii1i.illl(72057594037927936L)) != null) {
                            abstractC1188ili.mo559IlL1ll1().m15868I11IIi(annotationIlll);
                        }
                    }
                }
            }
        } else {
            j = 0;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f381Lilil;
        if (lil != null && lil.Lil()) {
            long j2 = this.f381Lilil.f18424ILlLl;
            long j3 = 108086391056891904L & j2;
            if (j3 != 0) {
                if (this.f378LLil1iI != 2) {
                    if ((j2 & 72057594037927936L) != 0) {
                        if (j == 0) {
                            j = 72057594037927936L;
                        } else if (li1ii1i != null && (j & 36028797018963968L) != 0) {
                            Annotation annotationIlll3 = li1ii1i.f17968i1i.illl(j3);
                            if (annotationIlll3 == null) {
                                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIlILI = this.f381Lilil.IlILI();
                                this.f381Lilil = lilIlILI;
                                li1ii1i.f17968i1i.f32223LlIILI = lilIlILI;
                            } else {
                                abstractC1188ili.mo559IlL1ll1().lI11lLL(annotationIlll3, j);
                            }
                        }
                    }
                    if (j == 0 && (lilArr = this.f380LLi1) != null) {
                        int length = lilArr.length;
                        for (int i = 0; i < length; i++) {
                            if ((this.f380LLi1[i].f18424ILlLl & 72057594037927936L) != 0) {
                                return 72057594037927936L;
                            }
                        }
                    }
                } else if ((j2 & 36028797018963968L) != 0) {
                    if (j == 0) {
                        return 36028797018963968L;
                    }
                    if (li1ii1i != null && (j & 72057594037927936L) != 0) {
                        Annotation annotationIlll4 = li1ii1i.f17968i1i.illl(j3);
                        if (annotationIlll4 != null) {
                            abstractC1188ili.mo559IlL1ll1().lI11lLL(annotationIlll4, j);
                            return j;
                        }
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIlILI2 = this.f381Lilil.IlILI();
                        this.f381Lilil = lilIlILI2;
                        li1ii1i.f17968i1i.f32223LlIILI = lilIlILI2;
                        return j;
                    }
                }
            }
        }
        return j;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public List mo575L1l(List list) {
        return (this.f18424ILlLl & 128) != 0 ? this.f381Lilil.mo575L1l(list) : list;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo576LlLLL() {
        return this.f381Lilil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public int hashCode() {
        return this.f376IIL.hashCode();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        int i = this.f378LLil1iI;
        if (i == 0) {
            return TypeConstants.f18465L111;
        }
        if (i != 1) {
            return p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18574LLlI1, this.f381Lilil.iIi1());
        }
        if (this.f380LLi1 == null) {
            return p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18567, this.f381Lilil.iIi1());
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append(this.f381Lilil.iIi1());
        int length = this.f380LLi1.length;
        for (int i2 = 0; i2 < length; i2++) {
            stringBuffer.append(Typography.amp);
            stringBuffer.append(this.f380LLi1[i2].iIi1());
        }
        int length2 = stringBuffer.length();
        char[] cArr = new char[length2];
        stringBuffer.getChars(0, length2, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public char[] mo578ili11() {
        if (this.f21569LIIL == null) {
            int i = this.f378LLil1iI;
            if (i == 0) {
                this.f21569LIIL = TypeConstants.f18517l1IIi1;
            } else if (i != 1) {
                this.f21569LIIL = p046LIIi.ILil.m1954Ll1(TypeConstants.f32574llI, this.f381Lilil.mo578ili11());
            } else {
                this.f21569LIIL = p046LIIi.ILil.m1954Ll1(TypeConstants.f18484L1l, this.f381Lilil.mo578ili11());
            }
        }
        return this.f21569LIIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public boolean mo579iliiL(boolean z) {
        if (this.f375I1ILII1) {
            return true;
        }
        this.f375I1ILII1 = true;
        try {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f381Lilil;
            if (lil != null && !lil.mo579iliiL(z)) {
                return false;
            }
            AbstractC3741ILl abstractC3741ILl = this.f383lilli;
            if (abstractC3741ILl != null && !abstractC3741ILl.mo579iliiL(z)) {
                return false;
            }
            AbstractC3741ILl[] abstractC3741ILlArr = this.f21570LIii1II;
            if (abstractC3741ILlArr != null) {
                int length = abstractC3741ILlArr.length;
                for (int i = 0; i < length; i++) {
                    if (!this.f21570LIii1II[i].mo579iliiL(z)) {
                        return false;
                    }
                }
            }
            return true;
        } finally {
            this.f375I1ILII1 = false;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public AbstractC3741ILl mo581i1lL1l() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        if (this.f383lilli == null) {
            if (this.f378LLil1iI != 1 || this.f381Lilil.LII()) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1LIii = LIii();
                lil = llLI1LIii != null ? llLI1LIii.f18430Lilil : null;
            } else {
                lil = this.f381Lilil;
            }
            this.f383lilli = (!(lil instanceof AbstractC3741ILl) || lil.LII()) ? this.f379LL1L11.l1Lll(TypeConstants.f18510iLI, null) : (AbstractC3741ILl) lil;
        }
        return this.f383lilli;
    }

    /* JADX INFO: renamed from: i丨l, reason: contains not printable characters */
    public boolean m582il() {
        return this.f380LLi1 != null;
    }

    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public boolean m583ili(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        int i = this.f378LLil1iI;
        if (i == 0) {
            return true;
        }
        if (i != 1) {
            return lil.Liil1L1l(this.f381Lilil);
        }
        if (!lil.Liil1L1l(this.f381Lilil)) {
            return false;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
        int length = lilArr == null ? 0 : lilArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (!lil.Liil1L1l(this.f380LLi1[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void mo584l1IIi1(Set set) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f381Lilil;
        if (lil != null) {
            lil.mo584l1IIi1(set);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
        if (lilArr != null) {
            int length = lilArr.length;
            for (int i = 0; i < length; i++) {
                this.f380LLi1[i].mo584l1IIi1(set);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int mo585lIII() {
        return this.f378LLil1iI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public AbstractC3741ILl llliI() {
        return this.f376IIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return this.f380LLi1 == null ? 516 : 8196;
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m5861ILLL1() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
        if (lilArr == null || lilArr.length == 0) {
            return this.f381Lilil;
        }
        AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[lilArr.length + 1];
        try {
            abstractC3741ILlArr[0] = (AbstractC3741ILl) this.f381Lilil;
            System.arraycopy(lilArr, 0, abstractC3741ILlArr, 1, lilArr.length);
            return this.f379LL1L11.m14960LLlI1(abstractC3741ILlArr);
        } catch (ArrayStoreException | ClassCastException unused) {
            return this.f381Lilil;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public void mo587IiIi(ILil[] iLilArr, boolean z) {
        this.f18424ILlLl |= 2097152;
        if (iLilArr != null && iLilArr.length != 0) {
            this.f18425II = iLilArr;
        }
        if (z) {
            ilii(null, null);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public int mo588IlL1ll1() {
        return this.f382LlI1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public AbstractC3741ILl[] mo589L() {
        if (this.f21570LIii1II == null) {
            if (LIii() != null) {
                this.f21570LIii1II = this.f377IilL.mo589L();
            } else {
                this.f21570LIii1II = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II;
            }
            if (this.f378LLil1iI == 1) {
                if (this.f381Lilil.LII()) {
                    AbstractC3741ILl[] abstractC3741ILlArr = this.f21570LIii1II;
                    int length = abstractC3741ILlArr.length;
                    AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[length + 1];
                    this.f21570LIii1II = abstractC3741ILlArr2;
                    System.arraycopy(abstractC3741ILlArr, 0, abstractC3741ILlArr2, 1, length);
                    this.f21570LIii1II[0] = (AbstractC3741ILl) this.f381Lilil;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
                if (lilArr != null) {
                    AbstractC3741ILl[] abstractC3741ILlArr3 = this.f21570LIii1II;
                    int length2 = abstractC3741ILlArr3.length;
                    int length3 = lilArr.length;
                    AbstractC3741ILl[] abstractC3741ILlArr4 = new AbstractC3741ILl[length2 + length3];
                    this.f21570LIii1II = abstractC3741ILlArr4;
                    System.arraycopy(abstractC3741ILlArr3, 0, abstractC3741ILlArr4, 0, length2);
                    for (int i = 0; i < length3; i++) {
                        this.f21570LIii1II[length2 + i] = (AbstractC3741ILl) this.f380LLi1[i];
                    }
                }
            }
        }
        return this.f21570LIii1II;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public long mo590iIli1() {
        if (!this.f375I1ILII1) {
            this.f375I1ILII1 = true;
            try {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f381Lilil;
                if (lil != null) {
                    this.f18424ILlLl |= lil.mo590iIli1();
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
                if (lilArr != null) {
                    int length = lilArr.length;
                    for (int i = 0; i < length; i++) {
                        this.f18424ILlLl |= this.f380LLi1[i].mo590iIli1();
                    }
                }
            } finally {
                this.f375I1ILII1 = false;
            }
        }
        return super.mo590iIli1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public char[] mo591iIIi1(IL il2, boolean z) {
        StringBuffer stringBuffer = new StringBuffer(10);
        mo14771IlLLl(stringBuffer, il2);
        int i = this.f378LLil1iI;
        if (i == 0) {
            stringBuffer.append(TypeConstants.f18465L111);
        } else if (i != 1) {
            stringBuffer.append(TypeConstants.f18465L111);
            stringBuffer.append(TypeConstants.f18574LLlI1);
            stringBuffer.append(this.f381Lilil.mo591iIIi1(il2, z));
        } else if (this.f380LLi1 == null) {
            stringBuffer.append(TypeConstants.f18465L111);
            stringBuffer.append(TypeConstants.f18567);
            stringBuffer.append(this.f381Lilil.mo591iIIi1(il2, z));
        } else {
            stringBuffer.append(this.f381Lilil.mo591iIIi1(il2, z));
            int length = this.f380LLi1.length;
            for (int i2 = 0; i2 < length; i2++) {
                stringBuffer.append(Typography.amp);
                stringBuffer.append(this.f380LLi1[i2].mo591iIIi1(il2, z));
            }
        }
        int length2 = stringBuffer.length();
        char[] cArr = new char[length2];
        stringBuffer.getChars(0, length2, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void mo592iILLl(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, iILLl iilll, int i) {
        if ((this.f18424ILlLl & 536870912) == 0 || lil == org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII || lil.mo507llL1ii() == 65540) {
            return;
        }
        if (lil.LI11()) {
            lil = ((iIi1) lil).f434I1ILII1;
        }
        int i2 = 0;
        if (i == 0) {
            int i3 = this.f378LLil1iI;
            if (i3 != 1) {
                if (i3 == 2 && lil.mo507llL1ii() == 516) {
                    IliLL1i iliLL1i = (IliLL1i) lil;
                    if (iliLL1i.f378LLil1iI != 2) {
                        return;
                    }
                    this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i.f381Lilil, iilll, 0);
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = iliLL1i.f380LLi1;
                    int length = lilArr == null ? 0 : lilArr.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i.f380LLi1[i4], iilll, 0);
                    }
                    return;
                }
                return;
            }
            int iMo507llL1ii = lil.mo507llL1ii();
            if (iMo507llL1ii != 516) {
                if (iMo507llL1ii != 8196) {
                    return;
                }
                IliLL1i iliLL1i2 = (IliLL1i) lil;
                this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i2.f381Lilil, iilll, 0);
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = iliLL1i2.f380LLi1;
                int length2 = lilArr2 == null ? 0 : lilArr2.length;
                for (int i5 = 0; i5 < length2; i5++) {
                    this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i2.f380LLi1[i5], iilll, 0);
                }
                return;
            }
            IliLL1i iliLL1i3 = (IliLL1i) lil;
            if (iliLL1i3.f378LLil1iI != 1) {
                return;
            }
            this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i3.f381Lilil, iilll, 0);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = iliLL1i3.f380LLi1;
            int length3 = lilArr3 == null ? 0 : lilArr3.length;
            for (int i6 = 0; i6 < length3; i6++) {
                this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i3.f380LLi1[i6], iilll, 0);
            }
            return;
        }
        if (i == 1) {
            int i7 = this.f378LLil1iI;
            if (i7 == 1) {
                int iMo507llL1ii2 = lil.mo507llL1ii();
                if (iMo507llL1ii2 == 516) {
                    IliLL1i iliLL1i4 = (IliLL1i) lil;
                    if (iliLL1i4.f378LLil1iI != 1) {
                        return;
                    }
                    this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i4.f381Lilil, iilll, 1);
                    return;
                }
                if (iMo507llL1ii2 != 8196) {
                    this.f381Lilil.mo592iILLl(abstractC1188ili, lil, iilll, 1);
                    return;
                }
                IliLL1i iliLL1i5 = (IliLL1i) lil;
                this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i5.f381Lilil, iilll, 1);
                int length4 = iliLL1i5.f380LLi1.length;
                while (i2 < length4) {
                    this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i5.f380LLi1[i2], iilll, 1);
                    i2++;
                }
                return;
            }
            if (i7 != 2) {
                return;
            }
            int iMo507llL1ii3 = lil.mo507llL1ii();
            if (iMo507llL1ii3 != 516) {
                if (iMo507llL1ii3 != 8196) {
                    this.f381Lilil.mo592iILLl(abstractC1188ili, lil, iilll, 2);
                    return;
                }
                return;
            }
            IliLL1i iliLL1i6 = (IliLL1i) lil;
            if (iliLL1i6.f378LLil1iI != 2) {
                return;
            }
            this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i6.f381Lilil, iilll, 2);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr4 = iliLL1i6.f380LLi1;
            int length5 = lilArr4 == null ? 0 : lilArr4.length;
            while (i2 < length5) {
                this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i6.f380LLi1[i2], iilll, 2);
                i2++;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        int i8 = this.f378LLil1iI;
        if (i8 != 1) {
            if (i8 == 2 && lil.mo507llL1ii() == 516) {
                IliLL1i iliLL1i7 = (IliLL1i) lil;
                if (iliLL1i7.f378LLil1iI != 2) {
                    return;
                }
                this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i7.f381Lilil, iilll, 2);
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr5 = iliLL1i7.f380LLi1;
                int length6 = lilArr5 == null ? 0 : lilArr5.length;
                while (i2 < length6) {
                    this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i7.f380LLi1[i2], iilll, 2);
                    i2++;
                }
                return;
            }
            return;
        }
        int iMo507llL1ii4 = lil.mo507llL1ii();
        if (iMo507llL1ii4 != 516) {
            if (iMo507llL1ii4 != 8196) {
                return;
            }
            IliLL1i iliLL1i8 = (IliLL1i) lil;
            this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i8.f381Lilil, iilll, 2);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr6 = iliLL1i8.f380LLi1;
            int length7 = lilArr6 == null ? 0 : lilArr6.length;
            while (i2 < length7) {
                this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i8.f380LLi1[i2], iilll, 2);
                i2++;
            }
            return;
        }
        IliLL1i iliLL1i9 = (IliLL1i) lil;
        if (iliLL1i9.f378LLil1iI != 1) {
            return;
        }
        this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i9.f381Lilil, iilll, 2);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr7 = iliLL1i9.f380LLi1;
        int length8 = lilArr7 == null ? 0 : lilArr7.length;
        while (i2 < length8) {
            this.f381Lilil.mo592iILLl(abstractC1188ili, iliLL1i9.f380LLi1[i2], iilll, 2);
            i2++;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        int i = this.f378LLil1iI;
        if (i == 0) {
            return TypeConstants.f18465L111;
        }
        if (i != 1) {
            return p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18574LLlI1, this.f381Lilil.mo520lL());
        }
        if (this.f380LLi1 == null) {
            return p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18567, this.f381Lilil.mo520lL());
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append(this.f381Lilil.mo520lL());
        int length = this.f380LLi1.length;
        for (int i2 = 0; i2 < length; i2++) {
            stringBuffer.append(Typography.amp);
            stringBuffer.append(this.f380LLi1[i2].mo520lL());
        }
        int length2 = stringBuffer.length();
        char[] cArr = new char[length2];
        stringBuffer.getChars(0, length2, cArr, 0);
        return cArr;
    }

    /* JADX INFO: renamed from: 丨li, reason: contains not printable characters */
    public AbstractC3741ILl m593li() {
        long j = this.f18424ILlLl;
        if ((16777216 & j) != 0) {
            this.f18424ILlLl = j & (-16777217);
            BinaryTypeBinding.m14714iIlI(this.f376IIL, this.f379LL1L11, false);
            int i = this.f378LLil1iI;
            if (i == 1) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14714iIlI = BinaryTypeBinding.m14714iIlI(this.f381Lilil, this.f379LL1L11, true);
                this.f381Lilil = lilM14714iIlI;
                this.f18424ILlLl |= (lilM14714iIlI.f18424ILlLl & 2048) | LockFreeTaskQueueCore.CLOSED_MASK;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
                int length = lilArr == null ? 0 : lilArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14714iIlI2 = BinaryTypeBinding.m14714iIlI(this.f380LLi1[i2], this.f379LL1L11, true);
                    this.f380LLi1[i2] = lilM14714iIlI2;
                    this.f18424ILlLl |= (lilM14714iIlI2.f18424ILlLl & 2048) | LockFreeTaskQueueCore.CLOSED_MASK;
                }
            } else if (i == 2) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14714iIlI3 = BinaryTypeBinding.m14714iIlI(this.f381Lilil, this.f379LL1L11, true);
                this.f381Lilil = lilM14714iIlI3;
                this.f18424ILlLl |= LockFreeTaskQueueCore.CLOSED_MASK | (2048 & lilM14714iIlI3.f18424ILlLl);
            }
            if (this.f379LL1L11.m14956ili()) {
                ilii(null, null);
            }
        }
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public boolean mo594li1Ii1i() {
        return this.f378LLil1iI == 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: 丨lilI, reason: contains not printable characters */
    public boolean mo595lilI(AbstractC3741ILl abstractC3741ILl) {
        if (this.f378LLil1iI == 2) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f381Lilil;
            if (lil instanceof AbstractC3741ILl) {
                return ((AbstractC3741ILl) lil).mo595lilI(abstractC3741ILl);
            }
            if (abstractC3741ILl.f18423lilIL == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] mo596l() {
        return this.f380LLi1;
    }

    /* JADX INFO: renamed from: 丨l丨l, reason: contains not printable characters */
    public void m597ll(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        this.f376IIL = abstractC3741ILl;
        this.f381Lilil = lil;
        this.f380LLi1 = lilArr;
        if (abstractC3741ILl != null) {
            this.f18399lll = abstractC3741ILl.mo548I();
        }
        if (lil != null) {
            this.f18424ILlLl = (lil.f18424ILlLl & 2305843009751615616L) | this.f18424ILlLl;
        }
        if (lilArr != null) {
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 : lilArr) {
                this.f18424ILlLl |= lil2.f18424ILlLl & 2305843009214744576L;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return new IliLL1i(this.f376IIL, this.f382LlI1, this.f381Lilil, this.f380LLi1, this.f378LLil1iI, this.f379LL1L11);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public void mo599Lii(IlL1ll1 ilL1ll1, AbstractC3741ILl abstractC3741ILl, C3742il c3742il) {
        boolean z;
        if (this.f376IIL == ilL1ll1) {
            this.f376IIL = abstractC3741ILl;
            z = true;
        } else {
            z = false;
        }
        if (this.f381Lilil == ilL1ll1) {
            this.f381Lilil = c3742il.iIlLiL(abstractC3741ILl);
            z = true;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
        if (lilArr != null) {
            int length = lilArr.length;
            for (int i = 0; i < length; i++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f380LLi1;
                if (lilArr2[i] == ilL1ll1) {
                    lilArr2[i] = c3742il.iIlLiL(abstractC3741ILl);
                    z = true;
                }
            }
        }
        if (z) {
            m597ll(this.f376IIL, this.f381Lilil, this.f380LLi1);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public String mo6001() {
        StringBuffer stringBuffer = new StringBuffer(16);
        ILil[] iLilArrM14856iILilI = m14856iILilI();
        int length = iLilArrM14856iILilI == null ? 0 : iLilArrM14856iILilI.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(iLilArrM14856iILilI[i]);
            stringBuffer.append(' ');
        }
        int i2 = this.f378LLil1iI;
        if (i2 == 0) {
            stringBuffer.append(TypeConstants.f18465L111);
            return stringBuffer.toString();
        }
        if (i2 != 1) {
            stringBuffer.append(p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18574LLlI1, this.f381Lilil.mo6001().toCharArray()));
            return stringBuffer.toString();
        }
        if (this.f380LLi1 == null) {
            stringBuffer.append(p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18567, this.f381Lilil.mo6001().toCharArray()));
            return stringBuffer.toString();
        }
        stringBuffer.append(this.f381Lilil.mo6001());
        int length2 = this.f380LLi1.length;
        for (int i3 = 0; i3 < length2; i3++) {
            stringBuffer.append(" & ");
            stringBuffer.append(this.f380LLi1[i3].mo6001());
        }
        return stringBuffer.toString();
    }

    public IliLL1i(AbstractC3741ILl abstractC3741ILl, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i2, C3742il c3742il) {
        this.f382LlI1 = i;
        this.f378LLil1iI = i2;
        this.f18398iLLILi = 1073741825;
        this.f379LL1L11 = c3742il;
        m597ll(abstractC3741ILl, lil, lilArr);
        if (abstractC3741ILl instanceof IlL1ll1) {
            ((IlL1ll1) abstractC3741ILl).m8391ILLL1(this, c3742il);
        }
        if (lil instanceof IlL1ll1) {
            ((IlL1ll1) lil).m8391ILLL1(this, c3742il);
        }
        this.f18424ILlLl |= 16777216;
        this.f32433IiIllLI = C.BUFFER_FLAG_FIRST_SAMPLE;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IlILI() {
        if (!I1()) {
            return this;
        }
        return this.f379LL1L11.m14926iI1iI(this.f376IIL, this.f382LlI1, this.f381Lilil, this.f380LLi1, this.f378LLil1iI, this.f379LL1L11.m14908I1L11L(m14856iILilI()));
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        return mo569I1L11L().mo549IIi();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public AbstractC3741ILl[] iI() {
        if (m582il()) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f380LLi1;
            AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[lilArr.length + 1];
            try {
                abstractC3741ILlArr[0] = (AbstractC3741ILl) this.f381Lilil;
                System.arraycopy(lilArr, 0, abstractC3741ILlArr, 1, lilArr.length);
                return abstractC3741ILlArr;
            } catch (ArrayStoreException | ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo577iL11ll() {
        if (m14866i11i()) {
            return this.f379LL1L11.ILI1Ll(this);
        }
        return this;
    }

    public void ilii(AbstractC1188ili abstractC1188ili, li1Ii1i li1ii1i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1LIii;
        long jLl11 = Ll11(abstractC1188ili, li1ii1i);
        if (jLl11 == 0 && (llLI1LIii = LIii()) != null) {
            long j = llLI1LIii.f18424ILlLl & 108086391056891904L;
            if (j != 0) {
                jLl11 = j;
            }
        }
        if (jLl11 != 0) {
            this.f18424ILlLl = jLl11 | (this.f18424ILlLl & (-108086391056891905L)) | 1048576;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String mo580ill() {
        return toString();
    }

    public String toString() {
        if (m14866i11i()) {
            return mo6001();
        }
        int i = this.f378LLil1iI;
        if (i != 0) {
            if (i != 1) {
                return new String(p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18574LLlI1, this.f381Lilil.mo580ill().toCharArray()));
            }
            if (this.f380LLi1 == null) {
                return new String(p046LIIi.ILil.m1943ILl(TypeConstants.f18465L111, TypeConstants.f18567, this.f381Lilil.mo580ill().toCharArray()));
            }
            StringBuffer stringBuffer = new StringBuffer(this.f381Lilil.mo580ill());
            int length = this.f380LLi1.length;
            for (int i2 = 0; i2 < length; i2++) {
                stringBuffer.append(Typography.amp);
                stringBuffer.append(this.f380LLi1[i2].mo580ill());
            }
            return stringBuffer.toString();
        }
        return new String(TypeConstants.f18465L111);
    }
}
