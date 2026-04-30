package com.novelah.page.video.exosubtitle;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import tv.danmaku.ijk.media.exo2.demo.EventLogger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class GSYExoSubTitlePlayer extends IjkExo2MediaPlayer {

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public String f28203LL;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public Player.Listener f10050i1I1I1l;

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GSYExoSubTitlePlayer.this.f32942i1 == null) {
                GSYExoSubTitlePlayer.this.f32942i1 = new DefaultTrackSelector(GSYExoSubTitlePlayer.this.f19074iI1iI, new TrackSelectionParameters.Builder(GSYExoSubTitlePlayer.this.f19074iI1iI).setSelectUndeterminedTextLanguage(true).build());
            }
            GSYExoSubTitlePlayer.this.f19070ILLIi = new EventLogger(GSYExoSubTitlePlayer.this.f32942i1);
            if (GSYExoSubTitlePlayer.this.f19080li11 == null) {
                GSYExoSubTitlePlayer gSYExoSubTitlePlayer = GSYExoSubTitlePlayer.this;
                gSYExoSubTitlePlayer.f19080li11 = new DefaultRenderersFactory(gSYExoSubTitlePlayer.f19074iI1iI);
                GSYExoSubTitlePlayer.this.f19080li11.setExtensionRendererMode(2);
            }
            if (GSYExoSubTitlePlayer.this.f19078ili11 == null) {
                GSYExoSubTitlePlayer.this.f19078ili11 = new DefaultLoadControl();
            }
            GSYExoSubTitlePlayer gSYExoSubTitlePlayer2 = GSYExoSubTitlePlayer.this;
            gSYExoSubTitlePlayer2.f19069I1L11L = new ExoPlayer.Builder(gSYExoSubTitlePlayer2.f19074iI1iI, GSYExoSubTitlePlayer.this.f19080li11).setLooper(Looper.getMainLooper()).setTrackSelector(GSYExoSubTitlePlayer.this.f32942i1).setLoadControl(GSYExoSubTitlePlayer.this.f19078ili11).build();
            GSYExoSubTitlePlayer.this.f19069I1L11L.addListener(GSYExoSubTitlePlayer.this);
            GSYExoSubTitlePlayer.this.f19069I1L11L.addAnalyticsListener(GSYExoSubTitlePlayer.this);
            if (GSYExoSubTitlePlayer.this.f10050i1I1I1l != null) {
                GSYExoSubTitlePlayer.this.f19069I1L11L.addListener(GSYExoSubTitlePlayer.this.f10050i1I1I1l);
            }
            GSYExoSubTitlePlayer.this.f19069I1L11L.addListener(GSYExoSubTitlePlayer.this.f19070ILLIi);
            if (GSYExoSubTitlePlayer.this.f19071I != null) {
                GSYExoSubTitlePlayer.this.f19069I1L11L.setPlaybackParameters(GSYExoSubTitlePlayer.this.f19071I);
            }
            if (GSYExoSubTitlePlayer.this.f32943iI != null) {
                GSYExoSubTitlePlayer.this.f19069I1L11L.setVideoSurface(GSYExoSubTitlePlayer.this.f32943iI);
            }
            if (TextUtils.isEmpty(GSYExoSubTitlePlayer.this.f19072LIl)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (GSYExoSubTitlePlayer.this.f28203LL != null && !TextUtils.isEmpty(GSYExoSubTitlePlayer.this.f28203LL)) {
                arrayList.add(new MediaItem.SubtitleConfiguration.Builder(Uri.parse(GSYExoSubTitlePlayer.this.f28203LL)).setMimeType("application/x-subrip").setSelectionFlags(2).build());
            }
            GSYExoSubTitlePlayer.this.f19069I1L11L.setMediaItem(new MediaItem.Builder().setUri(GSYExoSubTitlePlayer.this.f19072LIl).setSubtitleConfigurations(arrayList).build());
            GSYExoSubTitlePlayer.this.f19069I1L11L.prepare();
            GSYExoSubTitlePlayer.this.f19069I1L11L.setPlayWhenReady(false);
        }
    }

    public void LI11(String str) {
        this.f28203LL = str;
    }

    public void LiL1(Player.Listener listener) {
        this.f10050i1I1I1l = listener;
    }

    @Override // tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer
    public void LlLI1() {
        new Handler(Looper.getMainLooper()).post(new IL1Iii());
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m8411iIl1il(Player.Listener listener) {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer != null) {
            exoPlayer.removeListener(listener);
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m8412i11LL(Player.Listener listener) {
        ExoPlayer exoPlayer = this.f19069I1L11L;
        if (exoPlayer != null) {
            exoPlayer.addListener(listener);
        }
    }

    public GSYExoSubTitlePlayer(Context context) {
        super(context);
    }

    @Override // tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer, androidx.media3.common.Player.Listener
    public void onCues(List list) {
        super.onCues(list);
    }

    @Override // tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer, androidx.media3.common.Player.Listener
    public void onMetadata(Metadata metadata) {
        super.onMetadata(metadata);
    }
}
