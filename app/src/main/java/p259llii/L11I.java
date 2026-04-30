package p259llii;

import java.util.HashSet;
import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import p185lil.C3706ILl;
import p185lil.IL11L;

/* JADX INFO: renamed from: 丨llii丨.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class L11I extends llliI {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f33844ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f20151ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public C3706ILl f20152IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public IiL[] f33845Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f33846LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Lil f20153Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public llliI[] f20154L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f20155lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f20156il;

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il Ilil(IL11L il11l, int i) {
        return m16618(il11l, i, false);
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: I丨iL */
    public AbstractC3813il mo16540IiL(I11li1 i11li1, int i) {
        return llI(i11li1, i, false);
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public AbstractC3813il mo16543L11I(L111 l111, int i) {
        return m16615l1IIi1(l111, i, false);
    }

    @Override // p259llii.AbstractC3813il
    public void iIlLiL() {
        this.f33845Lil = null;
        this.f33846LlLI1 = 0;
        this.f20155lIiI = 0;
        this.f20151ILl = -1;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public boolean m16612IIi(L111 l111) {
        return (((l111 instanceof Lil) && ((Lil) l111).f32260LlIILI == null) || l111.f32218ILiL == 0) ? false : true;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public C3706ILl m16613LIll(int i, Set set) {
        int i2;
        int i3;
        int i4;
        int i5;
        ILL ill;
        if (!this.f33844ILL || (i2 = this.f20156il) == 0) {
            return null;
        }
        L111[] l111Arr = new L111[i2];
        llliI lllii = this.f20154L11I[i2 - 1];
        LlLI1 llLI1M16914ILl = m16914ILl();
        C3811ILl c3811ILlM16915lIiI = m16915lIiI();
        if (llLI1M16914ILl != null) {
            ILil iLil = llLI1M16914ILl.f20142lLi1LL;
            i3 = iLil.f18155lIliI;
            if (c3811ILlM16915lIiI != null) {
                int i6 = iLil.f32219ilIlIiI;
                C3733ILl c3733ILl = c3811ILlM16915lIiI.f20149lLi1LL;
                if (i6 < c3733ILl.f32219ilIlIiI) {
                    i3 = c3733ILl.f31997liliiL1;
                }
            }
        } else {
            i3 = c3811ILlM16915lIiI != null ? c3811ILlM16915lIiI.f20149lLi1LL.f31997liliiL1 : this.f20152IiL.f32218ILiL - 1;
        }
        if (lllii instanceof Lil) {
            I11li1 i11li1 = ((Lil) lllii).f20130Ll1;
            if (i11li1.f31997liliiL1 == 0) {
                i11li1.f31997liliiL1 = i3;
                i11li1.f31992I1LI11 = i3;
            }
        } else if (lllii instanceof L11I) {
            C3706ILl c3706ILl = ((L11I) lllii).f20152IiL;
            if (c3706ILl.f32218ILiL == 0) {
                c3706ILl.f32218ILiL = i3;
            }
        } else if (!(lllii instanceof l)) {
            L111 l111 = lllii.f20254lLi1LL;
            if (l111.f32218ILiL == 0) {
                l111.f32218ILiL = i3;
            }
        }
        int i7 = this.f20152IiL.f32219ilIlIiI;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i4 = this.f20156il;
            if (i8 >= i4) {
                break;
            }
            L111 l111Mo16606LLlI1 = this.f20154L11I[i8].mo16606LLlI1(i, set);
            if (l111Mo16606LLlI1 != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= i8) {
                        int i11 = i9 + 1;
                        l111Arr[i9] = l111Mo16606LLlI1;
                        if (!(l111Mo16606LLlI1 instanceof I11li1) ? !(!(l111Mo16606LLlI1 instanceof IL11L) ? (i5 = l111Mo16606LLlI1.f32218ILiL) <= i7 : (i5 = ((IL11L) l111Mo16606LLlI1).f17835lilIL) <= i7) : (i5 = ((I11li1) l111Mo16606LLlI1).f31997liliiL1) > i7) {
                            i7 = i5;
                        }
                        i9 = i11;
                    } else {
                        L111 l1112 = l111Arr[i10];
                        if (!(l1112 instanceof I11li1) || (ill = ((I11li1) l1112).f31996ii1IlLLL) == null || l111Mo16606LLlI1.f32219ilIlIiI < ill.f32219ilIlIiI || l111Mo16606LLlI1.f32218ILiL > ill.f32218ILiL) {
                            i10++;
                        }
                    }
                }
            }
            i8++;
        }
        if (i9 == 0) {
            return null;
        }
        if (i9 != i4) {
            L111[] l111Arr2 = new L111[i9];
            this.f20152IiL.f31998I1LI11 = l111Arr2;
            System.arraycopy(l111Arr, 0, l111Arr2, 0, i9);
        } else {
            this.f20152IiL.f31998I1LI11 = l111Arr;
        }
        C3706ILl c3706ILl2 = this.f20152IiL;
        if (c3706ILl2.f32218ILiL == 0) {
            if (i7 < i3) {
                c3706ILl2.f32218ILiL = i3;
                return c3706ILl2;
            }
            c3706ILl2.f32218ILiL = i7;
        }
        return c3706ILl2;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo16542Ll1(int i, int i2) {
        this.f20155lIiI = i | this.f20155lIiI;
        if (this.f20151ILl < 0) {
            this.f20151ILl = i2;
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m16614L1l(llliI lllii) {
        llliI[] llliiArr = this.f20154L11I;
        if (llliiArr == null) {
            this.f20154L11I = new llliI[5];
            this.f20156il = 0;
        } else {
            int i = this.f20156il;
            if (i == llliiArr.length) {
                llliI[] llliiArr2 = new llliI[i * 2];
                this.f20154L11I = llliiArr2;
                System.arraycopy(llliiArr, 0, llliiArr2, 0, i);
            }
        }
        llliI[] llliiArr3 = this.f20154L11I;
        int i2 = this.f20156il;
        this.f20156il = i2 + 1;
        llliiArr3[i2] = lllii;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨lLLL */
    public AbstractC3813il mo16544LlLLL(int i, int i2) {
        C3706ILl c3706ILl = new C3706ILl(0);
        c3706ILl.f32219ilIlIiI = m16916lIlii().f33865IL1Iii.f20086L11I;
        return IL1Iii(c3706ILl, 1);
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: lI丨II */
    public void mo16506lIII() {
        m16613LIll(0, new HashSet());
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: ll丨L1ii */
    public IL1Iii mo16549llL1ii() {
        return this.f20152IiL;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public AbstractC3813il mo16616lLi1LL(ILil iLil, int i) {
        AbstractC3813il abstractC3813il = this.f33923IL1Iii;
        if (abstractC3813il != null && (abstractC3813il instanceof LlLI1)) {
            LlLI1 llLI1 = (LlLI1) abstractC3813il;
            if (llLI1.f20139lIiI == this && llLI1.f33923IL1Iii == null) {
                iIlLiL();
                return this;
            }
        }
        return super.mo16616lLi1LL(iLil, i);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m16617iILLl(IiL[] iiLArr, int i, int i2, int i3) {
        this.f33845Lil = iiLArr;
        this.f33846LlLI1 = i;
        this.f20155lIiI = i2;
        this.f20151ILl = i3;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨il */
    public AbstractC3813il mo16546il(int i, int i2, int i3, int i4) {
        IiL[] iiLArr = this.f33845Lil;
        if (iiLArr == null) {
            this.f33845Lil = new IiL[5];
            this.f33846LlLI1 = 0;
        } else {
            int i5 = this.f33846LlLI1;
            if (i5 == iiLArr.length) {
                IiL[] iiLArr2 = new IiL[i5 * 2];
                this.f33845Lil = iiLArr2;
                System.arraycopy(iiLArr, 0, iiLArr2, 0, i5);
            }
        }
        IiL iiL = new IiL(i, i2, i3, this, i4);
        IiL[] iiLArr3 = this.f33845Lil;
        int i6 = this.f33846LlLI1;
        this.f33846LlLI1 = i6 + 1;
        iiLArr3[i6] = iiL;
        return iiL;
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        StringBuffer stringBuffer = new StringBuffer(I11li1(i));
        stringBuffer.append("Recovered block:\n");
        int i2 = i + 1;
        this.f20152IiL.LLL(i2, stringBuffer);
        if (this.f20154L11I != null) {
            for (int i3 = 0; i3 < this.f20156il; i3++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20154L11I[i3].mo16504lL(i2));
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public AbstractC3813il m16618(IL11L il11l, int i, boolean z) {
        int i2 = this.f20152IiL.f32218ILiL;
        if (i2 == 0 || il11l.f17830ILi <= i2) {
            l lVar = new l(il11l, this, i);
            int i3 = this.f33846LlLI1;
            if (i3 > 0) {
                lVar.m16920l1IIi1(this.f33845Lil, i3, this.f20155lIiI, this.f20151ILl);
            }
            iIlLiL();
            m16614L1l(lVar);
            if (il11l.f17835lilIL == 0) {
                return lVar;
            }
        } else {
            iIlLiL();
            if (!z) {
                return this.f33923IL1Iii.Ilil(il11l, i);
            }
        }
        return this;
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public AbstractC3813il mo165481(int i, int i2) {
        int i3 = this.f33924ILil - 1;
        this.f33924ILil = i3;
        if (i3 > 0 || this.f33923IL1Iii == null) {
            return this;
        }
        mo16541L111(i, i2);
        LlLI1 llLI1M16914ILl = m16914ILl();
        if (llLI1M16914ILl != null && llLI1M16914ILl.f20139lIiI == this) {
            return this.f33923IL1Iii.mo165481(i, i2);
        }
        C3811ILl c3811ILlM16915lIiI = m16915lIiI();
        return (c3811ILlM16915lIiI == null || c3811ILlM16915lIiI.f33756LlLI1 != this) ? this.f33923IL1Iii : this.f33923IL1Iii.mo165481(i, i2);
    }

    public L11I(C3706ILl c3706ILl, AbstractC3813il abstractC3813il, int i) {
        super(c3706ILl, abstractC3813il, i);
        this.f33844ILL = false;
        this.f20151ILl = -1;
        this.f20152IiL = c3706ILl;
        this.f33922I1I = true;
        this.f33844ILL = m16916lIlii().f202231 || m16916lIlii().f20212iILiiLl;
    }

    @Override // p259llii.llliI, p259llii.AbstractC3813il
    public AbstractC3813il IL1Iii(C3706ILl c3706ILl, int i) {
        iIlLiL();
        int i2 = this.f20152IiL.f32218ILiL;
        if (i2 != 0 && c3706ILl.f32219ilIlIiI > i2) {
            return this.f33923IL1Iii.IL1Iii(c3706ILl, i);
        }
        L11I l11i = new L11I(c3706ILl, this, i);
        llliI lllii = this.f20153Ll1;
        if (lllii != null) {
            l11i.m16614L1l(lllii);
            this.f20153Ll1 = null;
        }
        if (m16916lIlii().f20212iILiiLl) {
            ILL(l11i);
        }
        m16614L1l(l11i);
        if (c3706ILl.f32218ILiL == 0) {
            return l11i;
        }
        return this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: iI丨LLL1 */
    public AbstractC3813il mo16545iILLL1(C3733ILl c3733ILl, int i) {
        TypeReference typeReference;
        iIlLiL();
        if ((c3733ILl.f17849I1l & (-17)) == 0 && (typeReference = c3733ILl.f17850Ill) != null) {
            char[][] cArrLILIlI = typeReference.lILIlI();
            if (cArrLILIlI.length != 1 || !p046LIIi.ILil.I11li1(cArrLILIlI[0], org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1.mo550LIIlL())) {
                int i2 = this.f20152IiL.f32218ILiL;
                if (i2 != 0 && c3733ILl.f31993LIIiL > i2) {
                    return this.f33923IL1Iii.mo16545iILLL1(c3733ILl, i);
                }
                return this;
            }
        }
        LL1IL(iIi1(c3733ILl.f31993LIIiL - 1));
        return this.f33923IL1Iii.mo16545iILLL1(c3733ILl, i);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public AbstractC3813il m16615l1IIi1(L111 l111, int i, boolean z) {
        iIlLiL();
        int i2 = this.f20152IiL.f32218ILiL;
        if (i2 != 0 && l111.f32219ilIlIiI > i2) {
            if (!z) {
                return this.f33923IL1Iii.mo16543L11I(l111, i);
            }
        } else {
            llliI lllii = new llliI(l111, this, i);
            m16614L1l(lllii);
            if (!m16612IIi(l111)) {
                return lllii;
            }
        }
        return this;
    }

    public AbstractC3813il llI(I11li1 i11li1, int i, boolean z) {
        if (!i11li1.lLIL1()) {
            int i2 = this.f20152IiL.f32218ILiL;
            if (i2 != 0 && i11li1.f31993LIIiL > i2) {
                iIlLiL();
                if (!z) {
                    return this.f33923IL1Iii.mo16540IiL(i11li1, i);
                }
            } else {
                Lil lil = new Lil(i11li1, this, i);
                int i3 = this.f33846LlLI1;
                if (i3 > 0) {
                    lil.m16605(this.f33845Lil, i3, this.f20155lIiI, this.f20151ILl);
                }
                iIlLiL();
                if (i11li1 instanceof I1I) {
                    this.f20153Ll1 = lil;
                    return this;
                }
                m16614L1l(lil);
                if (i11li1.f31997liliiL1 == 0) {
                    return lil;
                }
            }
        }
        return this;
    }

    @Override // p259llii.llliI
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public L111 mo16606LLlI1(int i, Set set) {
        return m16613LIll(i, set);
    }
}
