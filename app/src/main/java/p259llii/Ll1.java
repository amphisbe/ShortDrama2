package p259llii;

import java.util.HashSet;
import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL;
import p185lil.I1I;
import p185lil.IL11L;
import p185lil.iILLL1;

/* JADX INFO: renamed from: 丨llii丨.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ll1 extends AbstractC3813il {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f33843ILL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IiL[] f20144IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public l[] f20145Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f20146L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f20147iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f20148lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C3733ILl f20149lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f20150il;

    public Ll1(C3733ILl c3733ILl, AbstractC3813il abstractC3813il, int i) {
        this(c3733ILl, abstractC3813il, i, null);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC3813il mo16543L11I(L111 l111, int i) {
        if (!this.f20147iILLL1 && (l111 instanceof ILL)) {
            ILL ill = (ILL) l111;
            if (ill.mo14528iLI()) {
                if (l111.f32218ILiL > 0) {
                    this.f20147iILLL1 = true;
                }
                if (!(l111 instanceof I1I) && this.f20149lLi1LL.mo14089l() == 3) {
                    I1I i1i = new I1I();
                    i1i.f17818iI1II = new ILL[]{ill};
                    this.f20149lLi1LL.f31996ii1IlLLL = i1i;
                    return this;
                }
                C3733ILl c3733ILl = this.f20149lLi1LL;
                c3733ILl.f31996ii1IlLLL = ill;
                int i2 = l111.f32218ILiL;
                c3733ILl.f31997liliiL1 = i2;
                c3733ILl.f31992I1LI11 = i2;
                return this;
            }
        }
        return super.mo16543L11I(l111, i);
    }

    public Ll1(C3733ILl c3733ILl, AbstractC3813il abstractC3813il, int i, iILLL1 iilll1) {
        super(abstractC3813il, i, iilll1);
        this.f20149lLi1LL = c3733ILl;
        this.f20147iILLL1 = c3733ILl.f31996ii1IlLLL != null;
    }

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il Ilil(IL11L il11l, int i) {
        int i2;
        if (this.f20147iILLL1 || (il11l.f18149lILiL & 512) == 0 || ((i2 = this.f20149lLi1LL.f31997liliiL1) != 0 && il11l.f32219ilIlIiI > i2)) {
            return super.Ilil(il11l, i);
        }
        l[] lVarArr = this.f20145Ll1;
        if (lVarArr == null) {
            this.f20145Ll1 = new l[5];
            this.f20148lIiI = 0;
        } else {
            int i3 = this.f20148lIiI;
            if (i3 == lVarArr.length) {
                l[] lVarArr2 = new l[i3 * 2];
                this.f20145Ll1 = lVarArr2;
                System.arraycopy(lVarArr, 0, lVarArr2, 0, i3);
            }
        }
        l lVar = new l(il11l, this, i);
        l[] lVarArr3 = this.f20145Ll1;
        int i4 = this.f20148lIiI;
        this.f20148lIiI = i4 + 1;
        lVarArr3[i4] = lVar;
        return lVar;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: I丨iL */
    public AbstractC3813il mo16540IiL(I11li1 i11li1, int i) {
        return this.f33925Ilil > 0 ? this : super.mo16540IiL(i11li1, i);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo16541L111(int i, int i2) {
        C3733ILl c3733ILl = this.f20149lLi1LL;
        if (c3733ILl.f31997liliiL1 == 0) {
            c3733ILl.f31997liliiL1 = i2;
            c3733ILl.f31992I1LI11 = i2;
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨lLLL */
    public AbstractC3813il mo16544LlLLL(int i, int i2) {
        C3733ILl c3733ILl = this.f20149lLi1LL;
        int i3 = c3733ILl.f31997liliiL1;
        if (i3 == 0) {
            TypeReference typeReference = c3733ILl.f17850Ill;
            if (!(typeReference instanceof lLi1LL) && !(typeReference instanceof iILLL1)) {
                this.f33924ILil++;
                return null;
            }
            if (!this.f20147iILLL1) {
                this.f33924ILil++;
                return null;
            }
        }
        if (i3 == 0 && c3733ILl.mo14089l() == 3) {
            this.f33924ILil++;
            return null;
        }
        mo16541L111(i - 1, i2 - 1);
        return this.f33923IL1Iii.mo16544LlLLL(i, i2);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        mo16547(0, new HashSet());
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: ll丨L1ii */
    public IL1Iii mo16549llL1ii() {
        return this.f20149lLi1LL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        StringBuffer stringBuffer = new StringBuffer(I11li1(i));
        stringBuffer.append("Recovered field:\n");
        int i2 = i + 1;
        this.f20149lLi1LL.LLL(i2, stringBuffer);
        if (this.f20144IiL != null) {
            for (int i3 = 0; i3 < this.f20146L11I; i3++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20144IiL[i3].mo16504lL(i2));
            }
        }
        if (this.f20145Ll1 != null) {
            for (int i4 = 0; i4 < this.f20148lIiI; i4++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20145Ll1[i4].mo16504lL(i2));
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨丨 */
    public C3733ILl mo16547(int i, Set set) {
        p185lil.lLi1LL lli1ll;
        int i2;
        IL11L il11lM16918IIi;
        int i3 = this.f20150il;
        if (i3 != 0) {
            C3733ILl c3733ILl = this.f20149lLi1LL;
            c3733ILl.f17849I1l = i3 | c3733ILl.f17849I1l;
            int i4 = this.f33843ILL;
            if (i4 < c3733ILl.f31993LIIiL) {
                c3733ILl.f31993LIIiL = i4;
            }
        }
        int i5 = this.f20146L11I;
        if (i5 > 0) {
            Annotation[] annotationArr = this.f20149lLi1LL.f31994LIL;
            int length = annotationArr == null ? 0 : annotationArr.length;
            Annotation[] annotationArr2 = new Annotation[length + i5];
            if (length > 0) {
                System.arraycopy(annotationArr, 0, annotationArr2, i5, length);
            }
            for (int i6 = 0; i6 < this.f20146L11I; i6++) {
                annotationArr2[i6] = this.f20144IiL[i6].llI();
            }
            C3733ILl c3733ILl2 = this.f20149lLi1LL;
            c3733ILl2.f31994LIL = annotationArr2;
            int i7 = this.f20144IiL[0].f20047Ll1.f32219ilIlIiI;
            if (i7 < c3733ILl2.f31993LIIiL) {
                c3733ILl2.f31993LIIiL = i7;
            }
        }
        if (this.f20145Ll1 != null) {
            C3733ILl c3733ILl3 = this.f20149lLi1LL;
            if (c3733ILl3.f31996ii1IlLLL == null) {
                if (this.f20148lIiI > 1) {
                    lli1ll = new p185lil.lLi1LL();
                    lli1ll.f17944I1l = new ILL[this.f20148lIiI];
                } else {
                    lli1ll = null;
                }
                p185lil.lLi1LL lli1ll2 = lli1ll;
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    i2 = this.f20148lIiI;
                    if (i8 >= i2) {
                        break;
                    }
                    l lVar = this.f20145Ll1[i8];
                    IL11L il11l = lVar.f20267IiL;
                    if (il11l.f17835lilIL == 0) {
                        int i10 = this.f20149lLi1LL.f31997liliiL1;
                        il11l.f17835lilIL = i10;
                        il11l.f17839II = i10;
                    }
                    if (lVar.f33931iIi1 && (il11lM16918IIi = lVar.m16918IIi(i + 1, set)) != null) {
                        if (this.f20148lIiI > 1) {
                            if (i9 == 0) {
                                this.f20149lLi1LL.f31996ii1IlLLL = lli1ll2;
                            }
                            lli1ll2.f17944I1l[i9] = il11lM16918IIi.f31981lili;
                            i9++;
                        } else {
                            this.f20149lLi1LL.f31996ii1IlLLL = il11lM16918IIi.f31981lili;
                        }
                        int i11 = il11lM16918IIi.f17835lilIL;
                        C3733ILl c3733ILl4 = this.f20149lLi1LL;
                        if (i11 > c3733ILl4.f31997liliiL1) {
                            c3733ILl4.f31997liliiL1 = i11;
                            c3733ILl4.f31992I1LI11 = i11;
                        }
                    }
                    i8++;
                }
                if (i2 > 0) {
                    this.f20149lLi1LL.f18149lILiL |= 2;
                    if (lli1ll2 != null) {
                        l[] lVarArr = this.f20145Ll1;
                        lli1ll2.f32219ilIlIiI = lVarArr[0].f20267IiL.f32219ilIlIiI;
                        lli1ll2.f32218ILiL = lVarArr[i2 - 1].f20267IiL.f32218ILiL;
                    }
                }
            } else if (c3733ILl3.mo14089l() == 3) {
                for (int i12 = 0; i12 < this.f20148lIiI; i12++) {
                    l lVar2 = this.f20145Ll1[i12];
                    IL11L il11l2 = lVar2.f20267IiL;
                    if (il11l2.f17835lilIL == 0) {
                        int i13 = this.f20149lLi1LL.f31997liliiL1;
                        il11l2.f17835lilIL = i13;
                        il11l2.f17839II = i13;
                    }
                    lVar2.m16918IIi(i, set);
                }
            }
        }
        return this.f20149lLi1LL;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m16611LLlI1(IiL[] iiLArr, int i, int i2, int i3) {
        if (i > 0) {
            Annotation[] annotationArr = this.f20149lLi1LL.f31994LIL;
            if (annotationArr != null) {
                this.f20144IiL = new IiL[i];
                this.f20146L11I = 0;
                for (int i4 = 0; i4 < i; i4++) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= annotationArr.length) {
                            IiL[] iiLArr2 = this.f20144IiL;
                            int i6 = this.f20146L11I;
                            this.f20146L11I = i6 + 1;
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
                this.f20144IiL = iiLArr;
                this.f20146L11I = i;
            }
        }
        if (i2 != 0) {
            this.f20150il = i2;
            this.f33843ILL = i3;
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public AbstractC3813il mo165481(int i, int i2) {
        int i3 = this.f33924ILil;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f33924ILil = i4;
            if (i4 == 0) {
                if (this.f20149lLi1LL.mo14089l() == 3) {
                    LL1IL(i2);
                    return this.f33923IL1Iii;
                }
                if (this.f20149lLi1LL.f31997liliiL1 > 0) {
                    this.f20147iILLL1 = true;
                    return this;
                }
            }
        } else {
            if (i3 == 0) {
                this.f20147iILLL1 = true;
                LL1IL(i2 - 1);
            }
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            if (abstractC3813il != null) {
                return abstractC3813il.mo165481(i, i2);
            }
        }
        return this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: iI丨LLL1 */
    public AbstractC3813il mo16545iILLL1(C3733ILl c3733ILl, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        C3733ILl c3733ILl2 = this.f20149lLi1LL;
        int i2 = c3733ILl2.f31993LIIiL;
        int i3 = c3733ILl.f31993LIIiL;
        if (i2 == i3) {
            ILL ill = c3733ILl2.f31996ii1IlLLL;
            if (ill != null) {
                LL1IL(ill.f32218ILiL);
            } else {
                LL1IL(c3733ILl2.f32218ILiL);
            }
        } else {
            LL1IL(iIi1(i3 - 1));
        }
        return this.f33923IL1Iii.mo16545iILLL1(c3733ILl, i);
    }
}
