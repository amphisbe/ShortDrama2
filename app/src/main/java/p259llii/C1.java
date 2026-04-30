package p259llii;

import java.util.HashSet;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import p185lil.C3706ILl;
import p185lil.IIi;
import p185lil.IL11L;
import p185lil.L1iI1;
import p185lil.LIll;

/* JADX INFO: renamed from: 丨llii丨.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C1 extends AbstractC3813il {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f33939ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IiL[] f20287ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f20288IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f33940Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f20289Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public llL1ii f20290L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public lIiI[] f20291iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f20292lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L11I f20293lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public l[] f20294il;

    public C1(L11I l11i, int i, iILLL1 iilll1) {
        super(null, i, iilll1);
        this.f20292lIiI = -1;
        this.f20293lLi1LL = l11i;
    }

    @Override // p259llii.AbstractC3813il
    public void iIlLiL() {
        this.f20287ILl = null;
        this.f33940Lil = 0;
        this.f20289Ll1 = 0;
        this.f20292lIiI = -1;
    }

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il I1I(L1iI1 l1iI1, int i) {
        llL1ii lll1ii = new llL1ii(l1iI1, this, i);
        this.f20290L11I = lll1ii;
        return lll1ii;
    }

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il Ilil(IL11L il11l, int i) {
        int i2;
        if ((il11l.f18149lILiL & 512) != 0 && (i2 = this.f33939ILL) > 0) {
            l lVar = this.f20294il[i2 - 1];
            lVar.f33932iIlLiL = 0;
            IL11L il11l2 = lVar.f20267IiL;
            il11l2.f17839II = 0;
            il11l2.f17835lilIL = 0;
            lVar.f33924ILil++;
            iIlLiL();
            return lVar.Ilil(il11l, i);
        }
        l[] lVarArr = this.f20294il;
        if (lVarArr == null) {
            this.f20294il = new l[5];
            this.f33939ILL = 0;
        } else {
            int i3 = this.f33939ILL;
            if (i3 == lVarArr.length) {
                l[] lVarArr2 = new l[i3 * 2];
                this.f20294il = lVarArr2;
                System.arraycopy(lVarArr, 0, lVarArr2, 0, i3);
            }
        }
        l lVar2 = new l(il11l, this, i);
        l[] lVarArr3 = this.f20294il;
        int i4 = this.f33939ILL;
        this.f33939ILL = i4 + 1;
        lVarArr3[i4] = lVar2;
        int i5 = this.f33940Lil;
        if (i5 > 0) {
            lVar2.m16920l1IIi1(this.f20287ILl, i5, this.f20289Ll1, this.f20292lIiI);
        }
        iIlLiL();
        return il11l.f17835lilIL == 0 ? lVar2 : this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo16541L111(int i, int i2) {
        L11I l11i = this.f20293lLi1LL;
        if (l11i.f32218ILiL == 0) {
            l11i.f32218ILiL = i2;
        }
    }

    @Override // p259llii.AbstractC3813il
    public int LlLI1() {
        int i;
        int i2 = this.f33939ILL;
        if (i2 <= 0 || -1 >= (i = this.f20294il[i2 - 1].f20267IiL.f17830ILi) || i == 0) {
            return -1;
        }
        return i;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo16542Ll1(int i, int i2) {
        this.f20289Ll1 = i | this.f20289Ll1;
        if (this.f20292lIiI < 0) {
            this.f20292lIiI = i2;
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: iI丨LLL1 */
    public AbstractC3813il mo16545iILLL1(C3733ILl c3733ILl, int i) {
        int i2 = this.f33939ILL;
        if (i2 <= 0) {
            return this;
        }
        l lVar = this.f20294il[i2 - 1];
        lVar.f33932iIlLiL = 0;
        IL11L il11l = lVar.f20267IiL;
        il11l.f17835lilIL = 0;
        il11l.f17839II = 0;
        iIlLiL();
        return lVar.mo16545iILLL1(c3733ILl, i);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: ll丨L1ii */
    public IL1Iii mo16549llL1ii() {
        return this.f20293lLi1LL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: l丨Li1LL */
    public AbstractC3813il mo16616lLi1LL(ILil iLil, int i) {
        int i2 = this.f33939ILL;
        if (i2 <= 0) {
            return this;
        }
        l lVar = this.f20294il[i2 - 1];
        int i3 = lVar.f33932iIlLiL;
        IL11L il11l = lVar.f20267IiL;
        int i4 = il11l.f17839II;
        lVar.f33932iIlLiL = 0;
        il11l.f17835lilIL = 0;
        il11l.f17839II = 0;
        int iLi1l = IL11L.Li1l(il11l.f31968I1LI11);
        if (i3 > 0 && i3 < i4 && iLi1l != 2 && iLi1l != 4) {
            C3706ILl c3706ILl = new C3706ILl(0);
            c3706ILl.f32218ILiL = i4;
            c3706ILl.f32219ilIlIiI = i4;
            LIll lIll = new LIll(c3706ILl, 0);
            lIll.f17880ILi = i4;
            lIll.f17881lilIL = i4;
            lIll.f31993LIIiL = i4;
            lIll.f31997liliiL1 = i4;
            lIll.f32219ilIlIiI = i4;
            lIll.f32218ILiL = i4;
            lVar.mo16545iILLL1(lIll, i);
        }
        iIlLiL();
        return lVar.mo16616lLi1LL(iLil, i);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨il */
    public AbstractC3813il mo16546il(int i, int i2, int i3, int i4) {
        IiL[] iiLArr = this.f20287ILl;
        if (iiLArr == null) {
            this.f20287ILl = new IiL[5];
            this.f33940Lil = 0;
        } else {
            int i5 = this.f33940Lil;
            if (i5 == iiLArr.length) {
                IiL[] iiLArr2 = new IiL[i5 * 2];
                this.f20287ILl = iiLArr2;
                System.arraycopy(iiLArr, 0, iiLArr2, 0, i5);
            }
        }
        IiL iiL = new IiL(i, i2, i3, this, i4);
        IiL[] iiLArr3 = this.f20287ILl;
        int i6 = this.f33940Lil;
        this.f33940Lil = i6 + 1;
        iiLArr3[i6] = iiL;
        return iiL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        StringBuffer stringBuffer = new StringBuffer(I11li1(i));
        stringBuffer.append("Recovered unit: [\n");
        int i2 = i + 1;
        this.f20293lLi1LL.LLL(i2, stringBuffer);
        stringBuffer.append(I11li1(i2));
        stringBuffer.append("]");
        if (this.f20291iILLL1 != null) {
            for (int i3 = 0; i3 < this.f20288IiL; i3++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20291iILLL1[i3].mo16504lL(i2));
            }
        }
        if (this.f20294il != null) {
            for (int i4 = 0; i4 < this.f33939ILL; i4++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20294il[i4].mo16504lL(i2));
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public L11I m16944LLlI1() {
        int i;
        int i2 = this.f20288IiL;
        if (i2 > 0) {
            IIi[] iIiArr = new IIi[i2];
            for (int i3 = 0; i3 < this.f20288IiL; i3++) {
                iIiArr[i3] = this.f20291iILLL1[i3].m16889LLlI1();
            }
            this.f20293lLi1LL.f32312liliiL1 = iIiArr;
        }
        llL1ii lll1ii = this.f20290L11I;
        if (lll1ii != null) {
            this.f20293lLi1LL.f32307LlIILI = lll1ii.m16906LlIl();
        }
        int i4 = this.f33939ILL;
        if (i4 > 0) {
            IL11L[] il11lArr = this.f20293lLi1LL.f32302LIIiL;
            int length = il11lArr == null ? 0 : il11lArr.length;
            IL11L[] il11lArr2 = new IL11L[i4 + length];
            if (length > 0) {
                System.arraycopy(il11lArr, 0, il11lArr2, 0, length);
            }
            l[] lVarArr = this.f20294il;
            int i5 = this.f33939ILL;
            if (lVarArr[i5 - 1].f20267IiL.f17835lilIL == 0) {
                IL11L il11l = lVarArr[i5 - 1].f20267IiL;
                int i6 = this.f20293lLi1LL.f32218ILiL;
                il11l.f17835lilIL = i6;
                lVarArr[i5 - 1].f20267IiL.f17839II = i6;
            }
            HashSet hashSet = new HashSet();
            int i7 = 0;
            int i8 = length;
            while (true) {
                i = this.f33939ILL;
                if (i7 >= i) {
                    break;
                }
                IL11L il11lM16918IIi = this.f20294il[i7].m16918IIi(0, hashSet);
                if (il11lM16918IIi != null && (il11lM16918IIi.f18149lILiL & 256) == 0) {
                    il11lArr2[i8] = il11lM16918IIi;
                    i8++;
                }
                i7++;
            }
            if (i8 != i) {
                int i9 = length + i8;
                IL11L[] il11lArr3 = new IL11L[i9];
                System.arraycopy(il11lArr2, 0, il11lArr3, 0, i9);
                il11lArr2 = il11lArr3;
            }
            this.f20293lLi1LL.f32302LIIiL = il11lArr2;
        }
        return this.f20293lLi1LL;
    }

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il ILil(IIi iIi, int i) {
        iIlLiL();
        lIiI[] liiiArr = this.f20291iILLL1;
        if (liiiArr == null) {
            this.f20291iILLL1 = new lIiI[5];
            this.f20288IiL = 0;
        } else {
            int i2 = this.f20288IiL;
            if (i2 == liiiArr.length) {
                lIiI[] liiiArr2 = new lIiI[i2 * 2];
                this.f20291iILLL1 = liiiArr2;
                System.arraycopy(liiiArr, 0, liiiArr2, 0, i2);
            }
        }
        lIiI liii = new lIiI(iIi, this, i);
        lIiI[] liiiArr3 = this.f20291iILLL1;
        int i3 = this.f20288IiL;
        this.f20288IiL = i3 + 1;
        liiiArr3[i3] = liii;
        if (iIi.f32005ii1IlLLL == 0) {
            return liii;
        }
        return this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        m16944LLlI1();
    }
}
