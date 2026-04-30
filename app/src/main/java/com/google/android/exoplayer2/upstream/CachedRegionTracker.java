package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class CachedRegionTracker implements Cache.Listener {
    public static final int CACHED_TO_END = -2;
    public static final int NOT_CACHED = -1;
    private static final String TAG = "CachedRegionTracker";
    private final Cache cache;
    private final String cacheKey;
    private final ChunkIndex chunkIndex;
    private final TreeSet<IL1Iii> regions = new TreeSet<>();
    private final IL1Iii lookupRegion = new IL1Iii(0, 0);

    public static class IL1Iii implements Comparable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f6143L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public long f6144ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public long f6145;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compareTo(IL1Iii iL1Iii) {
            return Util.compareLong(this.f6144ill, iL1Iii.f6144ill);
        }

        public IL1Iii(long j, long j2) {
            this.f6144ill = j;
            this.f6145 = j2;
        }
    }

    public synchronized int getRegionEndTimeMs(long j) {
        int i;
        IL1Iii iL1Iii = this.lookupRegion;
        iL1Iii.f6144ill = j;
        IL1Iii iL1IiiFloor = this.regions.floor(iL1Iii);
        if (iL1IiiFloor != null) {
            long j2 = iL1IiiFloor.f6145;
            if (j <= j2 && (i = iL1IiiFloor.f6143L11) != -1) {
                ChunkIndex chunkIndex = this.chunkIndex;
                if (i == chunkIndex.length - 1) {
                    if (j2 == chunkIndex.offsets[i] + ((long) chunkIndex.sizes[i])) {
                        return -2;
                    }
                }
                return (int) ((chunkIndex.timesUs[i] + ((chunkIndex.durationsUs[i] * (j2 - chunkIndex.offsets[i])) / ((long) chunkIndex.sizes[i]))) / 1000);
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    public synchronized void onSpanAdded(Cache cache, CacheSpan cacheSpan) {
        mergeSpan(cacheSpan);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    public synchronized void onSpanRemoved(Cache cache, CacheSpan cacheSpan) {
        long j = cacheSpan.position;
        IL1Iii iL1Iii = new IL1Iii(j, cacheSpan.length + j);
        IL1Iii iL1IiiFloor = this.regions.floor(iL1Iii);
        if (iL1IiiFloor == null) {
            Log.e(TAG, "Removed a span we were not aware of");
            return;
        }
        this.regions.remove(iL1IiiFloor);
        long j2 = iL1IiiFloor.f6144ill;
        long j3 = iL1Iii.f6144ill;
        if (j2 < j3) {
            IL1Iii iL1Iii2 = new IL1Iii(j2, j3);
            int iBinarySearch = Arrays.binarySearch(this.chunkIndex.offsets, iL1Iii2.f6145);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            iL1Iii2.f6143L11 = iBinarySearch;
            this.regions.add(iL1Iii2);
        }
        long j4 = iL1IiiFloor.f6145;
        long j5 = iL1Iii.f6145;
        if (j4 > j5) {
            IL1Iii iL1Iii3 = new IL1Iii(j5 + 1, j4);
            iL1Iii3.f6143L11 = iL1IiiFloor.f6143L11;
            this.regions.add(iL1Iii3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    public void onSpanTouched(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    private void mergeSpan(CacheSpan cacheSpan) {
        long j = cacheSpan.position;
        IL1Iii iL1Iii = new IL1Iii(j, cacheSpan.length + j);
        IL1Iii iL1IiiFloor = this.regions.floor(iL1Iii);
        IL1Iii iL1IiiCeiling = this.regions.ceiling(iL1Iii);
        boolean zRegionsConnect = regionsConnect(iL1IiiFloor, iL1Iii);
        if (regionsConnect(iL1Iii, iL1IiiCeiling)) {
            if (zRegionsConnect) {
                iL1IiiFloor.f6145 = iL1IiiCeiling.f6145;
                iL1IiiFloor.f6143L11 = iL1IiiCeiling.f6143L11;
            } else {
                iL1Iii.f6145 = iL1IiiCeiling.f6145;
                iL1Iii.f6143L11 = iL1IiiCeiling.f6143L11;
                this.regions.add(iL1Iii);
            }
            this.regions.remove(iL1IiiCeiling);
            return;
        }
        if (!zRegionsConnect) {
            int iBinarySearch = Arrays.binarySearch(this.chunkIndex.offsets, iL1Iii.f6145);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            iL1Iii.f6143L11 = iBinarySearch;
            this.regions.add(iL1Iii);
            return;
        }
        iL1IiiFloor.f6145 = iL1Iii.f6145;
        int i = iL1IiiFloor.f6143L11;
        while (true) {
            ChunkIndex chunkIndex = this.chunkIndex;
            if (i >= chunkIndex.length - 1) {
                break;
            }
            int i2 = i + 1;
            if (chunkIndex.offsets[i2] > iL1IiiFloor.f6145) {
                break;
            } else {
                i = i2;
            }
        }
        iL1IiiFloor.f6143L11 = i;
    }

    private boolean regionsConnect(@Nullable IL1Iii iL1Iii, @Nullable IL1Iii iL1Iii2) {
        return (iL1Iii == null || iL1Iii2 == null || iL1Iii.f6145 != iL1Iii2.f6144ill) ? false : true;
    }

    public void release() {
        this.cache.removeListener(this.cacheKey, this);
    }

    public CachedRegionTracker(Cache cache, String str, ChunkIndex chunkIndex) {
        this.cache = cache;
        this.cacheKey = str;
        this.chunkIndex = chunkIndex;
        synchronized (this) {
            try {
                Iterator<CacheSpan> itDescendingIterator = cache.addListener(str, this).descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    mergeSpan(itDescendingIterator.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
