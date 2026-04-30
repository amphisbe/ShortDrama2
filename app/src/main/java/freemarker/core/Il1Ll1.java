package freemarker.core;

import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.SimpleNumber;
import java.io.Serializable;

/* JADX INFO: renamed from: freemarker.core.Il1丨Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class Il1Ll1 implements InterfaceC3345ill, Serializable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f14620ill;

    public abstract boolean ILL();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract boolean mo9480IiL();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract boolean mo9481iILLL1();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract int mo9482lLi1LL();

    public final int I1I() {
        return this.f14620ill;
    }

    @Override // freemarker.template.InterfaceC3345ill
    public final L111 get(int i) throws _TemplateModelException {
        if (i < 0 || i >= size()) {
            throw new _TemplateModelException("Range item index ", Integer.valueOf(i), " is out of bounds.");
        }
        long jMo9482lLi1LL = ((long) this.f14620ill) + (((long) mo9482lLi1LL()) * ((long) i));
        return jMo9482lLi1LL <= 2147483647L ? new SimpleNumber((int) jMo9482lLi1LL) : new SimpleNumber(jMo9482lLi1LL);
    }

    public Il1Ll1(int i) {
        this.f14620ill = i;
    }
}
