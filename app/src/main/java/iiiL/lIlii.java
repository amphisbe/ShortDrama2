package iiiL;

import L1IIlli.IL;
import L1IIlli.InterfaceC1230il;
import L1IIlli.L11I;
import L1IIlli.iILLL1;
import L1IIlli.lLi1LL;
import java.util.Map;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119;
import org.greenrobot.eclipse.jdt.internal.compiler.env.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.core.C3748LLlI1;
import p259llii.C1145;

/* JADX INFO: renamed from: iiiL.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class lIlii extends lLi1LL {

    /* JADX INFO: renamed from: iiiL.lI丨lii$IL1Iii */
    public class IL1Iii implements L11I {
        @Override // L1IIlli.L11I
        public void IL1Iii(IL il2) {
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m10489llL1ii(LlLLL llLLL, org.greenrobot.eclipse.jdt.core.LlLI1 llLI1) {
        try {
            llLLL.mo14480iILLl(true);
            llLI1.li();
            throw null;
        } catch (JavaModelException e) {
            p172ll1lLI.LlLI1.m13657(e, "Exception while determining if compilation unit \"" + llLI1.IL1Iii() + "\" is test source");
            return false;
        }
    }

    @Override // p18811.ILL
    public void IL1Iii(iILLl[] iilllArr, Il1iLLi.LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        while (iilllArr[0].LI11() != null) {
            iilllArr[0] = iilllArr[0].LI11();
        }
        IL il2 = new IL(iilllArr[0].getFileName(), 1, 1, this.f1073L11.f19126llL1ii);
        p18811.IL il3 = this.f1073L11;
        long j = il3.f19115iILLL1;
        long j2 = il3.f19110L11I;
        C3742il c3742il = liL1.f21609Ll;
        if (c3742il == null) {
            c3742il = this.f1072ILLIi;
        }
        try {
            LlLLL llLLLMo14419i11LL = ((C3748LLlI1) iilllArr[0]).m152031iIl().mo14419i11LL();
            this.f1073L11.f19115iILLL1 = p18811.IL.m15572llL1ii(llLLLMo14419i11LL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.compliance", true));
            this.f1073L11.f19110L11I = p18811.IL.m15572llL1ii(llLLLMo14419i11LL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.source", true));
            org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11iM16924lIiI = C1145.m16924lIiI(iilllArr, 31, c3742il.f18596Ill, il2);
            if (l11iM16924lIiI != null) {
                c3742il.m14929iILLL1(l11iM16924lIiI, iL1Iii);
                c3742il.ILL(l11iM16924lIiI);
            }
        } finally {
            p18811.IL il4 = this.f1073L11;
            il4.f19115iILLL1 = j;
            il4.f19110L11I = j2;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static p18811.IL m10487ILl(Map map, boolean z, boolean z2) {
        p18811.IL il2 = new p18811.IL(map);
        il2.f19094I1L11L = z2;
        il2.f19096ILLIi = z2;
        il2.f32975LlLI1 = !z;
        if (z) {
            il2.f32979iIilII1 = true;
        }
        return il2;
    }

    public static L11I LlLI1() {
        return new IL1Iii();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096 A[Catch: all -> 0x0067, RuntimeException -> 0x006c, OperationCanceledException -> 0x0071, TryCatch #16 {OperationCanceledException -> 0x0071, RuntimeException -> 0x006c, all -> 0x0067, blocks: (B:20:0x0063, B:46:0x0096, B:51:0x00a3, B:52:0x00ad, B:57:0x00b8, B:58:0x00c2, B:60:0x00c6, B:55:0x00b5, B:49:0x00a0, B:44:0x0091, B:40:0x0089), top: B:110:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018c  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v3, types: [L1IIlli.l丨Li1LL] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r18v0, types: [L1IIlli.LlLI1, 丨llii丨.iI丨LLL1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [li丨l.llI] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v20, types: [L1IIlli.l丨Li1LL] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I m10488lIlii(org.greenrobot.eclipse.jdt.internal.core.ILL r17, L1IIlli.LlLI1 r18, org.greenrobot.eclipse.jdt.core.i1 r19, java.util.HashMap r20, boolean r21, int r22, p165lil.llI r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iiiL.lIlii.m10488lIlii(org.greenrobot.eclipse.jdt.internal.core.ILL, L1IIlli.LlLI1, org.greenrobot.eclipse.jdt.core.i1, java.util.HashMap, boolean, int, li丨l.llI):org.greenrobot.eclipse.jdt.internal.compiler.ast.L丨1丨1丨I");
    }

    @Override // L1IIlli.lLi1LL, p18811.ILL
    /* JADX INFO: renamed from: I丨L */
    public void mo1634IL(l lVar, C3742il c3742il) {
        org.greenrobot.eclipse.jdt.core.llI lliLi = lVar instanceof org.greenrobot.eclipse.jdt.internal.core.I11L ? ((org.greenrobot.eclipse.jdt.internal.core.I11L) lVar).li() : null;
        if (lliLi == null) {
            super.mo1634IL(lVar, c3742il);
            return;
        }
        IL il2 = new IL(TypeConstants.f18515iL, 1, 1, this.f1073L11.f19126llL1ii);
        p18811.IL il3 = this.f1073L11;
        long j = il3.f19115iILLL1;
        long j2 = il3.f19110L11I;
        if (c3742il == null) {
            c3742il = this.f1072ILLIi;
        }
        try {
            LlLLL llLLLMo14419i11LL = lliLi.mo14419i11LL();
            this.f1073L11.f19115iILLL1 = p18811.IL.m15572llL1ii(llLLLMo14419i11LL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.compliance", true));
            this.f1073L11.f19110L11I = p18811.IL.m15572llL1ii(llLLLMo14419i11LL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.source", true));
            org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I l11iM16923ILl = C1145.m16923ILl(lVar, c3742il.f18596Ill, il2);
            if (l11iM16923ILl != null) {
                c3742il.m14929iILLL1(l11iM16923ILl, null);
                c3742il.ILL(l11iM16923ILl);
            }
        } finally {
            p18811.IL il4 = this.f1073L11;
            il4.f19115iILLL1 = j;
            il4.f19110L11I = j2;
        }
    }

    @Override // L1IIlli.lLi1LL
    /* JADX INFO: renamed from: 丨il */
    public void mo1641il() {
        this.f1076ill = new p172ll1lLI.I1I(this.f1074LlIl, this.f1073L11.f32975LlLI1);
    }

    public lIlii(InterfaceC1119 interfaceC1119, InterfaceC1230il interfaceC1230il, p18811.IL il2, L11I l11i, L1IIlli.ILL ill) {
        super(interfaceC1119, interfaceC1230il, il2, l11i, ill);
    }

    public static InterfaceC1230il Lil() {
        return iILLL1.m1617IL();
    }
}
