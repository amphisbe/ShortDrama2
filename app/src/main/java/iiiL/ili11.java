package iiiL;

import java.util.HashSet;
import java.util.Iterator;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;

/* JADX INFO: renamed from: iiiL.ili丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ili11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public HashSet f30268IL1Iii = new HashSet();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10481lLi1LL(org.greenrobot.eclipse.jdt.core.llliI lllii) {
        try {
            m10479IiL(lllii, null, null);
            Iterator it = this.f30268IL1Iii.iterator();
            while (it.hasNext()) {
                ((lIlii) it.next()).ii1();
            }
        } finally {
            this.f30268IL1Iii = new HashSet();
        }
    }

    public static void ILil(iIl1il iil1il) {
        try {
            iil1il.close();
        } catch (JavaModelException unused) {
        }
    }

    public void I1I(iIl1il iil1il) {
        int iMo103301iIl = iil1il.mo103301iIl();
        if (iMo103301iIl == 2) {
            IL1Iii(iil1il);
            this.f30268IL1Iii.add(iil1il);
        } else {
            IL1Iii(iil1il);
            ILil(iil1il);
        }
        if (iMo103301iIl != 3) {
            if (iMo103301iIl != 4) {
                return;
            }
            ((lIlii) iil1il.mo14419i11LL()).ii1();
            return;
        }
        this.f30268IL1Iii.add(iil1il.mo14419i11LL());
    }

    public void IL1Iii(iIl1il iil1il) {
        iIl1il iil1il2 = (iIl1il) iil1il.getParent();
        if (iil1il2 != null && iil1il2.isOpen()) {
            try {
                ((LI11) iil1il2.m15092IIiI()).ill1LI1l(iil1il);
            } catch (JavaModelException unused) {
            }
        }
    }

    public void Ilil(iIl1il iil1il) {
        if (iil1il.isOpen()) {
            ILil(iil1il);
        }
        m10480iILLL1(iil1il);
        int iMo103301iIl = iil1il.mo103301iIl();
        if (iMo103301iIl != 1) {
            if (iMo103301iIl != 2) {
                if (iMo103301iIl != 3) {
                    if (iMo103301iIl != 4) {
                        return;
                    }
                    ((lIlii) iil1il.mo14419i11LL()).ii1();
                    return;
                }
                this.f30268IL1Iii.add(iil1il.mo14419i11LL());
                return;
            }
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            lIlii lilii = (lIlii) iil1il;
            javaModelManagerM15021.m15061l(lilii, true);
            javaModelManagerM15021.iIlLiL(lilii);
            return;
        }
        JavaModelManager.m15019iILLl().mo11057lIiI();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m10478IL(iIl1il iil1il) {
        ILil(iil1il);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064 A[ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m10479IiL(org.greenrobot.eclipse.jdt.core.llliI r7, org.greenrobot.eclipse.jdt.core.LIll r8, org.greenrobot.eclipse.jdt.core.LlLLL r9) {
        /*
            r6 = this;
            org.greenrobot.eclipse.jdt.core.I11L r0 = r7.getElement()
            iiiL.iIl1il丨 r0 = (iiiL.iIl1il) r0
            int r1 = r0.mo103301iIl()
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == r3) goto L30
            r5 = 3
            if (r1 == r5) goto L2c
            r5 = 5
            if (r1 == r5) goto L1a
            r5 = 6
            if (r1 == r5) goto L2a
        L18:
            r1 = r4
            goto L34
        L1a:
            r1 = r0
            org.greenrobot.eclipse.jdt.internal.core.ILL r1 = (org.greenrobot.eclipse.jdt.internal.core.ILL) r1
            boolean r5 = r1.mo14473L1l()
            if (r5 == 0) goto L2a
            boolean r1 = r1.m14993IlLLl()
            if (r1 != 0) goto L2a
            goto L64
        L2a:
            r1 = r2
            goto L34
        L2c:
            r8 = r0
            org.greenrobot.eclipse.jdt.core.LI丨丨l丨l r8 = (org.greenrobot.eclipse.jdt.core.LIll) r8
            goto L18
        L30:
            r9 = r0
            org.greenrobot.eclipse.jdt.core.L丨lLLL r9 = (org.greenrobot.eclipse.jdt.core.LlLLL) r9
            goto L18
        L34:
            int r5 = r7.getKind()
            if (r5 == r4) goto L4f
            if (r5 == r3) goto L4b
            r3 = 4
            if (r5 == r3) goto L40
            goto L52
        L40:
            int r3 = r7.getFlags()
            r3 = r3 & r4
            if (r3 == 0) goto L52
            r6.m10478IL(r0)
            goto L52
        L4b:
            r6.Ilil(r0)
            goto L52
        L4f:
            r6.I1I(r0)
        L52:
            if (r1 == 0) goto L64
            org.greenrobot.eclipse.jdt.core.llliI[] r7 = r7.IL1Iii()
        L58:
            int r0 = r7.length
            if (r2 < r0) goto L5c
            goto L64
        L5c:
            r0 = r7[r2]
            r6.m10479IiL(r0, r8, r9)
            int r2 = r2 + 1
            goto L58
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iiiL.ili11.m10479IiL(org.greenrobot.eclipse.jdt.core.llliI, org.greenrobot.eclipse.jdt.core.LI丨丨l丨l, org.greenrobot.eclipse.jdt.core.L丨lLLL):void");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m10480iILLL1(iIl1il iil1il) {
        iIl1il iil1il2 = (iIl1il) iil1il.getParent();
        if (iil1il2 != null && iil1il2.isOpen()) {
            try {
                ((LI11) iil1il2.m15092IIiI()).m10365iIl1il(iil1il);
            } catch (JavaModelException unused) {
            }
        }
    }
}
