package freemarker.core;

import freemarker.template.L111;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class _TemplateModelException extends TemplateModelException {
    public _TemplateModelException(String str) {
        super(str);
    }

    public static Object[] modelHasStoredNullDescription(Class cls, L111 l111) {
        return new Object[]{"The FreeMarker value exists, but has nothing inside it; the TemplateModel object (class: ", l111.getClass().getName(), ") has returned a null", cls != null ? new Object[]{" instead of a ", li1.lL.m13074iILLL1(cls)} : "", ". This is possibly a bug in the non-FreeMarker code that builds the data-model."};
    }

    public _TemplateModelException(Throwable th, String str) {
        this(th, (Environment) null, str);
    }

    public _TemplateModelException(Environment environment, String str) {
        this((Throwable) null, environment, str);
    }

    public _TemplateModelException(Throwable th, Environment environment) {
        this(th, environment, (String) null);
    }

    public _TemplateModelException(Throwable th) {
        this(th, (Environment) null, (String) null);
    }

    public _TemplateModelException(Throwable th, Environment environment, String str) {
        super(th, environment, str, true);
    }

    public _TemplateModelException(C3305ll c3305ll) {
        this((Environment) null, c3305ll);
    }

    public _TemplateModelException(Environment environment, C3305ll c3305ll) {
        this((Throwable) null, environment, c3305ll);
    }

    public _TemplateModelException(Throwable th, Environment environment, C3305ll c3305ll) {
        super(th, environment, c3305ll, true);
    }

    public _TemplateModelException(Object... objArr) {
        this((Environment) null, objArr);
    }

    public _TemplateModelException(Environment environment, Object... objArr) {
        this((Throwable) null, environment, objArr);
    }

    public _TemplateModelException(Throwable th, Object... objArr) {
        this(th, (Environment) null, objArr);
    }

    public _TemplateModelException(Throwable th, Environment environment, Object... objArr) {
        super(th, environment, new C3305ll(objArr), true);
    }

    public _TemplateModelException(ii111i ii111iVar, Object... objArr) {
        this(ii111iVar, (Environment) null, objArr);
    }

    public _TemplateModelException(ii111i ii111iVar, Environment environment, Object... objArr) {
        this(ii111iVar, (Throwable) null, environment, objArr);
    }

    public _TemplateModelException(ii111i ii111iVar, Throwable th, Environment environment, Object... objArr) {
        super(th, environment, new C3305ll(objArr).ILil(ii111iVar), true);
    }

    public _TemplateModelException(ii111i ii111iVar, String str) {
        this(ii111iVar, (Environment) null, str);
    }

    public _TemplateModelException(ii111i ii111iVar, Environment environment, String str) {
        this(ii111iVar, (Throwable) null, environment, str);
    }

    public _TemplateModelException(ii111i ii111iVar, Throwable th, Environment environment, String str) {
        super(th, environment, new C3305ll(str).ILil(ii111iVar), true);
    }
}
