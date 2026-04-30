package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;

/* JADX INFO: renamed from: Il1iLLi.LLi丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LLil extends ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public C3742il f21598I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f403IL;

    @Override // Il1iLLi.ILil
    /* JADX INFO: renamed from: I丨iL */
    public void mo566IiL() {
        if (this.f403IL) {
            C3742il c3742il = this.f21598I1I;
            boolean z = c3742il.f32601iLl;
            c3742il.f32601iLl = true;
            try {
                this.f21567IL1Iii = (AbstractC3741ILl) BinaryTypeBinding.m14714iIlI(this.f21567IL1Iii, c3742il, false);
                this.f21598I1I.f32601iLl = z;
                this.f403IL = false;
            } catch (Throwable th) {
                this.f21598I1I.f32601iLl = z;
                throw th;
            }
        }
    }

    @Override // Il1iLLi.ILil
    /* JADX INFO: renamed from: iI丨LLL1 */
    public iILLL1[] mo567iILLL1() {
        if (this.f21598I1I != null) {
            if (this.f403IL) {
                mo566IiL();
            }
            int length = this.f21568ILil.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                iILLL1 iilll1 = this.f21568ILil[length];
                I1L11L[] i1l11lArrMo632LlLiLL = this.f21567IL1Iii.mo632LlLiLL(iilll1.ILil());
                if (i1l11lArrMo632LlLiLL != null && i1l11lArrMo632LlLiLL.length == 1) {
                    iilll1.Ilil(i1l11lArrMo632LlLiLL[0]);
                }
                Object objI1I = iilll1.I1I();
                C3742il c3742il = this.f21598I1I;
                boolean z = c3742il.f32601iLl;
                c3742il.f32601iLl = true;
                try {
                    if (objI1I instanceof IlL1ll1) {
                        iilll1.m14894lLi1LL(((IlL1ll1) objI1I).m838ili(c3742il, false));
                    } else if (objI1I instanceof Object[]) {
                        Object[] objArr = (Object[]) objI1I;
                        for (int i = 0; i < objArr.length; i++) {
                            Object obj = objArr[i];
                            if (obj instanceof IlL1ll1) {
                                objArr[i] = ((IlL1ll1) obj).m838ili(this.f21598I1I, false);
                            }
                        }
                    }
                    this.f21598I1I.f32601iLl = z;
                } catch (Throwable th) {
                    this.f21598I1I.f32601iLl = z;
                    throw th;
                }
            }
            this.f21598I1I = null;
        }
        return this.f21568ILil;
    }

    public LLil(AbstractC3741ILl abstractC3741ILl, iILLL1[] iilll1Arr, C3742il c3742il) {
        super(abstractC3741ILl, iilll1Arr);
        this.f403IL = true;
        this.f21598I1I = c3742il;
    }

    @Override // Il1iLLi.ILil
    /* JADX INFO: renamed from: l丨Li1LL */
    public AbstractC3741ILl mo568lLi1LL() {
        mo566IiL();
        return this.f21567IL1Iii;
    }
}
