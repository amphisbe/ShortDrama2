package IllIli1;

import freemarker.template.utility.NullArgumentException;
import java.net.URL;
import li1.IIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I1I extends LlLLL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ClassLoader f21801I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Class f21802ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f621IL;

    public I1I(Class cls, String str) {
        this(cls, false, null, str);
    }

    public I1I(Class cls, boolean z, ClassLoader classLoader, String str) {
        if (!z) {
            NullArgumentException.check("resourceLoaderClass", cls);
        }
        NullArgumentException.check("basePackagePath", str);
        if (classLoader != null) {
            cls = null;
        } else if (cls == null) {
            cls = getClass();
        }
        this.f21802ILil = cls;
        if (cls == null && classLoader == null) {
            throw new NullArgumentException("classLoader");
        }
        this.f21801I1I = classLoader;
        String strIlil = LlLLL.Ilil(str);
        if (classLoader != null && strIlil.startsWith("/")) {
            strIlil = strIlil.substring(1);
        }
        this.f621IL = strIlil;
    }

    @Override // IllIli1.LlLLL
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public URL mo1052lLi1LL(String str) {
        String str2 = this.f621IL + str;
        if (this.f621IL.equals("/") && !m1051IiL(str2)) {
            return null;
        }
        Class cls = this.f21802ILil;
        return cls != null ? cls.getResource(str2) : this.f21801I1I.getResource(str2);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(I11li1.IL1Iii(this));
        sb.append("(");
        if (this.f21802ILil != null) {
            str = "resourceLoaderClass=" + this.f21802ILil.getName();
        } else {
            str = "classLoader=" + IIi.m13058(this.f21801I1I);
        }
        sb.append(str);
        sb.append(", basePackagePath=");
        sb.append(IIi.llI(this.f621IL));
        String str2 = "";
        if (this.f21802ILil != null && !this.f621IL.startsWith("/")) {
            str2 = " /* relatively to resourceLoaderClass pkg */";
        }
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m1051IiL(String str) {
        int i;
        int length = str.length();
        if (length > 0 && str.charAt(0) == '/') {
            i = 1;
        } else {
            i = 0;
        }
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '/') {
                return true;
            }
            if (cCharAt == ':') {
                return false;
            }
            i++;
        }
        return true;
    }
}
