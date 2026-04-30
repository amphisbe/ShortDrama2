package p259llii;

import LlIII.llI;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import p185lil.C3706ILl;
import p185lil.IIi;
import p185lil.IL11L;
import p185lil.L1iI1;
import p185lil.l1Lll;

/* JADX INFO: renamed from: 丨llii丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC3813il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f33922I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public AbstractC3813il f33923IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f33924ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f33925Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public iILLL1 f20264IL;

    public AbstractC3813il(AbstractC3813il abstractC3813il, int i) {
        this(abstractC3813il, i, null);
    }

    public AbstractC3813il I11L() {
        AbstractC3813il abstractC3813il = this;
        while (true) {
            AbstractC3813il abstractC3813il2 = abstractC3813il.f33923IL1Iii;
            if (abstractC3813il2 == null) {
                return abstractC3813il;
            }
            abstractC3813il = abstractC3813il2;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public LlLI1 m16914ILl() {
        for (AbstractC3813il abstractC3813il = this; abstractC3813il != null; abstractC3813il = abstractC3813il.f33923IL1Iii) {
            if (abstractC3813il instanceof LlLI1) {
                return (LlLI1) abstractC3813il;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo16541L111(int i, int i2) {
    }

    public l Lil() {
        for (AbstractC3813il abstractC3813il = this; abstractC3813il != null; abstractC3813il = abstractC3813il.f33923IL1Iii) {
            if (abstractC3813il instanceof l) {
                return (l) abstractC3813il;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1 */
    public void mo16542Ll1(int i, int i2) {
    }

    public void iIlLiL() {
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public C3811ILl m16915lIiI() {
        for (AbstractC3813il abstractC3813il = this; abstractC3813il != null; abstractC3813il = abstractC3813il.f33923IL1Iii) {
            if (abstractC3813il instanceof C3811ILl) {
                return (C3811ILl) abstractC3813il;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: lI丨II */
    public abstract void mo16506lIII();

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public iILLL1 m16916lIlii() {
        for (AbstractC3813il abstractC3813il = this; abstractC3813il != null; abstractC3813il = abstractC3813il.f33923IL1Iii) {
            iILLL1 iilll1 = abstractC3813il.f20264IL;
            if (iilll1 != null) {
                return iilll1;
            }
        }
        return null;
    }

    public void llliI(int i) {
        this.f33922I1I = true;
    }

    /* JADX INFO: renamed from: ll丨L1ii */
    public IL1Iii mo16549llL1ii() {
        return null;
    }

    public String toString() {
        return mo16504lL(0);
    }

    /* JADX INFO: renamed from: 丨lL */
    public abstract String mo16504lL(int i);

    /* JADX INFO: renamed from: 丨l丨 */
    public void mo16550l() {
    }

    public AbstractC3813il(AbstractC3813il abstractC3813il, int i, iILLL1 iilll1) {
        this.f33923IL1Iii = abstractC3813il;
        this.f33924ILil = i;
        this.f20264IL = iilll1;
    }

    public String I11li1(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        while (i > 0) {
            stringBuffer.append("  ");
            i--;
        }
        return stringBuffer.toString();
    }

    public void ILL(L11I l11i) {
        L111[] l111Arr = l11i.f20152IiL.f31998I1LI11;
        if (l111Arr != null) {
            for (L111 l111 : l111Arr) {
                l11i.mo16543L11I(l111, 0);
            }
        }
    }

    public void LL1IL(int i) {
        mo16541L111(i + 1, i);
    }

    /* JADX INFO: renamed from: L丨lLLL */
    public AbstractC3813il mo16544LlLLL(int i, int i2) {
        int i3 = this.f33924ILil;
        this.f33924ILil = i3 + 1;
        if (i3 != 0) {
            return null;
        }
        llliI(i2 + 1);
        return this;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public AbstractC3813il mo165481(int i, int i2) {
        int i3 = this.f33924ILil - 1;
        this.f33924ILil = i3;
        if (i3 > 0 || this.f33923IL1Iii == null) {
            return this;
        }
        mo16541L111(i, i2);
        return this.f33923IL1Iii;
    }

    public AbstractC3813il I1I(L1iI1 l1iI1, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(l1iI1.f17873Lii - 1));
        return this.f33923IL1Iii.I1I(l1iI1, i);
    }

    public AbstractC3813il IL1Iii(C3706ILl c3706ILl, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(c3706ILl.f32219ilIlIiI - 1));
        return this.f33923IL1Iii.IL1Iii(c3706ILl, i);
    }

    public AbstractC3813il ILil(IIi iIi, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(iIi.f32004LlIILI - 1));
        return this.f33923IL1Iii.ILil(iIi, i);
    }

    public AbstractC3813il Ilil(IL11L il11l, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(il11l.f17830ILi - 1));
        return this.f33923IL1Iii.Ilil(il11l, i);
    }

    /* JADX INFO: renamed from: I丨L */
    public AbstractC3813il mo16903IL(l1Lll l1lll, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(l1lll.f32091liliiL1 - 1));
        return this.f33923IL1Iii.mo16903IL(l1lll, i);
    }

    /* JADX INFO: renamed from: I丨iL */
    public AbstractC3813il mo16540IiL(I11li1 i11li1, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(i11li1.f31993LIIiL - 1));
        return this.f33923IL1Iii.mo16540IiL(i11li1, i);
    }

    public int LlLI1() {
        IL1Iii iL1IiiMo16549llL1ii = mo16549llL1ii();
        if (iL1IiiMo16549llL1ii == null) {
            return -1;
        }
        return iL1IiiMo16549llL1ii.f32219ilIlIiI;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC3813il mo16543L11I(L111 l111, int i) {
        IL11L il11l;
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        if ((this instanceof l) && (il11l = ((l) this).f20267IiL) != null && (il11l.f18149lILiL & 512) != 0 && l111.f32219ilIlIiI > il11l.f32219ilIlIiI && l111.f32218ILiL < il11l.f32218ILiL) {
            return this;
        }
        LL1IL(iIi1(l111.f32219ilIlIiI - 1));
        return this.f33923IL1Iii.mo16543L11I(l111, i);
    }

    public int iIi1(int i) {
        L111 l111;
        int[] iArr;
        int iLil;
        iILLL1 iilll1M16916lIlii = m16916lIlii();
        if (iilll1M16916lIlii != null && (iArr = (l111 = iilll1M16916lIlii.f33865IL1Iii).f20085L1l) != null && (iLil = llI.Lil(i, iArr, 0, l111.f20103iILLl)) >= 2) {
            int i2 = l111.f20085L1l[iLil - 2];
            char[] cArr = l111.f33814LlLI1;
            for (int i3 = i2 + 1; i3 < i; i3++) {
                char c = cArr[i3];
                if (c == ' ' || c == '\t') {
                }
            }
            return i2;
        }
        return i;
    }

    /* JADX INFO: renamed from: iI丨LLL1 */
    public AbstractC3813il mo16545iILLL1(C3733ILl c3733ILl, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(c3733ILl.f31993LIIiL - 1));
        return this.f33923IL1Iii.mo16545iILLL1(c3733ILl, i);
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public AbstractC3813il mo16616lLi1LL(ILil iLil, int i) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(iLil.f32226LIIiL - 1));
        return this.f33923IL1Iii.mo16616lLi1LL(iLil, i);
    }

    /* JADX INFO: renamed from: 丨il */
    public AbstractC3813il mo16546il(int i, int i2, int i3, int i4) {
        iIlLiL();
        if (this.f33923IL1Iii == null) {
            return this;
        }
        LL1IL(iIi1(i3 - 1));
        return this.f33923IL1Iii.mo16546il(i, i2, i3, i4);
    }
}
