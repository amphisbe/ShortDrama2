package p016IiL;

/* JADX INFO: renamed from: IiL丨丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class iILLL1 implements L11I {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final boolean f313ill;

    public iILLL1() {
        this(true);
    }

    public abstract Object I1I(Object obj);

    public iILLL1(boolean z) {
        this.f313ill = z;
    }

    public Object ILil(Object obj) {
        if (!this.f313ill) {
            return m426IL(obj);
        }
        if (obj == null) {
            return null;
        }
        return LlLI1.m416llL1ii(I1I(obj));
    }

    public final Object IL1Iii(Object obj) {
        return ILil(obj);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object m426IL(Object obj) {
        return I1I(Ll1.IL1Iii(obj));
    }

    @Override // p016IiL.L11I
    public final Object apply(Object obj) {
        return IL1Iii(obj);
    }
}
