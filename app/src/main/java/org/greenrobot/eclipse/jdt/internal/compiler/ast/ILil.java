package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import L1IIlli.IL;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilationUnit;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortType;
import p178lLIL.IiL;
import p185lil.I1IILIIL;
import p185lil.IL11L;
import p185lil.ILI;
import p185lil.L11;
import p185lil.LIlLi;
import p259llii.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILil extends IL1Iii implements p18811.Lil {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public ILLIi f32225I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public Annotation[] f18150I1l;

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public IL f18151ILi;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public L111[] f18152Ill;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public int f32226LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public I1I[] f32227LIL;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public L11 f32228Ll11LL11;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public int f32229LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public int f32230ii1IlLLL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public TypeReference[] f18153i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public LIlLi f18154iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public I1L11L f32231l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public int f32232l1LIiIl;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public char[] f32233liliiL1;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public int f18156I1IlL;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public boolean f18157Lii = false;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public int f18155lIliI = -1;

    @Override // p18811.Lil
    public void ILL(int i) {
    }

    public boolean LI11() {
        return false;
    }

    public abstract void LIlLi(L1IIlli.IL1Iii iL1Iii, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL il2);

    public boolean LiL1() {
        return false;
    }

    public boolean Liil1L1l() {
        return false;
    }

    @Override // p18811.Lil
    public void iIi1() {
        this.f18157Lii = true;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean mo14535iIl1il() {
        return false;
    }

    /* JADX INFO: renamed from: iI丨1LI */
    public abstract void mo14100iI1LI(iILLL1 iilll1, L11I l11i);

    public boolean ill1LI1l() {
        return false;
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public StringBuffer mo14539iILiiLl(int i, StringBuffer stringBuffer) {
        return stringBuffer;
    }

    public void l1Lll(int i, List list) {
    }

    public iILLl[] lI1I1() {
        return null;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean mo14540lIIiIlL() {
        return false;
    }

    @Override // p18811.Lil
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo14064lLi1LL(int i, p046LIIi.IL1Iii iL1Iii) {
        if (i == 2) {
            throw new AbortCompilation(this.f18151ILi, iL1Iii);
        }
        if (i == 4) {
            throw new AbortCompilationUnit(this.f18151ILi, iL1Iii);
        }
        if (i == 8) {
            throw new AbortType(this.f18151ILi, iL1Iii);
        }
        throw new AbortMethod(this.f18151ILi, iL1Iii);
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean mo14544i11LL() {
        return false;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static void m14532LlLiLL(C3742il c3742il, iIl1il iil1il, I1I[] i1iArr, I1L11L i1l11l) {
        Boolean bool;
        if (i1iArr != null) {
            boolean zM14956ili = c3742il.m14956ili();
            int iMin = Math.min(i1l11l.f21547LLl.length, i1iArr.length);
            for (int i = 0; i < iMin; i++) {
                if (zM14956ili) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = i1l11l.f21547LLl[i];
                    long j = lil.f18424ILlLl & 108086391056891904L;
                    if (j == 72057594037927936L) {
                        iil1il.mo12957L111(i1iArr[i].f18146I1IlL);
                    } else if (j == 36028797018963968L) {
                        iil1il.mo12960L1l(i1iArr[i].f18146I1IlL);
                    } else if (lil.mo148611()) {
                        iil1il.llI(i1iArr[i].f18146I1IlL, 48);
                    }
                } else {
                    Boolean[] boolArr = i1l11l.f357IlL;
                    if (boolArr != null && (bool = boolArr[i]) != null) {
                        if (bool.booleanValue()) {
                            iil1il.mo12957L111(i1iArr[i].f18146I1IlL);
                        } else {
                            iil1il.mo12960L1l(i1iArr[i].f18146I1IlL);
                        }
                    }
                }
                iil1il.LL1IL(i1iArr[i].f18146I1IlL);
            }
        }
    }

    public void I1() {
        m14533i11i(this.f32227LIL, this.f32231l11IL, this.f32225I1LI11);
    }

    @Override // p18811.Lil
    public IL I11L() {
        return this.f18151ILi;
    }

    public boolean I1IILIIL() {
        I1L11L i1l11l = this.f32231l11IL;
        return i1l11l != null ? i1l11l.m510li11() : (this.f32230ii1IlLLL & 1024) != 0;
    }

    public void ILI1Ll(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL il2) {
        if (this.f32231l11IL == null) {
            this.f18157Lii = true;
        }
        try {
            m14534I();
            m145431iIl();
            m14537iiIIi11();
            IL1Iii.i1(this.f32225I1LI11, this.f18150I1l, this.f32231l11IL, mo14544i11LL());
            long j = this.f32225I1LI11.m872IiL().f19110L11I;
            if (j < 3407872) {
                li(this.f32225I1LI11.llliI().m14956ili());
            }
            LII();
            I1L11L i1l11l = this.f32231l11IL;
            if (i1l11l == null || (i1l11l.mo490L11I() & 70368744177664L) != 0 || (this.f32231l11IL.f359lilIL & 1048576) == 0 || j < 3211264) {
                return;
            }
            this.f32225I1LI11.mo559IlL1ll1().IL1lIiiI(this);
        } catch (AbortMethod unused) {
            this.f18157Lii = true;
        }
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m14534I() {
        I1I[] i1iArr = this.f32227LIL;
        if (i1iArr != null) {
            I1L11L i1l11l = this.f32231l11IL;
            Il1iLLi.ILil[][] iLilArr = null;
            boolean z = true;
            if (i1l11l == null) {
                int length = i1iArr.length;
                for (int i = 0; i < length; i++) {
                    this.f32227LIL[i].m14509iliiL(this.f32225I1LI11, null, true);
                }
                return;
            }
            if (!i1l11l.m510li11() && !this.f32231l11IL.I1()) {
                z = false;
            }
            int length2 = this.f32227LIL.length;
            for (int i2 = 0; i2 < length2; i2++) {
                I1I i1i = this.f32227LIL[i2];
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f32231l11IL.f21547LLl;
                lilArr[i2] = i1i.m14509iliiL(this.f32225I1LI11, lilArr[i2], z);
                if (i1i.f31994LIL != null) {
                    if (iLilArr == null) {
                        Il1iLLi.ILil[][] iLilArr2 = new Il1iLLi.ILil[length2][];
                        for (int i3 = 0; i3 < i2; i3++) {
                            iLilArr2[i3] = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
                        }
                        iLilArr = iLilArr2;
                    }
                    iLilArr[i2] = i1i.f18146I1IlL.mo518il();
                } else if (iLilArr != null) {
                    iLilArr[i2] = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
                }
            }
            if (iLilArr != null) {
                this.f32231l11IL.LII(iLilArr);
            }
        }
    }

    public void L1iI1(L1IIlli.ILil iLil) {
        iLil.l1Lll(this.f32231l11IL);
        int i = iLil.f22090liliiL1;
        int iL1iI1 = iLil.L1iI1(this.f32231l11IL);
        if (this.f32231l11IL.I1() || this.f32231l11IL.m510li11()) {
            m14536iILilI();
        } else {
            int i2 = iLil.f22090liliiL1;
            iLil.m1497ILLIi();
            IiL iiL = iLil.f22081ILiL;
            iiL.m13728IilL(this, iLil);
            this.f32225I1LI11.Li1iLi(!this.f32231l11IL.m516i11LL() ? 1 : 0, iiL);
            I1I[] i1iArr = this.f32227LIL;
            if (i1iArr != null) {
                int length = i1iArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    IIiI iIiI = this.f32227LIL[i3].f18146I1IlL;
                    iiL.m13768iILLL1(iIiI);
                    iIiI.m529ill(0);
                }
            }
            L111[] l111Arr = this.f18152Ill;
            if (l111Arr != null) {
                int length2 = l111Arr.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    this.f18152Ill[i4].LI11(this.f32225I1LI11, iiL);
                }
            }
            if (this.f18157Lii) {
                throw new AbortMethod(this.f32225I1LI11.Li().f18235Ill, null);
            }
            if ((this.f18149lILiL & 64) != 0) {
                iiL.mo13861ii1();
            }
            iiL.ill1LI1l(this.f32225I1LI11);
            iiL.m13849LlI1(0, this.f32229LlIILI);
            try {
                iLil.m1558LLlI1(i2, this.f32225I1LI11);
                iL1iI1++;
            } catch (NegativeArraySizeException unused) {
                throw new AbortMethod(this.f32225I1LI11.Li().f18235Ill, null);
            }
        }
        iLil.m1505LIll(this.f32231l11IL, i, iL1iI1);
    }

    public void LII() {
        L111[] l111Arr = this.f18152Ill;
        if (l111Arr != null) {
            int length = l111Arr.length;
            for (int i = 0; i < length; i++) {
                this.f18152Ill[i].mo14051iILiiLl(this.f32225I1LI11);
            }
            return;
        }
        if ((this.f18149lILiL & 8) != 0) {
            if (mo14544i11LL() && this.f32227LIL == null) {
                return;
            }
            this.f32225I1LI11.mo559IlL1ll1().m16220l1(this.f32232l1LIiIl - 1, this.f18155lIliI + 1);
        }
    }

    public boolean LL() {
        I1L11L i1l11l = this.f32231l11IL;
        return i1l11l != null ? i1l11l.I1() : (this.f32230ii1IlLLL & 256) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        L11 l112 = this.f32228Ll11LL11;
        if (l112 != null) {
            l112.LLL(i, stringBuffer);
        }
        IL1Iii.m14511I1L11L(i, stringBuffer);
        IL1Iii.m14512ILLIi(this.f32230ii1IlLLL, stringBuffer);
        Annotation[] annotationArr = this.f18150I1l;
        if (annotationArr != null) {
            IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
            stringBuffer.append(' ');
        }
        iILLl[] iilllArrLI1I1 = lI1I1();
        if (iilllArrLI1I1 != null) {
            stringBuffer.append(Typography.less);
            int length = iilllArrLI1I1.length - 1;
            for (int i2 = 0; i2 < length; i2++) {
                iilllArrLI1I1[i2].LLL(0, stringBuffer);
                stringBuffer.append(", ");
            }
            iilllArrLI1I1[length].LLL(0, stringBuffer);
            stringBuffer.append(Typography.greater);
        }
        StringBuffer stringBufferMo14539iILiiLl = mo14539iILiiLl(0, stringBuffer);
        stringBufferMo14539iILiiLl.append(this.f32233liliiL1);
        stringBufferMo14539iILiiLl.append('(');
        LIlLi lIlLi = this.f18154iI1II;
        if (lIlLi != null) {
            lIlLi.LLL(0, stringBuffer);
        }
        if (this.f32227LIL != null) {
            for (int i3 = 0; i3 < this.f32227LIL.length; i3++) {
                if (i3 > 0 || this.f18154iI1II != null) {
                    stringBuffer.append(", ");
                }
                this.f32227LIL[i3].LLL(0, stringBuffer);
            }
        }
        stringBuffer.append(')');
        if (this.f18153i1i != null) {
            stringBuffer.append(" throws ");
            for (int i4 = 0; i4 < this.f18153i1i.length; i4++) {
                if (i4 > 0) {
                    stringBuffer.append(", ");
                }
                this.f18153i1i[i4].LLL(0, stringBuffer);
            }
        }
        mo145421(i + 1, stringBuffer);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m14536iILilI() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f32231l11IL.f21547LLl;
        int length = lilArr.length;
        int i = 1;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = lilArr[i2].f18423lilIL;
            i = (i3 == 7 || i3 == 8) ? i + 2 : i + 1;
            if (i > 255) {
                p234LI.LlLI1 llLI1Mo559IlL1ll1 = this.f32225I1LI11.mo559IlL1ll1();
                IIiI iIiI = this.f32225I1LI11.f495lLi1LL[i2];
                llLI1Mo559IlL1ll1.LIl(iIiI, iIiI.f365ilILI);
            }
        }
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m14537iiIIi11() {
        I1L11L i1l11l;
        AbstractC3741ILl[] abstractC3741ILlArr;
        TypeReference[] typeReferenceArr = this.f18153i1i;
        if (typeReferenceArr == null || (i1l11l = this.f32231l11IL) == null || (abstractC3741ILlArr = i1l11l.f362i1iIiI) == null) {
            return;
        }
        int length = typeReferenceArr.length;
        int length2 = abstractC3741ILlArr.length;
        if (length2 == length) {
            for (int i = 0; i < length2; i++) {
                this.f18153i1i[i].f32223LlIILI = this.f32231l11IL.f362i1iIiI[i];
            }
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < length && i2 < length2; i3++) {
            TypeReference typeReference = this.f18153i1i[i3];
            AbstractC3741ILl abstractC3741ILl = this.f32231l11IL.f362i1iIiI[i2];
            char[][] cArr = abstractC3741ILl.f32435l1;
            if (cArr != null) {
                if (typeReference instanceof ILI) {
                    if (p046LIIi.ILil.I11li1(typeReference.lILIlI()[0], cArr[cArr.length - 1])) {
                        typeReference.f32223LlIILI = abstractC3741ILl;
                        i2++;
                    }
                } else if (p046LIIi.ILil.m1975l(typeReference.lILIlI(), cArr)) {
                    typeReference.f32223LlIILI = abstractC3741ILl;
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean mo14538i1I1I1l() {
        I1L11L i1l11l = this.f32231l11IL;
        return i1l11l != null ? i1l11l.m516i11LL() : (this.f32230ii1IlLLL & 8) != 0;
    }

    @Override // p18811.Lil
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo14062lIiI() {
        return this.f18157Lii;
    }

    public void lL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL il2, L1IIlli.ILil iLil) {
        IL ilI11L;
        int i;
        boolean z;
        IL11L il11l;
        iLil.f22081ILiL.f17574LLlI1 = false;
        if (this.f18157Lii) {
            if (this.f32231l11IL == null) {
                return;
            }
            p046LIIi.IL1Iii[] iL1IiiArrM1565L11I = this.f32225I1LI11.Li().f18235Ill.m1565L11I();
            int length = iL1IiiArrM1565L11I.length;
            p046LIIi.IL1Iii[] iL1IiiArr = new p046LIIi.IL1Iii[length];
            System.arraycopy(iL1IiiArrM1565L11I, 0, iL1IiiArr, 0, length);
            iLil.m1532lIiI(this, this.f32231l11IL, iL1IiiArr);
            return;
        }
        if (il2 == null || (il11l = il2.f18404lLi1LL) == null) {
            ilI11L = null;
            i = 0;
        } else {
            ilI11L = il11l.I11L();
            i = ilI11L.f22095I1I;
        }
        int i2 = 0;
        boolean z2 = false;
        do {
            try {
                i2 = iLil.f22090liliiL1;
                L1iI1(iLil);
            } catch (AbortMethod e) {
                IL il3 = e.compilationResult;
                z = true;
                if (il3 == IiL.f31763llI) {
                    iLil.f22090liliiL1 = i2;
                    iLil.f986i1i--;
                    iLil.f22081ILiL.mo13784ilI1ILI();
                    if (ilI11L != null) {
                        ilI11L.f22095I1I = i;
                    }
                } else if (il3 == IiL.f17556l1IIi1) {
                    iLil.f22090liliiL1 = i2;
                    iLil.f986i1i--;
                    iLil.f22081ILiL.mo13703I1ILII1();
                    if (ilI11L != null) {
                        ilI11L.f22095I1I = i;
                    }
                } else {
                    z2 = true;
                }
            }
            z = false;
        } while (z);
        if (z2) {
            p046LIIi.IL1Iii[] iL1IiiArrILil = this.f32225I1LI11.Li().f18235Ill.ILil();
            int length2 = iL1IiiArrILil.length;
            p046LIIi.IL1Iii[] iL1IiiArr2 = new p046LIIi.IL1Iii[length2];
            System.arraycopy(iL1IiiArrILil, 0, iL1IiiArr2, 0, length2);
            iLil.m1498ILl(this, this.f32231l11IL, iL1IiiArr2, i2);
        }
    }

    public void li(boolean z) {
        I1L11L i1l11l = this.f32231l11IL;
        if (i1l11l == null) {
            return;
        }
        int i = 0;
        if (z) {
            int length = i1l11l.f21547LLl.length;
            while (i < length) {
                ILLIi iLLIi = this.f32225I1LI11;
                long j = this.f32231l11IL.f21547LLl[i].f18424ILlLl;
                I1I i1i = this.f32227LIL[i];
                iLLIi.m892iL11ll(j, i1i.f17850Ill, i1i.f31994LIL);
                i++;
            }
            return;
        }
        if (i1l11l.f357IlL != null) {
            int length2 = i1l11l.f21547LLl.length;
            while (i < length2) {
                Boolean bool = this.f32231l11IL.f357IlL[i];
                if (bool != null) {
                    long j2 = bool.booleanValue() ? 72057594037927936L : 36028797018963968L;
                    ILLIi iLLIi2 = this.f32225I1LI11;
                    I1I i1i2 = this.f32227LIL[i];
                    if (!iLLIi2.m892iL11ll(j2, i1i2.f17850Ill, i1i2.f31994LIL)) {
                        this.f32231l11IL.f357IlL[i] = null;
                    }
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void mo14541l() {
        I1L11L i1l11l = this.f32231l11IL;
        if (i1l11l == null) {
            return;
        }
        L11 l112 = this.f32228Ll11LL11;
        if (l112 != null) {
            l112.m14103iILilI(this.f32225I1LI11);
            return;
        }
        AbstractC3741ILl abstractC3741ILl = i1l11l.f21552lili;
        if (abstractC3741ILl == null || abstractC3741ILl.lI1I1()) {
            return;
        }
        int iM2512iILLL1 = this.f32231l11IL.f359lilIL & 7;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL ilIlil = this.f32225I1LI11.Ilil();
        p234LI.LlLI1 llLI1Mo559IlL1ll1 = this.f32225I1LI11.mo559IlL1ll1();
        int iIL1Iii = llLI1Mo559IlL1ll1.IL1Iii(-1610612250);
        if (iIL1Iii != 256) {
            if (ilIlil != null) {
                iM2512iILLL1 = LlIII.llI.m2512iILLL1(ilIlil.m14800I(), iM2512iILLL1);
            }
            llLI1Mo559IlL1ll1.m16148I1II1(this.f32219ilIlIiI, this.f32218ILiL, iIL1Iii, iM2512iILLL1 | (this.f32231l11IL.f359lilIL & (-8)));
        }
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void m145431iIl() {
        LIlLi lIlLi = this.f18154iI1II;
        if (lIlLi == null) {
            return;
        }
        if (lIlLi.f17849I1l != 0) {
            p234LI.LlLI1 llLI1Mo559IlL1ll1 = this.f32225I1LI11.mo559IlL1ll1();
            LIlLi lIlLi2 = this.f18154iI1II;
            llLI1Mo559IlL1ll1.m16093liIlil(lIlLi2.f31993LIIiL, lIlLi2.f31997liliiL1);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f18154iI1II.f17850Ill.f32223LlIILI;
        if (this.f32231l11IL == null || lil == null || !lil.Lil()) {
            return;
        }
        AbstractC3741ILl abstractC3741ILl = this.f32231l11IL.f21552lili;
        if (mo14538i1I1I1l() || abstractC3741ILl.l1Lll()) {
            this.f32225I1LI11.mo559IlL1ll1().m16019iL11ll(this.f18154iI1II);
            return;
        }
        AbstractC3741ILl abstractC3741ILlI11li1 = this.f32225I1LI11.I11li1();
        if (mo14544i11LL()) {
            if (abstractC3741ILl.mo14788llI11I() || (abstractC3741ILl.f18424ILlLl & 24) == 0) {
                this.f32225I1LI11.mo559IlL1ll1().m16019iL11ll(this.f18154iI1II);
                return;
            }
            abstractC3741ILlI11li1 = abstractC3741ILlI11li1.mo764lliiI1();
        }
        I1IILIIL i1iiliil = this.f18154iI1II.f17879Lii;
        char[][] cArrI1i1LL1 = i1iiliil == null ? null : i1iiliil.I1i1LL1();
        if (mo14544i11LL()) {
            if (cArrI1i1LL1 == null || cArrI1i1LL1.length > 1 || !p046LIIi.ILil.I11li1(abstractC3741ILlI11li1.mo550LIIlL(), cArrI1i1LL1[0])) {
                this.f32225I1LI11.mo559IlL1ll1().LiiLIiIL(this.f18154iI1II, abstractC3741ILlI11li1);
                this.f18154iI1II.f17879Lii = null;
            }
        } else if (cArrI1i1LL1 != null && cArrI1i1LL1.length > 0) {
            this.f32225I1LI11.mo559IlL1ll1().LliLiLl(this.f18154iI1II);
            this.f18154iI1II.f17879Lii = null;
        }
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILlI11li1, lil)) {
            this.f32225I1LI11.mo559IlL1ll1().LlIILI(this.f18154iI1II, abstractC3741ILlI11li1);
        }
        if (this.f18154iI1II.f17850Ill.lLi(TypeReference.AnnotationPosition.ANY)) {
            this.f32225I1LI11.mo559IlL1ll1().m16086lIiII(this.f18154iI1II.f17850Ill);
        }
    }

    @Override // p18811.Lil
    /* JADX INFO: renamed from: 丨l丨 */
    public L11I mo14075l() {
        ILLIi iLLIi = this.f32225I1LI11;
        if (iLLIi != null) {
            return iLLIi.m890iILLL1().f505iILLL1;
        }
        return null;
    }

    public ILil(IL il2) {
        this.f18151ILi = il2;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static void m14533i11i(I1I[] i1iArr, I1L11L i1l11l, ILLIi iLLIi) {
        boolean z;
        boolean zM14956ili = iLLIi.llliI().m14956ili();
        if (i1iArr != null && i1l11l != null) {
            int length = i1iArr.length;
            for (int i = 0; i < length; i++) {
                I1I i1i = i1iArr[i];
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
                lilArr[i] = i1i.IIi1II(iLLIi, lilArr[i]);
                if (!zM14956ili) {
                    long j = i1i.f18146I1IlL.f475i1iIiI & 108086391056891904L;
                    if (j != 0) {
                        if (i1l11l.f357IlL == null) {
                            i1l11l.f357IlL = new Boolean[i1iArr.length];
                            i1l11l.f358ilILI |= 4096;
                        }
                        Boolean[] boolArr = i1l11l.f357IlL;
                        if (j == 72057594037927936L) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolArr[i] = Boolean.valueOf(z);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public StringBuffer mo145421(int i, StringBuffer stringBuffer) {
        if (!I1IILIIL() && (this.f32230ii1IlLLL & 16777216) == 0) {
            stringBuffer.append(" {");
            if (this.f18152Ill != null) {
                for (int i2 = 0; i2 < this.f18152Ill.length; i2++) {
                    stringBuffer.append('\n');
                    this.f18152Ill[i2].mo140651(i, stringBuffer);
                }
            }
            stringBuffer.append('\n');
            IL1Iii.m14511I1L11L(i != 0 ? i - 1 : 0, stringBuffer).append(AbstractJsonLexerKt.END_OBJ);
            return stringBuffer;
        }
        stringBuffer.append(';');
        return stringBuffer;
    }
}
