package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import Il1iLLi.LL;
import Il1iLLi.LlLLL;
import com.applovin.impl.sdk.utils.JsonUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p046LIIi.ILil;
import p178lLIL.IiL;
import p259llii.iILLL1;

/* JADX INFO: renamed from: l丨丨il.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LIll extends C3733ILl {

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public int f17880ILi;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public C3706ILl f32039l1LIiIl;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public int f17881lilIL;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public int f17882lIliI;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public I1L11L f17883ILlLl;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl, p185lil.ILil
    /* JADX INFO: renamed from: l丨 */
    public int mo14089l() {
        return 2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        C3706ILl c3706ILl = this.f32039l1LIiIl;
        if (c3706ILl != null) {
            c3706ILl.LI11(c1187il, iiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl
    public iIl1il LII(ILLIi iLLIi, i11LL i11ll, iIl1il iil1il) {
        C3706ILl c3706ILl = this.f32039l1LIiIl;
        return c3706ILl != null ? c3706ILl.mo14023I(iLLIi, i11ll, iil1il) : iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl
    public boolean li() {
        return (this.f17849I1l & 8) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl, p185lil.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        if (this.f17849I1l == 0) {
            C3706ILl c3706ILl = this.f32039l1LIiIl;
            if (c3706ILl != null) {
                c3706ILl.mo140651(i, stringBuffer);
                return stringBuffer;
            }
            IL1Iii.m14511I1L11L(i, stringBuffer).append(JsonUtils.EMPTY_JSON);
            return stringBuffer;
        }
        IL1Iii.m14511I1L11L(i, stringBuffer);
        IL1Iii.m14512ILLIi(this.f17849I1l, stringBuffer);
        Annotation[] annotationArr = this.f31994LIL;
        if (annotationArr != null) {
            IL1Iii.m14515iI1iI(annotationArr, stringBuffer);
            stringBuffer.append(' ');
        }
        stringBuffer.append("{\n");
        C3706ILl c3706ILl2 = this.f32039l1LIiIl;
        if (c3706ILl2 != null) {
            c3706ILl2.m14093l(i, stringBuffer);
        }
        IL1Iii.m14511I1L11L(i, stringBuffer).append(AbstractJsonLexerKt.END_OBJ);
        return stringBuffer;
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public I1L11L m14125ILI() {
        if (this.f17883ILlLl == null) {
            C1187il c1187il = this.f32039l1LIiIl.f31999LIIiL;
            this.f17883ILlLl = li() ? new I1L11L(8, ILil.f22451IL1Iii, Lil.f18419Il1Ll1, I1I.f32409liliiL1, I1I.f32401LIIiL, c1187il.m922lL()) : new I1L11L(0, ILil.f22451IL1Iii, Lil.f18419Il1Ll1, I1I.f32409liliiL1, I1I.f32401LIIiL, c1187il.m922lL());
        }
        return this.f17883ILlLl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl
    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void mo14126IillIi(ILLIi iLLIi) {
        LlLLL llLLL = iLLIi.f371l;
        int i = iLLIi.f3741;
        try {
            iLLIi.f371l = null;
            iLLIi.f3741 = this.f17882lIliI;
            if (li()) {
                LL llM922lL = iLLIi.m922lL();
                if (llM922lL.m14865IillIi() && !llM922lL.mo14788llI11I()) {
                    iLLIi.mo559IlL1ll1().m16121lll(llM922lL, this);
                }
            }
            C3706ILl c3706ILl = this.f32039l1LIiIl;
            if (c3706ILl != null) {
                c3706ILl.mo14051iILiiLl(iLLIi);
            }
            iLLIi.f371l = llLLL;
            iLLIi.f3741 = i;
        } catch (Throwable th) {
            iLLIi.f371l = llLLL;
            iLLIi.f3741 = i;
            throw th;
        }
    }

    public LIll(C3706ILl c3706ILl, int i) {
        this.f32039l1LIiIl = c3706ILl;
        this.f17849I1l = i;
        if (c3706ILl != null) {
            int i2 = c3706ILl.f32219ilIlIiI;
            this.f32219ilIlIiI = i2;
            this.f31993LIIiL = i2;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl
    public void iIlL1(L1IIlli.IL1Iii iL1Iii, ILLIi iLLIi) {
        C3706ILl c3706ILl;
        if (iL1Iii.L11LlL(this, iLLIi) && (c3706ILl = this.f32039l1LIiIl) != null) {
            c3706ILl.iI(iL1Iii, iLLIi);
        }
        iL1Iii.mo1483LLlI1(this, iLLIi);
    }

    public void lLIL1(iILLL1 iilll1, IL11L il11l, L11I l11i) {
        iilll1.i1I(this, il11l, l11i);
    }
}
