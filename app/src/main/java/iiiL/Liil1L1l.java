package iiiL;

import org.greenrobot.eclipse.jdt.core.iILLl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Liil1L1l extends AbstractC3380i implements iILLl {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f30221i1;

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return this.f30221i1;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof Liil1L1l) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '%';
    }

    public Liil1L1l(org.greenrobot.eclipse.jdt.internal.core.ILL ill, String str) {
        super(ill);
        this.f30221i1 = str;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        stringBuffer.append("package ");
        mo10473l1L(stringBuffer);
        if (obj == null) {
            stringBuffer.append(" (not open)");
        }
    }
}
