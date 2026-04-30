package freemarker.core;

import freemarker.core.C3314L1;
import freemarker.template.L111;
import freemarker.template.SimpleScalar;

/* JADX INFO: renamed from: freemarker.core.I丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I extends llliI {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final SimpleScalar f29522i1 = new SimpleScalar("Odd");

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final SimpleScalar f14628ili11 = new SimpleScalar("Even");

    @Override // freemarker.core.llliI
    public L111 IIi1II(C3314L1.IL1Iii iL1Iii, Environment environment) {
        if (iL1Iii.m9811iILLL1() % 2 == 0) {
            return f29522i1;
        }
        return f14628ili11;
    }
}
