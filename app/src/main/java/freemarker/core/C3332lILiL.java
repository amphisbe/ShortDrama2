package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;
import java.util.ArrayList;

/* JADX INFO: renamed from: freemarker.core.丨l丨ILiL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class C3332lILiL extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29731LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final iiIiiL f14955iI1iI;

    public C3332lILiL(ii111i ii111iVar, ArrayList arrayList) {
        this(ii111iVar, new iiIiiL(arrayList));
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return false;
    }

    public C3332lILiL(ii111i ii111iVar, iiIiiL iiiiil) {
        this.f29731LLL = ii111iVar;
        this.f14955iI1iI = iiiiil;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonMethodException {
        L111 l111M9833i11LL = this.f29731LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof InterfaceC3346lIII) {
            InterfaceC3346lIII interfaceC3346lIII = (InterfaceC3346lIII) l111M9833i11LL;
            return environment.lL().ILil(interfaceC3346lIII.IL1Iii(interfaceC3346lIII instanceof freemarker.template.LL1IL ? this.f14955iI1iI.li(environment) : this.f14955iI1iI.m9768IillIi(environment)));
        }
        if (l111M9833i11LL instanceof LLIl11l) {
            return environment.IlLLII1I(environment, (LLIl11l) l111M9833i11LL, this.f14955iI1iI.f29634LLL, this);
        }
        throw new NonMethodException(this.f29731LLL, l111M9833i11LL, true, false, null, environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14905IIi;
        }
        if (i < mo9440iILLl()) {
            return C3310ILlLl.f14908L111;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f29731LLL.mo9438L111());
        sb.append("(");
        String strMo9438L111 = this.f14955iI1iI.mo9438L111();
        sb.append(strMo9438L111.substring(1, strMo9438L111.length() - 1));
        sb.append(")");
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "...(...)";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new C3332lILiL(this.f29731LLL.I1IILIIL(str, ii111iVar, iL1Iii), (iiIiiL) this.f14955iI1iI.I1IILIIL(str, ii111iVar, iL1Iii));
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return this.f14955iI1iI.f29634LLL.size() + 1;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29731LLL;
        }
        if (i < mo9440iILLl()) {
            return this.f14955iI1iI.f29634LLL.get(i - 1);
        }
        throw new IndexOutOfBoundsException();
    }
}
