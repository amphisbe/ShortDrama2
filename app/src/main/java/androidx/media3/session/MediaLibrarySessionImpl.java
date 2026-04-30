package androidx.media3.session;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;
import androidx.media3.session.legacy.MediaSessionCompat;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.liIlil;
import com.google.common.util.concurrent.InterfaceC2054ILl;
import com.google.common.util.concurrent.l;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
class MediaLibrarySessionImpl extends MediaSessionImpl {
    private static final String RECENT_LIBRARY_ROOT_MEDIA_ID = "androidx.media3.session.recent.root";
    private final MediaLibraryService.MediaLibrarySession.Callback callback;
    private final HashMultimap<MediaSession.ControllerCb, String> controllerToSubscribedParentIds;
    private final MediaLibraryService.MediaLibrarySession instance;
    private final int libraryErrorReplicationMode;
    private final HashMultimap<String, MediaSession.ControllerInfo> parentIdToSubscribedControllers;

    private boolean isReplicationErrorCode(int i) {
        return i == -102 || i == -105;
    }

    public void notifyChildrenChanged(String str, int i, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        List<MediaSession.ControllerInfo> connectedControllers = this.instance.getConnectedControllers();
        for (int i2 = 0; i2 < connectedControllers.size(); i2++) {
            notifyChildrenChanged(connectedControllers.get(i2), str, i, libraryParams);
        }
    }

    private boolean isSubscribed(MediaSession.ControllerCb controllerCb, String str) {
        return this.controllerToSubscribedParentIds.containsEntry(controllerCb, str);
    }

    private void maybeUpdateLegacyErrorState(MediaSession.ControllerInfo controllerInfo, LibraryResult<?> libraryResult) {
        if (this.libraryErrorReplicationMode == 0 || controllerInfo.getControllerVersion() != 0) {
            return;
        }
        if (isReplicationErrorCode(libraryResult.resultCode)) {
            getMediaSessionLegacyStub().setLegacyError(libraryResult, this.libraryErrorReplicationMode == 1);
        }
        if (libraryResult.resultCode == 0) {
            getMediaSessionLegacyStub().clearLegacyErrorStatus();
        }
    }

