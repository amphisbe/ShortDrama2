package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.C1;
import Il1iLLi.I;
import Il1iLLi.IL1iLI;
import Il1iLLi.LiL1;
import Il1iLLi.lIIiIlL;
import LlIII.LlLLL;
import LlIII.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ILL extends I1I implements IUpdatableModule {

    /* JADX INFO: renamed from: I1iIi, reason: collision with root package name */
    public l f32418I1iIi;

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public Lil[] f32419Il1;

    /* JADX INFO: renamed from: Il1丨Ll丨1, reason: contains not printable characters */
    public C3742il f18379Il1Ll1;

    /* JADX INFO: renamed from: I丨Ii丨I, reason: contains not printable characters */
    public Set f18380IIiI;

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public LlLLL f18381IlL;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public C1[] f32420LLl;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public Map f32421Ll;

    /* JADX INFO: renamed from: i1丨l丨il, reason: contains not printable characters */
    public boolean[] f18382i1lil;

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public int f32422iIL;

    /* JADX INFO: renamed from: iIiII, reason: collision with root package name */
    public int f32423iIiII;

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public Lil[] f32424iLl;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public ILL[] f18383iLLILi;

    /* JADX INFO: renamed from: iii, reason: collision with root package name */
    public char[] f32425iii;

    /* JADX INFO: renamed from: ilI丨L丨I, reason: contains not printable characters */
    public Map f18384ilILI;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public long f32426l1;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public Map f32427lili;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public char[] f18385lilIL;

    /* JADX INFO: renamed from: l丨ll, reason: contains not printable characters */
    public boolean f18386lll;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public ILL[] f18387ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public ILL[] f18388II;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public C1[] f18389i1iIiI;

    /* JADX INFO: renamed from: 丨丨lLILiL, reason: contains not printable characters */
    public LlIII.ILL f18390lLILiL;

    /* JADX INFO: renamed from: IiIllLI, reason: collision with root package name */
    public static final char[] f32416IiIllLI = "".toCharArray();

    /* JADX INFO: renamed from: 丨l, reason: contains not printable characters */
    public static final char[] f18378l = "ALL-UNNAMED".toCharArray();

    /* JADX INFO: renamed from: 丨I, reason: contains not printable characters */
    public static final char[] f18377I = "".toCharArray();

    /* JADX INFO: renamed from: IlLlL, reason: collision with root package name */
    public static final char[] f32417IlLlL = "".toCharArray();

    /* JADX INFO: renamed from: I1I1LL1, reason: collision with root package name */
    public static final char[] f32415I1I1LL1 = "".toCharArray();

    public static class IL1Iii extends ILL {

        /* JADX INFO: renamed from: LLLlI11丨, reason: contains not printable characters */
        public static final char[] f18391LLLlI11 = "<unnamed>".toCharArray();

        public IL1Iii(C3742il c3742il) {
            super(c3742il, (ILL) null);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        public boolean I1() {
            return true;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        public char[] L1iI1() {
            return ILL.f18377I;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        /* JADX INFO: renamed from: LlIl丨 */
        public ILL[] mo665LlIl() {
            return I1I.f32406ilIlIiI;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
        public char[] iIi1() {
            return f18391LLLlI11;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        public boolean llI(LiL1 liL1) {
            if (liL1 instanceof IL1iLI) {
                Iterator it = ((IL1iLI) liL1).f471IlL.iterator();
                while (it.hasNext()) {
                    if (llI((LiL1) it.next())) {
                        return true;
                    }
                }
                return false;
            }
            ILL ill = liL1.f21610iLl;
            if (ill == null || ill == this) {
                return true;
            }
            return ill.mo14750iiIIi11(liL1, this);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        public String toString() {
            return "The Unnamed Module";
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        /* JADX INFO: renamed from: 丨i1丨1i */
        public char[] mo707i11i() {
            return ILL.f32416IiIllLI;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        /* JADX INFO: renamed from: IIi丨丨I */
        public C1 mo704IIiI(char[] cArr) {
            C1 c1Mo704IIiI = super.mo704IIiI(cArr);
            if (c1Mo704IIiI == null) {
                C3742il c3742il = this.f18379Il1Ll1;
                if (c3742il.f18592ILi) {
                    IModuleAwareNameEnvironment iModuleAwareNameEnvironment = (IModuleAwareNameEnvironment) c3742il.f32594LIL;
                    char[][] cArrM1962ili11 = p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, cArr);
                    char[][] cArrIIlLiL = iModuleAwareNameEnvironment.iIlLiL(cArrM1962ili11, L1iI1());
                    if (cArrIIlLiL != null && p046LIIi.ILil.iIi1(cArrIIlLiL, this.f18385lilIL)) {
                        return m14747iI1iI(cArrM1962ili11);
                    }
                }
            }
            return c1Mo704IIiI;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
        /* JADX INFO: renamed from: iiIIi丨11 */
        public boolean mo14750iiIIi11(LiL1 liL1, ILL ill) {
            if (!liL1.mo682iI1iI(this) || !liL1.m673IIiI(false)) {
                return false;
            }
            return true;
        }
    }

    public ILL(C3742il c3742il) {
        this.f32422iIL = 0;
        this.f18383iLLILi = null;
        this.f18386lll = false;
        this.f18382i1lil = new boolean[IUpdatableModule.UpdateKind.valuesCustom().length];
        this.f32418I1iIi = null;
        this.f18385lilIL = f32416IiIllLI;
        this.f18379Il1Ll1 = c3742il;
        ILL[] illArr = I1I.f32406ilIlIiI;
        this.f18387ILlLl = illArr;
        this.f18388II = illArr;
        C1[] c1Arr = I1I.f18371lILiL;
        this.f32420LLl = c1Arr;
        this.f18389i1iIiI = c1Arr;
        this.f18390lLILiL = new LlIII.ILL();
        Arrays.fill(this.f18382i1lil, true);
    }

    public static /* synthetic */ Collection llliI(ILL ill) {
        return (Collection) ill.mo664ILLIi(false).collect(new lIIiIlL(), new BiConsumer() { // from class: Il1iLLi.LlLiL丨L丨
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.m14736lIII((HashSet) obj, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) obj2);
            }
        }, new I());
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static /* synthetic */ Collection m14737l(ILL ill) {
        return (Collection) ill.mo664ILLIi(false).collect(new lIIiIlL(), new BiConsumer() { // from class: Il1iLLi.iiIIi丨11
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.m14735LlLLL((HashSet) obj, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) obj2);
            }
        }, new I());
    }

    public boolean I1() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule
    public void ILil(char[] cArr) {
        ILL illII = this.f18379Il1Ll1.iI(cArr);
        if (illII == null) {
            this.f18379Il1Ll1.f18596Ill.m16179L1LLL(cArr);
            return;
        }
        ILL[] illArr = this.f18387ILlLl;
        int length = illArr.length;
        if (length == 0) {
            this.f18387ILlLl = new ILL[]{illII};
            return;
        }
        ILL[] illArr2 = new ILL[1 + length];
        this.f18387ILlLl = illArr2;
        System.arraycopy(illArr, 0, illArr2, 0, length);
        this.f18387ILlLl[length] = illII;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m14746L1l(final Set set) {
        mo664ILLIi(true).forEach(new Consumer() { // from class: Il1iLLi.l1Lll
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.m14734L111(set, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) obj);
            }
        });
    }

    public LiL1 i1(char[] cArr) {
        return m14751ili11(null, cArr);
    }

    public boolean iI() {
        return false;
    }

    public Il1iLLi.I1I ill1LI1l(I1I i1i, boolean z) {
        l lVarLI11 = LI11(z, false);
        if (lVarLI11 == null) {
            return null;
        }
        return (Il1iLLi.I1I) lVarLI11.ILil(i1i);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m14753l1IIi1(final Set set) {
        mo664ILLIi(false).forEach(new Consumer() { // from class: Il1iLLi.iI丨Li丨lI
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.m147381(set, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public Il1iLLi.ILil[] m14754lIIiIlL(I1I i1i) {
        Il1iLLi.I1I i1iIll1LI1l = ill1LI1l(i1i, true);
        return i1iIll1LI1l == null ? I1I.f18364Ill : i1iIll1LI1l.IL1Iii();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return 64;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m14757i11LL(I1I i1i, Il1iLLi.I1I i1i2) {
        if (i1i2 == null) {
            l lVarLI11 = LI11(false, false);
            if (lVarLI11 != null) {
                lVarLI11.m2530L11I(i1i);
                return;
            }
            return;
        }
        l lVarLI112 = LI11(true, false);
        if (lVarLI112 != null) {
            lVarLI112.Ilil(i1i, i1i2);
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m14759(C1 c1, char[][] cArr) {
        int length = this.f18389i1iIiI.length;
        if (c1 == null || !c1.Lil()) {
            return;
        }
        if (length == 0) {
            this.f18389i1iIiI = new C1[]{c1};
        } else {
            C1[] c1Arr = this.f18389i1iIiI;
            C1[] c1Arr2 = new C1[1 + length];
            this.f18389i1iIiI = c1Arr2;
            System.arraycopy(c1Arr, 0, c1Arr2, 0, length);
            this.f18389i1iIiI[length] = c1;
        }
        I1IILIIL(c1, cArr);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m14760LLlI1(C1 c1, char[][] cArr) {
        if (c1 == null || !c1.Lil()) {
            return;
        }
        C1[] c1Arr = this.f32420LLl;
        if (c1Arr == null || c1Arr.length == 0) {
            this.f32420LLl = new C1[]{c1};
        } else {
            int length = c1Arr.length;
            C1[] c1Arr2 = new C1[1 + length];
            this.f32420LLl = c1Arr2;
            System.arraycopy(c1Arr, 0, c1Arr2, 0, length);
            this.f32420LLl[length] = c1;
        }
        c1.f423ilILI = Boolean.TRUE;
        l1Lll(c1, cArr);
    }

    public static /* synthetic */ boolean LL1IL(char[] cArr) {
        return cArr != f32416IiIllLI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule
    public void I1I(char[] cArr, char[][] cArr2) {
        C1 c1M14747iI1iI = m14747iI1iI(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, cArr));
        if (c1M14747iI1iI == null || !c1M14747iI1iI.Lil()) {
            return;
        }
        m14760LLlI1(c1M14747iI1iI, cArr2);
    }

    public void I1IILIIL(C1 c1, char[][] cArr) {
        LlLLL llLLL;
        if (cArr == null || cArr.length <= 0) {
            return;
        }
        Map map = this.f32427lili;
        if (map != null) {
            llLLL = (LlLLL) map.get(c1);
        } else {
            this.f32427lili = new HashMap();
            llLLL = null;
        }
        if (llLLL == null) {
            llLLL = new LlLLL(cArr.length);
            this.f32427lili.put(c1, llLLL);
        }
        for (char[] cArr2 : cArr) {
            llLLL.IL1Iii(cArr2);
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public char[][] m14739I1L11L() {
        if (this.f18381IlL == null) {
            return null;
        }
        for (C1 c1 : this.f32420LLl) {
            this.f18381IlL.IL1Iii(c1.iIi1());
        }
        for (C1 c12 : this.f18389i1iIiI) {
            this.f18381IlL.IL1Iii(c12.iIi1());
        }
        Map map = this.f18384ilILI;
        if (map != null) {
            for (Lil[] lilArr : map.values()) {
                for (Lil lil : lilArr) {
                    this.f18381IlL.IL1Iii(((AbstractC3741ILl) lil).f18399lll.iIi1());
                }
            }
        }
        return this.f18381IlL.f2044ill;
    }

    /* JADX INFO: renamed from: IIi丨丨I */
    public C1 mo704IIiI(char[] cArr) {
        return (C1) this.f18390lLILiL.IL1Iii(cArr);
    }

    /* JADX INFO: renamed from: ILL丨Ii */
    public Stream mo664ILLIi(boolean z) {
        return Stream.of((Object[]) (z ? iIilII1() : m14756li11()));
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean m14740I() {
        return (this.f32423iIiII & 32) != 0;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m14741IIi(IUpdatableModule.UpdateKind updateKind) {
        if (this.f18382i1lil[updateKind.ordinal()]) {
            return;
        }
        this.f18382i1lil[updateKind.ordinal()] = true;
        InterfaceC1119 interfaceC1119 = this.f18379Il1Ll1.f32594LIL;
        if (interfaceC1119 instanceof IModuleAwareNameEnvironment) {
            ((IModuleAwareNameEnvironment) interfaceC1119).iIi1(this, updateKind);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule
    /* JADX INFO: renamed from: I丨L */
    public void mo14692IL(char[] cArr) {
        this.f32425iii = cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        return p046LIIi.ILil.m1958iI1iI('\"', this.f18385lilIL);
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Supplier m14742L11() {
        return new Supplier() { // from class: Il1iLLi.I1IILIIL
            @Override // java.util.function.Supplier
            public final Object get() {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.llliI(this.f21545IL1Iii);
            }
        };
    }

    public char[] L1iI1() {
        return this.f18385lilIL;
    }

    public l LI11(boolean z, boolean z2) {
        if (z && this.f32418I1iIi == null) {
            if (!this.f18379Il1Ll1.f18600i1i.f32979iIilII1 && !z2) {
                return null;
            }
            this.f32418I1iIi = new l(3);
        }
        return this.f32418I1iIi;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public LiL1 m14743LIl(char[][] cArr) {
        if (cArr == null || cArr.length == 0) {
            return this.f18379Il1Ll1.f32593LIIiL;
        }
        LiL1 liL1I1 = i1(cArr[0]);
        if (liL1I1 == null) {
            return null;
        }
        for (int i = 1; i < cArr.length; i++) {
            liL1I1 = m14751ili11(liL1I1, cArr[i]);
            if (liL1I1 == null) {
                return null;
            }
        }
        return liL1I1;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public C1 m14744LIll(char[][] cArr, LiL1 liL1) {
        C1 c1 = new C1(cArr, liL1, this.f18379Il1Ll1, this);
        this.f18390lLILiL.ILil(p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR), c1);
        return c1;
    }

    public C1[] LLL() {
        m14741IIi(IUpdatableModule.UpdateKind.PACKAGE);
        return this.f32420LLl;
    }

    /* JADX INFO: renamed from: LlIl丨 */
    public ILL[] mo665LlIl() {
        ILL[] illArr = this.f18383iLLILi;
        if (illArr != null) {
            return illArr;
        }
        Collection collection = (Collection) m14761().get();
        if (collection.contains(this)) {
            return I1I.f32406ilIlIiI;
        }
        ILL illLIlLi = this.f18379Il1Ll1.LIlLi();
        if (!p046LIIi.ILil.I11li1(this.f18385lilIL, TypeConstants.f32538i1IlIiLI) && illLIlLi != null && illLIlLi != this.f18379Il1Ll1.f18608Li) {
            collection.add(illLIlLi);
        }
        ILL[] illArr2 = collection.size() > 0 ? (ILL[]) collection.toArray(new ILL[collection.size()]) : I1I.f32406ilIlIiI;
        this.f18383iLLILi = illArr2;
        return illArr2;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean m14745LlLiLL() {
        return (this.f32426l1 & 70368744177664L) != 0;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public C1 m14747iI1iI(char[][] cArr) {
        C1 c1;
        char[] cArrLil = p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR);
        C1 c12 = (C1) this.f18390lLILiL.IL1Iii(cArrLil);
        if (c12 != null) {
            return c12;
        }
        if (cArr.length > 1) {
            C1 c1M14747iI1iI = m14747iI1iI(p046LIIi.ILil.m1953LlLiLL(cArr, 0, cArr.length - 1));
            c1 = new C1(cArr, c1M14747iI1iI, this.f18379Il1Ll1, this);
            c1M14747iI1iI.mo689l(c1, this);
        } else {
            c1 = new C1(cArr[0], this.f18379Il1Ll1, this);
            if (this.f18379Il1Ll1.lL(cArr[0]) == C3742il.f32588I1iIi) {
                this.f18379Il1Ll1.f32598LlIILI.ILil(cArr[0], null);
            }
        }
        this.f18390lLILiL.ILil(cArrLil, c1);
        return c1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public char[] iIi1() {
        return this.f18385lilIL;
    }

    public ILL[] iIilII1() {
        m14741IIi(IUpdatableModule.UpdateKind.MODULE);
        return this.f18388II;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m14748iIl1il(I1I i1i, Il1iLLi.ILil[] iLilArr, boolean z) {
        Il1iLLi.I1I i1i2;
        if (iLilArr == null || iLilArr.length == 0) {
            l lVarLI11 = LI11(false, z);
            i1i2 = lVarLI11 != null ? (Il1iLLi.I1I) lVarLI11.ILil(i1i) : null;
            if (i1i2 == null) {
                return;
            }
        } else {
            l lVarLI112 = LI11(true, z);
            if (lVarLI112 == null) {
                return;
            }
            i1i2 = (Il1iLLi.I1I) lVarLI112.ILil(i1i);
            if (i1i2 == null) {
                i1i2 = new Il1iLLi.I1I();
            }
        }
        m14757i11LL(i1i, i1i2.mo475IL(iLilArr));
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean m14749iILilI(ILL ill) {
        if (this.f18380IIiI == null) {
            HashSet hashSet = new HashSet();
            m14746L1l(hashSet);
            this.f18380IIiI = hashSet;
        }
        return this.f18380IIiI.contains(ill);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public LiL1 m14751ili11(LiL1 liL1, char[] cArr) {
        char[][] cArrIIlLiL;
        C1 c1Mo680L1l;
        LiL1 liL1Mo675IIi = liL1 != null ? liL1.mo675IIi(cArr) : this.f18379Il1Ll1.lL(cArr);
        if (liL1Mo675IIi != null) {
            if (liL1Mo675IIi == C3742il.f32588I1iIi) {
                return null;
            }
            return liL1Mo675IIi;
        }
        char[][] cArr2 = liL1 == null ? p046LIIi.ILil.f22452ILil : liL1.f425ILlLl;
        char[][] cArrI1I = p046LIIi.ILil.I1I(cArr2, cArr);
        char[] cArrLil = p046LIIi.ILil.Lil(cArrI1I, FilenameUtils.EXTENSION_SEPARATOR);
        LiL1 liL1IL1Iii = this.f18390lLILiL.IL1Iii(cArrLil);
        C3742il c3742il = this.f18379Il1Ll1;
        if (c3742il.f18592ILi) {
            cArrIIlLiL = ((IModuleAwareNameEnvironment) c3742il.f32594LIL).iIlLiL(cArrI1I, L1iI1());
            if (liL1IL1Iii == null && cArrIIlLiL != null) {
                if (p046LIIi.ILil.iIi1(cArrIIlLiL, this.f18385lilIL)) {
                    if (liL1 != null && (c1Mo680L1l = liL1.mo680L1l(this)) != null && c1Mo680L1l != liL1) {
                        liL1IL1Iii = c1Mo680L1l.mo675IIi(cArr);
                    }
                    if (liL1IL1Iii == null) {
                        liL1IL1Iii = m14744LIll(cArrI1I, liL1);
                    }
                } else {
                    for (char[] cArr3 : cArrIIlLiL) {
                        ILL illII = this.f18379Il1Ll1.f18611lILiL.iI(cArr3);
                        if (illII != null) {
                            liL1IL1Iii = IL1iLI.m828LIl(illII.mo704IIiI(cArrLil), liL1IL1Iii, this);
                        }
                    }
                }
            }
        } else {
            if (c3742il.f32594LIL.mo2813IL(cArr2, cArr)) {
                liL1IL1Iii = m14744LIll(cArrI1I, liL1);
            }
            cArrIIlLiL = null;
        }
        LiL1 liL1M14758iILLl = m14758iILLl(liL1IL1Iii, cArrI1I, cArrIIlLiL);
        if (liL1M14758iILLl != null && liL1M14758iILLl.Lil()) {
            if (cArr2.length != 0) {
                return liL1 != null ? liL1.mo689l(liL1M14758iILLl, this) : liL1M14758iILLl;
            }
            this.f18379Il1Ll1.f32598LlIILI.ILil(cArr, liL1M14758iILLl);
            return liL1M14758iILLl;
        }
        if (liL1 == null) {
            this.f18379Il1Ll1.f32598LlIILI.ILil(cArr, C3742il.f32588I1iIi);
        } else if (liL1M14758iILLl == null) {
            liL1.I11L(cArr);
        } else {
            liL1.f21611lili.ILil(cArr, liL1M14758iILLl);
        }
        return null;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public C1 m14752ill(char[] cArr) {
        C1 c1 = new C1(cArr, this.f18379Il1Ll1, this);
        this.f18390lLILiL.ILil(cArr, c1);
        return c1;
    }

    public void l1Lll(C1 c1, char[][] cArr) {
        LlLLL llLLL;
        if (cArr == null || cArr.length <= 0) {
            return;
        }
        Map map = this.f32421Ll;
        if (map != null) {
            llLLL = (LlLLL) map.get(c1);
        } else {
            this.f32421Ll = new HashMap();
            llLLL = null;
        }
        if (llLLL == null) {
            llLLL = new LlLLL(cArr.length);
            this.f32421Ll.put(c1, llLLL);
        }
        for (char[] cArr2 : cArr) {
            llLLL.IL1Iii(cArr2);
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ILL[] m14756li11() {
        m14741IIi(IUpdatableModule.UpdateKind.MODULE);
        return this.f18387ILlLl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule
    public char[] name() {
        return this.f18385lilIL;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(30);
        if (m14740I()) {
            stringBuffer.append("open ");
        }
        stringBuffer.append("module " + new String(iIi1()));
        if (this.f18387ILlLl.length > 0) {
            stringBuffer.append("\n/*    requires    */\n");
            for (int i = 0; i < this.f18387ILlLl.length; i++) {
                stringBuffer.append("\n\t");
                ILL[] illArr = this.f18388II;
                if (illArr != null) {
                    int length = illArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (illArr[i2] == this.f18387ILlLl[i]) {
                                stringBuffer.append("transitive ");
                                break;
                            }
                            i2++;
                        }
                    }
                }
                stringBuffer.append(this.f18387ILlLl[i].f18385lilIL);
            }
        } else {
            stringBuffer.append("\nNo Requires");
        }
        C1[] c1Arr = this.f32420LLl;
        if (c1Arr == null || c1Arr.length <= 0) {
            stringBuffer.append("\nNo Exports");
        } else {
            stringBuffer.append("\n/*    exports    */\n");
            int i3 = 0;
            while (true) {
                C1[] c1Arr2 = this.f32420LLl;
                if (i3 >= c1Arr2.length) {
                    break;
                }
                C1 c1 = c1Arr2[i3];
                stringBuffer.append("\n\t");
                if (c1 == null) {
                    stringBuffer.append("<unresolved>");
                } else {
                    stringBuffer.append(c1.iIi1());
                    Map map = this.f32421Ll;
                    LlLLL llLLL = map != null ? (LlLLL) map.get(c1) : null;
                    if (llLLL != null) {
                        stringBuffer.append(" to ");
                        int i4 = llLLL.f2045;
                        char[][] cArr = new char[i4][];
                        llLLL.ILil(cArr);
                        int i5 = 0;
                        String str = "";
                        while (i5 < i4) {
                            char[] cArr2 = cArr[i5];
                            stringBuffer.append(str);
                            stringBuffer.append(cArr2);
                            i5++;
                            str = ", ";
                        }
                    }
                }
                i3++;
            }
        }
        C1[] c1Arr3 = this.f18389i1iIiI;
        if (c1Arr3 == null || c1Arr3.length <= 0) {
            stringBuffer.append("\nNo Opens");
        } else {
            stringBuffer.append("\n/*    exports    */\n");
            int i6 = 0;
            while (true) {
                C1[] c1Arr4 = this.f18389i1iIiI;
                if (i6 >= c1Arr4.length) {
                    break;
                }
                C1 c12 = c1Arr4[i6];
                stringBuffer.append("\n\t");
                if (c12 == null) {
                    stringBuffer.append("<unresolved>");
                } else {
                    stringBuffer.append(c12.iIi1());
                    Map map2 = this.f32427lili;
                    LlLLL llLLL2 = map2 != null ? (LlLLL) map2.get(c12) : null;
                    if (llLLL2 != null) {
                        stringBuffer.append(" to ");
                        int i7 = llLLL2.f2045;
                        char[][] cArr3 = new char[i7][];
                        llLLL2.ILil(cArr3);
                        int i8 = 0;
                        String str2 = "";
                        while (i8 < i7) {
                            char[] cArr4 = cArr3[i8];
                            stringBuffer.append(str2);
                            stringBuffer.append(cArr4);
                            i8++;
                            str2 = ", ";
                        }
                    }
                }
                i6++;
            }
        }
        Lil[] lilArr = this.f32419Il1;
        if (lilArr == null || lilArr.length <= 0) {
            stringBuffer.append("\nNo Uses");
        } else {
            stringBuffer.append("\n/*    uses    /*\n");
            for (int i9 = 0; i9 < this.f32419Il1.length; i9++) {
                stringBuffer.append("\n\t");
                stringBuffer.append(this.f32419Il1[i9].mo580ill());
            }
        }
        Lil[] lilArr2 = this.f32424iLl;
        if (lilArr2 == null || lilArr2.length <= 0) {
            stringBuffer.append("\nNo Services");
        } else {
            stringBuffer.append("\n/*    Services    */\n");
            for (int i10 = 0; i10 < this.f32424iLl.length; i10++) {
                stringBuffer.append("\n\t");
                stringBuffer.append("provides ");
                stringBuffer.append(this.f32424iLl[i10].mo580ill());
                stringBuffer.append(" with ");
                Map map3 = this.f18384ilILI;
                if (map3 == null || !map3.containsKey(this.f32424iLl[i10])) {
                    stringBuffer.append("<missing implementations>");
                } else {
                    Lil[] lilArr3 = (Lil[]) this.f18384ilILI.get(this.f32424iLl[i10]);
                    int length2 = lilArr3.length;
                    int i11 = 0;
                    String str3 = "";
                    while (i11 < length2) {
                        Lil lil = lilArr3[i11];
                        stringBuffer.append(str3);
                        stringBuffer.append(lil.mo580ill());
                        i11++;
                        str3 = ", ";
                    }
                }
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Supplier m14761() {
        return new Supplier() { // from class: Il1iLLi.ill1LI1l
            @Override // java.util.function.Supplier
            public final Object get() {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.m14737l(this.f21634IL1Iii);
            }
        };
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static /* synthetic */ void m14734L111(Set set, ILL ill) {
        if (set.add(ill)) {
            ill.m14746L1l(set);
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static /* synthetic */ void m14735LlLLL(HashSet hashSet, ILL ill) {
        hashSet.add(ill);
        ill.m14746L1l(hashSet);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static /* synthetic */ void m14736lIII(HashSet hashSet, ILL ill) {
        hashSet.add(ill);
        ill.m14753l1IIi1(hashSet);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static /* synthetic */ void m147381(Set set, ILL ill) {
        if (set.add(ill)) {
            ill.m14753l1IIi1(set);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public void I11li1(Il1iLLi.ILil[] iLilArr, boolean z) {
        m14748iIl1il(this, iLilArr, z);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean mo14750iiIIi11(LiL1 liL1, ILL ill) {
        LlLLL llLLL;
        C1 c1Mo680L1l = liL1.mo680L1l(this);
        if (c1Mo680L1l != null) {
            if (this.f18386lll) {
                if (liL1.f21610iLl != this) {
                    return false;
                }
                return true;
            }
            for (C1 c1 : LLL()) {
                if (c1.i1(c1Mo680L1l)) {
                    Map map = this.f32421Ll;
                    if (map == null || (llLLL = (LlLLL) map.get(c1)) == null) {
                        return true;
                    }
                    if (ill.I1()) {
                        return llLLL.m2489IL(f18378l);
                    }
                    return llLLL.m2489IL(ill.name());
                }
            }
        }
        return false;
    }

    public List lL(char[][] cArr) {
        if (I1() && cArr != null) {
            return (List) Arrays.stream(cArr).filter(new Predicate() { // from class: Il1iLLi.丨i1丨1i
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.LL1IL((char[]) obj);
                }
            }).map(new Function() { // from class: Il1iLLi.L1iI1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f21575IL1Iii.f18379Il1Ll1.iI((char[]) obj);
                }
            }).filter(new Predicate() { // from class: Il1iLLi.lL
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return iI.IL1Iii((org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) obj);
                }
            }).collect(Collectors.toList());
        }
        return Arrays.asList(mo665LlIl());
    }

    public boolean llI(LiL1 liL1) {
        if (liL1.mo682iI1iI(this)) {
            return true;
        }
        for (ILL ill : mo665LlIl()) {
            if (ill.mo14750iiIIi11(liL1, this)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int m14755lliiI1() {
        mo490L11I();
        return this.f32422iIL;
    }

    /* JADX INFO: renamed from: 丨i1丨1i */
    public char[] mo707i11i() {
        return L1iI1();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public LiL1 m14758iILLl(LiL1 liL1, char[][] cArr, char[][] cArr2) {
        Iterator it = lL(cArr2).iterator();
        while (it.hasNext()) {
            liL1 = IL1iLI.m828LIl(((ILL) it.next()).mo704IIiI(p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR)), liL1, this);
        }
        return liL1;
    }

    public /* synthetic */ ILL(C3742il c3742il, ILL ill) {
        this(c3742il);
    }

    public ILL(char[] cArr) {
        this.f32422iIL = 0;
        this.f18383iLLILi = null;
        this.f18386lll = false;
        this.f18382i1lil = new boolean[IUpdatableModule.UpdateKind.valuesCustom().length];
        this.f32418I1iIi = null;
        this.f18385lilIL = cArr;
        ILL[] illArr = I1I.f32406ilIlIiI;
        this.f18387ILlLl = illArr;
        this.f18388II = illArr;
        C1[] c1Arr = I1I.f18371lILiL;
        this.f32420LLl = c1Arr;
        this.f18389i1iIiI = c1Arr;
        Lil[] lilArr = I1I.f18369Li;
        this.f32419Il1 = lilArr;
        this.f32424iLl = lilArr;
        this.f18390lLILiL = new LlIII.ILL(5);
    }

    public ILL(char[] cArr, C3742il c3742il) {
        this.f32422iIL = 0;
        this.f18383iLLILi = null;
        this.f18386lll = false;
        this.f18382i1lil = new boolean[IUpdatableModule.UpdateKind.valuesCustom().length];
        this.f32418I1iIi = null;
        this.f18385lilIL = cArr;
        ILL[] illArr = I1I.f32406ilIlIiI;
        this.f18387ILlLl = illArr;
        this.f18388II = illArr;
        this.f18379Il1Ll1 = new C3742il(c3742il.f18611lILiL, this);
        this.f18390lLILiL = new LlIII.ILL(5);
    }
}
