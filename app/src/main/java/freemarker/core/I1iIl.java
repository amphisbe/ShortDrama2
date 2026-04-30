package freemarker.core;

import freemarker.core.Environment;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.L1l;
import freemarker.template.LIll;
import freemarker.template.SimpleSequence;
import kotlin.text.Typography;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class I1iIl extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ii111i f14596ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ii111i f14597li11;

    @Override // freemarker.core.LLil1iI
    public boolean li() {
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v6, types: [freemarker.template.L11丨丨丨1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v4, types: [freemarker.template.SimpleSequence] */
    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws Throwable {
        ?? LI1I1;
        L111 l111M9833i11LL = this.f14596ILLIi.m9833i11LL(environment);
        if (!(l111M9833i11LL instanceof L1l)) {
            throw new NonNodeException(this.f14596ILLIi, l111M9833i11LL, environment);
        }
        ii111i ii111iVar = this.f14597li11;
        L111 l111M9833i11LL2 = ii111iVar == null ? null : ii111iVar.m9833i11LL(environment);
        ii111i ii111iVar2 = this.f14597li11;
        if (ii111iVar2 instanceof LLLlI11) {
            LI1I1 = environment.m9373L(((LIll) l111M9833i11LL2).getAsString(), null);
        } else {
            LI1I1 = l111M9833i11LL2;
            if (ii111iVar2 instanceof iiIiiL) {
                LI1I1 = ((iiIiiL) ii111iVar2).lI1I1(environment);
            }
        }
        if (LI1I1 != 0) {
            if (LI1I1 instanceof Environment.Namespace) {
                ?? simpleSequence = new SimpleSequence(1);
                simpleSequence.add(LI1I1);
                LI1I1 = simpleSequence;
            } else if (!(LI1I1 instanceof InterfaceC3345ill)) {
                if (this.f14597li11 != null) {
                    throw new NonSequenceException(this.f14597li11, LI1I1, environment);
                }
                throw new _MiscTemplateException(environment, "Expecting a sequence of namespaces after \"using\"");
            }
        }
        environment.iiilI((L1l) l111M9833i11LL, (InterfaceC3345ill) LI1I1);
        return null;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14921iILLl;
        }
        if (i == 1) {
            return C3310ILlLl.f14910Ll1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#visit";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        sb.append(' ');
        sb.append(this.f14596ILLIi.mo9438L111());
        if (this.f14597li11 != null) {
            sb.append(" using ");
            sb.append(this.f14597li11.mo9438L111());
        }
        if (z) {
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14596ILLIi;
        }
        if (i == 1) {
            return this.f14597li11;
        }
        throw new IndexOutOfBoundsException();
    }

    public I1iIl(ii111i ii111iVar, ii111i ii111iVar2) {
        this.f14596ILLIi = ii111iVar;
        this.f14597li11 = ii111iVar2;
    }
}
