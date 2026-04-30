package freemarker.core;

import freemarker.template.L111;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ilIlIiI extends IiIllLI {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public i1IlIiLI f29609iIilII1;

    public abstract L111 IIi1II(Environment environment);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        if (this.f29609iIilII1 != null) {
            return IIi1II(environment);
        }
        throw new NullPointerException("outputFormat was null");
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void m9604iliiL(i1IlIiLI i1iliili) {
        NullArgumentException.check(i1iliili);
        this.f29609iIilII1 = i1iliili;
    }
}
