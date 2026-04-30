package L1IIlli;

import LlIII.L11I;
import java.util.HashMap;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import p165lil.llI;
import p185lil.C1110;
import p185lil.C3711li11;
import p185lil.I1IILIIL;
import p185lil.IIi;
import p185lil.ILI;
import p185lil.ILI1Ll;
import p185lil.ILLIi;
import p185lil.L11;
import p185lil.LL;
import p185lil.LlIl;
import p185lil.iI1LI;
import p185lil.iI1iI;
import p185lil.iILilI;
import p185lil.iIlL1;
import p185lil.iiIIi11;
import p185lil.iil1;
import p185lil.ili11;
import p18811.IL;
import p259llii.AbstractC3813il;
import p259llii.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLI1 extends p172ll1lLI.I1I {

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public Lil f1024IiL;

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public L11I f1025IlILil;

    /* JADX INFO: renamed from: Ili, reason: collision with root package name */
    public boolean f22111Ili;

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public boolean f1026IiILI;

    /* JADX INFO: renamed from: LI1, reason: collision with root package name */
    public lIiI f22112LI1;

    /* JADX INFO: renamed from: LLii1I, reason: collision with root package name */
    public HashMap f22113LLii1I;

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public boolean f1027IiL;

    public class IL1Iii extends p234LI.LlLI1 {
        public IL1Iii(InterfaceC1230il interfaceC1230il, IL il2, ILL ill) {
            super(interfaceC1230il, il2, ill);
        }

        @Override // p234LI.I1I
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void mo1616lLi1LL(p046LIIi.IL1Iii iL1Iii, IL il2, p18811.Lil lil, boolean z) {
            il2.m1567lIiI(iL1Iii, lil, z);
            LlLI1.this.f22112LI1.mo1621Ll1(iL1Iii);
        }
    }

    public LlLI1(lIiI liii, ILL ill, IL il2, boolean z, boolean z2) {
        this(liii, ill, il2, z, z2, true);
    }

    public LlLI1(lIiI liii, ILL ill, IL il2, boolean z, boolean z2, boolean z3) {
        super(new p234LI.LlLI1(iILLL1.IL1Iii(), il2, ill), z2);
        this.f1025IlILil = new L11I();
        this.f22113LLii1I = new HashMap();
        this.f22111Ili = true;
        this.f1027IiL = z;
        this.f33894lL = new IL1Iii(iILLL1.IL1Iii(), il2, ill);
        this.f22112LI1 = liii;
        this.f33870L1iI1 = il2;
        this.f1024IiL = new Lil(liii, z);
        this.f22111Ili = z3;
        if (z3) {
            this.f20199iI1L1Ll = new llL1ii(this);
        }
    }

    /* JADX INFO: renamed from: Ii丨, reason: contains not printable characters */
    public iIlL1 m1585Ii(char[] cArr, long j) {
        return new iIlL1(cArr, j);
    }

    @Override // p259llii.iILLL1
    public void Ili() {
        int i = this.f33869Ilil;
        super.Ili();
        if (this.f33869Ilil > i) {
            llLil1l();
        }
    }

    /* JADX INFO: renamed from: I丨i111, reason: contains not printable characters */
    public void m1586Ii111(lIiI liii) {
        this.f22112LI1 = liii;
        this.f1024IiL.f22105IL1Iii = liii;
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: I丨ilL丨丨, reason: contains not printable characters */
    public void mo1587IilL() {
        int[] iArr = this.f20238;
        int i = this.f20239LLlI1;
        this.f20239LLlI1 = i - 1;
        int i2 = iArr[i];
        char[][] cArr = new char[i2][];
        int i3 = this.f20213l1IIi1 - i2;
        this.f20213l1IIi1 = i3;
        long[] jArr = new long[i2];
        System.arraycopy(this.f20196L1l, i3 + 1, cArr, 0, i2);
        System.arraycopy(this.f33897llI, this.f20213l1IIi1 + 1, jArr, 0, i2);
        IIi iIiI1LlI = i1LlI(cArr, jArr, false, 0);
        m16754ii(iIiI1LlI);
        if (this.f33868ILil == 25) {
            iIiI1LlI.f32005ii1IlLLL = this.f33865IL1Iii.f20104il - 1;
        } else {
            iIiI1LlI.f32005ii1IlLLL = iIiI1LlI.f32218ILiL;
        }
        int i4 = iIiI1LlI.f32005ii1IlLLL;
        iIiI1LlI.f32002LIIiL = i4;
        int[] iArr2 = this.f20210ill;
        int i5 = this.f20190LIll;
        this.f20190LIll = i5 - 1;
        iIiI1LlI.f32004LlIILI = iArr2[i5];
        AbstractC3813il abstractC3813il = this.f20186IiL;
        if (abstractC3813il != null) {
            this.f20187L11 = i4 + 1;
            this.f20186IiL = abstractC3813il.ILil(iIiI1LlI, 0);
            this.f20221lliiI1 = -1;
            this.f33876LL = true;
        }
        if (this.f1026IiILI) {
            this.f22112LI1.I1I(iIiI1LlI.f32001I1LI11, iIiI1LlI.f32219ilIlIiI, iIiI1LlI.f32218ILiL);
        }
    }

    public final void L1Li() {
        this.f1025IlILil = new L11I();
        this.f22113LLii1I = new HashMap();
    }

    @Override // p259llii.iILLL1
    public void LII() {
        boolean z = this.f1026IiILI;
        this.f1026IiILI = false;
        super.LII();
        this.f1026IiILI = z;
        if (z) {
            p185lil.I1I i1i = (p185lil.I1I) this.f33883LlLI1[this.f33882Lil];
            TypeReference typeReference = i1i.f17814I1l;
            lIiI liii = this.f22112LI1;
            char[] cArrLil = typeReference instanceof ILI ? ((ILI) typeReference).f32113LIL : p046LIIi.ILil.Lil(typeReference.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = i1i.f17818iI1II;
            liii.ILil(cArrLil, illArr != null ? illArr.length : 0, i1i.f32219ilIlIiI);
        }
    }

    @Override // p259llii.iILLL1
    public void LIlLi() {
        boolean z = this.f1026IiILI;
        this.f1026IiILI = false;
        super.LIlLi();
        this.f1026IiILI = z;
        if (z) {
            p185lil.I1I i1i = (p185lil.I1I) this.f33883LlLI1[this.f33882Lil];
            TypeReference typeReference = i1i.f17814I1l;
            lIiI liii = this.f22112LI1;
            char[] cArrLil = typeReference instanceof ILI ? ((ILI) typeReference).f32113LIL : p046LIIi.ILil.Lil(typeReference.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = i1i.f17818iI1II;
            liii.ILil(cArrLil, illArr != null ? illArr.length : 0, i1i.f32219ilIlIiI);
        }
    }

    @Override // p259llii.iILLL1
    public void LLii1I() {
        int i = this.f33869Ilil;
        super.LLii1I();
        if (this.f33869Ilil > i) {
            llLil1l();
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public void mo1589Li1IL1() {
        int i = (int) this.f33897llI[this.f20213l1IIi1];
        int i2 = this.f33869Ilil;
        super.mo1589Li1IL1();
        int i3 = this.f33869Ilil;
        if (i3 > i2) {
            this.f1025IlILil.ILil(this.f20220lLi1LL[i3], i);
            llLil1l();
        }
    }

    @Override // p259llii.iILLL1
    public I1IILIIL LlIII(boolean z) {
        if (z) {
            m16657I1L();
        }
        int[] iArr = this.f20238;
        int i = this.f20239LLlI1;
        this.f20239LLlI1 = i - 1;
        int i2 = iArr[i];
        if (i2 == 1) {
            char[][] cArr = this.f20196L1l;
            int i3 = this.f20213l1IIi1;
            char[] cArr2 = cArr[i3];
            long[] jArr = this.f33897llI;
            this.f20213l1IIi1 = i3 - 1;
            iIlL1 iill1M1585Ii = m1585Ii(cArr2, jArr[i3]);
            if (this.f1026IiILI) {
                m16041iI1l(iill1M1585Ii);
            }
            return iill1M1585Ii;
        }
        char[][] cArr3 = new char[i2][];
        int i4 = this.f20213l1IIi1 - i2;
        this.f20213l1IIi1 = i4;
        System.arraycopy(this.f20196L1l, i4 + 1, cArr3, 0, i2);
        long[] jArr2 = new long[i2];
        System.arraycopy(this.f33897llI, this.f20213l1IIi1 + 1, jArr2, 0, i2);
        long[] jArr3 = this.f33897llI;
        int i5 = this.f20213l1IIi1;
        ILI1Ll iLI1LlM1592LiLL = m1592LiLL(cArr3, jArr2, (int) (jArr3[i5 + 1] >> 32), (int) jArr3[i5 + i2]);
        if (this.f1026IiILI) {
            m16041iI1l(iLI1LlM1592LiLL);
        }
        return iLI1LlM1592LiLL;
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void mo1590L1l() {
        int i = this.f33869Ilil;
        super.mo1590L1l();
        if (this.f33869Ilil > i) {
            llLil1l();
        }
    }

    @Override // p172ll1lLI.I1I, p259llii.iILLL1
    /* JADX INFO: renamed from: L丨i1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I mo1591Li1(int i) {
        L111 l111 = this.f33865IL1Iii;
        if (l111.f20089iILLL1) {
            this.f22112LI1.iIlLiL(l111.m16597lL());
        }
        if (this.f20203iILLL1 != null) {
            return super.mo1591Li1(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨iLL, reason: contains not printable characters */
    public ILI1Ll m1592LiLL(char[][] cArr, long[] jArr, int i, int i2) {
        return new ILI1Ll(cArr, jArr, i, i2);
    }

    /* JADX INFO: renamed from: L丨lliII, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I m1593LlliII(lIlii lilii, boolean z, llI lli2) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11iM16788l1Ii;
        boolean z2 = this.f20197L11I;
        int i = this.f20232il;
        try {
            try {
                this.f20197L11I = true;
                this.f20232il = 0;
                this.f1026IiILI = z;
                IL il2 = new IL(lilii, 0, 0, this.f33870L1iI1.f19126llL1ii);
                l11iM16788l1Ii = m16788l1Ii(lilii, il2);
                if (lli2 != null) {
                    try {
                        if (lli2.isCanceled()) {
                            throw new OperationCanceledException(p172ll1lLI.L11I.f17493llL1ii);
                        }
                    } catch (AbortCompilation unused) {
                        this.f20197L11I = z2;
                        this.f20232il = i;
                        L1Li();
                        return l11iM16788l1Ii;
                    }
                }
                if (this.f33865IL1Iii.f20089iILLL1) {
                    this.f22112LI1.iIlLiL(il2.m1563IiL());
                }
                L111 l111 = this.f33865IL1Iii;
                int i2 = l111.f33807ILL;
                int i3 = l111.f20084Ll1;
                if (this.f1027IiL || z) {
                    this.f20197L11I = false;
                    Il1iLLi(l11iM16788l1Ii);
                }
                this.f33865IL1Iii.L1iI1(i2, i3);
                Lil lil = this.f1024IiL;
                L111 l1112 = this.f33865IL1Iii;
                lil.m1578lIiI(l11iM16788l1Ii, l1112.f33807ILL, l1112.f20084Ll1, this.f1026IiILI, this.f1025IlILil, this.f22113LLii1I);
                this.f20197L11I = z2;
                this.f20232il = i;
                L1Li();
                return l11iM16788l1Ii;
            } catch (AbortCompilation unused2) {
                l11iM16788l1Ii = null;
            }
        } catch (Throwable th) {
            this.f20197L11I = z2;
            this.f20232il = i;
            L1Li();
            throw th;
        }
    }

    public IIi i1LlI(char[][] cArr, long[] jArr, boolean z, int i) {
        return new IIi(cArr, jArr, z, i);
    }

    @Override // p259llii.iILLL1
    public void iIi1(boolean z) {
        boolean z2 = this.f1026IiILI;
        this.f1026IiILI = false;
        super.iIi1(z);
        this.f1026IiILI = z2;
        if (z2) {
            p185lil.I1I i1i = (p185lil.I1I) this.f33883LlLI1[this.f33882Lil];
            TypeReference typeReference = i1i.f17814I1l;
            lIiI liii = this.f22112LI1;
            char[] cArrLil = typeReference instanceof ILI ? ((ILI) typeReference).f32113LIL : p046LIIi.ILil.Lil(typeReference.LIIIiI(), FilenameUtils.EXTENSION_SEPARATOR);
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = i1i.f17818iI1II;
            liii.ILil(cArrLil, illArr != null ? illArr.length : 0, i1i.f32219ilIlIiI);
        }
    }

    @Override // p259llii.iILLL1
    public void iLiIi() {
        int[] iArr = this.f20238;
        int i = this.f20239LLlI1;
        this.f20239LLlI1 = i - 1;
        int i2 = iArr[i];
        char[][] cArr = new char[i2][];
        int i3 = this.f20213l1IIi1 - i2;
        this.f20213l1IIi1 = i3;
        long[] jArr = new long[i2];
        System.arraycopy(this.f20196L1l, i3 + 1, cArr, 0, i2);
        System.arraycopy(this.f33897llI, this.f20213l1IIi1 + 1, jArr, 0, i2);
        IIi iIi = new IIi(cArr, jArr, true, 0);
        m16754ii(iIi);
        int[] iArr2 = this.f20210ill;
        int i4 = this.f20190LIll;
        int i5 = i4 - 1;
        this.f20190LIll = i5;
        iIi.f32003LIL = iArr2[i4];
        if (this.f33868ILil == 25) {
            iIi.f32005ii1IlLLL = this.f33865IL1Iii.f20104il - 1;
        } else {
            iIi.f32005ii1IlLLL = iIi.f32218ILiL;
        }
        int i6 = iIi.f32005ii1IlLLL;
        iIi.f32002LIIiL = i6;
        this.f20190LIll = i4 - 2;
        iIi.f32004LlIILI = iArr2[i5];
        AbstractC3813il abstractC3813il = this.f20186IiL;
        if (abstractC3813il != null) {
            this.f20187L11 = i6 + 1;
            this.f20186IiL = abstractC3813il.ILil(iIi, 0);
            this.f20221lliiI1 = -1;
            this.f33876LL = true;
        }
        if (this.f1026IiILI) {
            this.f22112LI1.iIi1(iIi.f32001I1LI11, iIi.f32219ilIlIiI, iIi.f32218ILiL);
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: iL丨i, reason: contains not printable characters */
    public void mo1595iLi() {
        int[] iArr = this.f20238;
        int i = this.f20239LLlI1;
        this.f20239LLlI1 = i - 1;
        int i2 = iArr[i];
        char[][] cArr = new char[i2][];
        int i3 = this.f20213l1IIi1 - i2;
        this.f20213l1IIi1 = i3;
        long[] jArr = new long[i2];
        System.arraycopy(this.f20196L1l, i3 + 1, cArr, 0, i2);
        System.arraycopy(this.f33897llI, this.f20213l1IIi1 + 1, jArr, 0, i2);
        IIi iIi = new IIi(cArr, jArr, true, 8);
        m16754ii(iIi);
        int[] iArr2 = this.f20210ill;
        int i4 = this.f20190LIll;
        int i5 = i4 - 1;
        this.f20190LIll = i5;
        iIi.f32003LIL = iArr2[i4];
        this.f33887iIilII1 = 0;
        this.f33884i1 = -1;
        if (this.f33868ILil == 25) {
            iIi.f32005ii1IlLLL = this.f33865IL1Iii.f20104il - 1;
        } else {
            iIi.f32005ii1IlLLL = iIi.f32218ILiL;
        }
        iIi.f32002LIIiL = iIi.f32005ii1IlLLL;
        this.f20190LIll = i4 - 2;
        iIi.f32004LlIILI = iArr2[i5];
        if (!this.f20212iILiiLl && this.f33870L1iI1.f19110L11I < 3211264 && this.f20179IIiI < this.f33865IL1Iii.f20104il) {
            iIi.f17853I1l = 0;
            LILlIL().m16017iL11l(iIi);
        }
        AbstractC3813il abstractC3813il = this.f20186IiL;
        if (abstractC3813il != null) {
            this.f20187L11 = iIi.f32005ii1IlLLL + 1;
            this.f20186IiL = abstractC3813il.ILil(iIi, 0);
            this.f20221lliiI1 = -1;
            this.f33876LL = true;
        }
        if (this.f1026IiILI) {
            this.f22112LI1.I1I(iIi.f32001I1LI11, iIi.f32219ilIlIiI, iIi.f32218ILiL);
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void mo1597iliiL() {
        int i = (int) this.f33897llI[this.f20213l1IIi1];
        int i2 = this.f33869Ilil;
        super.mo1597iliiL();
        int i3 = this.f33869Ilil;
        if (i3 > i2) {
            this.f1025IlILil.ILil(this.f20220lLi1LL[i3], i);
            llLil1l();
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void mo1598iILiiLl() {
        int i = this.f33869Ilil;
        super.mo1598iILiiLl();
        if (this.f33869Ilil > i) {
            llLil1l();
        }
    }

    public final void llLil1l() {
        if (this.f22111Ili) {
            llL1ii lll1ii = (llL1ii) this.f20199iI1L1Ll;
            char[][] cArr = lll1ii.f22154LIlIlIL;
            if (cArr.length > 0) {
                this.f22113LLii1I.put(this.f20220lLi1LL[this.f33869Ilil], cArr);
                lll1ii.f22154LIlIlIL = p046LIIi.ILil.f22452ILil;
            }
        }
    }

    /* JADX INFO: renamed from: l丨II丨Il, reason: contains not printable characters */
    public final void m1602lIIIl(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill) {
        if (ill instanceof ili11) {
            ili11 ili11Var = (ili11) ill;
            this.f22112LI1.mo1620IiL(ili11Var.f32113LIL, ili11Var.f32219ilIlIiI);
        } else if (ill instanceof C3711li11) {
            C3711li11 c3711li11 = (C3711li11) ill;
            this.f22112LI1.I1I(c3711li11.f32033LIL, c3711li11.f32219ilIlIiI, c3711li11.f32218ILiL);
        }
    }

    /* JADX INFO: renamed from: 丨1iI1l, reason: contains not printable characters */
    public void m16041iI1l(I1IILIIL i1iiliil) {
        if (i1iiliil instanceof iIlL1) {
            this.f22112LI1.mo1627lLi1LL(((iIlL1) i1iiliil).f32058LIL, i1iiliil.f32219ilIlIiI);
        } else {
            this.f22112LI1.iIi1(((ILI1Ll) i1iiliil).f31983LIL, i1iiliil.f32219ilIlIiI, i1iiliil.f32218ILiL);
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨L1, reason: contains not printable characters */
    public void mo1605L1(boolean z) {
        int i = (int) this.f33897llI[this.f20213l1IIi1];
        int i2 = this.f33869Ilil;
        super.mo1605L1(z);
        int i3 = this.f33869Ilil;
        if (i3 > i2) {
            this.f1025IlILil.ILil(this.f20220lLi1LL[i3], i);
            llLil1l();
        }
        LlILli11(this.f33865IL1Iii.f20104il);
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨L1I1Ll, reason: contains not printable characters */
    public void mo1607L1I1Ll() {
        int i = this.f33869Ilil;
        super.mo1607L1I1Ll();
        if (this.f33869Ilil > i) {
            llLil1l();
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void mo1608iILLl() {
        int i = this.f33869Ilil;
        super.mo1608iILLl();
        if (this.f33869Ilil > i) {
            llLil1l();
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨ii丨111i, reason: contains not printable characters */
    public void mo1609ii111i() {
        int i = this.f33869Ilil;
        super.mo1609ii111i();
        if (this.f33869Ilil > i) {
            llLil1l();
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨li丨lli, reason: contains not printable characters */
    public void mo1610lilli() {
        int[] iArr = this.f20238;
        int i = this.f20239LLlI1;
        this.f20239LLlI1 = i - 1;
        int i2 = iArr[i];
        char[][] cArr = new char[i2][];
        int i3 = this.f20213l1IIi1 - i2;
        this.f20213l1IIi1 = i3;
        long[] jArr = new long[i2];
        System.arraycopy(this.f20196L1l, i3 + 1, cArr, 0, i2);
        System.arraycopy(this.f33897llI, this.f20213l1IIi1 + 1, jArr, 0, i2);
        IIi iIiI1LlI = i1LlI(cArr, jArr, false, 8);
        m16754ii(iIiI1LlI);
        this.f33887iIilII1 = 0;
        this.f33884i1 = -1;
        if (this.f33868ILil == 25) {
            iIiI1LlI.f32005ii1IlLLL = this.f33865IL1Iii.f20104il - 1;
        } else {
            iIiI1LlI.f32005ii1IlLLL = iIiI1LlI.f32218ILiL;
        }
        iIiI1LlI.f32002LIIiL = iIiI1LlI.f32005ii1IlLLL;
        int[] iArr2 = this.f20210ill;
        int i4 = this.f20190LIll;
        this.f20190LIll = i4 - 1;
        iIiI1LlI.f32004LlIILI = iArr2[i4];
        if (!this.f20212iILiiLl && this.f33870L1iI1.f19110L11I < 3211264 && this.f20179IIiI < this.f33865IL1Iii.f20104il) {
            iIiI1LlI.f17853I1l = 0;
            LILlIL().m16017iL11l(iIiI1LlI);
        }
        AbstractC3813il abstractC3813il = this.f20186IiL;
        if (abstractC3813il != null) {
            this.f20187L11 = iIiI1LlI.f32005ii1IlLLL + 1;
            this.f20186IiL = abstractC3813il.ILil(iIiI1LlI, 0);
            this.f20221lliiI1 = -1;
            this.f33876LL = true;
        }
        if (this.f1026IiILI) {
            char[][] cArr2 = iIiI1LlI.f32001I1LI11;
            int length = cArr2.length;
            int i5 = length - 1;
            int i6 = (int) (iIiI1LlI.f32006liliiL1[i5] >>> 32);
            char[] cArr3 = cArr2[i5];
            this.f22112LI1.LlLI1(cArr3, i6);
            this.f22112LI1.mo1630l(cArr3, 0, i6);
            this.f22112LI1.mo1620IiL(cArr3, i6);
            if (i5 > 0) {
                char[][] cArr4 = new char[i5][];
                System.arraycopy(iIiI1LlI.f32001I1LI11, 0, cArr4, 0, i5);
                this.f22112LI1.I1I(cArr4, iIiI1LlI.f32219ilIlIiI, (int) iIiI1LlI.f32006liliiL1[length - 2]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨llii丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference mo1611llii(int r13) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.LlLI1.mo1611llii(int):org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference");
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨丨1l1丨, reason: contains not printable characters */
    public void mo16131l1(boolean z) {
        int i = (int) this.f33897llI[this.f20213l1IIi1];
        int i2 = this.f33869Ilil;
        super.mo16131l1(z);
        int i3 = this.f33869Ilil;
        if (i3 > i2) {
            this.f1025IlILil.ILil(this.f20220lLi1LL[i3], i);
        }
        llLil1l();
    }

    @Override // p259llii.iILLL1
    public void I1IILIIL() {
        super.I1IILIIL();
        LlILli11(this.f33865IL1Iii.f20104il);
    }

    @Override // p259llii.iILLL1
    public void I1i1LL1() {
        super.I1i1LL1();
        int i = this.f33868ILil;
        if (i == 32 || i == 25) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = this.f20220lLi1LL[this.f33869Ilil];
            if (iL1Iii instanceof C3733ILl) {
                this.f1025IlILil.ILil(iL1Iii, this.f33865IL1Iii.f20104il - 1);
                llLil1l();
            }
        }
    }

    @Override // p259llii.iILLL1
    public void III(boolean z) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill;
        super.III(z);
        if (z) {
            ill = this.f33861I11li1[this.f33886iIi1];
        } else {
            ill = this.f33883LlLI1[this.f33882Lil];
        }
        Annotation annotation = (Annotation) ill;
        if (this.f1026IiILI) {
            this.f22112LI1.mo1628il(annotation.f18144i1i.lILIlI(), annotation.f32219ilIlIiI, annotation.f32218ILiL);
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
    public void mo1584IIL(boolean z) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill;
        super.mo1584IIL(z);
        if (z) {
            ill = this.f33861I11li1[this.f33886iIi1];
        } else {
            ill = this.f33883LlLI1[this.f33882Lil];
        }
        iil1 iil1Var = (iil1) ill;
        if (this.f1026IiILI) {
            this.f22112LI1.mo1628il(iil1Var.f18144i1i.lILIlI(), iil1Var.f32219ilIlIiI, iil1Var.f32218ILiL);
            this.f22112LI1.mo1630l(TypeConstants.f32536i1, 0, iil1Var.f32219ilIlIiI);
        }
    }

    @Override // p259llii.iILLL1
    public void Ii11i(boolean z) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill;
        super.Ii11i(z);
        if (z) {
            ill = this.f33861I11li1[this.f33886iIi1];
        } else {
            ill = this.f33883LlLI1[this.f33882Lil];
        }
        Annotation annotation = (Annotation) ill;
        if (this.f1026IiILI) {
            this.f22112LI1.mo1628il(annotation.f18144i1i.lILIlI(), annotation.f32219ilIlIiI, annotation.f32218ILiL);
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: L1丨, reason: contains not printable characters */
    public void mo1588L1() {
        super.mo1588L1();
        iI1LI ii1li = (iI1LI) this.f20220lLi1LL[this.f33869Ilil];
        int i = 0;
        while (true) {
            TypeReference[] typeReferenceArr = ii1li.f32061ii1IlLLL;
            if (i >= typeReferenceArr.length) {
                return;
            }
            TypeReference typeReference = typeReferenceArr[i];
            this.f22112LI1.I1I(typeReference.lILIlI(), typeReference.f32219ilIlIiI, typeReference.f32218ILiL);
            i++;
        }
    }

    @Override // p259llii.iILLL1
    public void Li1iLi(boolean z) {
        super.Li1iLi(z);
        C1110 c1110 = (C1110) this.f33883LlLI1[this.f33882Lil];
        if (this.f1026IiILI) {
            this.f22112LI1.LlLI1(c1110.f17973iI1II, c1110.f32219ilIlIiI);
        }
    }

    @Override // p259llii.iILLL1
    public void Ll11() {
        int length;
        super.Ll11();
        iILilI iilili = (iILilI) this.f33883LlLI1[this.f33882Lil];
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = iilili.f32063LIL;
        if (this.f1026IiILI) {
            lIiI liii = this.f22112LI1;
            char[] cArr = iilili.f17906iI1II;
            if (illArr == null) {
                length = 0;
            } else {
                length = illArr.length;
            }
            liii.mo1630l(cArr, length, (int) (iilili.f32067l11IL >>> 32));
        }
    }

    @Override // p259llii.iILLL1
    public void Ll11LL11() {
        super.Ll11LL11();
        TypeReference typeReference = ((iI1LI) this.f20220lLi1LL[this.f33869Ilil]).f32060LlIILI;
        this.f22112LI1.I1I(typeReference.lILIlI(), typeReference.f32219ilIlIiI, typeReference.f32218ILiL);
    }

    @Override // p172ll1lLI.I1I, p259llii.iILLL1
    public void LlLI1() {
        L11 l112;
        int length;
        int length2;
        p259llii.I1I i1i;
        boolean z;
        int iM136151ILll = m136151ILll();
        if ((!this.f20197L11I || this.f20232il != 0) && iM136151ILll >= 0) {
            LlILli11(this.f20195Ll1);
            iM136151ILll = m136151ILll();
        }
        if (this.f33884i1 >= 0) {
            while (iM136151ILll >= 0) {
                int i = this.f33865IL1Iii.f20105lL[iM136151ILll];
                if (i < 0) {
                    i = -i;
                }
                if (i <= this.f33884i1) {
                    break;
                } else {
                    iM136151ILll--;
                }
            }
        }
        if (iM136151ILll >= 0) {
            int i2 = this.f33865IL1Iii.f20105lL[0];
            if (i2 < 0) {
                i2 = -i2;
            }
            int i3 = this.f33885iI;
            if (i3 == 0 || i3 < i2) {
                this.f33884i1 = i2;
            }
            while (iM136151ILll >= 0 && this.f33865IL1Iii.f33803I11li1[iM136151ILll] < 0) {
                iM136151ILll--;
            }
            if (iM136151ILll >= 0 && (i1i = this.f20199iI1L1Ll) != null) {
                int i4 = this.f33865IL1Iii.f33803I11li1[iM136151ILll] - 1;
                if (i1i.f19960LilI) {
                    if (this.f20186IiL != null && i4 <= this.f20205iLiLI) {
                        z = false;
                    } else {
                        z = true;
                    }
                    i1i.f199861iIl = z;
                } else {
                    i1i.f199861iIl = false;
                }
                if (i1i.mo1633LlIl(iM136151ILll)) {
                    Lil(1048576);
                }
                this.f33895lLIL1 = this.f20199iI1L1Ll.f19966Lii;
                if (this.f20186IiL == null) {
                    this.f20205iLiLI = i4;
                }
            }
        }
        if (this.f1026IiILI && this.f20199iI1L1Ll.f33739ILI1Ll && (l112 = this.f33895lLIL1) != null) {
            TypeReference[] typeReferenceArr = l112.f32009LIIiL;
            if (typeReferenceArr != null) {
                for (TypeReference typeReference : typeReferenceArr) {
                    if (typeReference instanceof ili11) {
                        ili11 ili11Var = (ili11) typeReference;
                        this.f22112LI1.mo1620IiL(ili11Var.f32113LIL, ili11Var.f32219ilIlIiI);
                    } else if (typeReference instanceof C3711li11) {
                        C3711li11 c3711li11 = (C3711li11) typeReference;
                        this.f22112LI1.I1I(c3711li11.f32033LIL, c3711li11.f32219ilIlIiI, c3711li11.f32218ILiL);
                    }
                }
            }
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = this.f33895lLIL1.f32012ii1IlLLL;
            if (illArr != null) {
                for (org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill : illArr) {
                    m1602lIIIl(ill);
                    if (ill instanceof iI1iI) {
                        iI1iI ii1ii = (iI1iI) ill;
                        this.f22112LI1.LlLI1(ii1ii.f17973iI1II, ii1ii.f32219ilIlIiI);
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2 = ii1ii.f17970I1l;
                        if (ill2 != null && !ill2.mo14046L11()) {
                            m1602lIIIl(ii1ii.f17970I1l);
                        }
                    } else if (ill instanceof ILLIi) {
                        ILLIi iLLIi = (ILLIi) ill;
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr2 = iLLIi.f32063LIL;
                        if (illArr2 == null) {
                            length2 = 0;
                        } else {
                            length2 = illArr2.length;
                        }
                        this.f22112LI1.mo1630l(iLLIi.f17906iI1II, length2, iLLIi.f32219ilIlIiI);
                        this.f22112LI1.ILil(iLLIi.f17906iI1II, length2, iLLIi.f32219ilIlIiI);
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill3 = iLLIi.f17902I1l;
                        if (ill3 != null && !ill3.mo14046L11()) {
                            m1602lIIIl(iLLIi.f17902I1l);
                        }
                    } else if (ill instanceof LlIl) {
                        LlIl llIl2 = (LlIl) ill;
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr3 = llIl2.f17818iI1II;
                        if (illArr3 == null) {
                            length = 0;
                        } else {
                            length = illArr3.length;
                        }
                        TypeReference typeReference2 = llIl2.f17814I1l;
                        if (typeReference2 != null) {
                            char[][] cArrLIIIiI = typeReference2.LIIIiI();
                            this.f22112LI1.ILil(cArrLIIIiI[cArrLIIIiI.length - 1], length, llIl2.f32219ilIlIiI);
                            if (!llIl2.f17814I1l.mo14046L11()) {
                                m1602lIIIl(llIl2.f17814I1l);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p259llii.iILLL1
    public void i11lLl() {
        super.i11lLl();
        LL ll2 = (LL) this.f20220lLi1LL[this.f33869Ilil];
        this.f22112LI1.I1I(ll2.f32046LlIILI.lILIlI(), ll2.f32219ilIlIiI, ll2.f32218ILiL);
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public void mo1594iIL() {
        super.mo1594iIL();
        int i = this.f33868ILil;
        if (i == 32 || i == 25) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = this.f20220lLi1LL[this.f33869Ilil];
            if (iL1Iii instanceof C3733ILl) {
                this.f1025IlILil.ILil(iL1Iii, this.f33865IL1Iii.f20104il - 1);
                llLil1l();
            }
        }
    }

    @Override // p259llii.iILLL1
    public void iiLIL() {
        super.iiLIL();
        iiIIi11 iiiii11 = (iiIIi11) this.f20220lLi1LL[this.f33869Ilil];
        if (this.f1026IiILI) {
            this.f22112LI1.mo1630l(iiiii11.f32071I1LI11, 0, iiiii11.f32219ilIlIiI);
        }
    }

    @Override // p259llii.iILLL1
    public I1IILIIL iiiL() {
        m16657I1L();
        int[] iArr = this.f20238;
        int i = this.f20239LLlI1;
        this.f20239LLlI1 = i - 1;
        int i2 = iArr[i];
        if (i2 == 1) {
            char[][] cArr = this.f20196L1l;
            int i3 = this.f20213l1IIi1;
            char[] cArr2 = cArr[i3];
            long[] jArr = this.f33897llI;
            this.f20213l1IIi1 = i3 - 1;
            iIlL1 iill1M1585Ii = m1585Ii(cArr2, jArr[i3]);
            iill1M1585Ii.f18149lILiL = (iill1M1585Ii.f18149lILiL & (-8)) | 3;
            if (this.f1026IiILI) {
                m16041iI1l(iill1M1585Ii);
            }
            return iill1M1585Ii;
        }
        char[][] cArr3 = new char[i2][];
        int i4 = this.f20213l1IIi1 - i2;
        this.f20213l1IIi1 = i4;
        System.arraycopy(this.f20196L1l, i4 + 1, cArr3, 0, i2);
        long[] jArr2 = new long[i2];
        System.arraycopy(this.f33897llI, this.f20213l1IIi1 + 1, jArr2, 0, i2);
        long[] jArr3 = this.f33897llI;
        int i5 = this.f20213l1IIi1;
        ILI1Ll iLI1LlM1592LiLL = m1592LiLL(cArr3, jArr2, (int) (jArr3[i5 + 1] >> 32), (int) jArr3[i5 + i2]);
        iLI1LlM1592LiLL.f18149lILiL = (iLI1LlM1592LiLL.f18149lILiL & (-8)) | 3;
        if (this.f1026IiILI) {
            m16041iI1l(iLI1LlM1592LiLL);
        }
        return iLI1LlM1592LiLL;
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: ii丨i, reason: contains not printable characters */
    public llliI mo1596iii(C3735il c3735il, IL il2) {
        llliI llliiMo1596iii = super.mo1596iii(c3735il, il2);
        int iM2488IL = this.f1025IlILil.m2488IL(c3735il);
        if (iM2488IL != -1) {
            this.f1025IlILil.ILil(llliiMo1596iii, iM2488IL);
        }
        char[][] cArr = (char[][]) this.f22113LLii1I.remove(c3735il);
        if (cArr != null) {
            this.f22113LLii1I.put(llliiMo1596iii, cArr);
        }
        return llliiMo1596iii;
    }

    @Override // p259llii.iILLL1
    public void ilii() {
        int length;
        super.ilii();
        iILilI iilili = (iILilI) this.f33883LlLI1[this.f33882Lil];
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = iilili.f32063LIL;
        if (this.f1026IiILI) {
            lIiI liii = this.f22112LI1;
            char[] cArr = iilili.f17906iI1II;
            if (illArr == null) {
                length = 0;
            } else {
                length = illArr.length;
            }
            liii.mo1630l(cArr, length, (int) (iilili.f32067l11IL >>> 32));
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: i丨l, reason: contains not printable characters */
    public void mo1599il() {
        int length;
        super.mo1599il();
        iILilI iilili = (iILilI) this.f33883LlLI1[this.f33882Lil];
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = iilili.f32063LIL;
        if (this.f1026IiILI) {
            lIiI liii = this.f22112LI1;
            char[] cArr = iilili.f17906iI1II;
            if (illArr == null) {
                length = 0;
            } else {
                length = illArr.length;
            }
            liii.mo1630l(cArr, length, (int) (iilili.f32067l11IL >>> 32));
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public void mo1600ili() {
        int length;
        super.mo1600ili();
        iILilI iilili = (iILilI) this.f33883LlLI1[this.f33882Lil];
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = iilili.f32063LIL;
        if (this.f1026IiILI) {
            lIiI liii = this.f22112LI1;
            char[] cArr = iilili.f17906iI1II;
            if (illArr == null) {
                length = 0;
            } else {
                length = illArr.length;
            }
            liii.mo1630l(cArr, length, (int) (iilili.f32067l11IL >>> 32));
        }
    }

    @Override // p259llii.iILLL1
    public void lILIlI() {
        super.lILIlI();
        int i = this.f33868ILil;
        if (i == 32 || i == 25) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = this.f20220lLi1LL[this.f33869Ilil];
            if (iL1Iii instanceof C3733ILl) {
                this.f1025IlILil.ILil(iL1Iii, this.f33865IL1Iii.f20104il - 1);
                llLil1l();
            }
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public void mo1601lIiILl1(boolean z) {
        super.mo1601lIiILl1(z);
        LlILli11(this.f33865IL1Iii.f20104il);
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
    public void mo16031ILLL1() {
        int length;
        super.mo16031ILLL1();
        iILilI iilili = (iILilI) this.f33883LlLI1[this.f33882Lil];
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = iilili.f32063LIL;
        if (this.f1026IiILI) {
            lIiI liii = this.f22112LI1;
            char[] cArr = iilili.f17906iI1II;
            if (illArr == null) {
                length = 0;
            } else {
                length = illArr.length;
            }
            liii.mo1630l(cArr, length, (int) (iilili.f32067l11IL >>> 32));
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨L1I, reason: contains not printable characters */
    public void mo1606L1I(boolean z) {
        super.mo1606L1I(z);
        LlILli11(this.f33865IL1Iii.f20104il);
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨l丨l, reason: contains not printable characters */
    public void mo1612ll() {
        int length;
        super.mo1612ll();
        iILilI iilili = (iILilI) this.f33883LlLI1[this.f33882Lil];
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = iilili.f32063LIL;
        if (this.f1026IiILI) {
            lIiI liii = this.f22112LI1;
            char[] cArr = iilili.f17906iI1II;
            if (illArr == null) {
                length = 0;
            } else {
                length = illArr.length;
            }
            liii.mo1630l(cArr, length, (int) (iilili.f32067l11IL >>> 32));
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public void mo1614I() {
        super.mo1614I();
        int i = this.f33868ILil;
        if (i == 32 || i == 25) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = this.f20220lLi1LL[this.f33869Ilil];
            if (iL1Iii instanceof C3733ILl) {
                this.f1025IlILil.ILil(iL1Iii, this.f33865IL1Iii.f20104il - 1);
                llLil1l();
            }
        }
    }

    @Override // p259llii.iILLL1
    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void mo1615LLlI1() {
        super.mo1615LLlI1();
        Annotation annotation = (Annotation) this.f33883LlLI1[this.f33882Lil];
        if (this.f1026IiILI) {
            this.f22112LI1.mo1628il(annotation.f18144i1i.lILIlI(), annotation.f32219ilIlIiI, annotation.f32218ILiL);
        }
    }
}
