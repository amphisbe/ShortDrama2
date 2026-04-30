package freemarker.template;

import freemarker.core.C3305ll;
import freemarker.core.Environment;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class TemplateModelException extends TemplateException {
    private final boolean replaceWithCause;

    public TemplateModelException() {
        this((String) null, (Exception) null);
    }

    public TemplateModelException(String str) {
        this(str, (Exception) null);
    }

    public boolean getReplaceWithCause() {
        return this.replaceWithCause;
    }

    public TemplateModelException(Exception exc) {
        this((String) null, exc);
    }

    public TemplateModelException(Throwable th) {
        this((String) null, th);
    }

    public TemplateModelException(String str, Exception exc) {
        this(str, (Throwable) exc);
    }

    public TemplateModelException(String str, Throwable th) {
        this(str, false, th);
    }

    public TemplateModelException(String str, boolean z, Throwable th) {
        super(str, th, (Environment) null);
        this.replaceWithCause = z;
    }

    public TemplateModelException(Throwable th, Environment environment, String str, boolean z) {
        super(str, th, environment);
        this.replaceWithCause = false;
    }

    public TemplateModelException(Throwable th, Environment environment, C3305ll c3305ll, boolean z) {
        super(th, environment, null, c3305ll);
        this.replaceWithCause = false;
    }
}
