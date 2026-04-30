package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import p178lLIL.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I11li1 extends Ll1 {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public int f31960LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public int f17813i1i;

    @Override // p185lil.Ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public int LIiiILi(iIl1il iil1il, i11LL i11ll) {
        return 4;
    }

    public boolean l11() {
        return false;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public boolean mo14026iIli1() {
        return true;
    }

    public String IliI() {
        int i = this.f31960LIL;
        if (i == 2) {
            return "&=";
        }
        if (i == 3) {
            return "|=";
        }
        if (i == 19) {
            return ">>>=";
        }
        switch (i) {
            case 8:
                return "^=";
            case 9:
                return "/=";
            case 10:
                return "<<=";
            default:
                switch (i) {
                    case 13:
                        return "-=";
                    case 14:
                        return "+=";
                    case 15:
                        return "*=";
                    case 16:
                        return "%=";
                    case 17:
                        return ">>=";
                    default:
                        return "unknown operator";
                }
        }
    }

    @Override // p185lil.Ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        IIiI iIiIIL1;
        if (this.f32223LlIILI.f18423lilIL != 11) {
            this.f17889I1l.LII(c1187il, i11ll, iil1il);
            i11ll.m13011LlLLL();
        }
        this.f17890iI1II.lI1I1(c1187il, i11ll, iil1il);
        UnconditionalFlowInfo unconditionalFlowInfoI1 = ((lI1I1) this.f17889I1l).mo14081iiLL(c1187il, i11ll, iil1il, this, true).i1();
        if (this.f32223LlIILI.f18423lilIL == 11 && (iIiIIL1 = this.f17889I1l.IL1()) != null) {
            unconditionalFlowInfoI1.mo12957L111(iIiIIL1);
            i11ll.mo13002l(iIiIIL1, 4);
        }
        return unconditionalFlowInfoI1;
    }

    @Override // p185lil.Ll1
    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public StringBuffer mo14024LilI(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferMo14032LLil = this.f17889I1l.mo14032LLil(i, stringBuffer);
        stringBufferMo14032LLil.append(' ');
        stringBufferMo14032LLil.append(IliI());
        stringBufferMo14032LLil.append(' ');
        return this.f17890iI1II.mo14032LLil(0, stringBuffer);
    }

    @Override // p185lil.Ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        ((lI1I1) this.f17889I1l).l11(c1187il, iiL, this.f17890iI1II, this.f31960LIL, this.f17813i1i, z);
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    @Override // p185lil.Ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(Il1iLLi.C1187il r21) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.I11li1.mo14022IlL1ll1(Il1iLLi.丨il):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }

    public I11li1(ILL ill, ILL ill2, int i, int i2) {
        super(ill, ill2, i2);
        ill.f18149lILiL = (ill.f18149lILiL & (-8193)) | 65536;
        this.f31960LIL = i;
    }

    @Override // p185lil.Ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1354IiL(this, c1187il)) {
            this.f17889I1l.iI(iL1Iii, c1187il);
            this.f17890iI1II.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1435llL1ii(this, c1187il);
    }
}
