package freemarker.core;

import freemarker.core.C3314L1;
import freemarker.template.L111;
import freemarker.template.SimpleScalar;

/* JADX INFO: renamed from: freemarker.core.LlLiL丨L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LlLiLL extends llliI {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final SimpleScalar f29562i1 = new SimpleScalar("odd");

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final SimpleScalar f14684ili11 = new SimpleScalar("even");

    @Override // freemarker.core.llliI
    public L111 IIi1II(C3314L1.IL1Iii iL1Iii, Environment environment) {
        if (iL1Iii.m9811iILLL1() % 2 == 0) {
            return f29562i1;
        }
        return f14684ili11;
    }
}
