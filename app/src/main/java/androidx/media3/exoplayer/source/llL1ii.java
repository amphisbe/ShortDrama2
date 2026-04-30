package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class llL1ii {
    public static boolean I1I(MediaSource mediaSource) {
        return true;
    }

    public static boolean IL1Iii(MediaSource mediaSource, MediaItem mediaItem) {
        return false;
    }

    public static Timeline ILil(MediaSource mediaSource) {
        return null;
    }

    public static void Ilil(MediaSource mediaSource, MediaItem mediaItem) {
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m3308IL(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, TransferListener transferListener) {
        mediaSource.prepareSource(mediaSourceCaller, transferListener, PlayerId.UNSET);
    }
}
