package p185lil;

import Il1iLLi.C1187il;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class iI extends ILL {
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        return iil1il;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public abstract char[] mo14137LilI();

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public abstract Lil mo14138iL11ll(C1187il c1187il);

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public abstract void mo14139iiLL();

    public iI(int i, int i2) {
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append(mo14137LilI());
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        this.f32223LlIILI = mo14138iL11ll(c1187il);
        mo14139iiLL();
        if (this.f32221I1LI11 == null) {
            c1187il.mo559IlL1ll1().IIi1II(this, this.f32223LlIILI);
            this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        }
        return this.f32223LlIILI;
    }
}
