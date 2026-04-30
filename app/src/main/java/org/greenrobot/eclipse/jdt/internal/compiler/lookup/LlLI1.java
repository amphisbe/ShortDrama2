package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.I1L11L;
import Il1iLLi.IIi;
import Il1iLLi.LIll;
import Il1iLLi.iIIi1;
import Il1iLLi.iILLl;
import Il1iLLi.li1Ii1i;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.common.C;
import java.util.Arrays;
import java.util.Set;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p18811.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LlLI1 extends AbstractC3741ILl {

    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public I1I f18426IIL;

    /* JADX INFO: renamed from: I丨ilL丨丨, reason: contains not printable characters */
    public boolean f18427IilL;

    /* JADX INFO: renamed from: LIIL, reason: collision with root package name */
    public AbstractC3741ILl[] f32462LIIL;

    /* JADX INFO: renamed from: LIii1II, reason: collision with root package name */
    public boolean f32463LIii1II;

    /* JADX INFO: renamed from: LL丨il1iI, reason: contains not printable characters */
    public char[] f18428LLil1iI;

    /* JADX INFO: renamed from: 丨LLi1丨丨, reason: contains not printable characters */
    public AbstractC3741ILl f18429LLi1;

    /* JADX INFO: renamed from: 丨Li丨lil, reason: contains not printable characters */
    public Lil f18430Lilil;

    /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
    public int f18431LlI1;

    /* JADX INFO: renamed from: 丨li丨lli, reason: contains not printable characters */
    public C3742il f18432lilli;

    public LlLI1(char[] cArr, I1I i1i, int i, C3742il c3742il) {
        this.f32463LIii1II = false;
        this.f18427IilL = false;
        this.f32434iIL = cArr;
        this.f18426IIL = i1i;
        this.f18431LlI1 = i;
        this.f18398iLLILi = 1073741825;
        this.f18424ILlLl |= 536870912;
        this.f18432lilli = c3742il;
        this.f32433IiIllLI = C.BUFFER_FLAG_FIRST_SAMPLE;
        Ili(c3742il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean I11L() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ILL丨Ii */
    public void mo570ILLIi() {
        this.f32463LIii1II = false;
    }

    /* JADX INFO: renamed from: I丨1L, reason: contains not printable characters */
    public final TypeConstants.BoundCheckStatus m14869I1L(AbstractC1188ili abstractC1188ili, Lil lil, Lil lil2, li1Ii1i li1ii1i, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, TypeConstants.BoundCheckStatus boundCheckStatus) {
        if (!NullAnnotationMatching.I1I(this, lil, lil2, li1ii1i, -1, null, NullAnnotationMatching.CheckMode.BOUND_CHECK).m14630L11I()) {
            return boundCheckStatus;
        }
        if (iL1Iii != null) {
            abstractC1188ili.mo559IlL1ll1().m16213ii1iL(this, lil, iL1Iii);
        }
        return TypeConstants.BoundCheckStatus.NULL_PROBLEM;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIIiI */
    public AbstractC3741ILl mo725LlIl(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        return this;
    }

    public void LIii() {
        this.f18427IilL = false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LL1IL() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN;
    }

    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public Lil[] m148801ILLL1() {
        AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
        if (abstractC3741ILl == null) {
            return this.f32462LIIL;
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
        if (abstractC3741ILlArr == null || abstractC3741ILlArr.length == 0) {
            return new Lil[]{abstractC3741ILl};
        }
        int length = abstractC3741ILlArr.length;
        Lil[] lilArr = (Lil[]) Arrays.copyOf(abstractC3741ILlArr, 1 + length);
        lilArr[length] = this.f18429LLi1;
        return lilArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IL1i丨LI */
    public boolean mo14863IL1iLI() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨lI */
    public AbstractC3741ILl IliI(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I1L丨11L */
    public Lil mo569I1L11L() {
        Lil lil = this.f18430Lilil;
        return lil != null ? lil.mo569I1L11L() : this.f18429LLi1;
    }

    public Lil[] ILIIiI() {
        return this.f18432lilli.iIilII1(this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Il丨iLL1i */
    public Lil mo571IliLL1i(LIll lIll, Lil lil) {
        boolean zLIlIl;
        if (this.f32463LIii1II) {
            return this;
        }
        this.f32463LIii1II = true;
        try {
            AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
            if (abstractC3741ILl != null) {
                abstractC3741ILl = (AbstractC3741ILl) abstractC3741ILl.mo571IliLL1i(lIll, lil);
                zLIlIl = Lil.lIlIl(abstractC3741ILl, this.f18429LLi1);
            } else {
                zLIlIl = false;
            }
            AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
            AbstractC3741ILl[] abstractC3741ILlArr2 = null;
            if (abstractC3741ILlArr != null) {
                int length = abstractC3741ILlArr.length;
                if (zLIlIl) {
                    abstractC3741ILlArr2 = new AbstractC3741ILl[length];
                    System.arraycopy(abstractC3741ILlArr, 0, abstractC3741ILlArr2, 0, length);
                }
                for (int i = 0; i < length; i++) {
                    AbstractC3741ILl abstractC3741ILl2 = this.f32462LIIL[i];
                    if (abstractC3741ILl2 != null) {
                        AbstractC3741ILl abstractC3741ILl3 = (AbstractC3741ILl) abstractC3741ILl2.mo571IliLL1i(lIll, lil);
                        if (Lil.lIlIl(abstractC3741ILl3, this.f32462LIIL[i])) {
                            if (abstractC3741ILlArr2 == null) {
                                abstractC3741ILlArr2 = new AbstractC3741ILl[length];
                                System.arraycopy(this.f32462LIIL, 0, abstractC3741ILlArr2, 0, length);
                            }
                            abstractC3741ILlArr2[i] = abstractC3741ILl3;
                            zLIlIl = true;
                        }
                    }
                }
            }
            if (!zLIlIl) {
                this.f32463LIii1II = false;
                return this;
            }
            LlLI1 llLI1 = new LlLI1(this.f32434iIL, this.f18426IIL, this.f18431LlI1, this.f18432lilli);
            llLI1.f18429LLi1 = abstractC3741ILl;
            llLI1.f32462LIIL = abstractC3741ILlArr2;
            llLI1.f18424ILlLl = this.f18424ILlLl;
            this.f32463LIii1II = false;
            return llLI1;
        } catch (Throwable th) {
            this.f32463LIii1II = false;
            throw th;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: I丨1丨丨丨ii */
    public boolean mo572I1ii() {
        return (this.f18398iLLILi & 33554432) == 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        Lil lil = this.f18430Lilil;
        return lil != null ? lil.mo549IIi() : this.f18429LLi1.mo549IIi();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        I1I i1i = this.f18426IIL;
        if (z || i1i.mo507llL1ii() != 8) {
            stringBuffer.append(i1i.mo482IiL(false));
            stringBuffer.append(AbstractJsonLexerKt.COLON);
        } else {
            I1L11L i1l11l = (I1L11L) i1i;
            AbstractC3741ILl abstractC3741ILl = i1l11l.f21552lili;
            stringBuffer.append(abstractC3741ILl.mo482IiL(false));
            stringBuffer.append(AbstractJsonLexerKt.COLON);
            I1L11L[] i1l11lArrLiIi = abstractC3741ILl.liIi();
            if (i1l11lArrLiIi != null) {
                int length = i1l11lArrLiIi.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (i1l11lArrLiIi[i] == i1l11l) {
                        stringBuffer.append(i);
                        break;
                    }
                    i++;
                }
            }
        }
        stringBuffer.append(mo578ili11());
        int length2 = stringBuffer.length();
        char[] cArr = new char[length2];
        stringBuffer.getChars(0, length2, cArr, 0);
        return cArr;
    }

    /* JADX INFO: renamed from: L11Li丨, reason: contains not printable characters */
    public boolean m14870L11Li() {
        AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
        if (abstractC3741ILl != null && Lil.m14849iI1iI(this.f18430Lilil, abstractC3741ILl) && !this.f18429LLi1.m14851IL11L()) {
            return false;
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
        if (abstractC3741ILlArr == null) {
            return true;
        }
        int length = abstractC3741ILlArr.length;
        for (int i = 0; i < length; i++) {
            if (!this.f32462LIIL[i].m14851IL11L()) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean L1iI1(int i) {
        if (this.f32433IiIllLI == 134217728) {
            this.f32433IiIllLI = 0;
            AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
            if (abstractC3741ILl != null && abstractC3741ILl.L1iI1(-134217729)) {
                this.f32433IiIllLI |= this.f18429LLi1.f32433IiIllLI & 1811;
            }
            AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
            if (abstractC3741ILlArr != null) {
                int length = abstractC3741ILlArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f32462LIIL[i2].L1iI1(-134217729)) {
                        this.f32433IiIllLI |= this.f32462LIIL[i2].f32433IiIllLI & 1811;
                    }
                }
            }
        }
        return (i & this.f32433IiIllLI) != 0;
    }

    /* JADX INFO: renamed from: LLI丨l11l, reason: contains not printable characters */
    public Lil m14871LLIl11l() {
        Lil lil = this.f18430Lilil;
        return lil != null ? lil : this.f18429LLi1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LLL() {
        if (this.f32463LIii1II) {
            return false;
        }
        this.f32463LIii1II = true;
        return true;
    }

    public Lil LiiLIiIL(Lil lil) {
        this.f18430Lilil = lil;
        if ((this.f18424ILlLl & 8388608) != 0) {
            Lil[] lilArrILIIiI = ILIIiI();
            int length = lilArrILIIiI == null ? 0 : lilArrILIIiI.length;
            for (int i = 0; i < length; i++) {
                ((LlLI1) lilArrILIIiI[i]).f18430Lilil = lil;
            }
        }
        if (lil != null && lil.I1()) {
            this.f18424ILlLl |= 1048576;
        }
        return lil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean Ll1(Lil[] lilArr, int i) {
        if (this.f32463LIii1II) {
            return false;
        }
        this.f32463LIii1II = true;
        try {
            if (super.Ll1(lilArr, i)) {
                return true;
            }
            AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
            if (abstractC3741ILl != null && abstractC3741ILl.Ll1(lilArr, i)) {
                return true;
            }
            if (this.f32462LIIL != null) {
                int i2 = 0;
                while (true) {
                    AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
                    if (i2 >= abstractC3741ILlArr.length) {
                        break;
                    }
                    if (abstractC3741ILlArr[i2].Ll1(lilArr, i)) {
                        return true;
                    }
                    i2++;
                }
            }
            return false;
        } finally {
            this.f32463LIii1II = false;
        }
    }

    public int Ll11() {
        Lil lil = this.f18430Lilil;
        if (lil == null) {
            return 0;
        }
        return lil.LII() ? this.f32462LIIL.length : this.f32462LIIL.length + 1;
    }

    public AbstractC3741ILl LliLiLl(AbstractC3741ILl abstractC3741ILl) {
        this.f18429LLi1 = abstractC3741ILl;
        if ((this.f18424ILlLl & 8388608) != 0) {
            Lil[] lilArrILIIiI = ILIIiI();
            int length = lilArrILIIiI == null ? 0 : lilArrILIIiI.length;
            for (int i = 0; i < length; i++) {
                ((LlLI1) lilArrILIIiI[i]).f18429LLi1 = abstractC3741ILl;
            }
        }
        return abstractC3741ILl;
    }

    public final boolean i11LI() {
        LlLI1[] llLI1ArrMo636iiLL;
        I1I i1i = this.f18426IIL;
        if (i1i instanceof AbstractC3741ILl) {
            llLI1ArrMo636iiLL = ((AbstractC3741ILl) i1i).m14868l1L().mo636iiLL();
        } else {
            if (!(i1i instanceof I1L11L)) {
                throw new IllegalStateException("Unexpected declaring element:" + String.valueOf(this.f18426IIL.iIi1()));
            }
            llLI1ArrMo636iiLL = ((I1L11L) i1i).mo503iILiiLl().f21546Il1;
        }
        return ((this.f18424ILlLl & 108086391056891904L) & (~(108086391056891904L & llLI1ArrMo636iiLL[this.f18431LlI1].f18424ILlLl))) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return this.f32434iIL;
    }

    /* JADX INFO: renamed from: iIl丨I, reason: contains not printable characters */
    public AbstractC3741ILl m14873iIlI() {
        long j;
        long j2;
        AbstractC3741ILl abstractC3741ILl;
        if ((this.f18398iLLILi & 33554432) == 0) {
            return this;
        }
        long j3 = this.f18424ILlLl & 108086391056891904L;
        AbstractC3741ILl abstractC3741ILl2 = this.f18429LLi1;
        long j4 = 72057594037927936L;
        long j5 = 2048;
        boolean z = true;
        long j6 = 0;
        if (abstractC3741ILl2 != null) {
            AbstractC3741ILl abstractC3741ILl3 = (AbstractC3741ILl) BinaryTypeBinding.m14714iIlI(abstractC3741ILl2, this.f18432lilli, true);
            j = 108086391056891904L;
            this.f18424ILlLl = (abstractC3741ILl3.f18424ILlLl & 2048) | this.f18424ILlLl;
            long j7 = abstractC3741ILl3.f18424ILlLl;
            long j8 = j7 & 108086391056891904L;
            if (j8 != 0 && j3 == 0 && (j7 & 72057594037927936L) != 0) {
                j3 = j8;
            }
            LliLiLl(abstractC3741ILl3);
        } else {
            j = 108086391056891904L;
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
        int length = abstractC3741ILlArr.length;
        if (length != 0) {
            abstractC3741ILl = abstractC3741ILlArr[0];
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                long j9 = j4;
                AbstractC3741ILl abstractC3741ILl4 = (AbstractC3741ILl) BinaryTypeBinding.m14714iIlI(abstractC3741ILlArr[length], this.f18432lilli, z);
                long j10 = j5;
                long j11 = j6;
                this.f18424ILlLl |= abstractC3741ILl4.f18424ILlLl & j10;
                long j12 = abstractC3741ILl4.f18424ILlLl;
                long j13 = j12 & j;
                if (j13 != j11 && j3 == j11 && (j12 & j9) != j11) {
                    j3 = j13;
                }
                abstractC3741ILlArr[length] = abstractC3741ILl4;
                j4 = j9;
                j5 = j10;
                j6 = j11;
                z = true;
            }
            j2 = j6;
        } else {
            j2 = 0;
            abstractC3741ILl = null;
        }
        if (j3 != j2) {
            this.f18424ILlLl = j3 | 1048576 | this.f18424ILlLl;
        }
        Lil lil = this.f18430Lilil;
        if (lil != null) {
            if (Lil.m14849iI1iI(lil, abstractC3741ILl2)) {
                LiiLIiIL(this.f18429LLi1);
            } else if (Lil.m14849iI1iI(this.f18430Lilil, abstractC3741ILl)) {
                LiiLIiIL(abstractC3741ILlArr[0]);
            }
        }
        this.f18398iLLILi &= -33554433;
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ili丨11 */
    public char[] mo578ili11() {
        char[] cArr = this.f18428LLil1iI;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrM1973il = p046LIIi.ILil.m1973il('T', this.f32434iIL, ';');
        this.f18428LLil1iI = cArrM1973il;
        return cArrM1973il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨iiL丨 */
    public boolean mo579iliiL(boolean z) {
        if (this.f32463LIii1II) {
            return true;
        }
        this.f32463LIii1II = true;
        try {
            AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
            if (abstractC3741ILl != null && !abstractC3741ILl.mo579iliiL(z)) {
                return false;
            }
            AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
            if (abstractC3741ILlArr != null) {
                int length = abstractC3741ILlArr.length;
                for (int i = 0; i < length; i++) {
                    if (!this.f32462LIIL[i].mo579iliiL(z)) {
                        return false;
                    }
                }
            }
            return true;
        } finally {
            this.f32463LIii1II = false;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨1lL1l */
    public AbstractC3741ILl mo581i1lL1l() {
        return this.f18429LLi1;
    }

    /* JADX INFO: renamed from: i丨iIiiL, reason: contains not printable characters */
    public Lil[] m14874iiIiiL() {
        Lil lil = this.f18430Lilil;
        if (lil == null) {
            return I1I.f18369Li;
        }
        if (Lil.m14849iI1iI(lil, this.f18429LLi1)) {
            return this.f32462LIIL;
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
        int length = abstractC3741ILlArr.length - 1;
        if (length <= 0) {
            return I1I.f18369Li;
        }
        Lil[] lilArr = new Lil[length];
        System.arraycopy(abstractC3741ILlArr, 1, lilArr, 0, length);
        return lilArr;
    }

    /* JADX INFO: renamed from: i丨l, reason: contains not printable characters */
    public boolean m14875il() {
        if (this.f18427IilL) {
            return false;
        }
        this.f18427IilL = true;
        return true;
    }

    /* JADX INFO: renamed from: i丨丨L, reason: contains not printable characters */
    public AbstractC3741ILl[] m14877iL(AbstractC3741ILl[] abstractC3741ILlArr) {
        this.f32462LIIL = abstractC3741ILlArr;
        if ((this.f18424ILlLl & 8388608) != 0) {
            Lil[] lilArrILIIiI = ILIIiI();
            int length = lilArrILIIiI == null ? 0 : lilArrILIIiI.length;
            for (int i = 0; i < length; i++) {
                ((LlLI1) lilArrILIIiI[i]).f32462LIIL = abstractC3741ILlArr;
            }
        }
        return abstractC3741ILlArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l1IIi1丨 */
    public void mo584l1IIi1(Set set) {
        if (this.f32463LIii1II) {
            return;
        }
        this.f32463LIii1II = true;
        try {
            AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
            if (abstractC3741ILl != null) {
                abstractC3741ILl.mo584l1IIi1(set);
            }
            if (this.f32462LIIL != null) {
                int i = 0;
                while (true) {
                    AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
                    if (i >= abstractC3741ILlArr.length) {
                        break;
                    }
                    abstractC3741ILlArr[i].mo584l1IIi1(set);
                    i++;
                }
            }
        } finally {
            this.f32463LIii1II = false;
        }
    }

    /* JADX INFO: renamed from: li丨1, reason: contains not printable characters */
    public boolean m14879li1(Lil lil) {
        if (Lil.m14849iI1iI(this.f18429LLi1.mo569I1L11L(), lil)) {
            return true;
        }
        int length = this.f32462LIIL.length;
        for (int i = 0; i < length; i++) {
            if (Lil.m14849iI1iI(this.f32462LIIL[i].mo569I1L11L(), lil)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨1 */
    public boolean mo148611() {
        return this.f18432lilli.m14956ili() && this.f18432lilli.f18600i1i.f32972LiL1 && (this.f18424ILlLl & 108086391056891904L) == 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨L */
    public AbstractC3741ILl[] mo589L() {
        return this.f32462LIIL;
    }

    /* JADX INFO: renamed from: 丨L1I1Ll, reason: contains not printable characters */
    public char[] m14881L1I1Ll() {
        AbstractC3741ILl abstractC3741ILl;
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append(this.f32434iIL);
        stringBuffer.append(AbstractJsonLexerKt.COLON);
        AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
        int length = abstractC3741ILlArr == null ? 0 : abstractC3741ILlArr.length;
        if ((length == 0 || Lil.m14849iI1iI(this.f18430Lilil, this.f18429LLi1)) && (abstractC3741ILl = this.f18429LLi1) != null) {
            stringBuffer.append(abstractC3741ILl.mo578ili11());
        }
        for (int i = 0; i < length; i++) {
            stringBuffer.append(AbstractJsonLexerKt.COLON);
            stringBuffer.append(this.f32462LIIL[i].mo578ili11());
        }
        int length2 = stringBuffer.length();
        char[] cArr = new char[length2];
        stringBuffer.getChars(0, length2, cArr, 0);
        return cArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0126  */
    /* JADX INFO: renamed from: 丨L丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants.BoundCheckStatus m14882L(Il1iLLi.li1Ii1i r17, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r18, Il1iLLi.AbstractC1188ili r19, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii r20) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1.m14882L(Il1iLLi.丨li1Ii1i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, Il1iLLi.丨ili丨, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii):org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants$BoundCheckStatus");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iIli1 */
    public long mo590iIli1() {
        if (!this.f32463LIii1II) {
            this.f32463LIii1II = true;
            try {
                AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
                if (abstractC3741ILl != null) {
                    this.f18424ILlLl |= abstractC3741ILl.mo590iIli1();
                }
                AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
                if (abstractC3741ILlArr != null) {
                    for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILlArr) {
                        this.f18424ILlLl |= abstractC3741ILl2.mo590iIli1();
                    }
                }
            } finally {
                this.f32463LIii1II = false;
            }
        }
        return super.mo590iIli1();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005e A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:5:0x0019, B:8:0x001f, B:10:0x0027, B:13:0x0036, B:15:0x003a, B:17:0x003e, B:19:0x0048, B:20:0x004b, B:24:0x0054, B:27:0x0063, B:26:0x005e), top: B:34:0x0019 }] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public char[] mo591iIIi1(p18811.IL r7, boolean r8) {
        /*
            r6 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r1 = 10
            r0.<init>(r1)
            r6.mo14771IlLLl(r0, r7)
            char[] r1 = r6.mo550LIIlL()
            r0.append(r1)
            boolean r1 = r6.f32463LIii1II
            r2 = 0
            if (r1 != 0) goto L77
            r1 = 1
            r6.f32463LIii1II = r1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r1 = r6.f18429LLi1     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = " extends "
            if (r1 == 0) goto L36
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = r6.f18430Lilil     // Catch: java.lang.Throwable -> L34
            boolean r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r4, r1)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L36
            r0.append(r3)     // Catch: java.lang.Throwable -> L34
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r1 = r6.f18429LLi1     // Catch: java.lang.Throwable -> L34
            char[] r1 = r1.mo591iIIi1(r7, r8)     // Catch: java.lang.Throwable -> L34
            r0.append(r1)     // Catch: java.lang.Throwable -> L34
            goto L36
        L34:
            r7 = move-exception
            goto L74
        L36:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r1 = r6.f32462LIIL     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L71
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r4 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II     // Catch: java.lang.Throwable -> L34
            if (r1 == r4) goto L71
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r1 = r6.f18430Lilil     // Catch: java.lang.Throwable -> L34
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r4 = r6.f18429LLi1     // Catch: java.lang.Throwable -> L34
            boolean r1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(r1, r4)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L4b
            r0.append(r3)     // Catch: java.lang.Throwable -> L34
        L4b:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r1 = r6.f32462LIIL     // Catch: java.lang.Throwable -> L34
            int r1 = r1.length     // Catch: java.lang.Throwable -> L34
            r3 = r2
        L4f:
            if (r3 < r1) goto L52
            goto L71
        L52:
            if (r3 > 0) goto L5e
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = r6.f18430Lilil     // Catch: java.lang.Throwable -> L34
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r5 = r6.f18429LLi1     // Catch: java.lang.Throwable -> L34
            boolean r4 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r4, r5)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L63
        L5e:
            java.lang.String r4 = " & "
            r0.append(r4)     // Catch: java.lang.Throwable -> L34
        L63:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r4 = r6.f32462LIIL     // Catch: java.lang.Throwable -> L34
            r4 = r4[r3]     // Catch: java.lang.Throwable -> L34
            char[] r4 = r4.mo591iIIi1(r7, r8)     // Catch: java.lang.Throwable -> L34
            r0.append(r4)     // Catch: java.lang.Throwable -> L34
            int r3 = r3 + 1
            goto L4f
        L71:
            r6.f32463LIii1II = r2
            goto L77
        L74:
            r6.f32463LIii1II = r2
            throw r7
        L77:
            int r7 = r0.length()
            char[] r8 = new char[r7]
            r0.getChars(r2, r7, r8, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1.mo591iIIi1(丨11.I丨L, boolean):char[]");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public void mo592iILLl(AbstractC1188ili abstractC1188ili, Lil lil, iILLl iilll, int i) {
        Lil lilM14940lIiI;
        int i2;
        if (this.f18426IIL != iilll.f21677ILil) {
            return;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 132) {
            if (iMo507llL1ii == 516 || iMo507llL1ii == 65540) {
                return;
            }
        } else if (lil == Lil.f32458iIiII || (lilM14940lIiI = abstractC1188ili.llliI().m14940lIiI(lil)) == lil) {
            return;
        } else {
            lil = lilM14940lIiI;
        }
        if (i != 0) {
            i2 = 1;
            if (i == 1) {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        iilll.I1I(this, lil, i2);
    }

    /* JADX INFO: renamed from: 丨li, reason: contains not printable characters */
    public void m14883li(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl iilll) {
        int length;
        long jM14628lL = NullAnnotationMatching.m14628lL(this.f18424ILlLl);
        Lil lil = this.f18430Lilil;
        if (lil != null && lil.Lil()) {
            long jM14628lL2 = NullAnnotationMatching.m14628lL(this.f18430Lilil.f18424ILlLl);
            if (jM14628lL2 != 0) {
                if (jM14628lL == 0) {
                    if ((jM14628lL2 & 72057594037927936L) != 0) {
                        jM14628lL = jM14628lL2;
                    }
                } else if (jM14628lL2 != jM14628lL && iilll != null) {
                    this.f18430Lilil = III(iilll, this.f18430Lilil, jM14628lL2, jM14628lL, abstractC1188ili);
                }
            }
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
        if (abstractC3741ILlArr != null && (length = abstractC3741ILlArr.length) != 0) {
            while (true) {
                int i = length - 1;
                if (i < 0) {
                    break;
                }
                AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArr[i];
                long jM14628lL3 = NullAnnotationMatching.m14628lL(abstractC3741ILl.f18424ILlLl);
                if (jM14628lL3 != 0) {
                    if (jM14628lL == 0) {
                        if ((jM14628lL3 & 72057594037927936L) != 0) {
                            jM14628lL = jM14628lL3;
                        }
                    } else if (jM14628lL3 != jM14628lL && iilll != null) {
                        abstractC3741ILlArr[i] = (AbstractC3741ILl) III(iilll, abstractC3741ILl, jM14628lL3, jM14628lL, abstractC1188ili);
                    }
                }
                length = i;
            }
        }
        if (jM14628lL != 0) {
            this.f18424ILlLl |= 1048576 | jM14628lL;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public Lil mo598(Lil lil) {
        return new LlLI1(this);
    }

    /* JADX INFO: renamed from: 丨丨1lIii, reason: contains not printable characters */
    public final TypeReference m148851lIii(Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl iilll) {
        TypeReference typeReference = iilll.f17850Ill;
        if (typeReference != null && Lil.m14849iI1iI(typeReference.f32223LlIILI, lil)) {
            return iilll.f17850Ill;
        }
        TypeReference[] typeReferenceArr = iilll.f32356l11IL;
        if (typeReferenceArr == null) {
            return null;
        }
        for (int i = 0; i < typeReferenceArr.length; i++) {
            if (Lil.m14849iI1iI(typeReferenceArr[i].f32223LlIILI, lil)) {
                return typeReferenceArr[i];
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:5:0x0016, B:8:0x001c, B:10:0x0024, B:13:0x0033, B:15:0x0037, B:17:0x003b, B:19:0x0045, B:20:0x0048, B:24:0x0051, B:27:0x0060, B:26:0x005b), top: B:34:0x0016 }] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String mo6001() {
        /*
            r6 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r1 = 10
            r0.<init>(r1)
            java.lang.String r1 = super.mo6001()
            r0.append(r1)
            boolean r1 = r6.f32463LIii1II
            if (r1 != 0) goto L74
            r1 = 1
            r6.f32463LIii1II = r1
            r1 = 0
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r2 = r6.f18429LLi1     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = " extends "
            if (r2 == 0) goto L33
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = r6.f18430Lilil     // Catch: java.lang.Throwable -> L31
            boolean r2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r4, r2)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L33
            r0.append(r3)     // Catch: java.lang.Throwable -> L31
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r2 = r6.f18429LLi1     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r2.mo6001()     // Catch: java.lang.Throwable -> L31
            r0.append(r2)     // Catch: java.lang.Throwable -> L31
            goto L33
        L31:
            r0 = move-exception
            goto L71
        L33:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r2 = r6.f32462LIIL     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L6e
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r4 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II     // Catch: java.lang.Throwable -> L31
            if (r2 == r4) goto L6e
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r2 = r6.f18430Lilil     // Catch: java.lang.Throwable -> L31
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r4 = r6.f18429LLi1     // Catch: java.lang.Throwable -> L31
            boolean r2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(r2, r4)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L48
            r0.append(r3)     // Catch: java.lang.Throwable -> L31
        L48:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r2 = r6.f32462LIIL     // Catch: java.lang.Throwable -> L31
            int r2 = r2.length     // Catch: java.lang.Throwable -> L31
            r3 = r1
        L4c:
            if (r3 < r2) goto L4f
            goto L6e
        L4f:
            if (r3 > 0) goto L5b
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = r6.f18430Lilil     // Catch: java.lang.Throwable -> L31
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r5 = r6.f18429LLi1     // Catch: java.lang.Throwable -> L31
            boolean r4 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r4, r5)     // Catch: java.lang.Throwable -> L31
            if (r4 == 0) goto L60
        L5b:
            java.lang.String r4 = " & "
            r0.append(r4)     // Catch: java.lang.Throwable -> L31
        L60:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r4 = r6.f32462LIIL     // Catch: java.lang.Throwable -> L31
            r4 = r4[r3]     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = r4.mo6001()     // Catch: java.lang.Throwable -> L31
            r0.append(r4)     // Catch: java.lang.Throwable -> L31
            int r3 = r3 + 1
            goto L4c
        L6e:
            r6.f32463LIii1II = r1
            goto L74
        L71:
            r6.f32463LIii1II = r1
            throw r0
        L74:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1.mo6001():java.lang.String");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I11II丨i */
    public boolean mo769I11IIi(Lil lil, boolean z) {
        if (m14776iLiliI(lil)) {
            return true;
        }
        Lil lil2 = this.f18430Lilil;
        if (lil2 != null && lil2.mo769I11IIi(lil, z)) {
            return true;
        }
        AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
        if (abstractC3741ILl != null && abstractC3741ILl.mo769I11IIi(lil, z)) {
            return true;
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
        if (abstractC3741ILlArr != null) {
            int length = abstractC3741ILlArr.length;
            for (int i = 0; i < length; i++) {
                if (this.f32462LIIL[i].mo769I11IIi(lil, false)) {
                    return true;
                }
            }
        }
        if (lil.f18423lilIL == 1) {
            return true;
        }
        return false;
    }

    public final Lil III(org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl iilll, Lil lil, long j, long j2, AbstractC1188ili abstractC1188ili) {
        Annotation annotationIlll = m148851lIii(lil, iilll).illl(j);
        if (annotationIlll != null) {
            abstractC1188ili.mo559IlL1ll1().lI11lLL(annotationIlll, j2);
            this.f18424ILlLl &= -108086391056891905L;
            return lil;
        }
        return lil.IlILI();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public Lil IlILI() {
        if (!I1()) {
            return this;
        }
        Lil lilILI1Ll = this.f18432lilli.ILI1Ll(this);
        Il1iLLi.ILil[] iLilArrM14908I1L11L = this.f18432lilli.m14908I1L11L(this.f18425II);
        if (iLilArrM14908I1L11L.length > 0) {
            return this.f18432lilli.m14957lL(lilILI1Ll, iLilArrM14908I1L11L);
        }
        return lilILI1Ll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    /* JADX INFO: renamed from: IlL丨Ll */
    public void mo14771IlLLl(StringBuffer stringBuffer, IL il2) {
        LlLI1[] llLI1ArrM519ili;
        LlLI1 llLI1;
        int length = stringBuffer.length();
        super.mo14771IlLLl(stringBuffer, il2);
        if (length == stringBuffer.length() && I1()) {
            I1I i1i = this.f18426IIL;
            if (i1i instanceof AbstractC3741ILl) {
                llLI1ArrM519ili = ((AbstractC3741ILl) i1i).mo636iiLL();
            } else if (i1i instanceof I1L11L) {
                llLI1ArrM519ili = ((I1L11L) i1i).m519ili();
            } else {
                llLI1ArrM519ili = null;
            }
            if (llLI1ArrM519ili != null) {
                int length2 = llLI1ArrM519ili.length;
                int i = this.f18431LlI1;
                if (length2 > i && (llLI1 = llLI1ArrM519ili[i]) != this) {
                    llLI1.mo14771IlLLl(stringBuffer, il2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: LLi丨, reason: contains not printable characters */
    public iIIi1[] m14872LLi(LIll lIll, IIi iIi) {
        int i;
        int iLl11 = Ll11();
        if (iLl11 == 0) {
            return I1I.f18363ILi;
        }
        iIIi1[] iiii1Arr = new iIIi1[iLl11];
        int i2 = 0;
        if (!this.f18430Lilil.LII()) {
            iiii1Arr[0] = iIIi1.ILil(iIi, this.f18430Lilil, lIll);
            i = 1;
        } else {
            i = 0;
        }
        while (true) {
            AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
            if (i2 >= abstractC3741ILlArr.length) {
                return iiii1Arr;
            }
            iiii1Arr[i] = iIIi1.ILil(iIi, abstractC3741ILlArr[i2], lIll);
            i2++;
            i++;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo577iL11ll() {
        if (m14866i11i()) {
            return this.f18432lilli.ILI1Ll(this);
        }
        return this;
    }

    public Lil ilii(Lil lil) {
        if (m14866i11i()) {
            if (i11LI()) {
                lil = lil.IlILI();
            }
            Il1iLLi.ILil[] iLilArr = this.f18425II;
            if (iLilArr != I1I.f18364Ill) {
                return this.f18432lilli.m14957lL(lil, iLilArr);
            }
            return lil;
        }
        return lil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        if (m14866i11i()) {
            return super.mo6001();
        }
        return new String(this.f32434iIL);
    }

    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public TypeConstants.BoundCheckStatus m14876ili(li1Ii1i li1ii1i, Lil lil, AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii) {
        TypeConstants.BoundCheckStatus boundCheckStatusM14882L = m14882L(li1ii1i, lil, abstractC1188ili, iL1Iii);
        if (boundCheckStatusM14882L == TypeConstants.BoundCheckStatus.MISMATCH && (lil instanceof LlLI1) && abstractC1188ili != null) {
            Lil lil2 = ((LlLI1) lil).f18430Lilil;
            if (lil2 instanceof lIiI) {
                return boundCheckStatusM14882L.betterOf(m14876ili(li1ii1i, lil2.mo773LLlI1(abstractC1188ili, -1, -1), abstractC1188ili, iL1Iii));
            }
        }
        return boundCheckStatusM14882L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX INFO: renamed from: liIl丨il, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m14878liIlil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 r8, Il1iLLi.li1Ii1i r9) {
        /*
            r7 = this;
            boolean r0 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r7, r8)
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r0 = r7.f32462LIIL
            int r0 = r0.length
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r2 = r8.f32462LIIL
            int r2 = r2.length
            r3 = 0
            if (r0 == r2) goto L12
            return r3
        L12:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r2 = r7.f18429LLi1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r4 = r8.f18429LLi1
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = Il1iLLi.AbstractC1188ili.m858i1lL1l(r9, r4)
            boolean r2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(r2, r4)
            if (r2 == 0) goto L21
            return r3
        L21:
            r2 = r3
        L22:
            if (r2 < r0) goto L25
            return r1
        L25:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r4 = r8.f32462LIIL
            r4 = r4[r2]
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = Il1iLLi.AbstractC1188ili.m858i1lL1l(r9, r4)
            r5 = r3
        L2e:
            if (r5 < r0) goto L31
            return r3
        L31:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l[] r6 = r7.f32462LIIL
            r6 = r6[r5]
            boolean r6 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r4, r6)
            if (r6 == 0) goto L3e
            int r2 = r2 + 1
            goto L22
        L3e:
            int r5 = r5 + 1
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1.m14878liIlil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, Il1iLLi.丨li1Ii1i):boolean");
    }

    public String toString() {
        if (m14866i11i()) {
            return mo6001();
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append(Typography.less);
        stringBuffer.append(this.f32434iIL);
        AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
        if (abstractC3741ILl != null && Lil.m14849iI1iI(this.f18430Lilil, abstractC3741ILl)) {
            stringBuffer.append(" extends ");
            stringBuffer.append(this.f18429LLi1.mo580ill());
        }
        AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
        if (abstractC3741ILlArr != null && abstractC3741ILlArr != I1I.f18366iI1II) {
            if (Lil.lIlIl(this.f18430Lilil, this.f18429LLi1)) {
                stringBuffer.append(" extends ");
            }
            int length = this.f32462LIIL.length;
            for (int i = 0; i < length; i++) {
                if (i > 0 || Lil.m14849iI1iI(this.f18430Lilil, this.f18429LLi1)) {
                    stringBuffer.append(" & ");
                }
                stringBuffer.append(this.f32462LIIL[i].mo580ill());
            }
        }
        stringBuffer.append(Typography.greater);
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IiIi */
    public void mo587IiIi(Il1iLLi.ILil[] iLilArr, boolean z) {
        if (getClass() == LlLI1.class) {
            this.f18432lilli.f18601iI1II.Ilil(this);
        } else {
            this.f18432lilli.ILI1Ll(this);
        }
        super.mo587IiIi(iLilArr, z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        return iIi1();
    }

    /* JADX INFO: renamed from: 丨l丨l, reason: contains not printable characters */
    public boolean m14884ll(Lil lil) {
        if (!lil.mo14863IL1iLI() && !lil.LII() && lil.f18423lilIL != 1) {
            return true;
        }
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = lil.mo581i1lL1l();
        if (abstractC3741ILlMo581i1lL1l != null && abstractC3741ILlMo581i1lL1l.f18423lilIL != 1 && !abstractC3741ILlMo581i1lL1l.mo14863IL1iLI()) {
            return true;
        }
        return false;
    }

    public LlLI1(char[] cArr, C3742il c3742il) {
        this.f32463LIii1II = false;
        this.f18427IilL = false;
        this.f32434iIL = cArr;
        this.f18398iLLILi = 1073741825;
        this.f18424ILlLl |= 536870912;
        this.f18432lilli = c3742il;
        this.f32433IiIllLI = C.BUFFER_FLAG_FIRST_SAMPLE;
    }

    public LlLI1(LlLI1 llLI1) {
        super(llLI1);
        this.f32463LIii1II = false;
        this.f18427IilL = false;
        this.f18426IIL = llLI1.f18426IIL;
        this.f18431LlI1 = llLI1.f18431LlI1;
        this.f18430Lilil = llLI1.f18430Lilil;
        this.f18429LLi1 = llLI1.f18429LLi1;
        AbstractC3741ILl[] abstractC3741ILlArr = llLI1.f32462LIIL;
        if (abstractC3741ILlArr != null) {
            int length = abstractC3741ILlArr.length;
            if (length > 0) {
                AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[length];
                this.f32462LIIL = abstractC3741ILlArr2;
                System.arraycopy(abstractC3741ILlArr, 0, abstractC3741ILlArr2, 0, length);
            } else {
                this.f32462LIIL = I1I.f18366iI1II;
            }
        }
        this.f18428LLil1iI = llLI1.f18428LLil1iI;
        this.f18432lilli = llLI1.f18432lilli;
        llLI1.f18424ILlLl |= 8388608;
        this.f18424ILlLl &= -8388609;
    }
}
