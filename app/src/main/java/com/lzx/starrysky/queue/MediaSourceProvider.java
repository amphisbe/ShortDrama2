package com.lzx.starrysky.queue;

import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.utils.CommExtKt;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0007J\u0016\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0007J\u0014\u0010\u0019\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ\u0006\u0010\u001b\u001a\u00020\u0012J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0006J\u0010\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u0006J\u0010\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u0014J\u0018\u0010\"\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u001dJ\u000e\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0007R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006&"}, d2 = {"Lcom/lzx/starrysky/queue/MediaSourceProvider;", "", "<init>", "()V", "songSources", "Ljava/util/LinkedHashMap;", "", "Lcom/lzx/starrysky/SongInfo;", "Lkotlin/collections/LinkedHashMap;", "shuffleSongSources", "", "value", "songList", "getSongList", "()Ljava/util/List;", "setSongList", "(Ljava/util/List;)V", "updateShuffleSongList", "", "getSourceSize", "", "getShuffleSongList", "addSongInfo", "info", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "addSongInfos", "infos", "clearSongInfos", "deleteSongInfoById", "", "songId", "hasSongInfo", "getSongInfoById", "getSongInfoByIndex", "getIndexById", "isShuffle", "updateMusicArt", "songInfo", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaSourceProvider {
    private LinkedHashMap<String, SongInfo> songSources = new LinkedHashMap<>();
    private List<SongInfo> shuffleSongSources = new ArrayList();

    public final void addSongInfo(SongInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (hasSongInfo(info.getSongId())) {
            return;
        }
        this.songSources.put(info.getSongId(), info);
        updateShuffleSongList();
    }

    public static /* synthetic */ int getIndexById$default(MediaSourceProvider mediaSourceProvider, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mediaSourceProvider.getIndexById(str, z);
    }

    public final void addSongInfos(List<SongInfo> infos) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        Iterator<T> it = infos.iterator();
        while (it.hasNext()) {
            addSongInfo((SongInfo) it.next());
        }
    }

    public final boolean deleteSongInfoById(String songId) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        if (!hasSongInfo(songId)) {
            return false;
        }
        this.songSources.remove(songId);
        return true;
    }

    public final int getIndexById(String songId, boolean isShuffle) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        SongInfo songInfoById = getSongInfoById(songId);
        if (songInfoById == null) {
            return -1;
        }
        if (isShuffle) {
            return this.shuffleSongSources.indexOf(songInfoById);
        }
        if (isShuffle) {
            throw new NoWhenBranchMatchedException();
        }
        return getSongList().indexOf(songInfoById);
    }

    public final List<SongInfo> getShuffleSongList() {
        if (this.shuffleSongSources.isEmpty()) {
            updateShuffleSongList();
        }
        return this.shuffleSongSources;
    }

    public final SongInfo getSongInfoById(String songId) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        if (songId.length() == 0) {
            return null;
        }
        SongInfo songInfo = this.songSources.get(songId);
        return songInfo != null ? songInfo : null;
    }

    public final List<SongInfo> getSongList() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, SongInfo>> it = this.songSources.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public final int getSourceSize() {
        return this.songSources.size();
    }

    public final boolean hasSongInfo(String songId) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        return this.songSources.containsKey(songId);
    }

    public final void setSongList(List<SongInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.songSources.clear();
        for (SongInfo songInfo : value) {
            this.songSources.put(songInfo.getSongId(), songInfo);
        }
        updateShuffleSongList();
    }

    public final void updateMusicArt(SongInfo songInfo) {
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        this.songSources.put(songInfo.getSongId(), songInfo);
    }

    public final void updateShuffleSongList() {
        if (!this.shuffleSongSources.isEmpty()) {
            this.shuffleSongSources.clear();
        }
        this.shuffleSongSources.addAll(getSongList());
        Collections.shuffle(this.shuffleSongSources);
    }

    public final void clearSongInfos() {
        getSongList().clear();
        this.songSources.clear();
    }

    public final SongInfo getSongInfoByIndex(int index) {
        return (SongInfo) CollectionsKt.getOrNull(getSongList(), index);
    }

    public final void addSongInfo(int index, SongInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (hasSongInfo(info.getSongId())) {
            return;
        }
        ArrayList<Pair> arrayList = new ArrayList();
        for (Map.Entry<String, SongInfo> entry : this.songSources.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        if (CommExtKt.isIndexPlayable(index, arrayList)) {
            arrayList.add(index, new Pair(info.getSongId(), info));
        }
        this.songSources.clear();
        for (Pair pair : arrayList) {
            this.songSources.put((String) pair.getFirst(), (SongInfo) pair.getSecond());
        }
        updateShuffleSongList();
    }
}
