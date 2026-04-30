package freemarker.core;

import freemarker.template.InterfaceC1030;

/* JADX INFO: renamed from: freemarker.core.丨丨1lIii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class C1lIii extends lLILiL {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean f14994;

    /* JADX INFO: renamed from: iI丨LLL1 */
    public abstract C1lIii mo9476iILLL1();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m9895lLi1LL() {
        return this.f14994;
    }

    public C1lIii(InterfaceC1030 interfaceC1030, boolean z) {
        super(interfaceC1030);
        this.f14994 = z;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final C1lIii m9894IiL() {
        if (m9895lLi1LL()) {
            return this;
        }
        return mo9476iILLL1();
    }
}
