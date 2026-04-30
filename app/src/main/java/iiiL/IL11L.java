package iiiL;

import java.util.ArrayList;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L1l;
import org.greenrobot.eclipse.jdt.core.iILLL1;
import org.greenrobot.eclipse.jdt.core.lIlii;
import org.greenrobot.eclipse.jdt.core.lliiI1;
import org.greenrobot.eclipse.jdt.internal.core.C1121;
import org.greenrobot.eclipse.jdt.internal.core.C3748LLlI1;
import p165lil.LlLLL;

/* JADX INFO: renamed from: iiiL.IL11L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL11L extends lIIiIlL implements IIiI {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f15547ili11;

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IIiI[] mo10334IiL() {
        ArrayList arrayListM15097iLiLI = m15097iLiLI(7);
        IIiI[] iIiIArr = new IIiI[arrayListM15097iLiLI.size()];
        arrayListM15097iLiLI.toArray(iIiIArr);
        return iIiIArr;
    }

    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public L1l mo10345ili() {
        return null;
    }

    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public boolean m10339i1lL1l() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 7;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public lliiI1 mo10332ILl(String str) {
        return new C1121(this, str);
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    public boolean Ilil() {
        return this.f30272i1.length() == 0;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    public InterfaceC3732LLlI1 LlLI1(String str, String[] strArr) {
        return new iLiLI(this, str, strArr);
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IIiI mo10336L11I(String str) {
        return new IL11L(this, str);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if ((obj instanceof IL11L) && !((IL11L) obj).m10339i1lL1l()) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IIi mo10337iI1iI() {
        for (org.greenrobot.eclipse.jdt.core.I11L parent = this.f18739ill; parent != null; parent = parent.getParent()) {
            if (parent.mo103301iIl() == 4) {
                return (IIi) parent;
            }
        }
        LlLLL.Ilil(false);
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public lIlii mo10338i1I1I1l(String str) {
        return new iIlL1(this, str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m10340lLi1LL() {
        switch (this.f18739ill.mo103301iIl()) {
            case 8:
            case 9:
            case 10:
                return true;
            default:
                return false;
        }
    }

    @Override // iiiL.lIIiIlL
    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public String mo10341IiIi() {
        return Integer.toString(this.f15547ili11);
    }

    public IL11L(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str) {
        super(llLI1, str);
        this.f15547ili11 = 1;
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public boolean m10333IliLL1i() {
        if (p185lil.IL11L.Li1l(((C3748LLlI1) m15092IIiI()).getModifiers()) == 4) {
            return true;
        }
        return false;
    }

    @Override // iiiL.lIIiIlL
    public lliiI1[] Li() {
        return ((C3748LLlI1) m15092IIiI()).f32774iIilII1;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.lLi1LL
    public iILLL1[] getAnnotations() {
        return ((ILil) m15092IIiI()).f15549IIiI;
    }

    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.core.LL1IL
    public IIiI iIi1() {
        for (org.greenrobot.eclipse.jdt.core.I11L parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent.mo103301iIl() == 7) {
                return (IIiI) parent;
            }
            if (!(parent instanceof org.greenrobot.eclipse.jdt.core.LL1IL)) {
                return null;
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    public boolean isEnum() {
        if (p185lil.IL11L.Li1l(((C3748LLlI1) m15092IIiI()).getModifiers()) == 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public boolean m10342L() {
        int iLi1l = p185lil.IL11L.Li1l(((C3748LLlI1) m15092IIiI()).getModifiers());
        if (iLi1l != 2 && iLi1l != 4) {
            return false;
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        if (obj == null) {
            if (Ilil()) {
                stringBuffer.append("<anonymous #");
                stringBuffer.append(this.f30281iIilII1);
                stringBuffer.append(">");
            } else {
                mo10473l1L(stringBuffer);
            }
            stringBuffer.append(" (not open)");
            return;
        }
        if (obj == org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18730I1L11L) {
            if (Ilil()) {
                stringBuffer.append("<anonymous #");
                stringBuffer.append(this.f30281iIilII1);
                stringBuffer.append(">");
                return;
            }
            mo10473l1L(stringBuffer);
            return;
        }
        try {
            if (isEnum()) {
                stringBuffer.append("enum ");
            } else if (m10333IliLL1i()) {
                stringBuffer.append("@interface ");
            } else if (m10342L()) {
                stringBuffer.append("interface ");
            } else {
                stringBuffer.append("class ");
            }
            if (Ilil()) {
                stringBuffer.append("<anonymous #");
                stringBuffer.append(this.f30281iIilII1);
                stringBuffer.append(">");
                return;
            }
            mo10473l1L(stringBuffer);
        } catch (JavaModelException unused) {
            stringBuffer.append("<JavaModelException in toString of " + IL1Iii());
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean mo10344il() {
        if (iIi1() != null) {
            return true;
        }
        return false;
    }
}
