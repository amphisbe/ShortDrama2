package iiiL;

import ili.lLi1LL;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.L11I;
import org.greenrobot.eclipse.jdt.internal.core.lIiI;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;

/* JADX INFO: renamed from: iiiL.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class AbstractC3375ILl extends LLL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f30207ILL;

    @Override // iiiL.LLL
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo10351IiL() {
        return true;
    }

    @Override // iiiL.LLL
    public lLi1LL Lil() {
        return null;
    }

    @Override // iiiL.LLL
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean mo10352llL1ii() {
        return !this.f30207ILL;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m10353l(L11I l11i, boolean z) throws Throwable {
        lIlii lilii = l11i.f32709IL1Iii;
        lilii.ii1();
        if (this.f30207ILL) {
            if (m10375lIlii()) {
                iI1Lll.Lil.I1I();
                throw null;
            }
            lilii.L1iI1();
            throw null;
        }
        lIiI liiiM15020LLlI1 = JavaModelManager.m15020LLlI1();
        C1058 c1058 = new C1058(m10371ILl());
        int iM15104IL = l11i.m15104IL(c1058, true);
        if ((iM15104IL & 1) != 0) {
            m10374iILLL1(c1058);
            liiiM15020LLlI1.f18763ILl = true;
            l11i.m15105lLi1LL();
            liiiM15020LLlI1.ILil(lilii);
        }
        if ((iM15104IL & 2) != 0) {
            lilii.L1iI1();
            throw null;
        }
        if ((iM15104IL & 4) != 0) {
            liiiM15020LLlI1.I1I(lilii, l11i.f18743IL);
        }
    }
}
