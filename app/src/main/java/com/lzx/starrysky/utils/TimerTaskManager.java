package com.lzx.starrysky.utils;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0012\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\rJ\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\b\u0010\u0017\u001a\u00020\rH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lzx/starrysky/utils/TimerTaskManager;", "Landroidx/lifecycle/LifecycleObserver;", "<init>", "()V", "mExecutorService", "Ljava/util/concurrent/ScheduledExecutorService;", "mScheduleFuture", "Ljava/util/concurrent/ScheduledFuture;", "mUpdateProgressTask", "Ljava/lang/Runnable;", "isRunning", "", "startToUpdateProgress", "", "timeInternal", "", "setUpdateProgressTask", "task", "stopToUpdateProgress", "removeUpdateProgressTask", "bindLifecycle", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "onDestroy", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TimerTaskManager implements LifecycleObserver {
    private static final long PROGRESS_UPDATE_INITIAL_INTERVAL = 100;
    private static final long PROGRESS_UPDATE_INTERNAL = 1000;
    private boolean isRunning;

    @NotNull
    private final ScheduledExecutorService mExecutorService;

    @Nullable
    private ScheduledFuture<?> mScheduleFuture;

    @Nullable
    private Runnable mUpdateProgressTask;

    public static /* synthetic */ void startToUpdateProgress$default(TimerTaskManager timerTaskManager, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1000;
        }
        timerTaskManager.startToUpdateProgress(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startToUpdateProgress$lambda$1(TimerTaskManager timerTaskManager) {
        Runnable runnable = timerTaskManager.mUpdateProgressTask;
        if (runnable != null) {
            timerTaskManager.isRunning = true;
            MainLooper.INSTANCE.getInstance().post(runnable);
        }
    }

    @NotNull
    public final TimerTaskManager bindLifecycle(@Nullable Lifecycle lifecycle) {
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
        return this;
    }

    /* JADX INFO: renamed from: isRunning, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
    }

    public final void setUpdateProgressTask(@Nullable Runnable task) {
        this.mUpdateProgressTask = task;
    }

    public final void stopToUpdateProgress() {
        ScheduledFuture<?> scheduledFuture = this.mScheduleFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.isRunning = false;
    }

    public TimerTaskManager() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor(...)");
        this.mExecutorService = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        removeUpdateProgressTask();
    }

    public final void removeUpdateProgressTask() {
        stopToUpdateProgress();
        this.mExecutorService.shutdown();
        MainLooper.INSTANCE.getInstance().removeCallbacksAndMessages(null);
    }

    public final void startToUpdateProgress(long timeInternal) {
        stopToUpdateProgress();
        if (!this.mExecutorService.isShutdown()) {
            this.mScheduleFuture = this.mExecutorService.scheduleAtFixedRate(new Runnable() { // from class: com.lzx.starrysky.utils.I丨L
                @Override // java.lang.Runnable
                public final void run() {
                    TimerTaskManager.startToUpdateProgress$lambda$1(this.f8400ill);
                }
            }, 100L, timeInternal, TimeUnit.MILLISECONDS);
        }
    }
}
