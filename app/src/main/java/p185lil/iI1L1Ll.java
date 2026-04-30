package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;

/* JADX INFO: renamed from: l丨丨il.iI1L1丨Ll, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iI1L1Ll extends lLIL1 {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public ILL[] f32055LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public int f17892i1i;

    public iI1L1Ll(lLIL1 llil1, lLIL1 llil12) {
        super(llil1.f32219ilIlIiI, llil1.f32218ILiL);
        this.f17939I1l = llil1.f17939I1l;
        lLIL1[] llil1Arr = new lLIL1[5];
        this.f32055LIL = llil1Arr;
        this.f17892i1i = 1;
        llil1Arr[0] = llil1;
        l11(llil12);
    }

    @Override // p185lil.lLIL1, p185lil.iI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append("StringLiteralConcatenation{");
        int i2 = this.f17892i1i;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f32055LIL[i3].mo14032LLil(i, stringBuffer);
            stringBuffer.append("+\n");
        }
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
        return stringBuffer;
    }

    @Override // p185lil.lLIL1, p185lil.iI
    /* JADX INFO: renamed from: Lil丨I丨 */
    public char[] mo14137LilI() {
        return this.f17939I1l;
    }

    @Override // p185lil.lLIL1
    public iI1L1Ll l11(lLIL1 llil1) {
        this.f32218ILiL = llil1.f32218ILiL;
        ILL[] illArr = this.f32055LIL;
        int length = illArr.length;
        if (this.f17892i1i == length) {
            lLIL1[] llil1Arr = new lLIL1[length + 5];
            this.f32055LIL = llil1Arr;
            System.arraycopy(illArr, 0, llil1Arr, 0, length);
        }
        char[] cArr = this.f17939I1l;
        int length2 = cArr.length;
        char[] cArr2 = new char[llil1.f17939I1l.length + length2];
        this.f17939I1l = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, length2);
        char[] cArr3 = llil1.f17939I1l;
        System.arraycopy(cArr3, 0, this.f17939I1l, length2, cArr3.length);
        ILL[] illArr2 = this.f32055LIL;
        int i = this.f17892i1i;
        this.f17892i1i = i + 1;
        illArr2[i] = llil1;
        return this;
    }

    @Override // p185lil.lLIL1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m14781l1(this, c1187il)) {
            int i = this.f17892i1i;
            for (int i2 = 0; i2 < i; i2++) {
                this.f32055LIL[i2].iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1405iil1(this, c1187il);
    }
}
