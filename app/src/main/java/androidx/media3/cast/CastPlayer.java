package androidx.media3.cast;

import android.content.Context;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.MediaRouter2$TransferCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Range;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.android.gms.cast.Cast;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaQueueItem;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.SessionManager;
import com.google.android.gms.cast.framework.SessionManagerListener;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@UnstableApi
public final class CastPlayer extends BasePlayer {
    private static final long[] EMPTY_TRACK_ID_ARRAY;
    public static final float MAX_SPEED_SUPPORTED = 2.0f;
    private static final int MAX_VOLUME = 20;
    public static final float MIN_SPEED_SUPPORTED = 0.5f;

    @VisibleForTesting
    static final Player.Commands PERMANENT_AVAILABLE_COMMANDS;
    private static final long PROGRESS_REPORT_PERIOD_MS = 1000;
    private static final String TAG = "CastPlayer";

    @Nullable
    private final Api30Impl api30Impl;
    private Player.Commands availableCommands;
    private final CastContext castContext;
    private final Cast.Listener castListener;

    @Nullable
    private CastSession castSession;
    private CastTimeline currentTimeline;
    private Tracks currentTracks;
    private int currentWindowIndex;
    private DeviceInfo deviceInfo;
    private int deviceVolume;
    private boolean isMuted;
    private long lastReportedPositionMs;
    private final ListenerSet<Player.Listener> listeners;
    private final long maxSeekToPreviousPositionMs;
    private final MediaItemConverter mediaItemConverter;
    private MediaMetadata mediaMetadata;

    @Nullable
    private Player.PositionInfo pendingMediaItemRemovalPosition;
    private int pendingSeekCount;
    private long pendingSeekPositionMs;
    private int pendingSeekWindowIndex;
    private final Timeline.Period period;
    private final StateHolder<Boolean> playWhenReady;
    private final StateHolder<PlaybackParameters> playbackParameters;
    private int playbackState;
    private MediaMetadata playlistMetadata;

    @Nullable
    private RemoteMediaClient remoteMediaClient;
    private final StateHolder<Integer> repeatMode;
    private final long seekBackIncrementMs;
    private final long seekForwardIncrementMs;
    private final SeekResultCallback seekResultCallback;

    @Nullable
    private SessionAvailabilityListener sessionAvailabilityListener;
    private final StatusListener statusListener;
    private final CastTimelineTracker timelineTracker;
    private final StateHolder<Float> volume;
    public static final DeviceInfo DEVICE_INFO_REMOTE_EMPTY = new DeviceInfo.Builder(1).setMaxVolume(20).build();
    private static final Range<Integer> RANGE_DEVICE_VOLUME = new Range<>(0, 20);
    private static final Range<Float> RANGE_VOLUME = new Range<>(Float.valueOf(0.0f), Float.valueOf(1.0f));

    @RequiresApi(30)
    public final class Api30Impl {
        private final MediaRouter2$RouteCallback emptyRouteCallback;
        private final Handler handler = new Handler(Looper.getMainLooper());
        private final MediaRouter2 mediaRouter2;
        private final MediaRouter2$TransferCallback transferCallback;

        public final class MediaRouter2RouteCallbackImpl extends MediaRouter2$RouteCallback {
            private MediaRouter2RouteCallbackImpl() {
            }
        }

        public final class MediaRouter2TransferCallbackImpl extends MediaRouter2$TransferCallback {
            private MediaRouter2TransferCallbackImpl() {
            }

            public void onStop(MediaRouter2.RoutingController routingController) {
                Api30Impl.this.updateDeviceInfo();
            }

            public void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
                Api30Impl.this.updateDeviceInfo();
            }
        }

        public Api30Impl(Context context) {
            this.mediaRouter2 = MediaRouter2.getInstance(context);
            this.transferCallback = new MediaRouter2TransferCallbackImpl();
            this.emptyRouteCallback = new MediaRouter2RouteCallbackImpl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateDeviceInfo() {
            DeviceInfo deviceInfo = CastPlayer.this.deviceInfo;
            final DeviceInfo deviceInfoFetchDeviceInfo = fetchDeviceInfo();
            CastPlayer.this.deviceInfo = deviceInfoFetchDeviceInfo;
            if (CastPlayer.this.deviceInfo.equals(deviceInfo)) {
                return;
            }
            CastPlayer.this.listeners.sendEvent(29, new ListenerSet.Event() { // from class: androidx.media3.cast.I11L
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onDeviceInfoChanged(deviceInfoFetchDeviceInfo);
                }
            });
        }

        public DeviceInfo fetchDeviceInfo() {
            List<MediaRouter2.RoutingController> controllers = this.mediaRouter2.getControllers();
            if (controllers.size() != 2) {
                return CastPlayer.DEVICE_INFO_REMOTE_EMPTY;
            }
            return new DeviceInfo.Builder(1).setMaxVolume(20).setRoutingControllerId(controllers.get(1).getId()).build();
        }

        public void initialize() {
            MediaRouter2 mediaRouter2 = this.mediaRouter2;
            Handler handler = this.handler;
            Objects.requireNonNull(handler);
            mediaRouter2.registerTransferCallback(new androidx.emoji2.text.IL1Iii(handler), this.transferCallback);
            MediaRouter2 mediaRouter22 = this.mediaRouter2;
            Handler handler2 = this.handler;
            Objects.requireNonNull(handler2);
            mediaRouter22.registerRouteCallback(new androidx.emoji2.text.IL1Iii(handler2), this.emptyRouteCallback, new RouteDiscoveryPreference.Builder(ImmutableList.of(), false).build());
        }

