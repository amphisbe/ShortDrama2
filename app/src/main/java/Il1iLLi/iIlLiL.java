package Il1iLLi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iIlLiL extends IIiI {

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f21628l1;

    @Override // Il1iLLi.IIiI
    /* JADX INFO: renamed from: 丨丨 */
    public boolean mo533() {
        return true;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] m766L11() {
        return this.f21628l1;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m767LlIl(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        int length = this.f21628l1.length;
        for (int i = 0; i < length; i++) {
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f21628l1[i], lil)) {
                return;
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f21628l1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length + 1];
        this.f21628l1 = lilArr2;
        System.arraycopy(lilArr, 0, lilArr2, 0, length);
        this.f21628l1[length] = lil;
    }

    public iIlLiL(org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1 i11li1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, boolean z) {
        super(i11li1, lil, i, z);
        this.f21628l1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL;
    }
}
