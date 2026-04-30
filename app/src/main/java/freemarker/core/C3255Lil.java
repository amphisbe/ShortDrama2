package freemarker.core;

import com.tapjoy.TJAdUnitConstants;
import freemarker.core.ii111i;
import freemarker.template.L111;
import freemarker.template.lIlii;

/* JADX INFO: renamed from: freemarker.core.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class C3255Lil extends ii111i {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final boolean f29558LLL;

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 0;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return this.f29558LLL ? lIlii.f15111iILLL1 : lIlii.f15112lLi1LL;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29558LLL ? "true" : TJAdUnitConstants.String.FALSE;
    }

    @Override // freemarker.core.ii111i
    public boolean Liil1L1l(Environment environment) {
        return this.f29558LLL;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new C3255Lil(this.f29558LLL);
    }

    @Override // freemarker.core.ilI1ILI
    public String toString() {
        return this.f29558LLL ? "true" : TJAdUnitConstants.String.FALSE;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        throw new IndexOutOfBoundsException();
    }

    public C3255Lil(boolean z) {
        this.f29558LLL = z;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return mo9438L111();
    }
}
