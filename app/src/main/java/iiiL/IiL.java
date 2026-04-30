package iiiL;

import java.util.ArrayList;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.core.iILLL1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;

/* JADX INFO: renamed from: iiiL.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IiL extends lIIiIlL {
    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.core.LL1IL
    public boolean LiL1() {
        return true;
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public final iILLL1 m10358IliLL1i(char[][] cArr) {
        return new org.greenrobot.eclipse.jdt.internal.core.I1I(this, new String(p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR)));
    }

    public IiL(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str) {
        super(llLI1, str);
    }

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public iILLL1[] m10360L(L11I[] l11iArr, long j) {
        iILLL1[] iilll1ArrM10359i1lL1l = m10359i1lL1l(j);
        if (l11iArr == null) {
            return iilll1ArrM10359i1lL1l;
        }
        int length = l11iArr.length;
        int length2 = iilll1ArrM10359i1lL1l.length;
        int i = length + length2;
        if (i == 0) {
            return org.greenrobot.eclipse.jdt.internal.core.I1I.f18653LIl;
        }
        iILLL1[] iilll1Arr = new iILLL1[i];
        for (int i2 = 0; i2 < length; i2++) {
            iilll1Arr[i2] = p172ll1lLI.LlLI1.ILL(this, l11iArr[i2], null);
        }
        System.arraycopy(iilll1ArrM10359i1lL1l, 0, iilll1Arr, length, length2);
        return iilll1Arr;
    }

    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public iILLL1[] m10359i1lL1l(long j) {
        if ((8646911250191613952L & j) == 0) {
            return org.greenrobot.eclipse.jdt.internal.core.I1I.f18653LIl;
        }
        ArrayList arrayList = new ArrayList();
        if ((2332882164804222976L & j) != 0) {
            arrayList.add(m10358IliLL1i(TypeConstants.f18489iIL));
        }
        if ((52776558133248L & j) != 0) {
            arrayList.add(m10358IliLL1i(TypeConstants.f32556illl));
        }
        if ((70368744177664L & j) != 0) {
            arrayList.add(m10358IliLL1i(TypeConstants.f18552iIli1));
        }
        if ((140737488355328L & j) != 0) {
            arrayList.add(m10358IliLL1i(TypeConstants.f32496IlILI));
        }
        if ((281474976710656L & j) != 0) {
            arrayList.add(m10358IliLL1i(TypeConstants.f32540i1iL1));
        }
        if ((4503599627370496L & j) != 0) {
            arrayList.add(m10358IliLL1i(TypeConstants.f32517LLIIllII));
        }
        if ((j & 2251799813685248L) != 0) {
            arrayList.add(m10358IliLL1i(TypeConstants.f32569lLi));
        }
        return (iILLL1[]) arrayList.toArray(new iILLL1[arrayList.size()]);
    }
}
