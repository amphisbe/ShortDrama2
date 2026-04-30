package Il1iLLi;

import L1IIlli.InterfaceC1230il;
import androidx.media3.common.C;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import p185lil.IL11L;
import p18811.iILLL1;

/* JADX INFO: renamed from: Il1iLLi.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LlLLL extends AbstractC1185IiIi {

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public int f21619Il1;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public AbstractC3741ILl f21620lili;

    public LlLLL() {
        super(null, null, 0, null);
        this.f21619Il1 = 0;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public C3733ILl m708I1L11L() {
        C3733ILl c3733ILl;
        try {
            C3733ILl[] c3733ILlArr = ((LL) this.f21620lili).f419lilli.f18404lLi1LL.f31971LIL;
            if (c3733ILlArr != null) {
                int length = c3733ILlArr.length;
                do {
                    length--;
                    if (length >= 0) {
                        c3733ILl = c3733ILlArr[length];
                    }
                } while (this != c3733ILl.f18158I1IlL);
                return c3733ILl;
            }
        } catch (ClassCastException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public LlLLL mo715iI1iI() {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo507llL1ii() {
        return 1;
    }

    @Override // Il1iLLi.AbstractC1185IiIi
    public iILLL1 I11L() {
        IL il2;
        iILLL1 iilll1 = this.f21671LLl;
        if (iilll1 == null) {
            if (m831LlLLL()) {
                LlLLL llLLLMo715iI1iI = mo715iI1iI();
                AbstractC3741ILl abstractC3741ILl = llLLLMo715iI1iI.f21620lili;
                if (!(abstractC3741ILl instanceof LL) || (il2 = ((LL) abstractC3741ILl).f419lilli) == null) {
                    iilll1 = iILLL1.f32995IL1Iii;
                } else {
                    IL11L il11l = il2.f18404lLi1LL;
                    C3733ILl c3733ILlM14057iI1L1Ll = il11l.m14057iI1L1Ll(llLLLMo715iI1iI);
                    ILLIi iLLIi = llLLLMo715iI1iI.m711L11() ? il11l.f31974Ll11LL11 : il11l.f17840Lii;
                    boolean z = iLLIi.f21683Lil;
                    try {
                        iLLIi.f21683Lil = false;
                        c3733ILlM14057iI1L1Ll.mo14126IillIi(iLLIi);
                        iLLIi.f21683Lil = z;
                        iilll1 = llLLLMo715iI1iI.f21671LLl;
                        if (iilll1 == null) {
                            iilll1 = iILLL1.f32995IL1Iii;
                        }
                    } catch (Throwable th) {
                        iLLIi.f21683Lil = z;
                        throw th;
                    }
                }
            } else {
                iilll1 = iILLL1.f32995IL1Iii;
            }
            this.f21671LLl = iilll1;
        }
        return iilll1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public void I11li1(ILil[] iLilArr, boolean z) {
        this.f21620lili.II1(this, iLilArr, z);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final boolean m709IIiI() {
        return (this.f472lilIL & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 || this.f21619Il1 > 0;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final boolean m710IIi() {
        if ((this.f472lilIL & 2) != 0) {
            return true;
        }
        AbstractC3741ILl abstractC3741ILl = this.f21620lili;
        return abstractC3741ILl != null && abstractC3741ILl.m14780iLiiI();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        AbstractC3741ILl abstractC3741ILl = this.f21620lili;
        char[] cArrMo482IiL = abstractC3741ILl == null ? p046LIIi.ILil.f22451IL1Iii : abstractC3741ILl.mo482IiL(false);
        int length = cArrMo482IiL.length;
        int length2 = this.f474II.length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f473ILlLl;
        char[] cArrMo482IiL2 = lil == null ? new char[]{'V'} : lil.mo482IiL(false);
        int length3 = cArrMo482IiL2.length;
        char[] cArr = new char[length + 1 + length2 + 1 + length3];
        System.arraycopy(cArrMo482IiL, 0, cArr, 0, length);
        int i = length + 1;
        cArr[length] = FilenameUtils.EXTENSION_SEPARATOR;
        System.arraycopy(this.f474II, 0, cArr, i, length2);
        int i2 = i + length2;
        cArr[i2] = ')';
        System.arraycopy(cArrMo482IiL2, 0, cArr, i2 + 1, length3);
        return cArr;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final boolean m711L11() {
        return (this.f472lilIL & 8) != 0;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final boolean m712LIll() {
        return (this.f472lilIL & 2) != 0;
    }

    public final boolean LLL() {
        return (this.f472lilIL & 3145728) != 0;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean m713LlIl() {
        return (this.f472lilIL & 4096) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public final boolean LlLI1() {
        return (this.f472lilIL & 64) != 0;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final int m714L1l() {
        return this.f472lilIL & 65535;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final boolean m716ill() {
        return (this.f472lilIL & 4) != 0;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public char[] m717l1IIi1() {
        if ((this.f472lilIL & 1073741824) == 0) {
            return null;
        }
        return this.f473ILlLl.mo578ili11();
    }

    public void llI(C3733ILl c3733ILl, AbstractC1188ili abstractC1188ili) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f473ILlLl;
        if (lil == null || lil.ill1LI1l()) {
            return;
        }
        C3742il c3742ilLlliI = abstractC1188ili.llliI();
        if (!c3742ilLlliI.m14956ili()) {
            long j = this.f475i1iIiI;
            if ((108086391056891904L & j) == 0) {
                this.f475i1iIiI = j | 72057594037927936L;
                return;
            } else {
                if ((j & 72057594037927936L) != 0) {
                    abstractC1188ili.mo559IlL1ll1().m16020iLII1ii(c3733ILl);
                    return;
                }
                return;
            }
        }
        if (this.f473ILlLl.I11L()) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f473ILlLl;
            long j2 = lil2.f18424ILlLl;
            if ((108086391056891904L & j2) == 0) {
                this.f473ILlLl = c3742ilLlliI.m14957lL(lil2, new ILil[]{c3742ilLlliI.m14911I()});
            } else if ((j2 & 72057594037927936L) != 0) {
                abstractC1188ili.mo559IlL1ll1().m16020iLII1ii(c3733ILl);
            }
        }
    }

    @Override // Il1iLLi.AbstractC1185IiIi
    public iILLL1 llliI(AbstractC1188ili abstractC1188ili) {
        iILLL1 iilll1 = this.f21671LLl;
        if (iilll1 != null) {
            return iilll1;
        }
        p234LI.LlLI1 llLI1Mo559IlL1ll1 = abstractC1188ili.mo559IlL1ll1();
        InterfaceC1230il interfaceC1230ilM15852IiL = llLI1Mo559IlL1ll1.m15852IiL();
        try {
            return I11L();
        } finally {
            llLI1Mo559IlL1ll1.m15854iILLL1(interfaceC1230ilM15852IiL);
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final boolean m718lliiI1() {
        return (this.f472lilIL & C.BUFFER_FLAG_FIRST_SAMPLE) == 0 && this.f21619Il1 > 0;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final boolean m719iILLl() {
        return (this.f472lilIL & 1048576) != 0;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean m722() {
        return (this.f472lilIL & 1) != 0;
    }

    public LlLLL(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, AbstractC3741ILl abstractC3741ILl, iILLL1 iilll1) {
        super(cArr, lil, i, iilll1);
        this.f21619Il1 = 0;
        this.f21620lili = abstractC3741ILl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public long mo490L11I() {
        ILLIi iLLIi;
        LlLLL llLLLMo715iI1iI = mo715iI1iI();
        if ((llLLLMo715iI1iI.f475i1iIiI & 8589934592L) == 0) {
            AbstractC3741ILl abstractC3741ILl = llLLLMo715iI1iI.f21620lili;
            if (abstractC3741ILl instanceof LL) {
                IL il2 = ((LL) abstractC3741ILl).f419lilli;
                if (il2 == null) {
                    this.f475i1iIiI |= 25769803776L;
                    return 0L;
                }
                IL11L il11l = il2.f18404lLi1LL;
                C3733ILl c3733ILlM14057iI1L1Ll = il11l.m14057iI1L1Ll(llLLLMo715iI1iI);
                if (c3733ILlM14057iI1L1Ll != null) {
                    if (m711L11()) {
                        iLLIi = il11l.f31974Ll11LL11;
                    } else {
                        iLLIi = il11l.f17840Lii;
                    }
                    LlLLL llLLL = iLLIi.f371l;
                    int i = iLLIi.f3741;
                    try {
                        iLLIi.f371l = llLLLMo715iI1iI;
                        iLLIi.f3741 = llLLLMo715iI1iI.f21672Ll;
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.iIilII1(iLLIi, c3733ILlM14057iI1L1Ll.f31994LIL, llLLLMo715iI1iI);
                    } finally {
                        iLLIi.f371l = llLLL;
                        iLLIi.f3741 = i;
                    }
                }
            }
        }
        return llLLLMo715iI1iI.f475i1iIiI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨il */
    public ILil[] mo518il() {
        LlLLL llLLLMo715iI1iI = mo715iI1iI();
        AbstractC3741ILl abstractC3741ILl = llLLLMo715iI1iI.f21620lili;
        if (abstractC3741ILl == null) {
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
        }
        return abstractC3741ILl.Ii11i(llLLLMo715iI1iI);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final boolean m720(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, InterfaceC1178LlIl interfaceC1178LlIl, AbstractC1188ili abstractC1188ili) {
        AbstractC3741ILl abstractC3741ILl;
        AbstractC3741ILl abstractC3741ILl2;
        if (m722()) {
            return true;
        }
        AbstractC3741ILl abstractC3741ILlM922lL = abstractC1188ili.m922lL();
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlM922lL, this.f21620lili) && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlM922lL, lil)) {
            return true;
        }
        if (abstractC3741ILlM922lL == null) {
            if (!m712LIll() && abstractC1188ili.m880LlIl() == this.f21620lili.f18399lll) {
                return true;
            }
            return false;
        }
        if (m716ill()) {
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlM922lL, this.f21620lili) || abstractC3741ILlM922lL.f18399lll == this.f21620lili.f18399lll) {
                return true;
            }
            AbstractC3741ILl abstractC3741ILl3 = (AbstractC3741ILl) lil.mo569I1L11L();
            AbstractC3741ILl abstractC3741ILl4 = (AbstractC3741ILl) this.f21620lili.mo569I1L11L();
            int i = 0;
            do {
                if (abstractC3741ILlM922lL.iIilII1(abstractC3741ILl4) != null) {
                    if (interfaceC1178LlIl.iIlLiL()) {
                        return true;
                    }
                    if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) {
                        return false;
                    }
                    if (m711L11()) {
                        if (i > 0) {
                            interfaceC1178LlIl.mo701lL(i);
                        }
                        return true;
                    }
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlM922lL, abstractC3741ILl3) || abstractC3741ILl3.iIilII1(abstractC3741ILlM922lL) != null) {
                        if (i > 0) {
                            interfaceC1178LlIl.mo701lL(i);
                        }
                        return true;
                    }
                }
                i++;
                abstractC3741ILlM922lL = abstractC3741ILlM922lL.mo764lliiI1();
            } while (abstractC3741ILlM922lL != null);
            return false;
        }
        if (m712LIll()) {
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lil, this.f21620lili) && (abstractC1188ili.m872IiL().f19115iILLL1 > 3276800 || !lil.mo14863IL1iLI() || !((org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil).m14879li1(this.f21620lili.mo569I1L11L()))) {
                return false;
            }
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILlM922lL, this.f21620lili)) {
                AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILlM922lL.mo764lliiI1();
                while (true) {
                    abstractC3741ILl = abstractC3741ILlM922lL;
                    abstractC3741ILlM922lL = abstractC3741ILlMo764lliiI1;
                    if (abstractC3741ILlM922lL == null) {
                        break;
                    }
                    abstractC3741ILlMo764lliiI1 = abstractC3741ILlM922lL.mo764lliiI1();
                }
                AbstractC3741ILl abstractC3741ILl5 = (AbstractC3741ILl) this.f21620lili.mo569I1L11L();
                AbstractC3741ILl abstractC3741ILlMo764lliiI12 = abstractC3741ILl5.mo764lliiI1();
                while (true) {
                    AbstractC3741ILl abstractC3741ILl6 = abstractC3741ILlMo764lliiI12;
                    abstractC3741ILl2 = abstractC3741ILl5;
                    abstractC3741ILl5 = abstractC3741ILl6;
                    if (abstractC3741ILl5 == null) {
                        break;
                    }
                    abstractC3741ILlMo764lliiI12 = abstractC3741ILl5.mo764lliiI1();
                }
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(abstractC3741ILl, abstractC3741ILl2)) {
                    return false;
                }
            }
            return true;
        }
        AbstractC3741ILl abstractC3741ILl7 = this.f21620lili;
        LiL1 liL1 = abstractC3741ILl7.f18399lll;
        if (abstractC3741ILlM922lL.f18399lll != liL1 || (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii)) {
            return false;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14868l1L = abstractC3741ILl7.m14868l1L();
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = (AbstractC3741ILl) lil;
        do {
            if (abstractC3741ILlMo581i1lL1l.LI11()) {
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilM14868l1L, abstractC3741ILlMo581i1lL1l.mo569I1L11L().m14868l1L())) {
                    return true;
                }
            } else if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilM14868l1L, abstractC3741ILlMo581i1lL1l.m14868l1L())) {
                return true;
            }
            LiL1 liL12 = abstractC3741ILlMo581i1lL1l.f18399lll;
            if (liL12 != null && liL12 != liL1) {
                return false;
            }
            abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
        } while (abstractC3741ILlMo581i1lL1l != null);
        return false;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m721LLlI1(LiL1 liL1) {
        if (m722()) {
            return true;
        }
        if (!m712LIll() && liL1 == this.f21620lili.mo548I()) {
            return true;
        }
        return false;
    }

    public LlLLL(C3733ILl c3733ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, AbstractC3741ILl abstractC3741ILl) {
        this(c3733ILl.f17851i1i, lil, i, abstractC3741ILl, null);
        c3733ILl.f18158I1IlL = this;
    }
}
