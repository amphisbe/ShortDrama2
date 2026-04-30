package freemarker.core;

import freemarker.template.L111;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: renamed from: freemarker.core.li丨丨lIL丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC3299lilIL extends IiIllLI {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f29672i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public AbstractC3304lIliI f29673iIilII1;

    public abstract L111 IIi1II(Environment environment);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        if (this.f29673iIilII1 != null) {
            return IIi1II(environment);
        }
        throw new NullPointerException("outputFormat was null");
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void m9783iliiL(AbstractC3304lIliI abstractC3304lIliI, int i) {
        NullArgumentException.check(abstractC3304lIliI);
        this.f29673iIilII1 = abstractC3304lIliI;
        this.f29672i1 = i;
    }
}
