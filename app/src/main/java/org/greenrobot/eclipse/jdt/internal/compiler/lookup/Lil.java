package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C0018;
import Il1iLLi.I1L11L;
import Il1iLLi.IlL1ll1;
import Il1iLLi.IliLL1i;
import Il1iLLi.LI11;
import Il1iLLi.LIIlL;
import Il1iLLi.LIll;
import Il1iLLi.LiL1;
import Il1iLLi.iILLl;
import Il1iLLi.iIi1;
import Il1iLLi.lI11lLL;
import java.util.List;
import java.util.Set;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import p18811.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class Lil extends I1I {

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public int f18423lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public long f18424ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public Il1iLLi.ILil[] f18425II;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public static final AbstractC3741ILl f32456LLl = new IL1Iii();

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public static final ILil f32457Ll = new ILil(10, TypeConstants.f18445IIiI, new char[]{'I'});

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public static final ILil f18422i1iIiI = new ILil(3, TypeConstants.f18464L11, new char[]{'B'});

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public static final ILil f32461lili = new ILil(4, TypeConstants.f18479LlIl, new char[]{'S'});

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public static final ILil f32455Il1 = new ILil(2, TypeConstants.f18444I1L11L, new char[]{'C'});

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public static final ILil f32459iLl = new ILil(7, TypeConstants.f18532lliiI1, new char[]{'J'});

    /* JADX INFO: renamed from: ilI丨L丨I, reason: contains not printable characters */
    public static final ILil f18421ilILI = new ILil(9, TypeConstants.f32518LLL, new char[]{'F'});

    /* JADX INFO: renamed from: iii, reason: collision with root package name */
    public static final ILil f32460iii = new ILil(8, TypeConstants.f18488iI1iI, new char[]{'D'});

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public static final ILil f18420IlL = new ILil(5, TypeConstants.f18448ILLIi, new char[]{'Z'});

    /* JADX INFO: renamed from: iIiII, reason: collision with root package name */
    public static final LI11 f32458iIiII = new LI11();

    /* JADX INFO: renamed from: Il1丨Ll丨1, reason: contains not printable characters */
    public static final LIIlL f18419Il1Ll1 = new LIIlL();

    public Lil() {
        this.f18423lilIL = Integer.MAX_VALUE;
        this.f18424ILlLl = 0L;
        this.f18425II = I1I.f18364Ill;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static boolean m14849iI1iI(Lil lil, Lil lil2) {
        if (lil == lil2) {
            return true;
        }
        if (lil != null && lil2 != null) {
            int i = lil.f18423lilIL;
            if (i != Integer.MAX_VALUE && i == lil2.f18423lilIL) {
                return true;
            }
            if ((lil instanceof L11I) && (lil2 instanceof L11I) && ((L11I) lil).f18441iLi == ((L11I) lil2).f18441iLi) {
                return true;
            }
        }
        return false;
    }

    public static boolean lIlIl(Lil lil, Lil lil2) {
        int i;
        if (lil == lil2) {
            return false;
        }
        return lil == null || lil2 == null || (i = lil.f18423lilIL) == Integer.MAX_VALUE || i != lil2.f18423lilIL;
    }

    public boolean I11L() {
        return false;
    }

    /* JADX INFO: renamed from: I1L丨11L */
    public Lil mo569I1L11L() {
        return this;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public I1L11L mo14850IIiI() {
        return null;
    }

    public Lil IL1() {
        return this;
    }

    public boolean ILI1Ll() {
        return false;
    }

    /* JADX INFO: renamed from: ILL丨Ii */
    public void mo570ILLIi() {
    }

    public Lil IlILI() {
        return this;
    }

    public Lil IliI(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        return this;
    }

    /* JADX INFO: renamed from: Il丨iLL1i */
    public Lil mo571IliLL1i(LIll lIll, Lil lil) {
        return this;
    }

    /* JADX INFO: renamed from: I丨 */
    public abstract LiL1 mo548I();

    /* JADX INFO: renamed from: I丨Ii */
    public abstract char[] mo549IIi();

    /* JADX INFO: renamed from: L11丨 */
    public int mo14733L11() {
        return 0;
    }

    /* JADX INFO: renamed from: L11丨丨丨1 */
    public boolean mo627L111(AbstractC1188ili abstractC1188ili) {
        return true;
    }

    public boolean L1iI1(int i) {
        return false;
    }

    public boolean LI11() {
        return false;
    }

    public boolean LII() {
        return false;
    }

    /* JADX INFO: renamed from: LIIl丨丨L */
    public abstract char[] mo550LIIlL();

    public boolean LIlLi() {
        return false;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l */
    public AbstractC3741ILl mo628LIll() {
        return null;
    }

    public abstract boolean LL(Lil lil, AbstractC1188ili abstractC1188ili);

    public boolean LLL() {
        return true;
    }

    /* JADX INFO: renamed from: LLi丨l */
    public Lil mo609LLil() {
        return null;
    }

    public boolean Li1l() {
        return false;
    }

    public boolean LiL1() {
        return false;
    }

    public boolean Liil1L1l(Lil lil) {
        return LL(lil, null);
    }

    /* JADX INFO: renamed from: Lil丨I丨 */
    public Lil mo573LilI(AbstractC1188ili abstractC1188ili) {
        return this;
    }

    public boolean Ll1(Lil[] lilArr, int i) {
        for (int i2 = 0; i2 < lilArr.length; i2++) {
            if (i2 != i && m14849iI1iI(lilArr[i2], this)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: LlIl丨 */
    public Lil mo725LlIl(AbstractC1188ili abstractC1188ili, Lil[] lilArr) {
        return this;
    }

    /* JADX INFO: renamed from: Lll丨I11 */
    public boolean mo574LllI11() {
        return false;
    }

    /* JADX INFO: renamed from: L丨1l */
    public List mo575L1l(List list) {
        return list;
    }

    /* JADX INFO: renamed from: L丨lLLL */
    public Lil mo576LlLLL() {
        return null;
    }

    public AbstractC3741ILl[] iI() {
        return null;
    }

    /* JADX INFO: renamed from: iI1L1丨Ll */
    public boolean mo551iI1L1Ll() {
        return false;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean m14855iIl1il(Lil lil, AbstractC1188ili abstractC1188ili) {
        if (lil == null) {
            return false;
        }
        if (m14849iI1iI(this, lil) || LL(lil, abstractC1188ili)) {
            return true;
        }
        if (ill1LI1l() != lil.ill1LI1l()) {
            Lil lilM14940lIiI = abstractC1188ili.llliI().m14940lIiI(this);
            if (m14849iI1iI(lilM14940lIiI, lil) || lilM14940lIiI.LL(lil, abstractC1188ili)) {
                return true;
            }
        }
        return false;
    }

    public boolean iIlL1() {
        return false;
    }

    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo577iL11ll() {
        return this;
    }

    /* JADX INFO: renamed from: iiIIi丨11 */
    public I1L11L mo770iiIIi11(AbstractC1188ili abstractC1188ili, boolean z) {
        return null;
    }

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public Lil[] mo14858ii1() {
        return null;
    }

    /* JADX INFO: renamed from: il丨iiL丨 */
    public boolean mo579iliiL(boolean z) {
        return true;
    }

    /* JADX INFO: renamed from: i丨1I1I1l */
    public boolean mo14778i1I1I1l() {
        return false;
    }

    /* JADX INFO: renamed from: i丨1lL1l */
    public AbstractC3741ILl mo581i1lL1l() {
        return null;
    }

    /* JADX INFO: renamed from: i丨ILiiLl */
    public boolean mo14779iILiiLl(AbstractC1188ili abstractC1188ili) {
        return false;
    }

    /* JADX INFO: renamed from: i丨LI */
    public boolean mo837iLI() {
        return false;
    }

    /* JADX INFO: renamed from: i丨丨Ll */
    public lI11lLL[] mo763iLl() {
        return null;
    }

    /* JADX INFO: renamed from: l1IIi1丨 */
    public void mo584l1IIi1(Set set) {
    }

    public boolean lI11lLL(boolean z) {
        return false;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean mo14859lIIiIlL() {
        return false;
    }

    /* JADX INFO: renamed from: lI丨II */
    public int mo585lIII() {
        return -1;
    }

    public void lL() {
    }

    public Lil llI() {
        return this;
    }

    public AbstractC3741ILl llliI() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return 4;
    }

    /* JADX INFO: renamed from: l丨 */
    public boolean mo646l() {
        return false;
    }

    /* JADX INFO: renamed from: l丨liiI1 */
    public AbstractC3741ILl mo764lliiI1() {
        return null;
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public boolean mo148611() {
        return false;
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public boolean mo14863IL1iLI() {
        return false;
    }

    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public int mo588IlL1ll1() {
        return -1;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public void mo592iILLl(AbstractC1188ili abstractC1188ili, Lil lil, iILLl iilll, int i) {
    }

    /* JADX INFO: renamed from: 丨li1Ii1i */
    public boolean mo594li1Ii1i() {
        return false;
    }

    /* JADX INFO: renamed from: 丨ll丨I11I */
    public boolean mo14788llI11I() {
        return false;
    }

    /* JADX INFO: renamed from: 丨l丨 */
    public Lil[] mo596l() {
        return null;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public Lil mo773LLlI1(AbstractC1188ili abstractC1188ili, int i, int i2) {
        return this;
    }

    /* JADX INFO: renamed from: 丨丨Li丨i */
    public void mo599Lii(IlL1ll1 ilL1ll1, AbstractC3741ILl abstractC3741ILl, C3742il c3742il) {
    }

    /* JADX INFO: renamed from: 丨丨丨丨 */
    public int mo840() {
        return 0;
    }

    public class IL1Iii extends AbstractC3741ILl {
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
        public boolean L1iI1(int i) {
            return false;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
        /* JADX INFO: renamed from: ll丨L1ii */
        public int mo507llL1ii() {
            return 16388;
        }

        public IL1Iii() {
            this.f18423lilIL = 0;
        }
    }

    public boolean I1() {
        return (this.f18424ILlLl & 1048576) != 0;
    }

    public final boolean I1IILIIL() {
        return (this.f18424ILlLl & 1) != 0;
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public final boolean m14854Li1IL1() {
        int i;
        return ((this.f18424ILlLl & 2) == 0 || (i = this.f18423lilIL) == 6 || i == 12) ? false : true;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public I1L11L[] mo632LlLiLL(char[] cArr) {
        return I1I.f18362I1l;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final Il1iLLi.ILil[] m14856iILilI() {
        return this.f18425II;
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public final boolean m14857iil1() {
        switch (this.f18423lilIL) {
            case 2:
            case 3:
            case 4:
            case 7:
            case 8:
            case 9:
            case 10:
                return true;
            case 5:
            case 6:
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: ii丨丨LL */
    public LlLI1[] mo636iiLL() {
        return I1I.f18365i1i;
    }

    public final boolean ill1LI1l() {
        return (this.f18424ILlLl & 2) != 0;
    }

    public final boolean l1Lll() {
        return (this.f18424ILlLl & 32) != 0;
    }

    public final boolean lI1I1() {
        return (this.f18424ILlLl & 16) != 0;
    }

    public final boolean li() {
        return (this.f18424ILlLl & 8) != 0;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public AbstractC3741ILl m14860li11(int i, boolean z) {
        AbstractC3741ILl[] abstractC3741ILlArr;
        AbstractC3741ILl[] abstractC3741ILlArr2;
        if (!(this instanceof AbstractC3741ILl)) {
            return null;
        }
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = (AbstractC3741ILl) this;
        if (abstractC3741ILlMo581i1lL1l.f18423lilIL == i || m14868l1L().f18423lilIL == i) {
            return abstractC3741ILlMo581i1lL1l;
        }
        if (z) {
            do {
                abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
                if (abstractC3741ILlMo581i1lL1l == null) {
                    return null;
                }
                if (abstractC3741ILlMo581i1lL1l.f18423lilIL == i) {
                    break;
                }
            } while (abstractC3741ILlMo581i1lL1l.m14868l1L().f18423lilIL != i);
            return abstractC3741ILlMo581i1lL1l;
        }
        int length = 0;
        AbstractC3741ILl[] abstractC3741ILlArr3 = null;
        do {
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = abstractC3741ILlMo581i1lL1l.mo589L();
            if (abstractC3741ILlArrMo589L != null && abstractC3741ILlArrMo589L != I1I.f18366iI1II) {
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
                    int i2 = length;
                    for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArrMo589L) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= i2) {
                                abstractC3741ILlArr2[i2] = abstractC3741ILl;
                                i2++;
                                break;
                            }
                            if (m14849iI1iI(abstractC3741ILl, abstractC3741ILlArr2[i3])) {
                                break;
                            }
                            i3++;
                        }
                    }
                    abstractC3741ILlArr3 = abstractC3741ILlArr2;
                    length = i2;
                }
            }
            abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
        } while (abstractC3741ILlMo581i1lL1l != null);
        for (int i4 = 0; i4 < length; i4++) {
            AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArr3[i4];
            if (abstractC3741ILl2.f18423lilIL == i || abstractC3741ILl2.m14868l1L().f18423lilIL == i) {
                return abstractC3741ILl2;
            }
            AbstractC3741ILl[] abstractC3741ILlArrMo589L2 = abstractC3741ILl2.mo589L();
            if (abstractC3741ILlArrMo589L2 != null && abstractC3741ILlArrMo589L2 != I1I.f18366iI1II) {
                int length3 = length + abstractC3741ILlArrMo589L2.length;
                if (length3 >= abstractC3741ILlArr3.length) {
                    abstractC3741ILlArr = new AbstractC3741ILl[length3 + 5];
                    System.arraycopy(abstractC3741ILlArr3, 0, abstractC3741ILlArr, 0, length);
                } else {
                    abstractC3741ILlArr = abstractC3741ILlArr3;
                }
                int i5 = length;
                for (AbstractC3741ILl abstractC3741ILl3 : abstractC3741ILlArrMo589L2) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                            abstractC3741ILlArr[i5] = abstractC3741ILl3;
                            i5++;
                            break;
                        }
                        if (m14849iI1iI(abstractC3741ILl3, abstractC3741ILlArr[i6])) {
                            break;
                        }
                        i6++;
                    }
                }
                abstractC3741ILlArr3 = abstractC3741ILlArr;
                length = i5;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final boolean m148621iIl() {
        return (this.f18424ILlLl & 131072) != 0;
    }

    /* JADX INFO: renamed from: 丨IiIi */
    public void mo587IiIi(Il1iLLi.ILil[] iLilArr, boolean z) {
        this.f18424ILlLl |= 2097152;
        if (iLilArr == null || iLilArr.length == 0) {
            return;
        }
        this.f18425II = iLilArr;
        if (z) {
            for (Il1iLLi.ILil iLil : iLilArr) {
                if (iLil != null) {
                    if (iLil.f21567IL1Iii.m14773LII1(64)) {
                        this.f18424ILlLl |= 36028797020012544L;
                    } else if (iLil.f21567IL1Iii.m14773LII1(32)) {
                        this.f18424ILlLl |= 72057594038976512L;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public final boolean m14865IillIi() {
        return (this.f18424ILlLl & 4) != 0;
    }

    /* JADX INFO: renamed from: 丨L */
    public AbstractC3741ILl[] mo589L() {
        return I1I.f18366iI1II;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final boolean m14866i11i() {
        return (this.f18424ILlLl & 2097152) != 0;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL */
    public boolean mo962i11LL() {
        switch (this.f18423lilIL) {
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: 丨iIli1 */
    public long mo590iIli1() {
        return this.f18424ILlLl & 1048576;
    }

    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public char[] mo591iIIi1(IL il2, boolean z) {
        return z ? mo520lL() : iIi1();
    }

    /* JADX INFO: renamed from: 丨丨 */
    public Lil mo598(Lil lil) {
        throw new IllegalStateException("TypeBinding#clone() should have been overridden");
    }

    public static final Lil l11(AbstractC1188ili abstractC1188ili, int i) {
        switch (i) {
            case 1:
                return abstractC1188ili.lL();
            case 2:
                return f32455Il1;
            case 3:
                return f18422i1iIiI;
            case 4:
                return f32461lili;
            case 5:
                return f18420IlL;
            case 6:
            default:
                return null;
            case 7:
                return f32459iLl;
            case 8:
                return f32460iii;
            case 9:
                return f18421ilILI;
            case 10:
                return f32457Ll;
            case 11:
                return abstractC1188ili.l1Lll();
        }
    }

    /* JADX INFO: renamed from: I11II丨i */
    public boolean mo769I11IIi(Lil lil, boolean z) {
        return Liil1L1l(lil);
    }

    public final boolean IIi1II(Lil lil) {
        if (lil.LII()) {
            if (LII()) {
                return false;
            }
            if (!I1IILIIL() && ((!(this instanceof AbstractC3741ILl) || !((AbstractC3741ILl) this).ililL1L1()) && (!mo14863IL1iLI() || !((LlLI1) this).mo581i1lL1l().ililL1L1()))) {
                return false;
            }
            return !Liil1L1l(lil);
        }
        if (LII()) {
            if (lil.I1IILIIL() || (((lil instanceof AbstractC3741ILl) && ((AbstractC3741ILl) lil).ililL1L1()) || (lil.mo14863IL1iLI() && ((LlLI1) lil).mo581i1lL1l().ililL1L1()))) {
                return !Liil1L1l(lil);
            }
        } else if (!mo14863IL1iLI() && !lil.mo14863IL1iLI()) {
            return !Liil1L1l(lil);
        }
        return false;
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public final boolean m14851IL11L() {
        if (mo507llL1ii() == 1028) {
            return true;
        }
        return false;
    }

    public boolean L1ii1() {
        I1L11L i1l11l;
        Lil lilIL1 = IL1();
        if (!(lilIL1 instanceof AbstractC3741ILl)) {
            return true;
        }
        AbstractC3741ILl abstractC3741ILlMo764lliiI1 = (AbstractC3741ILl) lilIL1;
        do {
            int iMo507llL1ii = abstractC3741ILlMo764lliiI1.mo507llL1ii();
            if (iMo507llL1ii != 260) {
                if (iMo507llL1ii != 516) {
                    if (iMo507llL1ii == 1028) {
                        return true;
                    }
                    if (iMo507llL1ii == 2052 || iMo507llL1ii == 4100 || iMo507llL1ii == 8196) {
                    }
                }
                return false;
            }
            if (abstractC3741ILlMo764lliiI1.mo14859lIIiIlL()) {
                return false;
            }
            if (abstractC3741ILlMo764lliiI1.mo14788llI11I()) {
                return true;
            }
            if (abstractC3741ILlMo764lliiI1.lI1I1() && (i1l11l = ((L11I) abstractC3741ILlMo764lliiI1.mo569I1L11L()).f18440iL11l) != null && i1l11l.m516i11LL()) {
                return true;
            }
            abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
        } while (abstractC3741ILlMo764lliiI1 != null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean L1li1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r12, org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI r13, int r14) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.L1li1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIi丨I, int):boolean");
    }

    public boolean LIiiILi(Lil lil) {
        if (m14849iI1iI(this, lil)) {
            return false;
        }
        Lil lilIL1 = lil.IL1();
        if (!(lilIL1 instanceof AbstractC3741ILl)) {
            return false;
        }
        Lil lilIIilII1 = IL1().iIilII1(lilIL1);
        if (!(lilIIilII1 instanceof AbstractC3741ILl)) {
            return false;
        }
        AbstractC3741ILl abstractC3741ILlMo764lliiI1 = (AbstractC3741ILl) lilIIilII1;
        while (abstractC3741ILlMo764lliiI1.m14851IL11L()) {
            if (lilIL1.mo14859lIIiIlL()) {
                return true;
            }
            if (abstractC3741ILlMo764lliiI1.mo14788llI11I() || (abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1()) == null || (lilIL1 = lilIL1.mo764lliiI1()) == null) {
                break;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public Lil m14852LIl(Lil lil) {
        int iMo507llL1ii = mo507llL1ii();
        int i = 0;
        if (iMo507llL1ii != 4100) {
            if (iMo507llL1ii != 8196) {
                if (iMo507llL1ii == 32772) {
                    AbstractC3741ILl[] abstractC3741ILlArrII = ((C0018) this).iI();
                    AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArrII[0];
                    if (abstractC3741ILl.f18423lilIL == 1 && abstractC3741ILlArrII.length > 1) {
                        abstractC3741ILl = abstractC3741ILlArrII[1];
                    }
                    if (abstractC3741ILl.mo569I1L11L().iIilII1(lil) == null) {
                        int length = abstractC3741ILlArrII.length;
                        while (i < length) {
                            AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArrII[i];
                            if (abstractC3741ILl2.iIilII1(lil) != null) {
                                return abstractC3741ILl2.m14852LIl(lil);
                            }
                            i++;
                        }
                    }
                }
            } else {
                IliLL1i iliLL1i = (IliLL1i) this;
                if (iliLL1i.mo569I1L11L().iIilII1(lil) == null) {
                    AbstractC3741ILl abstractC3741ILl3 = iliLL1i.f383lilli;
                    if (abstractC3741ILl3 != null && abstractC3741ILl3.iIilII1(lil) != null) {
                        return iliLL1i.f383lilli.m14852LIl(lil);
                    }
                    int length2 = iliLL1i.f21570LIii1II.length;
                    while (i < length2) {
                        AbstractC3741ILl abstractC3741ILl4 = iliLL1i.f21570LIii1II[i];
                        if (abstractC3741ILl4.iIilII1(lil) != null) {
                            return abstractC3741ILl4.m14852LIl(lil);
                        }
                        i++;
                    }
                }
            }
        } else {
            LlLI1 llLI1 = (LlLI1) this;
            if (llLI1.mo569I1L11L().iIilII1(lil) == null) {
                AbstractC3741ILl abstractC3741ILl5 = llLI1.f18429LLi1;
                if (abstractC3741ILl5 != null && abstractC3741ILl5.iIilII1(lil) != null) {
                    return llLI1.f18429LLi1.m14852LIl(lil);
                }
                int length3 = llLI1.f32462LIIL.length;
                while (i < length3) {
                    AbstractC3741ILl abstractC3741ILl6 = llLI1.f32462LIIL[i];
                    if (abstractC3741ILl6.iIilII1(lil) != null) {
                        return abstractC3741ILl6.m14852LIl(lil);
                    }
                    i++;
                }
            }
        }
        return this;
    }

    public boolean LL1IL() {
        return !ill1LI1l();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f3  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m14853LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r15) {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14853LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil):boolean");
    }

    public char[] Li() {
        return mo549IIi();
    }

    public boolean Lli(Lil lil, Lil lil2, AbstractC1188ili abstractC1188ili) {
        if (lil.LL(lil2, abstractC1188ili) && !lil.LIiiILi(lil2)) {
            return true;
        }
        return false;
    }

    public Lil i1(Lil lil) {
        if (m14849iI1iI(this, lil)) {
            return null;
        }
        Lil lilMo569I1L11L = lil.mo569I1L11L();
        if (mo569I1L11L().iIilII1(lilMo569I1L11L) != null) {
            return null;
        }
        return lilMo569I1L11L;
    }

    public Lil iIilII1(Lil lil) {
        AbstractC3741ILl[] abstractC3741ILlArr;
        AbstractC3741ILl[] abstractC3741ILlArr2;
        Lil lilIIilII1;
        Lil lilIIilII12;
        if (!m14849iI1iI(this, lil)) {
            if (lil == null) {
                return null;
            }
            int iMo507llL1ii = mo507llL1ii();
            if (iMo507llL1ii != 4) {
                if (iMo507llL1ii != 68) {
                    if (iMo507llL1ii != 260 && iMo507llL1ii != 516 && iMo507llL1ii != 1028 && iMo507llL1ii != 2052) {
                        if (iMo507llL1ii != 4100) {
                            if (iMo507llL1ii != 8196) {
                                if (iMo507llL1ii == 32772) {
                                    for (AbstractC3741ILl abstractC3741ILl : ((C0018) this).iI()) {
                                        Lil lilIIilII13 = abstractC3741ILl.iIilII1(lil);
                                        if (lilIIilII13 != null) {
                                            return lilIIilII13;
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                        if (LI11()) {
                            Lil lil2 = ((iIi1) this).f18430Lilil;
                            if ((lil2 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) && (lilIIilII12 = lil2.iIilII1(lil)) != null) {
                                return lilIIilII12;
                            }
                        }
                    }
                } else {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) this;
                    int iMo14733L11 = lil.mo14733L11();
                    int i = iL1Iii.f32411iIL;
                    if (i != iMo14733L11) {
                        int i2 = lil.f18423lilIL;
                        if (i2 != 1 && i2 != 36 && i2 != 37 && (iMo14733L11 >= i || lil.IL1().f18423lilIL != 1)) {
                            return null;
                        }
                        return lil;
                    }
                    Lil lil3 = iL1Iii.f32412l1;
                    if (!(lil3 instanceof AbstractC3741ILl) || (lilIIilII1 = lil3.iIilII1(lil.IL1())) == null) {
                        return null;
                    }
                    return iL1Iii.Ilil().m14958l(lilIIilII1, iL1Iii.f32411iIL);
                }
            }
            Lil lilM14868l1L = lil.m14868l1L();
            if (!m14849iI1iI(this, lilM14868l1L) && !m14849iI1iI(m14868l1L(), lilM14868l1L)) {
                AbstractC3741ILl abstractC3741ILlMo581i1lL1l = (AbstractC3741ILl) this;
                if (!lilM14868l1L.LII()) {
                    do {
                        abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
                        if (abstractC3741ILlMo581i1lL1l == null) {
                            return null;
                        }
                        if (m14849iI1iI(abstractC3741ILlMo581i1lL1l, lilM14868l1L)) {
                            break;
                        }
                    } while (!m14849iI1iI(abstractC3741ILlMo581i1lL1l.m14868l1L(), lilM14868l1L));
                    return abstractC3741ILlMo581i1lL1l;
                }
                AbstractC3741ILl[] abstractC3741ILlArr3 = null;
                int length = 0;
                do {
                    AbstractC3741ILl[] abstractC3741ILlArrMo589L = abstractC3741ILlMo581i1lL1l.mo589L();
                    if (abstractC3741ILlArrMo589L != null && abstractC3741ILlArrMo589L != I1I.f18366iI1II) {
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
                            int i3 = length;
                            for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILlArrMo589L) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= i3) {
                                        abstractC3741ILlArr2[i3] = abstractC3741ILl2;
                                        i3++;
                                        break;
                                    }
                                    if (m14849iI1iI(abstractC3741ILl2, abstractC3741ILlArr2[i4])) {
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            abstractC3741ILlArr3 = abstractC3741ILlArr2;
                            length = i3;
                        }
                    }
                    abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
                } while (abstractC3741ILlMo581i1lL1l != null);
                for (int i5 = 0; i5 < length; i5++) {
                    AbstractC3741ILl abstractC3741ILl3 = abstractC3741ILlArr3[i5];
                    if (m14849iI1iI(abstractC3741ILl3, lilM14868l1L)) {
                        return abstractC3741ILl3;
                    }
                    if (m14849iI1iI(abstractC3741ILl3.m14868l1L(), lilM14868l1L)) {
                        return abstractC3741ILl3;
                    }
                    AbstractC3741ILl[] abstractC3741ILlArrMo589L2 = abstractC3741ILl3.mo589L();
                    if (abstractC3741ILlArrMo589L2 != null && abstractC3741ILlArrMo589L2 != I1I.f18366iI1II) {
                        int length3 = length + abstractC3741ILlArrMo589L2.length;
                        if (length3 >= abstractC3741ILlArr3.length) {
                            abstractC3741ILlArr = new AbstractC3741ILl[length3 + 5];
                            System.arraycopy(abstractC3741ILlArr3, 0, abstractC3741ILlArr, 0, length);
                        } else {
                            abstractC3741ILlArr = abstractC3741ILlArr3;
                        }
                        int i6 = length;
                        for (AbstractC3741ILl abstractC3741ILl4 : abstractC3741ILlArrMo589L2) {
                            int i7 = 0;
                            while (true) {
                                if (i7 >= i6) {
                                    abstractC3741ILlArr[i6] = abstractC3741ILl4;
                                    i6++;
                                    break;
                                }
                                if (m14849iI1iI(abstractC3741ILl4, abstractC3741ILlArr[i7])) {
                                    break;
                                }
                                i7++;
                            }
                        }
                        abstractC3741ILlArr3 = abstractC3741ILlArr;
                        length = i6;
                    }
                }
                return null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: iI丨1LI */
    public boolean mo635iI1LI(Lil lil) {
        if (m14849iI1iI(this, lil)) {
            return true;
        }
        if (lil == null) {
            return false;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 516 && iMo507llL1ii != 8196) {
            return false;
        }
        return ((IliLL1i) lil).m583ili(this);
    }

    /* JADX INFO: renamed from: iLiLI丨 */
    public boolean mo552iLiLI(Lil lil, AbstractC1188ili abstractC1188ili) {
        return LL(lil, abstractC1188ili);
    }

    /* JADX INFO: renamed from: ili丨11 */
    public char[] mo578ili11() {
        return Li();
    }

    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        if (m14866i11i()) {
            return mo6001();
        }
        return new String(iIi1());
    }

    public boolean lLIL1() {
        if (mo507llL1ii() != 260) {
            return false;
        }
        lIiI liii = (lIiI) this;
        if (liii.f18586LlI1 == null) {
            return false;
        }
        LlLI1[] llLI1ArrMo636iiLL = mo569I1L11L().mo636iiLL();
        int length = llLI1ArrMo636iiLL.length;
        for (int i = 0; i < length; i++) {
            if (lIlIl(llLI1ArrMo636iiLL[i], liii.f18586LlI1[i])) {
                return false;
            }
        }
        AbstractC3741ILl abstractC3741ILlMo764lliiI1 = liii.mo764lliiI1();
        if (abstractC3741ILlMo764lliiI1 != null && abstractC3741ILlMo764lliiI1.mo569I1L11L().mo646l() && !abstractC3741ILlMo764lliiI1.lLIL1()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final boolean m14864ILI() {
        if (mo507llL1ii() == 260 && ((lIiI) this).f18586LlI1 != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨i */
    public boolean mo772i(Lil lil) {
        int length;
        int length2;
        AbstractC3741ILl abstractC3741ILlMo764lliiI1;
        int length3;
        int length4;
        AbstractC3741ILl abstractC3741ILlMo764lliiI12;
        if (m14849iI1iI(this, lil)) {
            return false;
        }
        if (lil == null) {
            return true;
        }
        int iMo507llL1ii = mo507llL1ii();
        if (iMo507llL1ii != 4) {
            if (iMo507llL1ii != 260) {
                if (iMo507llL1ii == 1028) {
                    int iMo507llL1ii2 = lil.mo507llL1ii();
                    if (iMo507llL1ii2 != 4 && iMo507llL1ii2 != 260 && iMo507llL1ii2 != 1028 && iMo507llL1ii2 != 2052) {
                        return true;
                    }
                    return lIlIl(mo569I1L11L(), lil.mo569I1L11L());
                }
            } else {
                lIiI liii = (lIiI) this;
                int iMo507llL1ii3 = lil.mo507llL1ii();
                if (iMo507llL1ii3 != 4) {
                    if (iMo507llL1ii3 != 260) {
                        if (iMo507llL1ii3 != 1028) {
                            if (iMo507llL1ii3 != 2052 || lIlIl(liii.ilii(), lil)) {
                                return true;
                            }
                            if (!liii.mo14788llI11I() && (abstractC3741ILlMo764lliiI12 = mo764lliiI1()) != null) {
                                AbstractC3741ILl abstractC3741ILlMo764lliiI13 = lil.mo764lliiI1();
                                if (abstractC3741ILlMo764lliiI13 == null) {
                                    return true;
                                }
                                if ((abstractC3741ILlMo764lliiI13.f18424ILlLl & FileUtils.ONE_GB) == 0) {
                                    if (lIlIl(abstractC3741ILlMo764lliiI12, abstractC3741ILlMo764lliiI13)) {
                                        return true;
                                    }
                                } else if (!abstractC3741ILlMo764lliiI12.mo635iI1LI(lil.mo764lliiI1())) {
                                    return true;
                                }
                            }
                            Lil[] lilArr = liii.f18586LlI1;
                            if (lilArr == null) {
                                length3 = 0;
                            } else {
                                length3 = lilArr.length;
                            }
                            LlLI1[] llLI1ArrMo636iiLL = lil.mo636iiLL();
                            if (llLI1ArrMo636iiLL == null) {
                                length4 = 0;
                            } else {
                                length4 = llLI1ArrMo636iiLL.length;
                            }
                            if (length4 != length3) {
                                return true;
                            }
                            for (int i = 0; i < length3; i++) {
                                if (liii.f18586LlI1[i].L1li1(llLI1ArrMo636iiLL[i], liii, i)) {
                                    return true;
                                }
                            }
                            return false;
                        }
                        return lIlIl(mo569I1L11L(), lil.mo569I1L11L());
                    }
                    lIiI liii2 = (lIiI) lil;
                    if (lIlIl(liii.ilii(), liii2.ilii())) {
                        return true;
                    }
                    if (!liii.mo14788llI11I() && (abstractC3741ILlMo764lliiI1 = mo764lliiI1()) != null) {
                        AbstractC3741ILl abstractC3741ILlMo764lliiI14 = liii2.mo764lliiI1();
                        if (abstractC3741ILlMo764lliiI14 == null) {
                            return true;
                        }
                        if ((abstractC3741ILlMo764lliiI14.f18424ILlLl & FileUtils.ONE_GB) == 0) {
                            if (abstractC3741ILlMo764lliiI1.mo772i(abstractC3741ILlMo764lliiI14)) {
                                return true;
                            }
                        } else if (!abstractC3741ILlMo764lliiI1.mo635iI1LI(liii2.mo764lliiI1())) {
                            return true;
                        }
                    }
                    Lil[] lilArr2 = liii.f18586LlI1;
                    if (lilArr2 == null) {
                        length = 0;
                    } else {
                        length = lilArr2.length;
                    }
                    Lil[] lilArr3 = liii2.f18586LlI1;
                    if (lilArr3 == null) {
                        length2 = 0;
                    } else {
                        length2 = lilArr3.length;
                    }
                    if (length2 != length) {
                        return true;
                    }
                    for (int i2 = 0; i2 < length; i2++) {
                        if (liii.f18586LlI1[i2].L1li1(lilArr3[i2], liii, i2)) {
                            return true;
                        }
                    }
                    return false;
                }
                return lIlIl(mo569I1L11L(), lil);
            }
        } else {
            int iMo507llL1ii4 = lil.mo507llL1ii();
            if (iMo507llL1ii4 == 260 || iMo507llL1ii4 == 1028) {
                return lIlIl(this, lil.mo569I1L11L());
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final boolean m14867ili() {
        if (m14854Li1IL1()) {
            return true;
        }
        switch (this.f18423lilIL) {
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public Lil m14868l1L() {
        int iMo507llL1ii = mo507llL1ii();
        if (iMo507llL1ii != 68 && iMo507llL1ii != 260 && iMo507llL1ii != 1028) {
            return mo577iL11ll();
        }
        return mo569I1L11L().mo577iL11ll();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public String mo6001() {
        int length;
        AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
        StringBuffer stringBuffer = new StringBuffer(16);
        if (abstractC3741ILlMo764lliiI1 != null) {
            stringBuffer.append(abstractC3741ILlMo764lliiI1.mo6001());
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
        }
        Il1iLLi.ILil[] iLilArrM14856iILilI = m14856iILilI();
        if (iLilArrM14856iILilI == null) {
            length = 0;
        } else {
            length = iLilArrM14856iILilI.length;
        }
        for (int i = 0; i < length; i++) {
            stringBuffer.append(iLilArrM14856iILilI[i]);
            stringBuffer.append(' ');
        }
        stringBuffer.append(mo550LIIlL());
        return stringBuffer.toString();
    }

    public Lil(Lil lil) {
        this.f18423lilIL = Integer.MAX_VALUE;
        this.f18424ILlLl = 0L;
        this.f18425II = I1I.f18364Ill;
        this.f18423lilIL = lil.f18423lilIL;
        this.f18424ILlLl = lil.f18424ILlLl & (-108086391056891905L);
    }
}
