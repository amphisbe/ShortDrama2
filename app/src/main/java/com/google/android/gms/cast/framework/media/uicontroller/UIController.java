package com.google.android.gms.cast.framework.media.uicontroller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class UIController {

    @Nullable
    private RemoteMediaClient zza;

    @Nullable
    public RemoteMediaClient getRemoteMediaClient() {
        return this.zza;
    }

    public void onMediaStatusUpdated() {
    }

    public void onSendingRemoteMediaRequest() {
    }

    public void onSessionEnded() {
        this.zza = null;
    }

    public void onSessionConnected(@NonNull CastSession castSession) {
        this.zza = castSession != null ? castSession.getRemoteMediaClient() : null;
    }
}
