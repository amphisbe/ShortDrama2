package p272IiI1l;

import p165lil.L1l;
import p165lil.LlLLL;
import p165lil.li11;
import p165lil.llI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f34019I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL f34020IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f34021ILil;

    public class IL1Iii extends IL {
        public IL1Iii(String str) {
            super(str);
        }

        @Override // p272IiI1l.IL
        /* JADX INFO: renamed from: 丨丨l丨1L */
        public L1l mo1684l1L(llI lli2) {
            return li11.f17220lLi1LL;
        }
    }

    public iIlLiL(boolean z) {
        this(z, true);
    }

    public iIlLiL(boolean z, boolean z2) {
        this.f34019I1I = z2;
        IL iL1Iii = new IL1Iii("Queue-Head");
        this.f34020IL1Iii = iL1Iii;
        iL1Iii.m17072IiIi(iL1Iii);
        iL1Iii.Li(iL1Iii);
        this.f34021ILil = z;
    }

    public boolean I1I() {
        return this.f34020IL1Iii.Ll1() == this.f34020IL1Iii;
    }

    public final boolean IL1Iii(IL il2, IL il3) {
        if (il3 == this.f34020IL1Iii) {
            return false;
        }
        if (il2.m17078llI11I() > 0 && il2.m17078llI11I() < il3.m17078llI11I()) {
            return true;
        }
        if (!this.f34019I1I || il3.compareTo(il2) < 0) {
            return this.f34021ILil || !il2.m17068iLI(il3);
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL m17086IL() {
        IL ilLIiiILi = this.f34020IL1Iii.LIiiILi();
        IL il2 = this.f34020IL1Iii;
        if (ilLIiiILi == il2) {
            return null;
        }
        return il2.LIiiILi();
    }

    public void ILil(IL il2) {
        boolean z;
        boolean z2 = false;
        if (il2.Ll1() == null) {
            z = true;
        } else {
            z = false;
        }
        LlLLL.Ilil(z);
        if (il2.LIiiILi() == null) {
            z2 = true;
        }
        LlLLL.Ilil(z2);
        IL ilLl1 = this.f34020IL1Iii.Ll1();
        while (IL1Iii(il2, ilLl1)) {
            ilLl1 = ilLl1.Ll1();
        }
        IL ilLIiiILi = ilLl1.LIiiILi();
        il2.m17072IiIi(ilLl1);
        il2.Li(ilLIiiILi);
        ilLIiiILi.m17072IiIi(il2);
        ilLl1.Li(il2);
    }

    public void Ilil(IL il2) {
        il2.lIlIl();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m17087lLi1LL(IL il2) {
        Ilil(il2);
        ILil(il2);
    }
}
