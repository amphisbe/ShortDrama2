package com.smartdigimkt.p4;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.browser.trusted.IiL;
import androidx.media3.common.util.LlLI1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class q {
    public static final int a = -1000;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static void a(Context context, String str, @StringRes int i, int i2) {
        if (f0.a >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            LlLI1.IL1Iii();
            notificationManager.createNotificationChannel(IiL.IL1Iii(str, context.getString(i), i2));
        }
    }

    private q() {
    }

    public static void a(Context context, int i, @Nullable Notification notification) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notification != null) {
            notificationManager.notify(i, notification);
        } else {
            notificationManager.cancel(i);
        }
    }
}
