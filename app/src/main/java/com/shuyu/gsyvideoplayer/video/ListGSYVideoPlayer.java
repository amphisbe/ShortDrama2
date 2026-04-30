package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import moe.codeest.enviews.ENDownloadView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ListGSYVideoPlayer extends StandardGSYVideoPlayer {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f14113ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f14114;

    public ListGSYVideoPlayer(Context context) {
        super(context);
        this.f14113ill = new ArrayList();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m9018IiL() {
        if (this.f14114 >= this.f14113ill.size() - 1) {
            return false;
        }
        int i = this.f14114 + 1;
        this.f14114 = i;
        IL1Iii.IL1Iii(this.f14113ill.get(i));
        this.mSaveChangeViewTIme = 0L;
        mo9016L11I(this.f14113ill, this.mCache, this.f14114, null, this.mMapHeadData, false);
        throw null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public boolean mo9016L11I(List list, boolean z, int i, File file, Map map, boolean z2) {
        this.f14113ill = list;
        this.f14114 = i;
        this.mMapHeadData = map;
        IL1Iii.IL1Iii(list.get(i));
        throw null;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void resolveNormalVideoShow(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (gSYVideoPlayer == null) {
            super.resolveNormalVideoShow(view, viewGroup, gSYVideoPlayer);
        } else {
            IL1Iii.IL1Iii(this.f14113ill.get(this.f14114));
            throw null;
        }
    }

    public ListGSYVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14113ill = new ArrayList();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToNormal() {
        super.changeUiToNormal();
        if (this.mHadPlay && this.f14114 < this.f14113ill.size()) {
            setViewShowState(this.mThumbImageViewLayout, 8);
            setViewShowState(this.mTopContainer, 4);
            setViewShowState(this.mBottomContainer, 4);
            setViewShowState(this.mStartButton, 8);
            setViewShowState(this.mLoadingProgressBar, 0);
            setViewShowState(this.mBottomProgressBar, 4);
            setViewShowState(this.mLockScreen, 8);
            View view = this.mLoadingProgressBar;
            if (view instanceof ENDownloadView) {
                ((ENDownloadView) view).ILL();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) gSYBaseVideoPlayer;
        ListGSYVideoPlayer listGSYVideoPlayer2 = (ListGSYVideoPlayer) gSYBaseVideoPlayer2;
        listGSYVideoPlayer2.f14114 = listGSYVideoPlayer.f14114;
        listGSYVideoPlayer2.f14113ill = listGSYVideoPlayer.f14113ill;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, p200II.IL1Iii
    public void onAutoCompletion() {
        if (m9018IiL()) {
            return;
        }
        super.onAutoCompletion();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, p200II.IL1Iii
    public void onCompletion() {
        releaseNetWorkState();
        if (this.f14114 < this.f14113ill.size()) {
            this.mAudioManager.abandonAudioFocus(this.onAudioFocusChangeListener);
        } else {
            super.onCompletion();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, p200II.IL1Iii
    public void onPrepared() {
        super.onPrepared();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void prepareVideo() {
        super.prepareVideo();
        if (this.mHadPlay && this.f14114 < this.f14113ill.size()) {
            setViewShowState(this.mLoadingProgressBar, 0);
            View view = this.mLoadingProgressBar;
            if (view instanceof ENDownloadView) {
                ((ENDownloadView) view).ILL();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void releaseVideos() {
        super.onCompletion();
        super.releaseVideos();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer startWindowFullscreen(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer gSYBaseVideoPlayerStartWindowFullscreen = super.startWindowFullscreen(context, z, z2);
        if (gSYBaseVideoPlayerStartWindowFullscreen == null) {
            return gSYBaseVideoPlayerStartWindowFullscreen;
        }
        IL1Iii.IL1Iii(this.f14113ill.get(this.f14114));
        throw null;
    }
}
