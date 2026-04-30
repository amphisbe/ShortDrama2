package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.L111;
import freemarker.template.TemplateException;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.i丨丨L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C3287iL extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final IL1Iii f29642LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14812iI1iI;

    /* JADX INFO: renamed from: freemarker.core.i丨丨L$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final List f29643I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ll1111i f29644IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ll1111i f29645ILil;

        public List I1I() {
            return this.f29643I1I;
        }

        public String IL1Iii() {
            if (this.f29643I1I.size() == 1) {
                return ((Ii1I1LlI) this.f29643I1I.get(0)).mo9438L111();
            }
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            for (int i = 0; i < this.f29643I1I.size(); i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(((Ii1I1LlI) this.f29643I1I.get(i)).mo9438L111());
            }
            sb.append(')');
            return sb.toString();
        }

        public ll1111i ILil() {
            return this.f29644IL1Iii;
        }

        public IL1Iii(ll1111i ll1111iVar, List list, ll1111i ll1111iVar2) {
            this.f29644IL1Iii = ll1111iVar;
            this.f29645ILil = ll1111iVar2;
            this.f29643I1I = list;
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
    public L111 I1(Environment environment) throws TemplateException {
        throw new TemplateException("Can't get lambda expression as a value: Lambdas currently can only be used on a few special places.", environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29642LLL.IL1Iii() + " -> " + this.f14812iI1iI.mo9438L111();
    }

    public IL1Iii LIlLi() {
        return this.f29642LLL;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "->";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new C3287iL(this.f29642LLL, this.f14812iI1iI.I1IILIIL(str, ii111iVar, iL1Iii));
    }

    public L111 lI1I1(L111 l111, Environment environment) {
        ii111i ii111iVar = this.f14812iI1iI;
        String strLIlLi = ((Ii1I1LlI) this.f29642LLL.I1I().get(0)).LIlLi();
        if (l111 == null) {
            l111 = I1IlL.f14900ill;
        }
        return environment.l11(ii111iVar, strLIlLi, l111);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29642LLL;
        }
        if (i == 1) {
            return this.f14812iI1iI;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3287iL(IL1Iii iL1Iii, ii111i ii111iVar) {
        this.f29642LLL = iL1Iii;
        this.f14812iI1iI = ii111iVar;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.IL1Iii(i);
    }
}
