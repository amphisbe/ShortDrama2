package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.IIi;
import freemarker.template.L111;
import freemarker.template.SimpleNumber;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class l11IL extends ii111i implements IIi {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final Number f29646LLL;

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return true;
    }

    @Override // freemarker.core.ii111i
    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public String mo9769iIl1il(Environment environment) {
        return environment.I1i1LL1(this, this, false);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 0;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return new SimpleNumber(this.f29646LLL);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29646LLL.toString();
    }

    @Override // freemarker.template.IIi
    public Number getAsNumber() {
        return this.f29646LLL;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new l11IL(this.f29646LLL);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    public l11IL(Number number) {
        this.f29646LLL = number;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return mo9438L111();
    }
}
