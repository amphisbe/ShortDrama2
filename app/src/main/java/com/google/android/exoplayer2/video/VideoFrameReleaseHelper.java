package com.google.android.exoplayer2.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class VideoFrameReleaseHelper {
    private static final long MAX_ALLOWED_ADJUSTMENT_NS = 20000000;
    private static final int MINIMUM_FRAMES_WITHOUT_SYNC_TO_CLEAR_SURFACE_FRAME_RATE = 30;
    private static final long MINIMUM_MATCHING_FRAME_DURATION_FOR_HIGH_CONFIDENCE_NS = 5000000000L;
    private static final float MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_HIGH_CONFIDENCE = 0.02f;
    private static final float MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_LOW_CONFIDENCE = 1.0f;
    private static final String TAG = "VideoFrameReleaseHelper";
    private static final long VSYNC_OFFSET_PERCENTAGE = 80;
    private static final long VSYNC_SAMPLE_UPDATE_PERIOD_MS = 500;
    private int changeFrameRateStrategy;

    @Nullable
    private final DisplayHelper displayHelper;
    private float formatFrameRate;
    private long frameIndex;
    private final com.google.android.exoplayer2.video.ILil frameRateEstimator = new com.google.android.exoplayer2.video.ILil();
    private long lastAdjustedFrameIndex;
    private long lastAdjustedReleaseTimeNs;
    private long pendingLastAdjustedFrameIndex;
    private long pendingLastAdjustedReleaseTimeNs;
    private float playbackSpeed;
    private boolean started;

    @Nullable
    private Surface surface;
    private float surfaceMediaFrameRate;
    private float surfacePlaybackFrameRate;
    private long vsyncDurationNs;
    private long vsyncOffsetNs;

    @Nullable
    private final IL vsyncSampler;

    public interface DisplayHelper {

        public interface Listener {
            void onDefaultDisplayChanged(@Nullable Display display);
        }

        void IL1Iii();

        void ILil(Listener listener);
    }

    public static final class I1I implements DisplayHelper, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final DisplayManager f26330IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public DisplayHelper.Listener f26331ILil;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static DisplayHelper m5466IL(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new I1I(displayManager);
            }
            return null;
        }

        public final Display I1I() {
            return this.f26330IL1Iii.getDisplay(0);
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        public void IL1Iii() {
            this.f26330IL1Iii.unregisterDisplayListener(this);
            this.f26331ILil = null;
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        public void ILil(DisplayHelper.Listener listener) {
            this.f26331ILil = listener;
            this.f26330IL1Iii.registerDisplayListener(this, Util.createHandlerForCurrentLooper());
            listener.onDefaultDisplayChanged(I1I());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            DisplayHelper.Listener listener = this.f26331ILil;
            if (listener == null || i != 0) {
                return;
            }
            listener.onDefaultDisplayChanged(I1I());
        }

        public I1I(DisplayManager displayManager) {
            this.f26330IL1Iii = displayManager;
        }
    }

    public static final class IL1Iii {
        @DoNotInline
        public static void IL1Iii(Surface surface, float f) {
            try {
                surface.setFrameRate(f, f == 0.0f ? 0 : 1);
            } catch (IllegalStateException e) {
                Log.e(VideoFrameReleaseHelper.TAG, "Failed to call Surface.setFrameRate", e);
            }
        }
    }

    public static final class ILil implements DisplayHelper {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final WindowManager f26332IL1Iii;

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        public void IL1Iii() {
        }

        public static DisplayHelper I1I(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new ILil(windowManager);
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        public void ILil(DisplayHelper.Listener listener) {
            listener.onDefaultDisplayChanged(this.f26332IL1Iii.getDefaultDisplay());
        }

        public ILil(WindowManager windowManager) {
            this.f26332IL1Iii = windowManager;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.video.VideoFrameReleaseHelper$I丨L, reason: invalid class name */
    public static final class IL implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public static final IL f6213lliiI1 = new IL();

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f6214IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final HandlerThread f6215L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Choreographer f6216LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public volatile long f6217ill = -9223372036854775807L;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Handler f6218;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static IL m5467IL() {
            return f6213lliiI1;
        }

        public void IL1Iii() {
            this.f6218.sendEmptyMessage(1);
        }

        public final void ILil() {
            int i = this.f6214IIiI + 1;
            this.f6214IIiI = i;
            if (i == 1) {
                ((Choreographer) Assertions.checkNotNull(this.f6216LlIl)).postFrameCallback(this);
            }
        }

        public void Ilil() {
            this.f6218.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f6217ill = j;
            ((Choreographer) Assertions.checkNotNull(this.f6216LlIl)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                I1I();
                return true;
            }
            if (i == 1) {
                ILil();
                return true;
            }
            if (i != 2) {
                return false;
            }
            m5468lLi1LL();
            return true;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m5468lLi1LL() {
            int i = this.f6214IIiI - 1;
            this.f6214IIiI = i;
            if (i == 0) {
                ((Choreographer) Assertions.checkNotNull(this.f6216LlIl)).removeFrameCallback(this);
                this.f6217ill = -9223372036854775807L;
            }
        }

        public IL() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f6215L11 = handlerThread;
            handlerThread.start();
            Handler handlerCreateHandler = Util.createHandler(handlerThread.getLooper(), this);
            this.f6218 = handlerCreateHandler;
            handlerCreateHandler.sendEmptyMessage(0);
        }

        public final void I1I() {
            this.f6216LlIl = Choreographer.getInstance();
        }
    }

    private static boolean adjustmentAllowed(long j, long j2) {
        return Math.abs(j - j2) <= MAX_ALLOWED_ADJUSTMENT_NS;
    }

    @Nullable
    private static DisplayHelper maybeBuildDisplayHelper(@Nullable Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            displayHelperM5466IL = Util.SDK_INT >= 17 ? I1I.m5466IL(applicationContext) : null;
            if (displayHelperM5466IL == null) {
                return ILil.I1I(applicationContext);
            }
        }
        return displayHelperM5466IL;
    }

    public void onStarted() {
        this.started = true;
        resetAdjustment();
        updateSurfacePlaybackFrameRate(false);
    }

    public void onStopped() {
        this.started = false;
        clearSurfaceFrameRate();
    }

    private void clearSurfaceFrameRate() {
        Surface surface;
        if (Util.SDK_INT < 30 || (surface = this.surface) == null || this.changeFrameRateStrategy == Integer.MIN_VALUE || this.surfacePlaybackFrameRate == 0.0f) {
            return;
        }
        this.surfacePlaybackFrameRate = 0.0f;
        IL1Iii.IL1Iii(surface, 0.0f);
    }

    private static long closestVsync(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            long j6 = j3 + j5;
            j4 = j5;
            j5 = j6;
        }
        return j5 - j < j - j4 ? j5 : j4;
    }

    private void resetAdjustment() {
        this.frameIndex = 0L;
        this.lastAdjustedFrameIndex = -1L;
        this.pendingLastAdjustedFrameIndex = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDefaultDisplayRefreshRateParams(@Nullable Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.vsyncDurationNs = refreshRate;
            this.vsyncOffsetNs = (refreshRate * VSYNC_OFFSET_PERCENTAGE) / 100;
        } else {
            Log.w(TAG, "Unable to query display refresh rate");
            this.vsyncDurationNs = -9223372036854775807L;
            this.vsyncOffsetNs = -9223372036854775807L;
        }
    }

    private void updateSurfaceMediaFrameRate() {
        if (Util.SDK_INT < 30 || this.surface == null) {
            return;
        }
        float fILil = this.frameRateEstimator.Ilil() ? this.frameRateEstimator.ILil() : this.formatFrameRate;
        float f = this.surfaceMediaFrameRate;
        if (fILil == f) {
            return;
        }
        if (fILil != -1.0f && f != -1.0f) {
            if (Math.abs(fILil - this.surfaceMediaFrameRate) < ((!this.frameRateEstimator.Ilil() || this.frameRateEstimator.m5454IL() < MINIMUM_MATCHING_FRAME_DURATION_FOR_HIGH_CONFIDENCE_NS) ? 1.0f : MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_HIGH_CONFIDENCE)) {
                return;
            }
        } else if (fILil == -1.0f && this.frameRateEstimator.I1I() < 30) {
            return;
        }
        this.surfaceMediaFrameRate = fILil;
        updateSurfacePlaybackFrameRate(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void updateSurfacePlaybackFrameRate(boolean r4) {
        /*
            r3 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 30
            if (r0 < r1) goto L30
            android.view.Surface r0 = r3.surface
            if (r0 == 0) goto L30
            int r1 = r3.changeFrameRateStrategy
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L11
            goto L30
        L11:
            boolean r1 = r3.started
            if (r1 == 0) goto L21
            float r1 = r3.surfaceMediaFrameRate
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            float r2 = r3.playbackSpeed
            float r1 = r1 * r2
            goto L22
        L21:
            r1 = 0
        L22:
            if (r4 != 0) goto L2b
            float r4 = r3.surfacePlaybackFrameRate
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2b
            goto L30
        L2b:
            r3.surfacePlaybackFrameRate = r1
            com.google.android.exoplayer2.video.VideoFrameReleaseHelper.IL1Iii.IL1Iii(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.VideoFrameReleaseHelper.updateSurfacePlaybackFrameRate(boolean):void");
    }

    public long adjustReleaseTime(long j) {
        long j2;
        if (this.lastAdjustedFrameIndex == -1 || !this.frameRateEstimator.Ilil()) {
            j2 = j;
        } else {
            long jIL1Iii = this.lastAdjustedReleaseTimeNs + ((long) ((this.frameRateEstimator.IL1Iii() * (this.frameIndex - this.lastAdjustedFrameIndex)) / this.playbackSpeed));
            if (adjustmentAllowed(j, jIL1Iii)) {
                j2 = jIL1Iii;
            } else {
                resetAdjustment();
                j2 = j;
            }
        }
        this.pendingLastAdjustedFrameIndex = this.frameIndex;
        this.pendingLastAdjustedReleaseTimeNs = j2;
        IL il2 = this.vsyncSampler;
        if (il2 != null && this.vsyncDurationNs != -9223372036854775807L) {
            long j3 = il2.f6217ill;
            if (j3 != -9223372036854775807L) {
                return closestVsync(j2, j3, this.vsyncDurationNs) - this.vsyncOffsetNs;
            }
        }
        return j2;
    }

    public void onDisabled() {
        DisplayHelper displayHelper = this.displayHelper;
        if (displayHelper != null) {
            displayHelper.IL1Iii();
            ((IL) Assertions.checkNotNull(this.vsyncSampler)).Ilil();
        }
    }

    public void onEnabled() {
        if (this.displayHelper != null) {
            ((IL) Assertions.checkNotNull(this.vsyncSampler)).IL1Iii();
            this.displayHelper.ILil(new DisplayHelper.Listener() { // from class: com.google.android.exoplayer2.video.I1I
                @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper.Listener
                public final void onDefaultDisplayChanged(Display display) {
                    this.f26318IL1Iii.updateDefaultDisplayRefreshRateParams(display);
                }
            });
        }
    }

    public void onFormatChanged(float f) {
        this.formatFrameRate = f;
        this.frameRateEstimator.m5455iILLL1();
        updateSurfaceMediaFrameRate();
    }

    public void onNextFrame(long j) {
        long j2 = this.pendingLastAdjustedFrameIndex;
        if (j2 != -1) {
            this.lastAdjustedFrameIndex = j2;
            this.lastAdjustedReleaseTimeNs = this.pendingLastAdjustedReleaseTimeNs;
        }
        this.frameIndex++;
        this.frameRateEstimator.m5456lLi1LL(j * 1000);
        updateSurfaceMediaFrameRate();
    }

    public void onPlaybackSpeed(float f) {
        this.playbackSpeed = f;
        resetAdjustment();
        updateSurfacePlaybackFrameRate(false);
    }

    public void onSurfaceChanged(@Nullable Surface surface) {
        if (surface instanceof DummySurface) {
            surface = null;
        }
        if (this.surface == surface) {
            return;
        }
        clearSurfaceFrameRate();
        this.surface = surface;
        updateSurfacePlaybackFrameRate(true);
    }

    public void setChangeFrameRateStrategy(int i) {
        if (this.changeFrameRateStrategy == i) {
            return;
        }
        this.changeFrameRateStrategy = i;
        updateSurfacePlaybackFrameRate(true);
    }

    public VideoFrameReleaseHelper(@Nullable Context context) {
        IL ilM5467IL;
        DisplayHelper displayHelperMaybeBuildDisplayHelper = maybeBuildDisplayHelper(context);
        this.displayHelper = displayHelperMaybeBuildDisplayHelper;
        if (displayHelperMaybeBuildDisplayHelper != null) {
            ilM5467IL = IL.m5467IL();
        } else {
            ilM5467IL = null;
        }
        this.vsyncSampler = ilM5467IL;
        this.vsyncDurationNs = -9223372036854775807L;
        this.vsyncOffsetNs = -9223372036854775807L;
        this.formatFrameRate = -1.0f;
        this.playbackSpeed = 1.0f;
        this.changeFrameRateStrategy = 0;
    }

    public void onPositionReset() {
        resetAdjustment();
    }
}
