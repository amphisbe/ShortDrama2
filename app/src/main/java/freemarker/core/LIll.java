package freemarker.core;

import freemarker.template.L111;

/* JADX INFO: renamed from: freemarker.core.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LIll extends iIi1 {
    public LIll() {
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public L111 m9514iliiL(Environment environment) {
        ii111i ii111iVar = this.f29568LLL;
        if (!(ii111iVar instanceof C3312II)) {
            return ii111iVar.m9833i11LL(environment);
        }
        boolean zM9367L11Li = environment.m9367L11Li(true);
        try {
            L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
            environment.m9367L11Li(zM9367L11Li);
            return l111M9833i11LL;
        } catch (InvalidReferenceException unused) {
            environment.m9367L11Li(zM9367L11Li);
            return null;
        } catch (Throwable th) {
            environment.m9367L11Li(zM9367L11Li);
            throw th;
        }
    }
}
