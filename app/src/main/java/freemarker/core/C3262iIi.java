package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.core.ii111i;
import freemarker.template.IIi;
import freemarker.template.IIiI;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: freemarker.core.iIi丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C3262iIi extends ii111i {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static Class[] f14708ILLIi;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f14709I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29570LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14710iI1iI;

    /* JADX INFO: renamed from: freemarker.core.iIi丨$IL1Iii */
    public class IL1Iii implements InterfaceC1030 {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ boolean f14711IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f14712L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ int f29571LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ int f14713LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public boolean f14715ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1030 f14716lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f14717;

        @Override // freemarker.template.InterfaceC1030
        public L111 next() throws TemplateModelException {
            IL1Iii();
            if (!this.f14712L11 && this.f14717 > this.f14713LlIl) {
                throw new _TemplateModelException("Iterator has no more elements (at index ", Integer.valueOf(this.f14717), ")");
            }
            if (!this.f14711IIiI && !this.f14716lliiI1.hasNext()) {
                throw C3262iIi.this.m9552iI1L1Ll(this.f14717, this.f14713LlIl);
            }
            L111 next = this.f14716lliiI1.next();
            this.f14717++;
            return next;
        }

        public IL1Iii(boolean z, int i, boolean z2, InterfaceC1030 interfaceC1030, int i2) {
            this.f14712L11 = z;
            this.f14713LlIl = i;
            this.f14711IIiI = z2;
            this.f14716lliiI1 = interfaceC1030;
            this.f29571LLL = i2;
        }

        public void IL1Iii() throws TemplateModelException {
            if (this.f14715ill) {
                return;
            }
            C3262iIi.this.m9553iLiLI(this.f14716lliiI1, this.f29571LLL);
            this.f14717 = this.f29571LLL;
            this.f14715ill = true;
        }

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() throws TemplateModelException {
            IL1Iii();
            if (this.f14712L11 || this.f14717 <= this.f14713LlIl) {
                if (this.f14711IIiI && !this.f14716lliiI1.hasNext()) {
                    return false;
                }
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public final void m9553iLiLI(InterfaceC1030 interfaceC1030, int i) throws TemplateModelException {
        for (int i2 = 0; i2 < i; i2++) {
            if (!interfaceC1030.hasNext()) {
                throw new _TemplateModelException(this.f29570LLL, "Range start index ", Integer.valueOf(i), " is out of bounds, as the sliced sequence only has ", Integer.valueOf(i2), " elements.");
            }
            interfaceC1030.next();
        }
    }

    @Override // freemarker.core.ii111i
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public void mo9434lIIiIlL() {
        this.f14709I1L11L = true;
    }

    public final L111 li(L111 l111, int i, Environment environment) throws _MiscTemplateException, TemplateModelException, UnexpectedTypeException {
        int size;
        int i2 = 0;
        if (l111 instanceof InterfaceC3345ill) {
            InterfaceC3345ill interfaceC3345ill = (InterfaceC3345ill) l111;
            try {
                size = interfaceC3345ill.size();
            } catch (Exception unused) {
                size = Integer.MAX_VALUE;
            }
            if (i < size) {
                return interfaceC3345ill.get(i);
            }
            return null;
        }
        if (l111 instanceof C1lIii) {
            C1lIii c1lIii = (C1lIii) l111;
            if (c1lIii.m9895lLi1LL()) {
                if (i < 0) {
                    return null;
                }
                InterfaceC1030 it = c1lIii.iterator();
                while (it.hasNext()) {
                    L111 next = it.next();
                    if (i == i2) {
                        return next;
                    }
                    i2++;
                }
                return null;
            }
        }
        try {
            String strMo9769iIl1il = this.f14710iI1iI.mo9769iIl1il(environment);
            try {
                return new SimpleScalar(strMo9769iIl1il.substring(i, i + 1));
            } catch (IndexOutOfBoundsException e) {
                if (i < 0) {
                    throw new _MiscTemplateException("Negative index not allowed: ", Integer.valueOf(i));
                }
                if (i >= strMo9769iIl1il.length()) {
                    throw new _MiscTemplateException("String index out of range: The index was ", Integer.valueOf(i), " (0-based), but the length of the string is only ", Integer.valueOf(strMo9769iIl1il.length()), mo.ono);
                }
                throw new RuntimeException("Can't explain exception", e);
            }
        } catch (NonStringException unused2) {
            throw new UnexpectedTypeException(this.f14710iI1iI, l111, "sequence or string or something automatically convertible to string (number, date or boolean)", f14708ILLIi, l111 instanceof l ? "You had a numberical value inside the []. Currently that's only supported for sequences (lists) and strings. To get a Map item with a non-string key, use myMap?api.get(myKey)." : null, environment);
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    static {
        Class[] clsArr = new Class[NonStringException.STRING_COERCABLE_TYPES.length + 1];
        f14708ILLIi = clsArr;
        int i = 0;
        clsArr[0] = InterfaceC3345ill.class;
        while (true) {
            Class[] clsArr2 = NonStringException.STRING_COERCABLE_TYPES;
            if (i >= clsArr2.length) {
                return;
            }
            int i2 = i + 1;
            f14708ILLIi[i2] = clsArr2[i];
            i = i2;
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws InvalidReferenceException, UnexpectedTypeException {
        L111 l111M9833i11LL = this.f14710iI1iI.m9833i11LL(environment);
        if (l111M9833i11LL == null) {
            if (environment.lI1I1()) {
                return null;
            }
            throw InvalidReferenceException.getInstance(this.f14710iI1iI, environment);
        }
        L111 l111M9833i11LL2 = this.f29570LLL.m9833i11LL(environment);
        if (l111M9833i11LL2 == null) {
            if (environment.lI1I1()) {
                l111M9833i11LL2 = LIll.f15081il;
            } else {
                this.f29570LLL.lL(null, environment);
            }
        }
        L111 l111 = l111M9833i11LL2;
        if (l111 instanceof IIi) {
            return li(l111M9833i11LL, this.f29570LLL.LII(l111, environment).intValue(), environment);
        }
        if (l111 instanceof LIll) {
            return m9554iil1(l111M9833i11LL, ililL1L1.m9625llL1ii((LIll) l111, this.f29570LLL, environment), environment);
        }
        if (l111 instanceof Il1Ll1) {
            return m9556IillIi(l111M9833i11LL, (Il1Ll1) l111, environment);
        }
        throw new UnexpectedTypeException(this.f29570LLL, l111, "number, range, or string", new Class[]{IIi.class, LIll.class, iIiII.class}, environment);
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        if (this.f14952lliiI1 == null) {
            return this.f14710iI1iI.ILI1Ll() && this.f29570LLL.ILI1Ll();
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return i == 0 ? C3310ILlLl.f29695I1I : C3310ILlLl.f29698Ilil;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f14710iI1iI.mo9438L111() + "[" + this.f29570LLL.mo9438L111() + "]";
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "...[...]";
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public final _TemplateModelException m9552iI1L1Ll(int i, int i2) {
        return new _TemplateModelException(this.f29570LLL, "Range end index ", Integer.valueOf(i2), " is out of bounds, as sliced sequence only has ", Integer.valueOf(i), " elements.");
    }

    public final L111 iIlL1(boolean z) {
        return z ? IIiI.m9933il(this) < IIiI.f15064IL ? new SimpleSequence(Collections.EMPTY_LIST, (InterfaceC3344ILl) null) : li1.llliI.f17021L11I : LIll.f15081il;
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public final L111 m9554iil1(L111 l111, String str, Environment environment) throws NonHashException {
        if (l111 instanceof l) {
            return ((l) l111).get(str);
        }
        throw new NonHashException(this.f14710iI1iI, l111, environment);
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new C3262iIi(this.f14710iI1iI.I1IILIIL(str, ii111iVar, iL1Iii), this.f29570LLL.I1IILIIL(str, ii111iVar, iL1Iii));
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0155  */
    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.template.L111 m9556IillIi(freemarker.template.L111 r33, freemarker.core.Il1Ll1 r34, freemarker.core.Environment r35) throws freemarker.core._MiscTemplateException, freemarker.template.TemplateModelException, freemarker.core.UnexpectedTypeException {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3262iIi.m9556IillIi(freemarker.template.L11丨丨丨1, freemarker.core.Il1丨Ll丨1, freemarker.core.Environment):freemarker.template.L11丨丨丨1");
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        return i == 0 ? this.f14710iI1iI : this.f29570LLL;
    }

    public C3262iIi(ii111i ii111iVar, ii111i ii111iVar2) {
        this.f14710iI1iI = ii111iVar;
        this.f29570LLL = ii111iVar2;
        ii111iVar.mo9434lIIiIlL();
    }

    public final L111 lLIL1(InterfaceC1030 interfaceC1030, Il1Ll1 il1Ll1, int i) throws _MiscTemplateException, TemplateModelException {
        int iI1I = il1Ll1.I1I();
        int i2 = 0;
        int iMax = Math.max(iI1I - (il1Ll1.size() - 1), 0);
        int i3 = iI1I - iMax;
        L111[] l111Arr = new L111[i3 + 1];
        while (i2 <= iI1I && interfaceC1030.hasNext()) {
            L111 next = interfaceC1030.next();
            if (i2 >= iMax) {
                l111Arr[i3] = next;
                i3--;
            }
            i2++;
        }
        if (i3 == -1) {
            return new SimpleSequence(Arrays.asList(l111Arr), (InterfaceC3344ILl) null);
        }
        throw new _MiscTemplateException(this, "Range top index " + iI1I + " (0-based) is outside the sliced sequence of length " + i2 + mo.ono);
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final L111 m9555ILI(InterfaceC1030 interfaceC1030, Il1Ll1 il1Ll1, int i, boolean z) throws TemplateModelException {
        ArrayList arrayList;
        int iI1I = il1Ll1.I1I();
        int size = iI1I + (il1Ll1.size() - 1);
        boolean zMo9480IiL = il1Ll1.mo9480IiL();
        boolean zILL = il1Ll1.ILL();
        if (this.f14709I1L11L) {
            IL1Iii iL1Iii = new IL1Iii(zILL, size, zMo9480IiL, interfaceC1030, iI1I);
            if (i != -1 && z) {
                return new ILIIiI(iL1Iii, i, true);
            }
            return new i11LI(iL1Iii, true);
        }
        if (i != -1) {
            arrayList = new ArrayList(i);
        } else {
            arrayList = new ArrayList();
        }
        m9553iLiLI(interfaceC1030, iI1I);
        while (true) {
            if (!zILL && iI1I > size) {
                break;
            }
            if (!interfaceC1030.hasNext()) {
                if (!zMo9480IiL) {
                    throw m9552iI1L1Ll(iI1I, size);
                }
            } else {
                arrayList.add(interfaceC1030.next());
                iI1I++;
            }
        }
        return new SimpleSequence(arrayList, (InterfaceC3344ILl) null);
    }
}
