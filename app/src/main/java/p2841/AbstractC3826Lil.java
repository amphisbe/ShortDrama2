package p2841;

/* JADX INFO: renamed from: 丨丨丨1.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC3826Lil extends I implements lIIiIlL {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11IIi f20610il;

    @Override // p2841.lIIiIlL
    public boolean IL1Iii() {
        return true;
    }

    /* JADX INFO: renamed from: I丨 */
    public abstract iILLl mo17234I();

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final iILLl m17416iiIIi11(Class cls) {
        return new iILLl(cls, "typeName", I11IIi.class, true, false);
    }

    public void I1(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        iILLl iilllMo17234I = mo17234I();
        I11IIi i11IIi2 = this.f20610il;
        m17310L1l(i11IIi2, i11IIi, iilllMo17234I);
        this.f20610il = i11IIi;
        m17323(i11IIi2, i11IIi, iilllMo17234I);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I11IIi m17417LlLiLL() {
        if (this.f20610il == null) {
            synchronized (this) {
                try {
                    if (this.f20610il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20610il = il11ll;
                        m17324LLlI1(il11ll, mo17234I());
                    }
                } finally {
                }
            }
        }
        return this.f20610il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public l1Lll m17418iILilI() {
        return this.f34162IL1Iii.m17258lLi1LL().mo17466L11I(this);
    }

    public AbstractC3826Lil(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20610il = null;
    }
}
