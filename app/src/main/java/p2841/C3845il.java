package p2841;

import LlIII.C1293il;
import java.util.List;
import java.util.Vector;
import p046LIIi.IL1Iii;
import p046LIIi.ILil;
import p259llii.C3812lIII;
import p259llii.LL1IL;

/* JADX INFO: renamed from: 丨丨丨1.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3845il extends LLL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean[] f34437I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public C1293il f34438IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean[] f34439ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public IL1Iii[] f34440ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f34441Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public LL1IL f20893IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int[] f20894IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Vector f20895Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean[] f20896L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int[] f20897iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f20898lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean[] f20899il;

    @Override // p2841.LLL, p2841.AbstractC3828Ll1
    public void endVisit(LlLLL llLLL) {
        int i = this.f34441Ilil - 1;
        this.f34441Ilil = i;
        if (i <= 0) {
            I1I();
        }
        super.endVisit(llLLL);
    }

    public final void I1I() {
        int[] iArr = this.f20897iILLL1;
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        int size = this.f20895Ll1.size();
        for (int i = size - 1; i > -1; i--) {
            m17779IL((AbstractC3824IiL) this.f20895Ll1.get(i));
        }
        for (int i2 = 0; i2 < size; i2++) {
            Ilil((AbstractC3824IiL) this.f20895Ll1.get(i2));
        }
        this.f20895Ll1 = new Vector();
    }

    @Override // p2841.LLL
    public boolean ILil(AbstractC3824IiL abstractC3824IiL) {
        if (this.f34441Ilil <= 0) {
            return true;
        }
        int iI11li1 = abstractC3824IiL.I11li1();
        int iM17302ILl = (abstractC3824IiL.m17302ILl() + iI11li1) - 1;
        if (this.f20896L11I != null) {
            for (int i = 0; i < this.f20896L11I.length; i++) {
                int i2 = this.f20894IiL[i];
                if (i2 >= iI11li1 && i2 <= iM17302ILl) {
                    return true;
                }
            }
        }
        if (this.f20899il != null) {
            int i3 = 0;
            while (true) {
                LL1IL ll1il = this.f20893IL;
                if (i3 > ll1il.f20128il) {
                    break;
                }
                if (ll1il.f33836ILL[i3] >= iI11li1 && ll1il.f20123Ll1[i3] <= iM17302ILl) {
                    return true;
                }
                i3++;
            }
        }
        if (this.f34439ILL != null) {
            int i4 = 0;
            while (true) {
                LL1IL ll1il2 = this.f20893IL;
                if (i4 > ll1il2.f33838Ilil) {
                    break;
                }
                if (ll1il2.f20125iILLL1[i4] >= iI11li1 && ll1il2.f20122IiL[i4] <= iM17302ILl) {
                    return true;
                }
                i4++;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m17779IL(AbstractC3824IiL abstractC3824IiL) {
        int[] iArrIL1Iii = this.f34438IL1Iii.IL1Iii(abstractC3824IiL.getClass());
        if (iArrIL1Iii != null) {
            int iI11li1 = (abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl()) - 1;
            int length = this.f20897iILLL1.length - 1;
            boolean z = false;
            loop0: while (true) {
                if (length <= -1) {
                    break;
                }
                boolean[] zArr = this.f20896L11I;
                if (!zArr[length] && this.f20894IiL[length] == iI11li1) {
                    zArr[length] = true;
                    for (int i : iArrIL1Iii) {
                        if (i == this.f20897iILLL1[length]) {
                            abstractC3824IiL.m17307LIll(abstractC3824IiL.m17317lIiI() | 8);
                            break loop0;
                        }
                    }
                    z = true;
                }
                length--;
            }
            if (z) {
                AbstractC3824IiL abstractC3824IiLM17318lIlii = abstractC3824IiL.m17318lIlii();
                while (abstractC3824IiLM17318lIlii != null) {
                    abstractC3824IiLM17318lIlii.m17307LIll(abstractC3824IiL.m17317lIiI() | 8);
                    abstractC3824IiLM17318lIlii = (abstractC3824IiLM17318lIlii.I11li1() + abstractC3824IiLM17318lIlii.m17302ILl()) - 1 != iI11li1 ? null : abstractC3824IiLM17318lIlii.m17318lIlii();
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[FALL_THROUGH] */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m17780lLi1LL(int r8, int r9) {
        /*
            r7 = this;
            LII丨i.IL1Iii[] r0 = r7.f34440ILil
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L5:
            if (r1 < r0) goto L8
            return r2
        L8:
            LII丨i.IL1Iii[] r3 = r7.f34440ILil
            r3 = r3[r1]
            boolean[] r4 = r7.f34437I1I
            boolean r4 = r4[r1]
            if (r4 == 0) goto L13
            goto L43
        L13:
            int r4 = r3.ILil()
            r5 = 1610612998(0x60000106, float:3.689464E19)
            r6 = 1
            if (r4 == r5) goto L2e
            switch(r4) {
                case 1610612940: goto L2e;
                case 1610612941: goto L2e;
                default: goto L20;
            }
        L20:
            switch(r4) {
                case 1610612945: goto L2e;
                case 1610612946: goto L2e;
                default: goto L23;
            }
        L23:
            switch(r4) {
                case 1610612966: goto L2e;
                case 1610612967: goto L2e;
                case 1610612968: goto L2e;
                case 1610612969: goto L2e;
                case 1610612970: goto L2e;
                case 1610612971: goto L2e;
                case 1610612972: goto L2e;
                case 1610612973: goto L2e;
                case 1610612974: goto L2e;
                case 1610612975: goto L2e;
                case 1610612976: goto L2e;
                case 1610612977: goto L2e;
                case 1610612978: goto L2e;
                default: goto L26;
            }
        L26:
            switch(r4) {
                case 1610612986: goto L2e;
                case 1610612987: goto L2e;
                case 1610612988: goto L2e;
                case 1610612989: goto L2e;
                case 1610612990: goto L2e;
                case 1610612991: goto L2e;
                case 1610612992: goto L2e;
                case 1610612993: goto L2e;
                case 1610612994: goto L2e;
                case 1610612995: goto L2e;
                case 1610612996: goto L2e;
                default: goto L29;
            }
        L29:
            boolean[] r3 = r7.f34437I1I
            r3[r1] = r6
            goto L43
        L2e:
            int r4 = r3.mo1982iILLL1()
            int r3 = r3.mo1980IL()
            if (r8 > r4) goto L3a
            if (r4 <= r9) goto L3e
        L3a:
            if (r8 > r3) goto L43
            if (r3 > r9) goto L43
        L3e:
            boolean[] r2 = r7.f34437I1I
            r2[r1] = r6
            r2 = r6
        L43:
            int r1 = r1 + 1
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: p2841.C3845il.m17780lLi1LL(int, int):boolean");
    }

    public C3845il(IL1Iii[] iL1IiiArr, LL1IL ll1il) {
        C1293il c1293il = new C1293il();
        this.f34438IL1Iii = c1293il;
        c1293il.ILil(iIi1.class, new int[]{33});
        this.f34438IL1Iii.ILil(iIlLiL.class, new int[]{67});
        this.f34438IL1Iii.ILil(I11li1.class, new int[]{-1, 67});
        this.f34438IL1Iii.ILil(C3847lL.class, new int[]{33});
        this.f34438IL1Iii.ILil(I11L.class, new int[]{67});
        this.f34438IL1Iii.ILil(llliI.class, new int[]{25});
        this.f34438IL1Iii.ILil(LlLLL.class, new int[]{33});
        this.f34438IL1Iii.ILil(L111.class, new int[]{38, 41});
        this.f34438IL1Iii.ILil(C3852LLlI1.class, new int[]{25});
        this.f34438IL1Iii.ILil(l1IIi1.class, new int[]{46});
        this.f34438IL1Iii.ILil(IIi.class, new int[]{33, 26});
        this.f34438IL1Iii.ILil(C3827LlIl.class, new int[]{25});
        this.f34438IL1Iii.ILil(IIiI.class, new int[]{25});
        this.f34438IL1Iii.ILil(C3839li11.class, new int[]{26});
        this.f34438IL1Iii.ILil(i1.class, new int[]{25});
        this.f34438IL1Iii.ILil(iILilI.class, new int[]{25});
        this.f34438IL1Iii.ILil(L1iI1.class, new int[]{25});
        this.f34438IL1Iii.ILil(iI1LI.class, new int[]{25});
        this.f34438IL1Iii.ILil(iILiiLl.class, new int[]{33});
        this.f34438IL1Iii.ILil(iI1L1Ll.class, new int[]{-1, 25});
        this.f34438IL1Iii.ILil(C3830iLiLI.class, new int[]{26});
        this.f34438IL1Iii.ILil(L1li1.class, new int[]{33});
        this.f34438IL1Iii.ILil(IL11L.class, new int[]{25});
        this.f34438IL1Iii.ILil(Ll1.class, new int[]{39});
        this.f34438IL1Iii.ILil(LIiiILi.class, new int[]{42, 43, 44, 45});
        this.f34438IL1Iii.ILil(iIIi1.class, new int[]{25});
        this.f34438IL1Iii.ILil(LLil.class, new int[]{26});
        this.f34438IL1Iii.ILil(IlL1ll1.class, new int[]{2, 3});
        this.f34438IL1Iii.ILil(LIIlL.class, new int[]{102, 111, 105, 109, 110, 107, 101, 106, 112});
        this.f34438IL1Iii.ILil(iiLL.class, new int[]{25});
        this.f34438IL1Iii.ILil(iL11ll.class, new int[]{22});
        this.f34438IL1Iii.ILil(C3835l11.class, new int[]{25});
        this.f34438IL1Iii.ILil(i1iL1.class, new int[]{47});
        this.f34438IL1Iii.ILil(C3836l1L.class, new int[]{25});
        this.f34438IL1Iii.ILil(illl.class, new int[]{26});
        this.f34438IL1Iii.ILil(C3829iIL.class, new int[]{63});
        this.f34438IL1Iii.ILil(IiILI.class, new int[]{33});
        this.f34438IL1Iii.ILil(C3850IiL.class, new int[]{33});
        this.f34438IL1Iii.ILil(IiL.class, new int[]{35});
        this.f34438IL1Iii.ILil(LIIIiI.class, new int[]{25});
        this.f34438IL1Iii.ILil(C3851I.class, new int[]{33});
        this.f34438IL1Iii.ILil(Lii1ii.class, new int[]{68});
        this.f34438IL1Iii.ILil(il1L.class, new int[]{25});
        this.f34441Ilil = 0;
        this.f20895Ll1 = new Vector();
        this.f34440ILil = iL1IiiArr;
        this.f34437I1I = new boolean[iL1IiiArr.length];
        this.f20893IL = ll1il;
        if (ll1il != null) {
            int length = 0;
            for (int i = 0; i < ll1il.f33835IL1Iii + 1; i++) {
                length += ll1il.f33837ILil[i].length;
            }
            this.f20897iILLL1 = new int[length];
            this.f20894IiL = new int[length];
            this.f20896L11I = new boolean[length];
            int i2 = 0;
            for (int i3 = 0; i3 < ll1il.f33835IL1Iii + 1; i3++) {
                int i4 = 0;
                while (true) {
                    int[] iArr = ll1il.f33837ILil[i3];
                    if (i4 >= iArr.length) {
                        break;
                    }
                    this.f20897iILLL1[i2] = iArr[i4];
                    this.f20894IiL[i2] = ll1il.f33834I1I[i3];
                    i2++;
                    i4++;
                }
            }
            int i5 = ll1il.f20128il;
            if (i5 != -1) {
                this.f20899il = new boolean[i5 + 1];
            }
            int i6 = ll1il.f33838Ilil;
            if (i6 != -1) {
                this.f34439ILL = new boolean[i6 + 1];
            }
        }
    }

    @Override // p2841.LLL
    public void IL1Iii(AbstractC3824IiL abstractC3824IiL) {
        int iI11li1 = abstractC3824IiL.I11li1();
        int iM17302ILl = (abstractC3824IiL.m17302ILl() + iI11li1) - 1;
        if (this.f34441Ilil < 1) {
            switch (abstractC3824IiL.LlLI1()) {
                case 8:
                case 15:
                case 23:
                case 26:
                case 28:
                case 31:
                case 35:
                case 55:
                case 71:
                case 77:
                case 78:
                case 79:
                case 81:
                case 93:
                    if (m17780lLi1LL(iI11li1, iM17302ILl)) {
                        abstractC3824IiL.m17307LIll(abstractC3824IiL.m17317lIiI() | 8);
                    }
                    break;
            }
        } else {
            m17780lLi1LL(iI11li1, iM17302ILl);
            if (this.f20896L11I != null) {
                if (this.f20898lLi1LL != iM17302ILl) {
                    I1I();
                }
                this.f20895Ll1.add(abstractC3824IiL);
            }
            int i = 0;
            if (this.f20899il != null) {
                int i2 = 0;
                while (true) {
                    LL1IL ll1il = this.f20893IL;
                    if (i2 > ll1il.f20128il) {
                        break;
                    }
                    if (!this.f20899il[i2] && ll1il.f33836ILL[i2] >= iI11li1 && ll1il.f20123Ll1[i2] <= iM17302ILl) {
                        abstractC3824IiL.m17307LIll(abstractC3824IiL.m17317lIiI() | 8);
                        this.f20899il[i2] = true;
                    }
                    i2++;
                }
            }
            if (this.f34439ILL != null) {
                while (true) {
                    LL1IL ll1il2 = this.f20893IL;
                    if (i > ll1il2.f33838Ilil) {
                        break;
                    }
                    if (!this.f34439ILL[i] && ll1il2.f20125iILLL1[i] >= iI11li1 && ll1il2.f20122IiL[i] <= iM17302ILl) {
                        abstractC3824IiL.m17307LIll(abstractC3824IiL.m17317lIiI() | 8);
                        this.f34439ILL[i] = true;
                    }
                    i++;
                }
            }
        }
        this.f20898lLi1LL = iM17302ILl;
    }

    public final boolean Ilil(AbstractC3824IiL abstractC3824IiL) {
        int i;
        int iI11li1 = abstractC3824IiL.I11li1();
        int iM17302ILl = (abstractC3824IiL.m17302ILl() + iI11li1) - 1;
        for (int i2 = 0; i2 < this.f20897iILLL1.length; i2++) {
            if (!this.f20896L11I[i2] && iI11li1 <= (i = this.f20894IiL[i2]) && i < iM17302ILl) {
                abstractC3824IiL.m17307LIll(abstractC3824IiL.m17317lIiI() | 8);
                this.f20896L11I[i2] = true;
            }
        }
        return true;
    }

    @Override // p2841.LLL, p2841.AbstractC3828Ll1
    public boolean visit(LlLLL llLLL) {
        boolean zVisit = super.visit(llLLL);
        this.f34441Ilil++;
        return zVisit;
    }

    @Override // p2841.LLL, p2841.AbstractC3828Ll1
    public void endVisit(iILilI iilili) {
        IL1Iii(iilili);
        if ((iilili.m17317lIiI() & 8) == 0) {
            return;
        }
        I iII = iilili.iI();
        if (iII.LlLI1() == 7) {
            C3848l c3848l = (C3848l) iII;
            I iM17795iiIIi11 = c3848l.m17795iiIIi11();
            if (iM17795iiIIi11.LlLI1() == 42 && ILil.I11li1(C3812lIII.f20246li1Ii1i, ((iL11ll) iM17795iiIIi11).I1().toCharArray())) {
                I iM17794LlLiLL = c3848l.m17794LlLiLL();
                iM17794LlLiLL.m17326(null, null);
                iM17794LlLiLL.m17307LIll(iM17794LlLiLL.m17317lIiI() | 8);
                iilili.m17618I(iM17794LlLiLL);
            }
        }
    }

    @Override // p2841.LLL, p2841.AbstractC3828Ll1
    public void endVisit(C3838lL c3838lL) {
        IL1Iii(c3838lL);
        List listM17724I = c3838lL.m17724I();
        if (listM17724I.size() == 1) {
            I i = (I) listM17724I.get(0);
            if (i.LlLI1() == 58) {
                lILi1lLl lili1lll = (lILi1lLl) i;
                List listM17713LlLiLL = lili1lll.m17713LlLiLL();
                int size = listM17713LlLiLL.size();
                for (int i2 = 0; i2 < size; i2++) {
                    lIiILl1 liiill1 = (lIiILl1) listM17713LlLiLL.get(i2);
                    if (ILil.I11li1(C3812lIII.f20246li1Ii1i, liiill1.m17335iILilI().I1().toCharArray())) {
                        listM17713LlLiLL.remove(liiill1);
                        lili1lll.m17307LIll(lili1lll.m17317lIiI() | 8);
                    }
                }
            }
        }
    }

    @Override // p2841.LLL, p2841.AbstractC3828Ll1
    public void endVisit(il1L il1l) {
        IL1Iii(il1l);
        List listII = il1l.iI();
        int size = listII.size();
        for (int i = 0; i < size; i++) {
            lIiILl1 liiill1 = (lIiILl1) listII.get(i);
            I iM17336iiIIi11 = liiill1.m17336iiIIi11();
            if (iM17336iiIIi11 != null && (iM17336iiIIi11.m17317lIiI() & 8) != 0 && iM17336iiIIi11.LlLI1() == 42 && ILil.I11li1(C3812lIII.f20246li1Ii1i, ((iL11ll) iM17336iiIIi11).I1().toCharArray())) {
                liiill1.LiL1(null);
                liiill1.m17307LIll(liiill1.m17317lIiI() | 8);
            }
        }
    }

    @Override // p2841.LLL, p2841.AbstractC3828Ll1
    public void endVisit(IL1 il1) {
        List listL1iI1;
        int size;
        IL1Iii(il1);
        if (this.f34441Ilil >= 1 || (size = (listL1iI1 = il1.L1iI1()).size()) <= 0) {
            return;
        }
        iil1 iil1Var = (iil1) listL1iI1.get(size - 1);
        if (il1.I11li1() + il1.m17302ILl() == iil1Var.I11li1() + iil1Var.m17302ILl()) {
            il1.m17307LIll(il1.m17317lIiI() | 8);
        }
    }

    @Override // p2841.LLL, p2841.AbstractC3828Ll1
    public void endVisit(IliI iliI) {
        IL1Iii(iliI);
        if (this.f34441Ilil < 1) {
            I iM17284i11i = iliI.m17284i11i();
            if (iliI.I11li1() + iliI.m17302ILl() == iM17284i11i.I11li1() + iM17284i11i.m17302ILl()) {
                iliI.m17307LIll(iliI.m17317lIiI() | 8);
            }
        }
    }
}
