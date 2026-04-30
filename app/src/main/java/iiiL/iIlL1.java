package iiiL;

import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iIlL1 extends lIIiIlL implements lIlii {
    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof iIlL1) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 8;
    }

    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '^';
    }

    public iIlL1(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str) {
        super(llLI1, str);
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public String m10465IliLL1i() {
        return ((ILI) m15092IIiI()).ILI1Ll();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        if (obj == null) {
            mo10473l1L(stringBuffer);
            stringBuffer.append(" (not open)");
        } else {
            if (obj == org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18730I1L11L) {
                mo10473l1L(stringBuffer);
                return;
            }
            try {
                stringBuffer.append(ILLIi.m14438LlIl(m10465IliLL1i()));
                stringBuffer.append(" ");
                mo10473l1L(stringBuffer);
            } catch (JavaModelException unused) {
                stringBuffer.append("<JavaModelException in toString of " + IL1Iii());
            }
        }
    }
}
