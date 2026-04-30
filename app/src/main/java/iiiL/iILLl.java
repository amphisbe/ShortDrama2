package iiiL;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.LIll;

/* JADX INFO: renamed from: iiiL.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class iILLl extends p165lil.LLL implements org.greenrobot.eclipse.jdt.core.lL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object f15652ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f15653;

    public boolean equals(Object obj) {
        if (!(obj instanceof iILLl)) {
            return false;
        }
        iILLl iilll = (iILLl) obj;
        return this.f15652ill.equals(iilll.f15652ill) && this.f15653.equals(iilll.f15653);
    }

    public int hashCode() {
        return p172ll1lLI.LlLI1.IL1Iii(this.f15653.hashCode(), this.f15652ill.hashCode());
    }

    public String iIlL1() {
        Object obj = this.f15652ill;
        String str = "";
        if (obj instanceof IIi) {
            String strIL1Iii = ((IIi) obj).IL1Iii();
            if (strIL1Iii.length() != 0) {
                str = String.valueOf(strIL1Iii.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX)) + IOUtils.DIR_SEPARATOR_UNIX;
            }
        } else if (!(obj instanceof LIll)) {
            str = String.valueOf(((l1IIi1) obj).iIlL1()) + IOUtils.DIR_SEPARATOR_UNIX;
        }
        return String.valueOf(str) + this.f15653;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public void m10496ILI(Object obj) {
        this.f15652ill = obj;
    }

    public iILLl(String str) {
        this.f15653 = str;
    }
}
