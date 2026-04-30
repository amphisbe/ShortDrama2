package iiiL;

import org.greenrobot.eclipse.jdt.internal.core.C1;
import org.greenrobot.eclipse.jdt.internal.core.ClasspathEntry;

/* JADX INFO: renamed from: iiiL.iI丨1LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iI1LI extends LI11 {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f15634I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f15635iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public iI1L1Ll f15636lliiI1 = null;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f30263LLL = 1;

    public boolean ILI1Ll(C1 c1) {
        if (!this.f15634I1L11L) {
            this.f15635iI1iI = ((ClasspathEntry) c1.m15208IiILI()).m14984LLlI1();
            this.f15634I1L11L = true;
        }
        return this.f15635iI1iI;
    }

    public void LII(iI1L1Ll ii1l1ll) {
        this.f15636lliiI1 = ii1l1ll;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public iI1L1Ll m10466iI1LI() {
        return this.f15636lliiI1;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void m104671iIl(int i) {
        this.f30263LLL = i;
    }

    public iI1LI() {
        this.f15568IIiI = null;
        this.f15634I1L11L = false;
    }
}
