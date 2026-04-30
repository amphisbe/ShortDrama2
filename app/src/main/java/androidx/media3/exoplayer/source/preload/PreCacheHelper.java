package androidx.media3.exoplayer.source.preload;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.MediaItem;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.offline.DefaultDownloaderFactory;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.offline.Downloader;
import androidx.media3.exoplayer.offline.DownloaderFactory;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.PreCacheHelper;
import androidx.media3.exoplayer.util.ReleasableExecutor;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.greenrobot.osgi.service.application.ApplicationAdminPermission;
import p016IiL.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@UnstableApi
public final class PreCacheHelper {

    @VisibleForTesting
    static final int DEFAULT_MIN_RETRY_COUNT = 5;
    private final Handler applicationHandler = Util.createHandlerForCurrentOrMainLooper();

    @Nullable
    private DownloadCallback currentDownloadCallback;
    private final DownloadHelper.Factory downloadHelperFactory;
    private final DownloaderFactory downloaderFactory;

    @Nullable
    private final Listener listener;
    private final MediaItem mediaItem;
    private final Handler preCacheHandler;

    @Nullable
    private final MediaSource.Factory testMediaSourceFactory;

    public final class DownloadCallback implements DownloadHelper.Callback {
        private final DownloadHelper downloadHelper;

        @Nullable
        private Downloader downloader;

        @Nullable
        private Task downloaderTask;
        private final long durationMs;

        @GuardedBy(ApplicationAdminPermission.LOCK_ACTION)
        private boolean isCanceled;
        private boolean isPreparationOngoing;
        private final Object lock;

        @Nullable
        private DownloadRequest pendingDownloadRequest;

        @Nullable
        private final ReleasableExecutorSupplier releasableExecutorSupplier;
        private final long startPositionMs;

        public DownloadCallback(long j, long j2) {
            Assertions.checkState(Looper.myLooper() == PreCacheHelper.this.preCacheHandler.getLooper());
            this.lock = new Object();
            this.startPositionMs = j;
            this.durationMs = j2;
            if (PreCacheHelper.this.testMediaSourceFactory != null) {
                this.releasableExecutorSupplier = null;
                this.downloadHelper = PreCacheHelper.this.downloadHelperFactory.create(PreCacheHelper.this.testMediaSourceFactory.createMediaSource(PreCacheHelper.this.mediaItem));
            } else {
                ReleasableExecutorSupplier releasableExecutorSupplier = new ReleasableExecutorSupplier(PreCacheHelper.this.preCacheHandler);
                this.releasableExecutorSupplier = releasableExecutorSupplier;
                PreCacheHelper.this.downloadHelperFactory.setLoadExecutor(releasableExecutorSupplier);
                this.downloadHelper = PreCacheHelper.this.downloadHelperFactory.create(PreCacheHelper.this.mediaItem);
                releasableExecutorSupplier.setDownloadCallback(this);
            }
            this.isPreparationOngoing = true;
            this.downloadHelper.prepare(this);
        }

        public static /* synthetic */ void ILil(DownloadCallback downloadCallback, Consumer consumer) {
            synchronized (downloadCallback.lock) {
                try {
                    if (downloadCallback.isCanceled) {
                        return;
                    }
                    if (PreCacheHelper.this.listener != null) {
                        consumer.accept(PreCacheHelper.this.listener);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static /* synthetic */ void m3316IL(final DownloadCallback downloadCallback, final Task task) {
            if (task != downloadCallback.downloaderTask) {
                return;
            }
            downloadCallback.notifyListeners(new Consumer() { // from class: androidx.media3.exoplayer.source.preload.LL1IL
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    PreCacheHelper.DownloadCallback downloadCallback2 = this.f23954IL1Iii;
                    PreCacheHelper.Task task2 = task;
                    ((PreCacheHelper.Listener) obj).onPreCacheProgress(PreCacheHelper.this.mediaItem, task2.contentLength, task2.bytesDownloaded, task2.percentDownloaded);
                }
            });
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static /* synthetic */ void m3317iILLL1(final DownloadCallback downloadCallback, Task task) {
            if (task != downloadCallback.downloaderTask) {
                return;
            }
            downloadCallback.downloaderTask = null;
            final IOException iOException = task.finalException;
            if (task.isRemove || iOException == null) {
                return;
            }
            downloadCallback.notifyListeners(new Consumer() { // from class: androidx.media3.exoplayer.source.preload.llliI
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    PreCacheHelper.Listener listener = (PreCacheHelper.Listener) obj;
                    listener.onDownloadError(PreCacheHelper.this.mediaItem, iOException);
                }
            });
        }

        private void notifyListeners(final Consumer<Listener> consumer) {
            PreCacheHelper.this.applicationHandler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.丨丨丨1丨
                @Override // java.lang.Runnable
                public final void run() {
                    PreCacheHelper.DownloadCallback.ILil(this.f3058ill, consumer);
                }
            });
        }

        public void onDownloadProgress(final Task task) {
            PreCacheHelper.this.preCacheHandler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.L丨lLLL
                @Override // java.lang.Runnable
                public final void run() {
                    PreCacheHelper.DownloadCallback.m3316IL(this.f3041ill, task);
                }
            });
        }

