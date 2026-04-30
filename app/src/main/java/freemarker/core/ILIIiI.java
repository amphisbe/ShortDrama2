package freemarker.core;

import freemarker.template.InterfaceC1030;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILIIiI extends L1I1Ll {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int f14603L11;

    @Override // freemarker.core.C1lIii
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public C1lIii mo9476iILLL1() {
        return new ILIIiI(I1I(), this.f14603L11, true);
    }

    @Override // freemarker.template.iIlLiL
    public boolean isEmpty() {
        return this.f14603L11 == 0;
    }

    @Override // freemarker.template.iIlLiL
    public int size() {
        return this.f14603L11;
    }

    public ILIIiI(InterfaceC1030 interfaceC1030, int i, boolean z) {
        super(interfaceC1030, z);
        this.f14603L11 = i;
    }
}
