package com.lzx.starrysky.cache;

import android.content.Context;
import com.google.android.exoplayer2.database.ExoDatabaseProvider;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.utils.StarrySkyConstant;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0016\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lzx/starrysky/cache/ExoCache;", "Lcom/lzx/starrysky/cache/ICache;", AdminPermission.CONTEXT, "Landroid/content/Context;", "cacheDir", "", "cacheMaxBytes", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;J)V", "cacheFile", "Ljava/io/File;", "exoCache", "Lcom/google/android/exoplayer2/upstream/cache/Cache;", "getProxyUrl", "url", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "isOpenCache", "", "getCacheDirectory", "destFileDir", "getDownloadCache", "isCache", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExoCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExoCache.kt\ncom/lzx/starrysky/cache/ExoCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public final class ExoCache implements ICache {

    @Nullable
    private final String cacheDir;

    @Nullable
    private File cacheFile;
    private final long cacheMaxBytes;

    @NotNull
    private final Context context;

    @Nullable
    private Cache exoCache;

    @Nullable
    public final synchronized Cache getDownloadCache() {
        try {
            if (this.exoCache == null) {
                File cacheDirectory = getCacheDirectory(this.context, this.cacheDir);
                if (cacheDirectory == null) {
                    return null;
                }
                this.exoCache = new SimpleCache(cacheDirectory, new LeastRecentlyUsedCacheEvictor(this.cacheMaxBytes), new ExoDatabaseProvider(this.context));
            }
            return this.exoCache;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.lzx.starrysky.cache.ICache
    @Nullable
    public String getProxyUrl(@NotNull String url, @NotNull SongInfo songInfo) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        return null;
    }

    public ExoCache(@NotNull Context context, @Nullable String str, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.cacheDir = str;
        this.cacheMaxBytes = j;
    }

    @Override // com.lzx.starrysky.cache.ICache
    @Nullable
    public File getCacheDirectory(@NotNull Context context, @Nullable String destFileDir) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.cacheFile == null && destFileDir != null && destFileDir.length() != 0) {
            File file = new File(destFileDir);
            File file2 = this.cacheFile;
            File file3 = (file2 == null || file2.exists()) ? null : file;
            if (file3 != null) {
                file3.mkdirs();
            }
            this.cacheFile = file;
        }
        if (this.cacheFile == null) {
            File externalFilesDir = context.getExternalFilesDir(null);
            File filesDir = externalFilesDir == null ? externalFilesDir : null;
            if (filesDir == null) {
                filesDir = context.getFilesDir();
            }
            this.cacheFile = filesDir;
        }
        return this.cacheFile;
    }

    @Override // com.lzx.starrysky.cache.ICache
    public boolean isCache(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Cache downloadCache = getDownloadCache();
        if (url.length() > 0) {
            Set<CacheSpan> cachedSpans = downloadCache != null ? downloadCache.getCachedSpans(url) : null;
            if ((cachedSpans == null || cachedSpans.size() != 0) && downloadCache != null) {
                long j = downloadCache.getContentMetadata(url).get("exo_len", -1L);
                if (cachedSpans == null) {
                    cachedSpans = new HashSet();
                }
                long cachedLength = 0;
                for (CacheSpan cacheSpan : cachedSpans) {
                    cachedLength += downloadCache.getCachedLength(url, cacheSpan.position, cacheSpan.length);
                }
                if (cachedLength >= j) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.lzx.starrysky.cache.ICache
    public boolean isOpenCache() {
        return StarrySkyConstant.INSTANCE.getKEY_CACHE_SWITCH();
    }
}
