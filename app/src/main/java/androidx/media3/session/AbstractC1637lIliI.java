package androidx.media3.session;

import android.app.PendingIntent;
import androidx.media3.session.MediaNotification;

/* JADX INFO: renamed from: androidx.media3.session.l丨Il丨iI, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract /* synthetic */ class AbstractC1637lIliI {
    public static PendingIntent IL1Iii(MediaNotification.ActionFactory actionFactory, MediaSession mediaSession) {
        return actionFactory.createMediaActionPendingIntent(mediaSession, 3L);
    }
}
