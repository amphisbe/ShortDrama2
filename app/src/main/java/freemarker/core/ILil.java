package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.IIi;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LlLLL;
import freemarker.template.SimpleNumber;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29510LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14604iI1iI;

    public static final class I1I implements InterfaceC3345ill {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final InterfaceC3345ill f14605ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final InterfaceC3345ill f14606;

        @Override // freemarker.template.InterfaceC3345ill
        public L111 get(int i) throws TemplateModelException {
            int size = this.f14605ill.size();
            return i < size ? this.f14605ill.get(i) : this.f14606.get(i - size);
        }

        @Override // freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f14605ill.size() + this.f14606.size();
        }

        public I1I(InterfaceC3345ill interfaceC3345ill, InterfaceC3345ill interfaceC3345ill2) {
            this.f14605ill = interfaceC3345ill;
            this.f14606 = interfaceC3345ill2;
        }
    }

    public static class IL1Iii implements l {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final l f14607ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final l f14608;

        @Override // freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            L111 l111 = this.f14608.get(str);
            return l111 != null ? l111 : this.f14607ill.get(str);
        }

        @Override // freemarker.template.l
        public boolean isEmpty() {
            return this.f14607ill.isEmpty() && this.f14608.isEmpty();
        }

        public IL1Iii(l lVar, l lVar2) {
            this.f14607ill = lVar;
            this.f14608 = lVar2;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.ILil$ILil, reason: collision with other inner class name */
    public static final class C1023ILil extends IL1Iii implements LlLLL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public CollectionAndSequence f14609L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public CollectionAndSequence f14610LlIl;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m9478iILLL1() throws TemplateModelException {
            if (this.f14610LlIl == null) {
                SimpleSequence simpleSequence = new SimpleSequence(size());
                int size = this.f14609L11.size();
                for (int i = 0; i < size; i++) {
                    simpleSequence.add(get(((LIll) this.f14609L11.get(i)).getAsString()));
                }
                this.f14610LlIl = new CollectionAndSequence(simpleSequence);
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m9479lLi1LL() throws TemplateModelException {
            if (this.f14609L11 == null) {
                HashSet hashSet = new HashSet();
                SimpleSequence simpleSequence = new SimpleSequence(32);
                I1I(hashSet, simpleSequence, (LlLLL) this.f14607ill);
                I1I(hashSet, simpleSequence, (LlLLL) this.f14608);
                this.f14609L11 = new CollectionAndSequence(simpleSequence);
            }
        }

        public C1023ILil(LlLLL llLLL, LlLLL llLLL2) {
            super(llLLL, llLLL2);
        }

        public static void I1I(Set set, SimpleSequence simpleSequence, LlLLL llLLL) throws TemplateModelException {
            InterfaceC1030 it = llLLL.keys().iterator();
            while (it.hasNext()) {
                LIll lIll = (LIll) it.next();
                if (set.add(lIll.getAsString())) {
                    simpleSequence.add(lIll);
                }
            }
        }

        @Override // freemarker.template.LlLLL
        public freemarker.template.iIi1 keys() throws TemplateModelException {
            m9479lLi1LL();
            return this.f14609L11;
        }

        @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
        public int size() throws TemplateModelException {
            m9479lLi1LL();
            return this.f14609L11.size();
        }

        @Override // freemarker.template.LlLLL
        public freemarker.template.iIi1 values() throws TemplateModelException {
            m9478iILLL1();
            return this.f14610LlIl;
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    public static L111 LIlLi(Environment environment, ilI1ILI ili1ili, ii111i ii111iVar, L111 l111, ii111i ii111iVar2, L111 l1112) {
        if ((l111 instanceof IIi) && (l1112 instanceof IIi)) {
            return lI1I1(environment, ili1ili, ililL1L1.LlLI1((IIi) l111, ii111iVar), ililL1L1.LlLI1((IIi) l1112, ii111iVar2));
        }
        if ((l111 instanceof InterfaceC3345ill) && (l1112 instanceof InterfaceC3345ill)) {
            return new I1I((InterfaceC3345ill) l111, (InterfaceC3345ill) l1112);
        }
        boolean z = (l111 instanceof l) && (l1112 instanceof l);
        try {
            Object objM9626lLi1LL = ililL1L1.m9626lLi1LL(l111, ii111iVar, z, null, environment);
            if (objM9626lLi1LL == null) {
                return li(l111, l1112);
            }
            Object objM9626lLi1LL2 = ililL1L1.m9626lLi1LL(l1112, ii111iVar2, z, null, environment);
            if (objM9626lLi1LL2 == null) {
                return li(l111, l1112);
            }
            if (!(objM9626lLi1LL instanceof String)) {
                LL1L11 ll1l11 = (LL1L11) objM9626lLi1LL;
                return objM9626lLi1LL2 instanceof String ? ililL1L1.ILL(ili1ili, ll1l11, ll1l11.mo9468lLi1LL().mo9541IiL((String) objM9626lLi1LL2)) : ililL1L1.ILL(ili1ili, ll1l11, (LL1L11) objM9626lLi1LL2);
            }
            if (objM9626lLi1LL2 instanceof String) {
                return new SimpleScalar(((String) objM9626lLi1LL).concat((String) objM9626lLi1LL2));
            }
            LL1L11 ll1l112 = (LL1L11) objM9626lLi1LL2;
            return ililL1L1.ILL(ili1ili, ll1l112.mo9468lLi1LL().mo9541IiL((String) objM9626lLi1LL), ll1l112);
        } catch (NonStringOrTemplateOutputException e) {
            if (z) {
                return li(l111, l1112);
            }
            throw e;
        }
    }

    public static L111 li(L111 l111, L111 l1112) {
        if (!(l111 instanceof LlLLL) || !(l1112 instanceof LlLLL)) {
            return new IL1Iii((l) l111, (l) l1112);
        }
        LlLLL llLLL = (LlLLL) l111;
        LlLLL llLLL2 = (LlLLL) l1112;
        return llLLL.size() == 0 ? llLLL2 : llLLL2.size() == 0 ? llLLL : new C1023ILil(llLLL, llLLL2);
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        ii111i ii111iVar = this.f29510LLL;
        L111 l111M9833i11LL = ii111iVar.m9833i11LL(environment);
        ii111i ii111iVar2 = this.f14604iI1iI;
        return LIlLi(environment, this, ii111iVar, l111M9833i11LL, ii111iVar2, ii111iVar2.m9833i11LL(environment));
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        if (this.f14952lliiI1 == null) {
            return this.f29510LLL.ILI1Ll() && this.f14604iI1iI.ILI1Ll();
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29510LLL.mo9438L111() + " + " + this.f14604iI1iI.mo9438L111();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "+";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new ILil(this.f29510LLL.I1IILIIL(str, ii111iVar, iL1Iii), this.f14604iI1iI.I1IILIIL(str, ii111iVar, iL1Iii));
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        return i == 0 ? this.f29510LLL : this.f14604iI1iI;
    }

    public ILil(ii111i ii111iVar, ii111i ii111iVar2) {
        this.f29510LLL = ii111iVar;
        this.f14604iI1iI = ii111iVar2;
    }

    public static L111 lI1I1(Environment environment, ilI1ILI ili1ili, Number number, Number number2) {
        return new SimpleNumber(ililL1L1.m9623lIiI(environment, ili1ili).I1I(number, number2));
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.IL1Iii(i);
    }
}
