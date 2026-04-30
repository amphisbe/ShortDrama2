package com.lzx.starrysky.notification.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import androidx.collection.LruCache;
import com.facebook.share.internal.ShareConstants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lzx/starrysky/notification/imageloader/DefaultImageLoader;", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderStrategy;", "<init>", "()V", "mCache", "Landroidx/collection/LruCache;", "", "", "Landroid/graphics/Bitmap;", "loadImage", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "url", "callBack", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderCallBack;", "Companion", "BitmapAsyncTask", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultImageLoader implements ImageLoaderStrategy {
    private static final int BIG_BITMAP_INDEX = 0;
    private static final int ICON_BITMAP_INDEX = 1;
    private static final int MAX_ALBUM_ART_CACHE_SIZE = 12582912;
    private static final int MAX_ART_HEIGHT = 480;
    private static final int MAX_ART_HEIGHT_ICON = 128;
    private static final int MAX_ART_WIDTH = 800;
    private static final int MAX_ART_WIDTH_ICON = 128;
    private static final int MAX_READ_LIMIT_PER_IMG = 1048576;

    @NotNull
    private LruCache<String, Bitmap[]> mCache = new LruCache<String, Bitmap[]>(RangesKt.coerceAtMost(MAX_ALBUM_ART_CACHE_SIZE, (int) RangesKt.coerceAtMost(2147483647L, Runtime.getRuntime().maxMemory() / ((long) 4)))) { // from class: com.lzx.starrysky.notification.imageloader.DefaultImageLoader.1
        @Override // androidx.collection.LruCache
        public int sizeOf(String key, Bitmap[] value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return value[0].getByteCount() + value[1].getByteCount();
        }
    };

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B3\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\n¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0003\"\u00020\u0002H\u0014¢\u0006\u0002\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\"\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015H\u0002J\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J$\u0010\u001e\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lzx/starrysky/notification/imageloader/DefaultImageLoader$BitmapAsyncTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "", "Landroid/graphics/Bitmap;", "artUrl", "", "listener", "Lcom/lzx/starrysky/notification/imageloader/ImageLoaderCallBack;", "mCache", "Landroidx/collection/LruCache;", "<init>", "(Ljava/lang/String;Lcom/lzx/starrysky/notification/imageloader/ImageLoaderCallBack;Landroidx/collection/LruCache;)V", "doInBackground", "voids", "([Ljava/lang/Void;)[Landroid/graphics/Bitmap;", "onPostExecute", "", "bitmaps", "([Landroid/graphics/Bitmap;)V", "findScaleFactor", "", "targetW", "targetH", "inputStream", "Ljava/io/InputStream;", "fetchAndRescaleBitmap", ShareConstants.MEDIA_URI, "width", "height", "scaleBitmap", "scaleFactor", "src", "maxWidth", "maxHeight", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BitmapAsyncTask extends AsyncTask<Void, Void, Bitmap[]> {

        @NotNull
        private final String artUrl;

        @Nullable
        private final ImageLoaderCallBack listener;

        @NotNull
        private final LruCache<String, Bitmap[]> mCache;

        private final Bitmap scaleBitmap(int scaleFactor, InputStream inputStream) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = scaleFactor;
            return BitmapFactory.decodeStream(inputStream, null, options);
        }

        public BitmapAsyncTask(@NotNull String artUrl, @Nullable ImageLoaderCallBack imageLoaderCallBack, @NotNull LruCache<String, Bitmap[]> mCache) {
            Intrinsics.checkNotNullParameter(artUrl, "artUrl");
            Intrinsics.checkNotNullParameter(mCache, "mCache");
            this.artUrl = artUrl;
            this.listener = imageLoaderCallBack;
            this.mCache = mCache;
        }

        private final Bitmap fetchAndRescaleBitmap(String uri, int width, int height) throws Throwable {
            BufferedInputStream bufferedInputStream;
            Throwable th;
            try {
                URLConnection uRLConnectionOpenConnection = new URL(uri).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                bufferedInputStream = new BufferedInputStream(((HttpURLConnection) uRLConnectionOpenConnection).getInputStream());
                try {
                    bufferedInputStream.mark(1048576);
                    int iFindScaleFactor = findScaleFactor(width, height, bufferedInputStream);
                    bufferedInputStream.reset();
                    Bitmap bitmapScaleBitmap = scaleBitmap(iFindScaleFactor, bufferedInputStream);
                    bufferedInputStream.close();
                    return bitmapScaleBitmap;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                bufferedInputStream = null;
                th = th3;
            }
        }

        private final int findScaleFactor(int targetW, int targetH, InputStream inputStream) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStream, null, options);
            return RangesKt.coerceAtMost(options.outWidth / targetW, options.outHeight / targetH);
        }

        @Override // android.os.AsyncTask
        @Nullable
        public Bitmap[] doInBackground(@NotNull Void... voids) throws Throwable {
            Intrinsics.checkNotNullParameter(voids, "voids");
            try {
                Bitmap bitmapFetchAndRescaleBitmap = fetchAndRescaleBitmap(this.artUrl, 800, DefaultImageLoader.MAX_ART_HEIGHT);
                Bitmap bitmapScaleBitmap = scaleBitmap(bitmapFetchAndRescaleBitmap, 128, 128);
                if (bitmapScaleBitmap != null && bitmapFetchAndRescaleBitmap != null) {
                    Bitmap[] bitmapArr = {bitmapFetchAndRescaleBitmap, bitmapScaleBitmap};
                    this.mCache.put(this.artUrl, bitmapArr);
                    return bitmapArr;
                }
            } catch (IOException unused) {
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(@Nullable Bitmap[] bitmaps) {
            ImageLoaderCallBack imageLoaderCallBack = this.listener;
            if (imageLoaderCallBack == null) {
                return;
            }
            if (bitmaps == null) {
                imageLoaderCallBack.onBitmapFailed(null);
            } else {
                imageLoaderCallBack.onBitmapLoaded(bitmaps[0]);
            }
        }

        private final Bitmap scaleBitmap(Bitmap src, int maxWidth, int maxHeight) {
            if (src == null || src.getWidth() <= 0 || src.getHeight() <= 0) {
                return null;
            }
            double dCoerceAtMost = RangesKt.coerceAtMost(((double) maxWidth) / ((double) src.getWidth()), ((double) maxHeight) / ((double) src.getHeight()));
            return Bitmap.createScaledBitmap(src, (int) (((double) src.getWidth()) * dCoerceAtMost), (int) (((double) src.getHeight()) * dCoerceAtMost), false);
        }
    }

    @Override // com.lzx.starrysky.notification.imageloader.ImageLoaderStrategy
    public void loadImage(@NotNull Context context, @Nullable String url, @NotNull ImageLoaderCallBack callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (url == null || url.length() == 0) {
            return;
        }
        Bitmap[] bitmapArr = this.mCache.get(url);
        if (bitmapArr != null) {
            callBack.onBitmapLoaded(bitmapArr[0]);
        } else {
            new BitmapAsyncTask(url, callBack, this.mCache).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }
}
