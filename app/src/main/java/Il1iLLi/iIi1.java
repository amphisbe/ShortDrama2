package Il1iLLi;

import kotlin.text.Typography;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p18811.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iIi1 extends org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 {

    /* JADX INFO: renamed from: I1IL丨II1, reason: contains not printable characters */
    public IliLL1i f434I1ILII1;

    /* JADX INFO: renamed from: I1丨IL, reason: contains not printable characters */
    public int f435I1IL;

    /* JADX INFO: renamed from: LLl丨lil, reason: contains not printable characters */
    public int f436LLllil;

    /* JADX INFO: renamed from: ilI丨1ILI, reason: contains not printable characters */
    public AbstractC3741ILl f437ilI1ILI;

    /* JADX INFO: renamed from: i丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f438i;

    /* JADX INFO: renamed from: lii1, reason: collision with root package name */
    public int f21621lii1;

    /* JADX INFO: renamed from: 丨LL1L11丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f439LL1L11;

    /* JADX INFO: renamed from: 丨i丨i1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii f440ii1;

    public iIi1(IliLL1i iliLL1i, AbstractC3741ILl abstractC3741ILl, int i, int i2, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, int i3) {
        super(TypeConstants.f18554iILLl, iliLL1i.f379LL1L11);
        this.f434I1ILII1 = iliLL1i;
        this.f18398iLLILi = 1073741825;
        this.f18399lll = iliLL1i.f18399lll;
        this.f437ilI1ILI = abstractC3741ILl;
        this.f436LLllil = i;
        this.f21621lii1 = i2;
        this.f435I1IL = i3;
        this.f18424ILlLl |= LockFreeTaskQueueCore.CLOSED_MASK;
        this.f440ii1 = iL1Iii;
        if (!iliLL1i.m14866i11i()) {
            Ili(this.f18432lilli);
            if (iliLL1i.I1()) {
                this.f18424ILlLl = (iliLL1i.f18424ILlLl & 108086391056891904L) | 1048576 | this.f18424ILlLl;
                return;
            }
            return;
        }
        iIi1 iii1 = (iIi1) mo598(null);
        iii1.f434I1ILII1 = (IliLL1i) this.f434I1ILII1.mo577iL11ll();
        this.f18432lilli.ILI1Ll(iii1);
        this.f18423lilIL = iii1.f18423lilIL;
        this.f18432lilli.f18601iI1II.ILil(this, iii1, this);
        super.mo587IiIi(iliLL1i.m14856iILilI(), iliLL1i.f379LL1L11.f18600i1i.f19117iiIIi11);
        if (iliLL1i.I1()) {
            this.f18424ILlLl |= 1048576;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean LI11() {
        return true;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil ilIlIiI() {
        if (this.f434I1ILII1 == null) {
            return super.m14871LLIl11l();
        }
        AbstractC3741ILl[] abstractC3741ILlArrMo589L = mo589L();
        if (this.f434I1ILII1.f378LLil1iI == 1) {
            if (abstractC3741ILlArrMo589L.length <= 0) {
                return this.f18429LLi1;
            }
            AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[abstractC3741ILlArrMo589L.length + 1];
            System.arraycopy(abstractC3741ILlArrMo589L, 0, abstractC3741ILlArr, 1, abstractC3741ILlArrMo589L.length);
            abstractC3741ILlArr[0] = mo581i1lL1l();
            AbstractC3741ILl[] abstractC3741ILlArrM8621 = AbstractC1188ili.m8621(abstractC3741ILlArr);
            return abstractC3741ILlArrM8621 == null ? new IillIi(null, null, 10) : abstractC3741ILlArrM8621.length == 1 ? abstractC3741ILlArrM8621[0] : this.f18432lilli.m14960LLlI1(abstractC3741ILlArrM8621);
        }
        boolean zM14849iI1iI = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(mo581i1lL1l(), this.f18432lilli.l1Lll(TypeConstants.f18510iLI, null));
        if (abstractC3741ILlArrMo589L.length == 0) {
            return mo581i1lL1l();
        }
        if (abstractC3741ILlArrMo589L.length == 1) {
            return zM14849iI1iI ? abstractC3741ILlArrMo589L[0] : this.f18432lilli.m14960LLlI1(new AbstractC3741ILl[]{mo581i1lL1l(), abstractC3741ILlArrMo589L[0]});
        }
        if (zM14849iI1iI) {
            return this.f18432lilli.m14960LLlI1(abstractC3741ILlArrMo589L);
        }
        AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[abstractC3741ILlArrMo589L.length + 1];
        System.arraycopy(abstractC3741ILlArrMo589L, 0, abstractC3741ILlArr2, 1, abstractC3741ILlArrMo589L.length);
        abstractC3741ILlArr2[0] = mo581i1lL1l();
        return this.f18432lilli.m14960LLlI1(abstractC3741ILlArr2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ili丨11 */
    public char[] mo578ili11() {
        if (this.f32463LIii1II) {
            return p046LIIi.ILil.m1943ILl(new char[]{'L'}, p046LIIi.ILil.Lil(TypeConstants.f18510iLI, FilenameUtils.EXTENSION_SEPARATOR), new char[]{';'});
        }
        this.f32463LIii1II = true;
        try {
            return mo569I1L11L().mo578ili11();
        } finally {
            this.f32463LIii1II = false;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] ILIIiI() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrM953Ll1 = this.f18432lilli.f18601iI1II.m953Ll1(this);
        if (lilArrM953Ll1.length > 0) {
            int i = 0;
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : lilArrM953Ll1) {
                if (lil != null && lil.f18423lilIL == this.f18423lilIL) {
                    lilArrM953Ll1[i] = lil;
                    i++;
                }
            }
            if (i < lilArrM953Ll1.length) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[i];
                System.arraycopy(lilArrM953Ll1, 0, lilArr, 0, i);
                return lilArr;
            }
        }
        return lilArrM953Ll1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Il丨iLL1i */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo571IliLL1i(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f438i;
        if (lil2 != null) {
            return lil2;
        }
        try {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo571IliLL1i = this.f434I1ILII1.mo571IliLL1i(lIll, lil);
            if (lilMo571IliLL1i == this.f434I1ILII1) {
                this.f438i = null;
                return this;
            }
            iIi1 iii1 = (iIi1) mo598(mo764lliiI1());
            iii1.f434I1ILII1 = (IliLL1i) lilMo571IliLL1i;
            this.f438i = iii1;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = this.f439LL1L11;
            if (lil3 != null) {
                iii1.f439LL1L11 = lil3.mo571IliLL1i(lIll, lil);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = this.f18430Lilil;
            if (lil4 != null) {
                iii1.f18430Lilil = lil4.mo571IliLL1i(lIll, lil);
            }
            AbstractC3741ILl abstractC3741ILl = this.f18429LLi1;
            if (abstractC3741ILl != null) {
                iii1.f18429LLi1 = (AbstractC3741ILl) abstractC3741ILl.mo571IliLL1i(lIll, lil);
            }
            AbstractC3741ILl[] abstractC3741ILlArr = this.f32462LIIL;
            if (abstractC3741ILlArr != null) {
                int length = abstractC3741ILlArr.length;
                iii1.f32462LIIL = new AbstractC3741ILl[length];
                for (int i = 0; i < length; i++) {
                    iii1.f32462LIIL[i] = (AbstractC3741ILl) this.f32462LIIL[i].mo571IliLL1i(lIll, lil);
                }
            }
            return iii1;
        } finally {
            this.f438i = null;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        if (z) {
            stringBuffer.append(this.f437ilI1ILI.mo482IiL(false));
            stringBuffer.append(Typography.amp);
        }
        stringBuffer.append(TypeConstants.f18506ill);
        stringBuffer.append(this.f434I1ILII1.mo482IiL(false));
        stringBuffer.append(this.f21621lii1);
        stringBuffer.append(';');
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Lil丨I丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo573LilI(AbstractC1188ili abstractC1188ili) {
        return this.f434I1ILII1.mo573LilI(abstractC1188ili);
    }

    public void i1IlIiLI(AbstractC1188ili abstractC1188ili, lIiI liii) {
        boolean z = abstractC1188ili.m872IiL().f19115iILLL1 >= 3407872;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1LIii = this.f434I1ILII1.LIii();
        long j = 536870912;
        if (llLI1LIii == null) {
            IliLL1i iliLL1i = this.f434I1ILII1;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iliLL1i.f381Lilil;
            int i = iliLL1i.f378LLil1iI;
            if (i == 0) {
                LliLiLl(abstractC1188ili.lL());
                m14877iL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II);
                this.f18424ILlLl &= -536870913;
                return;
            }
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                LliLiLl(abstractC1188ili.lL());
                m14877iL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II);
                this.f439LL1L11 = this.f434I1ILII1.f381Lilil;
                if ((lil.f18424ILlLl & 536870912) == 0) {
                    this.f18424ILlLl &= -536870913;
                    return;
                }
                return;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo773LLlI1 = z ? lil : lil.mo773LLlI1(abstractC1188ili, this.f436LLllil, this.f21621lii1);
            if (lil.LII()) {
                LliLiLl(abstractC1188ili.lL());
                m14877iL(new AbstractC3741ILl[]{(AbstractC3741ILl) lilMo773LLlI1});
            } else {
                if (lilMo773LLlI1.I1IILIIL() || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilMo773LLlI1, this)) {
                    LliLiLl(abstractC1188ili.lL());
                } else {
                    LliLiLl((AbstractC3741ILl) lilMo773LLlI1);
                }
                m14877iL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II);
            }
            LiiLIiIL(lilMo773LLlI1);
            if ((lilMo773LLlI1.f18424ILlLl & 536870912) == 0) {
                this.f18424ILlLl &= -536870913;
                return;
            }
            return;
        }
        AbstractC3741ILl abstractC3741ILl = llLI1LIii.f18429LLi1;
        AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) AbstractC1188ili.m858i1lL1l(liii, abstractC3741ILl);
        if (!org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl2, this)) {
            abstractC3741ILl = abstractC3741ILl2;
        }
        AbstractC3741ILl[] abstractC3741ILlArrMo589L = llLI1LIii.mo589L();
        AbstractC3741ILl[] abstractC3741ILlArrM864Lii = AbstractC1188ili.m864Lii(liii, abstractC3741ILlArrMo589L);
        if (abstractC3741ILlArrM864Lii != abstractC3741ILlArrMo589L) {
            int length = abstractC3741ILlArrM864Lii.length;
            int i2 = 0;
            while (i2 < length) {
                long j2 = j;
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlArrM864Lii[i2], this)) {
                    abstractC3741ILlArrM864Lii[i2] = abstractC3741ILlArrMo589L[i2];
                }
                i2++;
                j = j2;
            }
        }
        long j3 = j;
        IliLL1i iliLL1i2 = this.f434I1ILII1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = iliLL1i2.f381Lilil;
        int i3 = iliLL1i2.f378LLil1iI;
        if (i3 == 0) {
            LliLiLl(abstractC3741ILl);
            m14877iL(abstractC3741ILlArrM864Lii);
            this.f18424ILlLl &= -536870913;
        } else if (i3 == 1) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo773LLlI12 = z ? lil2 : lil2.mo773LLlI1(abstractC1188ili, this.f436LLllil, this.f21621lii1);
            if (lil2.LII()) {
                LliLiLl(abstractC3741ILl);
                if (abstractC3741ILlArrM864Lii == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                    m14877iL(new AbstractC3741ILl[]{(AbstractC3741ILl) lilMo773LLlI12});
                } else {
                    int length2 = abstractC3741ILlArrM864Lii.length;
                    AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[length2 + 1];
                    System.arraycopy(abstractC3741ILlArrM864Lii, 0, abstractC3741ILlArr, 1, length2);
                    abstractC3741ILlArr[0] = (AbstractC3741ILl) lilMo773LLlI12;
                    m14877iL(AbstractC1188ili.m8621(abstractC3741ILlArr));
                }
            } else {
                if (lilMo773LLlI12.I1IILIIL() || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilMo773LLlI12, this)) {
                    LliLiLl(abstractC3741ILl);
                } else {
                    LliLiLl((AbstractC3741ILl) lilMo773LLlI12);
                    if (this.f18429LLi1.mo595lilI(abstractC3741ILl)) {
                        LliLiLl(abstractC3741ILl);
                    }
                }
                m14877iL(abstractC3741ILlArrM864Lii);
            }
            LiiLIiIL(lilMo773LLlI12);
            if ((lilMo773LLlI12.f18424ILlLl & j3) == 0) {
                this.f18424ILlLl &= -536870913;
            }
        } else if (i3 == 2) {
            LliLiLl(abstractC3741ILl);
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(llLI1LIii.f18430Lilil, abstractC3741ILl) || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil2, abstractC3741ILl)) {
                LiiLIiIL(abstractC3741ILl);
            }
            m14877iL(abstractC3741ILlArrM864Lii);
            this.f439LL1L11 = lil2;
            if ((lil2.f18424ILlLl & j3) == 0) {
                this.f18424ILlLl &= -536870913;
            }
        }
        if (abstractC1188ili.llliI().m14956ili()) {
            m14883li(abstractC1188ili, null);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        if (this.f434I1ILII1 == null) {
            return super.iIi1();
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append(TypeConstants.f18554iILLl);
        stringBuffer.append(this.f435I1IL);
        stringBuffer.append(TypeConstants.f18459IIi);
        stringBuffer.append(this.f434I1ILII1.iIi1());
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨iiL丨 */
    public boolean mo579iliiL(boolean z) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f439LL1L11;
        if (lil != null && !lil.mo579iliiL(z)) {
            return false;
        }
        IliLL1i iliLL1i = this.f434I1ILII1;
        if (iliLL1i == null || iliLL1i.mo579iliiL(z)) {
            return super.mo579iliiL(z);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        if (this.f434I1ILII1 == null) {
            return super.mo580ill();
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        ILil[] iLilArrM14856iILilI = m14856iILilI();
        int length = iLilArrM14856iILilI == null ? 0 : iLilArrM14856iILilI.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(iLilArrM14856iILilI[i]);
            stringBuffer.append(' ');
        }
        stringBuffer.append(TypeConstants.f18554iILLl);
        stringBuffer.append(this.f435I1IL);
        stringBuffer.append(TypeConstants.f18459IIi);
        stringBuffer.append(this.f434I1ILII1.mo580ill());
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1
    public String toString() {
        if (this.f434I1ILII1 == null) {
            return super.toString();
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        ILil[] iLilArrM14856iILilI = m14856iILilI();
        int length = iLilArrM14856iILilI == null ? 0 : iLilArrM14856iILilI.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(iLilArrM14856iILilI[i]);
            stringBuffer.append(' ');
        }
        stringBuffer.append(TypeConstants.f18554iILLl);
        stringBuffer.append(this.f435I1IL);
        stringBuffer.append(TypeConstants.f18459IIi);
        stringBuffer.append(this.f434I1ILII1);
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public char[] mo591iIIi1(IL il2, boolean z) {
        StringBuffer stringBuffer = new StringBuffer(10);
        mo14771IlLLl(stringBuffer, il2);
        stringBuffer.append(mo550LIIlL());
        if (!this.f32463LIii1II) {
            this.f32463LIii1II = true;
            try {
                if (this.f434I1ILII1 != null) {
                    stringBuffer.append("of ");
                    stringBuffer.append(this.f434I1ILII1.IlILI().mo591iIIi1(il2, z));
                } else if (this.f439LL1L11 != null) {
                    stringBuffer.append(" super ");
                    stringBuffer.append(this.f439LL1L11.mo591iIIi1(il2, z));
                } else if (this.f18430Lilil != null) {
                    stringBuffer.append(" extends ");
                    stringBuffer.append(this.f18430Lilil.mo591iIIi1(il2, z));
                    if (m14874iiIiiL() != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li) {
                        stringBuffer.append(" & ...");
                    }
                }
                this.f32463LIii1II = false;
            } catch (Throwable th) {
                this.f32463LIii1II = false;
                throw th;
            }
        }
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨lL */
    public char[] mo520lL() {
        if (this.f434I1ILII1 == null) {
            return super.mo520lL();
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append(TypeConstants.f18554iILLl);
        stringBuffer.append(this.f435I1IL);
        stringBuffer.append(TypeConstants.f18459IIi);
        stringBuffer.append(this.f434I1ILII1.mo520lL());
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return new iIi1(this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IlILI() {
        IliLL1i iliLL1i;
        if (!I1()) {
            return this;
        }
        IliLL1i iliLL1i2 = this.f434I1ILII1;
        if (iliLL1i2 != null && iliLL1i2.I1() && (iliLL1i = (IliLL1i) this.f434I1ILII1.IlILI()) != this.f434I1ILII1) {
            iIi1 iii1 = (iIi1) this.f18432lilli.ILI1Ll(this).mo598(null);
            if (iliLL1i.m14866i11i()) {
                iii1.f18424ILlLl |= 2097152;
            }
            iii1.f434I1ILII1 = iliLL1i;
            iii1.f18429LLi1 = this.f18429LLi1;
            iii1.f32462LIIL = this.f32462LIIL;
            return this.f18432lilli.m14957lL(iii1, this.f18432lilli.m14908I1L11L(this.f18425II));
        }
        return super.IlILI();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIIiI */
    public AbstractC3741ILl mo725LlIl(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        AbstractC3741ILl abstractC3741ILl = null;
        if (!m14875il()) {
            return null;
        }
        int i = 0;
        while (true) {
            if (i >= lilArr.length) {
                break;
            }
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this, lilArr[i])) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f439LL1L11;
                if (lil != null) {
                    abstractC3741ILl = (AbstractC3741ILl) lil.mo725LlIl(abstractC1188ili, lilArr);
                }
            } else {
                i++;
            }
        }
        LIii();
        return abstractC3741ILl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iI丨1LI */
    public boolean mo635iI1LI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this, lil)) {
            return true;
        }
        if (lil == null) {
            return false;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f18430Lilil;
        if (lil2 != null && lil2.I1IILIIL() && this.f18430Lilil.Liil1L1l(lil)) {
            return true;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 516 && iMo507llL1ii != 8196) {
            return false;
        }
        return ((IliLL1i) lil).m583ili(this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IiIi */
    public void mo587IiIi(ILil[] iLilArr, boolean z) {
        IliLL1i iliLL1i;
        super.mo587IiIi(iLilArr, z);
        if (iLilArr != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill && (iliLL1i = this.f434I1ILII1) != null) {
            this.f434I1ILII1 = (IliLL1i) iliLL1i.f379LL1L11.m14957lL(iliLL1i, iLilArr);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨lI, reason: contains not printable characters */
    public AbstractC3741ILl IliI(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        if (m14875il()) {
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : lilArr) {
                try {
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this, lil)) {
                        return ((AbstractC3741ILl) ilIlIiI()).IliI(abstractC1188ili, lilArr);
                    }
                } finally {
                    LIii();
                }
            }
            return this;
        }
        return abstractC1188ili.lL();
    }

    public iIi1(AbstractC3741ILl abstractC3741ILl, char[] cArr, int i, int i2, int i3, C3742il c3742il) {
        super(cArr, null, 0, c3742il);
        this.f18398iLLILi = 1073741825;
        this.f437ilI1ILI = abstractC3741ILl;
        this.f436LLllil = i;
        this.f21621lii1 = i2;
        this.f435I1IL = i3;
    }

    public iIi1(iIi1 iii1) {
        super(iii1);
        this.f434I1ILII1 = iii1.f434I1ILII1;
        this.f437ilI1ILI = iii1.f437ilI1ILI;
        this.f436LLllil = iii1.f436LLllil;
        this.f21621lii1 = iii1.f21621lii1;
        this.f435I1IL = iii1.f435I1IL;
        this.f439LL1L11 = iii1.f439LL1L11;
        this.f18424ILlLl |= iii1.f18424ILlLl & LockFreeTaskQueueCore.CLOSED_MASK;
        this.f440ii1 = iii1.f440ii1;
    }
}
