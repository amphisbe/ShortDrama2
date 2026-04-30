package Il1iLLi;

import kotlin.text.Typography;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;

/* JADX INFO: renamed from: Il1iLLi.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class iI1iI extends iIl1il {
    public iI1iI(char[][] cArr, IL il2, LL ll2) {
        super(cArr, il2, ll2);
        this.f18424ILlLl |= 2060;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I丨Ii */
    public char[] mo549IIi() {
        char[] cArr = this.f18396IIiI;
        if (cArr != null) {
            return cArr;
        }
        if (!m638i1i()) {
            return this.f21601LIii1II.mo549IIi();
        }
        char[] cArrM1965lIiI = p046LIIi.ILil.m1965lIiI(mo764lliiI1().mo549IIi(), this.f32434iIL, Typography.dollar);
        this.f18396IIiI = cArrM1965lIiI;
        return cArrM1965lIiI;
    }

    @Override // Il1iLLi.LL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL iiLl() {
        return this.f445ll1111i.iiLl();
    }

    @Override // Il1iLLi.LL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        iI1iI ii1ii = new iI1iI(this);
        ii1ii.f445ll1111i = (LL) lil;
        return ii1ii;
    }

    public iI1iI(iI1iI ii1ii) {
        super(ii1ii);
    }

    @Override // Il1iLLi.LL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public void ILL() {
        if (!m638i1i()) {
            this.f21601LIii1II.ILL();
            return;
        }
        if ((this.f18424ILlLl & 17179869184L) == 0) {
            super.ILL();
            if ((this.f18424ILlLl & 70368744177664L) == 0) {
                AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
                if ((17179869184L & abstractC3741ILlMo764lliiI1.f18424ILlLl) == 0) {
                    abstractC3741ILlMo764lliiI1.ILL();
                }
                if (abstractC3741ILlMo764lliiI1.IL()) {
                    this.f18398iLLILi |= 2097152;
                    this.f18424ILlLl |= abstractC3741ILlMo764lliiI1.f18424ILlLl & 4611686018427387904L;
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨Ii丨I, reason: contains not printable characters */
    public void m724IIiI() {
        if (m638i1i()) {
            if (mo14788llI11I() || LII()) {
                return;
            }
            if (!m638i1i()) {
                ((iI1iI) this.f21601LIii1II).m724IIiI();
                return;
            } else {
                l1(this.f445ll1111i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    @Override // Il1iLLi.LL
    public String toString() {
        if (m14866i11i()) {
            return mo6001();
        }
        return "Member type : " + new String(mo550LIIlL()) + " " + super.toString();
    }
}
