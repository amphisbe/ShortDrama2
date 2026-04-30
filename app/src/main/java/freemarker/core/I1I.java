package freemarker.core;

import freemarker.core.ii111i;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class I1I extends AbstractC3239ILl {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29490LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14580iI1iI;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        if (this.f14952lliiI1 == null) {
            return this.f29490LLL.ILI1Ll() && this.f14580iI1iI.ILI1Ll();
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public String mo9438L111() {
        return this.f29490LLL.mo9438L111() + " && " + this.f14580iI1iI.mo9438L111();
    }

    @Override // freemarker.core.ii111i
    public boolean Liil1L1l(Environment environment) {
        return this.f29490LLL.Liil1L1l(environment) && this.f14580iI1iI.Liil1L1l(environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public String mo9439L1l() {
        return "&&";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new I1I(this.f29490LLL.I1IILIIL(str, ii111iVar, iL1Iii), this.f14580iI1iI.I1IILIIL(str, ii111iVar, iL1Iii));
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29490LLL;
        }
        if (i == 1) {
            return this.f14580iI1iI;
        }
        throw new IndexOutOfBoundsException();
    }

    public I1I(ii111i ii111iVar, ii111i ii111iVar2) {
        this.f29490LLL = ii111iVar;
        this.f14580iI1iI = ii111iVar2;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.IL1Iii(i);
    }
}
