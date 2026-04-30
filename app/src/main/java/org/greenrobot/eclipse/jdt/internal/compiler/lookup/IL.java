package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1189lL;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import Il1iLLi.LIiiILi;
import Il1iLLi.LL;
import Il1iLLi.LiL1;
import Il1iLLi.LlLLL;
import Il1iLLi.iI1iI;
import Il1iLLi.iil1;
import LlIII.IiL;
import androidx.media3.common.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.text.Typography;
import org.apache.commons.io.FileUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import p185lil.IL11L;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL extends AbstractC1188ili {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ArrayList f18402IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public TypeReference f18403iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL11L f18404lLi1LL;

    public IL(AbstractC1188ili abstractC1188ili, IL11L il11l) {
        super(3, abstractC1188ili);
        this.f18404lLi1LL = il11l;
        this.f18402IiL = null;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public void m14796LilI(LL ll2, AbstractC3741ILl abstractC3741ILl) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil[] iLilArr;
        L11I l11iL11 = l11(ll2, ll2.f18399lll);
        l11iL11.f18398iLLILi |= C.BUFFER_FLAG_FIRST_SAMPLE;
        int i = abstractC3741ILl.f32433IiIllLI;
        if ((i & 4) != 0 && (iLilArr = this.f18404lLi1LL.f17833i1i) != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= iLilArr.length) {
                    break;
                }
                if (p046LIIi.ILil.I11li1(TypeConstants.f32502L11LlL, iLilArr[i2].f32233liliiL1) && iLilArr[i2].f32227LIL == null) {
                    i &= 1811;
                    break;
                }
                i2++;
            }
        }
        l11iL11.f32433IiIllLI = i | l11iL11.f32433IiIllLI;
        if (abstractC3741ILl.LII()) {
            l11iL11.m648ILlLl(lL());
            l11iL11.m649II(new AbstractC3741ILl[]{abstractC3741ILl});
            IL11L il11l = this.f18404lLi1LL;
            TypeReference typeReference = il11l.f31981lili.f17814I1l;
            if (typeReference != null) {
                il11l.f17834iI1II = new TypeReference[]{typeReference};
                if ((abstractC3741ILl.f18424ILlLl & FileUtils.ONE_GB) != 0) {
                    mo559IlL1ll1().m15965LilI(l11iL11, typeReference, abstractC3741ILl);
                    l11iL11.f18424ILlLl |= 131072;
                    l11iL11.m649II(I1I.f18366iI1II);
                }
            }
        } else {
            l11iL11.m648ILlLl(abstractC3741ILl);
            l11iL11.m649II(I1I.f18366iI1II);
            IL11L il11l2 = this.f18404lLi1LL;
            TypeReference typeReference2 = il11l2.f31981lili.f17814I1l;
            if (typeReference2 != null) {
                il11l2.f17829I1l = typeReference2;
                if (abstractC3741ILl.mo569I1L11L().f18423lilIL == 41) {
                    mo559IlL1ll1().m16011iIl1il(l11iL11, typeReference2, abstractC3741ILl);
                    l11iL11.f18424ILlLl |= 131072;
                    l11iL11.m648ILlLl(lL());
                } else if (abstractC3741ILl.ililL1L1()) {
                    mo559IlL1ll1().m15972LlIl(typeReference2, abstractC3741ILl);
                    l11iL11.f18424ILlLl |= 131072;
                    l11iL11.m648ILlLl(lL());
                } else if ((FileUtils.ONE_GB & abstractC3741ILl.f18424ILlLl) != 0) {
                    mo559IlL1ll1().m15965LilI(l11iL11, typeReference2, abstractC3741ILl);
                    l11iL11.f18424ILlLl |= 131072;
                    l11iL11.m648ILlLl(lL());
                }
            }
        }
        m14793IlILil();
        IliI();
        l11iL11.ILiL();
        l11iL11.iii(llliI().li());
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public final void m14797iIL(LL ll2) {
        AbstractC3741ILl[] abstractC3741ILlArr;
        AbstractC3741ILl[] abstractC3741ILlArr2;
        AbstractC3741ILl[] abstractC3741ILlArr3 = null;
        AbstractC3741ILl abstractC3741ILlMo581i1lL1l = ll2;
        int length = 0;
        while (!abstractC3741ILlMo581i1lL1l.ii1()) {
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
                    int i = length;
                    for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArrMo589L) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= i) {
                                abstractC3741ILlArr2[i] = abstractC3741ILl;
                                i++;
                                break;
                            } else if (Lil.m14849iI1iI(abstractC3741ILl, abstractC3741ILlArr2[i2])) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    abstractC3741ILlArr3 = abstractC3741ILlArr2;
                    length = i;
                }
            }
            abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l();
            if (abstractC3741ILlMo581i1lL1l == null || (abstractC3741ILlMo581i1lL1l.f18424ILlLl & 65536) != 0) {
                if (abstractC3741ILlArr3 != null) {
                    boolean z = false;
                    for (int i3 = 0; i3 < length; i3++) {
                        AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArr3[i3];
                        if ((abstractC3741ILl2.f18424ILlLl & 65536) == 0) {
                            if (abstractC3741ILl2.ii1()) {
                                return;
                            }
                            AbstractC3741ILl[] abstractC3741ILlArrMo589L2 = abstractC3741ILl2.mo589L();
                            if (abstractC3741ILlArrMo589L2 == null || abstractC3741ILlArrMo589L2 == I1I.f18366iI1II) {
                                z = true;
                            } else {
                                int length3 = length + abstractC3741ILlArrMo589L2.length;
                                if (length3 >= abstractC3741ILlArr3.length) {
                                    abstractC3741ILlArr = new AbstractC3741ILl[length3 + 5];
                                    System.arraycopy(abstractC3741ILlArr3, 0, abstractC3741ILlArr, 0, length);
                                } else {
                                    abstractC3741ILlArr = abstractC3741ILlArr3;
                                }
                                int i4 = length;
                                for (AbstractC3741ILl abstractC3741ILl3 : abstractC3741ILlArrMo589L2) {
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= i4) {
                                            abstractC3741ILlArr[i4] = abstractC3741ILl3;
                                            i4++;
                                            break;
                                        } else if (Lil.m14849iI1iI(abstractC3741ILl3, abstractC3741ILlArr[i5])) {
                                            break;
                                        } else {
                                            i5++;
                                        }
                                    }
                                }
                                z = true;
                                abstractC3741ILlArr3 = abstractC3741ILlArr;
                                length = i4;
                            }
                        }
                    }
                    if (z) {
                        for (int i6 = 0; i6 < length; i6++) {
                            abstractC3741ILlArr3[i6].f18424ILlLl |= 65536;
                        }
                    }
                }
                AbstractC3741ILl abstractC3741ILlMo581i1lL1l2 = ll2;
                do {
                    abstractC3741ILlMo581i1lL1l2.f18424ILlLl |= 65536;
                    abstractC3741ILlMo581i1lL1l2 = abstractC3741ILlMo581i1lL1l2.mo581i1lL1l();
                    if (abstractC3741ILlMo581i1lL1l2 == null) {
                        return;
                    }
                } while ((abstractC3741ILlMo581i1lL1l2.f18424ILlLl & 65536) == 0);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public final boolean m14799IiL() {
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        AbstractC3741ILl abstractC3741ILlM871I = m871I();
        if ((abstractC3741ILlM871I.f18424ILlLl & 128) != 0) {
            ll2.f18424ILlLl = 131072 | ll2.f18424ILlLl;
            ll2.m648ILlLl(abstractC3741ILlM871I);
            return false;
        }
        boolean zL1ILIl = l1ILIl(ll2, abstractC3741ILlM871I, null);
        LlLI1[] llLI1ArrMo636iiLL = abstractC3741ILlM871I.mo636iiLL();
        if (llLI1ArrMo636iiLL == I1I.f18365i1i) {
            mo559IlL1ll1().LLi(0, null, abstractC3741ILlM871I, new Lil[]{ll2});
            return false;
        }
        if (1 != llLI1ArrMo636iiLL.length) {
            mo559IlL1ll1().LLl(null, abstractC3741ILlM871I, new Lil[]{ll2});
            return false;
        }
        lIiI liiiM14918LIll = llliI().m14918LIll(abstractC3741ILlM871I, new Lil[]{llliI().m14942lIlii(ll2, false)}, null);
        ll2.f18424ILlLl = (131072 & liiiM14918LIll.f18424ILlLl) | ll2.f18424ILlLl;
        ll2.m648ILlLl(liiiM14918LIll);
        if (!llLI1ArrMo636iiLL[0].m14876ili(liiiM14918LIll, ll2, this, null).isOKbyJLS()) {
            mo559IlL1ll1().m15978L11i(abstractC3741ILlM871I, llLI1ArrMo636iiLL[0], ll2, null);
        }
        return true ^ zL1ILIl;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0081 A[PHI: r2
  0x0081: PHI (r2v11 int) = (r2v7 int), (r2v13 int) binds: [B:39:0x008a, B:34:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I1i1LL1(Il1iLLi.LlLLL r6, org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl r7) {
        /*
            r5 = this;
            int r0 = r6.f472lilIL
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r1 = r6.f21620lili
            r2 = 4194304(0x400000, float:5.877472E-39)
            r2 = r2 & r0
            if (r2 == 0) goto L10
            丨L丨I.LlLI1 r2 = r5.mo559IlL1ll1()
            r2.m15927IiILI(r1, r7)
        L10:
            boolean r2 = r1.LII()
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r2 == 0) goto L37
            r2 = 25
            r0 = r0 | r2
            r3 = r3 & r0
            if (r3 == r2) goto L34
            int r1 = r1.f18398iLLILi
            r1 = r1 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L2d
            丨L丨I.LlLI1 r1 = r5.mo559IlL1ll1()
            r1.m162411l1(r7)
            goto L34
        L2d:
            丨L丨I.LlLI1 r1 = r5.mo559IlL1ll1()
            r1.LIii(r7)
        L34:
            r6.f472lilIL = r0
            return
        L37:
            int r2 = r7.mo14089l()
            r4 = 3
            if (r2 != r4) goto L51
            r0 = r0 & r3
            if (r0 == 0) goto L48
            丨L丨I.LlLI1 r0 = r5.mo559IlL1ll1()
            r0.ilii(r1, r7)
        L48:
            int r7 = r6.f472lilIL
            r0 = 134234137(0x8004019, float:3.8593945E-34)
            r7 = r7 | r0
            r6.f472lilIL = r7
            return
        L51:
            r2 = 65312(0xff20, float:9.1522E-41)
            r2 = r2 & r0
            if (r2 == 0) goto L63
            丨L丨I.LlLI1 r2 = r5.mo559IlL1ll1()
            r2.m16065il(r1, r7)
            r2 = -65313(0xffffffffffff00df, float:NaN)
            r2 = r2 & r0
            goto L64
        L63:
            r2 = r0
        L64:
            r3 = r0 & 7
            int r4 = r3 + (-1)
            r3 = r3 & r4
            r4 = 1
            if (r3 <= r4) goto L8d
            丨L丨I.LlLI1 r3 = r5.mo559IlL1ll1()
            r3.m16147I1IlL(r1, r7)
            r3 = r0 & 1
            if (r3 == 0) goto L84
            r3 = r0 & 4
            if (r3 == 0) goto L7d
            r2 = r2 & (-5)
        L7d:
            r3 = r0 & 2
            if (r3 == 0) goto L8d
        L81:
            r2 = r2 & (-3)
            goto L8d
        L84:
            r3 = r0 & 4
            if (r3 == 0) goto L8d
            r3 = r0 & 2
            if (r3 == 0) goto L8d
            goto L81
        L8d:
            r3 = 80
            r0 = r0 & r3
            if (r0 != r3) goto L99
            丨L丨I.LlLI1 r0 = r5.mo559IlL1ll1()
            r0.iiilI(r1, r7)
        L99:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r7 = r7.f31996ii1IlLLL
            if (r7 != 0) goto La4
            r7 = r2 & 16
            if (r7 == 0) goto La4
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            r2 = r2 | r7
        La4:
            r6.f472lilIL = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL.I1i1LL1(Il1iLLi.L丨lLLL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL丨丨l):void");
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public void m14792IiL() {
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        C1189lL c1189lLM890iILLL1 = m890iILLL1();
        boolean z = c1189lLM890iILLL1.f21704llliI;
        c1189lLM890iILLL1.f21704llliI = true;
        try {
            long j = ll2.f18424ILlLl;
            if ((j & 256) == 0) {
                ll2.f18424ILlLl = j | 256;
                llliI().f32608lili.add(ll2);
                boolean zIli = Ili() & LLii1I();
                llliI().f32608lili.remove(ll2);
                ll2.f18424ILlLl |= 512;
                boolean zILL = zIli & ILL(this.f18404lLi1LL.f31978iii, false);
                ll2.f18424ILlLl |= 262144;
                if (zILL && ll2.m148621iIl()) {
                    mo559IlL1ll1().llIl(ll2);
                }
            }
            m14793IlILil();
            c1189lLM890iILLL1.f21704llliI = z;
            C3742il c3742ilLlliI = llliI();
            try {
                try {
                    c3742ilLlliI.f18607II = this.f18404lLi1LL;
                    m14797iIL(ll2);
                } finally {
                    c3742ilLlliI.f18607II = null;
                }
            } catch (AbortCompilation e) {
                e.updateContext(this.f18404lLi1LL, Li().f18235Ill);
                throw e;
            }
        } catch (Throwable th) {
            c1189lLM890iILLL1.f21704llliI = z;
            throw th;
        }
    }

    public void IlILI(LL ll2) throws Throwable {
        L11I l11iL11 = l11(ll2, ll2.f18399lll);
        m14792IiL();
        if (m872IiL().f19110L11I >= 3211264) {
            m14795IiILI();
            LI1();
        }
        IliI();
        l11iL11.ILiL();
        this.f18404lLi1LL.f17837I1IlL.iii(llliI().li());
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public final void m14793IlILil() {
        AbstractC3741ILl[] abstractC3741ILlArr = this.f18404lLi1LL.f17837I1IlL.f21600LIIL;
        if (abstractC3741ILlArr == null || abstractC3741ILlArr == I1I.f32402LIL) {
            return;
        }
        for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArr) {
            ((LL) abstractC3741ILl).f419lilli.m14792IiL();
        }
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public void m14794IlLLl() {
        int i;
        boolean z;
        I1L11L i1l11lL11LlL;
        I1L11L i1l11lL11LlL2;
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        if (ll2.LliLiLl()) {
            return;
        }
        boolean z2 = IL11L.Li1l(this.f18404lLi1LL.f31968I1LI11) == 3;
        IL11L il11l = this.f18404lLi1LL;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil[] iLilArr = il11l.f17833i1i;
        if (iLilArr == null && !z2) {
            il11l.f17837I1IlL.m622ILi(I1I.f18362I1l);
            return;
        }
        int length = iLilArr == null ? 0 : iLilArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = -1;
                break;
            } else {
                if (iLilArr[i2].mo14540lIIiIlL()) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        int i3 = z2 ? 2 : 0;
        int i4 = (i == -1 ? length : length - 1) + i3;
        I1L11L[] i1l11lArr = new I1L11L[i4];
        if (z2) {
            i1l11lArr[0] = ll2.LIii(TypeConstants.f18504ili11);
            i1l11lArr[1] = ll2.LIii(TypeConstants.f18469LIl);
        }
        if (ll2.m14767II1LL()) {
            z = false;
            for (int i5 = 0; i5 < length; i5++) {
                if (i5 != i && (i1l11lL11LlL2 = new ILLIi(this, iLilArr[i5], false).L11LlL(iLilArr[i5])) != null) {
                    int i6 = i3 + 1;
                    i1l11lArr[i3] = i1l11lL11LlL2;
                    z = z || i1l11lL11LlL2.I1();
                    i3 = i6;
                }
            }
        } else {
            z = false;
            boolean z3 = false;
            for (int i7 = 0; i7 < length; i7++) {
                if (i7 != i && (i1l11lL11LlL = new ILLIi(this, iLilArr[i7], false).L11LlL(iLilArr[i7])) != null) {
                    int i8 = i3 + 1;
                    i1l11lArr[i3] = i1l11lL11LlL;
                    z3 = z3 || i1l11lL11LlL.m510li11();
                    z = z || i1l11lL11LlL.I1();
                    i3 = i8;
                }
            }
            if (z3) {
                mo559IlL1ll1().llliI(ll2);
            }
        }
        if (i3 != i4) {
            I1L11L[] i1l11lArr2 = new I1L11L[i3];
            System.arraycopy(i1l11lArr, 0, i1l11lArr2, 0, i3);
            i1l11lArr = i1l11lArr2;
        }
        ll2.f18424ILlLl &= -49153;
        ll2.m622ILi(i1l11lArr);
        if (z) {
            for (I1L11L i1l11l : i1l11lArr) {
                i1l11l.f359lilIL = 134217728 | i1l11l.f359lilIL;
            }
            LlLLL[] llLLLArrMo6601l1 = ll2.mo6601l1();
            for (LlLLL llLLL : llLLLArrMo6601l1) {
                llLLL.f472lilIL |= C.BUFFER_FLAG_FIRST_SAMPLE;
            }
        }
        if (z2 && m872IiL().f19117iiIIi11) {
            C3742il c3742ilLlliI = llliI();
            ((LIiiILi) i1l11lArr[0]).L1ii1(c3742ilLlliI);
            ((LIiiILi) i1l11lArr[1]).L1ii1(c3742ilLlliI);
        }
    }

    public final boolean Ili() {
        TypeReference[] typeReferenceArr;
        IL11L il11l = this.f18404lLi1LL;
        LL ll2 = il11l.f17837I1IlL;
        if (ll2.f18423lilIL == 1) {
            ll2.m648ILlLl(null);
            ll2.m649II(I1I.f18366iI1II);
            if (!ll2.LiL1()) {
                mo559IlL1ll1().m15930L11l1i(ll2);
            }
            IL11L il11l2 = this.f18404lLi1LL;
            if (il11l2.f17829I1l != null || ((typeReferenceArr = il11l2.f17834iI1II) != null && typeReferenceArr.length > 0)) {
                mo559IlL1ll1().m16055iI11IL(ll2);
            }
            return true;
        }
        TypeReference typeReference = il11l.f17829I1l;
        if (typeReference == null) {
            if (ll2.mo14778i1I1I1l() && m872IiL().f19110L11I >= 3211264) {
                return m14799IiL();
            }
            ll2.m648ILlLl(lL());
            return !l1ILIl(ll2, ll2.f406IIL, null);
        }
        AbstractC3741ILl abstractC3741ILlLILIlI = lILIlI(typeReference);
        if (abstractC3741ILlLILIlI != null) {
            if (!abstractC3741ILlLILIlI.LiL1() && (abstractC3741ILlLILIlI.f18424ILlLl & 128) == 0) {
                mo559IlL1ll1().m16159Iill(ll2, typeReference, abstractC3741ILlLILIlI);
            } else if (abstractC3741ILlLILIlI.ililL1L1()) {
                mo559IlL1ll1().m16033iil1(ll2, typeReference, abstractC3741ILlLILIlI);
            } else if ((abstractC3741ILlLILIlI.f18424ILlLl & FileUtils.ONE_GB) != 0) {
                mo559IlL1ll1().m15965LilI(ll2, typeReference, abstractC3741ILlLILIlI);
            } else {
                if (abstractC3741ILlLILIlI.mo569I1L11L().f18423lilIL != 41) {
                    if ((abstractC3741ILlLILIlI.f18424ILlLl & 131072) != 0 || !typeReference.f32223LlIILI.Lil()) {
                        ll2.m648ILlLl(abstractC3741ILlLILIlI);
                        ll2.f18424ILlLl |= 131072;
                        return typeReference.f32223LlIILI.Lil();
                    }
                    ll2.m648ILlLl(abstractC3741ILlLILIlI);
                    int i = ll2.f32433IiIllLI | (abstractC3741ILlLILIlI.f32433IiIllLI & 1811);
                    ll2.f32433IiIllLI = i;
                    if ((i & 3) != 0) {
                        ll2.f32433IiIllLI = i | ll2.l1L();
                    }
                    return true;
                }
                mo559IlL1ll1().m16011iIl1il(ll2, typeReference, abstractC3741ILlLILIlI);
            }
        }
        ll2.f18424ILlLl = 131072 | ll2.f18424ILlLl;
        ll2.m648ILlLl(lL());
        AbstractC3741ILl abstractC3741ILl = ll2.f406IIL;
        if ((abstractC3741ILl.f18424ILlLl & 256) != 0) {
            return false;
        }
        l1ILIl(ll2, abstractC3741ILl, null);
        return false;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public void m14795IiILI() {
        ArrayList arrayList = this.f18402IiL;
        int size = arrayList == null ? 0 : arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = this.f18402IiL.get(i);
            if (obj instanceof TypeReference) {
                ((TypeReference) obj).mo14620iIli1(this);
            } else if (obj instanceof Runnable) {
                ((Runnable) obj).run();
            }
        }
        this.f18402IiL = null;
        AbstractC3741ILl[] abstractC3741ILlArr = this.f18404lLi1LL.f17837I1IlL.f21600LIIL;
        if (abstractC3741ILlArr == null || abstractC3741ILlArr == I1I.f32402LIL) {
            return;
        }
        for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArr) {
            ((LL) abstractC3741ILl).f419lilli.m14795IiILI();
        }
    }

    public void LI1() {
        HashMap map;
        TypeReference[] typeReferenceArr;
        AbstractC3741ILl abstractC3741ILl;
        AbstractC3741ILl abstractC3741ILl2;
        IL il2;
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        AbstractC3741ILl[] abstractC3741ILlArr = ll2.f416LlI1;
        HashMap map2 = new HashMap(2);
        AbstractC3741ILl abstractC3741ILl3 = ll2.LII() ? null : ll2.f406IIL;
        int length = abstractC3741ILlArr.length;
        int i = 0;
        while (i < length) {
            HashMap map3 = map2;
            AbstractC3741ILl abstractC3741ILl4 = abstractC3741ILlArr[i];
            if (abstractC3741ILl4 == null) {
                abstractC3741ILl = abstractC3741ILl3;
            } else {
                if (abstractC3741ILl3 != null) {
                    il2 = this;
                    boolean zM907l = il2.m907l(abstractC3741ILl3, abstractC3741ILl4, map3, ll2, il2.f18404lLi1LL);
                    abstractC3741ILl = abstractC3741ILl3;
                    abstractC3741ILl2 = abstractC3741ILl4;
                    if (zM907l) {
                    }
                } else {
                    abstractC3741ILl = abstractC3741ILl3;
                    abstractC3741ILl2 = abstractC3741ILl4;
                    il2 = this;
                }
                int i2 = 0;
                while (i2 < i) {
                    AbstractC3741ILl abstractC3741ILl5 = abstractC3741ILlArr[i2];
                    if (abstractC3741ILl5 != null && il2.m907l(abstractC3741ILl2, abstractC3741ILl5, map3, ll2, il2.f18404lLi1LL)) {
                        break;
                    }
                    i2++;
                    il2 = this;
                }
            }
            i++;
            map2 = map3;
            abstractC3741ILl3 = abstractC3741ILl;
        }
        iILLl[] iilllArr = this.f18404lLi1LL.f31978iii;
        int length2 = iilllArr == null ? 0 : iilllArr.length;
        int i3 = 0;
        while (i3 < length2) {
            iILLl iilll = iilllArr[i3];
            LlLI1 llLI1 = iilll.f18294I1IlL;
            if (llLI1 == null || !llLI1.Lil() || (typeReferenceArr = iilll.f32356l11IL) == null) {
                map = map2;
            } else {
                boolean zM14849iI1iI = Lil.m14849iI1iI(llLI1.f18430Lilil, llLI1.f18429LLi1);
                int length3 = typeReferenceArr.length;
                int i4 = 0;
                while (i4 < length3) {
                    TypeReference typeReference = typeReferenceArr[i4];
                    Lil lil = typeReference.f32223LlIILI;
                    if (lil != null && lil.Lil()) {
                        if (zM14849iI1iI) {
                            map = map2;
                            if (m907l(lil, llLI1.f18429LLi1, map, llLI1, typeReference)) {
                                break;
                            }
                        } else {
                            map = map2;
                        }
                        int length4 = llLI1.f32462LIIL.length;
                        do {
                            length4--;
                            if (length4 < 0) {
                                break;
                            }
                        } while (!m907l(lil, llLI1.f32462LIIL[length4], map, llLI1, typeReference));
                    } else {
                        map = map2;
                    }
                    i4++;
                    map2 = map;
                }
                map = map2;
            }
            i3++;
            map2 = map;
        }
        AbstractC3741ILl[] abstractC3741ILlArr2 = this.f18404lLi1LL.f17837I1IlL.f21600LIIL;
        if (abstractC3741ILlArr2 == null || abstractC3741ILlArr2 == I1I.f32402LIL) {
            return;
        }
        for (AbstractC3741ILl abstractC3741ILl6 : abstractC3741ILlArr2) {
            ((LL) abstractC3741ILl6).f419lilli.LI1();
        }
    }

    public final void LIIIiI() {
        AbstractC1188ili abstractC1188ili = this.f21688ILil;
        if (abstractC1188ili instanceof C1189lL) {
            if (((C1189lL) abstractC1188ili).f510il == null) {
                ((C1189lL) abstractC1188ili).IlILI();
            }
        } else if (abstractC1188ili instanceof IL) {
            ((IL) abstractC1188ili).LIIIiI();
        }
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        if ((ll2.f18424ILlLl & 256) != 0) {
            return;
        }
        C1189lL c1189lLM890iILLL1 = m890iILLL1();
        boolean z = c1189lLM890iILLL1.f21704llliI;
        c1189lLM890iILLL1.f21704llliI = true;
        try {
            ll2.f18424ILlLl = 256 | ll2.f18424ILlLl;
            llliI().f32608lili.add(ll2);
            boolean zIli = Ili() & LLii1I();
            llliI().f32608lili.remove(ll2);
            ll2.f18424ILlLl |= 512;
            boolean zILL = zIli & ILL(this.f18404lLi1LL.f31978iii, false);
            ll2.f18424ILlLl |= 262144;
            if (zILL && ll2.m148621iIl()) {
                mo559IlL1ll1().llIl(ll2);
            }
        } finally {
            c1189lLM890iILLL1.f21704llliI = z;
        }
    }

    public final void LIlIlIL() {
        IL11L il11l = this.f18404lLi1LL;
        LL ll2 = il11l.f17837I1IlL;
        iILLl[] iilllArr = il11l.f31978iii;
        if (iilllArr == null || iilllArr.length == 0) {
            ll2.LLl(I1I.f18365i1i);
            return;
        }
        ll2.LLl(I1I.f18365i1i);
        if (ll2.f18423lilIL == 1) {
            mo559IlL1ll1().m15881III(this.f18404lLi1LL);
        } else {
            ll2.LLl(Lil(iilllArr, ll2));
            ll2.f18398iLLILi |= 1073741824;
        }
    }

    public final boolean LLii1I() {
        boolean z;
        AbstractC3741ILl[] abstractC3741ILlArr;
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        ll2.m649II(I1I.f18366iI1II);
        TypeReference[] typeReferenceArr = this.f18404lLi1LL.f17834iI1II;
        boolean z2 = true;
        if (typeReferenceArr == null) {
            if (!ll2.mo14730Ll1() || m872IiL().f19110L11I < 3211264) {
                return true;
            }
            AbstractC3741ILl abstractC3741ILlI1 = i1();
            boolean zL1ILIl = l1ILIl(ll2, abstractC3741ILlI1, null);
            ll2.m649II(new AbstractC3741ILl[]{abstractC3741ILlI1});
            return !zL1ILIl;
        }
        if (ll2.f18423lilIL == 1) {
            return true;
        }
        int length = typeReferenceArr.length;
        AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[length];
        int i = 0;
        int i2 = 0;
        boolean zLil = true;
        while (i < length) {
            TypeReference typeReference = this.f18404lLi1LL.f17834iI1II[i];
            AbstractC3741ILl abstractC3741ILlLILIlI = lILIlI(typeReference);
            if (abstractC3741ILlLILIlI == null) {
                ll2.f18424ILlLl |= 131072;
                zLil = false;
                z = z2;
                abstractC3741ILlArr = abstractC3741ILlArr2;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 >= i) {
                        z = z2;
                        abstractC3741ILlArr = abstractC3741ILlArr2;
                        if (abstractC3741ILlLILIlI.LII() || (abstractC3741ILlLILIlI.f18424ILlLl & 128) != 0) {
                            if (abstractC3741ILlLILIlI.mo14730Ll1()) {
                                mo559IlL1ll1().m15917IIi(ll2, typeReference, abstractC3741ILlLILIlI);
                            }
                            long j = abstractC3741ILlLILIlI.f18424ILlLl;
                            if ((j & FileUtils.ONE_GB) != 0) {
                                mo559IlL1ll1().m15965LilI(ll2, typeReference, abstractC3741ILlLILIlI);
                                ll2.f18424ILlLl |= 131072;
                            } else {
                                if ((j & 131072) != 0 || !typeReference.f32223LlIILI.Lil()) {
                                    ll2.f18424ILlLl |= 131072;
                                    zLil &= typeReference.f32223LlIILI.Lil();
                                }
                                int i4 = ll2.f32433IiIllLI | (abstractC3741ILlLILIlI.f32433IiIllLI & 1811);
                                ll2.f32433IiIllLI = i4;
                                if ((i4 & 3) != 0) {
                                    ll2.f32433IiIllLI = i4 | ll2.LIlIlIL();
                                }
                                abstractC3741ILlArr[i2] = abstractC3741ILlLILIlI;
                                i2++;
                            }
                        } else {
                            mo559IlL1ll1().iL1(ll2, typeReference, abstractC3741ILlLILIlI);
                            ll2.f18424ILlLl |= 131072;
                        }
                    } else {
                        z = z2;
                        abstractC3741ILlArr = abstractC3741ILlArr2;
                        if (Lil.m14849iI1iI(abstractC3741ILlArr[i3], abstractC3741ILlLILIlI)) {
                            mo559IlL1ll1().l1ILIl(ll2, typeReference, abstractC3741ILlLILIlI);
                            ll2.f18424ILlLl |= 131072;
                            break;
                        }
                        i3++;
                        z2 = z;
                        abstractC3741ILlArr2 = abstractC3741ILlArr;
                    }
                }
                zLil = false;
            }
            i++;
            z2 = z;
            abstractC3741ILlArr2 = abstractC3741ILlArr;
        }
        if (i2 > 0) {
            if (i2 != length) {
                AbstractC3741ILl[] abstractC3741ILlArr3 = new AbstractC3741ILl[i2];
                System.arraycopy(abstractC3741ILlArr2, 0, abstractC3741ILlArr3, 0, i2);
                abstractC3741ILlArr2 = abstractC3741ILlArr3;
            }
            ll2.m649II(abstractC3741ILlArr2);
        }
        return zLil;
    }

    public final void i1iL1(org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        IL11L il11l = this.f18404lLi1LL;
        LL ll2 = il11l.f17837I1IlL;
        AbstractC3741ILl[] abstractC3741ILlArr = I1I.f32402LIL;
        IL11L[] il11lArr = il11l.f17831Ill;
        if (il11lArr != null) {
            int length = il11lArr.length;
            AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[length];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                IL11L il11l2 = this.f18404lLi1LL.f17831Ill[i2];
                if (llliI().f18611lILiL.f32592Il1 && llliI().m149491iIl(il11l2.f31977ii1IlLLL)) {
                    throw new SourceTypeCollisionException();
                }
                int iLi1l = IL11L.Li1l(il11l2.f31968I1LI11);
                if ((iLi1l == 2 || iLi1l == 4) && ll2.m14865IillIi() && ll2.LiL1() && !ll2.mo14788llI11I()) {
                    mo559IlL1ll1().IIllLll1(il11l2);
                } else {
                    AbstractC3741ILl abstractC3741ILlMo764lliiI1 = ll2;
                    while (true) {
                        if (p046LIIi.ILil.I11li1(abstractC3741ILlMo764lliiI1.f32434iIL, il11l2.f31977ii1IlLLL)) {
                            mo559IlL1ll1().m15871I1l11(il11l2);
                            break;
                        }
                        abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
                        if (abstractC3741ILlMo764lliiI1 == null) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= i2) {
                                    abstractC3741ILlArr2[i] = new IL(this, il11l2).l1L(ll2, ll2.f18399lll, iL1Iii);
                                    i++;
                                    break;
                                } else {
                                    if (p046LIIi.ILil.I11li1(this.f18404lLi1LL.f17831Ill[i3].f31977ii1IlLLL, il11l2.f31977ii1IlLLL)) {
                                        mo559IlL1ll1().m15896IiL(il11l2);
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                }
            }
            if (i != length) {
                abstractC3741ILlArr = new AbstractC3741ILl[i];
                System.arraycopy(abstractC3741ILlArr2, 0, abstractC3741ILlArr, 0, i);
            } else {
                abstractC3741ILlArr = abstractC3741ILlArr2;
            }
        }
        ll2.m647lIliI(abstractC3741ILlArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0271 A[PHI: r1
  0x0271: PHI (r1v30 int) = (r1v24 int), (r1v26 int), (r1v32 int) binds: [B:200:0x0297, B:195:0x028e, B:185:0x026f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3 A[PHI: r1
  0x00e3: PHI (r1v5 int) = (r1v3 int), (r1v7 int), (r1v2 int) binds: [B:77:0x0114, B:67:0x00f7, B:59:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void illl() {
        /*
            Method dump skipped, instruction units count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL.illl():void");
    }

    public final L11I l11(LL ll2, LiL1 liL1) {
        IL11L il11l = this.f18404lLi1LL;
        il11l.f31979l11IL = this;
        il11l.f31974Ll11LL11 = new ILLIi(this, this.f18404lLi1LL, true);
        this.f18404lLi1LL.f17840Lii = new ILLIi(this, this.f18404lLi1LL, false);
        L11I l11i = new L11I(this, ll2, m9101iIl());
        this.f18404lLi1LL.f17837I1IlL = l11i;
        illl();
        LIlIlIL();
        AbstractC3741ILl[] abstractC3741ILlArr = I1I.f32402LIL;
        IL11L[] il11lArr = this.f18404lLi1LL.f17831Ill;
        if (il11lArr != null) {
            int length = il11lArr.length;
            AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[length];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                IL11L il11l2 = this.f18404lLi1LL.f17831Ill[i2];
                int iLi1l = IL11L.Li1l(il11l2.f31968I1LI11);
                if (iLi1l == 2 || iLi1l == 4) {
                    mo559IlL1ll1().IIllLll1(il11l2);
                } else {
                    AbstractC3741ILl abstractC3741ILlMo764lliiI1 = l11i;
                    while (true) {
                        if (p046LIIi.ILil.I11li1(abstractC3741ILlMo764lliiI1.f32434iIL, il11l2.f31977ii1IlLLL)) {
                            mo559IlL1ll1().m15871I1l11(il11l2);
                            break;
                        }
                        abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
                        if (abstractC3741ILlMo764lliiI1 == null) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= i2) {
                                    L11I l11iL11 = new IL(this, this.f18404lLi1LL.f17831Ill[i2]).l11(l11i, liL1);
                                    l11iL11.m14892lLILiL();
                                    abstractC3741ILlArr2[i] = l11iL11;
                                    i++;
                                    break;
                                }
                                if (p046LIIi.ILil.I11li1(this.f18404lLi1LL.f17831Ill[i3].f31977ii1IlLLL, il11l2.f31977ii1IlLLL)) {
                                    mo559IlL1ll1().m15896IiL(il11l2);
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                }
            }
            if (i != length) {
                abstractC3741ILlArr = new AbstractC3741ILl[i];
                System.arraycopy(abstractC3741ILlArr2, 0, abstractC3741ILlArr, 0, i);
            } else {
                abstractC3741ILlArr = abstractC3741ILlArr2;
            }
        }
        l11i.m647lIliI(abstractC3741ILlArr);
        return l11i;
    }

    public LL l1L(LL ll2, LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        IL11L il11l = this.f18404lLi1LL;
        il11l.f31979l11IL = this;
        il11l.f31974Ll11LL11 = new ILLIi(this, this.f18404lLi1LL, true);
        this.f18404lLi1LL.f17840Lii = new ILLIi(this, this.f18404lLi1LL, false);
        if (ll2 == null) {
            this.f18404lLi1LL.f17837I1IlL = new LL(p046LIIi.ILil.I1I(liL1.f425ILlLl, this.f18404lLi1LL.f31977ii1IlLLL), liL1, this);
        } else {
            char[][] cArrIIlLiL = p046LIIi.ILil.iIlLiL(ll2.f32435l1);
            cArrIIlLiL[cArrIIlLiL.length - 1] = p046LIIi.ILil.m1965lIiI(cArrIIlLiL[cArrIIlLiL.length - 1], this.f18404lLi1LL.f31977ii1IlLLL, Typography.dollar);
            if (liL1.mo686lliiI1(cArrIIlLiL[cArrIIlLiL.length - 1])) {
                this.f21688ILil.mo559IlL1ll1().m15896IiL(this.f18404lLi1LL);
            }
            this.f18404lLi1LL.f17837I1IlL = new iI1iI(cArrIIlLiL, this, ll2);
        }
        LL ll3 = this.f18404lLi1LL.f17837I1IlL;
        ll3.f413LL1L11 = mo878LL();
        llliI().m14950ILI(ll3, iL1Iii);
        iILLl[] iilllArr = this.f18404lLi1LL.f31978iii;
        ll3.f409LLil1iI = (iilllArr == null || iilllArr.length == 0) ? I1I.f18365i1i : null;
        ll3.f18399lll.m6921(ll3);
        illl();
        LIlIlIL();
        i1iL1(iL1Iii);
        return ll3;
    }

    public String toString() {
        if (this.f18404lLi1LL == null) {
            return "--- Class Scope ---\n\n Binding not initialized";
        }
        return "--- Class Scope ---\n\n" + this.f18404lLi1LL.f17837I1IlL.toString();
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public void m14798iIli1() {
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        if (ll2.LiiLIiIL()) {
            return;
        }
        C3733ILl[] c3733ILlArr = this.f18404lLi1LL.f31971LIL;
        if (c3733ILlArr == null) {
            ll2.l1LIiIl(I1I.f32405ii1IlLLL);
            return;
        }
        int length = c3733ILlArr.length;
        int i = 0;
        for (C3733ILl c3733ILl : c3733ILlArr) {
            int iMo14089l = c3733ILl.mo14089l();
            if (iMo14089l == 1 || iMo14089l == 3) {
                i++;
            }
        }
        LlLLL[] llLLLArr = new LlLLL[i];
        IiL iiL = new IiL(i);
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            C3733ILl c3733ILl2 = c3733ILlArr[i3];
            if (c3733ILl2.mo14089l() != 2) {
                LlLLL llLLL = new LlLLL(c3733ILl2, null, c3733ILl2.f17849I1l | 33554432, ll2);
                llLLL.f21672Ll = i2;
                I1i1LL1(llLLL, c3733ILl2);
                if (iiL.ILil(c3733ILl2.f17851i1i)) {
                    LlLLL llLLL2 = (LlLLL) iiL.I1I(c3733ILl2.f17851i1i);
                    if (llLLL2 != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= i3) {
                                break;
                            }
                            C3733ILl c3733ILl3 = c3733ILlArr[i4];
                            if (c3733ILl3.f18158I1IlL == llLLL2) {
                                mo559IlL1ll1().l1L(ll2, c3733ILl3);
                                break;
                            }
                            i4++;
                        }
                    }
                    iiL.m2485IL(c3733ILl2.f17851i1i, null);
                    mo559IlL1ll1().l1L(ll2, c3733ILl2);
                    c3733ILl2.f18158I1IlL = null;
                } else {
                    iiL.m2485IL(c3733ILl2.f17851i1i, llLLL);
                    llLLLArr[i2] = llLLL;
                    i2++;
                }
            }
        }
        if (i2 != i) {
            LlLLL[] llLLLArr2 = new LlLLL[i2];
            System.arraycopy(llLLLArr, 0, llLLLArr2, 0, i2);
            llLLLArr = llLLLArr2;
        }
        ll2.f18424ILlLl &= -12289;
        ll2.l1LIiIl(llLLLArr);
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public IL11L m14800I() {
        return this.f18404lLi1LL;
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public boolean m14801LllL(Lil lil, TypeReference typeReference) {
        if (!(lil instanceof AbstractC3741ILl)) {
            return false;
        }
        if (typeReference != this.f18403iILLL1) {
            if ((lil.f18424ILlLl & 256) == 0 && (lil instanceof LL)) {
                ((LL) lil).f419lilli.LIIIiI();
            }
            return false;
        }
        if (lil.mo14863IL1iLI()) {
            return false;
        }
        if (lil.iIlL1()) {
            lil = ((lIiI) lil).ilii();
        }
        m890iILLL1().m938Lii1ii(lil);
        return l1ILIl(this.f18404lLi1LL.f17837I1IlL, (AbstractC3741ILl) lil, typeReference);
    }

    @Override // Il1iLLi.AbstractC1188ili
    public boolean ILI1Ll(int i, int i2) {
        int iLILi1lLl;
        int iM868IL11L = m868IL11L(i2);
        if (iM868IL11L != 0) {
            if ((i & iM868IL11L) == 0) {
                return false;
            }
            return true;
        }
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        if (ll2 != null && (iLILi1lLl = ll2.lILi1lLl()) != 0) {
            if ((i & iLILi1lLl) == 0) {
                return false;
            }
            return true;
        }
        return this.f21688ILil.ILI1Ll(i, i2);
    }

    public void IliI() {
        m14798iIli1();
        m14794IlLLl();
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        if (!ll2.m14786LIL1li()) {
            AbstractC3741ILl abstractC3741ILl = ll2.f406IIL;
            if ((abstractC3741ILl instanceof LL) && abstractC3741ILl.m14786LIL1li()) {
                ((LL) ll2.f406IIL).m637ilILI();
            }
        }
        if (ll2.li() && !ll2.lI1I1()) {
            ((iI1iI) ll2).m724IIiI();
        }
        for (AbstractC3741ILl abstractC3741ILl2 : ll2.f21600LIIL) {
            ((LL) abstractC3741ILl2).f419lilli.IliI();
        }
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: Il丨iLL1i */
    public void mo554IliLL1i(iILLl iilll) {
        iilll.li(this);
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: I丨L */
    public I1I mo555IL(int i, int i2) {
        int iLILi1lLl;
        I1I i1iL1li1 = L1li1(i, i2);
        if (i1iL1li1 != null) {
            return i1iL1li1;
        }
        LL ll2 = this.f18404lLi1LL.f17837I1IlL;
        if (ll2 != null && (iLILi1lLl = ll2.lILi1lLl()) != 0) {
            if (iLILi1lLl == i) {
                return ll2;
            }
            return null;
        }
        return this.f21688ILil.mo555IL(i, i2);
    }

    public final boolean l1ILIl(LL ll2, AbstractC3741ILl abstractC3741ILl, TypeReference typeReference) {
        Lil lil;
        boolean zL1ILIl;
        if (abstractC3741ILl.m14851IL11L()) {
            abstractC3741ILl = ((iil1) abstractC3741ILl).ilii();
        }
        if (Lil.m14849iI1iI(ll2, abstractC3741ILl)) {
            mo559IlL1ll1().liIi(ll2, abstractC3741ILl, typeReference);
            ll2.f18424ILlLl |= 131072;
            return true;
        }
        if (abstractC3741ILl.li()) {
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILl.mo764lliiI1();
            while (!abstractC3741ILlMo764lliiI1.LLL1()) {
                abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1();
                if (abstractC3741ILlMo764lliiI1 == null) {
                }
            }
            mo559IlL1ll1().liIi(ll2, abstractC3741ILlMo764lliiI1, typeReference);
            ll2.f18424ILlLl |= 131072;
            abstractC3741ILlMo764lliiI1.f18424ILlLl |= 131072;
            return true;
        }
        if (abstractC3741ILl.m14775iIi()) {
            if (abstractC3741ILl.mo605lIlii() != 1 && (abstractC3741ILl.f18424ILlLl & 131072) != 0) {
                ll2.f18424ILlLl |= 131072;
                mo559IlL1ll1().llIl(ll2);
                return true;
            }
            AbstractC3741ILl abstractC3741ILlMo581i1lL1l = abstractC3741ILl.mo581i1lL1l();
            if (abstractC3741ILlMo581i1lL1l != null) {
                if (Lil.m14849iI1iI(ll2, abstractC3741ILlMo581i1lL1l)) {
                    mo559IlL1ll1().liIi(ll2, abstractC3741ILl, typeReference);
                    ll2.f18424ILlLl |= 131072;
                    abstractC3741ILl.f18424ILlLl = 131072 | abstractC3741ILl.f18424ILlLl;
                    return true;
                }
                if (abstractC3741ILlMo581i1lL1l.iIlL1()) {
                    abstractC3741ILlMo581i1lL1l = ((lIiI) abstractC3741ILlMo581i1lL1l).ilii();
                }
                zL1ILIl = l1ILIl(ll2, abstractC3741ILlMo581i1lL1l, typeReference);
                if ((abstractC3741ILlMo581i1lL1l.f18424ILlLl & 131072) != 0) {
                    ll2.f18424ILlLl |= 131072;
                    abstractC3741ILlMo581i1lL1l.f18424ILlLl |= 131072;
                }
            } else {
                zL1ILIl = false;
            }
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = abstractC3741ILl.mo589L();
            if (abstractC3741ILlArrMo589L != null && abstractC3741ILlArrMo589L != I1I.f18366iI1II) {
                for (AbstractC3741ILl abstractC3741ILlIlii : abstractC3741ILlArrMo589L) {
                    if (Lil.m14849iI1iI(ll2, abstractC3741ILlIlii)) {
                        mo559IlL1ll1().liIi(ll2, abstractC3741ILl, typeReference);
                        ll2.f18424ILlLl |= 131072;
                        abstractC3741ILl.f18424ILlLl = 131072 | abstractC3741ILl.f18424ILlLl;
                        return true;
                    }
                    if (abstractC3741ILlIlii.iIlL1()) {
                        abstractC3741ILlIlii = ((lIiI) abstractC3741ILlIlii).ilii();
                    }
                    zL1ILIl |= l1ILIl(ll2, abstractC3741ILlIlii, typeReference);
                    if ((abstractC3741ILlIlii.f18424ILlLl & 131072) != 0) {
                        ll2.f18424ILlLl |= 131072;
                        abstractC3741ILl.f18424ILlLl |= 131072;
                    }
                }
                return zL1ILIl;
            }
            return zL1ILIl;
        }
        if (abstractC3741ILl.LLL1()) {
            TypeReference typeReference2 = ((LL) abstractC3741ILl).f419lilli.f18403iILLL1;
            if (typeReference2 != null && (lil = typeReference2.f32223LlIILI) != null) {
                AbstractC3741ILl abstractC3741ILlMo764lliiI12 = (AbstractC3741ILl) lil;
                while (!abstractC3741ILlMo764lliiI12.LLL1()) {
                    abstractC3741ILlMo764lliiI12 = abstractC3741ILlMo764lliiI12.mo764lliiI1();
                    if (abstractC3741ILlMo764lliiI12 == null) {
                    }
                }
                mo559IlL1ll1().liIi(ll2, abstractC3741ILl, typeReference);
                ll2.f18424ILlLl |= 131072;
                abstractC3741ILl.f18424ILlLl = 131072 | abstractC3741ILl.f18424ILlLl;
                return true;
            }
            if (typeReference2 != null && typeReference2.f32223LlIILI == null) {
                char[] cArrIli = typeReference2.Ili();
                Iterator it = llliI().f32608lili.iterator();
                while (it.hasNext()) {
                    if (p046LIIi.ILil.I11li1(cArrIli, ((LL) it.next()).mo550LIIlL())) {
                        mo559IlL1ll1().liIi(ll2, abstractC3741ILl, typeReference);
                        ll2.f18424ILlLl |= 131072;
                        abstractC3741ILl.f18424ILlLl = 131072 | abstractC3741ILl.f18424ILlLl;
                        return true;
                    }
                }
            }
        }
        if ((abstractC3741ILl.f18424ILlLl & 256) == 0 && abstractC3741ILl.Lil() && !abstractC3741ILl.mo837iLI()) {
            ((LL) abstractC3741ILl).f419lilli.LIIIiI();
        }
        if ((abstractC3741ILl.f18424ILlLl & 131072) != 0) {
            ll2.f18424ILlLl |= 131072;
        }
        return false;
    }

    public final AbstractC3741ILl lILIlI(TypeReference typeReference) {
        C1189lL c1189lLM890iILLL1 = m890iILLL1();
        C3742il c3742il = c1189lLM890iILLL1.f509lLi1LL;
        try {
            try {
                c3742il.f18607II = typeReference;
                typeReference.m14640iiLL(this);
                c1189lLM890iILLL1.m943LllL(typeReference.lILIlI());
                this.f18403iILLL1 = typeReference;
                return (AbstractC3741ILl) typeReference.m14641il1L(this);
            } catch (AbortCompilation e) {
                LL ll2 = this.f18404lLi1LL.f17837I1IlL;
                if (ll2.f416LlI1 == null) {
                    ll2.m649II(I1I.f18366iI1II);
                }
                e.updateContext(typeReference, Li().f18235Ill);
                throw e;
            }
        } finally {
            c3742il.f18607II = null;
            this.f18403iILLL1 = null;
        }
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: ll丨L1ii */
    public boolean mo906llL1ii(Runnable runnable) {
        if (m890iILLL1().f21704llliI) {
            if (this.f18402IiL == null) {
                this.f18402IiL = new ArrayList();
            }
            this.f18402IiL.add(runnable);
            return true;
        }
        return false;
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public p234LI.LlLI1 mo559IlL1ll1() {
        ILLIi iLLIiLl1 = Ll1();
        if (iLLIiLl1 == null) {
            p234LI.LlLI1 llLI1 = Li().f18236i1i;
            llLI1.f19728iILLL1 = this.f18404lLi1LL;
            return llLI1;
        }
        return iLLIiLl1.mo559IlL1ll1();
    }
}
