package com.inmobi.media;

import android.media.MediaPlayer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.j9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2262j9 implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ C2294l9 a;

    public C2262j9(C2294l9 c2294l9) {
        this.a = c2294l9;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mp) {
        HashMap map;
        C2182e9 c2182e9;
        HashMap map2;
        HashMap map3;
        Intrinsics.checkNotNullParameter(mp, "mp");
        if (this.a.getMediaPlayer() == null) {
            return;
        }
        G8 mediaPlayer = this.a.getMediaPlayer();
        if (mediaPlayer != null) {
            mediaPlayer.a = 2;
        }
        C2294l9 c2294l9 = this.a;
        c2294l9.r = true;
        c2294l9.q = true;
        c2294l9.p = true;
        C2182e9 c2182e92 = c2294l9.n;
        if (c2182e92 != null) {
            c2182e92.setEnabled(true);
        }
        this.a.e = mp.getVideoWidth();
        this.a.f = mp.getVideoHeight();
        Object tag = this.a.getTag();
        C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
        int iIntValue = 0;
        if (c2148c9 != null) {
            Object obj = c2148c9.t.get("didCompleteQ4");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                this.a.a(8, 0);
                Object obj2 = c2148c9.t.get("placementType");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Byte");
                if (((Byte) obj2).byteValue() == 1) {
                    return;
                }
            }
        }
        InterfaceC2214g9 playbackEventListener = this.a.getPlaybackEventListener();
        if (playbackEventListener != null) {
            ((A8) playbackEventListener).a((byte) 0);
        }
        Object obj3 = (c2148c9 == null || (map3 = c2148c9.t) == null) ? null : map3.get("didCompleteQ4");
        if (Intrinsics.areEqual(obj3 instanceof Boolean ? (Boolean) obj3 : null, Boolean.FALSE)) {
            Object obj4 = c2148c9.t.get("seekPosition");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((Integer) obj4).intValue();
        }
        C2294l9 c2294l92 = this.a;
        if (c2294l92.e == 0 || c2294l92.f == 0) {
            G8 mediaPlayer2 = c2294l92.getMediaPlayer();
            if (mediaPlayer2 == null || 3 != mediaPlayer2.b) {
                return;
            }
            Object obj5 = (c2148c9 == null || (map = c2148c9.t) == null) ? null : map.get("isFullScreen");
            if (Intrinsics.areEqual(obj5 instanceof Boolean ? (Boolean) obj5 : null, Boolean.TRUE)) {
                this.a.start();
                return;
            }
            return;
        }
        G8 mediaPlayer3 = c2294l92.getMediaPlayer();
        if (mediaPlayer3 == null || 3 != mediaPlayer3.b) {
            if (this.a.isPlaying()) {
                return;
            }
            if ((iIntValue != 0 || this.a.getCurrentPosition() > 0) && (c2182e9 = this.a.n) != null) {
                c2182e9.d();
                return;
            }
            return;
        }
        Object obj6 = (c2148c9 == null || (map2 = c2148c9.t) == null) ? null : map2.get("isFullScreen");
        if (Intrinsics.areEqual(obj6 instanceof Boolean ? (Boolean) obj6 : null, Boolean.TRUE)) {
            this.a.start();
        }
        C2182e9 c2182e93 = this.a.n;
        if (c2182e93 != null) {
            c2182e93.d();
        }
    }
}
