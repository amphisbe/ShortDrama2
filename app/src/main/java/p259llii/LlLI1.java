package p259llii;

import LlIII.llI;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p185lil.C3706ILl;
import p185lil.C3714ili;
import p185lil.IL11L;
import p185lil.LL1IL;
import p185lil.iiIIi11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LlLI1 extends AbstractC3813il {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public l[] f33840ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f20134ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f20135IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f33841Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f33842LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f20136Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f20137L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IiL[] f20138iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public L11I f20139lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f20140lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public IiL[] f20141llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil f20142lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f20143il;

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il IL1Iii(C3706ILl c3706ILl, int i) {
        return m16610LLlI1(c3706ILl, i, false);
    }

    @Override // p259llii.AbstractC3813il
    public void iIlLiL() {
        this.f20141llL1ii = null;
        this.f20140lIlii = 0;
        this.f33841Lil = 0;
        this.f33842LlLI1 = -1;
    }

    @Override // p259llii.AbstractC3813il
    public void llliI(int i) {
        this.f33922I1I = true;
        this.f20142lLi1LL.f32232l1LIiIl = i;
    }

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il Ilil(IL11L il11l, int i) {
        int i2 = this.f20142lLi1LL.f32229LlIILI;
        if (i2 != 0 && il11l.f17830ILi > i2) {
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            if (abstractC3813il != null) {
                return abstractC3813il.Ilil(il11l, i);
            }
        } else {
            if ((il11l.f18149lILiL & 256) != 0 || m16916lIlii().f202231 || m16916lIlii().f20212iILiiLl) {
                if (this.f20139lIiI == null) {
                    C3706ILl c3706ILl = new C3706ILl(0);
                    c3706ILl.f32219ilIlIiI = this.f20142lLi1LL.f32232l1LIiIl;
                    IL1Iii(c3706ILl, 1);
                }
                this.f20139lIiI.m16617iILLl(this.f20141llL1ii, this.f20140lIlii, this.f33841Lil, this.f33842LlLI1);
                iIlLiL();
                return this.f20139lIiI.m16618(il11l, i, true);
            }
            int iLi1l = IL11L.Li1l(il11l.f31968I1LI11);
            if (iLi1l != 2 && iLi1l != 4) {
                l[] lVarArr = this.f33840ILL;
                if (lVarArr == null) {
                    this.f33840ILL = new l[5];
                    this.f20136Ll1 = 0;
                } else {
                    int i3 = this.f20136Ll1;
                    if (i3 == lVarArr.length) {
                        l[] lVarArr2 = new l[i3 * 2];
                        this.f33840ILL = lVarArr2;
                        System.arraycopy(lVarArr, 0, lVarArr2, 0, i3);
                    }
                }
                l lVar = new l(il11l, this, i);
                l[] lVarArr3 = this.f33840ILL;
                int i4 = this.f20136Ll1;
                this.f20136Ll1 = i4 + 1;
                lVarArr3[i4] = lVar;
                int i5 = this.f20140lIlii;
                if (i5 > 0) {
                    lVar.m16920l1IIi1(this.f20141llL1ii, i5, this.f33841Lil, this.f33842LlLI1);
                }
                iIlLiL();
                if (!this.f33922I1I) {
                    this.f33922I1I = true;
                    this.f33924ILil++;
                }
                return lVar;
            }
            iIlLiL();
            LL1IL(iIi1(il11l.f17830ILi - 1));
            AbstractC3813il abstractC3813il2 = this.f33923IL1Iii;
            if (abstractC3813il2 != null) {
                return abstractC3813il2.Ilil(il11l, i);
            }
        }
        return this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo16541L111(int i, int i2) {
        if (this.f20142lLi1LL.f32229LlIILI == 0) {
            if (m16916lIlii().f33890ill1LI1l < i2) {
                ILil iLil = this.f20142lLi1LL;
                iLil.f32229LlIILI = i2;
                iLil.f18155lIliI = i - 1;
            } else {
                this.f20142lLi1LL.f32229LlIILI = m16916lIlii().f33863I1IILIIL;
                this.f20142lLi1LL.f18155lIliI = m16916lIlii().f33891l1Lll;
            }
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo16542Ll1(int i, int i2) {
        this.f33841Lil = i | this.f33841Lil;
        if (this.f33842LlLI1 < 0) {
            this.f33842LlLI1 = i2;
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public ILil m16607L1l(int i, Set set) {
        int i2 = this.f20137L11I;
        if (i2 != 0) {
            ILil iLil = this.f20142lLi1LL;
            iLil.f32230ii1IlLLL = i2 | iLil.f32230ii1IlLLL;
            int i3 = this.f20143il;
            if (i3 < iLil.f32226LIIiL) {
                iLil.f32226LIIiL = i3;
            }
        }
        int i4 = this.f20135IiL;
        if (i4 > 0) {
            Annotation[] annotationArr = this.f20142lLi1LL.f18150I1l;
            int length = annotationArr == null ? 0 : annotationArr.length;
            Annotation[] annotationArr2 = new Annotation[length + i4];
            if (length > 0) {
                System.arraycopy(annotationArr, 0, annotationArr2, i4, length);
            }
            for (int i5 = 0; i5 < this.f20135IiL; i5++) {
                annotationArr2[i5] = this.f20138iILLL1[i5].llI();
            }
            ILil iLil2 = this.f20142lLi1LL;
            iLil2.f18150I1l = annotationArr2;
            int i6 = this.f20138iILLL1[0].f20047Ll1.f32219ilIlIiI;
            if (i6 < iLil2.f32226LIIiL) {
                iLil2.f32226LIIiL = i6;
            }
        }
        L11I l11i = this.f20139lIiI;
        if (l11i != null) {
            C3706ILl c3706ILlM16613LIll = l11i.m16613LIll(i, set);
            if (c3706ILlM16613LIll != null) {
                ILil iLil3 = this.f20142lLi1LL;
                iLil3.f18152Ill = c3706ILlM16613LIll.f31998I1LI11;
                if (iLil3.f32229LlIILI == 0) {
                    int i7 = c3706ILlM16613LIll.f32218ILiL;
                    iLil3.f32229LlIILI = i7;
                    iLil3.f18155lIliI = i7;
                }
                if (iLil3.mo14544i11LL()) {
                    ILil iLil4 = this.f20142lLi1LL;
                    C3735il c3735il = (C3735il) iLil4;
                    L111[] l111Arr = iLil4.f18152Ill;
                    if (l111Arr != null) {
                        L111 l111 = l111Arr[0];
                        if (l111 instanceof LL1IL) {
                            c3735il.f18295lilIL = (LL1IL) l111;
                            int length2 = l111Arr.length - 1;
                            L111[] l111Arr2 = new L111[length2];
                            iLil4.f18152Ill = l111Arr2;
                            System.arraycopy(l111Arr, 1, l111Arr2, 0, length2);
                        }
                    }
                    if (c3735il.f18295lilIL == null) {
                        c3735il.f18295lilIL = C3714ili.m14199iIL();
                    }
                }
            }
        } else {
            ILil iLil5 = this.f20142lLi1LL;
            if (iLil5.f32229LlIILI == 0) {
                int i8 = iLil5.f32218ILiL;
                int i9 = i8 + 1;
                int i10 = iLil5.f32232l1LIiIl;
                if (i9 == i10) {
                    iLil5.f32229LlIILI = i8;
                    iLil5.f32232l1LIiIl = i8;
                    iLil5.f18155lIliI = i8;
                } else {
                    iLil5.f32229LlIILI = i10;
                    iLil5.f18155lIliI = i10;
                }
            }
        }
        if (this.f20136Ll1 > 0) {
            this.f20142lLi1LL.f18149lILiL |= 2;
        }
        return this.f20142lLi1LL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨lLLL */
    public AbstractC3813il mo16544LlLLL(int i, int i2) {
        int i3;
        if (this.f33924ILil == 0 && (i3 = m16916lIlii().f20221lliiI1) != -1 && i3 != 122) {
            this.f33922I1I = true;
            this.f33924ILil = 1;
        }
        return super.mo16544LlLLL(i, i2);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m16608l1IIi1() {
        ILil iLil = this.f20142lLi1LL;
        return iLil.f32232l1LIiIl == iLil.f32218ILiL + 1;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        m16607L1l(0, new HashSet());
    }

    public void llI(IiL[] iiLArr, int i, int i2, int i3) {
        if (i > 0) {
            Annotation[] annotationArr = this.f20142lLi1LL.f18150I1l;
            if (annotationArr != null) {
                this.f20138iILLL1 = new IiL[i];
                this.f20135IiL = 0;
                for (int i4 = 0; i4 < i; i4++) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= annotationArr.length) {
                            IiL[] iiLArr2 = this.f20138iILLL1;
                            int i6 = this.f20135IiL;
                            this.f20135IiL = i6 + 1;
                            iiLArr2[i6] = iiLArr[i4];
                            break;
                        }
                        if (iiLArr[i4].f20047Ll1 == annotationArr[i5]) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            } else {
                this.f20138iILLL1 = iiLArr;
                this.f20135IiL = i;
            }
        }
        if (i2 != 0) {
            this.f20137L11I = i2;
            this.f20143il = i3;
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: ll丨L1ii */
    public IL1Iii mo16549llL1ii() {
        return this.f20142lLi1LL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨il */
    public AbstractC3813il mo16546il(int i, int i2, int i3, int i4) {
        IiL[] iiLArr = this.f20141llL1ii;
        if (iiLArr == null) {
            this.f20141llL1ii = new IiL[5];
            this.f20140lIlii = 0;
        } else {
            int i5 = this.f20140lIlii;
            if (i5 == iiLArr.length) {
                IiL[] iiLArr2 = new IiL[i5 * 2];
                this.f20141llL1ii = iiLArr2;
                System.arraycopy(iiLArr, 0, iiLArr2, 0, i5);
            }
        }
        IiL iiL = new IiL(i, i2, i3, this, i4);
        IiL[] iiLArr3 = this.f20141llL1ii;
        int i6 = this.f20140lIlii;
        this.f20140lIlii = i6 + 1;
        iiLArr3[i6] = iiL;
        return iiL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        StringBuffer stringBuffer = new StringBuffer(I11li1(i));
        stringBuffer.append("Recovered method:\n");
        int i2 = i + 1;
        this.f20142lLi1LL.LLL(i2, stringBuffer);
        if (this.f20138iILLL1 != null) {
            for (int i3 = 0; i3 < this.f20135IiL; i3++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20138iILLL1[i3].mo16504lL(i2));
            }
        }
        if (this.f33840ILL != null) {
            for (int i4 = 0; i4 < this.f20136Ll1; i4++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f33840ILL[i4].mo16504lL(i2));
            }
        }
        if (this.f20139lIiI != null) {
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            stringBuffer.append(this.f20139lIiI.mo16504lL(i2));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m16609(iILLl[] iilllArr, int i) {
        if (this.f20142lLi1LL.f32230ii1IlLLL != 0) {
            return;
        }
        int i2 = iilllArr[iilllArr.length - 1].f32218ILiL;
        iILLL1 iilll1M16916lIlii = m16916lIlii();
        L111 l111 = iilll1M16916lIlii.f33865IL1Iii;
        if (llI.Lil(this.f20142lLi1LL.f32226LIIiL, l111.f20085L1l, 0, l111.f20103iILLl) != llI.Lil(i2, l111.f20085L1l, 0, l111.f20103iILLl)) {
            return;
        }
        int i3 = iilll1M16916lIlii.f33884i1;
        if (i3 <= i2 || i3 >= this.f20142lLi1LL.f32226LIIiL) {
            ILil iLil = this.f20142lLi1LL;
            if (iLil instanceof llliI) {
                ((llliI) iLil).f18288ILlLl = iilllArr;
                iLil.f32226LIIiL = i;
            } else if (iLil instanceof C3735il) {
                ((C3735il) iLil).f18296ILlLl = iilllArr;
                iLil.f32226LIIiL = i;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public AbstractC3813il m16610LLlI1(C3706ILl c3706ILl, int i, boolean z) {
        int i2 = this.f20142lLi1LL.f32229LlIILI;
        if (i2 <= 0 || c3706ILl.f32219ilIlIiI <= i2) {
            if (!this.f33922I1I && !z) {
                this.f33922I1I = true;
                this.f33924ILil++;
            }
            L11I l11i = this.f20139lIiI;
            if (l11i != null) {
                l11i.ILL(new L11I(c3706ILl, this, i));
            } else {
                this.f20139lIiI = new L11I(c3706ILl, this, i);
            }
            if (c3706ILl.f32218ILiL == 0) {
                return this.f20139lIiI;
            }
        } else {
            iIlLiL();
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            if (abstractC3813il != null) {
                return abstractC3813il.IL1Iii(c3706ILl, i);
            }
        }
        return this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public AbstractC3813il mo165481(int i, int i2) {
        AbstractC3813il abstractC3813il;
        if (this.f20142lLi1LL.ill1LI1l()) {
            mo16541L111(i, i2);
            return (this.f33922I1I || (abstractC3813il = this.f33923IL1Iii) == null) ? this : abstractC3813il.mo165481(i, i2);
        }
        AbstractC3813il abstractC3813il2 = this.f33923IL1Iii;
        if (abstractC3813il2 == null || !(abstractC3813il2 instanceof l) || IL11L.Li1l(((l) abstractC3813il2).f20267IiL.f31968I1LI11) != 2 || this.f33922I1I) {
            return super.mo165481(i, i2);
        }
        int i3 = i - 1;
        mo16541L111(i3, i3);
        return this.f33923IL1Iii.mo165481(i, i2);
    }

    public LlLI1(ILil iLil, AbstractC3813il abstractC3813il, int i, iILLL1 iilll1) {
        super(abstractC3813il, i, iilll1);
        this.f20134ILl = true;
        this.f33842LlLI1 = -1;
        this.f20142lLi1LL = iLil;
        boolean zM16608l1IIi1 = m16608l1IIi1();
        this.f33922I1I = !zM16608l1IIi1;
        if (!zM16608l1IIi1) {
            this.f33924ILil++;
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: I丨iL */
    public AbstractC3813il mo16540IiL(I11li1 i11li1, int i) {
        iIlLiL();
        int i2 = this.f20142lLi1LL.f32229LlIILI;
        if (i2 != 0 && i11li1.f31993LIIiL > i2) {
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            if (abstractC3813il == null) {
                return this;
            }
            return abstractC3813il.mo16540IiL(i11li1, i);
        }
        L11I l11i = this.f20139lIiI;
        if (l11i == null) {
            C3706ILl c3706ILl = new C3706ILl(0);
            c3706ILl.f32219ilIlIiI = this.f20142lLi1LL.f32232l1LIiIl;
            AbstractC3813il abstractC3813ilM16610LLlI1 = m16610LLlI1(c3706ILl, 1, i11li1.iIlL1());
            if (this.f33924ILil > 0) {
                for (int i3 = 0; i3 < this.f33924ILil - 1; i3++) {
                    abstractC3813ilM16610LLlI1 = abstractC3813ilM16610LLlI1.IL1Iii(new C3706ILl(0), 1);
                }
                this.f33924ILil = 1;
            }
            return abstractC3813ilM16610LLlI1.mo16540IiL(i11li1, i);
        }
        return l11i.llI(i11li1, i, true);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC3813il mo16543L11I(L111 l111, int i) {
        iIlLiL();
        int i2 = this.f20142lLi1LL.f32229LlIILI;
        if (i2 != 0 && l111.f32219ilIlIiI > i2) {
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            if (abstractC3813il == null) {
                return this;
            }
            return abstractC3813il.mo16543L11I(l111, i);
        }
        L11I l11i = this.f20139lIiI;
        if (l11i == null) {
            C3706ILl c3706ILl = new C3706ILl(0);
            c3706ILl.f32219ilIlIiI = this.f20142lLi1LL.f32232l1LIiIl;
            AbstractC3813il abstractC3813ilIL1Iii = IL1Iii(c3706ILl, 1);
            if (this.f33924ILil > 0) {
                for (int i3 = 0; i3 < this.f33924ILil - 1; i3++) {
                    abstractC3813ilIL1Iii = abstractC3813ilIL1Iii.IL1Iii(new C3706ILl(0), 1);
                }
                this.f33924ILil = 1;
            }
            return abstractC3813ilIL1Iii.mo16543L11I(l111, i);
        }
        return l11i.m16615l1IIi1(l111, i, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: iI丨LLL1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p259llii.AbstractC3813il mo16545iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl r4, int r5) {
        /*
            r3 = this;
            r3.iIlLiL()
            int r0 = r4.f17849I1l
            r0 = r0 & (-17)
            r1 = 1
            if (r0 != 0) goto L45
            org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference r0 = r4.f17850Ill
            if (r0 == 0) goto L45
            char[][] r0 = r0.lILIlI()
            int r2 = r0.length
            if (r2 != r1) goto L25
            r2 = 0
            r0 = r0[r2]
            Il1iLLi.LIIl丨丨L r2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1
            char[] r2 = r2.mo550LIIlL()
            boolean r0 = p046LIIi.ILil.I11li1(r0, r2)
            if (r0 == 0) goto L25
            goto L45
        L25:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil r0 = r3.f20142lLi1LL
            int r0 = r0.f32229LlIILI
            if (r0 <= 0) goto L39
            int r2 = r4.f31993LIIiL
            if (r2 <= r0) goto L39
            丨llii丨.丨il r0 = r3.f33923IL1Iii
            if (r0 != 0) goto L34
            goto L49
        L34:
            丨llii丨.丨il r4 = r0.mo16545iILLL1(r4, r5)
            return r4
        L39:
            boolean r4 = r3.f33922I1I
            if (r4 != 0) goto L49
            r3.f33922I1I = r1
            int r4 = r3.f33924ILil
            int r4 = r4 + r1
            r3.f33924ILil = r4
            return r3
        L45:
            丨llii丨.丨il r0 = r3.f33923IL1Iii
            if (r0 != 0) goto L4a
        L49:
            return r3
        L4a:
            int r0 = r4.f31993LIIiL
            int r0 = r0 - r1
            int r0 = r3.iIi1(r0)
            r3.LL1IL(r0)
            丨llii丨.丨il r0 = r3.f33923IL1Iii
            丨llii丨.丨il r4 = r0.mo16545iILLL1(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.LlLI1.mo16545iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL丨丨l, int):丨llii丨.丨il");
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨l丨 */
    public void mo16550l() {
        iILLL1 iilll1M16916lIlii;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        if (m16608l1IIi1() && this.f33923IL1Iii != null && (i = (iilll1M16916lIlii = m16916lIlii()).f20200iI1iI) > 0 && (i2 = iilll1M16916lIlii.f33862I1I) > 0) {
            int i5 = this.f20142lLi1LL.f32218ILiL;
            int i6 = iilll1M16916lIlii.f20222li11;
            if (i5 == i6) {
                int i7 = iilll1M16916lIlii.f20185IL[i2];
                int i8 = iilll1M16916lIlii.f33869Ilil - i7;
                if (i8 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (!(iilll1M16916lIlii.f20220lLi1LL[i8] instanceof ILil)) {
                        z3 = false;
                    }
                    int i9 = i7 + 1;
                    for (int i10 = 1; i10 < i9; i10++) {
                        if (!(iilll1M16916lIlii.f20220lLi1LL[i8 + i10] instanceof TypeReference)) {
                            z3 = false;
                        }
                    }
                }
                if (z3) {
                    iilll1M16916lIlii.m16858lI();
                    return;
                } else {
                    iilll1M16916lIlii.f20200iI1iI = 0;
                    return;
                }
            }
            int i11 = iilll1M16916lIlii.f33868ILil;
            if (i11 == 23 || i11 == 25) {
                int[] iArr = iilll1M16916lIlii.f20185IL;
                iArr[i2] = iArr[i2] - 1;
                iilll1M16916lIlii.f33869Ilil--;
                iilll1M16916lIlii.f20200iI1iI = i - 1;
                iilll1M16916lIlii.f33868ILil = 0;
            }
            int i12 = iilll1M16916lIlii.f20185IL[i2];
            int i13 = (iilll1M16916lIlii.f33869Ilil - i12) + 1;
            if (i6 < iilll1M16916lIlii.f20181ILLIi) {
                z = true;
            } else {
                z = false;
            }
            iiIIi11[] iiiii11Arr = null;
            while (i12 > 0) {
                IL1Iii[] iL1IiiArr = iilll1M16916lIlii.f20220lLi1LL;
                if (!(iL1IiiArr[iilll1M16916lIlii.f33869Ilil] instanceof iiIIi11)) {
                    break;
                }
                iiiii11Arr = new iiIIi11[i12];
                System.arraycopy(iL1IiiArr, i13, iiiii11Arr, 0, i12);
                int i14 = iilll1M16916lIlii.f33862I1I - 1;
                iilll1M16916lIlii.f33862I1I = i14;
                int i15 = iilll1M16916lIlii.f33869Ilil - i12;
                iilll1M16916lIlii.f33869Ilil = i15;
                i12 = iilll1M16916lIlii.f20185IL[i14];
                i13 = (i15 - i12) + 1;
                z = true;
            }
            int i16 = 0;
            while (true) {
                if (i16 >= i12) {
                    break;
                }
                i4 = i13 + i16;
                IL1Iii iL1Iii = iilll1M16916lIlii.f20220lLi1LL[i4];
                if (iL1Iii instanceof I1I) {
                    I1I i1i = (I1I) iL1Iii;
                    char[][] cArrLILIlI = i1i.f17850Ill.lILIlI();
                    if ((i1i.f17849I1l & (-17)) != 0 || (cArrLILIlI.length == 1 && p046LIIi.ILil.I11li1(cArrLILIlI[0], Lil.f18419Il1Ll1.mo550LIIlL()))) {
                        break;
                    }
                    if (z) {
                        iilll1M16916lIlii.f20222li11 = i1i.f32218ILiL + 1;
                    }
                    i16++;
                } else {
                    iilll1M16916lIlii.f20185IL[iilll1M16916lIlii.f33862I1I] = i16;
                    iilll1M16916lIlii.f33869Ilil = i4 - 1;
                    iilll1M16916lIlii.f20200iI1iI = i16;
                    iilll1M16916lIlii.f33868ILil = 0;
                    break;
                }
            }
            iilll1M16916lIlii.f20185IL[iilll1M16916lIlii.f33862I1I] = i16;
            iilll1M16916lIlii.f33869Ilil = i4 - 1;
            iilll1M16916lIlii.f20200iI1iI = i16;
            iilll1M16916lIlii.f33868ILil = 0;
            if (iilll1M16916lIlii.f20200iI1iI > 0 && (i3 = iilll1M16916lIlii.f33862I1I) > 0) {
                int i17 = iilll1M16916lIlii.f20185IL[i3];
                int i18 = iilll1M16916lIlii.f33869Ilil - i17;
                if (i18 >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (!(iilll1M16916lIlii.f20220lLi1LL[i18] instanceof ILil)) {
                        z2 = false;
                    }
                    int i19 = i17 + 1;
                    for (int i20 = 1; i20 < i19; i20++) {
                        if (!(iilll1M16916lIlii.f20220lLi1LL[i18 + i20] instanceof I1I)) {
                            z2 = false;
                        }
                    }
                }
                if (z2) {
                    iilll1M16916lIlii.II();
                    if (iilll1M16916lIlii.f20186IiL == this) {
                        ILil iLil = this.f20142lLi1LL;
                        I1I[] i1iArr = iLil.f32227LIL;
                        if (i1iArr != null) {
                            iLil.f32218ILiL = i1iArr[i1iArr.length - 1].f32218ILiL;
                        } else {
                            iLil.f32218ILiL = iLil.f18154iI1II.f32218ILiL;
                        }
                        int i21 = iLil.f32218ILiL + 1;
                        iLil.f32232l1LIiIl = i21;
                        iilll1M16916lIlii.f20187L11 = i21;
                    }
                }
            }
            if (iiiii11Arr != null) {
                System.arraycopy(iiiii11Arr, 0, iilll1M16916lIlii.f20220lLi1LL, iilll1M16916lIlii.f33869Ilil + 1, iiiii11Arr.length);
                iilll1M16916lIlii.f33869Ilil += iiiii11Arr.length;
                int[] iArr2 = iilll1M16916lIlii.f20185IL;
                int i22 = iilll1M16916lIlii.f33862I1I + 1;
                iilll1M16916lIlii.f33862I1I = i22;
                iArr2[i22] = iiiii11Arr.length;
            }
        }
    }
}
