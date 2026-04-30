package p037IiILI;

import I1i1LL1.iILLL1;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: I丨丨iILI.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class L11 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Context f21993I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LlIl f21994IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IntentFilter f21995ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Set f931IL = new HashSet();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public C0031 f21996Ilil = null;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public volatile boolean f932lLi1LL = false;

    public final synchronized void I1I(Object obj) {
        Iterator it = new HashSet(this.f931IL).iterator();
        while (it.hasNext()) {
            ((iILLL1) it.next()).onStateUpdate(obj);
        }
    }

    public abstract void IL1Iii(Context context, Intent intent);

    public final synchronized void ILil(boolean z) {
        this.f932lLi1LL = true;
        m1257IL();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1257IL() {
        C0031 c0031;
        if ((this.f932lLi1LL || !this.f931IL.isEmpty()) && this.f21996Ilil == null) {
            C0031 c00312 = new C0031(this, null);
            this.f21996Ilil = c00312;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f21993I1I.registerReceiver(c00312, this.f21995ILil, 2);
            } else {
                this.f21993I1I.registerReceiver(c00312, this.f21995ILil);
            }
        }
        if (this.f932lLi1LL || !this.f931IL.isEmpty() || (c0031 = this.f21996Ilil) == null) {
            return;
        }
        this.f21993I1I.unregisterReceiver(c0031);
        this.f21996Ilil = null;
    }

    public L11(LlIl llIl2, IntentFilter intentFilter, Context context) {
        this.f21994IL1Iii = llIl2;
        this.f21995ILil = intentFilter;
        this.f21993I1I = AbstractC1223LLlI1.IL1Iii(context);
    }
}
