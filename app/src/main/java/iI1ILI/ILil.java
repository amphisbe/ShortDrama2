package iI1ILI;

import freemarker.core.Environment;
import freemarker.template.Template;
import li1.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ILil f29922IL1Iii = IL1Iii();

    /* JADX INFO: renamed from: iI1ILI.ILil$ILil, reason: collision with other inner class name */
    public static class C1036ILil extends ILil {
        public C1036ILil() {
        }

        @Override // iI1ILI.ILil
        public void I1I(Template template) {
        }

        @Override // iI1ILI.ILil
        public boolean Ilil(Environment environment, String str, int i) {
            throw new UnsupportedOperationException();
        }
    }

    public abstract void I1I(Template template);

    public abstract boolean Ilil(Environment environment, String str, int i);

    public static ILil IL1Iii() {
        return L1l.I1I("freemarker.debug.password", null) == null ? new C1036ILil() : new iILLL1();
    }

    public static void ILil(Template template) {
        f29922IL1Iii.I1I(template);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m10063IL(Environment environment, String str, int i) {
        return f29922IL1Iii.Ilil(environment, str, i);
    }
}
