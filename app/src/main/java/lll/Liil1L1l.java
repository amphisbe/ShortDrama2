package lLL;

import Il1iLLi.C1187il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import p046LIIi.ILil;
import p178lLIL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Liil1L1l extends iI1LI {

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public char[] f16950i1i;

    public Liil1L1l(i11LL i11ll, IL1Iii iL1Iii, char[] cArr, I1I i1i, C1187il c1187il) {
        super(i11ll, iL1Iii, i1i, false, true);
        this.f16950i1i = cArr;
        m12946LlIl(c1187il);
    }

    @Override // lLL.iI1LI, lLL.i11LL
    /* JADX INFO: renamed from: lI丨lii */
    public String mo12941lIlii() {
        return "Label flow context [label:" + String.valueOf(this.f16950i1i) + "]";
    }

    @Override // lLL.i11LL
    public char[] llliI() {
        return this.f16950i1i;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m12946LlIl(C1187il c1187il) {
        for (i11LL i11llM13008Ll1 = m13008Ll1(); i11llM13008Ll1 != null; i11llM13008Ll1 = i11llM13008Ll1.m13008Ll1()) {
            char[] cArrLlliI = i11llM13008Ll1.llliI();
            if (cArrLlliI != null && ILil.I11li1(cArrLlliI, this.f16950i1i)) {
                c1187il.mo559IlL1ll1().m16085lIII(this.f16950i1i, this.f31154ilIlIiI);
            }
        }
    }
}
