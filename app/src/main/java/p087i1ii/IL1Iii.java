package p087i1ii;

import android.content.Context;
import android.net.Uri;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheWriter;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public CacheWriter f29844IL1Iii;

    public void ILil(Context context, Uri uri, File file, boolean z, String str, Map map, long j, CacheWriter.ProgressListener progressListener) throws IOException {
        CacheDataSource.Factory factory = new CacheDataSource.Factory();
        Cache cacheILil = IL.ILil(context, file);
        DataSpec dataSpec = new DataSpec(uri, 0L, j);
        factory.setCache(cacheILil).setCacheReadDataSourceFactory(IL.I1I(context, z, str, map)).setFlags(2).setUpstreamDataSourceFactory(IL.Ilil(context, z, str, map));
        CacheWriter cacheWriter = new CacheWriter(factory.createDataSource(), dataSpec, null, progressListener);
        this.f29844IL1Iii = cacheWriter;
        cacheWriter.cache();
    }

    public void IL1Iii() {
        CacheWriter cacheWriter = this.f29844IL1Iii;
        if (cacheWriter != null) {
            cacheWriter.cancel();
        }
    }
}
