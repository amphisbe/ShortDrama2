package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.L111;

/* JADX INFO: renamed from: freemarker.core.丨I丨I, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class C3312II extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29708LLL;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return this.f29708LLL.m9833i11LL(environment);
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return this.f29708LLL.ILI1Ll();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f29698Ilil;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return "(" + this.f29708LLL.mo9438L111() + ")";
    }

    public ii111i LIlLi() {
        return this.f29708LLL;
    }

    @Override // freemarker.core.ii111i
    public boolean Liil1L1l(Environment environment) {
        return this.f29708LLL.Liil1L1l(environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "(...)";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new C3312II(this.f29708LLL.I1IILIIL(str, ii111iVar, iL1Iii));
    }

    @Override // freemarker.core.ii111i
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public void mo9434lIIiIlL() {
        this.f29708LLL.mo9434lIIiIlL();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29708LLL;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3312II(ii111i ii111iVar) {
        this.f29708LLL = ii111iVar;
    }
}
