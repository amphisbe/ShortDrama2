package iiiL;

import org.greenrobot.eclipse.jdt.core.JavaModelException;

/* JADX INFO: renamed from: iiiL.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class L111 extends AbstractC3379li11 implements org.greenrobot.eclipse.jdt.core.I11li1 {
    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof L111) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        return p172ll1lLI.LlLI1.IL1Iii(this.f18739ill.hashCode(), this.f30281iIilII1);
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 10;
    }

    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '|';
    }

    public L111(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, int i) {
        super(llLI1);
        if (i > 0) {
            this.f30281iIilII1 = i;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IIi1II(StringBuffer stringBuffer) {
        ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) getParent()).IIi1II(stringBuffer);
        stringBuffer.append(mo10331i());
        stringBuffer.append(this.f30281iIilII1);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        if (obj == null) {
            stringBuffer.append("<initializer #");
            stringBuffer.append(this.f30281iIilII1);
            stringBuffer.append("> (not open)");
            return;
        }
        if (obj == org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18730I1L11L) {
            stringBuffer.append("<initializer #");
            stringBuffer.append(this.f30281iIilII1);
            stringBuffer.append(">");
            return;
        }
        try {
            stringBuffer.append("<");
            if (org.greenrobot.eclipse.jdt.core.I1I.I1I(getFlags())) {
                stringBuffer.append("static ");
            }
            stringBuffer.append("initializer #");
            stringBuffer.append(this.f30281iIilII1);
            stringBuffer.append(">");
        } catch (JavaModelException unused) {
            stringBuffer.append("<JavaModelException in toString of " + IL1Iii());
        }
    }
}
