package LI1;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.splitinstall.zzo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p037IiILI.L11;
import p037IiILI.LlIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iIi1 extends L11 {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static iIi1 f1242il;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final ILL f1243IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Set f1244L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Handler f1245iILLL1;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final synchronized void m1821IiL(I1I i1i) {
        try {
            Iterator it = new LinkedHashSet(this.f1244L11I).iterator();
            while (it.hasNext()) {
                ((IL) it.next()).onStateUpdate(i1i);
            }
            super.I1I(i1i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public iIi1(Context context, ILL ill) {
        super(new LlIl("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.f1245iILLL1 = new Handler(Looper.getMainLooper());
        this.f1244L11I = new LinkedHashSet();
        this.f1243IiL = ill;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static synchronized iIi1 m1820lLi1LL(Context context) {
        try {
            if (f1242il == null) {
                f1242il = new iIi1(context, zzo.INSTANCE);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1242il;
    }

    @Override // p037IiILI.L11
    public final void IL1Iii(Context context, Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        I1I i1iM1806lIiI = I1I.m1806lIiI(bundleExtra);
        this.f21994IL1Iii.IL1Iii("ListenerRegistryBroadcastReceiver.onReceive: %s", i1iM1806lIiI);
        Ll1 ll1Zza = this.f1243IiL.zza();
        if (i1iM1806lIiI.mo1808IiL() != 3 || ll1Zza == null) {
            m1821IiL(i1iM1806lIiI);
        } else {
            ll1Zza.IL1Iii(i1iM1806lIiI.mo1809Ll1(), new llL1ii(this, i1iM1806lIiI, intent, context));
        }
    }
}
