package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.C1;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleCollection;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: renamed from: freemarker.core.llL丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3303llL1 extends ii111i {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final freemarker.template.iIi1 f14882I1L11L = new SimpleCollection((Collection) new ArrayList(0));

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final L111 f14883ILLIi = new ILil();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29681LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14884iI1iI;

    /* JADX INFO: renamed from: freemarker.core.llL丨1$ILil */
    public static class ILil implements LIll, InterfaceC3345ill, C1 {
        public ILil() {
        }

        @Override // freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            return null;
        }

        @Override // freemarker.template.l
        public boolean isEmpty() {
            return true;
        }

        @Override // freemarker.template.InterfaceC3345ill
        public int size() {
            return 0;
        }

        @Override // freemarker.template.l
        public L111 get(String str) {
            return null;
        }

        @Override // freemarker.template.LIll
        public String getAsString() {
            return "";
        }

        @Override // freemarker.template.C1
        public C1.ILil keyValuePairIterator() {
            return li1.llliI.f31199ILL;
        }

        @Override // freemarker.template.LlLLL
        public freemarker.template.iIi1 keys() {
            return C3303llL1.f14882I1L11L;
        }

        @Override // freemarker.template.LlLLL
        public freemarker.template.iIi1 values() {
            return C3303llL1.f14882I1L11L;
        }
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return false;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        L111 l111M9833i11LL;
        ii111i ii111iVar = this.f29681LLL;
        if (ii111iVar instanceof C3312II) {
            boolean zM9367L11Li = environment.m9367L11Li(true);
            try {
                l111M9833i11LL = this.f29681LLL.m9833i11LL(environment);
                environment.m9367L11Li(zM9367L11Li);
            } catch (InvalidReferenceException unused) {
                environment.m9367L11Li(zM9367L11Li);
                l111M9833i11LL = null;
            } catch (Throwable th) {
                environment.m9367L11Li(zM9367L11Li);
                throw th;
            }
        } else {
            l111M9833i11LL = ii111iVar.m9833i11LL(environment);
        }
        if (l111M9833i11LL != null) {
            return l111M9833i11LL;
        }
        ii111i ii111iVar2 = this.f14884iI1iI;
        return ii111iVar2 == null ? f14883ILLIi : ii111iVar2.m9833i11LL(environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        if (this.f14884iI1iI == null) {
            return this.f29681LLL.mo9438L111() + '!';
        }
        return this.f29681LLL.mo9438L111() + '!' + this.f14884iI1iI.mo9438L111();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "...!...";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        ii111i ii111iVarI1IILIIL = this.f29681LLL.I1IILIIL(str, ii111iVar, iL1Iii);
        ii111i ii111iVar2 = this.f14884iI1iI;
        return new C3303llL1(ii111iVarI1IILIIL, ii111iVar2 != null ? ii111iVar2.I1IILIIL(str, ii111iVar, iL1Iii) : null);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29681LLL;
        }
        if (i == 1) {
            return this.f14884iI1iI;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3303llL1(ii111i ii111iVar, ii111i ii111iVar2) {
        this.f29681LLL = ii111iVar;
        this.f14884iI1iI = ii111iVar2;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.IL1Iii(i);
    }
}
