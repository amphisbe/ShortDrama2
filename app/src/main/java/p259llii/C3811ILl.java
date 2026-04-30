package p259llii;

import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import p185lil.C3706ILl;
import p185lil.IL11L;
import p185lil.LIll;

/* JADX INFO: renamed from: 丨llii丨.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3811ILl extends Ll1 {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public l[] f19999ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f33755Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public L11I f33756LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public IiL[] f33757iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public int f33758iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f20000lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f20001llL1ii;

    public C3811ILl(C3733ILl c3733ILl, AbstractC3813il abstractC3813il, int i) {
        this(c3733ILl, abstractC3813il, i, null);
    }

    @Override // p259llii.AbstractC3813il
    public void iIlLiL() {
        this.f33757iIi1 = null;
        this.f33758iIlLiL = 0;
        this.f20001llL1ii = 0;
        this.f20000lIlii = -1;
    }

    public C3811ILl(C3733ILl c3733ILl, AbstractC3813il abstractC3813il, int i, iILLL1 iilll1) {
        super(c3733ILl, abstractC3813il, i, iilll1);
        this.f20000lIlii = -1;
        this.f33922I1I = true;
    }

    @Override // p259llii.AbstractC3813il
    public AbstractC3813il IL1Iii(C3706ILl c3706ILl, int i) {
        int i2 = this.f20149lLi1LL.f31997liliiL1;
        if (i2 > 0 && c3706ILl.f32219ilIlIiI > i2) {
            iIlLiL();
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            return abstractC3813il == null ? this : abstractC3813il.IL1Iii(c3706ILl, i);
        }
        if (!this.f33922I1I) {
            this.f33922I1I = true;
            this.f33924ILil++;
        }
        L11I l11i = this.f33756LlLI1;
        if (l11i != null) {
            l11i.f20152IiL.f32218ILiL = 0;
            return c3706ILl.f32218ILiL == 0 ? l11i : l11i.m16615l1IIi1(c3706ILl, i, true);
        }
        L11I l11i2 = new L11I(c3706ILl, this, i);
        this.f33756LlLI1 = l11i2;
        return l11i2;
    }

    @Override // p259llii.Ll1, p259llii.AbstractC3813il
    public AbstractC3813il Ilil(IL11L il11l, int i) {
        int i2 = this.f20149lLi1LL.f31997liliiL1;
        if (i2 != 0 && il11l.f17830ILi > i2) {
            iIlLiL();
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            return abstractC3813il == null ? this : abstractC3813il.Ilil(il11l, i);
        }
        if ((il11l.f18149lILiL & 256) != 0 || m16916lIlii().f202231 || m16916lIlii().f20212iILiiLl) {
            C3706ILl c3706ILl = new C3706ILl(0);
            c3706ILl.f32219ilIlIiI = ((LIll) this.f20149lLi1LL).f32219ilIlIiI;
            AbstractC3813il abstractC3813ilIL1Iii = IL1Iii(c3706ILl, 1);
            L11I l11i = this.f33756LlLI1;
            if (l11i != null) {
                l11i.m16617iILLl(this.f33757iIi1, this.f33758iIlLiL, this.f20001llL1ii, this.f20000lIlii);
            }
            iIlLiL();
            return abstractC3813ilIL1Iii.Ilil(il11l, i);
        }
        l[] lVarArr = this.f19999ILl;
        if (lVarArr == null) {
            this.f19999ILl = new l[5];
            this.f33755Lil = 0;
        } else {
            int i3 = this.f33755Lil;
            if (i3 == lVarArr.length) {
                l[] lVarArr2 = new l[i3 * 2];
                this.f19999ILl = lVarArr2;
                System.arraycopy(lVarArr, 0, lVarArr2, 0, i3);
            }
        }
        l lVar = new l(il11l, this, i);
        l[] lVarArr3 = this.f19999ILl;
        int i4 = this.f33755Lil;
        this.f33755Lil = i4 + 1;
        lVarArr3[i4] = lVar;
        int i5 = this.f33758iIlLiL;
        if (i5 > 0) {
            lVar.m16920l1IIi1(this.f33757iIi1, i5, this.f20001llL1ii, this.f20000lIlii);
        }
        iIlLiL();
        if (!this.f33922I1I) {
            this.f33922I1I = true;
            this.f33924ILil++;
        }
        return lVar;
    }

    @Override // p259llii.Ll1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public AbstractC3813il mo16540IiL(I11li1 i11li1, int i) {
        int i2 = this.f20149lLi1LL.f31997liliiL1;
        if (i2 != 0 && i11li1.f31993LIIiL > i2) {
            iIlLiL();
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            return abstractC3813il == null ? this : abstractC3813il.mo16540IiL(i11li1, i);
        }
        L11I l11i = this.f33756LlLI1;
        if (l11i != null) {
            l11i.m16617iILLl(this.f33757iIi1, this.f33758iIlLiL, this.f20001llL1ii, this.f20000lIlii);
            iIlLiL();
            return this.f33756LlLI1.llI(i11li1, i, true);
        }
        C3706ILl c3706ILl = new C3706ILl(0);
        c3706ILl.f32219ilIlIiI = ((LIll) this.f20149lLi1LL).f32219ilIlIiI;
        AbstractC3813il abstractC3813ilIL1Iii = IL1Iii(c3706ILl, 1);
        if (this.f33924ILil > 0) {
            for (int i3 = 0; i3 < this.f33924ILil - 1; i3++) {
                abstractC3813ilIL1Iii = abstractC3813ilIL1Iii.IL1Iii(new C3706ILl(0), 1);
            }
            this.f33924ILil = 1;
        }
        return abstractC3813ilIL1Iii.mo16540IiL(i11li1, i);
    }

    @Override // p259llii.Ll1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void mo16541L111(int i, int i2) {
        C3733ILl c3733ILl = this.f20149lLi1LL;
        if (c3733ILl.f31997liliiL1 == 0) {
            LIll lIll = (LIll) c3733ILl;
            if (m16916lIlii().f33890ill1LI1l >= i2) {
                if (lIll.f17880ILi < m16916lIlii().f33863I1IILIIL) {
                    lIll.f31997liliiL1 = m16916lIlii().f33863I1IILIIL;
                } else {
                    lIll.f31997liliiL1 = lIll.f17880ILi;
                }
                if (lIll.f17880ILi < m16916lIlii().f33891l1Lll) {
                    lIll.f17881lilIL = m16916lIlii().f33891l1Lll;
                } else {
                    lIll.f17881lilIL = lIll.f17880ILi;
                }
            } else {
                int i3 = lIll.f31993LIIiL;
                if (i2 < i3) {
                    lIll.f31997liliiL1 = i3;
                    lIll.f17881lilIL = i3;
                } else {
                    lIll.f31997liliiL1 = i2;
                    lIll.f17881lilIL = i - 1;
                }
                int i4 = lIll.f17880ILi;
                int i5 = lIll.f31997liliiL1;
                if (i4 > i5) {
                    lIll.f17880ILi = i5;
                    C3706ILl c3706ILl = lIll.f32039l1LIiIl;
                    if (c3706ILl != null) {
                        c3706ILl.f32219ilIlIiI = i3;
                    }
                }
            }
            C3706ILl c3706ILl2 = lIll.f32039l1LIiIl;
            if (c3706ILl2 != null) {
                c3706ILl2.f32218ILiL = lIll.f31997liliiL1;
            }
        }
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void mo16542Ll1(int i, int i2) {
        this.f20001llL1ii = i | this.f20001llL1ii;
        if (this.f20000lIlii < 0) {
            this.f20000lIlii = i2;
        }
    }

    @Override // p259llii.Ll1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public AbstractC3813il mo16543L11I(L111 l111, int i) {
        int i2 = this.f20149lLi1LL.f31997liliiL1;
        if (i2 != 0 && l111.f32219ilIlIiI > i2) {
            iIlLiL();
            AbstractC3813il abstractC3813il = this.f33923IL1Iii;
            return abstractC3813il == null ? this : abstractC3813il.mo16543L11I(l111, i);
        }
        C3706ILl c3706ILl = new C3706ILl(0);
        c3706ILl.f32219ilIlIiI = ((LIll) this.f20149lLi1LL).f32219ilIlIiI;
        AbstractC3813il abstractC3813ilIL1Iii = IL1Iii(c3706ILl, 1);
        L11I l11i = this.f33756LlLI1;
        if (l11i != null) {
            l11i.m16617iILLl(this.f33757iIi1, this.f33758iIlLiL, this.f20001llL1ii, this.f20000lIlii);
        }
        iIlLiL();
        return abstractC3813ilIL1Iii.mo16543L11I(l111, i);
    }

    @Override // p259llii.Ll1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public AbstractC3813il mo16544LlLLL(int i, int i2) {
        this.f33924ILil++;
        return this;
    }

    @Override // p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AbstractC3813il mo16546il(int i, int i2, int i3, int i4) {
        IiL[] iiLArr = this.f33757iIi1;
        if (iiLArr == null) {
            this.f33757iIi1 = new IiL[5];
            this.f33758iIlLiL = 0;
        } else {
            int i5 = this.f33758iIlLiL;
            if (i5 == iiLArr.length) {
                IiL[] iiLArr2 = new IiL[i5 * 2];
                this.f33757iIi1 = iiLArr2;
                System.arraycopy(iiLArr, 0, iiLArr2, 0, i5);
            }
        }
        IiL iiL = new IiL(i, i2, i3, this, i4);
        IiL[] iiLArr3 = this.f33757iIi1;
        int i6 = this.f33758iIlLiL;
        this.f33758iIlLiL = i6 + 1;
        iiLArr3[i6] = iiL;
        return iiL;
    }

    @Override // p259llii.Ll1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨lL */
    public String mo16504lL(int i) {
        StringBuffer stringBuffer = new StringBuffer(I11li1(i));
        stringBuffer.append("Recovered initializer:\n");
        int i2 = i + 1;
        this.f20149lLi1LL.LLL(i2, stringBuffer);
        if (this.f20144IiL != null) {
            for (int i3 = 0; i3 < this.f20146L11I; i3++) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(this.f20144IiL[i3].mo16504lL(i2));
            }
        }
        if (this.f33756LlLI1 != null) {
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            stringBuffer.append(this.f33756LlLI1.mo16504lL(i2));
        }
        return stringBuffer.toString();
    }

    @Override // p259llii.Ll1
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public C3733ILl mo16547(int i, Set set) {
        L11I l11i = this.f33756LlLI1;
        if (l11i != null) {
            C3706ILl c3706ILlM16613LIll = l11i.m16613LIll(i, set);
            if (c3706ILlM16613LIll != null) {
                LIll lIll = (LIll) this.f20149lLi1LL;
                lIll.f32039l1LIiIl = c3706ILlM16613LIll;
                if (lIll.f31997liliiL1 == 0) {
                    int i2 = c3706ILlM16613LIll.f32218ILiL;
                    lIll.f31997liliiL1 = i2;
                    lIll.f17881lilIL = i2;
                }
            }
            if (this.f33755Lil > 0) {
                this.f20149lLi1LL.f18149lILiL |= 2;
            }
        }
        C3733ILl c3733ILl = this.f20149lLi1LL;
        if (c3733ILl.f32218ILiL == 0) {
            c3733ILl.f32218ILiL = c3733ILl.f31997liliiL1;
        }
        return c3733ILl;
    }

    @Override // p259llii.Ll1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public AbstractC3813il mo165481(int i, int i2) {
        int i3 = this.f33924ILil - 1;
        this.f33924ILil = i3;
        if (i3 > 0 || this.f33923IL1Iii == null) {
            return this;
        }
        mo16541L111(i, i2);
        return this.f33923IL1Iii;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    @Override // p259llii.Ll1, p259llii.AbstractC3813il
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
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
            if (r0 != 0) goto L39
            org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference r0 = r4.f17850Ill
            if (r0 == 0) goto L39
            char[][] r0 = r0.lILIlI()
            int r2 = r0.length
            if (r2 != r1) goto L25
            r2 = 0
            r0 = r0[r2]
            Il1iLLi.LIIl丨丨L r2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1
            char[] r2 = r2.mo550LIIlL()
            boolean r0 = p046LIIi.ILil.I11li1(r0, r2)
            if (r0 == 0) goto L25
            goto L39
        L25:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL丨丨l r0 = r3.f20149lLi1LL
            int r0 = r0.f31997liliiL1
            if (r0 <= 0) goto L3d
            int r1 = r4.f31993LIIiL
            if (r1 <= r0) goto L3d
            丨llii丨.丨il r0 = r3.f33923IL1Iii
            if (r0 != 0) goto L34
            goto L3d
        L34:
            丨llii丨.丨il r4 = r0.mo16545iILLL1(r4, r5)
            return r4
        L39:
            丨llii丨.丨il r0 = r3.f33923IL1Iii
            if (r0 != 0) goto L3e
        L3d:
            return r3
        L3e:
            int r0 = r4.f31993LIIiL
            int r0 = r0 - r1
            int r0 = r3.iIi1(r0)
            r3.LL1IL(r0)
            丨llii丨.丨il r0 = r3.f33923IL1Iii
            丨llii丨.丨il r4 = r0.mo16545iILLL1(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p259llii.C3811ILl.mo16545iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL丨丨l, int):丨llii丨.丨il");
    }
}
