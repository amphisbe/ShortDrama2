package LiiLI;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f22994IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f22995ILil;

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f22996IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Map f22997ILil = null;

        public I1I IL1Iii() {
            return new I1I(this.f22996IL1Iii, this.f22997ILil == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f22997ILil)));
        }

        public ILil ILil(Annotation annotation) {
            if (this.f22997ILil == null) {
                this.f22997ILil = new HashMap();
            }
            this.f22997ILil.put(annotation.annotationType(), annotation);
            return this;
        }

        public ILil(String str) {
            this.f22996IL1Iii = str;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I1I)) {
            return false;
        }
        I1I i1i = (I1I) obj;
        return this.f22994IL1Iii.equals(i1i.f22994IL1Iii) && this.f22995ILil.equals(i1i.f22995ILil);
    }

    public I1I(String str, Map map) {
        this.f22994IL1Iii = str;
        this.f22995ILil = map;
    }

    public static ILil IL1Iii(String str) {
        return new ILil(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static I1I m2354IL(String str) {
        return new I1I(str, Collections.EMPTY_MAP);
    }

    public Annotation I1I(Class cls) {
        return (Annotation) this.f22995ILil.get(cls);
    }

    public String ILil() {
        return this.f22994IL1Iii;
    }

    public int hashCode() {
        return (this.f22994IL1Iii.hashCode() * 31) + this.f22995ILil.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f22994IL1Iii + ", properties=" + this.f22995ILil.values() + "}";
    }
}
