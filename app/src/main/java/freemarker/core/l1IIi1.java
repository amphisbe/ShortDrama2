package freemarker.core;

import freemarker.template.L111;
import freemarker.template.TemplateException;

/* JADX INFO: renamed from: freemarker.core.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class l1IIi1 extends iIi1 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final int f29647iIilII1;

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws TemplateException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (!(l111M9833i11LL instanceof freemarker.template.I11li1)) {
            throw I11li1.IIi1II(environment, l111M9833i11LL, this.f29568LLL);
        }
        freemarker.template.I11li1 i11li1 = (freemarker.template.I11li1) l111M9833i11LL;
        return i11li1.I11li1() != 0 ? i11li1 : new freemarker.template.LlLI1(ililL1L1.Lil(i11li1, this.f29568LLL), this.f29647iIilII1);
    }

    public l1IIi1(int i) {
        this.f29647iIilII1 = i;
    }
}
