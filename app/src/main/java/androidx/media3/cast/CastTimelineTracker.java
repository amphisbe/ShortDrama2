package androidx.media3.cast;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.cast.CastTimeline;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaQueueItem;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class CastTimelineTracker {
    private final MediaItemConverter mediaItemConverter;
    private final SparseArray<CastTimeline.ItemData> itemIdToData = new SparseArray<>();

    @VisibleForTesting
    final HashMap<String, MediaItem> mediaItemsByContentId = new HashMap<>();

    public void onMediaItemsAdded(List<MediaItem> list, MediaQueueItem[] mediaQueueItemArr) {
        for (int i = 0; i < list.size(); i++) {
            this.mediaItemsByContentId.put(((MediaInfo) Assertions.checkNotNull(mediaQueueItemArr[i].getMedia())).getContentId(), list.get(i));
        }
    }

    private void removeUnusedItemDataEntries(int[] iArr) {
        HashSet hashSet = new HashSet(iArr.length * 2);
        int i = 0;
        for (int i2 : iArr) {
            hashSet.add(Integer.valueOf(i2));
        }
        while (i < this.itemIdToData.size()) {
            if (hashSet.contains(Integer.valueOf(this.itemIdToData.keyAt(i)))) {
                i++;
            } else {
                this.mediaItemsByContentId.remove(this.itemIdToData.valueAt(i).contentId);
                this.itemIdToData.removeAt(i);
            }
        }
    }

    private void updateItemData(int i, MediaItem mediaItem, @Nullable MediaInfo mediaInfo, String str, long j) {
        CastTimeline.ItemData itemData = this.itemIdToData.get(i, CastTimeline.ItemData.EMPTY);
        long streamDurationUs = CastUtils.getStreamDurationUs(mediaInfo);
        if (streamDurationUs == -9223372036854775807L) {
            streamDurationUs = itemData.durationUs;
        }
        boolean z = mediaInfo == null ? itemData.isLive : mediaInfo.getStreamType() == 2;
        if (j == -9223372036854775807L) {
            j = itemData.defaultPositionUs;
        }
        this.itemIdToData.put(i, itemData.copyWithNewValues(streamDurationUs, j, z, mediaItem, str));
    }

    public void onMediaItemsSet(List<MediaItem> list, MediaQueueItem[] mediaQueueItemArr) {
        this.mediaItemsByContentId.clear();
        onMediaItemsAdded(list, mediaQueueItemArr);
    }

    public CastTimelineTracker(MediaItemConverter mediaItemConverter) {
        this.mediaItemConverter = mediaItemConverter;
    }

    public CastTimeline getCastTimeline(RemoteMediaClient remoteMediaClient) {
        String contentId;
        int[] itemIds = remoteMediaClient.getMediaQueue().getItemIds();
        if (itemIds.length > 0) {
            removeUnusedItemDataEntries(itemIds);
        }
        MediaStatus mediaStatus = remoteMediaClient.getMediaStatus();
        if (mediaStatus != null && mediaStatus.getMediaInfo() != null) {
            int currentItemId = mediaStatus.getCurrentItemId();
            String contentId2 = ((MediaInfo) Assertions.checkNotNull(mediaStatus.getMediaInfo())).getContentId();
            MediaItem mediaItem = this.mediaItemsByContentId.get(contentId2);
            if (mediaItem == null) {
                mediaItem = MediaItem.EMPTY;
            }
            updateItemData(currentItemId, mediaItem, mediaStatus.getMediaInfo(), contentId2, -9223372036854775807L);
            for (MediaQueueItem mediaQueueItem : mediaStatus.getQueueItems()) {
                long startTime = (long) (mediaQueueItem.getStartTime() * 1000000.0d);
                MediaInfo media = mediaQueueItem.getMedia();
                if (media != null) {
                    contentId = media.getContentId();
                } else {
                    contentId = "UNKNOWN_CONTENT_ID";
                }
                String str = contentId;
                MediaItem mediaItem2 = this.mediaItemsByContentId.get(str);
                int itemId = mediaQueueItem.getItemId();
                if (mediaItem2 == null) {
                    mediaItem2 = this.mediaItemConverter.toMediaItem(mediaQueueItem);
                }
                updateItemData(itemId, mediaItem2, media, str, startTime);
            }
            return new CastTimeline(itemIds, this.itemIdToData);
        }
        return CastTimeline.EMPTY_CAST_TIMELINE;
    }
}
