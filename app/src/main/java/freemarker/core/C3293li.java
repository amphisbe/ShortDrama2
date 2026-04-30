package freemarker.core;

import freemarker.template.L111;

/* JADX INFO: renamed from: freemarker.core.li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3293li extends iIi1 {
    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws UnexpectedTypeException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof LLIl11l) {
            return environment.m9393L1l((LLIl11l) l111M9833i11LL);
        }
        throw new UnexpectedTypeException(this.f29568LLL, l111M9833i11LL, "macro or function", new Class[]{LLIl11l.class}, environment);
    }
}
