package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import L1IIlli.IL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lLL.i11LL;
import lLL.iIl1il;
import lLL.lIIiIlL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p178lLIL.IiL;
import p185lil.C3715lL;
import p185lil.ILI;
import p185lil.ILI1Ll;
import p185lil.iILilI;
import p185lil.iIlL1;
import p185lil.lIlii;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Ll1 extends I11li1 {

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public HashMap f18205ILi;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public Ll1 f32278Ll11LL11;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public int f32279l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public Ll1 f32280l1LIiIl;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii f18206lilIL;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public ILLIi f18207lIliI;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public i11LL f18208ILlLl;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public IIiI f18209Lii;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public static final char[] f18203II = "<unassigned Closeable value>".toCharArray();

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public static final char[] f32276LLl = "<unassigned Closeable value from line {0}>".toCharArray();

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public static final char[] f32277Ll = "{0}".toCharArray();

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public static boolean f18204i1iIiI = false;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1$IL1Iii */
    public static class IL1Iii implements Iterator {

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public static /* synthetic */ int[] f32281LLL;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public Iterator f18210IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final boolean f18211L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public EnumC1117IL1Iii f18212LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Set f18213ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public Ll1 f18214lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final AbstractC1188ili f18215;

        /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public enum EnumC1117IL1Iii {
            OuterLess,
            InnerOfProcessed,
            InnerOfNotEnclosing,
            AtExit;

            /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
            public static EnumC1117IL1Iii[] valuesCustom() {
                EnumC1117IL1Iii[] enumC1117IL1IiiArrValuesCustom = values();
                int length = enumC1117IL1IiiArrValuesCustom.length;
                EnumC1117IL1Iii[] enumC1117IL1IiiArr = new EnumC1117IL1Iii[length];
                System.arraycopy(enumC1117IL1IiiArrValuesCustom, 0, enumC1117IL1IiiArr, 0, length);
                return enumC1117IL1IiiArr;
            }
        }

        public static /* synthetic */ int[] IL1Iii() {
            int[] iArr = f32281LLL;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[EnumC1117IL1Iii.valuesCustom().length];
            try {
                iArr2[EnumC1117IL1Iii.AtExit.ordinal()] = 4;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr2[EnumC1117IL1Iii.InnerOfNotEnclosing.ordinal()] = 3;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[EnumC1117IL1Iii.InnerOfProcessed.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC1117IL1Iii.OuterLess.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            f32281LLL = iArr2;
            return iArr2;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public Ll1 next() {
            return this.f18214lliiI1;
        }

        public final boolean ILil(Ll1 ll1) {
            this.f18210IIiI.remove();
            this.f18214lliiI1 = ll1;
            return true;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m14597IL(EnumC1117IL1Iii enumC1117IL1Iii) {
            this.f18210IIiI = this.f18213ill.iterator();
            this.f18212LlIl = enumC1117IL1Iii;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public IL1Iii(List list, AbstractC1188ili abstractC1188ili, boolean z) {
            this.f18213ill = new HashSet(list);
            this.f18215 = abstractC1188ili;
            this.f18211L11 = z;
            m14597IL(EnumC1117IL1Iii.OuterLess);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0095 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0077 A[EDGE_INSN: B:49:0x0077->B:30:0x0077 BREAK  A[LOOP:0: B:19:0x0049->B:52:?], SYNTHETIC] */
        @Override // java.util.Iterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean hasNext() {
            /*
                r4 = this;
                int[] r0 = IL1Iii()
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1$IL1Iii$IL1Iii r1 = r4.f18212LlIl
                int r1 = r1.ordinal()
                r0 = r0[r1]
                r1 = 1
                if (r0 == r1) goto L2f
                r1 = 2
                if (r0 == r1) goto L3c
                r1 = 3
                if (r0 == r1) goto L49
                r1 = 4
                if (r0 != r1) goto L19
                goto L7c
            L19:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Unexpected Stage "
                r1.<init>(r2)
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1$IL1Iii$IL1Iii r2 = r4.f18212LlIl
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L2f:
                java.util.Iterator r0 = r4.f18210IIiI
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto Lb6
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1$IL1Iii$IL1Iii r0 = org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.IL1Iii.EnumC1117IL1Iii.InnerOfProcessed
                r4.m14597IL(r0)
            L3c:
                java.util.Iterator r0 = r4.f18210IIiI
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto L97
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1$IL1Iii$IL1Iii r0 = org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.IL1Iii.EnumC1117IL1Iii.InnerOfNotEnclosing
                r4.m14597IL(r0)
            L49:
                java.util.Iterator r0 = r4.f18210IIiI
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto L52
                goto L77
            L52:
                java.util.Iterator r0 = r4.f18210IIiI
                java.lang.Object r0 = r0.next()
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r0 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1) r0
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r1 = r0.f32280l1LIiIl
                java.util.Set r2 = r4.f18213ill
                boolean r2 = r2.contains(r1)
                if (r2 != 0) goto L49
                Il1iLLi.IIi丨丨I r1 = r1.f18146I1IlL
                Il1iLLi.丨il r1 = r1.f21558iLl
                Il1iLLi.丨ili丨 r2 = r4.f18215
            L6a:
                Il1iLLi.丨ili丨 r2 = r2.f21688ILil
                boolean r3 = r2 instanceof Il1iLLi.C1187il
                if (r3 != 0) goto L75
                boolean r0 = r4.ILil(r0)
                return r0
            L75:
                if (r1 != r2) goto L6a
            L77:
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1$IL1Iii$IL1Iii r0 = org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.IL1Iii.EnumC1117IL1Iii.AtExit
                r4.m14597IL(r0)
            L7c:
                boolean r0 = r4.f18211L11
                if (r0 == 0) goto L95
                java.util.Iterator r0 = r4.f18210IIiI
                boolean r0 = r0.hasNext()
                if (r0 == 0) goto L95
                java.util.Iterator r0 = r4.f18210IIiI
                java.lang.Object r0 = r0.next()
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r0 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1) r0
                boolean r0 = r4.ILil(r0)
                return r0
            L95:
                r0 = 0
                return r0
            L97:
                java.util.Iterator r0 = r4.f18210IIiI
                java.lang.Object r0 = r0.next()
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r0 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1) r0
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r1 = r0.f32280l1LIiIl
                Il1iLLi.IIi丨丨I r2 = r1.f18146I1IlL
                Il1iLLi.丨il r2 = r2.f21558iLl
                Il1iLLi.丨ili丨 r3 = r4.f18215
                if (r2 != r3) goto L3c
                java.util.Set r2 = r4.f18213ill
                boolean r1 = r2.contains(r1)
                if (r1 != 0) goto L3c
                boolean r0 = r4.ILil(r0)
                return r0
            Lb6:
                java.util.Iterator r0 = r4.f18210IIiI
                java.lang.Object r0 = r0.next()
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r0 = (org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1) r0
                org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r1 = r0.f32280l1LIiIl
                if (r1 != 0) goto L2f
                boolean r0 = r4.ILil(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.IL1Iii.hasNext():boolean");
        }
    }

    public Ll1(IIiI iIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, iIl1il iil1il, i11LL i11ll, int i) {
        super(iIiI.f474II, iL1Iii.f32219ilIlIiI, iL1Iii.f32218ILiL);
        this.f32279l11IL = 0;
        this.f17850Ill = new ILI(TypeConstants.f18449ILl, (((long) this.f32219ilIlIiI) << 32) + ((long) this.f32218ILiL));
        this.f18207lIliI = iIiI.f21558iLl.m924llI11I();
        this.f18209Lii = iIiI;
        while (true) {
            if (i11ll == null) {
                break;
            }
            if (i11ll instanceof lIIiIlL) {
                this.f18208ILlLl = ((lIIiIlL) i11ll).f31146Ll11LL11;
                break;
            }
            i11ll = i11ll.f31151ILiL;
        }
        mo14051iILiiLl(iIiI.f21558iLl);
        if (i != 0) {
            iil1il.llI(this.f18146I1IlL, i);
        }
    }

    public boolean IL1(Ll1 ll1) {
        Ll1 ll12 = this;
        while (ll12 != ll1) {
            ll12 = ll12.f32278Ll11LL11;
            if (ll12 == null) {
                return false;
            }
        }
        this.f32279l11IL |= 64;
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
    }

    public int Li1l(iIl1il iil1il, C1187il c1187il, C1187il c1187il2) {
        int i = 1;
        for (Ll1 ll1 = this; ll1 != null; ll1 = ll1.f32278Ll11LL11) {
            IIiI iIiI = ll1.f18146I1IlL;
            int iM14586I11IIi = m14586I11IIi(iIiI, iil1il);
            if (c1187il2 != null) {
                iM14586I11IIi = m14596l1L(c1187il2, iM14586I11IIi, iIiI, c1187il);
            }
            if (iM14586I11IIi == 4) {
                return iM14586I11IIi;
            }
            if (i == 2 || i == 1) {
                i = iM14586I11IIi;
            }
        }
        return i;
    }

    public void Ll1(iIl1il iil1il, i11LL i11ll) {
        Ll1 ll1 = this;
        do {
            iil1il.mo12957L111(ll1.f18146I1IlL);
            ll1.f32279l11IL |= 1;
            i11ll.mo13002l(ll1.f18146I1IlL, 4);
            ll1 = ll1.f32278Ll11LL11;
        } while (ll1 != null);
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public boolean m14591iiLL(AbstractC1188ili abstractC1188ili, int i, boolean z) {
        Ll1 ll1 = this;
        while (true) {
            if (ll1.f32279l11IL != 0) {
                break;
            }
            ll1 = ll1.f32278Ll11LL11;
            if (ll1 == null) {
                if (z && m14593IlL1ll1()) {
                    i = 2;
                }
                if ((i & 50) != 0) {
                    m14592iLl(abstractC1188ili.mo559IlL1ll1(), null, i);
                    return true;
                }
            }
        }
        HashMap map = this.f18205ILi;
        int iM14592iLl = 0;
        if (map == null) {
            return false;
        }
        boolean z2 = false;
        for (Map.Entry entry : map.entrySet()) {
            iM14592iLl |= m14592iLl(abstractC1188ili.mo559IlL1ll1(), (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) entry.getKey(), ((Integer) entry.getValue()).intValue());
            z2 = true;
        }
        if (iM14592iLl != 0) {
            Ll1 ll12 = this;
            do {
                ll12.f32279l11IL |= iM14592iLl;
                ll12 = ll12.f32278Ll11LL11;
            } while (ll12 != null);
        }
        return z2;
    }

    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public int m14596l1L(C1187il c1187il, int i, IIiI iIiI, C1187il c1187il2) {
        if (i != 4) {
            iIl1il iil1il = c1187il.f493lIlii;
            if (iil1il != null) {
                int iM12958LlIl = iil1il.m12958LlIl(iIiI);
                if (iM12958LlIl == 4) {
                    return iM12958LlIl;
                }
                if (iM12958LlIl != 2 && c1187il.f493lIlii.mo12975il(iIiI)) {
                    i = 16;
                }
            }
            if (c1187il != c1187il2) {
                AbstractC1188ili abstractC1188ili = c1187il.f21688ILil;
                if (abstractC1188ili instanceof C1187il) {
                    return m14596l1L((C1187il) abstractC1188ili, i, iIiI, c1187il2);
                }
            }
        }
        return i;
    }

    public static Ll1 IIi1II(iIl1il iil1il, i11LL i11ll, IIiI iIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, ILL ill, Ll1 ll1) {
        boolean z;
        while (true) {
            if (!(ill instanceof p185lil.Ll1)) {
                if (!(ill instanceof lIlii)) {
                    break;
                }
                ill = ((lIlii) ill).f17936I1l;
            } else {
                ill = ((p185lil.Ll1) ill).f17890iI1II;
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = ill.f32223LlIILI;
        if (!(lil instanceof AbstractC3741ILl) || !((AbstractC3741ILl) lil).L1iI1(8)) {
            z = false;
        } else {
            if (!m14579iLI(ill)) {
                return null;
            }
            z = true;
        }
        if (ill instanceof p185lil.I1I) {
            Ll1 ll12 = ((p185lil.I1I) ill).f31966l1LIiIl;
            if (ll12 == null || ll12.f18209Lii != null) {
                return ll12;
            }
            return null;
        }
        if ((ill instanceof iILilI) || (ill instanceof p185lil.IiL)) {
            Ll1 ll13 = new Ll1(iIiI, iL1Iii, iil1il, i11ll, 16);
            if (!z) {
                ll13.f32279l11IL |= 2;
            }
            return ll13;
        }
        if ((ill.f18149lILiL & 7) == 1 || ((ill instanceof ILI1Ll) && ((ILI1Ll) ill).m14077IiL())) {
            Ll1 ll14 = new Ll1(iIiI, iL1Iii, iil1il, i11ll, 1);
            ll14.f32279l11IL |= 4;
            return ll14;
        }
        Ll1 ll15 = iIiI.f21557iIiII;
        if (ll15 != null) {
            return ll15;
        }
        Ll1 ll16 = new Ll1(iIiI, iL1Iii, iil1il, i11ll, 1);
        IIiI iIiIIL1 = ill.IL1();
        if (iIiIIL1 != null && iIiIIL1.mo531lIiI()) {
            ll16.f32279l11IL |= 4;
        }
        return ll16;
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public static boolean m14573IL11L(C3736LLlI1 c3736LLlI1) {
        Iterator it = c3736LLlI1.f32368iIL.iterator();
        while (it.hasNext()) {
            if (L1li1((ILL) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public static void m14574IliLL1i(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, IIiI iIiI, iIl1il iil1il, Ll1 ll1, ILL ill) {
        if (ill instanceof p185lil.I1I) {
            Li(iL1Iii, iIiI, iil1il, (p185lil.I1I) ill, ll1);
            return;
        }
        if (ill instanceof C3715lL) {
            m14575LIIlL(iL1Iii, iIiI, iil1il, (C3715lL) ill, ll1);
        } else if (ill instanceof C3736LLlI1) {
            m14582L(iL1Iii, iIiI, iil1il, (C3736LLlI1) ill, ll1);
        } else if (ill instanceof lIlii) {
            m14578i1lL1l(iL1Iii, iIiI, ((lIlii) ill).f17936I1l, iil1il);
        }
    }

    public static Ll1 L1ii1(C1187il c1187il, iIl1il iil1il, ILL ill) {
        while (ill instanceof p185lil.Ll1) {
            p185lil.Ll1 ll1 = (p185lil.Ll1) ill;
            IIiI iIiIIL1 = ll1.IL1();
            if (iIiIIL1 != null) {
                return iIiIIL1.f21557iIiII;
            }
            ill = ll1.f17890iI1II;
        }
        if (!(ill instanceof iIlL1)) {
            if (ill instanceof p185lil.I1I) {
                return ((p185lil.I1I) ill).f31966l1LIiIl;
            }
            return null;
        }
        IIiI iIiIIL12 = ill.IL1();
        if (iIiIIL12 != null) {
            return iIiIIL12.f21557iIiII;
        }
        return null;
    }

    public static boolean L1li1(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii) {
        if (iL1Iii instanceof p185lil.I1I) {
            return true;
        }
        if (iL1Iii instanceof C3715lL) {
            C3715lL c3715lL = (C3715lL) iL1Iii;
            return L1li1(c3715lL.f32124LIL) || L1li1(c3715lL.f17958i1i);
        }
        if (iL1Iii instanceof C3736LLlI1) {
            return m14573IL11L((C3736LLlI1) iL1Iii);
        }
        if (iL1Iii instanceof lIlii) {
            return L1li1(((lIlii) iL1Iii).f17936I1l);
        }
        return false;
    }

    /* JADX INFO: renamed from: LIIl丨丨L, reason: contains not printable characters */
    public static void m14575LIIlL(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, IIiI iIiI, iIl1il iil1il, C3715lL c3715lL, Ll1 ll1) {
        m14574IliLL1i(iL1Iii, iIiI, iil1il, ll1, c3715lL.f17958i1i);
        m14574IliLL1i(iL1Iii, iIiI, iil1il, ll1, c3715lL.f32124LIL);
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public static void m14576LL(C1187il c1187il, iIl1il iil1il, p185lil.I1I i1i) {
        Ll1 ll1 = i1i.f31966l1LIiIl;
        if (ll1 == null || ll1.f18209Lii == null) {
            i1i.f31966l1LIiIl = new Ll1(c1187il, i1i, iil1il, 1);
        } else {
            int iM12958LlIl = iil1il.m12958LlIl(ll1.f18146I1IlL);
            if (iM12958LlIl != 4 && iM12958LlIl != 1 && !iil1il.mo12970llL1ii(ll1.f18209Lii)) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = ll1.f18206lilIL;
                if (!(iL1Iii instanceof I11li1)) {
                    i1i.f31966l1LIiIl.m14595Lii(iL1Iii, iM12958LlIl);
                }
            }
        }
        iil1il.mo12979LLlI1(i1i.f31966l1LIiIl.f18146I1IlL);
    }

    public static void Li(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, IIiI iIiI, iIl1il iil1il, p185lil.I1I i1i, Ll1 ll1) {
        i1i.f31966l1LIiIl = ll1;
        ILL[] illArr = i1i.f17818iI1II;
        if (illArr == null || illArr.length <= 0) {
            return;
        }
        m14578i1lL1l(iL1Iii, iIiI, illArr[0], iil1il);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d A[ADDED_TO_REGION, LOOP:1: B:36:0x006d->B:38:0x0070, LOOP_START, PHI: r0
  0x006d: PHI (r0v14 org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1) = 
  (r0v13 org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1)
  (r0v15 org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1)
 binds: [B:35:0x006b, B:38:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m14577iliiL(Il1iLLi.C1187il r5, lLL.iIl1il r6, p185lil.I1I r7) {
        /*
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r0 = r7.f32223LlIILI
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl) r0
            r1 = 8
            boolean r0 = r0.L1iI1(r1)
            r1 = 0
            if (r0 == 0) goto L17
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r5 = r7.f31966l1LIiIl
            if (r5 == 0) goto L97
            r5.m14589iL11ll()
            r7.f31966l1LIiIl = r1
            return
        L17:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r0 = r7.f32223LlIILI
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r0 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl) r0
            r2 = 4
            boolean r0 = r0.L1iI1(r2)
            if (r0 == 0) goto L9c
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] r0 = r7.f17818iI1II
            if (r0 == 0) goto L98
            int r2 = r0.length
            if (r2 <= 0) goto L98
            r2 = 0
            r0 = r0[r2]
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r0 = L1ii1(r5, r6, r0)
            if (r0 == 0) goto L81
            r1 = r0
        L33:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r2 = r7.f31966l1LIiIl
            if (r1 != r2) goto L38
            goto L97
        L38:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r1 = r1.f32278Ll11LL11
            if (r1 != 0) goto L33
            r1 = 1
            r3 = 2
            if (r2 != 0) goto L48
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r2 = new org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1
            r2.<init>(r5, r7, r6, r1)
            r7.f31966l1LIiIl = r2
            goto L55
        L48:
            lLL.iIl1il丨 r4 = r5.f493lIlii
            if (r4 == 0) goto L55
            Il1iLLi.IIi丨丨I r2 = r2.f18146I1IlL
            int r2 = r4.m12958LlIl(r2)
            if (r2 == r1) goto L55
            goto L56
        L55:
            r2 = r3
        L56:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r1 = r7.f31966l1LIiIl
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r1 = r1.f32278Ll11LL11
            if (r1 == 0) goto L60
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r0 = m14581IiIi(r1, r0, r5, r6)
        L60:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r5 = r7.f31966l1LIiIl
            r5.f32278Ll11LL11 = r0
            r0.f32280l1LIiIl = r5
            Il1iLLi.IIi丨丨I r5 = r5.f18146I1IlL
            r6.llI(r5, r2)
            if (r2 == r3) goto L97
        L6d:
            if (r0 != 0) goto L70
            goto L97
        L70:
            Il1iLLi.IIi丨丨I r5 = r0.f18146I1IlL
            r6.llI(r5, r2)
            int r5 = r0.f32279l11IL
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r1 = r7.f31966l1LIiIl
            int r1 = r1.f32279l11IL
            r5 = r5 | r1
            r0.f32279l11IL = r5
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r0 = r0.f32278Ll11LL11
            goto L6d
        L81:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] r0 = r7.f17818iI1II
            r0 = r0[r2]
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r0 = r0.f32223LlIILI
            boolean r0 = lI11lLL(r0)
            if (r0 != 0) goto L8e
            goto L98
        L8e:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll丨1 r5 = r7.f31966l1LIiIl
            if (r5 == 0) goto L97
            r5.m14589iL11ll()
            r7.f31966l1LIiIl = r1
        L97:
            return
        L98:
            m14576LL(r5, r6, r7)
            return
        L9c:
            m14576LL(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.m14577iliiL(Il1iLLi.丨il, lLL.iIl1il丨, l丨丨il.I1I):void");
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public static boolean m14579iLI(ILL ill) {
        I1L11L i1l11l;
        if ((ill instanceof iILilI) && (i1l11l = ((iILilI) ill).f17905i1i) != null && i1l11l.Lil()) {
            return p046LIIi.ILil.m1975l(i1l11l.f21552lili.f32435l1, TypeConstants.f32564lILIlI);
        }
        return false;
    }

    public static boolean lI11lLL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return (lil instanceof AbstractC3741ILl) && ((AbstractC3741ILl) lil).L1iI1(3);
    }

    public static void lIlIl(I11li1 i11li1) {
        Ll1 ll1;
        IIiI iIiI = i11li1.f18146I1IlL;
        if (iIiI == null || (ll1 = iIiI.f21557iIiII) == null) {
            return;
        }
        ll1.f32279l11IL |= 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m14580IL1iLI(Il1iLLi.C1187il r9, lLL.iIl1il r10, lLL.iIl1il r11, lLL.i11LL r12, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii r13, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r14, Il1iLLi.IIiI r15) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1.m14580IL1iLI(Il1iLLi.丨il, lLL.iIl1il丨, lLL.iIl1il丨, lLL.丨i1丨1丨LL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, Il1iLLi.IIi丨丨I):void");
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public static Ll1 m14581IiIi(Ll1 ll1, Ll1 ll12, C1187il c1187il, iIl1il iil1il) {
        int iM12958LlIl = iil1il.m12958LlIl(ll1.f18146I1IlL);
        int iM12958LlIl2 = iil1il.m12958LlIl(ll12.f18146I1IlL);
        return (iM12958LlIl == 2 || iM12958LlIl2 == 4) ? Lli(ll1, ll12, c1187il) : (iM12958LlIl == 4 || iM12958LlIl2 == 2) ? Lli(ll12, ll1, c1187il) : (iM12958LlIl & 16) != 0 ? Lli(ll1, ll12, c1187il) : (iM12958LlIl2 & 16) != 0 ? Lli(ll12, ll1, c1187il) : Lli(ll1, ll12, c1187il);
    }

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public static void m14582L(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, IIiI iIiI, iIl1il iil1il, C3736LLlI1 c3736LLlI1, Ll1 ll1) {
        Iterator it = c3736LLlI1.f32368iIL.iterator();
        while (it.hasNext()) {
            m14574IliLL1i(iL1Iii, iIiI, iil1il, ll1, (ILL) it.next());
        }
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public static void m14583i(C1187il c1187il, int i, ILL ill) {
        Ll1 ll1;
        while (true) {
            if (!(ill instanceof p185lil.Ll1)) {
                if (!(ill instanceof lIlii)) {
                    break;
                } else {
                    ill = ((lIlii) ill).f17936I1l;
                }
            } else {
                ill = ((p185lil.Ll1) ill).f17890iI1II;
            }
        }
        if (!(ill instanceof p185lil.I1I)) {
            IIiI iIiIIL1 = ill.IL1();
            if (iIiIIL1 == null || (ll1 = iIiIIL1.f21557iIiII) == null || (i & 1) == 0) {
                return;
            }
            ll1.m14589iL11ll();
            return;
        }
        p185lil.I1I i1i = (p185lil.I1I) ill;
        Ll1 ll12 = i1i.f31966l1LIiIl;
        if (ll12 == null || ll12.f18209Lii != null) {
            return;
        }
        ll12.m14589iL11ll();
        i1i.f31966l1LIiIl = null;
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public static Ll1 m14585llI11I(ILL ill, iIl1il iil1il, i11LL i11ll) {
        while (true) {
            if (!(ill instanceof lIlii)) {
                if (!(ill instanceof p185lil.Ll1)) {
                    break;
                }
                ill = ((p185lil.Ll1) ill).f17890iI1II;
            } else {
                ill = ((lIlii) ill).f17936I1l;
            }
        }
        if (ill instanceof C3715lL) {
            C3715lL c3715lL = (C3715lL) ill;
            Ll1 ll1M14585llI11I = m14585llI11I(c3715lL.f17958i1i, iil1il, i11ll);
            return ll1M14585llI11I != null ? ll1M14585llI11I : m14585llI11I(c3715lL.f32124LIL, iil1il, i11ll);
        }
        if (ill instanceof C3736LLlI1) {
            Iterator it = ((C3736LLlI1) ill).f32368iIL.iterator();
            while (it.hasNext()) {
                Ll1 ll1M14585llI11I2 = m14585llI11I((ILL) it.next(), iil1il, i11ll);
                if (ll1M14585llI11I2 != null) {
                    return ll1M14585llI11I2;
                }
            }
            return null;
        }
        if (ill instanceof iIlL1) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i = ((iIlL1) ill).f17825I1l;
            if (i1i instanceof IIiI) {
                IIiI iIiI = (IIiI) i1i;
                Ll1 ll1 = iIiI.f21557iIiII;
                if (ll1 != null) {
                    return ll1;
                }
                if (!lI11lLL(ill.f32223LlIILI) || (iIiI.f475i1iIiI & 8192) != 0) {
                    return null;
                }
                iIiI.f21557iIiII = new Ll1(iIiI, iIiI.f365ilILI, iil1il, i11ll, 1);
                if (iIiI.mo531lIiI()) {
                    iIiI.f21557iIiII.f32279l11IL |= 4;
                }
                return iIiI.f21557iIiII;
            }
        } else if (ill instanceof p185lil.I1I) {
            return ((p185lil.I1I) ill).f31966l1LIiIl;
        }
        return null;
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public final int m14586I11IIi(IIiI iIiI, iIl1il iil1il) {
        if (iil1il == iIl1il.f31127ILil) {
            return 1;
        }
        int iM12953IIiI = iil1il.m12953IIiI();
        if (iM12953IIiI != 0) {
            try {
                iil1il.f31128IL1Iii &= -4;
            } catch (Throwable th) {
                iil1il.f31128IL1Iii = iM12953IIiI | iil1il.f31128IL1Iii;
                throw th;
            }
        }
        int iM12958LlIl = iil1il.m12958LlIl(iIiI);
        if (f18204i1iIiI) {
            try {
                Thread.sleep(5L);
            } catch (InterruptedException unused) {
            }
        }
        iil1il.f31128IL1Iii = iM12953IIiI | iil1il.f31128IL1Iii;
        if ((iM12958LlIl & 2) != 0) {
            return (iM12958LlIl & 36) != 0 ? 16 : 2;
        }
        if ((iM12958LlIl & 4) != 0) {
            return (iM12958LlIl & 16) != 0 ? 16 : 4;
        }
        if ((iM12958LlIl & 16) != 0) {
            return 16;
        }
        return iM12958LlIl;
    }

    public void LIiiILi() {
        this.f32279l11IL |= 8;
    }

    /* JADX INFO: renamed from: LLi丨l, reason: contains not printable characters */
    public String m14587LLil(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, p18811.Lil lil) {
        IL ilI11L;
        if (this.f17851i1i == f18203II && iL1Iii != null && lil != null && (ilI11L = lil.I11L()) != null) {
            int[] iArrM1563IiL = ilI11L.m1563IiL();
            int iLil = LlIII.llI.Lil(this.f32219ilIlIiI, iArrM1563IiL, 0, iArrM1563IiL.length - 1);
            if (iLil != LlIII.llI.Lil(iL1Iii.f32219ilIlIiI, iArrM1563IiL, 0, iArrM1563IiL.length - 1)) {
                return String.valueOf(p046LIIi.ILil.m1971li11(f32276LLl, f32277Ll, Integer.toString(iLil).toCharArray()));
            }
        }
        return String.valueOf(this.f17851i1i);
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public boolean m14588LllI11(C1187il c1187il) {
        while (true) {
            iIl1il iil1il = c1187il.f493lIlii;
            if (iil1il != null && iil1il.LlLI1(this.f18146I1IlL)) {
                return true;
            }
            AbstractC1188ili abstractC1188ili = c1187il.f21688ILil;
            if (!(abstractC1188ili instanceof C1187il)) {
                return false;
            }
            c1187il = (C1187il) abstractC1188ili;
        }
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public void m14589iL11ll() {
        this.f18146I1IlL.f21558iLl.lLi(this);
    }

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public void m14590ii1(p234LI.LlLI1 llLI1) {
        int i = this.f32279l11IL;
        if ((i & 148) == 0) {
            this.f32279l11IL = i | 16;
            llLI1.m16040il1L(this);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1, p185lil.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        IIiI iIiI = new IIiI(this.f17851i1i, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) c1187il.lL(), 0, false);
        this.f18146I1IlL = iIiI;
        iIiI.f21557iIiII = this;
        iIiI.f21558iLl = c1187il;
        iIiI.mo774L111(iILLL1.f32995IL1Iii);
        IIiI iIiI2 = this.f18146I1IlL;
        iIiI2.f21556Il1 = 1;
        iIiI2.f21672Ll = c1187il.m852I(this);
    }

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public int m14592iLl(p234LI.LlLI1 llLI1, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, int i) {
        int i2 = this.f32279l11IL;
        if ((i2 & 4) != 0) {
            return 0;
        }
        boolean z = true;
        if (i != 2 ? (i & 48) == 0 : (i2 & 8) == 0) {
            z = false;
        }
        if (z) {
            if ((i2 & 96) != 0) {
                return 0;
            }
            llLI1.m16246IiiLLI(this, iL1Iii);
        } else {
            if ((i2 & 64) != 0) {
                return 0;
            }
            llLI1.m16075lI1liL1(this, iL1Iii);
        }
        int i3 = z ? 32 : 64;
        if (iL1Iii == null) {
            Ll1 ll1 = this;
            do {
                ll1.f32279l11IL |= i3;
                ll1 = ll1.f32278Ll11LL11;
            } while (ll1 != null);
        }
        return i3;
    }

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public final boolean m14593IlL1ll1() {
        HashMap map = this.f18205ILi;
        if (map == null) {
            return true;
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            if (!it.next().equals(2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public boolean m14594li1Ii1i(iIl1il iil1il) {
        IIiI iIiI = this.f18209Lii;
        if (iIiI == null) {
            return false;
        }
        if (iil1il.mo12970llL1ii(iIiI)) {
            return true;
        }
        return (iil1il.Lil(this.f18209Lii) || iil1il.iIlLiL(this.f18209Lii)) ? false : true;
    }

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public void m14595Lii(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, int i) {
        if ((this.f32279l11IL & 4) != 0) {
            return;
        }
        if (this.f18205ILi == null) {
            this.f18205ILi = new HashMap();
        }
        this.f18205ILi.put(iL1Iii, Integer.valueOf(i));
    }

    public static Ll1 Lli(Ll1 ll1, Ll1 ll12, C1187il c1187il) {
        ll12.m14589iL11ll();
        return ll1;
    }

    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public static void m14578i1lL1l(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, IIiI iIiI, ILL ill, iIl1il iil1il) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii2;
        IIiI iIiI2;
        iIl1il iil1il2;
        if (L1li1(ill)) {
            Ll1 ll1 = iIiI.f21557iIiII;
            if (ll1 == null && ill.f32223LlIILI != org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII) {
                iL1Iii2 = iL1Iii;
                iIiI2 = iIiI;
                iil1il2 = iil1il;
                Ll1 ll12 = new Ll1(iIiI2, iL1Iii2, iil1il2, null, 1);
                if (iIiI2.mo531lIiI()) {
                    ll12.f32279l11IL |= 4;
                }
                ll1 = ll12;
            } else {
                iL1Iii2 = iL1Iii;
                iIiI2 = iIiI;
                iil1il2 = iil1il;
            }
            if (ll1 != null) {
                ll1.f18206lilIL = iL1Iii2;
                m14574IliLL1i(iL1Iii2, iIiI2, iil1il2, ll1, ill);
            }
        }
    }

    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public static iIl1il m14584iIIi1(C1187il c1187il, ILL ill, iIl1il iil1il, i11LL i11ll, boolean z) {
        iIl1il iil1ilMo12961L11I;
        int i;
        Ll1 ll1M14585llI11I = m14585llI11I(ill, iil1il, i11ll);
        if (ll1M14585llI11I != null) {
            if (z) {
                iil1ilMo12961L11I = iil1il;
            } else {
                iil1ilMo12961L11I = iil1il.mo12961L11I();
            }
            if (z) {
                i = 4;
            } else {
                i = 2;
            }
            do {
                ll1M14585llI11I.f32279l11IL |= i;
                if (c1187il.m924llI11I() != ll1M14585llI11I.f18207lIliI) {
                    ll1M14585llI11I.f32279l11IL |= 8;
                }
                iil1ilMo12961L11I.mo12957L111(ll1M14585llI11I.f18146I1IlL);
                ll1M14585llI11I = ll1M14585llI11I.f32278Ll11LL11;
            } while (ll1M14585llI11I != null);
            if (z) {
                return iil1ilMo12961L11I;
            }
            return iIl1il.m12949IiL(iil1il, iil1ilMo12961L11I);
        }
        return iil1il;
    }

    public Ll1(C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, iIl1il iil1il, int i) {
        super(f18203II, iL1Iii.f32219ilIlIiI, iL1Iii.f32218ILiL);
        this.f32279l11IL = 0;
        this.f17850Ill = new ILI(TypeConstants.f18449ILl, (((long) this.f32219ilIlIiI) << 32) + ((long) this.f32218ILiL));
        this.f18207lIliI = c1187il.m924llI11I();
        this.f18209Lii = null;
        mo14051iILiiLl(c1187il);
        if (i != 0) {
            iil1il.llI(this.f18146I1IlL, i);
        }
    }
}
