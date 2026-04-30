package p019IlILil;

/* JADX INFO: renamed from: IlIL丨il.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class lIlii implements lL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Object f21765I1I = new Object();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public volatile lL f21766IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile Object f21767ILil = f21765I1I;

    public final synchronized Object ILil() {
        try {
            Object obj = this.f21767ILil;
            Object obj2 = f21765I1I;
            if (obj != obj2) {
                return obj;
            }
            Object objA = this.f21766IL1Iii.a();
            Object obj3 = this.f21767ILil;
            if (obj3 != obj2 && obj3 != objA) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
            }
            this.f21767ILil = objA;
            this.f21766IL1Iii = null;
            return objA;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static lL IL1Iii(lL lLVar) {
        return lLVar instanceof lIlii ? lLVar : new lIlii(lLVar);
    }

    @Override // p019IlILil.llliI
    public final Object a() {
        Object obj = this.f21767ILil;
        return obj == f21765I1I ? ILil() : obj;
    }

    public lIlii(lL lLVar) {
        this.f21766IL1Iii = lLVar;
    }
}
