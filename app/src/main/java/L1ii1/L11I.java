package L1ii1;

import p176lIli1lL.IL1Iii;

/* JADX INFO: renamed from: L1ii1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class L11I implements IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Object f22166I1I = new Object();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public volatile IL1Iii f22167IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile Object f22168ILil = f22166I1I;

    public static Object ILil(Object obj, Object obj2) {
        if (obj == f22166I1I || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // p176lIli1lL.IL1Iii
    public Object get() {
        Object obj;
        Object obj2 = this.f22168ILil;
        Object obj3 = f22166I1I;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f22168ILil;
                if (obj == obj3) {
                    obj = this.f22167IL1Iii.get();
                    this.f22168ILil = ILil(this.f22168ILil, obj);
                    this.f22167IL1Iii = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public L11I(IL1Iii iL1Iii) {
        this.f22167IL1Iii = iL1Iii;
    }

    public static IL1Iii IL1Iii(IL1Iii iL1Iii) {
        Ll1.ILil(iL1Iii);
        if (iL1Iii instanceof L11I) {
            return iL1Iii;
        }
        return new L11I(iL1Iii);
    }
}
