package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p18811.iILLL1;

/* JADX INFO: renamed from: Il1iLLi.i丨1I1I1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class i1I1I1l extends LlLLL {

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public LlLLL f21640iLl;

    /* JADX WARN: Illegal instructions before constructor call */
    public i1I1I1l(lIiI liii, LlLLL llLLL) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM858i1lL1l;
        char[] cArr = llLLL.f474II;
        int i = llLLL.f472lilIL;
        if ((i & 16384) != 0) {
            lilM858i1lL1l = liii;
        } else {
            lilM858i1lL1l = (i & 8) != 0 ? llLLL.f473ILlLl : AbstractC1188ili.m858i1lL1l(liii, llLLL.f473ILlLl);
        }
        super(cArr, lilM858i1lL1l, llLLL.f472lilIL, liii, null);
        this.f21640iLl = llLLL;
        this.f475i1iIiI = llLLL.f475i1iIiI;
        this.f21672Ll = llLLL.f21672Ll;
    }

    @Override // Il1iLLi.LlLLL, Il1iLLi.AbstractC1185IiIi
    public iILLL1 I11L() {
        return this.f21640iLl.I11L();
    }

    @Override // Il1iLLi.AbstractC1185IiIi
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void mo774L111(iILLL1 iilll1) {
        this.f21640iLl.mo774L111(iilll1);
    }

    @Override // Il1iLLi.LlLLL
    /* JADX INFO: renamed from: iI1i丨I */
    public LlLLL mo715iI1iI() {
        return this.f21640iLl.mo715iI1iI();
    }
}
