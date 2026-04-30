package freemarker.template;

import freemarker.core.Environment;

/* JADX INFO: renamed from: freemarker.template.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Ll1 implements ILil {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final iL.I1I f15085IL = iL.I1I.m10239il("freemarker.runtime");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f29797I1I;

    @Override // freemarker.template.ILil
    public void IL1Iii(TemplateException templateException, Environment environment) {
        if (this.f29797I1I) {
            f15085IL.mo102491("Error executing FreeMarker template part in the #attempt block", templateException);
        } else {
            f15085IL.mo10243iILLL1("Error executing FreeMarker template part in the #attempt block", templateException);
        }
    }

    public Ll1(boolean z) {
        this.f29797I1I = z;
    }
}
