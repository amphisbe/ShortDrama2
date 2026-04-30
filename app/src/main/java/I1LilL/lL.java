package I1LilL;

/* JADX INFO: renamed from: I1LilL.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lL implements Ilii.I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Object f21142I1I = new Object();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public volatile Object f21143IL1Iii = f21142I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile Ilii.I1I f21144ILil;

    @Override // Ilii.I1I
    public Object get() {
        Object obj;
        Object obj2 = this.f21143IL1Iii;
        Object obj3 = f21142I1I;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f21143IL1Iii;
                if (obj == obj3) {
                    obj = this.f21144ILil.get();
                    this.f21143IL1Iii = obj;
                    this.f21144ILil = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public lL(Ilii.I1I i1i) {
        this.f21144ILil = i1i;
    }
}
