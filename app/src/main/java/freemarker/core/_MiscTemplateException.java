package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class _MiscTemplateException extends TemplateException {
    public _MiscTemplateException(String str) {
        super(str, (Environment) null);
    }

    public _MiscTemplateException(Environment environment, String str) {
        super(str, environment);
    }

    public _MiscTemplateException(Throwable th, String str) {
        this(th, (Environment) null, str);
    }

    public _MiscTemplateException(Throwable th, Environment environment) {
        this(th, environment, (String) null);
    }

    public _MiscTemplateException(Throwable th) {
        this(th, (Environment) null, (String) null);
    }

    public _MiscTemplateException(Throwable th, Environment environment, String str) {
        super(str, th, environment);
    }

    public _MiscTemplateException(C3305ll c3305ll) {
        this((Environment) null, c3305ll);
    }

    public _MiscTemplateException(Environment environment, C3305ll c3305ll) {
        this((Throwable) null, environment, c3305ll);
    }

    public _MiscTemplateException(Throwable th, Environment environment, C3305ll c3305ll) {
        super(th, environment, null, c3305ll);
    }

    public _MiscTemplateException(Object... objArr) {
        this((Environment) null, objArr);
    }

    public _MiscTemplateException(Environment environment, Object... objArr) {
        this((Throwable) null, environment, objArr);
    }

    public _MiscTemplateException(Throwable th, Object... objArr) {
        this(th, (Environment) null, objArr);
    }

    public _MiscTemplateException(Throwable th, Environment environment, Object... objArr) {
        super(th, environment, null, new C3305ll(objArr));
    }

    public _MiscTemplateException(ii111i ii111iVar, Object... objArr) {
        this(ii111iVar, (Environment) null, objArr);
    }

    public _MiscTemplateException(ii111i ii111iVar, Environment environment, Object... objArr) {
        this(ii111iVar, (Throwable) null, environment, objArr);
    }

    public _MiscTemplateException(ii111i ii111iVar, Throwable th, Environment environment, Object... objArr) {
        super(th, environment, ii111iVar, new C3305ll(objArr).ILil(ii111iVar));
    }

    public _MiscTemplateException(ii111i ii111iVar, String str) {
        this(ii111iVar, (Environment) null, str);
    }

    public _MiscTemplateException(ii111i ii111iVar, Environment environment, String str) {
        this(ii111iVar, (Throwable) null, environment, str);
    }

    public _MiscTemplateException(ii111i ii111iVar, Throwable th, Environment environment, String str) {
        super(th, environment, ii111iVar, new C3305ll(str).ILil(ii111iVar));
    }
}
