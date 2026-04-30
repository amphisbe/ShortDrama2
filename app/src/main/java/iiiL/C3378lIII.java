package iiiL;

import p165lil.LlLLL;

/* JADX INFO: renamed from: iiiL.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3378lIII extends AbstractC3380i implements org.greenrobot.eclipse.jdt.core.iIlLiL {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f30273i1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f15645ili11;

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        if (!this.f15645ili11) {
            return this.f30273i1;
        }
        return String.valueOf(this.f30273i1) + ".*";
    }

    public String Lli() {
        return this.f30273i1;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof C3378lIII) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 13;
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public boolean m10486IiIi() {
        return this.f15645ili11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        LlLLL.m13237lLi1LL(false, "Should not be called");
        return (char) 0;
    }

    public C3378lIII(C33861 c33861, String str, boolean z) {
        super(c33861);
        this.f30273i1 = str;
        this.f15645ili11 = z;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IIi1II(StringBuffer stringBuffer) {
        ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) getParent()).IIi1II(stringBuffer);
        lLIL1(stringBuffer, IL1Iii());
        if (this.f30281iIilII1 > 1) {
            stringBuffer.append('!');
            stringBuffer.append(this.f30281iIilII1);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        stringBuffer.append("import ");
        mo10473l1L(stringBuffer);
        if (obj == null) {
            stringBuffer.append(" (not open)");
        }
    }
}
