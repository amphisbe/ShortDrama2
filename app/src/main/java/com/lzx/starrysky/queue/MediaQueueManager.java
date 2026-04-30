package com.lzx.starrysky.queue;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.StarrySky;
import com.lzx.starrysky.control.RepeatMode;
import com.lzx.starrysky.control.RepeatModeKt;
import com.lzx.starrysky.notification.imageloader.ImageLoader;
import com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack;
import com.lzx.starrysky.utils.CommExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\rJ\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u001c\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lzx/starrysky/queue/MediaQueueManager;", "", "provider", "Lcom/lzx/starrysky/queue/MediaSourceProvider;", "<init>", "(Lcom/lzx/starrysky/queue/MediaSourceProvider;)V", "getProvider", "()Lcom/lzx/starrysky/queue/MediaSourceProvider;", "currentIndex", "", "getCurrentSongInfo", "Lcom/lzx/starrysky/SongInfo;", "ignoreShuffle", "", "getCurrSongList", "", "skipQueuePosition", "amount", "currSongIsFirstSong", "currSongIsLastSong", "updateIndexBySongId", "songId", "", "updateIndexByPlayingInfo", "", "currInfo", "updateMusicArt", "songInfo", "getCurrIndex", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaQueueManager {
    private int currentIndex;

    @NotNull
    private final MediaSourceProvider provider;

    public final void updateMusicArt(@Nullable final SongInfo songInfo) {
        ImageLoader imageLoader$starrysky_release;
        String songCover = songInfo != null ? songInfo.getSongCover() : null;
        if (songCover == null) {
            songCover = "";
        }
        if (songCover.length() > 0) {
            if ((songInfo != null ? songInfo.getCoverBitmap() : null) != null || (imageLoader$starrysky_release = StarrySky.INSTANCE.getImageLoader$starrysky_release()) == null) {
                return;
            }
            imageLoader$starrysky_release.load(songCover, new ImageLoaderCallBack() { // from class: com.lzx.starrysky.queue.MediaQueueManager.updateMusicArt.1
                @Override // com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack
                public void onBitmapFailed(Drawable errorDrawable) {
                }

                @Override // com.lzx.starrysky.notification.imageloader.ImageLoaderCallBack
                public void onBitmapLoaded(Bitmap bitmap) {
                    SongInfo songInfo2 = songInfo;
                    if (songInfo2 != null) {
                        MediaQueueManager mediaQueueManager = this;
                        songInfo2.setCoverBitmap(bitmap);
                        mediaQueueManager.getProvider().updateMusicArt(songInfo2);
                    }
                }
            });
        }
    }

    public MediaQueueManager(@NotNull MediaSourceProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
    }

    public final boolean currSongIsFirstSong() {
        SongInfo songInfoByIndex = this.provider.getSongInfoByIndex(0);
        SongInfo currentSongInfo = getCurrentSongInfo(true);
        return Intrinsics.areEqual(currentSongInfo != null ? currentSongInfo.getSongId() : null, songInfoByIndex != null ? songInfoByIndex.getSongId() : null);
    }

    public final boolean currSongIsLastSong() {
        MediaSourceProvider mediaSourceProvider = this.provider;
        SongInfo songInfoByIndex = mediaSourceProvider.getSongInfoByIndex(CollectionsKt.getLastIndex(mediaSourceProvider.getSongList()));
        SongInfo currentSongInfo = getCurrentSongInfo(true);
        return Intrinsics.areEqual(currentSongInfo != null ? currentSongInfo.getSongId() : null, songInfoByIndex != null ? songInfoByIndex.getSongId() : null);
    }

    /* JADX INFO: renamed from: getCurrIndex, reason: from getter */
    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    @NotNull
    public final List<SongInfo> getCurrSongList() {
        return RepeatModeKt.isModeShuffle(RepeatMode.INSTANCE.getWith().getRepeatMode()) ? this.provider.getShuffleSongList() : this.provider.getSongList();
    }

    @Nullable
    public final SongInfo getCurrentSongInfo(boolean ignoreShuffle) {
        return (SongInfo) CollectionsKt.getOrNull((ignoreShuffle || !RepeatModeKt.isModeShuffle(RepeatMode.INSTANCE.getWith().getRepeatMode())) ? this.provider.getSongList() : this.provider.getShuffleSongList(), this.currentIndex);
    }

    @NotNull
    public final MediaSourceProvider getProvider() {
        return this.provider;
    }

    public final boolean skipQueuePosition(int amount) {
        int size;
        List<SongInfo> songList = this.provider.getSongList();
        if (songList.size() == 0) {
            return false;
        }
        int i = this.currentIndex + amount;
        if (i < 0) {
            RepeatMode with = RepeatMode.INSTANCE.getWith();
            size = with.isLoop() ? songList.size() - 1 : (RepeatModeKt.isModeOne(with.getRepeatMode()) || RepeatModeKt.isModeShuffle(with.getRepeatMode())) ? CollectionsKt.getLastIndex(songList) : 0;
        } else {
            size = i % songList.size();
        }
        if (!CommExtKt.isIndexPlayable(size, songList)) {
            return false;
        }
        this.currentIndex = size;
        StarrySky.INSTANCE.log$starrysky_release("skipQueuePosition#mCurrentIndex=" + size);
        return true;
    }

    public final void updateIndexByPlayingInfo(@Nullable SongInfo currInfo) {
        if (currInfo != null) {
            updateIndexBySongId(currInfo.getSongId());
        }
    }

    public final boolean updateIndexBySongId(@NotNull String songId) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        int indexById = RepeatModeKt.isModeShuffle(RepeatMode.INSTANCE.getWith().getRepeatMode()) ? this.provider.getIndexById(songId, true) : MediaSourceProvider.getIndexById$default(this.provider, songId, false, 2, null);
        if (CommExtKt.isIndexPlayable(indexById, this.provider.getSongList())) {
            this.currentIndex = indexById;
        }
        return indexById >= 0;
    }
}
