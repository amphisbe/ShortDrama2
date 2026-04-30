package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: l丨丨il.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class C3717LLlI1 extends lLIL1 {
    public C3717LLlI1(lLIL1 llil1, iIi1 iii1) {
        super(llil1.f17939I1l, llil1.f32219ilIlIiI, llil1.f32218ILiL, llil1.f17940iI1II);
        mo14184iIli1(iii1);
    }

    @Override // p185lil.lLIL1
    public C3717LLlI1 IliI(lLIL1 llil1) {
        char[] cArr = this.f17939I1l;
        int length = cArr.length;
        char[] cArr2 = new char[llil1.f17939I1l.length + length];
        this.f17939I1l = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        char[] cArr3 = llil1.f17939I1l;
        System.arraycopy(cArr3, 0, this.f17939I1l, length, cArr3.length);
        this.f32218ILiL = llil1.f32218ILiL;
        return this;
    }

    @Override // p185lil.lLIL1, p185lil.iI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append("ExtendedStringLiteral{");
        stringBuffer.append(this.f17939I1l);
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
        return stringBuffer;
    }

    @Override // p185lil.lLIL1
    /* JADX INFO: renamed from: 丨iIli1 */
    public C3717LLlI1 mo14184iIli1(iIi1 iii1) {
        char[] cArr = this.f17939I1l;
        int length = cArr.length;
        char[] cArr2 = new char[length + 1];
        this.f17939I1l = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        this.f17939I1l[length] = iii1.f17895iI1II;
        this.f32218ILiL = iii1.f32218ILiL;
        return this;
    }

    public C3717LLlI1(lLIL1 llil1, lLIL1 llil12) {
        super(llil1.f17939I1l, llil1.f32219ilIlIiI, llil1.f32218ILiL, llil1.f17940iI1II);
        IliI(llil12);
    }

    @Override // p185lil.lLIL1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1381Lii1ii(this, c1187il);
        iL1Iii.m1472l(this, c1187il);
    }
}
