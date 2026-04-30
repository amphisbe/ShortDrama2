package p087i1ii;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Util;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.StandaloneDatabaseProvider;
import androidx.media3.datasource.AssetDataSource;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.RawResourceDataSource;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheKeyFactory;
import androidx.media3.datasource.cache.CacheSpan;
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import androidx.media3.datasource.cache.SimpleCache;
import androidx.media3.datasource.rtmp.RtmpDataSource;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.dash.DefaultDashChunkSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.smoothstreaming.DefaultSsChunkSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.extractor.DefaultExtractorsFactory;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;
import p016IiL.I1I;

/* JADX INFO: renamed from: i1ii丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static Cache f29845Ilil = null;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int f15145IiL = -1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean f15146L11I = true;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int f15147iILLL1 = -1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String f15148lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static DatabaseProvider f15149il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f29846I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f29847IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Map f29848ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f15150IL = false;

    /* JADX INFO: renamed from: i1ii丨.I丨L$IL1Iii */
    public class IL1Iii implements DataSource.Factory {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ RawResourceDataSource f29849IL1Iii;

        public IL1Iii(RawResourceDataSource rawResourceDataSource) {
            this.f29849IL1Iii = rawResourceDataSource;
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        public DataSource createDataSource() {
            return this.f29849IL1Iii;
        }
    }

    /* JADX INFO: renamed from: i1ii丨.I丨L$ILil */
    public class ILil implements DataSource.Factory {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ AssetDataSource f29851IL1Iii;

        public ILil(AssetDataSource assetDataSource) {
            this.f29851IL1Iii = assetDataSource;
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        public DataSource createDataSource() {
            return this.f29851IL1Iii;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m9993il() {
        this.f15150IL = false;
        Cache cache = f29845Ilil;
        if (cache != null) {
            try {
                cache.release();
                f29845Ilil = null;
                f15148lLi1LL = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static DataSource.Factory I1I(Context context, boolean z, String str, Map map) {
        DefaultDataSource.Factory factory = new DefaultDataSource.Factory(context, Ilil(context, z, str, map));
        if (z) {
            factory.setTransferListener(new DefaultBandwidthMeter.Builder(context).build());
        }
        return factory;
    }

    public static String IL1Iii(String str) {
        return CacheKeyFactory.DEFAULT.buildCacheKey(new DataSpec(Uri.parse(str)));
    }

    public static synchronized Cache ILil(Context context, File file) {
        try {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (f29845Ilil == null) {
                f15148lLi1LL = absolutePath + File.separator + "exo";
                if (!SimpleCache.isCacheFolderLocked(new File(f15148lLi1LL))) {
                    File file2 = new File(f15148lLi1LL);
                    LeastRecentlyUsedCacheEvictor leastRecentlyUsedCacheEvictor = new LeastRecentlyUsedCacheEvictor(536870912L);
                    DatabaseProvider standaloneDatabaseProvider = f15149il;
                    if (standaloneDatabaseProvider == null) {
                        standaloneDatabaseProvider = new StandaloneDatabaseProvider(context);
                    }
                    f29845Ilil = new SimpleCache(file2, leastRecentlyUsedCacheEvictor, standaloneDatabaseProvider);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f29845Ilil;
    }

    public static DataSource.Factory Ilil(Context context, boolean z, String str, Map map) {
        if (str == null) {
            Util.getUserAgent(context, "ExoSourceManager");
        }
        int i = f15145IiL;
        if (i <= 0) {
            i = 8000;
        }
        int i2 = f15147iILLL1;
        DefaultHttpDataSource.Factory transferListener = new DefaultHttpDataSource.Factory().setAllowCrossProtocolRedirects((map == null || map.size() <= 0) ? false : "true".equals(map.get("allowCrossProtocolRedirects"))).setConnectTimeoutMs(i).setReadTimeoutMs(i2 > 0 ? i2 : 8000).setTransferListener(z ? null : new DefaultBandwidthMeter.Builder(context.getApplicationContext()).build());
        if (map != null && map.size() > 0) {
            transferListener.setDefaultRequestProperties((Map<String, String>) map);
        }
        return transferListener;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static IL m9989L11I(Context context, Map map) {
        return new IL(context, map);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final DataSource.Factory m9991IL(Context context, boolean z, boolean z2, File file, String str) {
        Cache cacheILil;
        if (!z || (cacheILil = ILil(context, file)) == null) {
            return I1I(context, z2, str, this.f29848ILil);
        }
        this.f15150IL = ILL(cacheILil, this.f29846I1I);
        return new CacheDataSource.Factory().setCache(cacheILil).setCacheReadDataSourceFactory(I1I(context, z2, str, this.f29848ILil)).setFlags(2).setUpstreamDataSourceFactory(Ilil(context, z2, str, this.f29848ILil));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public MediaSource m9992lLi1LL(String str, boolean z, boolean z2, boolean z3, File file, String str2) {
        this.f29846I1I = str;
        Uri uri = Uri.parse(str);
        MediaItem mediaItemFromUri = MediaItem.fromUri(uri);
        int iM9988IiL = m9988IiL(str, str2);
        Map map = this.f29848ILil;
        String str3 = map != null ? (String) map.get("User-Agent") : null;
        if ("android.resource".equals(uri.getScheme())) {
            DataSpec dataSpec = new DataSpec(uri);
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f29847IL1Iii);
            try {
                rawResourceDataSource.open(dataSpec);
            } catch (RawResourceDataSource.RawResourceDataSourceException e) {
                e.printStackTrace();
            }
            return new ProgressiveMediaSource.Factory(new IL1Iii(rawResourceDataSource)).createMediaSource(mediaItemFromUri);
        }
        if ("assets".equals(uri.getScheme())) {
            DataSpec dataSpec2 = new DataSpec(uri);
            AssetDataSource assetDataSource = new AssetDataSource(this.f29847IL1Iii);
            try {
                assetDataSource.open(dataSpec2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return new ProgressiveMediaSource.Factory(new ILil(assetDataSource)).createMediaSource(mediaItemFromUri);
        }
        if (iM9988IiL == 0) {
            DefaultDashChunkSource.Factory factory = new DefaultDashChunkSource.Factory(m9991IL(this.f29847IL1Iii, z2, z, file, str3));
            Context context = this.f29847IL1Iii;
            return new DashMediaSource.Factory(factory, new DefaultDataSource.Factory(context, Ilil(context, z, str3, this.f29848ILil))).createMediaSource(mediaItemFromUri);
        }
        if (iM9988IiL == 1) {
            DefaultSsChunkSource.Factory factory2 = new DefaultSsChunkSource.Factory(m9991IL(this.f29847IL1Iii, z2, z, file, str3));
            Context context2 = this.f29847IL1Iii;
            return new SsMediaSource.Factory(factory2, new DefaultDataSource.Factory(context2, Ilil(context2, z, str3, this.f29848ILil))).createMediaSource(mediaItemFromUri);
        }
        if (iM9988IiL == 2) {
            return new HlsMediaSource.Factory(m9991IL(this.f29847IL1Iii, z2, z, file, str3)).setAllowChunklessPreparation(true).createMediaSource(mediaItemFromUri);
        }
        if (iM9988IiL != 3) {
            return iM9988IiL != 14 ? new ProgressiveMediaSource.Factory(m9991IL(this.f29847IL1Iii, z2, z, file, str3), new DefaultExtractorsFactory()).createMediaSource(mediaItemFromUri) : new ProgressiveMediaSource.Factory(new RtmpDataSource.Factory(), new DefaultExtractorsFactory()).createMediaSource(mediaItemFromUri);
        }
        RtspMediaSource.Factory factory3 = new RtspMediaSource.Factory();
        if (str3 != null) {
            factory3.setUserAgent(str3);
        }
        int i = f15145IiL;
        if (i > 0) {
            factory3.setTimeoutMs(i);
        }
        factory3.setForceUseRtpTcp(f15146L11I);
        return factory3.createMediaSource(mediaItemFromUri);
    }

    public IL(Context context, Map map) {
        this.f29847IL1Iii = context.getApplicationContext();
        this.f29848ILil = map;
    }

    public static boolean ILL(Cache cache, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String strIL1Iii = IL1Iii(str);
        if (!TextUtils.isEmpty(strIL1Iii)) {
            NavigableSet<CacheSpan> cachedSpans = cache.getCachedSpans(strIL1Iii);
            if (cachedSpans.size() == 0) {
                return false;
            }
            long j = cache.getContentMetadata(strIL1Iii).get("exo_len", -1L);
            long cachedLength = 0;
            for (CacheSpan cacheSpan : cachedSpans) {
                cachedLength += cache.getCachedLength(strIL1Iii, cacheSpan.position, cacheSpan.length);
            }
            if (cachedLength >= j) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m9988IiL(String str, String str2) {
        String strIlil = I1I.Ilil(str);
        if (strIlil.startsWith("rtmp:")) {
            return 14;
        }
        return m9990iILLL1(Uri.parse(strIlil), str2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m9990iILLL1(Uri uri, String str) {
        if (TextUtils.isEmpty(str)) {
            return Util.inferContentType(uri);
        }
        return Util.inferContentTypeForExtension(str);
    }
}
