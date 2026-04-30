package liIi;

import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.firebase.messaging.I1I;
import com.smartdigimkt.v0.k;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: liIi.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final AtomicInteger f31227IL1Iii = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: renamed from: liIi.I丨iL$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f31228I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final NotificationCompat.Builder f31229IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f31230ILil;

        public IL1Iii(NotificationCompat.Builder builder, String str, int i) {
            this.f31229IL1Iii = builder;
            this.f31230ILil = str;
            this.f31228I1I = i;
        }
    }

    public static String ILL(Context context, String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str) && notificationManager.getNotificationChannel(str) != null) {
                return str;
            }
            String string = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (!TextUtils.isEmpty(string) && notificationManager.getNotificationChannel(string) != null) {
                return string;
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                notificationManager.createNotificationChannel(androidx.browser.trusted.IiL.IL1Iii("fcm_fallback_notification_channel", identifier == 0 ? "Misc" : context.getString(identifier), 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static String Lil(I1I i1i) {
        String strLlLI1 = i1i.LlLI1("gcm.n.tag");
        if (!TextUtils.isEmpty(strLlLI1)) {
            return strLlLI1;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    public static boolean LlLI1(Resources resources, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            return !iILLL1.IL1Iii(resources.getDrawable(i, null));
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m13095Ll1(int i) {
        return i | 67108864;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m13096L11I(I1I i1i) {
        boolean zIL1Iii = i1i.IL1Iii("gcm.n.default_sound");
        ?? r0 = zIL1Iii;
        if (i1i.IL1Iii("gcm.n.default_vibrate_timings")) {
            r0 = (zIL1Iii ? 1 : 0) | 2;
        }
        return i1i.IL1Iii("gcm.n.default_light_settings") ? r0 | 4 : r0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m13097iILLL1() {
        return f31227IL1Iii.incrementAndGet();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m13099llL1ii(I1I i1i) {
        return i1i.IL1Iii("google.c.a.e");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Intent m13100lLi1LL(String str, I1I i1i, PackageManager packageManager) {
        String strLlLI1 = i1i.LlLI1("gcm.n.click_action");
        if (!TextUtils.isEmpty(strLlLI1)) {
            Intent intent = new Intent(strLlLI1);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriM6800lLi1LL = i1i.m6800lLi1LL();
        if (uriM6800lLi1LL == null) {
            return packageManager.getLaunchIntentForPackage(str);
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setPackage(str);
        intent2.setData(uriM6800lLi1LL);
        return intent2;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Bundle m13101il(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    return bundle;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.toString();
        }
        return Bundle.EMPTY;
    }

    public static PendingIntent I1I(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, m13097iILLL1(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra(CloudMessagingReceiver.IntentKeys.WRAPPED_INTENT, intent), m13095Ll1(1073741824));
    }

    public static PendingIntent IL1Iii(Context context, I1I i1i, String str, PackageManager packageManager) {
        Intent intentM13100lLi1LL = m13100lLi1LL(str, i1i, packageManager);
        if (intentM13100lLi1LL == null) {
            return null;
        }
        intentM13100lLi1LL.addFlags(67108864);
        intentM13100lLi1LL.putExtras(i1i.m6802l());
        if (m13099llL1ii(i1i)) {
            intentM13100lLi1LL.putExtra("gcm.n.analytics_data", i1i.llliI());
        }
        return PendingIntent.getActivity(context, m13097iILLL1(), intentM13100lLi1LL, m13095Ll1(1073741824));
    }

    public static PendingIntent ILil(Context context, Context context2, I1I i1i) {
        if (!m13099llL1ii(i1i)) {
            return null;
        }
        return I1I(context, context2, new Intent(CloudMessagingReceiver.IntentActionKeys.NOTIFICATION_DISMISS).putExtras(i1i.llliI()));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Uri m13092ILl(String str, I1I i1i, Resources resources) {
        String strLil = i1i.Lil();
        if (TextUtils.isEmpty(strLil)) {
            return null;
        }
        if (!"default".equals(strLil) && resources.getIdentifier(strLil, "raw", str) != 0) {
            return Uri.parse("android.resource://" + str + "/raw/" + strLil);
        }
        return RingtoneManager.getDefaultUri(2);
    }

    public static IL1Iii Ilil(Context context, I1I i1i) {
        Bundle bundleM13101il = m13101il(context.getPackageManager(), context.getPackageName());
        return m13093IL(context, context, i1i, ILL(context, i1i.ILL(), bundleM13101il), bundleM13101il);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL1Iii m13093IL(Context context, Context context2, I1I i1i, String str, Bundle bundle) {
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context2, str);
        String strM6792ILl = i1i.m6792ILl(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strM6792ILl)) {
            builder.setContentTitle(strM6792ILl);
        }
        String strM6792ILl2 = i1i.m6792ILl(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strM6792ILl2)) {
            builder.setContentText(strM6792ILl2);
            builder.setStyle(new NotificationCompat.BigTextStyle().bigText(strM6792ILl2));
        }
        builder.setSmallIcon(m13098lIiI(packageManager, resources, packageName, i1i.LlLI1("gcm.n.icon"), bundle));
        Uri uriM13092ILl = m13092ILl(packageName, i1i, resources);
        if (uriM13092ILl != null) {
            builder.setSound(uriM13092ILl);
        }
        builder.setContentIntent(IL1Iii(context, i1i, packageName, packageManager));
        PendingIntent pendingIntentILil = ILil(context, context2, i1i);
        if (pendingIntentILil != null) {
            builder.setDeleteIntent(pendingIntentILil);
        }
        Integer numM13094IiL = m13094IiL(context2, i1i.LlLI1("gcm.n.color"), bundle);
        if (numM13094IiL != null) {
            builder.setColor(numM13094IiL.intValue());
        }
        builder.setAutoCancel(!i1i.IL1Iii("gcm.n.sticky"));
        builder.setLocalOnly(i1i.IL1Iii("gcm.n.local_only"));
        String strLlLI1 = i1i.LlLI1("gcm.n.ticker");
        if (strLlLI1 != null) {
            builder.setTicker(strLlLI1);
        }
        Integer numM6797lIiI = i1i.m6797lIiI();
        if (numM6797lIiI != null) {
            builder.setPriority(numM6797lIiI.intValue());
        }
        Integer numM6798lIlii = i1i.m6798lIlii();
        if (numM6798lIlii != null) {
            builder.setVisibility(numM6798lIlii.intValue());
        }
        Integer numM6794Ll1 = i1i.m6794Ll1();
        if (numM6794Ll1 != null) {
            builder.setNumber(numM6794Ll1.intValue());
        }
        Long lM6801il = i1i.m6801il("gcm.n.event_time");
        if (lM6801il != null) {
            builder.setShowWhen(true);
            builder.setWhen(lM6801il.longValue());
        }
        long[] jArrM6799llL1ii = i1i.m6799llL1ii();
        if (jArrM6799llL1ii != null) {
            builder.setVibrate(jArrM6799llL1ii);
        }
        int[] iArrIlil = i1i.Ilil();
        if (iArrIlil != null) {
            builder.setLights(iArrIlil[0], iArrIlil[1], iArrIlil[2]);
        }
        builder.setDefaults(m13096L11I(i1i));
        return new IL1Iii(builder, Lil(i1i), 0);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Integer m13094IiL(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
            }
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i != 0) {
            try {
                return Integer.valueOf(ContextCompat.getColor(context, i));
            } catch (Resources.NotFoundException unused2) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m13098lIiI(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, k.d, str);
            if (identifier != 0 && LlLI1(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && LlLI1(resources, identifier2)) {
                return identifier2;
            }
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i == 0 || !LlLI1(resources, i)) {
            try {
                i = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e) {
                e.toString();
            }
        }
        if (i == 0 || !LlLI1(resources, i)) {
            return R.drawable.sym_def_app_icon;
        }
        return i;
    }
}