    private static void verifyResultItems(LibraryResult<ImmutableList<MediaItem>> libraryResult, int i) {
        if (libraryResult.resultCode == 0) {
            List list = (List) Assertions.checkNotNull(libraryResult.value);
            if (list.size() <= i) {
                return;
            }
            throw new IllegalStateException("Invalid size=" + list.size() + ", pageSize=" + i);
        }
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public MediaSessionServiceLegacyStub createLegacyBrowserService(MediaSessionCompat.Token token) {
        MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = new MediaLibraryServiceLegacyStub(this);
        mediaLibraryServiceLegacyStub.initialize(token);
        return mediaLibraryServiceLegacyStub;
    }

    @Override // androidx.media3.session.MediaSessionImpl
    @Nullable
    public MediaLibraryServiceLegacyStub getLegacyBrowserService() {
        return (MediaLibraryServiceLegacyStub) super.getLegacyBrowserService();
    }

    public ImmutableList<MediaSession.ControllerInfo> getSubscribedControllers(String str) {
        return ImmutableList.copyOf((Collection) this.parentIdToSubscribedControllers.get((Object) str));
    }

    public com.google.common.util.concurrent.lL onGetChildrenOnHandler(final MediaSession.ControllerInfo controllerInfo, String str, int i, final int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        if (Objects.equals(str, RECENT_LIBRARY_ROOT_MEDIA_ID)) {
            return !canResumePlaybackOnStart() ? com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofError(-6)) : getPlayerWrapper().getPlaybackState() == 1 ? getRecentMediaItemAtDeviceBootTime(controllerInfo, libraryParams) : com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofItemList(ImmutableList.of(new MediaItem.Builder().setMediaId("androidx.media3.session.recent.item").setMediaMetadata(new MediaMetadata.Builder().setIsBrowsable(Boolean.FALSE).setIsPlayable(Boolean.TRUE).build()).build()), libraryParams));
        }
        final com.google.common.util.concurrent.lL lLVarOnGetChildren = this.callback.onGetChildren(this.instance, resolveControllerInfoForCallback(controllerInfo), str, i, i2, libraryParams);
        lLVarOnGetChildren.addListener(new Runnable() { // from class: androidx.media3.session.I1l丨
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.m3457L11(this.f3160ill, lLVarOnGetChildren, controllerInfo, i2);
            }
        }, new ExecutorC1603iI1II(this));
        return lLVarOnGetChildren;
    }

    public com.google.common.util.concurrent.lL onGetItemOnHandler(final MediaSession.ControllerInfo controllerInfo, String str) {
        final com.google.common.util.concurrent.lL lLVarOnGetItem = this.callback.onGetItem(this.instance, resolveControllerInfoForCallback(controllerInfo), str);
        lLVarOnGetItem.addListener(new Runnable() { // from class: androidx.media3.session.I丨ll丨
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.m3456IIiI(this.f3199ill, lLVarOnGetItem, controllerInfo);
            }
        }, new ExecutorC1603iI1II(this));
        return lLVarOnGetItem;
    }

    public com.google.common.util.concurrent.lL onGetLibraryRootOnHandler(MediaSession.ControllerInfo controllerInfo, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        return (libraryParams != null && libraryParams.isRecent && isSystemUiController(controllerInfo)) ? !canResumePlaybackOnStart() ? com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofError(-6)) : com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofItem(new MediaItem.Builder().setMediaId(RECENT_LIBRARY_ROOT_MEDIA_ID).setMediaMetadata(new MediaMetadata.Builder().setIsBrowsable(Boolean.TRUE).setIsPlayable(Boolean.FALSE).build()).build(), libraryParams)) : this.callback.onGetLibraryRoot(this.instance, resolveControllerInfoForCallback(controllerInfo), libraryParams);
    }

    public com.google.common.util.concurrent.lL onGetSearchResultOnHandler(final MediaSession.ControllerInfo controllerInfo, String str, int i, final int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        final com.google.common.util.concurrent.lL lLVarOnGetSearchResult = this.callback.onGetSearchResult(this.instance, resolveControllerInfoForCallback(controllerInfo), str, i, i2, libraryParams);
        lLVarOnGetSearchResult.addListener(new Runnable() { // from class: androidx.media3.session.l11IL
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.m3463(this.f3339ill, lLVarOnGetSearchResult, controllerInfo, i2);
            }
        }, new ExecutorC1603iI1II(this));
        return lLVarOnGetSearchResult;
    }

    public com.google.common.util.concurrent.lL onSearchOnHandler(final MediaSession.ControllerInfo controllerInfo, String str, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        final com.google.common.util.concurrent.lL lLVarOnSearch = this.callback.onSearch(this.instance, resolveControllerInfoForCallback(controllerInfo), str, libraryParams);
        lLVarOnSearch.addListener(new Runnable() { // from class: androidx.media3.session.Ll11LL11
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.m3461ill(this.f3247ill, lLVarOnSearch, controllerInfo);
            }
        }, new ExecutorC1603iI1II(this));
        return lLVarOnSearch;
    }

    public com.google.common.util.concurrent.lL onUnsubscribeOnHandler(final MediaSession.ControllerInfo controllerInfo, final String str) {
        com.google.common.util.concurrent.lL lLVarOnUnsubscribe = this.callback.onUnsubscribe(this.instance, resolveControllerInfoForCallback(controllerInfo), str);
        lLVarOnUnsubscribe.addListener(new Runnable() { // from class: androidx.media3.session.l1LIiIl
            @Override // java.lang.Runnable
            public final void run() {
                this.f3344ill.removeSubscription(controllerInfo, str);
            }
        }, new ExecutorC1603iI1II(this));
        return lLVarOnUnsubscribe;
    }

    public MediaLibrarySessionImpl(MediaLibraryService.MediaLibrarySession mediaLibrarySession, Context context, String str, Player player, @Nullable PendingIntent pendingIntent, ImmutableList<CommandButton> immutableList, ImmutableList<CommandButton> immutableList2, ImmutableList<CommandButton> immutableList3, MediaLibraryService.MediaLibrarySession.Callback callback, Bundle bundle, Bundle bundle2, androidx.media3.common.util.BitmapLoader bitmapLoader, boolean z, boolean z2, int i) {
        super(mediaLibrarySession, context, str, player, pendingIntent, immutableList, immutableList2, immutableList3, callback, bundle, bundle2, bitmapLoader, z, z2);
        this.instance = mediaLibrarySession;
        this.callback = callback;
        this.libraryErrorReplicationMode = i;
        this.parentIdToSubscribedControllers = HashMultimap.create();
        this.controllerToSubscribedParentIds = HashMultimap.create();
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static /* synthetic */ void m3456IIiI(MediaLibrarySessionImpl mediaLibrarySessionImpl, com.google.common.util.concurrent.lL lLVar, MediaSession.ControllerInfo controllerInfo) {
        mediaLibrarySessionImpl.getClass();
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(lLVar);
        if (libraryResult != null) {
            mediaLibrarySessionImpl.maybeUpdateLegacyErrorState(controllerInfo, libraryResult);
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static /* synthetic */ void m3457L11(MediaLibrarySessionImpl mediaLibrarySessionImpl, com.google.common.util.concurrent.lL lLVar, MediaSession.ControllerInfo controllerInfo, int i) {
        mediaLibrarySessionImpl.getClass();
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(lLVar);
        if (libraryResult != null) {
            mediaLibrarySessionImpl.maybeUpdateLegacyErrorState(controllerInfo, libraryResult);
            verifyResultItems(libraryResult, i);
        }
    }

    private com.google.common.util.concurrent.lL getRecentMediaItemAtDeviceBootTime(MediaSession.ControllerInfo controllerInfo, @Nullable final MediaLibraryService.LibraryParams libraryParams) {
        final com.google.common.util.concurrent.LL1IL ll1ilM6407ILl = com.google.common.util.concurrent.LL1IL.m6407ILl();
        if (isMediaNotificationControllerConnected()) {
            controllerInfo = (MediaSession.ControllerInfo) Assertions.checkNotNull(getMediaNotificationControllerInfo());
        }
        com.google.common.util.concurrent.LlLI1.IL1Iii(this.callback.onPlaybackResumption(this.instance, controllerInfo), new InterfaceC2054ILl() { // from class: androidx.media3.session.MediaLibrarySessionImpl.1
            @Override // com.google.common.util.concurrent.InterfaceC2054ILl
            public void onFailure(Throwable th) {
                ll1ilM6407ILl.set(LibraryResult.ofError(-1, libraryParams));
                Log.e(MediaSessionImpl.TAG, "Failed fetching recent media item at boot time: " + th.getMessage(), th);
            }

            @Override // com.google.common.util.concurrent.InterfaceC2054ILl
            public void onSuccess(MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition) {
                if (mediaItemsWithStartPosition.mediaItems.isEmpty()) {
                    ll1ilM6407ILl.set(LibraryResult.ofError(-2, libraryParams));
                } else {
                    ll1ilM6407ILl.set(LibraryResult.ofItemList(ImmutableList.of(mediaItemsWithStartPosition.mediaItems.get(Math.max(0, Math.min(mediaItemsWithStartPosition.startIndex, mediaItemsWithStartPosition.mediaItems.size() - 1)))), libraryParams));
                }
            }
        }, l.IL1Iii());
        return ll1ilM6407ILl;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static /* synthetic */ void m3460iI1iI(MediaLibrarySessionImpl mediaLibrarySessionImpl, String str, int i, MediaLibraryService.LibraryParams libraryParams, MediaSession.ControllerCb controllerCb, int i2) throws RemoteException {
        if (!mediaLibrarySessionImpl.isSubscribed(controllerCb, str)) {
            return;
        }
        controllerCb.onChildrenChanged(i2, str, i, libraryParams);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static /* synthetic */ void m3461ill(MediaLibrarySessionImpl mediaLibrarySessionImpl, com.google.common.util.concurrent.lL lLVar, MediaSession.ControllerInfo controllerInfo) {
        mediaLibrarySessionImpl.getClass();
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(lLVar);
        if (libraryResult != null) {
            mediaLibrarySessionImpl.maybeUpdateLegacyErrorState(controllerInfo, libraryResult);
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static /* synthetic */ void m3462lliiI1(MediaLibrarySessionImpl mediaLibrarySessionImpl, com.google.common.util.concurrent.lL lLVar, MediaSession.ControllerInfo controllerInfo, String str) {
        mediaLibrarySessionImpl.getClass();
        LibraryResult libraryResult = (LibraryResult) tryGetFutureResult(lLVar);
        if (libraryResult != null && libraryResult.resultCode == 0) {
            return;
        }
        mediaLibrarySessionImpl.removeSubscription(controllerInfo, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postOrRunOnApplicationHandler(Runnable runnable) {
        Util.postOrRun(getApplicationHandler(), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSubscription(MediaSession.ControllerInfo controllerInfo, String str) {
        MediaSession.ControllerCb controllerCb = (MediaSession.ControllerCb) Assertions.checkNotNull(controllerInfo.getControllerCb());
        this.parentIdToSubscribedControllers.remove(str, controllerInfo);
        this.controllerToSubscribedParentIds.remove(controllerCb, str);
    }

    @Nullable
    private static <T> T tryGetFutureResult(Future<T> future) {
        Assertions.checkState(future.isDone());
        try {
            return future.get();
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.w(MediaSessionImpl.TAG, "Library operation failed", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static /* synthetic */ void m3463(MediaLibrarySessionImpl mediaLibrarySessionImpl, com.google.common.util.concurrent.lL lLVar, MediaSession.ControllerInfo controllerInfo, int i) {
        mediaLibrarySessionImpl.getClass();
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(lLVar);
        if (libraryResult != null) {
            mediaLibrarySessionImpl.maybeUpdateLegacyErrorState(controllerInfo, libraryResult);
            verifyResultItems(libraryResult, i);
        }
    }

    public void clearReplicatedLibraryError() {
        getMediaSessionLegacyStub().clearLegacyErrorStatus();
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public void dispatchRemoteControllerTaskWithoutReturn(MediaSessionImpl.RemoteControllerTask remoteControllerTask) {
        super.dispatchRemoteControllerTaskWithoutReturn(remoteControllerTask);
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        if (legacyBrowserService != null) {
            try {
                remoteControllerTask.run(legacyBrowserService.getBrowserLegacyCbForBroadcast(), 0);
            } catch (RemoteException e) {
                Log.e(MediaSessionImpl.TAG, "Exception in using media1 API", e);
            }
        }
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public List<MediaSession.ControllerInfo> getConnectedControllers() {
        List<MediaSession.ControllerInfo> connectedControllers = super.getConnectedControllers();
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        if (legacyBrowserService == null) {
            return connectedControllers;
        }
        ImmutableList<MediaSession.ControllerInfo> connectedControllers2 = legacyBrowserService.getConnectedControllersManager().getConnectedControllers();
        return ImmutableList.builderWithExpectedSize(connectedControllers.size() + connectedControllers2.size()).m5979Ll1(connectedControllers).m5979Ll1(connectedControllers2).Ilil();
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public boolean isConnected(MediaSession.ControllerInfo controllerInfo) {
        if (super.isConnected(controllerInfo)) {
            return true;
        }
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        if (legacyBrowserService != null && legacyBrowserService.getConnectedControllersManager().isConnected(controllerInfo)) {
            return true;
        }
        return false;
    }

    public void notifySearchResultChanged(MediaSession.ControllerInfo controllerInfo, final String str, final int i, @Nullable final MediaLibraryService.LibraryParams libraryParams) {
        if (isMediaNotificationControllerConnected() && isMediaNotificationController(controllerInfo) && (controllerInfo = getSystemUiControllerInfo()) == null) {
            return;
        }
        dispatchRemoteControllerTaskWithoutReturn(controllerInfo, new MediaSessionImpl.RemoteControllerTask() { // from class: androidx.media3.session.丨I1IlL
            @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
            public final void run(MediaSession.ControllerCb controllerCb, int i2) throws RemoteException {
                controllerCb.onSearchResultChanged(i2, str, i, libraryParams);
            }
        });
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public void onDisconnectedOnHandler(MediaSession.ControllerInfo controllerInfo) {
        liIlil it = ImmutableSet.copyOf((Collection) this.controllerToSubscribedParentIds.get(Assertions.checkNotNull(controllerInfo.getControllerCb()))).iterator();
        while (it.hasNext()) {
            removeSubscription(controllerInfo, (String) it.next());
        }
        super.onDisconnectedOnHandler(controllerInfo);
    }

    public com.google.common.util.concurrent.lL onSubscribeOnHandler(final MediaSession.ControllerInfo controllerInfo, final String str, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        this.controllerToSubscribedParentIds.put((MediaSession.ControllerCb) Assertions.checkNotNull(controllerInfo.getControllerCb()), str);
        this.parentIdToSubscribedControllers.put(str, controllerInfo);
        final com.google.common.util.concurrent.lL lLVar = (com.google.common.util.concurrent.lL) Assertions.checkNotNull(this.callback.onSubscribe(this.instance, resolveControllerInfoForCallback(controllerInfo), str, libraryParams), "onSubscribe must return non-null future");
        lLVar.addListener(new Runnable() { // from class: androidx.media3.session.i丨1i
            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.m3462lliiI1(this.f3328ill, lLVar, controllerInfo, str);
            }
        }, new ExecutorC1603iI1II(this));
        return lLVar;
    }

    public void notifyChildrenChanged(MediaSession.ControllerInfo controllerInfo, final String str, final int i, @Nullable final MediaLibraryService.LibraryParams libraryParams) {
        if (isMediaNotificationControllerConnected() && isMediaNotificationController(controllerInfo) && (controllerInfo = getSystemUiControllerInfo()) == null) {
            return;
        }
        dispatchRemoteControllerTaskWithoutReturn(controllerInfo, new MediaSessionImpl.RemoteControllerTask() { // from class: androidx.media3.session.丨Lii
            @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
            public final void run(MediaSession.ControllerCb controllerCb, int i2) throws RemoteException {
                MediaLibrarySessionImpl.m3460iI1iI(this.f24436IL1Iii, str, i, libraryParams, controllerCb, i2);
            }
        });
    }
}
