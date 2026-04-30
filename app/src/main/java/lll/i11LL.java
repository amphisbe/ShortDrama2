package lLL;

import Il1iLLi.AbstractC1185IiIi;
import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p046LIIi.ILil;
import p178lLIL.I1I;
import p185lil.IL11L;
import p185lil.LIl;
import p185lil.iLiLI;
import p185lil.lI1I1;

/* JADX INFO: renamed from: lLL.丨i1丨1丨LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class i11LL implements TypeConstants {

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public static final i11LL f31149ii1IlLLL = new i11LL(null, null, true);

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public int f31150I1LI11;

    /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
    public i11LL f31151ILiL;

    /* JADX INFO: renamed from: ilIlIiI, reason: collision with root package name */
    public IL1Iii f31154ilIlIiI;

    /* JADX INFO: renamed from: 丨Li, reason: contains not printable characters */
    public int f16978Li;

    /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
    public iIl1il f16979lILiL;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public Lil[][] f31155liliiL1 = null;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public lI1I1[] f31152LIIiL = null;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public int[] f31153LlIILI = null;

    public boolean I11li1() {
        return false;
    }

    public I1I IL1Iii() {
        return null;
    }

    public iIl1il ILL(Lil lil, iIl1il iil1il) {
        i11LL i11llM13008Ll1 = this;
        do {
            if (i11llM13008Ll1 instanceof C3656LI11) {
                C3656LI11 c3656li11 = (C3656LI11) i11llM13008Ll1;
                if (Lil.m14849iI1iI(((IL11L) c3656li11.f31154ilIlIiI).f17837I1IlL, lil)) {
                    return iil1il;
                }
                iil1il = c3656li11.f31126Ll;
                i11llM13008Ll1 = c3656li11.f16970Lii;
            } else if (!(i11llM13008Ll1 instanceof l1Lll)) {
                i11llM13008Ll1 = i11llM13008Ll1.m13008Ll1();
            } else {
                if (i11llM13008Ll1 instanceof ill1LI1l) {
                    return iIl1il.f31127ILil;
                }
                l1Lll l1lll = (l1Lll) i11llM13008Ll1;
                i11LL i11ll = l1lll.f16970Lii;
                if (i11ll == null) {
                    i11ll = l1lll.f31151ILiL;
                }
                i11llM13008Ll1 = i11ll;
            }
        } while (i11llM13008Ll1 != null);
        throw new IllegalStateException(lil.mo580ill());
    }

    public void ILil(Lil lil, IL1Iii iL1Iii, iIl1il iil1il, C1187il c1187il) {
        I1I(lil, iL1Iii, iil1il, c1187il, false);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public i11LL m13004ILl(char[] cArr) {
        i11LL i11ll = null;
        i11LL i11ll2 = null;
        for (i11LL i11llM13008Ll1 = this; i11llM13008Ll1 != null; i11llM13008Ll1 = i11llM13008Ll1.m13008Ll1()) {
            if (i11llM13008Ll1.mo12945lL()) {
                i11ll2 = i11llM13008Ll1;
            } else if (i11llM13008Ll1.I11li1()) {
                i11ll = i11llM13008Ll1;
            }
            char[] cArrLlliI = i11llM13008Ll1.llliI();
            if (cArrLlliI != null && ILil.I11li1(cArrLlliI, cArr)) {
                IL1Iii iL1Iii = i11llM13008Ll1.f31154ilIlIiI;
                ((LIl) iL1Iii).f18149lILiL |= 64;
                return (i11ll == null || iL1Iii.mo14124l1IIi1() != i11ll.f31154ilIlIiI) ? f31149ii1IlLLL : i11ll2 == null ? i11ll : i11ll2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L11丨 */
    public iLiLI mo12943L11() {
        return null;
    }

    /* JADX INFO: renamed from: L11丨丨丨1 */
    public void mo12986L111(i11LL i11ll, iIl1il iil1il) {
    }

    public void LL1IL(i11LL i11ll) {
    }

    public i11LL Lil() {
        i11LL i11ll = null;
        for (i11LL i11llM13008Ll1 = this; i11llM13008Ll1 != null; i11llM13008Ll1 = i11llM13008Ll1.m13008Ll1()) {
            if (i11llM13008Ll1.mo12945lL()) {
                i11ll = i11llM13008Ll1;
            }
            if (i11llM13008Ll1.iIlLiL() && i11llM13008Ll1.llliI() == null) {
                return i11ll == null ? i11llM13008Ll1 : i11ll;
            }
        }
        return null;
    }

    public i11LL LlLI1() {
        i11LL i11ll = null;
        for (i11LL i11llM13008Ll1 = this; i11llM13008Ll1 != null; i11llM13008Ll1 = i11llM13008Ll1.m13008Ll1()) {
            if (i11llM13008Ll1.mo12945lL()) {
                i11ll = i11llM13008Ll1;
            }
            if (i11llM13008Ll1.I11li1()) {
                return i11ll == null ? i11llM13008Ll1 : i11ll;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m13009L1l(Lil lil, Lil lil2, int i) {
        int i2 = 5;
        if (i == 0) {
            this.f31155liliiL1 = new Lil[5][];
        } else {
            Lil[][] lilArr = this.f31155liliiL1;
            if (lilArr == null) {
                while (i2 <= i) {
                    i2 *= 2;
                }
                this.f31155liliiL1 = new Lil[i2][];
            } else if (i >= lilArr.length) {
                int length = lilArr.length;
                Lil[][] lilArr2 = new Lil[i * 2][];
                this.f31155liliiL1 = lilArr2;
                System.arraycopy(lilArr, 0, lilArr2, 0, length);
            }
        }
        this.f31155liliiL1[i] = new Lil[]{lil, lil2};
    }

    public boolean iIi1(ILL ill, Lil lil, iIl1il iil1il, int i, Lil lil2, int i2) {
        return false;
    }

    public boolean iIlLiL() {
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public i11LL m13014lIiI(char[] cArr) {
        i11LL i11ll = null;
        for (i11LL i11llM13008Ll1 = this; i11llM13008Ll1 != null; i11llM13008Ll1 = i11llM13008Ll1.m13008Ll1()) {
            if (i11llM13008Ll1.mo12945lL()) {
                i11ll = i11llM13008Ll1;
            }
            char[] cArrLlliI = i11llM13008Ll1.llliI();
            if (cArrLlliI != null && ILil.I11li1(cArrLlliI, cArr)) {
                ((LIl) i11llM13008Ll1.f31154ilIlIiI).f18149lILiL |= 64;
                return i11ll == null ? i11llM13008Ll1 : i11ll;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: lI丨II */
    public void mo12982lIII(iIl1il iil1il) {
    }

    public char[] llliI() {
        return null;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public i11LL m13015llL1ii() {
        i11LL i11ll = null;
        for (i11LL i11llM13008Ll1 = this; i11llM13008Ll1 != null; i11llM13008Ll1 = i11llM13008Ll1.m13008Ll1()) {
            if (i11llM13008Ll1.mo12945lL()) {
                i11ll = i11llM13008Ll1;
            }
            if (i11llM13008Ll1.iIlLiL() && i11llM13008Ll1.llliI() == null && ((iI1LI) i11llM13008Ll1).f31129LIL) {
                return i11ll == null ? i11llM13008Ll1 : i11ll;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public I1I mo12991lLi1LL() {
        return null;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public void mo12944iILLl(UnconditionalFlowInfo unconditionalFlowInfo) {
    }

    /* JADX INFO: renamed from: 丨il */
    public i11LL mo12942il() {
        return null;
    }

    /* JADX INFO: renamed from: 丨lL */
    public boolean mo12945lL() {
        return false;
    }

    /* JADX INFO: renamed from: 丨丨 */
    public boolean mo12993(AbstractC1185IiIi abstractC1185IiIi, lI1I1 li1i1) {
        return true;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public boolean mo12994LLlI1(C1187il c1187il, iIl1il iil1il, Ll1 ll1, IL1Iii iL1Iii) {
        return false;
    }

    /* JADX INFO: renamed from: 丨丨丨丨 */
    public void mo12995(lI1I1 li1i1) {
    }

    public boolean I11L(lI1I1 li1i1) {
        lI1I1[] li1i1Arr = this.f31152LIIiL;
        if (li1i1Arr == null) {
            return false;
        }
        int length = li1i1Arr.length;
        for (int i = 0; i < length; i++) {
            lI1I1 li1i12 = this.f31152LIIiL[i];
            if (li1i12 != null && li1i12.i1iL1(li1i1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I1I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r20, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii r21, lLL.iIl1il r22, Il1iLLi.C1187il r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lLL.i11LL.I1I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, lLL.iIl1il丨, Il1iLLi.丨il, boolean):void");
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m13005IIi(AbstractC1185IiIi abstractC1185IiIi, lI1I1 li1i1, iIl1il iil1il) {
        if ((iil1il.f31128IL1Iii & 1) == 0) {
            for (i11LL i11llM13008Ll1 = this; i11llM13008Ll1 != null && i11llM13008Ll1.mo12993(abstractC1185IiIi, li1i1); i11llM13008Ll1 = i11llM13008Ll1.m13008Ll1()) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0111, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0112, code lost:
    
        if (r0 < r2) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0116, code lost:
    
        r1 = r3[r0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0118, code lost:
    
        if (r1 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x011a, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011b, code lost:
    
        if (r4 < r0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x011d, code lost:
    
        r25.mo559IlL1ll1().lii(r1, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x012f, code lost:
    
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(r3[r4], r1) == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0132, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0137, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m13006IL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r22, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii r23, lLL.iIl1il r24, Il1iLLi.C1187il r25) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lLL.i11LL.m13006IL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[], org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, lLL.iIl1il丨, Il1iLLi.丨il):void");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m13007IiL() {
        if (this.f31152LIIiL == null) {
            return;
        }
        int i = 0;
        while (true) {
            lI1I1[] li1i1Arr = this.f31152LIIiL;
            if (i >= li1i1Arr.length) {
                return;
            }
            int[] iArr = this.f31153LlIILI;
            int i2 = iArr[i] - 1;
            iArr[i] = i2;
            if (i2 == 0) {
                li1i1Arr[i] = null;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public i11LL m13008Ll1() {
        IL1Iii iL1Iii = this.f31154ilIlIiI;
        if ((iL1Iii instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) || (iL1Iii instanceof IL11L) || (iL1Iii instanceof iIlLiL)) {
            return null;
        }
        return this.f31151ILiL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m13010L11I(int i) {
        if (this.f31153LlIILI == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.f31153LlIILI;
            if (i2 >= iArr.length) {
                return;
            }
            int i3 = iArr[i2];
            if (i3 > 0) {
                iArr[i2] = i3 + i;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m13011LlLLL() {
        i11LL i11ll;
        int i = this.f16978Li;
        if (i > -1) {
            this.f16978Li = i + 1;
            if ((this instanceof l1Lll) || (i11ll = this.f31151ILiL) == null) {
                return;
            }
            i11ll.m13011LlLLL();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13012iILLL1(i11LL i11ll) {
        lI1I1[] li1i1Arr = i11ll.f31152LIIiL;
        if (li1i1Arr == null || li1i1Arr.length <= 0 || li1i1Arr[0] == null) {
            return;
        }
        this.f31152LIIiL = li1i1Arr;
        this.f31153LlIILI = i11ll.f31153LlIILI;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d8  */
    /* JADX INFO: renamed from: il丨l丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo12990ill(Il1iLLi.AbstractC1188ili r9, Il1iLLi.IIiI r10, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii r11, int r12, lLL.iIl1il r13) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lLL.i11LL.mo12990ill(Il1iLLi.丨ili丨, Il1iLLi.IIi丨丨I, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii, int, lLL.iIl1il丨):void");
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m13013l1IIi1(C1187il c1187il, ILL ill, Lil lil, Lil lil2, iIl1il iil1il, int i, NullAnnotationMatching nullAnnotationMatching) {
        if (lil == null) {
            return;
        }
        if (ill.IL1() != null) {
            for (i11LL i11ll = this; i11ll != null; i11ll = i11ll.f31151ILiL) {
                if (i11ll.iIi1(ill, lil, iil1il, i, lil2, ((this.f31150I1LI11 & 4096) == 0 ? 0 : 4096) | 128)) {
                    return;
                }
            }
        }
        if (nullAnnotationMatching != null) {
            c1187il.mo559IlL1ll1().m15946LILli(ill, lil, lil2, nullAnnotationMatching);
        } else {
            c1187il.mo559IlL1ll1().m15873I1lIiL(ill, lil, lil2, i, c1187il.llliI().m14932iiIIi11());
        }
    }

    /* JADX INFO: renamed from: lI丨lii */
    public String mo12941lIlii() {
        return "Flow context";
    }

    public void llI(lI1I1 li1i1, int i) {
        lI1I1[] li1i1Arr = this.f31152LIIiL;
        if (li1i1Arr == null) {
            lI1I1[] li1i1Arr2 = new lI1I1[2];
            li1i1Arr2[0] = li1i1;
            this.f31152LIIiL = li1i1Arr2;
            this.f31153LlIILI = new int[]{i, -1};
            return;
        }
        int length = li1i1Arr.length;
        for (int i2 = 0; i2 < length; i2++) {
            lI1I1[] li1i1Arr3 = this.f31152LIIiL;
            if (li1i1Arr3[i2] == null) {
                li1i1Arr3[i2] = li1i1;
                this.f31153LlIILI[i2] = i;
                return;
            }
        }
        lI1I1[] li1i1Arr4 = this.f31152LIIiL;
        int i3 = length + 2;
        lI1I1[] li1i1Arr5 = new lI1I1[i3];
        this.f31152LIIiL = li1i1Arr5;
        System.arraycopy(li1i1Arr4, 0, li1i1Arr5, 0, length);
        int[] iArr = this.f31153LlIILI;
        int[] iArr2 = new int[i3];
        this.f31153LlIILI = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, length);
        this.f31152LIIiL[length] = li1i1;
        this.f31153LlIILI[length] = i;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        i11LL i11ll = this;
        int i = 0;
        while (true) {
            i11ll = i11ll.f31151ILiL;
            if (i11ll == null) {
                break;
            }
            i++;
        }
        int i2 = i + 1;
        i11LL[] i11llArr = new i11LL[i2];
        i11LL i11ll2 = this;
        for (int i3 = i; i3 >= 0; i3--) {
            i11llArr[i3] = i11ll2;
            i11ll2 = i11ll2.f31151ILiL;
        }
        for (int i4 = 0; i4 < i; i4++) {
            for (int i5 = 0; i5 < i4; i5++) {
                stringBuffer.append('\t');
            }
            stringBuffer.append(i11llArr[i4].mo12941lIlii());
            stringBuffer.append('\n');
        }
        stringBuffer.append('*');
        for (int i6 = 0; i6 < i2; i6++) {
            stringBuffer.append('\t');
        }
        stringBuffer.append(mo12941lIlii());
        stringBuffer.append('\n');
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨l丨 */
    public void mo13002l(IIiI iIiI, int i) {
        int i2;
        iIl1il iil1il = this.f16979lILiL;
        if (iil1il == null || (i2 = this.f16978Li) == -1) {
            return;
        }
        if (i2 == 0) {
            iil1il.llI(iIiI, i);
            return;
        }
        UnconditionalFlowInfo unconditionalFlowInfoMo12973li11 = iil1il.mo12973li11();
        unconditionalFlowInfoMo12973li11.llI(iIiI, i);
        this.f16979lILiL = this.f16979lILiL.mo12981(unconditionalFlowInfoMo12973li11);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public void mo130031(iIl1il iil1il) {
        int i;
        iIl1il iil1il2 = this.f16979lILiL;
        if (iil1il2 == null || (i = this.f16978Li) == -1) {
            return;
        }
        if (i == 0) {
            iil1il2.ILil(iil1il);
        } else {
            this.f16979lILiL = iil1il2.mo12981(iil1il.mo12973li11());
        }
    }

    public i11LL(i11LL i11ll, IL1Iii iL1Iii, boolean z) {
        this.f16978Li = -1;
        this.f31151ILiL = i11ll;
        this.f31154ilIlIiI = iL1Iii;
        if (i11ll != null) {
            if ((i11ll.f31150I1LI11 & 3) != 0) {
                this.f31150I1LI11 |= 1;
            }
            this.f16979lILiL = i11ll.f16979lILiL;
            this.f16978Li = i11ll.f16978Li;
            if (z) {
                m13012iILLL1(i11ll);
            }
        }
    }

    public void Ilil(AbstractC1188ili abstractC1188ili, ILL ill, iIl1il iil1il) {
        i11LL i11ll;
        int iLIiiILi = ill.LIiiILi(iil1il, this);
        if ((iLIiiILi & 2) != 0) {
            abstractC1188ili.mo559IlL1ll1().m16063iiL1(ill, ill.f32223LlIILI);
            return;
        }
        if ((iLIiiILi & 16) != 0) {
            abstractC1188ili.mo559IlL1ll1().m15940LII(ill, ill.f32223LlIILI);
        } else if ((iLIiiILi & 4) == 0 && (i11ll = this.f31151ILiL) != null) {
            i11ll.mo12987LIll(abstractC1188ili, ill, 1, iil1il);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l */
    public void mo12987LIll(AbstractC1188ili abstractC1188ili, ILL ill, int i, iIl1il iil1il) {
        Ilil(abstractC1188ili, ill, iil1il);
    }
}
