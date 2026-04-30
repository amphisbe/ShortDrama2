package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.R$color;
import com.shuyu.gsyvideoplayer.R$drawable;
import com.shuyu.gsyvideoplayer.R$id;
import com.shuyu.gsyvideoplayer.R$layout;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class GSYSampleADVideoPlayer extends ListGSYVideoPlayer {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f14108IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public View f14109L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f29270LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ViewGroup f14110LlIl;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f14111lliiI1;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYSampleADVideoPlayer.this.m9018IiL();
        }
    }

    public GSYSampleADVideoPlayer(Context context) {
        super(context);
        this.f14111lliiI1 = false;
        this.f29270LLL = false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R$layout.video_layout_sample_ad;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void hideAllWidget() {
        if (this.f29270LLL && this.f14111lliiI1) {
            return;
        }
        super.hideAllWidget();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchDoubleUp(MotionEvent motionEvent) {
        if (this.f14111lliiI1) {
            return;
        }
        super.touchDoubleUp(motionEvent);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMove(float f, float f2, float f3) {
        if (this.mChangePosition && this.f14111lliiI1) {
            return;
        }
        super.touchSurfaceMove(f, f2, f3);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f, float f2) {
        int i = this.mThreshold;
        if (f > i || f2 > i) {
            int iM2112IiL = p050LL111l.IL1Iii.m2112IiL(getContext());
            if (!this.f14111lliiI1 || f < this.mThreshold || Math.abs(iM2112IiL - this.mDownX) <= this.mSeekEndOffset) {
                super.touchSurfaceMoveFullLogic(f, f2);
            } else {
                this.mChangePosition = true;
                this.mDownPosition = getCurrentPositionWhenPlaying();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceUp() {
        if (this.mChangePosition && this.f14111lliiI1) {
            return;
        }
        super.touchSurfaceUp();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void updateStartImage() {
        View view = this.mStartButton;
        if (view == null || !(view instanceof ImageView)) {
            return;
        }
        ImageView imageView = (ImageView) view;
        int i = this.mCurrentState;
        if (i == 2) {
            imageView.setImageResource(R$drawable.video_click_pause_selector);
        } else if (i == 7) {
            imageView.setImageResource(R$drawable.video_click_play_selector);
        } else {
            imageView.setImageResource(R$drawable.video_click_play_selector);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m9017il() {
        View view = this.f14109L11;
        if (view != null) {
            view.setVisibility((this.f29270LLL && this.f14111lliiI1) ? 0 : 8);
        }
        TextView textView = this.f14108IIiI;
        if (textView != null) {
            textView.setVisibility((this.f29270LLL && this.f14111lliiI1) ? 0 : 8);
        }
        ViewGroup viewGroup = this.f14110LlIl;
        if (viewGroup != null) {
            viewGroup.setVisibility((this.f29270LLL && this.f14111lliiI1) ? 8 : 0);
        }
        if (this.mBottomContainer != null) {
            this.mBottomContainer.setBackgroundColor((this.f29270LLL && this.f14111lliiI1) ? 0 : getContext().getResources().getColor(R$color.bottom_container_bg));
        }
        TextView textView2 = this.mCurrentTimeTextView;
        if (textView2 != null) {
            textView2.setVisibility((this.f29270LLL && this.f14111lliiI1) ? 4 : 0);
        }
        TextView textView3 = this.mTotalTimeTextView;
        if (textView3 != null) {
            textView3.setVisibility((this.f29270LLL && this.f14111lliiI1) ? 4 : 0);
        }
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null) {
            seekBar.setVisibility((this.f29270LLL && this.f14111lliiI1) ? 4 : 0);
            this.mProgressBar.setEnabled((this.f29270LLL && this.f14111lliiI1) ? false : true);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean mo9016L11I(List list, boolean z, int i, File file, Map map, boolean z2) {
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(list.get(i));
        m9017il();
        return super.mo9016L11I(list, z, i, file, map, z2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer;
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer2 = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer2;
        gSYSampleADVideoPlayer2.f14111lliiI1 = gSYSampleADVideoPlayer.f14111lliiI1;
        gSYSampleADVideoPlayer2.f29270LLL = gSYSampleADVideoPlayer.f29270LLL;
        gSYSampleADVideoPlayer2.m9017il();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        this.f14109L11 = findViewById(R$id.jump_ad);
        this.f14108IIiI = (TextView) findViewById(R$id.ad_time);
        this.f14110LlIl = (ViewGroup) findViewById(R$id.widget_container);
        View view = this.f14109L11;
        if (view != null) {
            view.setOnClickListener(new IL1Iii());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, p200II.IL1Iii
    public void onPrepared() {
        super.onPrepared();
        this.f29270LLL = true;
        m9017il();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setProgressAndTime(long j, long j2, long j3, long j4, boolean z) {
        super.setProgressAndTime(j, j2, j3, j4, z);
        TextView textView = this.f14108IIiI;
        if (textView != null && j3 > 0) {
            textView.setText("" + ((j4 / 1000) - (j3 / 1000)));
        }
    }

    public GSYSampleADVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14111lliiI1 = false;
        this.f29270LLL = false;
    }
}