        public void release() {
            this.mediaRouter2.unregisterTransferCallback(this.transferCallback);
            this.mediaRouter2.unregisterRouteCallback(this.emptyRouteCallback);
            this.handler.removeCallbacksAndMessages(null);
        }
    }

    public final class CastListener extends Cast.Listener {
        private CastListener() {
        }

        @Override // com.google.android.gms.cast.Cast.Listener
        public void onVolumeChanged() {
            CastPlayer.this.updateDeviceVolumeAndNotifyIfChanged();
            CastPlayer.this.listeners.flushEvents();
        }
    }

    public final class SeekResultCallback implements ResultCallback<RemoteMediaClient.MediaChannelResult> {
        private SeekResultCallback() {
        }

        @Override // com.google.android.gms.common.api.ResultCallback
        public void onResult(RemoteMediaClient.MediaChannelResult mediaChannelResult) {
            int statusCode = mediaChannelResult.getStatus().getStatusCode();
            if (statusCode != 0 && statusCode != 2103) {
                Log.e(CastPlayer.TAG, "Seek failed. Error code " + statusCode + ": " + CastUtils.getLogString(statusCode));
            }
            if (CastPlayer.access$1306(CastPlayer.this) == 0) {
                CastPlayer castPlayer = CastPlayer.this;
                castPlayer.currentWindowIndex = castPlayer.pendingSeekWindowIndex;
                CastPlayer.this.pendingSeekWindowIndex = -1;
                CastPlayer.this.pendingSeekPositionMs = -9223372036854775807L;
            }
        }
    }

    public static final class StateHolder<T> {

        @Nullable
        public ResultCallback<RemoteMediaClient.MediaChannelResult> pendingResultCallback;
        public T value;

        public void clearPendingResultCallback() {
            this.pendingResultCallback = null;
        }

        public boolean acceptsUpdate(@Nullable ResultCallback<?> resultCallback) {
            return this.pendingResultCallback == resultCallback;
        }

        public StateHolder(T t) {
            this.value = t;
        }
    }

    public final class StatusListener extends RemoteMediaClient.Callback implements SessionManagerListener<CastSession>, RemoteMediaClient.ProgressListener {
        private StatusListener() {
        }

        @Override // com.google.android.gms.cast.framework.media.RemoteMediaClient.Callback
        public void onAdBreakStatusUpdated() {
        }

        @Override // com.google.android.gms.cast.framework.media.RemoteMediaClient.Callback
        public void onMetadataUpdated() {
        }

        @Override // com.google.android.gms.cast.framework.media.RemoteMediaClient.Callback
        public void onPreloadStatusUpdated() {
        }

        @Override // com.google.android.gms.cast.framework.media.RemoteMediaClient.Callback
        public void onSendingRemoteMediaRequest() {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionEnding(CastSession castSession) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionResuming(CastSession castSession, String str) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionStarting(CastSession castSession) {
        }

        @Override // com.google.android.gms.cast.framework.media.RemoteMediaClient.ProgressListener
        public void onProgressUpdated(long j, long j2) {
            CastPlayer.this.lastReportedPositionMs = j;
        }

        @Override // com.google.android.gms.cast.framework.media.RemoteMediaClient.Callback
        public void onQueueStatusUpdated() {
            CastPlayer.this.updateTimelineAndNotifyIfChanged();
            CastPlayer.this.listeners.flushEvents();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionEnded(CastSession castSession, int i) {
            CastPlayer.this.setCastSession(null);
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionResumeFailed(CastSession castSession, int i) {
            Log.e(CastPlayer.TAG, "Session resume failed. Error code " + i + ": " + CastUtils.getLogString(i));
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionResumed(CastSession castSession, boolean z) {
            CastPlayer.this.setCastSession(castSession);
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionStartFailed(CastSession castSession, int i) {
            Log.e(CastPlayer.TAG, "Session start failed. Error code " + i + ": " + CastUtils.getLogString(i));
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionStarted(CastSession castSession, String str) {
            CastPlayer.this.setCastSession(castSession);
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public void onSessionSuspended(CastSession castSession, int i) {
            CastPlayer.this.setCastSession(null);
        }

        @Override // com.google.android.gms.cast.framework.media.RemoteMediaClient.Callback
        public void onStatusUpdated() {
            CastPlayer.this.updateInternalStateAndNotifyIfChanged();
        }
    }

    public CastPlayer(CastContext castContext) {
        this(castContext, new DefaultMediaItemConverter());
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static /* synthetic */ void m2993ILl(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(0);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, 0);
    }

    public static /* synthetic */ void Lil(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(1);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, 1);
    }

    private static int fetchCurrentWindowIndex(@Nullable RemoteMediaClient remoteMediaClient, Timeline timeline) {
        if (remoteMediaClient == null) {
            return 0;
        }
        MediaQueueItem currentItem = remoteMediaClient.getCurrentItem();
        int indexOfPeriod = currentItem != null ? timeline.getIndexOfPeriod(Integer.valueOf(currentItem.getItemId())) : -1;
        if (indexOfPeriod == -1) {
            return 0;
        }
        return indexOfPeriod;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m2998iILLL1(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(4);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, 4);
    }

    private static boolean isTrackActive(long j, long[] jArr) {
        for (long j2 : jArr) {
            if (j2 == j) {
                return true;
            }
        }
        return false;
    }

    private boolean updateTracksAndSelectionsAndNotifyIfChanged() {
        if (this.remoteMediaClient == null) {
            return false;
        }
        MediaStatus mediaStatus = getMediaStatus();
        MediaInfo mediaInfo = mediaStatus != null ? mediaStatus.getMediaInfo() : null;
        List<MediaTrack> mediaTracks = mediaInfo != null ? mediaInfo.getMediaTracks() : null;
        if (mediaTracks == null || mediaTracks.isEmpty()) {
            Tracks tracks = Tracks.EMPTY;
            boolean zEquals = true ^ tracks.equals(this.currentTracks);
            this.currentTracks = tracks;
            return zEquals;
        }
        long[] activeTrackIds = mediaStatus.getActiveTrackIds();
        if (activeTrackIds == null) {
            activeTrackIds = EMPTY_TRACK_ID_ARRAY;
        }
        Tracks.Group[] groupArr = new Tracks.Group[mediaTracks.size()];
        for (int i = 0; i < mediaTracks.size(); i++) {
            MediaTrack mediaTrack = mediaTracks.get(i);
            groupArr[i] = new Tracks.Group(new TrackGroup(Integer.toString(i), CastUtils.mediaTrackToFormat(mediaTrack)), false, new int[]{4}, new boolean[]{isTrackActive(mediaTrack.getId(), activeTrackIds)});
        }
        Tracks tracks2 = new Tracks(ImmutableList.copyOf(groupArr));
        if (tracks2.equals(this.currentTracks)) {
            return false;
        }
        this.currentTracks = tracks2;
        return true;
    }

    @Override // androidx.media3.common.Player
    public void addMediaItems(int i, List<MediaItem> list) {
        Assertions.checkArgument(i >= 0);
        addMediaItemsInternal(list, i < this.currentTimeline.getWindowCount() ? ((Integer) this.currentTimeline.getWindow(i, this.window).uid).intValue() : 0);
    }

    @Override // androidx.media3.common.Player
    public void clearVideoSurface() {
    }

    @Override // androidx.media3.common.Player
    public void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
    }

    @Override // androidx.media3.common.Player
    public void clearVideoSurfaceView(@Nullable SurfaceView surfaceView) {
    }

    @Override // androidx.media3.common.Player
    public void clearVideoTextureView(@Nullable TextureView textureView) {
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public void decreaseDeviceVolume() {
        decreaseDeviceVolume(0);
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdGroupIndex() {
        return -1;
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdIndexInAdGroup() {
        return -1;
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackSuppressionReason() {
        return 0;
    }

    @Override // androidx.media3.common.Player
    @Nullable
    public PlaybackException getPlayerError() {
        return null;
    }

    @Override // androidx.media3.common.Player
    public boolean getShuffleModeEnabled() {
        return false;
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public void increaseDeviceVolume() {
        increaseDeviceVolume(0);
    }

    @Override // androidx.media3.common.Player
    public boolean isLoading() {
        return false;
    }

    @Override // androidx.media3.common.Player
    public boolean isPlayingAd() {
        return false;
    }

    @Override // androidx.media3.common.Player
    public void moveMediaItems(int i, int i2, int i3) {
        Assertions.checkArgument(i >= 0 && i <= i2 && i3 >= 0);
        int windowCount = this.currentTimeline.getWindowCount();
        int iMin = Math.min(i2, windowCount);
        int i4 = iMin - i;
        int iMin2 = Math.min(i3, windowCount - i4);
        if (i >= windowCount || i == iMin || i == iMin2) {
            return;
        }
        int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            iArr[i5] = ((Integer) this.currentTimeline.getWindow(i5 + i, this.window).uid).intValue();
        }
        moveMediaItemsInternal(iArr, i, iMin2);
    }

    @Override // androidx.media3.common.Player
    public void prepare() {
    }

    @Override // androidx.media3.common.Player
    public void removeMediaItems(int i, int i2) {
        Assertions.checkArgument(i >= 0 && i2 >= i);
        int windowCount = this.currentTimeline.getWindowCount();
        int iMin = Math.min(i2, windowCount);
        if (i >= windowCount || i == iMin) {
            return;
        }
        int i3 = iMin - i;
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = ((Integer) this.currentTimeline.getWindow(i4 + i, this.window).uid).intValue();
        }
        removeMediaItemsInternal(iArr);
    }

    @Override // androidx.media3.common.BasePlayer
    public void seekTo(int i, long j, int i2, boolean z) {
        if (i == -1) {
            return;
        }
        Assertions.checkArgument(i >= 0);
        if (this.currentTimeline.isEmpty() || i < this.currentTimeline.getWindowCount()) {
            MediaStatus mediaStatus = getMediaStatus();
            if (j == -9223372036854775807L) {
                j = 0;
            }
            if (mediaStatus != null) {
                if (getCurrentMediaItemIndex() != i) {
                    this.remoteMediaClient.queueJumpToItem(((Integer) this.currentTimeline.getPeriod(i, this.period).uid).intValue(), j, null).setResultCallback(this.seekResultCallback);
                } else {
                    this.remoteMediaClient.seek(j).setResultCallback(this.seekResultCallback);
                }
                final Player.PositionInfo currentPositionInfo = getCurrentPositionInfo();
                this.pendingSeekCount++;
                this.pendingSeekWindowIndex = i;
                this.pendingSeekPositionMs = j;
                final Player.PositionInfo currentPositionInfo2 = getCurrentPositionInfo();
                this.listeners.queueEvent(11, new ListenerSet.Event() { // from class: androidx.media3.cast.I11li1
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        CastPlayer.Lil(currentPositionInfo, currentPositionInfo2, (Player.Listener) obj);
                    }
                });
                if (currentPositionInfo.mediaItemIndex != currentPositionInfo2.mediaItemIndex) {
                    final MediaItem mediaItem = getCurrentTimeline().getWindow(i, this.window).mediaItem;
                    this.listeners.queueEvent(1, new ListenerSet.Event() { // from class: androidx.media3.cast.丨lL
                        @Override // androidx.media3.common.util.ListenerSet.Event
                        public final void invoke(Object obj) {
                            ((Player.Listener) obj).onMediaItemTransition(mediaItem, 2);
                        }
                    });
                    MediaMetadata mediaMetadata = this.mediaMetadata;
                    MediaMetadata mediaMetadataInternal = getMediaMetadataInternal();
                    this.mediaMetadata = mediaMetadataInternal;
                    if (!mediaMetadata.equals(mediaMetadataInternal)) {
                        this.listeners.queueEvent(14, new ListenerSet.Event() { // from class: androidx.media3.cast.ILil
                            @Override // androidx.media3.common.util.ListenerSet.Event
                            public final void invoke(Object obj) {
                                ((Player.Listener) obj).onMediaMetadataChanged(this.f23629IL1Iii.mediaMetadata);
                            }
                        });
                    }
                }
                updateAvailableCommandsAndNotifyIfChanged();
            }
            this.listeners.flushEvents();
        }
    }

    @Override // androidx.media3.common.Player
    public void setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public void setDeviceMuted(boolean z) {
        setDeviceMuted(z, 0);
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public void setDeviceVolume(@IntRange(from = 0) int i) {
        setDeviceVolume(i, 0);
    }

    @Override // androidx.media3.common.Player
    public void setMediaItems(List<MediaItem> list, boolean z) {
        setMediaItems(list, z ? 0 : getCurrentMediaItemIndex(), z ? -9223372036854775807L : getContentPosition());
    }

    @Override // androidx.media3.common.Player
    public void setShuffleModeEnabled(boolean z) {
    }

    @Override // androidx.media3.common.Player
    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurface(@Nullable Surface surface) {
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurfaceView(@Nullable SurfaceView surfaceView) {
    }

    @Override // androidx.media3.common.Player
    public void setVideoTextureView(@Nullable TextureView textureView) {
    }

    @Override // androidx.media3.common.Player
    public void stop() {
        this.playbackState = 1;
        RemoteMediaClient remoteMediaClient = this.remoteMediaClient;
        if (remoteMediaClient != null) {
            remoteMediaClient.stop();
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.cast");
        PERMANENT_AVAILABLE_COMMANDS = new Player.Commands.Builder().addAll(1, 2, 3, 4, 10, 23, 26, 34, 25, 33, 15, 13, 16, 17, 18, 19, 31, 20, 30, 32).build();
        EMPTY_TRACK_ID_ARRAY = new long[0];
    }

    public CastPlayer(CastContext castContext, MediaItemConverter mediaItemConverter) {
        this(castContext, mediaItemConverter, 5000L, 15000L);
    }

    public static /* synthetic */ int access$1306(CastPlayer castPlayer) {
        int i = castPlayer.pendingSeekCount - 1;
        castPlayer.pendingSeekCount = i;
        return i;
    }

    private void addMediaItemsInternal(List<MediaItem> list, int i) {
        if (this.remoteMediaClient == null || getMediaStatus() == null) {
            return;
        }
        MediaQueueItem[] mediaQueueItems = toMediaQueueItems(list);
        this.timelineTracker.onMediaItemsAdded(list, mediaQueueItems);
        this.remoteMediaClient.queueInsertItems(mediaQueueItems, i, null);
    }

    private static int getCastRepeatMode(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 1;
        }
        throw new IllegalArgumentException();
    }

    @Nullable
    private MediaStatus getMediaStatus() {
        RemoteMediaClient remoteMediaClient = this.remoteMediaClient;
        if (remoteMediaClient != null) {
            return remoteMediaClient.getMediaStatus();
        }
        return null;
    }

    private boolean isSetVolumeCommandAvailable() {
        MediaStatus mediaStatus;
        RemoteMediaClient remoteMediaClient = this.remoteMediaClient;
        if (remoteMediaClient == null || (mediaStatus = remoteMediaClient.getMediaStatus()) == null) {
            return false;
        }
        return mediaStatus.isMediaCommandSupported(4L);
    }

    private void moveMediaItemsInternal(int[] iArr, int i, int i2) {
        if (this.remoteMediaClient == null || getMediaStatus() == null) {
            return;
        }
        if (i < i2) {
            i2 += iArr.length;
        }
        this.remoteMediaClient.queueReorderItems(iArr, i2 < this.currentTimeline.getWindowCount() ? ((Integer) this.currentTimeline.getWindow(i2, this.window).uid).intValue() : 0, null);
    }

    @Nullable
    private PendingResult<RemoteMediaClient.MediaChannelResult> removeMediaItemsInternal(int[] iArr) {
        if (this.remoteMediaClient == null || getMediaStatus() == null) {
            return null;
        }
        Timeline currentTimeline = getCurrentTimeline();
        if (!currentTimeline.isEmpty()) {
            Object objCastNonNull = Util.castNonNull(currentTimeline.getPeriod(getCurrentPeriodIndex(), this.period, true).uid);
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (objCastNonNull.equals(Integer.valueOf(iArr[i]))) {
                    this.pendingMediaItemRemovalPosition = getCurrentPositionInfo();
                    break;
                }
                i++;
            }
        }
        return this.remoteMediaClient.queueRemoveItems(iArr, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCastSession(@Nullable CastSession castSession) {
        CastSession castSession2 = this.castSession;
        if (castSession2 != null) {
            castSession2.removeCastListener(this.castListener);
        }
        if (castSession != null) {
            castSession.addCastListener(this.castListener);
        }
        this.castSession = castSession;
        RemoteMediaClient remoteMediaClient = castSession != null ? castSession.getRemoteMediaClient() : null;
        RemoteMediaClient remoteMediaClient2 = this.remoteMediaClient;
        if (remoteMediaClient2 == remoteMediaClient) {
            return;
        }
        if (remoteMediaClient2 != null) {
            remoteMediaClient2.unregisterCallback(this.statusListener);
            this.remoteMediaClient.removeProgressListener(this.statusListener);
        }
        this.remoteMediaClient = remoteMediaClient;
        if (remoteMediaClient == null) {
            SessionAvailabilityListener sessionAvailabilityListener = this.sessionAvailabilityListener;
            if (sessionAvailabilityListener != null) {
                sessionAvailabilityListener.onCastSessionUnavailable();
                return;
            }
            return;
        }
        SessionAvailabilityListener sessionAvailabilityListener2 = this.sessionAvailabilityListener;
        if (sessionAvailabilityListener2 != null) {
            sessionAvailabilityListener2.onCastSessionAvailable();
        }
        remoteMediaClient.registerCallback(this.statusListener);
        remoteMediaClient.addProgressListener(this.statusListener, 1000L);
        updateInternalStateAndNotifyIfChanged();
    }

    private void setDeviceVolumeAndNotifyIfChanged(@IntRange(from = 0) final int i, final boolean z) {
        if (this.deviceVolume == i && this.isMuted == z) {
            return;
        }
        this.deviceVolume = i;
        this.isMuted = z;
        this.listeners.queueEvent(30, new ListenerSet.Event() { // from class: androidx.media3.cast.iIlLiL
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onDeviceVolumeChanged(i, z);
            }
        });
    }

    private void setMediaItemsInternal(List<MediaItem> list, int i, long j, int i2) {
        if (this.remoteMediaClient == null || list.isEmpty()) {
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        if (i == -1) {
            i = getCurrentMediaItemIndex();
            j = getCurrentPosition();
        }
        long j2 = j;
        if (!getCurrentTimeline().isEmpty()) {
            this.pendingMediaItemRemovalPosition = getCurrentPositionInfo();
        }
        MediaQueueItem[] mediaQueueItems = toMediaQueueItems(list);
        this.timelineTracker.onMediaItemsSet(list, mediaQueueItems);
        this.remoteMediaClient.queueLoad(mediaQueueItems, Math.min(i, list.size() - 1), getCastRepeatMode(i2), j2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setPlaybackParametersAndNotifyIfChanged(final PlaybackParameters playbackParameters) {
        if (this.playbackParameters.value.equals(playbackParameters)) {
            return;
        }
        this.playbackParameters.value = playbackParameters;
        this.listeners.queueEvent(12, new ListenerSet.Event() { // from class: androidx.media3.cast.IL1Iii
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onPlaybackParametersChanged(playbackParameters);
            }
        });
        updateAvailableCommandsAndNotifyIfChanged();
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.Boolean] */
    private void setPlayerStateAndNotifyIfChanged(final boolean z, final int i, final int i2) {
        final boolean z2 = false;
        boolean z3 = this.playbackState == 3 && this.playWhenReady.value.booleanValue();
        boolean z4 = this.playWhenReady.value.booleanValue() != z;
        boolean z5 = this.playbackState != i2;
        if (z4 || z5) {
            this.playbackState = i2;
            this.playWhenReady.value = Boolean.valueOf(z);
            this.listeners.queueEvent(-1, new ListenerSet.Event() { // from class: androidx.media3.cast.丨il
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlayerStateChanged(z, i2);
                }
            });
            if (z5) {
                this.listeners.queueEvent(4, new ListenerSet.Event() { // from class: androidx.media3.cast.ILL
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onPlaybackStateChanged(i2);
                    }
                });
            }
            if (z4) {
                this.listeners.queueEvent(5, new ListenerSet.Event() { // from class: androidx.media3.cast.Ll丨1
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onPlayWhenReadyChanged(z, i);
                    }
                });
            }
            if (i2 == 3 && z) {
                z2 = true;
            }
            if (z3 != z2) {
                this.listeners.queueEvent(7, new ListenerSet.Event() { // from class: androidx.media3.cast.IL丨丨l
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onIsPlayingChanged(z2);
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Integer] */
    private void setRepeatModeAndNotifyIfChanged(final int i) {
        if (this.repeatMode.value.intValue() != i) {
            this.repeatMode.value = Integer.valueOf(i);
            this.listeners.queueEvent(8, new ListenerSet.Event() { // from class: androidx.media3.cast.I1I
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onRepeatModeChanged(i);
                }
            });
            updateAvailableCommandsAndNotifyIfChanged();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Float] */
    private void setVolumeAndNotifyIfChanged(final float f) {
        if (this.volume.value.floatValue() != f) {
            this.volume.value = Float.valueOf(f);
            this.listeners.queueEvent(22, new ListenerSet.Event() { // from class: androidx.media3.cast.iIi1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onVolumeChanged(f);
                }
            });
            updateAvailableCommandsAndNotifyIfChanged();
        }
    }

    private void updateAvailableCommandsAndNotifyIfChanged() {
        Player.Commands commands = this.availableCommands;
        Player.Commands commandsBuild = Util.getAvailableCommands(this, PERMANENT_AVAILABLE_COMMANDS).buildUpon().addIf(22, isSetVolumeCommandAvailable()).addIf(24, isSetVolumeCommandAvailable()).build();
        this.availableCommands = commandsBuild;
        if (commandsBuild.equals(commands)) {
            return;
        }
        this.listeners.queueEvent(13, new ListenerSet.Event() { // from class: androidx.media3.cast.lI丨lii
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onAvailableCommandsChanged(this.f23645IL1Iii.availableCommands);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDeviceVolumeAndNotifyIfChanged() {
        CastSession castSession = this.castSession;
        if (castSession != null) {
            setDeviceVolumeAndNotifyIfChanged(((Integer) RANGE_DEVICE_VOLUME.clamp(Integer.valueOf((int) Math.round(castSession.getVolume() * 20.0d)))).intValue(), this.castSession.isMute());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInternalStateAndNotifyIfChanged() {
        if (this.remoteMediaClient == null) {
            return;
        }
        int i = this.currentWindowIndex;
        MediaMetadata mediaMetadata = this.mediaMetadata;
        Object obj = !getCurrentTimeline().isEmpty() ? getCurrentTimeline().getPeriod(i, this.period, true).uid : null;
        updatePlayerStateAndNotifyIfChanged(null);
        updateDeviceVolumeAndNotifyIfChanged();
        updateRepeatModeAndNotifyIfChanged(null);
        updateVolumeAndNotifyIfChanged(null);
        updatePlaybackRateAndNotifyIfChanged(null);
        boolean zUpdateTimelineAndNotifyIfChanged = updateTimelineAndNotifyIfChanged();
        Timeline currentTimeline = getCurrentTimeline();
        this.currentWindowIndex = fetchCurrentWindowIndex(this.remoteMediaClient, currentTimeline);
        this.mediaMetadata = getMediaMetadataInternal();
        Object obj2 = currentTimeline.isEmpty() ? null : currentTimeline.getPeriod(this.currentWindowIndex, this.period, true).uid;
        if (!zUpdateTimelineAndNotifyIfChanged && !Objects.equals(obj, obj2) && this.pendingSeekCount == 0) {
            currentTimeline.getPeriod(i, this.period, true);
            currentTimeline.getWindow(i, this.window);
            long durationMs = this.window.getDurationMs();
            Timeline.Window window = this.window;
            Object obj3 = window.uid;
            Timeline.Period period = this.period;
            int i2 = period.windowIndex;
            final Player.PositionInfo positionInfo = new Player.PositionInfo(obj3, i2, window.mediaItem, period.uid, i2, durationMs, durationMs, -1, -1);
            currentTimeline.getPeriod(this.currentWindowIndex, this.period, true);
            currentTimeline.getWindow(this.currentWindowIndex, this.window);
            Timeline.Window window2 = this.window;
            Object obj4 = window2.uid;
            Timeline.Period period2 = this.period;
            int i3 = period2.windowIndex;
            final Player.PositionInfo positionInfo2 = new Player.PositionInfo(obj4, i3, window2.mediaItem, period2.uid, i3, window2.getDefaultPositionMs(), this.window.getDefaultPositionMs(), -1, -1);
            this.listeners.queueEvent(11, new ListenerSet.Event() { // from class: androidx.media3.cast.I丨L
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj5) {
                    CastPlayer.m2993ILl(positionInfo, positionInfo2, (Player.Listener) obj5);
                }
            });
            this.listeners.queueEvent(1, new ListenerSet.Event() { // from class: androidx.media3.cast.l丨Li1LL
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj5) {
                    ((Player.Listener) obj5).onMediaItemTransition(this.f23647IL1Iii.getCurrentMediaItem(), 1);
                }
            });
        }
        if (updateTracksAndSelectionsAndNotifyIfChanged()) {
            this.listeners.queueEvent(2, new ListenerSet.Event() { // from class: androidx.media3.cast.iI丨LLL1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj5) {
                    ((Player.Listener) obj5).onTracksChanged(this.f23643IL1Iii.currentTracks);
                }
            });
        }
        if (!mediaMetadata.equals(this.mediaMetadata)) {
            this.listeners.queueEvent(14, new ListenerSet.Event() { // from class: androidx.media3.cast.I丨iL
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj5) {
                    ((Player.Listener) obj5).onMediaMetadataChanged(this.f23633IL1Iii.mediaMetadata);
                }
            });
        }
        updateAvailableCommandsAndNotifyIfChanged();
        this.listeners.flushEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlaybackRateAndNotifyIfChanged(@Nullable ResultCallback<?> resultCallback) {
        if (this.playbackParameters.acceptsUpdate(resultCallback)) {
            MediaStatus mediaStatus = this.remoteMediaClient.getMediaStatus();
            float playbackRate = mediaStatus != null ? (float) mediaStatus.getPlaybackRate() : PlaybackParameters.DEFAULT.speed;
            if (playbackRate > 0.0f) {
                setPlaybackParametersAndNotifyIfChanged(new PlaybackParameters(playbackRate));
            }
            this.playbackParameters.clearPendingResultCallback();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayerStateAndNotifyIfChanged(@Nullable ResultCallback<?> resultCallback) {
        boolean zBooleanValue = this.playWhenReady.value.booleanValue();
        if (this.playWhenReady.acceptsUpdate(resultCallback)) {
            zBooleanValue = !this.remoteMediaClient.isPaused();
            this.playWhenReady.clearPendingResultCallback();
        }
        setPlayerStateAndNotifyIfChanged(zBooleanValue, zBooleanValue != this.playWhenReady.value.booleanValue() ? 4 : 1, fetchPlaybackState(this.remoteMediaClient));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRepeatModeAndNotifyIfChanged(@Nullable ResultCallback<?> resultCallback) {
        if (this.repeatMode.acceptsUpdate(resultCallback)) {
            setRepeatModeAndNotifyIfChanged(fetchRepeatMode(this.remoteMediaClient));
            this.repeatMode.clearPendingResultCallback();
        }
    }

    private boolean updateTimeline() {
        CastTimeline castTimeline = this.currentTimeline;
        CastTimeline castTimeline2 = getMediaStatus() != null ? this.timelineTracker.getCastTimeline(this.remoteMediaClient) : CastTimeline.EMPTY_CAST_TIMELINE;
        this.currentTimeline = castTimeline2;
        boolean zEquals = castTimeline.equals(castTimeline2);
        boolean z = !zEquals;
        if (!zEquals) {
            this.currentWindowIndex = fetchCurrentWindowIndex(this.remoteMediaClient, this.currentTimeline);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean updateTimelineAndNotifyIfChanged() {
        CastTimeline castTimeline = this.currentTimeline;
        int i = this.currentWindowIndex;
        if (updateTimeline()) {
            final CastTimeline castTimeline2 = this.currentTimeline;
            this.listeners.queueEvent(0, new ListenerSet.Event() { // from class: androidx.media3.cast.lIi丨I
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onTimelineChanged(castTimeline2, 1);
                }
            });
            Timeline currentTimeline = getCurrentTimeline();
            boolean z = !castTimeline.isEmpty() && currentTimeline.getIndexOfPeriod(Util.castNonNull(castTimeline.getPeriod(i, this.period, true).uid)) == -1;
            if (z) {
                final Player.PositionInfo positionInfo = this.pendingMediaItemRemovalPosition;
                if (positionInfo != null) {
                    this.pendingMediaItemRemovalPosition = null;
                } else {
                    castTimeline.getPeriod(i, this.period, true);
                    castTimeline.getWindow(this.period.windowIndex, this.window);
                    Timeline.Window window = this.window;
                    Object obj = window.uid;
                    Timeline.Period period = this.period;
                    int i2 = period.windowIndex;
                    positionInfo = new Player.PositionInfo(obj, i2, window.mediaItem, period.uid, i2, getCurrentPosition(), getContentPosition(), -1, -1);
                }
                final Player.PositionInfo currentPositionInfo = getCurrentPositionInfo();
                this.listeners.queueEvent(11, new ListenerSet.Event() { // from class: androidx.media3.cast.Lil
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj2) {
                        CastPlayer.m2998iILLL1(positionInfo, currentPositionInfo, (Player.Listener) obj2);
                    }
                });
            }
            z = currentTimeline.isEmpty() != castTimeline.isEmpty() || z;
            if (z) {
                this.listeners.queueEvent(1, new ListenerSet.Event() { // from class: androidx.media3.cast.LlLI1
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj2) {
                        ((Player.Listener) obj2).onMediaItemTransition(this.f23636IL1Iii.getCurrentMediaItem(), 3);
                    }
                });
            }
            updateAvailableCommandsAndNotifyIfChanged();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVolumeAndNotifyIfChanged(@Nullable ResultCallback<?> resultCallback) {
        if (this.volume.acceptsUpdate(resultCallback)) {
            setVolumeAndNotifyIfChanged(((Float) RANGE_VOLUME.clamp(Float.valueOf(fetchVolume(this.remoteMediaClient)))).floatValue());
            this.volume.clearPendingResultCallback();
        }
    }

    @Override // androidx.media3.common.Player
    public void addListener(Player.Listener listener) {
        this.listeners.add(listener);
    }

    @Override // androidx.media3.common.Player
    public void clearVideoSurface(@Nullable Surface surface) {
    }

    @Override // androidx.media3.common.Player
    public void decreaseDeviceVolume(int i) {
        setDeviceVolume(getDeviceVolume() - 1, i);
    }

    @Override // androidx.media3.common.Player
    public AudioAttributes getAudioAttributes() {
        return AudioAttributes.DEFAULT;
    }

    @Override // androidx.media3.common.Player
    public Player.Commands getAvailableCommands() {
        return this.availableCommands;
    }

    @Override // androidx.media3.common.Player
    public CueGroup getCurrentCues() {
        return CueGroup.EMPTY_TIME_ZERO;
    }

    @Override // androidx.media3.common.Player
    public int getCurrentMediaItemIndex() {
        int i = this.pendingSeekWindowIndex;
        return i != -1 ? i : this.currentWindowIndex;
    }

    @Override // androidx.media3.common.Player
    public long getCurrentPosition() {
        long j = this.pendingSeekPositionMs;
        if (j != -9223372036854775807L) {
            return j;
        }
        RemoteMediaClient remoteMediaClient = this.remoteMediaClient;
        return remoteMediaClient != null ? remoteMediaClient.getApproximateStreamPosition() : this.lastReportedPositionMs;
    }

    @Override // androidx.media3.common.Player
    public Timeline getCurrentTimeline() {
        return this.currentTimeline;
    }

    @Override // androidx.media3.common.Player
    public Tracks getCurrentTracks() {
        return this.currentTracks;
    }

    @Override // androidx.media3.common.Player
    public DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    @Override // androidx.media3.common.Player
    public int getDeviceVolume() {
        return this.deviceVolume;
    }

    @Override // androidx.media3.common.Player
    public long getMaxSeekToPreviousPosition() {
        return this.maxSeekToPreviousPositionMs;
    }

    @Override // androidx.media3.common.Player
    public MediaMetadata getMediaMetadata() {
        return this.mediaMetadata;
    }

    @Override // androidx.media3.common.Player
    public boolean getPlayWhenReady() {
        return this.playWhenReady.value.booleanValue();
    }

    @Override // androidx.media3.common.Player
    public PlaybackParameters getPlaybackParameters() {
        return this.playbackParameters.value;
    }

    @Override // androidx.media3.common.Player
    public MediaMetadata getPlaylistMetadata() {
        return this.playlistMetadata;
    }

    @Override // androidx.media3.common.Player
    public int getRepeatMode() {
        return this.repeatMode.value.intValue();
    }

    @Override // androidx.media3.common.Player
    public long getSeekBackIncrement() {
        return this.seekBackIncrementMs;
    }

    @Override // androidx.media3.common.Player
    public long getSeekForwardIncrement() {
        return this.seekForwardIncrementMs;
    }

    @Override // androidx.media3.common.Player
    public Size getSurfaceSize() {
        return Size.UNKNOWN;
    }

    @Override // androidx.media3.common.Player
    public TrackSelectionParameters getTrackSelectionParameters() {
        return TrackSelectionParameters.DEFAULT;
    }

    @Override // androidx.media3.common.Player
    public VideoSize getVideoSize() {
        return VideoSize.UNKNOWN;
    }

    @Override // androidx.media3.common.Player
    public float getVolume() {
        return this.volume.value.floatValue();
    }

    @Override // androidx.media3.common.Player
    public void increaseDeviceVolume(int i) {
        setDeviceVolume(getDeviceVolume() + 1, i);
    }

    public boolean isCastSessionAvailable() {
        return this.remoteMediaClient != null;
    }

    @Override // androidx.media3.common.Player
    public boolean isDeviceMuted() {
        return this.isMuted;
    }

    @Override // androidx.media3.common.Player
    public void release() {
        Api30Impl api30Impl;
        if (Build.VERSION.SDK_INT >= 30 && (api30Impl = this.api30Impl) != null) {
            api30Impl.release();
        }
        SessionManager sessionManager = this.castContext.getSessionManager();
        sessionManager.removeSessionManagerListener(this.statusListener, CastSession.class);
        sessionManager.endCurrentSession(false);
    }

    @Override // androidx.media3.common.Player
    public void removeListener(Player.Listener listener) {
        this.listeners.remove(listener);
    }

    @Override // androidx.media3.common.Player
    public void replaceMediaItems(int i, int i2, List<MediaItem> list) {
        Assertions.checkArgument(i >= 0 && i <= i2);
        int windowCount = this.currentTimeline.getWindowCount();
        if (i > windowCount) {
            return;
        }
        int iMin = Math.min(i2, windowCount);
        addMediaItems(iMin, list);
        removeMediaItems(i, iMin);
    }

    @Override // androidx.media3.common.Player
    public void setDeviceMuted(boolean z, int i) {
        CastSession castSession = this.castSession;
        if (castSession == null) {
            return;
        }
        try {
            castSession.setMute(z);
            setDeviceVolumeAndNotifyIfChanged(this.deviceVolume, z);
            this.listeners.flushEvents();
        } catch (IOException e) {
            Log.w(TAG, "Ignoring setDeviceMuted due to exception", e);
        }
    }

    @Override // androidx.media3.common.Player
    public void setDeviceVolume(@IntRange(from = 0) int i, int i2) {
        if (this.castSession == null) {
            return;
        }
        int iIntValue = ((Integer) RANGE_DEVICE_VOLUME.clamp(Integer.valueOf(i))).intValue();
        try {
            this.castSession.setVolume(iIntValue / 20.0f);
            setDeviceVolumeAndNotifyIfChanged(iIntValue, this.isMuted);
            this.listeners.flushEvents();
        } catch (IOException e) {
            Log.w(TAG, "Ignoring setDeviceVolume due to exception", e);
        }
    }

    @Override // androidx.media3.common.Player
    public void setPlayWhenReady(boolean z) {
        if (this.remoteMediaClient == null) {
            return;
        }
        setPlayerStateAndNotifyIfChanged(z, 1, this.playbackState);
        this.listeners.flushEvents();
        PendingResult<RemoteMediaClient.MediaChannelResult> pendingResultPlay = z ? this.remoteMediaClient.play() : this.remoteMediaClient.pause();
        this.playWhenReady.pendingResultCallback = new ResultCallback<RemoteMediaClient.MediaChannelResult>() { // from class: androidx.media3.cast.CastPlayer.1
            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(RemoteMediaClient.MediaChannelResult mediaChannelResult) {
                if (CastPlayer.this.remoteMediaClient != null) {
                    CastPlayer.this.updatePlayerStateAndNotifyIfChanged(this);
                    CastPlayer.this.listeners.flushEvents();
                }
            }
        };
        pendingResultPlay.setResultCallback(this.playWhenReady.pendingResultCallback);
    }

    @Override // androidx.media3.common.Player
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (this.remoteMediaClient == null) {
            return;
        }
        setPlaybackParametersAndNotifyIfChanged(new PlaybackParameters(Util.constrainValue(playbackParameters.speed, 0.5f, 2.0f)));
        this.listeners.flushEvents();
        PendingResult<RemoteMediaClient.MediaChannelResult> playbackRate = this.remoteMediaClient.setPlaybackRate(r0.speed, null);
        this.playbackParameters.pendingResultCallback = new ResultCallback<RemoteMediaClient.MediaChannelResult>() { // from class: androidx.media3.cast.CastPlayer.2
            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(RemoteMediaClient.MediaChannelResult mediaChannelResult) {
                if (CastPlayer.this.remoteMediaClient != null) {
                    CastPlayer.this.updatePlaybackRateAndNotifyIfChanged(this);
                    CastPlayer.this.listeners.flushEvents();
                }
            }
        };
        playbackRate.setResultCallback(this.playbackParameters.pendingResultCallback);
    }

    @Override // androidx.media3.common.Player
    public void setRepeatMode(int i) {
        if (this.remoteMediaClient == null) {
            return;
        }
        setRepeatModeAndNotifyIfChanged(i);
        this.listeners.flushEvents();
        PendingResult<RemoteMediaClient.MediaChannelResult> pendingResultQueueSetRepeatMode = this.remoteMediaClient.queueSetRepeatMode(getCastRepeatMode(i), null);
        this.repeatMode.pendingResultCallback = new ResultCallback<RemoteMediaClient.MediaChannelResult>() { // from class: androidx.media3.cast.CastPlayer.3
            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(RemoteMediaClient.MediaChannelResult mediaChannelResult) {
                if (CastPlayer.this.remoteMediaClient != null) {
                    CastPlayer.this.updateRepeatModeAndNotifyIfChanged(this);
                    CastPlayer.this.listeners.flushEvents();
                }
            }
        };
        pendingResultQueueSetRepeatMode.setResultCallback(this.repeatMode.pendingResultCallback);
    }

    public void setSessionAvailabilityListener(@Nullable SessionAvailabilityListener sessionAvailabilityListener) {
        this.sessionAvailabilityListener = sessionAvailabilityListener;
    }

    @Override // androidx.media3.common.Player
    public void setVolume(float f) {
        if (this.remoteMediaClient == null) {
            return;
        }
        float fFloatValue = ((Float) RANGE_VOLUME.clamp(Float.valueOf(f))).floatValue();
        setVolumeAndNotifyIfChanged(fFloatValue);
        this.listeners.flushEvents();
        PendingResult<RemoteMediaClient.MediaChannelResult> streamVolume = this.remoteMediaClient.setStreamVolume(fFloatValue);
        this.volume.pendingResultCallback = new ResultCallback<RemoteMediaClient.MediaChannelResult>() { // from class: androidx.media3.cast.CastPlayer.4
            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(RemoteMediaClient.MediaChannelResult mediaChannelResult) {
                if (CastPlayer.this.remoteMediaClient != null) {
                    CastPlayer.this.updateVolumeAndNotifyIfChanged(this);
                    CastPlayer.this.listeners.flushEvents();
                }
            }
        };
        streamVolume.setResultCallback(this.volume.pendingResultCallback);
    }

    public CastPlayer(CastContext castContext, MediaItemConverter mediaItemConverter, @IntRange(from = 1) long j, @IntRange(from = 1) long j2) {
        this(null, castContext, mediaItemConverter, j, j2, 3000L);
    }

    private static int fetchPlaybackState(RemoteMediaClient remoteMediaClient) {
        int playerState = remoteMediaClient.getPlayerState();
        if (playerState == 2 || playerState == 3) {
            return 3;
        }
        if (playerState == 4 || playerState == 5) {
            return 2;
        }
        return 1;
    }

    private static int fetchRepeatMode(RemoteMediaClient remoteMediaClient) {
        MediaStatus mediaStatus = remoteMediaClient.getMediaStatus();
        int i = 0;
        if (mediaStatus == null) {
            return 0;
        }
        int queueRepeatMode = mediaStatus.getQueueRepeatMode();
        if (queueRepeatMode != 0) {
            i = 2;
            if (queueRepeatMode != 1) {
                if (queueRepeatMode == 2) {
                    return 1;
                }
                if (queueRepeatMode != 3) {
                    throw new IllegalStateException();
                }
            }
        }
        return i;
    }

    private static float fetchVolume(RemoteMediaClient remoteMediaClient) {
        MediaStatus mediaStatus = remoteMediaClient.getMediaStatus();
        if (mediaStatus == null) {
            return 1.0f;
        }
        return (float) mediaStatus.getStreamVolume();
    }

    private Player.PositionInfo getCurrentPositionInfo() {
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        Timeline currentTimeline = getCurrentTimeline();
        if (!currentTimeline.isEmpty()) {
            Object obj3 = currentTimeline.getPeriod(getCurrentPeriodIndex(), this.period, true).uid;
            obj = currentTimeline.getWindow(this.period.windowIndex, this.window).uid;
            obj2 = obj3;
            mediaItem = this.window.mediaItem;
        } else {
            obj = null;
            mediaItem = null;
            obj2 = null;
        }
        return new Player.PositionInfo(obj, getCurrentMediaItemIndex(), mediaItem, obj2, getCurrentPeriodIndex(), getCurrentPosition(), getContentPosition(), -1, -1);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static /* synthetic */ void m3001llL1ii(CastPlayer castPlayer, Player.Listener listener, FlagSet flagSet) {
        castPlayer.getClass();
        listener.onEvents(castPlayer, new Player.Events(flagSet));
    }

    private MediaQueueItem[] toMediaQueueItems(List<MediaItem> list) {
        MediaQueueItem[] mediaQueueItemArr = new MediaQueueItem[list.size()];
        for (int i = 0; i < list.size(); i++) {
            mediaQueueItemArr[i] = this.mediaItemConverter.toMediaQueueItem(list.get(i));
        }
        return mediaQueueItemArr;
    }

    @Override // androidx.media3.common.Player
    public Looper getApplicationLooper() {
        return Looper.getMainLooper();
    }

    @Override // androidx.media3.common.Player
    public long getBufferedPosition() {
        return getCurrentPosition();
    }

    @Override // androidx.media3.common.Player
    public long getContentBufferedPosition() {
        return getBufferedPosition();
    }

    @Override // androidx.media3.common.Player
    public long getContentPosition() {
        return getCurrentPosition();
    }

    @Override // androidx.media3.common.Player
    public int getCurrentPeriodIndex() {
        return getCurrentMediaItemIndex();
    }

    @Override // androidx.media3.common.Player
    public long getDuration() {
        return getContentDuration();
    }

    @Nullable
    public MediaQueueItem getItem(int i) {
        MediaStatus mediaStatus = getMediaStatus();
        if (mediaStatus != null && this.currentTimeline.getIndexOfPeriod(Integer.valueOf(i)) != -1) {
            return mediaStatus.getItemById(i);
        }
        return null;
    }

    public MediaMetadata getMediaMetadataInternal() {
        MediaItem currentMediaItem = getCurrentMediaItem();
        if (currentMediaItem != null) {
            return currentMediaItem.mediaMetadata;
        }
        return MediaMetadata.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackState() {
        if (getCurrentTimeline().isEmpty()) {
            return 1;
        }
        return this.playbackState;
    }

    @Override // androidx.media3.common.Player
    public long getTotalBufferedDuration() {
        long bufferedPosition = getBufferedPosition();
        long currentPosition = getCurrentPosition();
        if (bufferedPosition != -9223372036854775807L && currentPosition != -9223372036854775807L) {
            return bufferedPosition - currentPosition;
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        Assertions.checkNotNull(mediaMetadata);
        if (mediaMetadata.equals(this.playlistMetadata)) {
            return;
        }
        this.playlistMetadata = mediaMetadata;
        this.listeners.sendEvent(15, new ListenerSet.Event() { // from class: androidx.media3.cast.ll丨L1ii
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onPlaylistMetadataChanged(this.f23646IL1Iii.playlistMetadata);
            }
        });
    }

    public CastPlayer(@Nullable Context context, CastContext castContext, MediaItemConverter mediaItemConverter, @IntRange(from = 1) long j, @IntRange(from = 1) long j2, @IntRange(from = 0) long j3) {
        Assertions.checkArgument(j > 0 && j2 > 0);
        Assertions.checkArgument(j3 >= 0);
        this.castContext = castContext;
        this.mediaItemConverter = mediaItemConverter;
        this.seekBackIncrementMs = j;
        this.seekForwardIncrementMs = j2;
        this.maxSeekToPreviousPositionMs = j3;
        this.timelineTracker = new CastTimelineTracker(mediaItemConverter);
        this.period = new Timeline.Period();
        this.castListener = new CastListener();
        StatusListener statusListener = new StatusListener();
        this.statusListener = statusListener;
        this.seekResultCallback = new SeekResultCallback();
        this.listeners = new ListenerSet<>(Looper.getMainLooper(), Clock.DEFAULT, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.cast.L丨1丨1丨I
            @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
            public final void invoke(Object obj, FlagSet flagSet) {
                CastPlayer.m3001llL1ii(this.f23639IL1Iii, (Player.Listener) obj, flagSet);
            }
        });
        this.playWhenReady = new StateHolder<>(Boolean.FALSE);
        this.repeatMode = new StateHolder<>(0);
        this.deviceVolume = 20;
        this.volume = new StateHolder<>(Float.valueOf(1.0f));
        this.playbackParameters = new StateHolder<>(PlaybackParameters.DEFAULT);
        this.playbackState = 1;
        this.currentTimeline = CastTimeline.EMPTY_CAST_TIMELINE;
        MediaMetadata mediaMetadata = MediaMetadata.EMPTY;
        this.mediaMetadata = mediaMetadata;
        this.playlistMetadata = mediaMetadata;
        this.currentTracks = Tracks.EMPTY;
        this.availableCommands = new Player.Commands.Builder().addAll(PERMANENT_AVAILABLE_COMMANDS).build();
        this.pendingSeekWindowIndex = -1;
        this.pendingSeekPositionMs = -9223372036854775807L;
        SessionManager sessionManager = castContext.getSessionManager();
        sessionManager.addSessionManagerListener(statusListener, CastSession.class);
        setCastSession(sessionManager.getCurrentCastSession());
        updateInternalStateAndNotifyIfChanged();
        if (Build.VERSION.SDK_INT >= 30 && context != null) {
            Api30Impl api30Impl = new Api30Impl(context);
            this.api30Impl = api30Impl;
            api30Impl.initialize();
            this.deviceInfo = api30Impl.fetchDeviceInfo();
            return;
        }
        this.api30Impl = null;
        this.deviceInfo = DEVICE_INFO_REMOTE_EMPTY;
    }

    @Override // androidx.media3.common.Player
    public void setMediaItems(List<MediaItem> list, int i, long j) {
        setMediaItemsInternal(list, i, j, this.repeatMode.value.intValue());
    }
}
