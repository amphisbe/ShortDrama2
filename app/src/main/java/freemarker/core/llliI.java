package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.core.C3314L1;
import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class llliI extends IiIllLI {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String f29682iIilII1;

    public abstract L111 IIi1II(C3314L1.IL1Iii iL1Iii, Environment environment);

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws _MiscTemplateException {
        C3314L1.IL1Iii iL1IiiL1L = environment.l1L(this.f29682iIilII1);
        if (iL1IiiL1L != null) {
            return IIi1II(iL1IiiL1L, environment);
        }
        throw new _MiscTemplateException(this, environment, "There's no iteration in context that uses loop variable ", new IllIli1(this.f29682iIilII1), mo.ono);
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void m9791iliiL(String str) {
        this.f29682iIilII1 = str;
    }
}
