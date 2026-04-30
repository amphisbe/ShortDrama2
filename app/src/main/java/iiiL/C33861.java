package iiiL;

import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.llL1ii;

/* JADX INFO: renamed from: iiiL.丨丨丨1丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C33861 extends AbstractC3380i implements org.greenrobot.eclipse.jdt.core.iIi1 {
    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof C33861) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 12;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '#';
    }

    public C33861(org.greenrobot.eclipse.jdt.internal.core.ILL ill) {
        super(ill);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IL1(int i, StringBuffer stringBuffer) {
        Object objLiil1L1l = JavaModelManager.m15021().Liil1L1l(this);
        if (objLiil1L1l != null && (objLiil1L1l instanceof llL1ii)) {
            org.greenrobot.eclipse.jdt.core.I11L[] i11lArrI1IILIIL = ((llL1ii) objLiil1L1l).I1IILIIL();
            for (int i2 = 0; i2 < i11lArrI1IILIIL.length; i2++) {
                if (i2 > 0) {
                    stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
                ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) i11lArrI1IILIIL[i2]).IL1(i, stringBuffer);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        stringBuffer.append("<import container>");
        if (obj == null) {
            stringBuffer.append(" (not open)");
        }
    }
}
