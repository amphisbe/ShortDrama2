package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: renamed from: Il1iLLi.iI丨1LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iI1LI extends I1L11L {

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public I1L11L f21629l1;

    /* JADX INFO: renamed from: Il1iLLi.iI丨1LI$IL1Iii */
    public class IL1Iii implements li1Ii1i {

        /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
        public final /* synthetic */ org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] f21630I1LI11;

        /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
        public final /* synthetic */ lIiI f21631ILiL;

        /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
        public final /* synthetic */ org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] f21633liliiL1;

        /* JADX INFO: renamed from: 丨Li, reason: contains not printable characters */
        public final /* synthetic */ int f448Li;

        /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
        public final /* synthetic */ boolean f449lILiL;

        public IL1Iii(lIiI liii, boolean z, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr2) {
            this.f21631ILiL = liii;
            this.f449lILiL = z;
            this.f448Li = i;
            this.f21630I1LI11 = llLI1Arr;
            this.f21633liliiL1 = llLI1Arr2;
        }

        @Override // Il1iLLi.li1Ii1i
        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IL1Iii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1) {
            int i = llLI1.f18431LlI1;
            if (i >= this.f448Li || !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f21630I1LI11[i], llLI1)) {
                return !this.f449lILiL ? this.f21631ILiL.IL1Iii(llLI1) : llLI1;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI12 = this.f21633liliiL1[llLI1.f18431LlI1];
            return llLI1.m14866i11i() ? Ilil().m14957lL(llLI12, llLI1.m14856iILilI()) : llLI12;
        }

        @Override // Il1iLLi.li1Ii1i
        public C3742il Ilil() {
            return this.f21631ILiL.f18585Lilil;
        }

        @Override // Il1iLLi.li1Ii1i
        /* JADX INFO: renamed from: l丨Li1LL */
        public boolean mo603lLi1LL() {
            return !this.f449lILiL && this.f21631ILiL.mo603lLi1LL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [Il1iLLi.I1L丨11L, Il1iLLi.iI丨1LI] */
    /* JADX WARN: Type inference failed for: r0v1, types: [Il1iLLi.I1L丨11L] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I] */
    /* JADX WARN: Type inference failed for: r2v4, types: [Il1iLLi.I1L丨11L] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public iI1LI(lIiI liii, I1L11L i1l11l) {
        li1Ii1i iL1Iii;
        lIiI liii2;
        ?? r2;
        ?? i1l11l2 = new I1L11L(i1l11l.f359lilIL, i1l11l.f360ILlLl, i1l11l.f361II, i1l11l.f21547LLl, i1l11l.f362i1iIiI, liii);
        i1l11l2.f21629l1 = i1l11l;
        i1l11l2.f358ilILI = i1l11l.f358ilILI & (-129);
        i1l11l2.f357IlL = i1l11l.f357IlL;
        i1l11l2.f21549iIiII = i1l11l.f21549iIiII;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr = i1l11l.f21546Il1;
        int length = llLI1Arr.length;
        boolean zM516i11LL = i1l11l.m516i11LL();
        if (length == 0) {
            i1l11l2.f21546Il1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i;
            liii2 = liii;
            r2 = i1l11l2;
            iL1Iii = !zM516i11LL ? liii2 : null;
        } else {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[length];
            int i = 0;
            ?? r0 = i1l11l2;
            while (i < length) {
                ?? r22 = r0;
                boolean z = zM516i11LL;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr3 = llLI1Arr2;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 = llLI1Arr[i];
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI12 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1(llLI1.f32434iIL, r22, llLI1.f18431LlI1, liii.f18585Lilil);
                llLI1Arr3[i] = llLI12;
                llLI12.f18424ILlLl |= llLI1.f18424ILlLl & 108086391057940480L;
                i++;
                r0 = r22;
                llLI1Arr2 = llLI1Arr3;
                zM516i11LL = z;
            }
            r0.f21546Il1 = llLI1Arr2;
            iL1Iii = new IL1Iii(liii, zM516i11LL, length, llLI1Arr, llLI1Arr2);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr4 = llLI1Arr2;
            liii2 = liii;
            r2 = this;
            for (int i2 = 0; i2 < length; i2++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI13 = llLI1Arr[i2];
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI14 = llLI1Arr4[i2];
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM858i1lL1l = AbstractC1188ili.m858i1lL1l(iL1Iii, llLI13.f18429LLi1);
                AbstractC3741ILl[] abstractC3741ILlArrM864Lii = AbstractC1188ili.m864Lii(iL1Iii, llLI13.f32462LIIL);
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = llLI13.f18430Lilil;
                if (lil != null) {
                    llLI14.LiiLIiIL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil, llLI13.f18429LLi1) ? lilM858i1lL1l : abstractC3741ILlArrM864Lii[0]);
                }
                if (lilM858i1lL1l.mo507llL1ii() == 68) {
                    llLI14.LliLiLl(liii2.f18585Lilil.l1Lll(TypeConstants.f18510iLI, null));
                    llLI14.m14877iL(abstractC3741ILlArrM864Lii);
                } else if (lilM858i1lL1l.LII()) {
                    llLI14.LliLiLl(liii2.f18585Lilil.I1IILIIL(TypeConstants.f18510iLI, null));
                    int length2 = abstractC3741ILlArrM864Lii.length;
                    AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[length2 + 1];
                    System.arraycopy(abstractC3741ILlArrM864Lii, 0, abstractC3741ILlArr, 1, length2);
                    abstractC3741ILlArr[0] = (AbstractC3741ILl) lilM858i1lL1l;
                    llLI14.m14877iL(abstractC3741ILlArr);
                } else {
                    llLI14.LliLiLl((AbstractC3741ILl) lilM858i1lL1l);
                    llLI14.m14877iL(abstractC3741ILlArrM864Lii);
                }
            }
        }
        if (iL1Iii != null) {
            r2.f361II = AbstractC1188ili.m858i1lL1l(iL1Iii, r2.f361II);
            r2.f21547LLl = AbstractC1188ili.m860iLl(iL1Iii, r2.f21547LLl);
            AbstractC3741ILl[] abstractC3741ILlArrM864Lii2 = AbstractC1188ili.m864Lii(iL1Iii, r2.f362i1iIiI);
            r2.f362i1iIiI = abstractC3741ILlArrM864Lii2;
            if (abstractC3741ILlArrM864Lii2 == null) {
                r2.f362i1iIiI = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL;
            }
            if (liii2.f18585Lilil.f18600i1i.f19117iiIIi11) {
                long jM14628lL = NullAnnotationMatching.m14628lL(r2.f361II.f18424ILlLl);
                if (jM14628lL != 0) {
                    r2.f358ilILI = jM14628lL | (r2.f358ilILI & (-108086391056891905L));
                }
                int length3 = r2.f21547LLl.length;
                for (int i3 = 0; i3 < length3; i3++) {
                    long jM14628lL2 = NullAnnotationMatching.m14628lL(r2.f21547LLl[i3].f18424ILlLl);
                    if (jM14628lL2 != 0) {
                        if (r2.f357IlL == null) {
                            r2.f357IlL = new Boolean[length3];
                        }
                        r2.f357IlL[i3] = Boolean.valueOf(jM14628lL2 == 72057594037927936L);
                    }
                }
            }
        }
        long j = r2.f358ilILI;
        if ((j & 128) != 0) {
            return;
        }
        if ((r2.f361II.f18424ILlLl & 128) != 0) {
            r2.f358ilILI = j | 128;
            return;
        }
        int length4 = r2.f21547LLl.length;
        for (int i4 = 0; i4 < length4; i4++) {
            if ((r2.f21547LLl[i4].f18424ILlLl & 128) != 0) {
                r2.f358ilILI |= 128;
                return;
            }
        }
        int length5 = r2.f362i1iIiI.length;
        for (int i5 = 0; i5 < length5; i5++) {
            if ((r2.f362i1iIiI[i5].f18424ILlLl & 128) != 0) {
                r2.f358ilILI |= 128;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public static iI1LI m768iliiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, I1L11L i1l11l, AbstractC1188ili abstractC1188ili) {
        iI1LI ii1li = new iI1LI();
        ii1li.f359lilIL = i1l11l.f359lilIL;
        ii1li.f360ILlLl = i1l11l.f360ILlLl;
        ii1li.f21552lili = i1l11l.f21552lili;
        ii1li.f21546Il1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i;
        ii1li.f21629l1 = i1l11l;
        ii1li.f21547LLl = i1l11l.f21547LLl;
        ii1li.f362i1iIiI = i1l11l.f362i1iIiI;
        ii1li.f358ilILI = i1l11l.f358ilILI;
        AbstractC3741ILl abstractC3741ILlM876LIl = abstractC1188ili.m876LIl();
        C3742il c3742ilLlliI = abstractC1188ili.llliI();
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14942lIlii = c3742ilLlliI.m14942lIlii(lil.mo569I1L11L(), false);
        if (c3742ilLlliI.m14956ili()) {
            lilM14942lIlii = c3742ilLlliI.m14957lL(lilM14942lIlii, new ILil[]{c3742ilLlliI.m14911I()});
        }
        ii1li.f361II = c3742ilLlliI.m14918LIll(abstractC3741ILlM876LIl, new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{c3742ilLlliI.LLL(abstractC3741ILlM876LIl, 0, lilM14942lIlii, null, 1)}, null);
        if (c3742ilLlliI.f18600i1i.f19117iiIIi11) {
            if (c3742ilLlliI.m14956ili()) {
                ii1li.f361II = c3742ilLlliI.m14957lL(ii1li.f361II, new ILil[]{c3742ilLlliI.m14911I()});
            } else {
                ii1li.f358ilILI |= 72057594037927936L;
            }
        }
        if ((ii1li.f361II.f18424ILlLl & 128) != 0) {
            ii1li.f358ilILI |= 128;
        }
        return ii1li;
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: ILL丨Ii */
    public boolean mo479ILLIi() {
        return this.f21547LLl != this.f21629l1.f21547LLl;
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: i丨ILiiLl */
    public I1L11L mo503iILiiLl() {
        return this.f21629l1.mo503iILiiLl();
    }

    @Override // Il1iLLi.I1L11L
    public I1L11L li() {
        return this.f21629l1;
    }

    public iI1LI() {
    }
}
