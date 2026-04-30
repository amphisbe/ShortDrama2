package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IIllLll1 extends LLil1iI {
    public abstract String IIi1II(boolean z, boolean z2);

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public abstract Object mo9471iliiL(Environment environment);

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public final String mo9467lIIiIlL(boolean z) {
        return IIi1II(z, false);
    }

    @Override // freemarker.core.LLil1iI
    public boolean li() {
        return true;
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final String m9472i() {
        return IIi1II(true, true);
    }
}