        public void onDownloadStopped(final Task task) {
            PreCacheHelper.this.preCacheHandler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.L11丨丨丨1
                @Override // java.lang.Runnable
                public final void run() {
                    PreCacheHelper.DownloadCallback.m3317iILLL1(this.f3031ill, task);
                }
            });
        }

        public void cancel(boolean z) throws Throwable {
            boolean z2;
            if (Looper.myLooper() == PreCacheHelper.this.preCacheHandler.getLooper()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Assertions.checkState(z2);
            synchronized (this.lock) {
                try {
                    this.isCanceled = true;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            }
            this.pendingDownloadRequest = null;
            this.downloadHelper.release();
            Task task = this.downloaderTask;
            if (task == null || !task.isRemove) {
                Task task2 = this.downloaderTask;
                if (task2 != null) {
                    task2.cancel();
                }
                if (z && this.downloader != null) {
                    Task task3 = new Task(this.downloader, true, 5, this);
                    this.downloaderTask = task3;
                    task3.start();
                }
            }
        }

        public boolean isReusable(long j, long j2) {
            boolean z;
            Task task;
            boolean z2 = false;
            if (Looper.myLooper() == PreCacheHelper.this.preCacheHandler.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkState(z);
            synchronized (this.lock) {
                try {
                    if (!this.isCanceled && j == this.startPositionMs && j2 == this.durationMs && (this.isPreparationOngoing || ((task = this.downloaderTask) != null && !task.isRemove))) {
                        z2 = true;
                    }
                } finally {
                }
            }
            return z2;
        }

        public void maybeSubmitPendingDownloadRequest() {
            boolean z;
            if (Looper.myLooper() == PreCacheHelper.this.preCacheHandler.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkState(z);
            if (this.pendingDownloadRequest != null) {
                this.downloader = PreCacheHelper.this.downloaderFactory.createDownloader(this.pendingDownloadRequest);
                Task task = new Task(this.downloader, false, 5, this);
                this.downloaderTask = task;
                task.start();
                this.pendingDownloadRequest = null;
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadHelper.Callback
        public void onPrepareError(DownloadHelper downloadHelper, final IOException iOException) {
            boolean z;
            boolean z2 = true;
            if (Looper.myLooper() == PreCacheHelper.this.preCacheHandler.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkState(z);
            if (downloadHelper != this.downloadHelper) {
                z2 = false;
            }
            Assertions.checkState(z2);
            this.isPreparationOngoing = false;
            this.downloadHelper.release();
            notifyListeners(new Consumer() { // from class: androidx.media3.exoplayer.source.preload.lI丨II
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    PreCacheHelper.Listener listener = (PreCacheHelper.Listener) obj;
                    listener.onPrepareError(PreCacheHelper.this.mediaItem, iOException);
                }
            });
        }

        @Override // androidx.media3.exoplayer.offline.DownloadHelper.Callback
        public void onPrepared(DownloadHelper downloadHelper, boolean z) {
            boolean z2;
            boolean z3 = true;
            if (Looper.myLooper() == PreCacheHelper.this.preCacheHandler.getLooper()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Assertions.checkState(z2);
            if (downloadHelper != this.downloadHelper) {
                z3 = false;
            }
            Assertions.checkState(z3);
            this.isPreparationOngoing = false;
            DownloadRequest downloadRequest = downloadHelper.getDownloadRequest(null, this.startPositionMs, this.durationMs);
            this.downloadHelper.release();
            final MediaItem mediaItem = downloadRequest.toMediaItem(PreCacheHelper.this.mediaItem.buildUpon());
            notifyListeners(new Consumer() { // from class: androidx.media3.exoplayer.source.preload.丨l丨
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    PreCacheHelper.Listener listener = (PreCacheHelper.Listener) obj;
                    listener.onPrepared(PreCacheHelper.this.mediaItem, mediaItem);
                }
            });
            this.pendingDownloadRequest = downloadRequest;
            ReleasableExecutorSupplier releasableExecutorSupplier = this.releasableExecutorSupplier;
            if (releasableExecutorSupplier != null && !releasableExecutorSupplier.wereExecutorsReleased()) {
                return;
            }
            maybeSubmitPendingDownloadRequest();
        }
    }

    public static final class Factory {
        private final Cache cache;

        @Nullable
        private Listener listener;
        private final Looper preCacheLooper;
        private final RenderersFactory renderersFactory;
        private final DataSource.Factory upstreamDataSourceFactory;
        private TrackSelectionParameters trackSelectionParameters = TrackSelectionParameters.DEFAULT;
        private Executor downloadExecutor = new androidx.credentials.IL1Iii();

        public Factory(Context context, Cache cache, Looper looper) {
            this.cache = cache;
            this.preCacheLooper = looper;
            this.upstreamDataSourceFactory = new DefaultDataSource.Factory(context);
            this.renderersFactory = new DefaultRenderersFactory(context);
        }

        public PreCacheHelper create(MediaItem mediaItem) {
            CacheDataSource.Factory cache = new CacheDataSource.Factory().setUpstreamDataSourceFactory(this.upstreamDataSourceFactory).setCache(this.cache);
            return new PreCacheHelper(mediaItem, null, new DownloadHelper.Factory().setDataSourceFactory(cache).setRenderersFactory(this.renderersFactory).setTrackSelectionParameters(this.trackSelectionParameters), new DefaultDownloaderFactory(cache, this.downloadExecutor), this.preCacheLooper, this.listener);
        }

        public Factory setDownloadExecutor(Executor executor) {
            this.downloadExecutor = executor;
            return this;
        }

        public Factory setListener(@Nullable Listener listener) {
            this.listener = listener;
            return this;
        }

        public Factory setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
            this.trackSelectionParameters = trackSelectionParameters;
            return this;
        }

        public Factory(Context context, Cache cache, RenderersFactory renderersFactory, Looper looper) {
            this.cache = cache;
            this.preCacheLooper = looper;
            this.upstreamDataSourceFactory = new DefaultDataSource.Factory(context);
            this.renderersFactory = renderersFactory;
        }

        public Factory(Context context, Cache cache, DataSource.Factory factory, Looper looper) {
            this.cache = cache;
            this.preCacheLooper = looper;
            this.upstreamDataSourceFactory = factory;
            this.renderersFactory = new DefaultRenderersFactory(context);
        }

        public Factory(Cache cache, DataSource.Factory factory, RenderersFactory renderersFactory, Looper looper) {
            this.cache = cache;
            this.preCacheLooper = looper;
            this.upstreamDataSourceFactory = factory;
            this.renderersFactory = renderersFactory;
        }
    }

    public interface Listener {
        void onDownloadError(MediaItem mediaItem, IOException iOException);

        void onPreCacheProgress(MediaItem mediaItem, long j, long j2, float f);

        void onPrepareError(MediaItem mediaItem, IOException iOException);

        void onPrepared(MediaItem mediaItem, MediaItem mediaItem2);
    }

    public static final class ReleasableExecutorSupplier implements lL {
        private DownloadCallback downloadCallback;

        @GuardedBy("this")
        private int executorCount;
        private final Handler preCacheHandler;

        /* JADX INFO: Access modifiers changed from: private */
        public void onExecutorReleased() {
            synchronized (this) {
                try {
                    Assertions.checkState(this.executorCount > 0);
                    this.executorCount--;
                    if (wereExecutorsReleased()) {
                        this.preCacheHandler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.丨丨
                            @Override // java.lang.Runnable
                            public final void run() {
                                PreCacheHelper.ReleasableExecutorSupplier.ILil(this.f3057ill);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean wereExecutorsReleased() {
            boolean z;
            synchronized (this) {
                z = this.executorCount == 0;
            }
            return z;
        }

        private ReleasableExecutorSupplier(Handler handler) {
            this.preCacheHandler = handler;
        }

        @Override // p016IiL.lL
        public ReleasableSingleThreadExecutor get() {
            synchronized (this) {
                this.executorCount++;
            }
            return new ReleasableSingleThreadExecutor(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.llI
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3047ill.onExecutorReleased();
                }
            });
        }

        public void setDownloadCallback(DownloadCallback downloadCallback) {
            this.downloadCallback = downloadCallback;
        }

        public static /* synthetic */ void ILil(ReleasableExecutorSupplier releasableExecutorSupplier) {
            Assertions.checkState(releasableExecutorSupplier.wereExecutorsReleased());
            DownloadCallback downloadCallback = releasableExecutorSupplier.downloadCallback;
            if (downloadCallback != null) {
                downloadCallback.maybeSubmitPendingDownloadRequest();
            }
        }
    }

    public static final class ReleasableSingleThreadExecutor implements ReleasableExecutor {
        private final ExecutorService executor;
        private final Runnable releaseRunnable;

        private ReleasableSingleThreadExecutor(Runnable runnable) {
            this.executor = Util.newSingleThreadExecutor("PreCacheHelper:Loader");
            this.releaseRunnable = runnable;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.executor.execute(runnable);
        }

        @Override // androidx.media3.exoplayer.util.ReleasableExecutor
        public void release() {
            execute(this.releaseRunnable);
            this.executor.shutdown();
        }
    }

    public static class Task extends Thread implements Downloader.ProgressListener {
        private volatile long bytesDownloaded;
        private volatile long contentLength;

        @Nullable
        private DownloadCallback downloadCallback;
        private final Downloader downloader;

        @Nullable
        private volatile IOException finalException;
        private volatile boolean isCanceled;
        private final boolean isRemove;
        private final int minRetryCount;
        private volatile float percentDownloaded;

        public void cancel() {
            this.downloadCallback = null;
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            this.downloader.cancel();
            interrupt();
        }

        private Task(Downloader downloader, boolean z, int i, DownloadCallback downloadCallback) {
            this.downloader = downloader;
            this.isRemove = z;
            this.minRetryCount = i;
            this.downloadCallback = downloadCallback;
            this.contentLength = -1L;
        }

        private static int getRetryDelayMillis(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }

        @Override // androidx.media3.exoplayer.offline.Downloader.ProgressListener
        public void onProgress(long j, long j2, float f) {
            this.contentLength = j;
            this.bytesDownloaded = j2;
            this.percentDownloaded = f;
            DownloadCallback downloadCallback = this.downloadCallback;
            if (downloadCallback != null) {
                downloadCallback.onDownloadProgress(this);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    if (this.isRemove) {
                        this.downloader.remove();
                    } else {
                        long j = -1;
                        int i = 0;
                        while (!this.isCanceled) {
                            try {
                                this.downloader.download(this);
                                break;
                            } catch (IOException e) {
                                if (!this.isCanceled) {
                                    if (this.bytesDownloaded != j) {
                                        j = this.bytesDownloaded;
                                        i = 0;
                                    }
                                    i++;
                                    if (i > this.minRetryCount) {
                                        throw e;
                                    }
                                    Thread.sleep(getRetryDelayMillis(i));
                                }
                            }
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (CancellationException unused2) {
                }
            } catch (IOException e2) {
                this.finalException = e2;
            }
            DownloadCallback downloadCallback = this.downloadCallback;
            if (downloadCallback != null) {
                downloadCallback.onDownloadStopped(this);
            }
        }
    }

    public static /* synthetic */ void I1I(PreCacheHelper preCacheHelper, boolean z) throws Throwable {
        DownloadCallback downloadCallback = preCacheHelper.currentDownloadCallback;
        if (downloadCallback != null) {
            downloadCallback.cancel(z);
            preCacheHelper.currentDownloadCallback = null;
        }
        preCacheHelper.preCacheHandler.removeCallbacksAndMessages(null);
    }

    public static /* synthetic */ void IL1Iii(PreCacheHelper preCacheHelper) throws Throwable {
        DownloadCallback downloadCallback = preCacheHelper.currentDownloadCallback;
        if (downloadCallback != null) {
            downloadCallback.cancel(false);
        }
    }

    public static /* synthetic */ void ILil(PreCacheHelper preCacheHelper, long j, long j2) throws Throwable {
        DownloadCallback downloadCallback = preCacheHelper.currentDownloadCallback;
        if (downloadCallback == null || !downloadCallback.isReusable(j, j2)) {
            DownloadCallback downloadCallback2 = preCacheHelper.currentDownloadCallback;
            if (downloadCallback2 != null) {
                downloadCallback2.cancel(false);
            }
            preCacheHelper.currentDownloadCallback = preCacheHelper.new DownloadCallback(j, j2);
        }
    }

    public void preCache(final long j, final long j2) {
        this.preCacheHandler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.丨lL
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                PreCacheHelper.ILil(this.f3055ill, j, j2);
            }
        });
    }

    public void release(final boolean z) {
        this.preCacheHandler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.I11L
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                PreCacheHelper.I1I(this.f3019ill, z);
            }
        });
    }

    public void stop() {
        this.preCacheHandler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.I11li1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                PreCacheHelper.IL1Iii(this.f3021ill);
            }
        });
    }

    public PreCacheHelper(MediaItem mediaItem, @Nullable MediaSource.Factory factory, DownloadHelper.Factory factory2, DownloaderFactory downloaderFactory, Looper looper, @Nullable Listener listener) {
        this.mediaItem = mediaItem;
        this.testMediaSourceFactory = factory;
        this.downloadHelperFactory = factory2;
        this.downloaderFactory = downloaderFactory;
        this.listener = listener;
        this.preCacheHandler = Util.createHandler(looper, null);
    }
}
