package lLL;

import Il1iLLi.C1187il;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;

/* JADX INFO: renamed from: lLL.LI11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3656LI11 extends l1Lll {

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public iIl1il[] f31125LLl;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public iIl1il f31126Ll;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public int f16946lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public Lil[] f16947ILlLl;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public IL1Iii[] f16948II;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m12940ILLIi(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        for (int i = 0; i < this.f16946lilIL; i++) {
            i11ll.ILil(this.f16947ILlLl[i], this.f16948II[i], this.f31125LLl[i], c1187il);
        }
    }

    @Override // lLL.l1Lll, lLL.i11LL
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public i11LL mo12942il() {
        return this;
    }

    public C3656LI11(i11LL i11ll, IL1Iii iL1Iii, iIl1il iil1il, i11LL i11ll2, C1187il c1187il) {
        super(i11ll, iL1Iii, I1I.f32401LIIiL, i11ll2, c1187il, iIl1il.f31127ILil);
        this.f16947ILlLl = new Lil[5];
        this.f16948II = new IL1Iii[5];
        this.f31125LLl = new iIl1il[5];
        this.f31126Ll = iil1il;
    }

    @Override // lLL.l1Lll
    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void mo12939I1L11L(AbstractC3741ILl abstractC3741ILl, UnconditionalFlowInfo unconditionalFlowInfo, Lil lil, Lil lil2, IL1Iii iL1Iii, boolean z) {
        Lil[] lilArr = this.f16947ILlLl;
        int length = lilArr.length;
        if (this.f16946lilIL == length) {
            int i = length * 2;
            Lil[] lilArr2 = new Lil[i];
            this.f16947ILlLl = lilArr2;
            System.arraycopy(lilArr, 0, lilArr2, 0, length);
            IL1Iii[] iL1IiiArr = this.f16948II;
            IL1Iii[] iL1IiiArr2 = new IL1Iii[i];
            this.f16948II = iL1IiiArr2;
            System.arraycopy(iL1IiiArr, 0, iL1IiiArr2, 0, length);
            iIl1il[] iil1ilArr = this.f31125LLl;
            iIl1il[] iil1ilArr2 = new iIl1il[i];
            this.f31125LLl = iil1ilArr2;
            System.arraycopy(iil1ilArr, 0, iil1ilArr2, 0, length);
        }
        Lil[] lilArr3 = this.f16947ILlLl;
        int i2 = this.f16946lilIL;
        lilArr3[i2] = lil;
        this.f16948II[i2] = iL1Iii;
        iIl1il[] iil1ilArr3 = this.f31125LLl;
        this.f16946lilIL = i2 + 1;
        iil1ilArr3[i2] = unconditionalFlowInfo.mo12961L11I();
    }

    @Override // lLL.l1Lll, lLL.i11LL
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public String mo12941lIlii() {
        StringBuffer stringBuffer = new StringBuffer("Initialization flow context");
        for (int i = 0; i < this.f16946lilIL; i++) {
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
            stringBuffer.append(this.f16947ILlLl[i].iIi1());
            stringBuffer.append('-');
            stringBuffer.append(this.f31125LLl[i].toString());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        return stringBuffer.toString();
    }
}
