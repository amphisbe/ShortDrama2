package com.lzx.starrysky.notification.utils;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.browser.trusted.IiL;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.util.LlLI1;
import com.lzx.starrysky.R$drawable;
import com.lzx.starrysky.R$string;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.notification.NotificationConfig;
import com.smartdigimkt.q0.b;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u0016"}, d2 = {"Lcom/lzx/starrysky/notification/utils/NotificationUtils;", "", "<init>", "()V", "createContentIntent", "Landroid/app/PendingIntent;", AdminPermission.CONTEXT, "Landroid/content/Context;", b.i0, "Lcom/lzx/starrysky/notification/NotificationConfig;", "songInfo", "Lcom/lzx/starrysky/SongInfo;", TJAdUnitConstants.String.BUNDLE, "Landroid/os/Bundle;", "targetClass", "Ljava/lang/Class;", "createNotificationChannel", "", "manager", "Landroid/app/NotificationManager;", "createNoCrashNotification", "Landroid/app/Notification;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationUtils {

    @NotNull
    public static final NotificationUtils INSTANCE = new NotificationUtils();

    @NotNull
    public final Notification createNoCrashNotification(@NotNull Context context) {
        NotificationCompat.Builder builder;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            createNotificationChannel(context, (NotificationManager) systemService);
            builder = new NotificationCompat.Builder(context, "com.lzx.starrysky.MUSIC_CHANNEL_ID");
            builder.setVibrate(new long[]{0});
            builder.setSound(null);
            builder.setDefaults(0);
        } else {
            builder = new NotificationCompat.Builder(context);
        }
        Notification notificationBuild = builder.setContentTitle("防止崩溃notification").setSmallIcon(R$drawable.ic_notification).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    @NotNull
    public final PendingIntent createContentIntent(@NotNull Context context, @Nullable NotificationConfig config, @Nullable SongInfo songInfo, @Nullable Bundle bundle, @NotNull Class<?> targetClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        Intent intent = new Intent(context, targetClass);
        intent.putExtra("notification_entry", "com.lzx.starrysky.EXTRY_NOTIFICATION_TO_MAINACTIVITY");
        if (songInfo != null) {
            intent.putExtra("songInfo", songInfo);
        }
        if (bundle != null) {
            intent.putExtra("bundleInfo", bundle);
        }
        int i = Build.VERSION.SDK_INT >= 31 ? 33554432 : 268435456;
        Integer numValueOf = config != null ? Integer.valueOf(config.getPendingIntentMode()) : null;
        return (numValueOf != null && numValueOf.intValue() == 0) ? PendingIntent.getActivity(context, 100, intent, i) : (numValueOf != null && numValueOf.intValue() == 1) ? PendingIntent.getBroadcast(context, 100, intent, i) : (numValueOf != null && numValueOf.intValue() == 2) ? PendingIntent.getService(context, 100, intent, i) : PendingIntent.getActivity(context, 100, intent, i);
    }

    @RequiresApi(26)
    public final void createNotificationChannel(@NotNull Context context, @NotNull NotificationManager manager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.getNotificationChannel("com.lzx.starrysky.MUSIC_CHANNEL_ID") == null) {
            LlLI1.IL1Iii();
            NotificationChannel notificationChannelIL1Iii = IiL.IL1Iii("com.lzx.starrysky.MUSIC_CHANNEL_ID", context.getString(R$string.notification_channel), 2);
            notificationChannelIL1Iii.setDescription(context.getString(R$string.notification_channel_description));
            manager.createNotificationChannel(notificationChannelIL1Iii);
        }
    }

    private NotificationUtils() {
    }
}
