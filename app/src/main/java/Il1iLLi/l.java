package Il1iLLi;

/* JADX INFO: renamed from: Il1iLLi.l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class l extends I1L11L {

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public I1L11L f21666l1;

    public l(I1L11L i1l11l, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        super(i1l11l.f359lilIL, i1l11l.f360ILlLl, i1l11l.f361II, lilArr, i1l11l.f362i1iIiI, i1l11l.f21552lili);
        this.f21666l1 = i1l11l;
        this.f358ilILI = i1l11l.f358ilILI;
    }

    @Override // Il1iLLi.I1L11L
    public boolean LL() {
        return false;
    }

    @Override // Il1iLLi.I1L11L
    public boolean l1Lll() {
        return true;
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public boolean m821iliiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f21547LLl;
        int length = lilArr2 == null ? 0 : lilArr2.length;
        if ((lilArr == null ? 0 : lilArr.length) != length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(this.f21547LLl[i], lilArr[i])) {
                return false;
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f361II;
        return lil == null ? lil2 == null : (lil2 == null || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lil, lil2)) ? false : true;
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: i丨ILiiLl */
    public I1L11L mo503iILiiLl() {
        return this.f21666l1;
    }

    public l(I1L11L i1l11l, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        super(i1l11l.f359lilIL, i1l11l.f360ILlLl, lil, lilArr, i1l11l.f362i1iIiI, i1l11l.f21552lili);
        this.f21666l1 = i1l11l;
        this.f358ilILI = i1l11l.f358ilILI;
    }
}
