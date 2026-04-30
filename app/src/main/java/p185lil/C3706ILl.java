package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import L1IIlli.IL1Iii;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import p178lLIL.I1I;
import p178lLIL.IiL;

/* JADX INFO: renamed from: l丨丨il.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C3706ILl extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public L111[] f31998I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public C1187il f31999LIIiL;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public int f32000liliiL1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        C1187il c1187il2;
        IIiI[] iIiIArr;
        if (this.f31998I1LI11 == null) {
            return iil1il;
        }
        int iLL = (iil1il.m12953IIiI() & 3) != 0 ? 1 : 0;
        boolean z = c1187il.m872IiL().f32968LI11;
        int length = this.f31998I1LI11.length;
        for (int i = 0; i < length; i++) {
            L111 l111 = this.f31998I1LI11[i];
            iLL = l111.lL(iil1il, this.f31999LIIiL, iLL, true);
            if (iLL < 2) {
                iil1il = l111.mo14023I(this.f31999LIIiL, i11ll, iil1il);
            }
            i11ll.mo130031(iil1il);
            if (z) {
                i11ll.m13007IiL();
            }
        }
        C1187il c1187il3 = this.f31999LIIiL;
        if (c1187il3 != c1187il) {
            c1187il3.illl(iil1il, i11ll, null, null);
        }
        if (this.f32000liliiL1 > 0 && (iIiIArr = (c1187il2 = this.f31999LIIiL).f495lLi1LL) != null) {
            int i2 = c1187il2.f491iILLL1;
            for (int i3 = 0; i3 < i2; i3++) {
                iil1il.mo12972lliiI1(iIiIArr[i3]);
            }
        }
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        L111[] l111Arr = this.f31998I1LI11;
        if (l111Arr != null) {
            int length = l111Arr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f31998I1LI11[i2].LI11(this.f31999LIIiL, iiL);
            }
        }
        C1187il c1187il2 = this.f31999LIIiL;
        if (c1187il2 != c1187il) {
            iiL.ill1LI1l(c1187il2);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void mo14091iILilI(I1I i1i) {
        L111[] l111Arr = this.f31998I1LI11;
        if (l111Arr != null) {
            l111Arr[l111Arr.length - 1].mo14091iILilI(i1i);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        L111[] l111Arr = this.f31998I1LI11;
        int length = l111Arr == null ? 0 : l111Arr.length;
        return length > 0 && l111Arr[length - 1].ill1LI1l();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean mo14092i1I1I1l() {
        return this.f31998I1LI11 == null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        if ((this.f18149lILiL & 8) != 0) {
            c1187il.mo559IlL1ll1().m16220l1(this.f32219ilIlIiI, this.f32218ILiL);
        }
        if (this.f31998I1LI11 != null) {
            if (this.f32000liliiL1 != 0) {
                c1187il = new C1187il(c1187il, this.f32000liliiL1);
            }
            this.f31999LIIiL = c1187il;
            int length = this.f31998I1LI11.length;
            for (int i = 0; i < length; i++) {
                this.f31998I1LI11[i].mo14051iILiiLl(this.f31999LIIiL);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean l1Lll() {
        L111[] l111Arr = this.f31998I1LI11;
        int length = l111Arr == null ? 0 : l111Arr.length;
        return length > 0 && l111Arr[length - 1].l1Lll();
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public StringBuffer m14093l(int i, StringBuffer stringBuffer) {
        if (this.f31998I1LI11 != null) {
            int i2 = 0;
            while (true) {
                L111[] l111Arr = this.f31998I1LI11;
                if (i2 >= l111Arr.length) {
                    break;
                }
                l111Arr[i2].mo140651(i + 1, stringBuffer);
                stringBuffer.append('\n');
                i2++;
            }
        }
        return stringBuffer;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void m140941iIl(C1187il c1187il) {
        if ((this.f18149lILiL & 8) != 0) {
            c1187il.mo559IlL1ll1().m16220l1(this.f32219ilIlIiI, this.f32218ILiL);
        }
        this.f31999LIIiL = c1187il;
        L111[] l111Arr = this.f31998I1LI11;
        if (l111Arr != null) {
            int length = l111Arr.length;
            for (int i = 0; i < length; i++) {
                this.f31998I1LI11[i].mo14051iILiiLl(this.f31999LIIiL);
            }
        }
    }

    public C3706ILl(int i) {
        this.f32000liliiL1 = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        L111[] l111Arr;
        if (iL1Iii.LI1(this, c1187il) && (l111Arr = this.f31998I1LI11) != null) {
            int length = l111Arr.length;
            for (int i = 0; i < length; i++) {
                this.f31998I1LI11[i].iI(iL1Iii, this.f31999LIIiL);
            }
        }
        iL1Iii.ILL(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBuffer.append("{\n");
        m14093l(i, stringBuffer);
        StringBuffer stringBufferM14511I1L11L = org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBufferM14511I1L11L.append(AbstractJsonLexerKt.END_OBJ);
        return stringBufferM14511I1L11L;
    }
}
