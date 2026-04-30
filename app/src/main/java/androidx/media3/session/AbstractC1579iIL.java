package androidx.media3.session;

import android.content.Intent;
import android.os.Bundle;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaSession;
import com.google.common.util.concurrent.IiL;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.media3.session.iIL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract /* synthetic */ class AbstractC1579iIL {
    public static boolean Ilil(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo, Intent intent) {
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m3566IL(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo) {
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m3567IiL(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo, Player.Commands commands) {
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m3569L11I(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo) {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m3570iILLL1(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo, int i) {
        return 0;
    }

    public static com.google.common.util.concurrent.lL I1I(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo, SessionCommand sessionCommand, Bundle bundle) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(new SessionResult(-6));
    }

    public static com.google.common.util.concurrent.lL ILL(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo, Rating rating) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(new SessionResult(-6));
    }

    public static MediaSession.ConnectionResult ILil(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo) {
        return new MediaSession.ConnectionResult.AcceptedResultBuilder(mediaSession).build();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static com.google.common.util.concurrent.lL m3568Ll1(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo, String str, Rating rating) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(new SessionResult(-6));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static com.google.common.util.concurrent.lL m3572lLi1LL(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo) {
        return com.google.common.util.concurrent.LlLI1.I1I(new UnsupportedOperationException());
    }

    public static com.google.common.util.concurrent.lL IL1Iii(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((MediaItem) it.next()).localConfiguration == null) {
                return com.google.common.util.concurrent.LlLI1.I1I(new UnsupportedOperationException());
            }
        }
        return com.google.common.util.concurrent.LlLI1.m6408IL(list);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static com.google.common.util.concurrent.lL m3573il(MediaSession.Callback callback, MediaSession mediaSession, MediaSession.ControllerInfo controllerInfo, List list, final int i, final long j) {
        return Util.transformFutureAsync(callback.onAddMediaItems(mediaSession, controllerInfo, list), new IiL() { // from class: androidx.media3.session.l1
            @Override // com.google.common.util.concurrent.IiL
            public final com.google.common.util.concurrent.lL apply(Object obj) {
                return com.google.common.util.concurrent.LlLI1.m6408IL(new MediaSession.MediaItemsWithStartPosition((List) obj, i, j));
            }
        });
    }
}
