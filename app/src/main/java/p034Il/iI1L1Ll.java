package p034Il;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.browser.trusted.IiL;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import io.adjoe.sdk.R$drawable;
import io.adjoe.sdk.R$string;
import io.adjoe.sdk.internal.I11L;
import io.adjoe.sdk.internal.p2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I丨l.iI1L1丨Ll, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class iI1L1Ll {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final iI1L1Ll f21961IL1Iii = new iI1L1Ll();

    public static final void I1I(Context context, p2 viewRewardNotification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewRewardNotification, "viewRewardNotification");
        try {
            if (I11L.ill1LI1l(context)) {
                f21961IL1Iii.ILil(context, viewRewardNotification);
            } else {
                C12181.I1I(context, viewRewardNotification);
            }
        } catch (Exception e) {
            iIlL1.m1231il("NotificationHelper", "Exception while displaying reward toast", e);
        }
    }

    public static final void IL1Iii(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 26) {
            String string = context.getString(R$string.adjoe_sdk_channel_default_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(R$string.adjoe_sdk_channel_default_description);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            NotificationChannel notificationChannelIL1Iii = IiL.IL1Iii("playtime_default", string, 4);
            notificationChannelIL1Iii.setDescription(string2);
            Object systemService = context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).createNotificationChannel(notificationChannelIL1Iii);
        }
    }

    public final void ILil(Context context, p2 p2Var) {
        IL1Iii(context);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "playtime_default");
        builder.setContentText(p2Var.IL1Iii());
        builder.setTicker(p2Var.IL1Iii());
        builder.setContentTitle(p2Var.ILil(context));
        builder.setSmallIcon(R$drawable.adjoe_sdk_ic_games);
        Bitmap bitmapILil = llliI.ILil(context, p2Var.f15989IL);
        if (bitmapILil != null) {
            RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context.getResources(), bitmapILil);
            roundedBitmapDrawableCreate.setCircular(true);
            builder.setLargeIcon(llliI.I1I(roundedBitmapDrawableCreate));
        }
        builder.setPriority(2);
        builder.setTimeoutAfter(5000L);
        builder.setOngoing(false);
        builder.setAutoCancel(true);
        int iHashCode = p2Var.f15989IL.hashCode();
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(p2Var.f15989IL, iHashCode + 84751, builder.build());
    }
}
