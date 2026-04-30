package p2841;

/* JADX INFO: renamed from: 丨丨丨1.Lil丨I丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class LilI extends IlLLl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Class f34228I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f20611IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Class m17419lLi1LL() {
        return this.f34228I1I;
    }

    public LilI(Class cls, String str, Class cls2, boolean z) {
        super(cls, str);
        if (cls2 != null && !AbstractC3824IiL.class.isAssignableFrom(cls2)) {
            this.f34228I1I = cls2;
            this.f20611IL = z;
            return;
        }
        throw new IllegalArgumentException();
    }
}
