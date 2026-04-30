package I1LilL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class LL1IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Class f21118IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Class f21119ILil;

    public @interface IL1Iii {
    }

    public static LL1IL IL1Iii(Class cls, Class cls2) {
        return new LL1IL(cls, cls2);
    }

    public static LL1IL ILil(Class cls) {
        return new LL1IL(IL1Iii.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LL1IL.class != obj.getClass()) {
            return false;
        }
        LL1IL ll1il = (LL1IL) obj;
        if (this.f21119ILil.equals(ll1il.f21119ILil)) {
            return this.f21118IL1Iii.equals(ll1il.f21118IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return (this.f21119ILil.hashCode() * 31) + this.f21118IL1Iii.hashCode();
    }

    public String toString() {
        if (this.f21118IL1Iii == IL1Iii.class) {
            return this.f21119ILil.getName();
        }
        return "@" + this.f21118IL1Iii.getName() + " " + this.f21119ILil.getName();
    }

    public LL1IL(Class cls, Class cls2) {
        this.f21118IL1Iii = cls;
        this.f21119ILil = cls2;
    }
}
