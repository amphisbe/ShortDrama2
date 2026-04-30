package p034Il;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.media3.common.C;
import io.adjoe.core.net.k0;
import io.adjoe.sdk.R$drawable;
import io.adjoe.sdk.R$string;
import io.adjoe.sdk.internal.C3402ILl;
import io.adjoe.sdk.internal.C3403lIII;
import io.adjoe.sdk.internal.NotificationBroadcastReceiver;
import io.adjoe.sdk.internal.llI;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import p139il1Li.LL1IL;

/* JADX INFO: renamed from: I丨l.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IIi {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final AtomicBoolean f21931IL1Iii = new AtomicBoolean();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String f21932ILil = IIi.class.getSimpleName();

    public static void ILil(Context context) {
        if (context == null || f21931IL1Iii.getAndSet(true)) {
            return;
        }
        Collection<L1li1> collectionValues = C3403lIII.f30629ILil.IL1Iii(context).m10895LlLLL().values();
        if (!((Boolean) llI.f30634ILil.IL1Iii(context).m10913IL("config_EnableEngageNotification", Boolean.class, Boolean.FALSE)).booleanValue()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                m1183IL(context, ((L1li1) it.next()).m12061());
            }
            return;
        }
        for (L1li1 l1li1 : collectionValues) {
            if (l1li1.llI()) {
                if (l1li1.llliI() == null) {
                    iIlL1.m1231il(f21932ILil, "Partner App name is null. This is used in user notification.", new Exception("Partner App name is null"));
                }
                m1183IL(context, l1li1.m12061());
            } else {
                if (l1li1.m1195l1IIi1() && Ilil(context, l1li1.m12061()) <= 0) {
                    try {
                        String strM12061 = l1li1.m12061();
                        String str = (String) llI.f30634ILil.IL1Iii(context).m10913IL("config_Currency", String.class, "rewards");
                        String strLlliI = l1li1.llliI();
                        String string = context.getResources().getString(R$string.adjoe_sdk_engagement_notification_title, str);
                        String string2 = context.getResources().getString(R$string.adjoe_sdk_engagement_notification_text, strLlliI);
                        Bitmap bitmapILil = llliI.ILil(context, strM12061);
                        iI1L1Ll.IL1Iii(context);
                        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "playtime_default");
                        builder.setContentTitle(string);
                        builder.setContentText(string2);
                        builder.setTicker(string2);
                        builder.setSmallIcon(R$drawable.adjoe_sdk_ic_games);
                        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context.getResources(), bitmapILil);
                        roundedBitmapDrawableCreate.setCircular(true);
                        builder.setLargeIcon(llliI.I1I(roundedBitmapDrawableCreate));
                        builder.setPriority(2);
                        builder.setOngoing(true);
                        builder.setAutoCancel(true);
                        Intent intent = new Intent(context, (Class<?>) NotificationBroadcastReceiver.class);
                        intent.putExtra("adjoe_action", "open_app");
                        intent.putExtra("app_id", strM12061);
                        intent.putExtra("adjoe_user_event", "app_engage_clicked");
                        int iHashCode = strM12061.hashCode();
                        builder.setContentIntent(PendingIntent.getBroadcast(context, iHashCode, intent, IL1Iii()));
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager != null) {
                            notificationManager.notify(strM12061, iHashCode + 4367, builder.build());
                        }
                        HashMap map = new HashMap();
                        map.put("AppID", strM12061);
                        C3402ILl.Ilil().ILil(context, new LL1IL("app_engage_created", k0.c, new HashMap(), map, null));
                    } catch (Exception e) {
                        iIlL1.m1230lLi1LL("Pokemon", e);
                    }
                }
                I1I(context, l1li1);
            }
        }
    }

    public static int IL1Iii() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 167772160;
        }
        return C.BUFFER_FLAG_FIRST_SAMPLE;
    }

    public static long Ilil(Context context, String str) {
        long jM1211Ll1 = 0;
        for (LlIl llIl2 : (TreeSet) C3403lIII.f30629ILil.IL1Iii(context).m10901lLi1LL(str)) {
            jM1211Ll1 += llIl2.m1211Ll1() - llIl2.ILL();
        }
        return jM1211Ll1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m1183IL(Context context, String str) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(str, str.hashCode() + 4367);
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }

    public static void I1I(Context context, L1li1 l1li1) {
        if (l1li1.m1195l1IIi1() && Ilil(context, l1li1.m12061()) <= 0) {
            return;
        }
        m1183IL(context, l1li1.m12061());
    }
}
