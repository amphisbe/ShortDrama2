package androidx.media3.cast;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import com.google.android.gms.cast.MediaQueueItem;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@UnstableApi
public interface MediaItemConverter {
    MediaItem toMediaItem(MediaQueueItem mediaQueueItem);

    MediaQueueItem toMediaQueueItem(MediaItem mediaItem);
}
