package p2841;

import Il1iLLi.C1189lL;
import Il1iLLi.ILLIi;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import p185lil.IL11L;
import p185lil.LIll;

/* JADX INFO: renamed from: 丨丨丨1.Lll丨I11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LllI11 extends IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f34235I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii f34236IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public IL11L f34237ILil;

    @Override // L1IIlli.IL1Iii
    public boolean L11LlL(LIll lIll, ILLIi iLLIi) {
        int i = lIll.f31993LIIiL;
        int i2 = this.f34235I1I;
        if (i > i2 || i2 > lIll.f31997liliiL1) {
            return true;
        }
        this.f34236IL1Iii = lIll;
        return false;
    }

    @Override // L1IIlli.IL1Iii
    public boolean LiiLIiIL(C3733ILl c3733ILl, ILLIi iLLIi) {
        int i = c3733ILl.f31993LIIiL;
        int i2 = this.f34235I1I;
        if (i > i2 || i2 > c3733ILl.f31997liliiL1) {
            return true;
        }
        this.f34236IL1Iii = c3733ILl;
        return false;
    }

    @Override // L1IIlli.IL1Iii
    public boolean ilii(IL11L il11l, C1189lL c1189lL) {
        int i = il11l.f17830ILi;
        int i2 = this.f34235I1I;
        if (i > i2 || i2 > il11l.f17835lilIL) {
            return false;
        }
        this.f34237ILil = il11l;
        return true;
    }

    @Override // L1IIlli.IL1Iii
    /* JADX INFO: renamed from: i丨iIiiL */
    public boolean mo1419iiIiiL(C3735il c3735il, IL il2) {
        int i = c3735il.f32226LIIiL;
        int i2 = this.f34235I1I;
        if (i > i2 || i2 > c3735il.f32229LlIILI) {
            return true;
        }
        this.f34236IL1Iii = c3735il;
        return false;
    }

    @Override // L1IIlli.IL1Iii
    /* JADX INFO: renamed from: 丨l丨ILiL */
    public boolean mo1473lILiL(llliI lllii, IL il2) {
        int i = lllii.f32226LIIiL;
        int i2 = this.f34235I1I;
        if (i > i2 || i2 > lllii.f32229LlIILI) {
            return true;
        }
        this.f34236IL1Iii = lllii;
        return false;
    }

    @Override // L1IIlli.IL1Iii
    /* JADX INFO: renamed from: 丨l丨l */
    public boolean mo1475ll(IL11L il11l, IL il2) {
        int i = il11l.f17830ILi;
        int i2 = this.f34235I1I;
        if (i > i2 || i2 > il11l.f17835lilIL) {
            return false;
        }
        this.f34237ILil = il11l;
        return true;
    }

    public LllI11(int i) {
        this.f34235I1I = i;
    }
}
