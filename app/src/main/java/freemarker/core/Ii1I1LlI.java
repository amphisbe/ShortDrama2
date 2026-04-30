package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class Ii1I1LlI extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final String f29513LLL;

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return false;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 0;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws _MiscTemplateException {
        try {
            return environment.m9386li(this.f29513LLL);
        } catch (NullPointerException e) {
            if (environment == null) {
                throw new _MiscTemplateException("Variables are not available (certainly you are in a parse-time executed directive). The name of the variable you tried to read: ", this.f29513LLL);
            }
            throw e;
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return IILLi.Ilil(this.f29513LLL);
    }

    public String LIlLi() {
        return this.f29513LLL;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        if (!this.f29513LLL.equals(str)) {
            return new Ii1I1LlI(this.f29513LLL);
        }
        if (!iL1Iii.f29726IL1Iii) {
            iL1Iii.f29726IL1Iii = true;
            return ii111iVar;
        }
        ii111i ii111iVarI1IILIIL = ii111iVar.I1IILIIL(null, null, iL1Iii);
        ii111iVarI1IILIIL.llliI(ii111iVar);
        return ii111iVarI1IILIIL;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    public Ii1I1LlI(String str) {
        this.f29513LLL = str;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return mo9438L111();
    }
}
