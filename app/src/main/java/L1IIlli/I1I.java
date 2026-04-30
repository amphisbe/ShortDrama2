package L1IIlli;

import Il1iLLi.LL;
import java.util.Arrays;
import p18811.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil[] f22079IL1Iii = new ILil[25];

    public synchronized ILil IL1Iii(LL ll2) {
        for (int i = 0; i < 25; i++) {
            ILil iLil = this.f22079IL1Iii[i];
            if (iLil == null) {
                ILil iLil2 = new ILil(ll2);
                this.f22079IL1Iii[i] = iLil2;
                iLil2.f989I1IlL = true;
                return iLil2;
            }
            if (!iLil.f989I1IlL) {
                iLil.m1511LllI11(ll2, ll2.f419lilli.m872IiL());
                iLil.f989I1IlL = true;
                return iLil;
            }
        }
        return new ILil(ll2);
    }

    public synchronized ILil ILil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill, IL il2) {
        for (int i = 0; i < 25; i++) {
            ILil iLil = this.f22079IL1Iii[i];
            if (iLil == null) {
                ILil iLil2 = new ILil(ill, il2);
                this.f22079IL1Iii[i] = iLil2;
                iLil2.f989I1IlL = true;
                return iLil2;
            }
            if (!iLil.f989I1IlL) {
                iLil.m1511LllI11(null, il2);
                iLil.f989I1IlL = true;
                return iLil;
            }
        }
        return new ILil(ill, il2);
    }

    public static I1I I1I() {
        return new I1I();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m1345IL() {
        Arrays.fill(this.f22079IL1Iii, (Object) null);
    }
}
