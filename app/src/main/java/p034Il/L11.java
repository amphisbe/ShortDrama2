package p034Il;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.utils.Logger;
import io.adjoe.core.net.k0;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.C3402ILl;
import io.adjoe.sdk.internal.I11L;
import io.adjoe.sdk.internal.I11li1;
import io.adjoe.sdk.internal.lLi1LL;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p139il1Li.L111;
import p139il1Li.LL1IL;
import p139il1Li.l;

/* JADX INFO: renamed from: I丨l.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class L11 {

    /* JADX INFO: renamed from: I丨l.L11丨$IL1Iii */
    public class IL1Iii implements AppOpsManager.OnOpChangedListener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Context f21933I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ PendingIntent f21934IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ I11li1 f21935ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ AppOpsManager f785IL;

        public IL1Iii(PendingIntent pendingIntent, I11li1 i11li1, Context context, AppOpsManager appOpsManager) {
            this.f21934IL1Iii = pendingIntent;
            this.f21935ILil = i11li1;
            this.f21933I1I = context;
            this.f785IL = appOpsManager;
        }

        public final Unit ILil(I11li1 i11li1, Context context, String str, AppOpsManager appOpsManager) {
            if (i11li1 != null) {
                Intrinsics.checkNotNullParameter("usage_permission_callback_called", "name");
                i11li1.ILil(context, new LL1IL("usage_permission_callback_called", k0.a));
            }
            if (!"android:get_usage_stats".equals(str) || !I11L.m10830i11LL(context)) {
                return null;
            }
            if (i11li1 != null) {
                Intrinsics.checkNotNullParameter("usage_permission_accepted", "name");
                i11li1.ILil(context, new LL1IL("usage_permission_accepted", k0.a));
            }
            L11.I1I(L11.this, context);
            appOpsManager.stopWatchingMode(this);
            return null;
        }

        @Override // android.app.AppOpsManager.OnOpChangedListener
        public final void onOpChanged(final String str, String str2) {
            try {
                this.f21934IL1Iii.send();
            } catch (PendingIntent.CanceledException e) {
                StringBuilder sbIL1Iii = L111.IL1Iii("PendingIntent.CanceledException ");
                sbIL1Iii.append(e.getMessage());
                iIlL1.m1229iILLL1(Playtime.TAG, sbIL1Iii.toString());
            }
            final I11li1 i11li1 = this.f21935ILil;
            final Context context = this.f21933I1I;
            final AppOpsManager appOpsManager = this.f785IL;
            l.Ilil(new Function0() { // from class: I丨l.丨丨丨丨
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f924ill.ILil(i11li1, context, str, appOpsManager);
                }
            });
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ Unit m1184iILLL1(Context context) {
        try {
            I11L.m10820l1IIi1(context, null);
        } catch (Exception e) {
            StringBuilder sbIL1Iii = L111.IL1Iii("execPermissionAllowedRequest exception ");
            sbIL1Iii.append(e.getMessage());
            iIlL1.m1228L11I(Playtime.TAG, sbIL1Iii.toString());
        }
        return null;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m1185lLi1LL(final Context context) {
        l.I1I(new Function0() { // from class: I丨l.il丨l丨
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return L11.m1184iILLL1(context);
            }
        });
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1186IL(Activity activity) {
        I11li1 i11li1Ilil;
        Context applicationContext = activity.getApplicationContext();
        if (I11L.m10830i11LL(applicationContext)) {
            return;
        }
        try {
            i11li1Ilil = C3402ILl.Ilil();
        } catch (Exception e) {
            StringBuilder sbIL1Iii = L111.IL1Iii("Unable to get EventManager: ");
            sbIL1Iii.append(e.getMessage());
            iIlL1.m1228L11I(Playtime.TAG, sbIL1Iii.toString());
            i11li1Ilil = null;
        }
        final AppOpsManager appOpsManager = (AppOpsManager) applicationContext.getSystemService("appops");
        Intent intent = activity.getIntent();
        intent.putExtra(ShareConstants.FEED_SOURCE_PARAM, "usage_screen");
        intent.addFlags(335544320);
        final IL1Iii iL1Iii = new IL1Iii(PendingIntent.getActivity(applicationContext, 0, intent, 201326592), i11li1Ilil, applicationContext, appOpsManager);
        appOpsManager.startWatchingMode("android:get_usage_stats", applicationContext.getPackageName(), iL1Iii);
        if (i11li1Ilil != null) {
            Intrinsics.checkNotNullParameter("usage_permission_callback_watch_started", "name");
            i11li1Ilil.ILil(applicationContext, new LL1IL("usage_permission_callback_watch_started", k0.a));
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: I丨l.LI丨丨l丨l
            @Override // java.lang.Runnable
            public final void run() {
                appOpsManager.stopWatchingMode(iL1Iii);
            }
        }, 30000L);
        Intent intent2 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        if (Build.VERSION.SDK_INT >= 29) {
            intent2.setData(Uri.fromParts("package", applicationContext.getPackageName(), null));
        }
        try {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent2);
        } catch (Throwable th) {
            try {
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
                iIlL1.m1231il(Playtime.TAG, "Usage Permission Redirect Failed With PackageName", th);
            } catch (Throwable unused) {
                Intent intent3 = new Intent();
                intent3.setComponent(new ComponentName("com.android.settings", "com.android.settings.SubSettings"));
                try {
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent3);
                } catch (Throwable unused2) {
                    Intent intent4 = new Intent();
                    intent4.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$SecuritySettingsActivity"));
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent4);
                }
            }
        }
    }

    public static void I1I(L11 l112, Context context) {
        l112.getClass();
        m1185lLi1LL(context);
        lLi1LL.f30650IL1Iii.IL1Iii(context);
    }
}
