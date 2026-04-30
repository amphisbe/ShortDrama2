package p2841;

/* JADX INFO: renamed from: 丨丨丨1.IlL丨Ll, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IlLLl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f34148IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Class f34149ILil;

    public final boolean I1I() {
        return this instanceof L1l;
    }

    public final String IL1Iii() {
        return this.f34148IL1Iii;
    }

    public final Class ILil() {
        return this.f34149ILil;
    }

    public final boolean Ilil() {
        return this instanceof LilI;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m17281IL() {
        return this instanceof iILLl;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (I1I()) {
            stringBuffer.append("ChildList");
        }
        if (m17281IL()) {
            stringBuffer.append("Child");
        }
        if (Ilil()) {
            stringBuffer.append("Simple");
        }
        stringBuffer.append("Property[");
        Class cls = this.f34149ILil;
        if (cls != null) {
            stringBuffer.append(cls.getName());
        }
        stringBuffer.append(",");
        String str = this.f34148IL1Iii;
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public IlLLl(Class cls, String str) {
        if (cls != null && str != null) {
            this.f34148IL1Iii = str;
            this.f34149ILil = cls;
            return;
        }
        throw new IllegalArgumentException();
    }
}
