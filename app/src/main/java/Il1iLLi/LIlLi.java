package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LIlLi extends I1L11L {

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public I1L11L f21583iIL;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public IiL f397iLLILi;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public int f21584l1;

    public LIlLi(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i) {
        this.f360ILlLl = cArr;
        this.f21547LLl = (lilArr == null || lilArr.length == 0) ? org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32409liliiL1 : lilArr;
        this.f21584l1 = i;
        this.f362i1iIiI = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL;
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: ILL丨Ii */
    public boolean mo479ILLIi() {
        I1L11L i1l11l = this.f21583iIL;
        if (i1l11l != null) {
            return i1l11l.mo479ILLIi();
        }
        return false;
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: L丨1l */
    public I1L11L mo489L1l(I1L11L i1l11l) {
        I1L11L i1l11l2 = this.f21583iIL;
        return i1l11l2 == null ? this : i1l11l2.mo489L1l(i1l11l);
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: iLiLI丨 */
    public I1L11L mo497iLiLI() {
        I1L11L i1l11l = this.f21583iIL;
        return i1l11l == null ? this : i1l11l.mo497iLiLI();
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: i丨ILiiLl */
    public I1L11L mo503iILiiLl() {
        I1L11L i1l11l = this.f21583iIL;
        return i1l11l == null ? this : i1l11l.mo503iILiiLl();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: lI丨lii */
    public final int mo605lIlii() {
        return this.f21584l1;
    }

    @Override // Il1iLLi.I1L11L
    public boolean lL() {
        return this.f21583iIL instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll1;
    }

    @Override // Il1iLLi.I1L11L
    public I1L11L li() {
        I1L11L i1l11l = this.f21583iIL;
        return i1l11l == null ? this : i1l11l.li();
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public I1L11L mo517iILLl() {
        I1L11L i1l11l = this.f21583iIL;
        return i1l11l == null ? this : i1l11l.mo517iILLl();
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public I1L11L mo523LLlI1(I1L11L i1l11l, C3742il c3742il) {
        I1L11L i1l11l2 = this.f21583iIL;
        return i1l11l2 == null ? this : i1l11l2.mo523LLlI1(i1l11l, c3742il);
    }

    public LIlLi(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl, int i) {
        this.f360ILlLl = cArr;
        this.f21547LLl = (lilArr == null || lilArr.length == 0) ? org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32409liliiL1 : lilArr;
        this.f21552lili = abstractC3741ILl;
        this.f21584l1 = i;
        this.f362i1iIiI = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL;
    }

    public LIlLi(I1L11L i1l11l, char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i) {
        this(cArr, lilArr, i);
        this.f21583iIL = i1l11l;
        if (i1l11l == null || i == 3) {
            return;
        }
        this.f21552lili = i1l11l.f21552lili;
        this.f361II = i1l11l.f361II;
        if (i == 23 || i == 25) {
            this.f362i1iIiI = i1l11l.f362i1iIiI;
            this.f21546Il1 = i1l11l.f21546Il1;
            this.f359lilIL = i1l11l.f359lilIL;
            this.f358ilILI = i1l11l.f358ilILI;
        }
    }
}
