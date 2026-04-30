package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import p178lLIL.ILL;
import p178lLIL.IiL;

/* JADX INFO: renamed from: l丨丨il.iLiLI丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class iLiLI extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public ILL f32070I1LI11;

    public abstract boolean LIlLi(C1187il c1187il, IiL iiL, Object obj, int i, IIiI iIiI);

    public abstract boolean lI1I1();

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void mo141551iIl(IiL iiL) {
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public static void m14153IillIi(iLiLI[] ililiArr, int i, IiL iiL) {
        if (ililiArr == null) {
            return;
        }
        if (i < 0) {
            i = ililiArr.length;
        }
        for (int i2 = 0; i2 < i; i2++) {
            iLiLI ilili = ililiArr[i2];
            ilili.mo14154l(iiL);
            ilili.mo141551iIl(iiL);
        }
    }

    public void LII() {
        ILL ill = this.f32070I1LI11;
        if (ill != null) {
            ill.I1I();
        }
    }

    public void li() {
        this.f32070I1LI11.ILil();
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public ILL mo14154l(IiL iiL) {
        if (this.f32070I1LI11 == null) {
            this.f32070I1LI11 = new ILL(iiL, null);
        }
        this.f32070I1LI11.mo13699IL();
        return this.f32070I1LI11;
    }
}
