package freemarker.core;

import freemarker.template.L111;
import freemarker.template.TemplateException;
import java.util.Date;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class I11li1 extends iIi1 {
    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public abstract L111 mo9436iliiL(Date date, int i, Environment environment);

    public static TemplateException IIi1II(Environment environment, L111 l111, ii111i ii111iVar) {
        return l111 == null ? InvalidReferenceException.getInstance(ii111iVar, environment) : new NonDateException(ii111iVar, l111, "date", environment);
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws TemplateException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (!(l111M9833i11LL instanceof freemarker.template.I11li1)) {
            throw IIi1II(environment, l111M9833i11LL, this.f29568LLL);
        }
        freemarker.template.I11li1 i11li1 = (freemarker.template.I11li1) l111M9833i11LL;
        return mo9436iliiL(ililL1L1.Lil(i11li1, this.f29568LLL), i11li1.I11li1(), environment);
    }
}
