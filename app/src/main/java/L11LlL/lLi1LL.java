package L11LlL;

import android.os.Bundle;
import java.util.Locale;
import lILi1lLl.iILLL1;
import lLi.lIlii;

/* JADX INFO: renamed from: L11LlL.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL implements lIlii.ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public LLI.ILil f22023IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public LLI.ILil f22024ILil;

    public static void ILil(LLI.ILil iLil, String str, Bundle bundle) {
        if (iLil == null) {
            return;
        }
        iLil.onEvent(str, bundle);
    }

    public final void I1I(String str, Bundle bundle) {
        ILil("clx".equals(bundle.getString("_o")) ? this.f22023IL1Iii : this.f22024ILil, str, bundle);
    }

    public void Ilil(LLI.ILil iLil) {
        this.f22023IL1Iii = iLil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m1281IL(LLI.ILil iLil) {
        this.f22024ILil = iLil;
    }

    @Override // lLi.lIlii.ILil
    public void IL1Iii(int i, Bundle bundle) {
        String string;
        iILLL1.m12885lLi1LL().m12889L11I(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle != null && (string = bundle.getString("name")) != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            I1I(string, bundle2);
        }
    }
}
