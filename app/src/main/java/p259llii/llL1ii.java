package p259llii;

import org.apache.commons.io.IOUtils;
import p046LIIi.ILil;
import p185lil.L111;
import p185lil.L1iI1;
import p185lil.LL;
import p185lil.iI1LI;
import p185lil.iIl1il;
import p185lil.l1Lll;
import p185lil.li;

/* JADX INFO: renamed from: 丨llii丨.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class llL1ii extends AbstractC3813il {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f33916ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public lL[] f20255ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public iIlLiL[] f20256IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f33917Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public L1iI1 f33918LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public LlLLL[] f20257Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f20258L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f20259iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f20260lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILL[] f20261lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11L[] f20262il;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m16902IIi(L1iI1 l1iI1) {
        int i = this.f20259iILLL1;
        if (i > 0) {
            int i2 = l1iI1.f17867iI1II;
            L111[] l111Arr = new L111[i + i2];
            int i3 = 0;
            if (i2 > 0) {
                System.arraycopy(l1iI1.f32014I1LI11, 0, l111Arr, 0, i2);
            } else {
                i2 = 0;
            }
            while (i3 < this.f20259iILLL1) {
                l111Arr[i2] = (L111) this.f20261lLi1LL[i3].m16507();
                i3++;
                i2++;
            }
            l1iI1.f32014I1LI11 = l111Arr;
            l1iI1.f17867iI1II = i2;
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public AbstractC3813il mo16903IL(l1Lll l1lll, int i) {
        return l1lll instanceof L111 ? m16912LLlI1((L111) l1lll, i) : l1lll instanceof iIl1il ? m16911((iIl1il) l1lll, i) : l1lll instanceof li ? m16909l1IIi1((li) l1lll, i) : l1lll instanceof iI1LI ? llI((iI1LI) l1lll, i) : l1lll instanceof LL ? m16907L1l((LL) l1lll, i) : this;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m16904L11(L1iI1 l1iI1) {
        int i = this.f20260lIiI;
        if (i > 0) {
            int i2 = l1iI1.f17866i1i;
            LL[] llArr = new LL[i + i2];
            int i3 = 0;
            if (i2 > 0) {
                System.arraycopy(l1iI1.f32016LIIiL, 0, llArr, 0, i2);
            } else {
                i2 = 0;
            }
            while (i3 < this.f20260lIiI) {
                llArr[i2] = this.f20257Ll1[i3].m16619();
                i3++;
                i2++;
            }
            l1iI1.f32016LIIiL = llArr;
            l1iI1.f17866i1i = i2;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m16905LIll(L1iI1 l1iI1) {
        int i = this.f20258L11I;
        if (i > 0) {
            int i2 = l1iI1.f17870I1IlL;
            iIl1il[] iil1ilArr = new iIl1il[i + i2];
            int i3 = 0;
            if (i2 > 0) {
                System.arraycopy(l1iI1.f32014I1LI11, 0, iil1ilArr, 0, i2);
            } else {
                i2 = 0;
            }
            while (i3 < this.f20258L11I) {
                iil1ilArr[i2] = (iIl1il) this.f20256IiL[i3].m16507();
                i3++;
                i2++;
            }
            l1iI1.f32023ii1IlLLL = iil1ilArr;
            l1iI1.f17870I1IlL = i2;
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public L1iI1 m16906LlIl() {
        m16902IIi(this.f33918LlLI1);
        m16905LIll(this.f33918LlLI1);
        m16908ill(this.f33918LlLI1);
        m16904L11(this.f33918LlLI1);
        m16913(this.f33918LlLI1);
        return this.f33918LlLI1;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m16908ill(L1iI1 l1iI1) {
        int i = this.f33916ILL;
        if (i > 0) {
            int i2 = l1iI1.f32017LIL;
            li[] liVarArr = new li[i + i2];
            int i3 = 0;
            if (i2 > 0) {
                System.arraycopy(l1iI1.f32027liliiL1, 0, liVarArr, 0, i2);
            } else {
                i2 = 0;
            }
            while (i3 < this.f33916ILL) {
                liVarArr[i2] = this.f20262il[i3].m16505();
                i3++;
                i2++;
            }
            l1iI1.f32027liliiL1 = liVarArr;
            l1iI1.f32017LIL = i2;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public AbstractC3813il m16909l1IIi1(li liVar, int i) {
        I11L[] i11lArr = this.f20262il;
        if (i11lArr == null) {
            this.f20262il = new I11L[5];
            this.f33916ILL = 0;
        } else {
            int i2 = this.f33916ILL;
            if (i2 == i11lArr.length) {
                I11L[] i11lArr2 = new I11L[i2 * 2];
                this.f20262il = i11lArr2;
                System.arraycopy(i11lArr, 0, i11lArr2, 0, i2);
            }
        }
        I11L i11l = new I11L(liVar, this, i);
        I11L[] i11lArr3 = this.f20262il;
        int i3 = this.f33916ILL;
        this.f33916ILL = i3 + 1;
        i11lArr3[i3] = i11l;
        return this;
    }

    public AbstractC3813il llI(iI1LI ii1li, int i) {
        lL[] lLVarArr = this.f20255ILl;
        if (lLVarArr == null) {
            this.f20255ILl = new lL[5];
            this.f33917Lil = 0;
        } else {
            int i2 = this.f33917Lil;
            if (i2 == lLVarArr.length) {
                lL[] lLVarArr2 = new lL[i2 * 2];
                this.f20255ILl = lLVarArr2;
                System.arraycopy(lLVarArr, 0, lLVarArr2, 0, i2);
            }
        }
        lL lLVar = new lL(ii1li, this, i);
        lL[] lLVarArr3 = this.f20255ILl;
        int i3 = this.f33917Lil;
        this.f33917Lil = i3 + 1;
        lLVarArr3[i3] = lLVar;
        return lLVar;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m16910iILLl(LL ll2, int i) {
        LlLLL[] llLLLArr = this.f20257Ll1;
        if (llLLLArr == null) {
            this.f20257Ll1 = new LlLLL[5];
            this.f20260lIiI = 0;
        } else {
            int i2 = this.f20260lIiI;
            if (i2 == llLLLArr.length) {
                LlLLL[] llLLLArr2 = new LlLLL[i2 * 2];
                this.f20257Ll1 = llLLLArr2;
                System.arraycopy(llLLLArr, 0, llLLLArr2, 0, i2);
            }
        }
        LlLLL llLLL = new LlLLL(ll2, this, i);
        LlLLL[] llLLLArr3 = this.f20257Ll1;
        int i3 = this.f20260lIiI;
        this.f20260lIiI = i3 + 1;
        llLLLArr3[i3] = llLLL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        StringBuffer stringBuffer = new StringBuffer(I11li1(i));
        stringBuffer.append("Recovered module:\n");
        stringBuffer.append("module ");
        stringBuffer.append(ILil.m1959iILLL1(this.f33918LlLI1.f17872II));
        stringBuffer.append(" {");
        if (this.f20259iILLL1 > 0) {
            for (int i2 = 0; i2 < this.f20259iILLL1; i2++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20261lLi1LL[i2].mo16504lL(i + 1));
            }
        }
        if (this.f33916ILL > 0) {
            for (int i3 = 0; i3 < this.f33916ILL; i3++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20262il[i3].mo16504lL(i + 1));
            }
        }
        if (this.f20260lIiI > 0) {
            for (int i4 = 0; i4 < this.f20260lIiI; i4++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20257Ll1[i4].mo16504lL(i + 1));
            }
        }
        if (this.f33917Lil > 0) {
            for (int i5 = 0; i5 < this.f33917Lil; i5++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20255ILl[i5].mo16504lL(i + 1));
            }
        }
        stringBuffer.append("\n}");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m16913(L1iI1 l1iI1) {
        int i = this.f33917Lil;
        if (i > 0) {
            int i2 = l1iI1.f17864Ill;
            iI1LI[] ii1liArr = new iI1LI[i + i2];
            int i3 = 0;
            if (i2 > 0) {
                System.arraycopy(l1iI1.f32021LlIILI, 0, ii1liArr, 0, i2);
            } else {
                i2 = 0;
            }
            while (i3 < this.f33917Lil) {
                ii1liArr[i2] = this.f20255ILl[i3].m16917();
                i3++;
                i2++;
            }
            l1iI1.f32021LlIILI = ii1liArr;
            l1iI1.f17864Ill = i2;
        }
    }

    public llL1ii(L1iI1 l1iI1, AbstractC3813il abstractC3813il, int i) {
        super(abstractC3813il, i);
        this.f33918LlLI1 = l1iI1;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public AbstractC3813il m16907L1l(LL ll2, int i) {
        m16910iILLl(ll2, i);
        return this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        m16906LlIl();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public AbstractC3813il m16911(iIl1il iil1il, int i) {
        iIlLiL();
        iIlLiL[] iillilArr = this.f20256IiL;
        if (iillilArr == null) {
            this.f20256IiL = new iIlLiL[5];
            this.f20258L11I = 0;
        } else {
            int i2 = this.f20258L11I;
            if (i2 == iillilArr.length) {
                iIlLiL[] iillilArr2 = new iIlLiL[i2 * 2];
                this.f20256IiL = iillilArr2;
                System.arraycopy(iillilArr, 0, iillilArr2, 0, i2);
            }
        }
        iIlLiL iillil = new iIlLiL(iil1il, this, i);
        iIlLiL[] iillilArr3 = this.f20256IiL;
        int i3 = this.f20258L11I;
        this.f20258L11I = i3 + 1;
        iillilArr3[i3] = iillil;
        return iillil;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public AbstractC3813il m16912LLlI1(L111 l111, int i) {
        iIlLiL();
        ILL[] illArr = this.f20261lLi1LL;
        if (illArr == null) {
            this.f20261lLi1LL = new ILL[5];
            this.f20259iILLL1 = 0;
        } else {
            int i2 = this.f20259iILLL1;
            if (i2 == illArr.length) {
                ILL[] illArr2 = new ILL[i2 * 2];
                this.f20261lLi1LL = illArr2;
                System.arraycopy(illArr, 0, illArr2, 0, i2);
            }
        }
        ILL ill = new ILL(l111, this, i);
        ILL[] illArr3 = this.f20261lLi1LL;
        int i3 = this.f20259iILLL1;
        this.f20259iILLL1 = i3 + 1;
        illArr3[i3] = ill;
        return ill;
    }
}
