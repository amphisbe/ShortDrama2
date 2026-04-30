package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class LlLI1 extends Il1Ll1 {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final boolean f14680IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int f14681L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean f14682LlIl;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f14683;

    @Override // freemarker.core.Il1Ll1
    public boolean ILL() {
        return false;
    }

    @Override // freemarker.core.Il1Ll1
    /* JADX INFO: renamed from: I丨iL */
    public boolean mo9480IiL() {
        return this.f14682LlIl;
    }

    @Override // freemarker.core.Il1Ll1
    /* JADX INFO: renamed from: iI丨LLL1 */
    public boolean mo9481iILLL1() {
        return this.f14680IIiI;
    }

    @Override // freemarker.core.Il1Ll1
    /* JADX INFO: renamed from: l丨Li1LL */
    public int mo9482lLi1LL() {
        return this.f14683;
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() {
        return this.f14681L11;
    }

    public LlLI1(int i, int i2, boolean z, boolean z2) {
        int i3;
        super(i);
        if (i <= i2) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        this.f14683 = i3;
        this.f14681L11 = Math.abs(i2 - i) + (z ? 1 : 0);
        this.f14682LlIl = z2;
        this.f14680IIiI = z;
    }
}
