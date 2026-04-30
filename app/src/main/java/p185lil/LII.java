package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.IL1iLI;
import Il1iLLi.IillIi;
import Il1iLLi.InterfaceC1181lIII;
import Il1iLLi.LiL1;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import p046LIIi.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LII extends TypeReference {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public char[][] f32033LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public long[] f17878i1i;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        Annotation[] annotationArr;
        for (int i2 = 0; i2 < this.f32033LIL.length; i2++) {
            if (i2 > 0) {
                stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            Annotation[][] annotationArr2 = this.f18254I1l;
            if (annotationArr2 != null && (annotationArr = annotationArr2[i2]) != null) {
                IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
                stringBuffer.append(' ');
            }
            stringBuffer.append(this.f32033LIL[i2]);
        }
        return stringBuffer;
    }

    public void I1II(AbstractC1188ili abstractC1188ili, LiL1 liL1) {
        if (liL1 == null || this.f18254I1l == null) {
            return;
        }
        int length = liL1.f425ILlLl.length;
        for (int i = 0; i < length; i++) {
            Annotation[] annotationArr = this.f18254I1l[i];
            if (annotationArr != null && annotationArr.length > 0) {
                if (i == 0) {
                    for (Annotation annotation : annotationArr) {
                        abstractC1188ili.mo559IlL1ll1().l1i1LIl(annotation);
                    }
                } else {
                    abstractC1188ili.mo559IlL1ll1().m16103liiLIL(annotationArr[0], annotationArr[annotationArr.length - 1]);
                    this.f18254I1l[i] = null;
                }
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[] Ili() {
        return this.f32033LIL[r0.length - 1];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    public char[][] lILIlI() {
        return this.f32033LIL;
    }

    /* JADX INFO: renamed from: llL丨1, reason: contains not printable characters */
    public void m14121llL1(C3742il c3742il, Lil lil) {
        if (lil == null || !lil.Lil()) {
            return;
        }
        synchronized (c3742il.f18611lILiL) {
            try {
                InterfaceC1181lIII[] interfaceC1181lIIIArr = c3742il.f18611lILiL.f18594IIiI;
                if (interfaceC1181lIIIArr.length > 0) {
                    InterfaceC1181lIII interfaceC1181lIII = interfaceC1181lIIIArr[0];
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public int mo14122IiL() {
        return this.f32033LIL.length;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: 丨丨LllL */
    public Lil mo14049LllL(AbstractC1188ili abstractC1188ili) {
        Lil lil = this.f32223LlIILI;
        if (lil != null) {
            return lil;
        }
        I1I i1iM888iIl1il = abstractC1188ili.m888iIl1il(this.f32033LIL);
        Lil lil2 = this.f32223LlIILI;
        if (lil2 != null) {
            return lil2;
        }
        if (i1iM888iIl1il != null && !i1iM888iIl1il.Lil()) {
            if (!(i1iM888iIl1il instanceof IillIi) || i1iM888iIl1il.mo605lIlii() != 1) {
                return (AbstractC3741ILl) i1iM888iIl1il;
            }
            return new IillIi(((IillIi) i1iM888iIl1il).f32435l1, abstractC1188ili.m889iI1LI(this.f32033LIL) instanceof LiL1 ? null : abstractC1188ili.llliI().llI(null, this.f32033LIL), 1);
        }
        LiL1 liL1 = i1iM888iIl1il == null ? null : (LiL1) i1iM888iIl1il;
        int length = liL1 == null ? 0 : liL1.f425ILlLl.length;
        if (liL1 != null) {
            LiL1 liL1Mo679LlIl = liL1.mo679LlIl(abstractC1188ili.mo878LL(), false);
            if ((liL1Mo679LlIl instanceof IL1iLI) && !abstractC1188ili.m872IiL().f191301) {
                abstractC1188ili.mo559IlL1ll1().m15962Li1IL1((IL1iLI) liL1Mo679LlIl, abstractC1188ili.mo878LL(), this.f32219ilIlIiI, (int) this.f17878i1i[length - 1]);
                this.f32223LlIILI = new IillIi(this.f32033LIL, null, 3);
                return null;
            }
        }
        I1II(abstractC1188ili, liL1);
        boolean z = abstractC1188ili.f21687IL1Iii == 3;
        int length2 = this.f32033LIL.length;
        int i = length2 - 1;
        AbstractC3741ILl abstractC3741ILlM14918LIll = null;
        while (length < length2) {
            I1i(length, abstractC1188ili, liL1);
            if (!this.f32223LlIILI.Lil()) {
                return this.f32223LlIILI;
            }
            if (length == 0 && this.f32223LlIILI.mo14863IL1iLI() && ((LlLI1) this.f32223LlIILI).f18430Lilil == null) {
                abstractC1188ili.mo559IlL1ll1().Ii((LlLI1) this.f32223LlIILI, this);
                return null;
            }
            if (length <= i && m14522LlIl(this.f32223LlIILI, abstractC1188ili)) {
                L11LlL(this.f32223LlIILI, abstractC1188ili, length);
            }
            if (z && ((IL) abstractC1188ili).m14801LllL(this.f32223LlIILI, this)) {
                return null;
            }
            AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) this.f32223LlIILI;
            if (abstractC3741ILlM14918LIll != null) {
                Annotation[][] annotationArr = this.f18254I1l;
                if (annotationArr != null) {
                    m14120lilI1(abstractC1188ili, abstractC3741ILl, annotationArr[length - 1]);
                }
                AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILl.mo764lliiI1();
                if (abstractC3741ILlMo764lliiI1 != null && Lil.lIlIl(abstractC3741ILlMo764lliiI1.mo569I1L11L(), abstractC3741ILlM14918LIll.mo569I1L11L())) {
                    abstractC3741ILlM14918LIll = abstractC3741ILlMo764lliiI1;
                }
                if (abstractC3741ILl.mo646l()) {
                    abstractC3741ILlM14918LIll = abstractC1188ili.llliI().m14919LlIl(abstractC3741ILl, abstractC3741ILlM14918LIll);
                } else if (abstractC3741ILl.m14772LI1l()) {
                    if (abstractC3741ILlM14918LIll.m14851IL11L()) {
                        abstractC3741ILlM14918LIll = abstractC1188ili.llliI().m14919LlIl((AbstractC3741ILl) abstractC3741ILl.mo569I1L11L(), abstractC3741ILlM14918LIll);
                    } else if (abstractC3741ILlM14918LIll.iIlL1() && Lil.m14849iI1iI(abstractC3741ILlM14918LIll.mo569I1L11L(), abstractC3741ILl.mo764lliiI1().mo569I1L11L())) {
                        abstractC3741ILlM14918LIll = abstractC1188ili.llliI().m14918LIll((AbstractC3741ILl) abstractC3741ILl.mo569I1L11L(), null, abstractC3741ILlM14918LIll);
                    }
                }
                m14121llL1(abstractC1188ili.llliI(), abstractC3741ILlM14918LIll);
                length++;
            } else if (abstractC3741ILl.mo646l()) {
                abstractC3741ILl = (AbstractC3741ILl) abstractC1188ili.llliI().m14942lIlii(abstractC3741ILl, false);
            }
            abstractC3741ILlM14918LIll = abstractC3741ILl;
            m14121llL1(abstractC1188ili.llliI(), abstractC3741ILlM14918LIll);
            length++;
        }
        this.f32223LlIILI = abstractC3741ILlM14918LIll;
        return abstractC3741ILlM14918LIll;
    }

    public LII(char[][] cArr, long[] jArr) {
        this.f32033LIL = cArr;
        this.f17878i1i = jArr;
        this.f32219ilIlIiI = (int) (jArr[0] >>> 32);
        this.f32218ILiL = (int) (jArr[jArr.length - 1] & 4294967295L);
    }

    /* JADX INFO: renamed from: li丨lI丨1, reason: contains not printable characters */
    public static void m14120lilI1(AbstractC1188ili abstractC1188ili, AbstractC3741ILl abstractC3741ILl, Annotation[] annotationArr) {
        if (abstractC3741ILl.li() && abstractC3741ILl.mo14788llI11I() && annotationArr != null && annotationArr.length > 0) {
            abstractC1188ili.mo559IlL1ll1().LIIiL(annotationArr[0], annotationArr[annotationArr.length - 1]);
        }
    }

    public Lil I1i(int i, AbstractC1188ili abstractC1188ili, LiL1 liL1) {
        C3742il c3742ilLlliI = abstractC1188ili.llliI();
        try {
            try {
                c3742ilLlliI.f18607II = this;
                Lil lil = this.f32223LlIILI;
                if (lil == null) {
                    this.f32223LlIILI = abstractC1188ili.Liil1L1l(this.f32033LIL[i], liL1);
                } else {
                    AbstractC3741ILl abstractC3741ILlM902lIIiIlL = abstractC1188ili.m902lIIiIlL(this.f32033LIL[i], (AbstractC3741ILl) lil);
                    this.f32223LlIILI = abstractC3741ILlM902lIIiIlL;
                    if (!abstractC3741ILlM902lIIiIlL.Lil()) {
                        this.f32223LlIILI = new IillIi(ILil.m1953LlLiLL(this.f32033LIL, 0, i + 1), (AbstractC3741ILl) this.f32223LlIILI.llI(), this.f32223LlIILI.mo605lIlii());
                    }
                }
                Lil lil2 = this.f32223LlIILI;
                c3742ilLlliI.f18607II = null;
                return lil2;
            } catch (AbortCompilation e) {
                e.updateContext(this, abstractC1188ili.Li().f18235Ill);
                throw e;
            }
        } catch (Throwable th) {
            c3742ilLlliI.f18607II = null;
            throw th;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        Annotation[][] annotationArr;
        int length;
        if (iL1Iii.Ii1I1LlI(this, c1187il) && (annotationArr = this.f18254I1l) != null) {
            int length2 = annotationArr.length;
            for (int i = 0; i < length2; i++) {
                Annotation[] annotationArr2 = this.f18254I1l[i];
                if (annotationArr2 == null) {
                    length = 0;
                } else {
                    length = annotationArr2.length;
                }
                for (int i2 = 0; i2 < length; i2++) {
                    this.f18254I1l[i][i2].iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.m14401(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference
    /* JADX INFO: renamed from: iL1丨1ll */
    public TypeReference mo14047iL11ll(int i, Annotation[][] annotationArr, boolean z) {
        iILLL1 iilll1 = new iILLL1(this.f32033LIL, l1L() + i, m14635IiL(i, annotationArr), this.f17878i1i);
        iilll1.f18254I1l = this.f18254I1l;
        iilll1.f18149lILiL |= this.f18149lILiL & 1048576;
        if (!z) {
            iilll1.f32062l11IL = i;
        }
        return iilll1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2) {
        Annotation[][] annotationArr;
        int length;
        if (iL1Iii.iiLIL(this, il2) && (annotationArr = this.f18254I1l) != null) {
            int length2 = annotationArr.length;
            for (int i = 0; i < length2; i++) {
                Annotation[] annotationArr2 = this.f18254I1l[i];
                if (annotationArr2 == null) {
                    length = 0;
                } else {
                    length = annotationArr2.length;
                }
                for (int i2 = 0; i2 < length; i2++) {
                    this.f18254I1l[i][i2].mo14048ii1(iL1Iii, il2);
                }
            }
        }
        iL1Iii.m1416iILiiLl(this, il2);
    }
}
