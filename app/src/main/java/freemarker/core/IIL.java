package freemarker.core;

import freemarker.template.Template;
import freemarker.template.TemplateException;
import li1.AbstractC3662LLlI1;
import li1.C1;

/* JADX INFO: renamed from: freemarker.core.II丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface IIL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final IIL f29507IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IIL f29508ILil = new ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IIL f29506I1I = new I1I();

    /* JADX INFO: renamed from: freemarker.core.II丨L$ILil */
    public static class ILil implements IIL {
        @Override // freemarker.core.IIL
        public Class IL1Iii(String str, Environment environment, Template template) throws TemplateException {
            if (str.equals(AbstractC3662LLlI1.class.getName()) || str.equals(C1.class.getName()) || str.equals("freemarker.template.utility.JythonRuntime")) {
                throw AbstractC3317LI.Lil(str, environment);
            }
            try {
                return li1.lL.m13070IL(str);
            } catch (ClassNotFoundException e) {
                throw new _MiscTemplateException(e, environment);
            }
        }
    }

    Class IL1Iii(String str, Environment environment, Template template) throws TemplateException;

    /* JADX INFO: renamed from: freemarker.core.II丨L$I1I */
    public static class I1I implements IIL {
        @Override // freemarker.core.IIL
        public Class IL1Iii(String str, Environment environment, Template template) throws TemplateException {
            throw AbstractC3317LI.Lil(str, environment);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.II丨L$IL1Iii */
    public static class IL1Iii implements IIL {
        @Override // freemarker.core.IIL
        public Class IL1Iii(String str, Environment environment, Template template) throws _MiscTemplateException {
            try {
                return li1.lL.m13070IL(str);
            } catch (ClassNotFoundException e) {
                throw new _MiscTemplateException(e, environment);
            }
        }
    }
}
