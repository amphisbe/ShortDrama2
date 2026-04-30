package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.pf;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class pf {
    public S3 a;
    public final of b;

    public final InputStream a(String url, InterfaceC2513z5 interfaceC2513z5) {
        R3 r3B;
        Intrinsics.checkNotNullParameter(url, "url");
        S3 s3 = this.a;
        if (s3 == null) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed readFromCache: ".concat(url));
            }
            return null;
        }
        try {
            r3B = s3.b(String.valueOf(url.hashCode()));
        } catch (Exception e) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("WebAssetLRUCacheHelper", "Failed to read from cache with: " + e.getMessage() + " for " + url);
            }
        }
        if (r3B != null && Intrinsics.areEqual(url, Ge.a(new InputStreamReader(r3B.a[0], Ge.b)))) {
            return r3B.a[1];
        }
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("WebAssetLRUCacheHelper", "did not find any valid cache entry for ".concat(url));
        }
        return null;
    }

    public pf(final Context context, final AdConfig.WebAssetCacheConfig webAssetCacheConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webAssetCacheConfig, "webAssetCacheConfig");
        this.b = new of();
        Uc.a(new Runnable() { // from class: i丨l.II1l
            @Override // java.lang.Runnable
            public final void run() {
                pf.a(webAssetCacheConfig, this, context);
            }
        });
    }

    public static final void a(AdConfig.WebAssetCacheConfig webAssetCacheConfig, pf this$0, Context context) {
        Intrinsics.checkNotNullParameter(webAssetCacheConfig, "$webAssetCacheConfig");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        try {
            long jE = L3.a.e();
            if (jE < webAssetCacheConfig.getMinAvailableDiskSpace()) {
                this$0.getClass();
                a(context, jE);
                ConcurrentHashMap concurrentHashMap = C6.b;
                C6.a(B6.a(context, "web_asset_file_key"), "cache_enabled", false, false, 4, (Object) null);
                return;
            }
            this$0.a(context, webAssetCacheConfig, jE);
            ConcurrentHashMap concurrentHashMap2 = C6.b;
            C6.a(B6.a(context, "web_asset_file_key"), "cache_enabled", true, false, 4, (Object) null);
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public final void a(Context context, AdConfig.WebAssetCacheConfig webAssetCacheConfig, long j) throws IOException {
        File file = new File(context.getFilesDir(), "inmobiwebassetcache");
        Intrinsics.checkNotNullParameter(webAssetCacheConfig, "webAssetCacheConfig");
        long jMin = ((long) (j == -1 ? 0 : Math.min(webAssetCacheConfig.getCacheSize(), (int) ((j * ((long) webAssetCacheConfig.getCacheSizeToDiskSpaceMaxPercent())) / ((long) 100))))) * 1024 * ((long) 1024);
        of ofVar = this.b;
        Pattern pattern = S3.p;
        if (jMin > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else if (!file2.renameTo(file3)) {
                    throw new IOException();
                }
            }
            S3 s3 = new S3(file, jMin, ofVar);
            if (s3.b.exists()) {
                try {
                    s3.c();
                    s3.b();
                    s3.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(s3.b, true), Ge.a));
                } catch (IOException e) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    s3.close();
                    Ge.a(s3.a);
                    file.mkdirs();
                    s3 = new S3(file, jMin, ofVar);
                    s3.d();
                }
            } else {
                file.mkdirs();
                s3 = new S3(file, jMin, ofVar);
                s3.d();
            }
            Intrinsics.checkNotNullExpressionValue(s3, "open(...)");
            this.a = s3;
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void a(Context context, long j) {
        Pair pair = TuplesKt.to("size", Long.valueOf(j));
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6 c6A = B6.a(context, "web_asset_file_key");
        Intrinsics.checkNotNullParameter("cache_enabled", "key");
        Map mapMutableMapOf = MapsKt.mutableMapOf(pair, TuplesKt.to("state", Boolean.valueOf(c6A.a.getBoolean("cache_enabled", false))));
        Pd pd = Pd.a;
        Pd.b("LowAvailableSpaceForCache", mapMutableMapOf, Td.a);
    }
}
