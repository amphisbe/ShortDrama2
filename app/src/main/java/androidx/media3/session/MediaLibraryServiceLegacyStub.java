package androidx.media3.session;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.MediaLibraryServiceLegacyStub;
import androidx.media3.session.MediaSession;
import androidx.media3.session.legacy.MediaBrowserCompat;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.media3.session.legacy.MediaSessionManager;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.IiL;
import com.google.common.util.concurrent.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.greenrobot.osgi.service.application.ApplicationAdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
class MediaLibraryServiceLegacyStub extends MediaSessionServiceLegacyStub {
    private static final String TAG = "MLSLegacyStub";
    private final MediaSession.ControllerCb browserLegacyCbForBroadcast;
    private final MediaLibrarySessionImpl librarySessionImpl;

    public final class BrowserLegacyCb implements MediaSession.ControllerCb {
        private final MediaSessionManager.RemoteUserInfo remoteUserInfo;
        private final Object lock = new Object();

        @GuardedBy(ApplicationAdminPermission.LOCK_ACTION)
        private final List<SearchRequest> searchRequests = new ArrayList();

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onAudioAttributesChanged(int i, AudioAttributes audioAttributes) {
            iLLILi.IL1Iii(this, i, audioAttributes);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onAvailableCommandsChangedFromPlayer(int i, Player.Commands commands) {
            iLLILi.ILil(this, i, commands);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onAvailableCommandsChangedFromSession(int i, SessionCommands sessionCommands, Player.Commands commands) {
            iLLILi.I1I(this, i, sessionCommands, commands);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onDeviceInfoChanged(int i, DeviceInfo deviceInfo) {
            iLLILi.Ilil(this, i, deviceInfo);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onDeviceVolumeChanged(int i, int i2, boolean z) {
            iLLILi.m3591lLi1LL(this, i, i2, z);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onDisconnected(int i) {
            iLLILi.m3584iILLL1(this, i);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onError(int i, SessionError sessionError) {
            iLLILi.m3577IiL(this, i, sessionError);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onIsLoadingChanged(int i, boolean z) {
            iLLILi.m3582L11I(this, i, z);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onIsPlayingChanged(int i, boolean z) {
            iLLILi.m3593il(this, i, z);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onLibraryResult(int i, LibraryResult libraryResult) {
            iLLILi.ILL(this, i, libraryResult);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onMediaItemTransition(int i, MediaItem mediaItem, int i2) {
            iLLILi.m3580Ll1(this, i, mediaItem, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onMediaMetadataChanged(int i, MediaMetadata mediaMetadata) {
            iLLILi.m3587lIiI(this, i, mediaMetadata);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPeriodicSessionPositionInfoChanged(int i, SessionPositionInfo sessionPositionInfo, boolean z, boolean z2, int i2) {
            iLLILi.m3574ILl(this, i, sessionPositionInfo, z, z2, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlayWhenReadyChanged(int i, boolean z, int i2) {
            iLLILi.Lil(this, i, z, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlaybackParametersChanged(int i, PlaybackParameters playbackParameters) {
            iLLILi.LlLI1(this, i, playbackParameters);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlaybackStateChanged(int i, int i2, PlaybackException playbackException) {
            iLLILi.m3590llL1ii(this, i, i2, playbackException);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i, int i2) {
            iLLILi.m3589lIlii(this, i, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlayerChanged(int i, PlayerWrapper playerWrapper, PlayerWrapper playerWrapper2) {
            iLLILi.iIi1(this, i, playerWrapper, playerWrapper2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlayerError(int i, PlaybackException playbackException) {
            iLLILi.iIlLiL(this, i, playbackException);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlayerInfoChanged(int i, PlayerInfo playerInfo, Player.Commands commands, boolean z, boolean z2) {
            iLLILi.I11li1(this, i, playerInfo, commands, z, z2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlaylistMetadataChanged(int i, MediaMetadata mediaMetadata) {
            iLLILi.m3594lL(this, i, mediaMetadata);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPositionDiscontinuity(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i2) {
            iLLILi.I11L(this, i, positionInfo, positionInfo2, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onRenderedFirstFrame(int i) {
            iLLILi.llliI(this, i);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onRepeatModeChanged(int i, int i2) {
            iLLILi.m3595l(this, i, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSeekBackIncrementChanged(int i, long j) {
            iLLILi.m3583LlLLL(this, i, j);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSeekForwardIncrementChanged(int i, long j) {
            iLLILi.m3588lIII(this, i, j);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSessionActivityChanged(int i, PendingIntent pendingIntent) {
            iLLILi.LL1IL(this, i, pendingIntent);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSessionExtrasChanged(int i, Bundle bundle) {
            iLLILi.m3578L111(this, i, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSessionResult(int i, SessionResult sessionResult) {
            iLLILi.m3597LLlI1(this, i, sessionResult);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onShuffleModeEnabledChanged(int i, boolean z) {
            iLLILi.m3596(this, i, z);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onTimelineChanged(int i, Timeline timeline, int i2) {
            iLLILi.llI(this, i, timeline, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onTrackSelectionParametersChanged(int i, TrackSelectionParameters trackSelectionParameters) {
            iLLILi.m3586l1IIi1(this, i, trackSelectionParameters);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onTracksChanged(int i, Tracks tracks) {
            iLLILi.m3581L1l(this, i, tracks);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onVideoSizeChanged(int i, VideoSize videoSize) {
            iLLILi.m3592iILLl(this, i, videoSize);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onVolumeChanged(int i, float f) {
            iLLILi.m3575IIi(this, i, f);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void sendCustomCommand(int i, SessionCommand sessionCommand, Bundle bundle) {
            iLLILi.m3579LIll(this, i, sessionCommand, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void setCustomLayout(int i, List list) {
            iLLILi.m3585ill(this, i, list);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void setMediaButtonPreferences(int i, List list) {
            iLLILi.m3599(this, i, list);
        }

        public BrowserLegacyCb(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.remoteUserInfo = remoteUserInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void registerSearchRequest(MediaSession.ControllerInfo controllerInfo, String str, @Nullable Bundle bundle, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
            synchronized (this.lock) {
                this.searchRequests.add(new SearchRequest(controllerInfo, controllerInfo.getRemoteUserInfo(), str, bundle, result));
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BrowserLegacyCb) {
                return Objects.equals(this.remoteUserInfo, ((BrowserLegacyCb) obj).remoteUserInfo);
            }
            return false;
        }

        public int hashCode() {
            return ObjectsCompat.hash(this.remoteUserInfo);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onChildrenChanged(int i, String str, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) throws RemoteException {
            Bundle bundle = libraryParams != null ? libraryParams.extras : null;
            MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = MediaLibraryServiceLegacyStub.this;
            MediaSessionManager.RemoteUserInfo remoteUserInfo = this.remoteUserInfo;
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            mediaLibraryServiceLegacyStub.notifyChildrenChanged(remoteUserInfo, str, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSearchResultChanged(int i, String str, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) throws RemoteException {
            final ArrayList arrayList = new ArrayList();
            synchronized (this.lock) {
                try {
                    for (int size = this.searchRequests.size() - 1; size >= 0; size--) {
                        SearchRequest searchRequest = this.searchRequests.get(size);
                        if (Objects.equals(this.remoteUserInfo, searchRequest.remoteUserInfo) && searchRequest.query.equals(str)) {
                            arrayList.add(searchRequest);
                            this.searchRequests.remove(size);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    Util.postOrRun(MediaLibraryServiceLegacyStub.this.librarySessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.ii1IlLLL
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaLibraryServiceLegacyStub.BrowserLegacyCb.IL1Iii(this.f3306ill, arrayList);
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static /* synthetic */ void IL1Iii(BrowserLegacyCb browserLegacyCb, List list) {
            int i;
            int i2;
            int i3;
            int i4;
            browserLegacyCb.getClass();
            for (int i5 = 0; i5 < list.size(); i5++) {
                SearchRequest searchRequest = (SearchRequest) list.get(i5);
                Bundle bundle = searchRequest.extras;
                if (bundle != null) {
                    try {
                        bundle.setClassLoader(MediaLibraryServiceLegacyStub.this.librarySessionImpl.getContext().getClassLoader());
                        i = searchRequest.extras.getInt("android.media.browse.extra.PAGE", -1);
                        i2 = searchRequest.extras.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                    } catch (BadParcelableException unused) {
                        searchRequest.result.sendResult(null);
                        return;
                    }
                } else {
                    i = 0;
                    i2 = Integer.MAX_VALUE;
                }
                if (i >= 0 && i2 >= 1) {
                    i3 = i;
                    i4 = i2;
                } else {
                    i3 = 0;
                    i4 = Integer.MAX_VALUE;
                }
                MediaLibraryServiceLegacyStub.sendLibraryResultWithMediaItemsWhenReady(searchRequest.result, Util.transformFutureAsync(MediaLibraryServiceLegacyStub.this.librarySessionImpl.onGetSearchResultOnHandler(searchRequest.controller, searchRequest.query, i3, i4, LegacyConversions.convertToLibraryParams(MediaLibraryServiceLegacyStub.this.librarySessionImpl.getContext(), searchRequest.extras)), MediaLibraryServiceLegacyStub.this.createMediaItemsToBrowserItemsAsyncFunction()));
            }
        }
    }

    public final class BrowserLegacyCbForBroadcast implements MediaSession.ControllerCb {
        private BrowserLegacyCbForBroadcast() {
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onAudioAttributesChanged(int i, AudioAttributes audioAttributes) {
            iLLILi.IL1Iii(this, i, audioAttributes);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onAvailableCommandsChangedFromPlayer(int i, Player.Commands commands) {
            iLLILi.ILil(this, i, commands);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onAvailableCommandsChangedFromSession(int i, SessionCommands sessionCommands, Player.Commands commands) {
            iLLILi.I1I(this, i, sessionCommands, commands);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onDeviceInfoChanged(int i, DeviceInfo deviceInfo) {
            iLLILi.Ilil(this, i, deviceInfo);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onDeviceVolumeChanged(int i, int i2, boolean z) {
            iLLILi.m3591lLi1LL(this, i, i2, z);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onDisconnected(int i) {
            iLLILi.m3584iILLL1(this, i);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onError(int i, SessionError sessionError) {
            iLLILi.m3577IiL(this, i, sessionError);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onIsLoadingChanged(int i, boolean z) {
            iLLILi.m3582L11I(this, i, z);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onIsPlayingChanged(int i, boolean z) {
            iLLILi.m3593il(this, i, z);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onLibraryResult(int i, LibraryResult libraryResult) {
            iLLILi.ILL(this, i, libraryResult);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onMediaItemTransition(int i, MediaItem mediaItem, int i2) {
            iLLILi.m3580Ll1(this, i, mediaItem, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onMediaMetadataChanged(int i, MediaMetadata mediaMetadata) {
            iLLILi.m3587lIiI(this, i, mediaMetadata);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPeriodicSessionPositionInfoChanged(int i, SessionPositionInfo sessionPositionInfo, boolean z, boolean z2, int i2) {
            iLLILi.m3574ILl(this, i, sessionPositionInfo, z, z2, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlayWhenReadyChanged(int i, boolean z, int i2) {
            iLLILi.Lil(this, i, z, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlaybackParametersChanged(int i, PlaybackParameters playbackParameters) {
            iLLILi.LlLI1(this, i, playbackParameters);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlaybackStateChanged(int i, int i2, PlaybackException playbackException) {
            iLLILi.m3590llL1ii(this, i, i2, playbackException);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i, int i2) {
            iLLILi.m3589lIlii(this, i, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlayerChanged(int i, PlayerWrapper playerWrapper, PlayerWrapper playerWrapper2) {
            iLLILi.iIi1(this, i, playerWrapper, playerWrapper2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlayerError(int i, PlaybackException playbackException) {
            iLLILi.iIlLiL(this, i, playbackException);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlayerInfoChanged(int i, PlayerInfo playerInfo, Player.Commands commands, boolean z, boolean z2) {
            iLLILi.I11li1(this, i, playerInfo, commands, z, z2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPlaylistMetadataChanged(int i, MediaMetadata mediaMetadata) {
            iLLILi.m3594lL(this, i, mediaMetadata);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onPositionDiscontinuity(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i2) {
            iLLILi.I11L(this, i, positionInfo, positionInfo2, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onRenderedFirstFrame(int i) {
            iLLILi.llliI(this, i);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onRepeatModeChanged(int i, int i2) {
            iLLILi.m3595l(this, i, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSearchResultChanged(int i, String str, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) throws RemoteException {
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSeekBackIncrementChanged(int i, long j) {
            iLLILi.m3583LlLLL(this, i, j);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSeekForwardIncrementChanged(int i, long j) {
            iLLILi.m3588lIII(this, i, j);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSessionActivityChanged(int i, PendingIntent pendingIntent) {
            iLLILi.LL1IL(this, i, pendingIntent);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSessionExtrasChanged(int i, Bundle bundle) {
            iLLILi.m3578L111(this, i, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onSessionResult(int i, SessionResult sessionResult) {
            iLLILi.m3597LLlI1(this, i, sessionResult);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onShuffleModeEnabledChanged(int i, boolean z) {
            iLLILi.m3596(this, i, z);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onTimelineChanged(int i, Timeline timeline, int i2) {
            iLLILi.llI(this, i, timeline, i2);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onTrackSelectionParametersChanged(int i, TrackSelectionParameters trackSelectionParameters) {
            iLLILi.m3586l1IIi1(this, i, trackSelectionParameters);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onTracksChanged(int i, Tracks tracks) {
            iLLILi.m3581L1l(this, i, tracks);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onVideoSizeChanged(int i, VideoSize videoSize) {
            iLLILi.m3592iILLl(this, i, videoSize);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void onVolumeChanged(int i, float f) {
            iLLILi.m3575IIi(this, i, f);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void sendCustomCommand(int i, SessionCommand sessionCommand, Bundle bundle) {
            iLLILi.m3579LIll(this, i, sessionCommand, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void setCustomLayout(int i, List list) {
            iLLILi.m3585ill(this, i, list);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public /* synthetic */ void setMediaButtonPreferences(int i, List list) {
            iLLILi.m3599(this, i, list);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onChildrenChanged(int i, String str, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) throws RemoteException {
            Bundle bundle;
            if (libraryParams == null || (bundle = libraryParams.extras) == null) {
                MediaLibraryServiceLegacyStub.this.notifyChildrenChanged(str);
            } else {
                MediaLibraryServiceLegacyStub.this.notifyChildrenChanged(str, (Bundle) Util.castNonNull(bundle));
            }
        }
    }

    public static /* synthetic */ void LlLI1(com.google.common.util.concurrent.lL lLVar, MediaBrowserServiceCompat.Result result) {
        try {
            List list = (List) lLVar.get();
            result.sendResult(list == null ? null : MediaUtils.truncateListBySize(list, 262144));
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.w(TAG, "Library operation failed", e);
            result.sendResult(null);
        }
    }

    private static <T> void cancelAllFutures(List<com.google.common.util.concurrent.lL> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != null) {
                list.get(i).cancel(false);
            }
        }
    }

    private static <T> void ignoreFuture(Future<T> future) {
    }

    @Override // androidx.media3.session.MediaSessionServiceLegacyStub, androidx.media3.session.legacy.MediaBrowserServiceCompat
    public void onLoadChildren(@Nullable String str, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
        onLoadChildren(str, result, null);
    }

    public static class SearchRequest {
        public final MediaSession.ControllerInfo controller;

        @Nullable
        public final Bundle extras;
        public final String query;
        public final MediaSessionManager.RemoteUserInfo remoteUserInfo;
        public final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result;

        public SearchRequest(MediaSession.ControllerInfo controllerInfo, MediaSessionManager.RemoteUserInfo remoteUserInfo, String str, @Nullable Bundle bundle, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
            this.controller = controllerInfo;
            this.remoteUserInfo = remoteUserInfo;
            this.query = str;
            this.extras = bundle;
            this.result = result;
        }
    }

    private IiL createMediaItemToBrowserItemAsyncFunction() {
        return new IiL() { // from class: androidx.media3.session.i丨iIiiL
            @Override // com.google.common.util.concurrent.IiL
            public final com.google.common.util.concurrent.lL apply(Object obj) {
                return MediaLibraryServiceLegacyStub.m3449Ll1(this.f24294IL1Iii, (LibraryResult) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IiL createMediaItemsToBrowserItemsAsyncFunction() {
        return new IiL() { // from class: androidx.media3.session.I1LI11
            @Override // com.google.common.util.concurrent.IiL
            public final com.google.common.util.concurrent.lL apply(Object obj) {
                return MediaLibraryServiceLegacyStub.m3446ILl(this.f24022IL1Iii, (LibraryResult) obj);
            }
        };
    }

    private void handleBitmapFuturesAllCompletedAndSetOutputFuture(List<com.google.common.util.concurrent.lL> list, List<MediaItem> list2, com.google.common.util.concurrent.LL1IL ll1il) {
        Bitmap bitmap;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.google.common.util.concurrent.lL lLVar = list.get(i);
            if (lLVar != null) {
                try {
                    bitmap = (Bitmap) com.google.common.util.concurrent.LlLI1.ILil(lLVar);
                } catch (CancellationException | ExecutionException e) {
                    Log.d(TAG, "Failed to get bitmap", e);
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            arrayList.add(LegacyConversions.convertToBrowserItem(list2.get(i), bitmap));
        }
        ll1il.set(arrayList);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static /* synthetic */ void m3453llL1ii(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, AtomicReference atomicReference, MediaSession.ControllerInfo controllerInfo, MediaLibraryService.LibraryParams libraryParams, ConditionVariable conditionVariable) {
        atomicReference.set(mediaLibraryServiceLegacyStub.librarySessionImpl.onGetLibraryRootOnHandler(controllerInfo, libraryParams));
        conditionVariable.open();
    }

    private static void sendCustomActionResultWhenReady(final MediaBrowserServiceCompat.Result<Bundle> result, final com.google.common.util.concurrent.lL lLVar) {
        lLVar.addListener(new Runnable() { // from class: androidx.media3.session.iIl丨I
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibraryServiceLegacyStub.m3450L11I(lLVar, result);
            }
        }, l.IL1Iii());
    }

    private static void sendLibraryResultWithMediaItemWhenReady(final MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem> result, final com.google.common.util.concurrent.lL lLVar) {
        lLVar.addListener(new Runnable() { // from class: androidx.media3.session.liIl丨il
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibraryServiceLegacyStub.m3447IL(lLVar, result);
            }
        }, l.IL1Iii());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendLibraryResultWithMediaItemsWhenReady(final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result, final com.google.common.util.concurrent.lL lLVar) {
        lLVar.addListener(new Runnable() { // from class: androidx.media3.session.LIIiL
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibraryServiceLegacyStub.LlLI1(lLVar, result);
            }
        }, l.IL1Iii());
    }

    @Override // androidx.media3.session.MediaSessionServiceLegacyStub
    public MediaSession.ControllerInfo createControllerInfo(MediaSessionManager.RemoteUserInfo remoteUserInfo, Bundle bundle) {
        return new MediaSession.ControllerInfo(remoteUserInfo, 0, 0, getMediaSessionManager().isTrustedForMediaControl(remoteUserInfo), new BrowserLegacyCb(remoteUserInfo), bundle, LegacyConversions.extractMaxCommandsForMediaItemFromRootHints(bundle));
    }

    public MediaSession.ControllerCb getBrowserLegacyCbForBroadcast() {
        return this.browserLegacyCbForBroadcast;
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public void onLoadChildren(@Nullable final String str, final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result, @Nullable final Bundle bundle) {
        final MediaSession.ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            result.sendResult(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            result.detach();
            Util.postOrRun(this.librarySessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.liliiL1
                @Override // java.lang.Runnable
                public final void run() {
                    MediaLibraryServiceLegacyStub.m3451iILLL1(this.f3362ill, currentController, result, bundle, str);
                }
            });
            return;
        }
        Log.w(TAG, "onLoadChildren(): Ignoring empty parentId from " + currentController);
        result.sendResult(null);
    }

    public MediaLibraryServiceLegacyStub(MediaLibrarySessionImpl mediaLibrarySessionImpl) {
        super(mediaLibrarySessionImpl);
        this.librarySessionImpl = mediaLibrarySessionImpl;
        this.browserLegacyCbForBroadcast = new BrowserLegacyCbForBroadcast();
    }

    public static /* synthetic */ void I1I(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, MediaSession.ControllerInfo controllerInfo, String str) {
        if (!mediaLibraryServiceLegacyStub.getConnectedControllersManager().isSessionCommandAvailable(controllerInfo, SessionCommand.COMMAND_CODE_LIBRARY_UNSUBSCRIBE)) {
            return;
        }
        ignoreFuture(mediaLibraryServiceLegacyStub.librarySessionImpl.onUnsubscribeOnHandler(controllerInfo, str));
    }

    public static /* synthetic */ void ILL(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, MediaSession.ControllerInfo controllerInfo, MediaBrowserServiceCompat.Result result, String str) {
        if (!mediaLibraryServiceLegacyStub.getConnectedControllersManager().isSessionCommandAvailable(controllerInfo, SessionCommand.COMMAND_CODE_LIBRARY_GET_ITEM)) {
            result.sendResult(null);
        } else {
            sendLibraryResultWithMediaItemWhenReady(result, Util.transformFutureAsync(mediaLibraryServiceLegacyStub.librarySessionImpl.onGetItemOnHandler(controllerInfo, str), mediaLibraryServiceLegacyStub.createMediaItemToBrowserItemAsyncFunction()));
        }
    }

    public static /* synthetic */ void ILil(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, MediaSession.ControllerInfo controllerInfo, Bundle bundle, String str) {
        if (!mediaLibraryServiceLegacyStub.getConnectedControllersManager().isSessionCommandAvailable(controllerInfo, SessionCommand.COMMAND_CODE_LIBRARY_SUBSCRIBE)) {
            return;
        }
        ignoreFuture(mediaLibraryServiceLegacyStub.librarySessionImpl.onSubscribeOnHandler(controllerInfo, str, LegacyConversions.convertToLibraryParams(mediaLibraryServiceLegacyStub.librarySessionImpl.getContext(), bundle)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static /* synthetic */ com.google.common.util.concurrent.lL m3446ILl(final MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, LibraryResult libraryResult) {
        V v;
        mediaLibraryServiceLegacyStub.getClass();
        Assertions.checkNotNull(libraryResult, "LibraryResult must not be null");
        final com.google.common.util.concurrent.LL1IL ll1ilM6407ILl = com.google.common.util.concurrent.LL1IL.m6407ILl();
        if (libraryResult.resultCode == 0 && (v = libraryResult.value) != 0) {
            final ImmutableList immutableList = (ImmutableList) v;
            if (immutableList.isEmpty()) {
                ll1ilM6407ILl.set(new ArrayList());
                return ll1ilM6407ILl;
            }
            final ArrayList arrayList = new ArrayList();
            ll1ilM6407ILl.addListener(new Runnable() { // from class: androidx.media3.session.LiiLIiIL
                @Override // java.lang.Runnable
                public final void run() {
                    MediaLibraryServiceLegacyStub.m3448IiL(ll1ilM6407ILl, arrayList);
                }
            }, l.IL1Iii());
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            Runnable runnable = new Runnable() { // from class: androidx.media3.session.LliLiLl
                @Override // java.lang.Runnable
                public final void run() {
                    MediaLibraryServiceLegacyStub.m3454lLi1LL(this.f3265ill, atomicInteger, immutableList, arrayList, ll1ilM6407ILl);
                }
            };
            for (int i = 0; i < immutableList.size(); i++) {
                MediaMetadata mediaMetadata = ((MediaItem) immutableList.get(i)).mediaMetadata;
                if (mediaMetadata.artworkData == null) {
                    arrayList.add(null);
                    runnable.run();
                } else {
                    com.google.common.util.concurrent.lL lLVarDecodeBitmap = mediaLibraryServiceLegacyStub.librarySessionImpl.getBitmapLoader().decodeBitmap(mediaMetadata.artworkData);
                    arrayList.add(lLVarDecodeBitmap);
                    lLVarDecodeBitmap.addListener(runnable, l.IL1Iii());
                }
            }
            return ll1ilM6407ILl;
        }
        ll1ilM6407ILl.set(null);
        return ll1ilM6407ILl;
    }

    public static /* synthetic */ void Ilil(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, MediaSession.ControllerInfo controllerInfo, MediaBrowserServiceCompat.Result result, String str, Bundle bundle) {
        if (mediaLibraryServiceLegacyStub.getConnectedControllersManager().isSessionCommandAvailable(controllerInfo, SessionCommand.COMMAND_CODE_LIBRARY_SEARCH)) {
            ((BrowserLegacyCb) Assertions.checkStateNotNull(controllerInfo.getControllerCb())).registerSearchRequest(controllerInfo, str, bundle, result);
            ignoreFuture(mediaLibraryServiceLegacyStub.librarySessionImpl.onSearchOnHandler(controllerInfo, str, LegacyConversions.convertToLibraryParams(mediaLibraryServiceLegacyStub.librarySessionImpl.getContext(), bundle)));
            return;
        }
        result.sendResult(null);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ void m3447IL(com.google.common.util.concurrent.lL lLVar, MediaBrowserServiceCompat.Result result) {
        try {
            result.sendResult((MediaBrowserCompat.MediaItem) lLVar.get());
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.w(TAG, "Library operation failed", e);
            result.sendResult(null);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ void m3448IiL(com.google.common.util.concurrent.LL1IL ll1il, List list) {
        if (ll1il.isCancelled()) {
            cancelAllFutures(list);
        }
    }

    public static /* synthetic */ void Lil(com.google.common.util.concurrent.lL lLVar, com.google.common.util.concurrent.LL1IL ll1il, MediaItem mediaItem) {
        Bitmap bitmap;
        try {
            bitmap = (Bitmap) com.google.common.util.concurrent.LlLI1.ILil(lLVar);
        } catch (CancellationException | ExecutionException e) {
            Log.d(TAG, "failed to get bitmap", e);
            bitmap = null;
        }
        ll1il.set(LegacyConversions.convertToBrowserItem(mediaItem, bitmap));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static /* synthetic */ com.google.common.util.concurrent.lL m3449Ll1(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, LibraryResult libraryResult) {
        V v;
        mediaLibraryServiceLegacyStub.getClass();
        Assertions.checkNotNull(libraryResult, "LibraryResult must not be null");
        final com.google.common.util.concurrent.LL1IL ll1ilM6407ILl = com.google.common.util.concurrent.LL1IL.m6407ILl();
        if (libraryResult.resultCode == 0 && (v = libraryResult.value) != 0) {
            final MediaItem mediaItem = (MediaItem) v;
            MediaMetadata mediaMetadata = mediaItem.mediaMetadata;
            if (mediaMetadata.artworkData == null) {
                ll1ilM6407ILl.set(LegacyConversions.convertToBrowserItem(mediaItem, null));
                return ll1ilM6407ILl;
            }
            final com.google.common.util.concurrent.lL lLVarDecodeBitmap = mediaLibraryServiceLegacyStub.librarySessionImpl.getBitmapLoader().decodeBitmap(mediaMetadata.artworkData);
            ll1ilM6407ILl.addListener(new Runnable() { // from class: androidx.media3.session.ilIlIiI
                @Override // java.lang.Runnable
                public final void run() {
                    MediaLibraryServiceLegacyStub.m3455il(ll1ilM6407ILl, lLVarDecodeBitmap);
                }
            }, l.IL1Iii());
            lLVarDecodeBitmap.addListener(new Runnable() { // from class: androidx.media3.session.丨l丨ILiL
                @Override // java.lang.Runnable
                public final void run() {
                    MediaLibraryServiceLegacyStub.Lil(lLVarDecodeBitmap, ll1ilM6407ILl, mediaItem);
                }
            }, l.IL1Iii());
            return ll1ilM6407ILl;
        }
        ll1ilM6407ILl.set(null);
        return ll1ilM6407ILl;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ void m3450L11I(com.google.common.util.concurrent.lL lLVar, MediaBrowserServiceCompat.Result result) {
        try {
            result.sendResult(((SessionResult) Assertions.checkNotNull((SessionResult) lLVar.get(), "SessionResult must not be null")).extras);
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.w(TAG, "Custom action failed", e);
            result.sendError(null);
        }
    }

    @Nullable
    private MediaSession.ControllerInfo getCurrentController() {
        return getConnectedControllersManager().getController(getCurrentBrowserInfo());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void m3451iILLL1(androidx.media3.session.MediaLibraryServiceLegacyStub r7, androidx.media3.session.MediaSession.ControllerInfo r8, androidx.media3.session.legacy.MediaBrowserServiceCompat.Result r9, android.os.Bundle r10, java.lang.String r11) {
        /*
            androidx.media3.session.ConnectedControllersManager r0 = r7.getConnectedControllersManager()
            r1 = 50003(0xc353, float:7.0069E-41)
            boolean r0 = r0.isSessionCommandAvailable(r8, r1)
            if (r0 != 0) goto L12
            r7 = 0
            r9.sendResult(r7)
            return
        L12:
            if (r10 == 0) goto L54
            androidx.media3.session.MediaLibrarySessionImpl r0 = r7.librarySessionImpl
            android.content.Context r0 = r0.getContext()
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r10.setClassLoader(r0)
            java.lang.String r0 = "android.media.browse.extra.PAGE"
            int r4 = r10.getInt(r0)     // Catch: android.os.BadParcelableException -> L54
            java.lang.String r0 = "android.media.browse.extra.PAGE_SIZE"
            int r5 = r10.getInt(r0)     // Catch: android.os.BadParcelableException -> L54
            if (r4 < 0) goto L54
            if (r5 <= 0) goto L54
            androidx.media3.session.MediaLibrarySessionImpl r0 = r7.librarySessionImpl     // Catch: android.os.BadParcelableException -> L54
            android.content.Context r0 = r0.getContext()     // Catch: android.os.BadParcelableException -> L54
            androidx.media3.session.MediaLibraryService$LibraryParams r6 = androidx.media3.session.LegacyConversions.convertToLibraryParams(r0, r10)     // Catch: android.os.BadParcelableException -> L54
            androidx.media3.session.MediaLibrarySessionImpl r1 = r7.librarySessionImpl     // Catch: android.os.BadParcelableException -> L54
            r2 = r8
            r3 = r11
            com.google.common.util.concurrent.丨lL r8 = r1.onGetChildrenOnHandler(r2, r3, r4, r5, r6)     // Catch: android.os.BadParcelableException -> L51
            r1 = r2
            r2 = r3
            com.google.common.util.concurrent.I丨iL r10 = r7.createMediaItemsToBrowserItemsAsyncFunction()     // Catch: android.os.BadParcelableException -> L56
            com.google.common.util.concurrent.丨lL r8 = androidx.media3.common.util.Util.transformFutureAsync(r8, r10)     // Catch: android.os.BadParcelableException -> L56
            sendLibraryResultWithMediaItemsWhenReady(r9, r8)     // Catch: android.os.BadParcelableException -> L56
            return
        L51:
            r1 = r2
            r2 = r3
            goto L56
        L54:
            r1 = r8
            r2 = r11
        L56:
            androidx.media3.session.MediaLibrarySessionImpl r0 = r7.librarySessionImpl
            r5 = 0
            r3 = 0
            r4 = 2147483647(0x7fffffff, float:NaN)
            com.google.common.util.concurrent.丨lL r8 = r0.onGetChildrenOnHandler(r1, r2, r3, r4, r5)
            com.google.common.util.concurrent.I丨iL r7 = r7.createMediaItemsToBrowserItemsAsyncFunction()
            com.google.common.util.concurrent.丨lL r7 = androidx.media3.common.util.Util.transformFutureAsync(r8, r7)
            sendLibraryResultWithMediaItemsWhenReady(r9, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaLibraryServiceLegacyStub.m3451iILLL1(androidx.media3.session.MediaLibraryServiceLegacyStub, androidx.media3.session.MediaSession$ControllerInfo, androidx.media3.session.legacy.MediaBrowserServiceCompat$Result, android.os.Bundle, java.lang.String):void");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ void m3452lIiI(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, String str, MediaSession.ControllerInfo controllerInfo, MediaBrowserServiceCompat.Result result, Bundle bundle) {
        mediaLibraryServiceLegacyStub.getClass();
        SessionCommand sessionCommand = new SessionCommand(str, Bundle.EMPTY);
        if (!mediaLibraryServiceLegacyStub.getConnectedControllersManager().isSessionCommandAvailable(controllerInfo, sessionCommand)) {
            result.sendError(null);
        } else {
            sendCustomActionResultWhenReady(result, mediaLibraryServiceLegacyStub.librarySessionImpl.onCustomCommandOnHandler(controllerInfo, sessionCommand, bundle));
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ void m3454lLi1LL(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, AtomicInteger atomicInteger, ImmutableList immutableList, List list, com.google.common.util.concurrent.LL1IL ll1il) {
        mediaLibraryServiceLegacyStub.getClass();
        if (atomicInteger.incrementAndGet() == immutableList.size()) {
            mediaLibraryServiceLegacyStub.handleBitmapFuturesAllCompletedAndSetOutputFuture(list, immutableList, ll1il);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static /* synthetic */ void m3455il(com.google.common.util.concurrent.LL1IL ll1il, com.google.common.util.concurrent.lL lLVar) {
        if (ll1il.isCancelled()) {
            lLVar.cancel(false);
        }
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public void onCustomAction(final String str, final Bundle bundle, final MediaBrowserServiceCompat.Result<Bundle> result) {
        final MediaSession.ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            result.sendError(null);
        } else {
            result.detach();
            Util.postOrRun(this.librarySessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.i1IlIiLI
                @Override // java.lang.Runnable
                public final void run() {
                    MediaLibraryServiceLegacyStub.m3452lIiI(this.f3285ill, str, currentController, result, bundle);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.session.MediaSessionServiceLegacyStub, androidx.media3.session.legacy.MediaBrowserServiceCompat
    @Nullable
    public MediaBrowserServiceCompat.BrowserRoot onGetRoot(@Nullable String str, int i, @Nullable Bundle bundle) {
        final MediaSession.ControllerInfo currentController;
        LibraryResult libraryResult;
        Bundle bundle2;
        if (super.onGetRoot(str, i, bundle) == null || (currentController = getCurrentController()) == null || !getConnectedControllersManager().isSessionCommandAvailable(currentController, 50000)) {
            return null;
        }
        final MediaLibraryService.LibraryParams libraryParamsConvertToLibraryParams = LegacyConversions.convertToLibraryParams(this.librarySessionImpl.getContext(), bundle);
        final AtomicReference atomicReference = new AtomicReference();
        final ConditionVariable conditionVariable = new ConditionVariable();
        Util.postOrRun(this.librarySessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.i丨丨L
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibraryServiceLegacyStub.m3453llL1ii(this.f3334ill, atomicReference, currentController, libraryParamsConvertToLibraryParams, conditionVariable);
            }
        });
        try {
            conditionVariable.block();
            libraryResult = (LibraryResult) Assertions.checkNotNull((LibraryResult) ((com.google.common.util.concurrent.lL) atomicReference.get()).get(), "LibraryResult must not be null");
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.e(TAG, "Couldn't get a result from onGetLibraryRoot", e);
            libraryResult = null;
        }
        if (libraryResult != null && libraryResult.resultCode == 0 && libraryResult.value != 0) {
            MediaLibraryService.LibraryParams libraryParams = libraryResult.params;
            if (libraryParams != null) {
                bundle2 = LegacyConversions.convertToRootHints(libraryParams);
            } else {
                bundle2 = new Bundle();
            }
            ((Bundle) Assertions.checkNotNull(bundle2)).putBoolean("android.media.browse.SEARCH_SUPPORTED", getConnectedControllersManager().isSessionCommandAvailable(currentController, SessionCommand.COMMAND_CODE_LIBRARY_SEARCH));
            ImmutableList<CommandButton> commandButtonsForMediaItems = this.librarySessionImpl.getCommandButtonsForMediaItems();
            if (!commandButtonsForMediaItems.isEmpty()) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i2 = 0; i2 < commandButtonsForMediaItems.size(); i2++) {
                    CommandButton commandButton = commandButtonsForMediaItems.get(i2);
                    SessionCommand sessionCommand = commandButton.sessionCommand;
                    if (sessionCommand != null && sessionCommand.commandCode == 0) {
                        arrayList.add(LegacyConversions.convertToBundle(commandButton));
                    }
                }
                if (!arrayList.isEmpty()) {
                    bundle2.putParcelableArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ROOT_LIST", arrayList);
                }
            }
            return new MediaBrowserServiceCompat.BrowserRoot(((MediaItem) libraryResult.value).mediaId, bundle2);
        }
        if (libraryResult != null && libraryResult.resultCode != 0) {
            return null;
        }
        return MediaUtils.defaultBrowserRoot;
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public void onLoadItem(final String str, final MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem> result) {
        final MediaSession.ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            result.sendResult(null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "Ignoring empty itemId from " + currentController);
            result.sendResult(null);
            return;
        }
        result.detach();
        Util.postOrRun(this.librarySessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.LlIILI
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibraryServiceLegacyStub.ILL(this.f3253ill, currentController, result, str);
            }
        });
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public void onSearch(final String str, @Nullable final Bundle bundle, final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
        final MediaSession.ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            result.sendResult(null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "Ignoring empty query from " + currentController);
            result.sendResult(null);
            return;
        }
        if (!(currentController.getControllerCb() instanceof BrowserLegacyCb)) {
            return;
        }
        result.detach();
        Util.postOrRun(this.librarySessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.I丨1L
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibraryServiceLegacyStub.Ilil(this.f3187ill, currentController, result, str, bundle);
            }
        });
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public void onSubscribe(@Nullable final String str, @Nullable final Bundle bundle) {
        final MediaSession.ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "onSubscribe(): Ignoring empty id from " + currentController);
            return;
        }
        Util.postOrRun(this.librarySessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.LLI丨l11l
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibraryServiceLegacyStub.ILil(this.f3235ill, currentController, bundle, str);
            }
        });
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public void onUnsubscribe(@Nullable final String str) {
        final MediaSession.ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "onUnsubscribe(): Ignoring empty id from " + currentController);
            return;
        }
        Util.postOrRun(this.librarySessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.III
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibraryServiceLegacyStub.I1I(this.f3169ill, currentController, str);
            }
        });
    }
}
