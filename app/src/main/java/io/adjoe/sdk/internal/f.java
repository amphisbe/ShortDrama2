package io.adjoe.sdk.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.thinkup.core.common.n.mo;
import io.adjoe.core.net.k0;
import io.adjoe.core.net.x;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.f;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;
import p034Il.AbstractC1215lL;
import p034Il.IillIi;
import p034Il.L1li1;
import p034Il.iIlL1;
import p034Il.iliiL;
import p034Il.lliiI1;
import p139il1Li.L111;
import p139il1Li.l;
import p139il1Li.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class f extends BroadcastReceiver {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f30604IL1Iii = new ConcurrentLinkedQueue();

    public class IL1Iii extends iliiL {
        @Override // p034Il.iliiL
        public final void IL1Iii(x xVar) {
            super.IL1Iii(xVar);
            throw null;
        }

        @Override // p034Il.iliiL
        /* JADX INFO: renamed from: I丨L */
        public final void mo1182IL(JSONObject jSONObject) {
            super.mo1182IL(jSONObject);
            f.m10881lLi1LL();
        }
    }

    public static Unit I1I(Context context, String str) {
        L1li1 l1li1M10900llL1ii = C3403lIII.f30629ILil.IL1Iii(context).m10900llL1ii(str);
        if (l1li1M10900llL1ii == null || l1li1M10900llL1ii.m1195l1IIi1()) {
            return null;
        }
        m10880iILLL1(context);
        return null;
    }

    public static void Ilil(Context context) {
        ConcurrentLinkedQueue concurrentLinkedQueue = f30604IL1Iii;
        concurrentLinkedQueue.add(context);
        if (concurrentLinkedQueue.size() > 1) {
            return;
        }
        m10878IiL(context);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m10878IiL(Context context) {
        if (context == null) {
            m10881lLi1LL();
            return;
        }
        Collection<L1li1> collectionM10904l = C3403lIII.f30629ILil.IL1Iii(context).m10904l();
        if (collectionM10904l.isEmpty()) {
            m10881lLi1LL();
            return;
        }
        Map mapIlil = new IillIi().Ilil(context);
        boolean z = false;
        for (L1li1 l1li1 : collectionM10904l) {
            if (AbstractC1215lL.m1245iILLL1(l1li1.m1196lIiI())) {
                HashMap map = (HashMap) mapIlil;
                if (map.containsKey(l1li1.m12061())) {
                    lliiI1 lliii1 = (lliiI1) map.get(l1li1.m12061());
                    if (!l1li1.m1195l1IIi1() || (lliii1 != null && lliii1.m1237lLi1LL() != 0 && l1li1.iIlLiL() != lliii1.m1237lLi1LL())) {
                        iIlL1.ILil(lLi1LL.IL1Iii(L111.IL1Iii("Installed app "), l1li1.m12061(), mo.ono));
                        iIlL1.I1I(Playtime.TAG, lLi1LL.IL1Iii(new StringBuilder(), l1li1.m12061(), " is partner app."));
                        try {
                            HashMap map2 = new HashMap();
                            map2.put("AppID", l1li1.m12061());
                            map2.put("ClickUUID", l1li1.m1196lIiI());
                            map2.put("ViewUUID", l1li1.m1204());
                            try {
                                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(l1li1.m12061(), 0);
                                map2.put("InstalledAt", I11L.m10822lIiI(packageInfo.firstInstallTime));
                                map2.put("AppUpdatedAt", I11L.m10822lIiI(packageInfo.lastUpdateTime));
                            } catch (PackageManager.NameNotFoundException unused) {
                                iIlL1.ILL(Playtime.TAG, "Cannot get the first install and last update time of " + l1li1.m12061() + " because of Android 11 restrictions.");
                            }
                            C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL("app_installed", k0.c, map2, new HashMap(), null));
                        } catch (Exception e) {
                            iIlL1.m1230lLi1LL("Pokemon", e);
                        }
                        z = true;
                    }
                }
            }
        }
        if (!z) {
            m10881lLi1LL();
            return;
        }
        try {
            C3402ILl.f30577IL1Iii.m10856IL().m10926lIiI(context, ((HashMap) mapIlil).values(), new IL1Iii());
        } catch (Exception unused2) {
            m10881lLi1LL();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m10880iILLL1(final Context context) {
        p139il1Li.iIlLiL.f30838IL1Iii.IL1Iii().execute(new Runnable() { // from class: I丨l.L11丨丨丨1
            @Override // java.lang.Runnable
            public final void run() {
                f.m10879L11I(context);
            }
        });
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m10881lLi1LL() {
        ConcurrentLinkedQueue concurrentLinkedQueue = f30604IL1Iii;
        concurrentLinkedQueue.remove();
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        m10878IiL((Context) concurrentLinkedQueue.peek());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ void m10879L11I(Context context) {
        try {
            Ilil(context);
        } catch (Exception e) {
            iIlL1.m1231il(Playtime.TAG, "Exception while handling installed apps from Intent Receiver", e);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, Intent intent) {
        Uri data;
        try {
            String action = intent.getAction();
            if (action != null && action.equals("android.intent.action.PACKAGE_ADDED") && (data = intent.getData()) != null) {
                final String schemeSpecificPart = data.getSchemeSpecificPart();
                iIlL1.I1I(Playtime.TAG, "Package " + schemeSpecificPart + " installed. Checking if partner app...");
                l.I1I(new Function0() { // from class: I丨l.LL1IL
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return f.I1I(context, schemeSpecificPart);
                    }
                });
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }
}
