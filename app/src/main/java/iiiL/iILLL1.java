package iiiL;

import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.lIlii;
import org.greenrobot.eclipse.jdt.internal.core.IiL;

/* JADX INFO: renamed from: iiiL.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class iILLL1 extends IiL implements lIlii {
    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof iILLL1) {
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

    public iILLL1(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str) {
        super(llLI1, str);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.lLi1LL
    public org.greenrobot.eclipse.jdt.core.iILLL1[] getAnnotations() {
        org.greenrobot.eclipse.jdt.internal.compiler.env.ILL ill = (org.greenrobot.eclipse.jdt.internal.compiler.env.ILL) m15092IIiI();
        return m10360L(ill.getAnnotations(), ill.ILil());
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
                stringBuffer.append(ILLIi.m14438LlIl(m10468Lii()));
                stringBuffer.append(" ");
                mo10473l1L(stringBuffer);
            } catch (JavaModelException unused) {
                stringBuffer.append("<JavaModelException in toString of " + IL1Iii());
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public String m10468Lii() {
        org.greenrobot.eclipse.jdt.internal.compiler.env.ILL ill = (org.greenrobot.eclipse.jdt.internal.compiler.env.ILL) m15092IIiI();
        char[] cArrMo2607IL = ill.mo2607IL();
        if (cArrMo2607IL != null) {
            return new String(IiL.m15009IiL(cArrMo2607IL));
        }
        return new String(IiL.m15009IiL(ill.getTypeName()));
    }
}
