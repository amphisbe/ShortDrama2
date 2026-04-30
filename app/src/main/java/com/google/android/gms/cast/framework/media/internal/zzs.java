package com.google.android.gms.cast.framework.media.internal;

import android.content.Intent;
import android.support.v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import com.google.android.gms.cast.MediaSeekOptions;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzs extends MediaSessionCompat.Callback {
    final /* synthetic */ zzv zza;

    public zzs(zzv zzvVar) {
        this.zza = zzvVar;
    }

    private final void zza(long j) {
        RemoteMediaClient remoteMediaClient = this.zza.zzp;
        if (remoteMediaClient == null) {
            return;
        }
        zzb(Math.min(remoteMediaClient.getStreamDuration(), Math.max(0L, remoteMediaClient.getApproximateStreamPosition() + j)));
    }

    private final void zzb(long j) {
        RemoteMediaClient remoteMediaClient = this.zza.zzp;
        if (remoteMediaClient == null) {
            return;
        }
        MediaSeekOptions.Builder builder = new MediaSeekOptions.Builder();
        builder.setPosition(j);
        remoteMediaClient.seek(builder.build());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCustomAction(java.lang.String r5, android.os.Bundle r6) {
        /*
            r4 = this;
            com.google.android.gms.cast.internal.Logger r6 = com.google.android.gms.cast.framework.media.internal.zzv.zzf()
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r5
            java.lang.String r3 = "onCustomAction with action = %s"
            r6.d(r3, r1)
            int r6 = r5.hashCode()
            r1 = 2
            r3 = 3
            switch(r6) {
                case -1699820260: goto L37;
                case -668151673: goto L2d;
                case -124479363: goto L23;
                case 1362116196: goto L19;
                default: goto L18;
            }
        L18:
            goto L41
        L19:
            java.lang.String r6 = "com.google.android.gms.cast.framework.action.FORWARD"
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto L41
            r6 = r2
            goto L42
        L23:
            java.lang.String r6 = "com.google.android.gms.cast.framework.action.DISCONNECT"
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto L41
            r6 = r3
            goto L42
        L2d:
            java.lang.String r6 = "com.google.android.gms.cast.framework.action.STOP_CASTING"
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto L41
            r6 = r1
            goto L42
        L37:
            java.lang.String r6 = "com.google.android.gms.cast.framework.action.REWIND"
            boolean r6 = r5.equals(r6)
            if (r6 == 0) goto L41
            r6 = r0
            goto L42
        L41:
            r6 = -1
        L42:
            if (r6 == 0) goto L91
            if (r6 == r0) goto L82
            if (r6 == r1) goto L72
            if (r6 == r3) goto L62
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r5)
            com.google.android.gms.cast.framework.media.internal.zzv r5 = r4.zza
            android.content.ComponentName r5 = com.google.android.gms.cast.framework.media.internal.zzv.zza(r5)
            r6.setComponent(r5)
            com.google.android.gms.cast.framework.media.internal.zzv r5 = r4.zza
            android.content.Context r5 = com.google.android.gms.cast.framework.media.internal.zzv.zzb(r5)
            r5.sendBroadcast(r6)
            return
        L62:
            com.google.android.gms.cast.framework.media.internal.zzv r5 = r4.zza
            com.google.android.gms.cast.framework.SessionManager r6 = com.google.android.gms.cast.framework.media.internal.zzv.zzc(r5)
            if (r6 == 0) goto L81
            com.google.android.gms.cast.framework.SessionManager r5 = com.google.android.gms.cast.framework.media.internal.zzv.zzc(r5)
            r5.endCurrentSession(r2)
            return
        L72:
            com.google.android.gms.cast.framework.media.internal.zzv r5 = r4.zza
            com.google.android.gms.cast.framework.SessionManager r6 = com.google.android.gms.cast.framework.media.internal.zzv.zzc(r5)
            if (r6 == 0) goto L81
            com.google.android.gms.cast.framework.SessionManager r5 = com.google.android.gms.cast.framework.media.internal.zzv.zzc(r5)
            r5.endCurrentSession(r0)
        L81:
            return
        L82:
            com.google.android.gms.cast.framework.media.internal.zzv r5 = r4.zza
            com.google.android.gms.cast.framework.media.NotificationOptions r5 = com.google.android.gms.cast.framework.media.internal.zzv.zzd(r5)
            long r5 = r5.getSkipStepMs()
            long r5 = -r5
            r4.zza(r5)
            return
        L91:
            com.google.android.gms.cast.framework.media.internal.zzv r5 = r4.zza
            com.google.android.gms.cast.framework.media.NotificationOptions r5 = com.google.android.gms.cast.framework.media.internal.zzv.zzd(r5)
            long r5 = r5.getSkipStepMs()
            r4.zza(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.framework.media.internal.zzs.onCustomAction(java.lang.String, android.os.Bundle):void");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        zzv.zzb.d("onMediaButtonEvent", new Object[0]);
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (keyEvent != null) {
            if (keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) {
                zzv zzvVar = this.zza;
                if (zzvVar.zzp != null) {
                    zzvVar.zzp.togglePlayback();
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public final void onPause() {
        zzv.zzb.d("onPause", new Object[0]);
        zzv zzvVar = this.zza;
        if (zzvVar.zzp != null) {
            zzvVar.zzp.togglePlayback();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public final void onPlay() {
        zzv.zzb.d("onPlay", new Object[0]);
        zzv zzvVar = this.zza;
        if (zzvVar.zzp != null) {
            zzvVar.zzp.togglePlayback();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public final void onSeekTo(long j) {
        zzv.zzb.d("onSeekTo %d", Long.valueOf(j));
        zzb(j);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public final void onSkipToNext() {
        zzv.zzb.d("onSkipToNext", new Object[0]);
        zzv zzvVar = this.zza;
        if (zzvVar.zzp != null) {
            zzvVar.zzp.queueNext(null);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public final void onSkipToPrevious() {
        zzv.zzb.d("onSkipToPrevious", new Object[0]);
        zzv zzvVar = this.zza;
        if (zzvVar.zzp != null) {
            zzvVar.zzp.queuePrev(null);
        }
    }
}
