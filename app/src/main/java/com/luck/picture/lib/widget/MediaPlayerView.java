package com.luck.picture.lib.widget;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import p026I1L.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class MediaPlayerView extends FrameLayout implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public MediaPlayer f8007ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public VideoSurfaceView f8008;

    public class IL1Iii implements MediaPlayer.OnVideoSizeChangedListener {
        public IL1Iii() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            MediaPlayerView.this.f8008.IL1Iii(mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight());
        }
    }

    public static class VideoSurfaceView extends SurfaceView {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f8010ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f8011;

        public VideoSurfaceView(Context context) {
            this(context, null);
        }

        public VideoSurfaceView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public void IL1Iii(int i, int i2) {
            if (i == 0 || i2 == 0) {
                return;
            }
            this.f8010ill = i;
            this.f8011 = i2;
            getHolder().setFixedSize(i, i2);
            requestLayout();
        }

        @Override // android.view.SurfaceView, android.view.View
        public void onMeasure(int i, int i2) {
            int i3;
            int defaultSize = View.getDefaultSize(this.f8010ill, i);
            int defaultSize2 = View.getDefaultSize(this.f8011, i2);
            if (this.f8010ill > 0 && this.f8011 > 0) {
                int mode = View.MeasureSpec.getMode(i);
                int size = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                int size2 = View.MeasureSpec.getSize(i2);
                if (mode == 1073741824 && mode2 == 1073741824) {
                    int i4 = this.f8010ill;
                    int i5 = i4 * size2;
                    int i6 = this.f8011;
                    if (i5 < size * i6) {
                        defaultSize = (i4 * size2) / i6;
                        defaultSize2 = size2;
                    } else {
                        if (i4 * size2 > size * i6) {
                            defaultSize2 = (i6 * size) / i4;
                            defaultSize = size;
                        }
                        defaultSize = size;
                        defaultSize2 = size2;
                    }
                } else if (mode == 1073741824) {
                    int i7 = (this.f8011 * size) / this.f8010ill;
                    if (mode2 != Integer.MIN_VALUE || i7 <= size2) {
                        defaultSize2 = i7;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                } else {
                    if (mode2 == 1073741824) {
                        i3 = (this.f8010ill * size2) / this.f8011;
                        if (mode == Integer.MIN_VALUE && i3 > size) {
                            defaultSize = size;
                        }
                        defaultSize2 = size2;
                    } else {
                        int i8 = this.f8010ill;
                        int i9 = this.f8011;
                        if (mode2 != Integer.MIN_VALUE || i9 <= size2) {
                            i3 = i8;
                            size2 = i9;
                        } else {
                            i3 = (size2 * i8) / i9;
                        }
                        if (mode == Integer.MIN_VALUE && i3 > size) {
                            defaultSize2 = (i9 * size) / i8;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i3;
                    defaultSize2 = size2;
                }
            }
            setMeasuredDimension(defaultSize, defaultSize2);
        }

        public VideoSurfaceView(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
        }
    }

    public MediaPlayerView(@NonNull Context context) {
        super(context);
        I1I();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public final void I1I() {
        this.f8008 = new VideoSurfaceView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        this.f8008.setLayoutParams(layoutParams);
        addView(this.f8008);
        SurfaceHolder holder = this.f8008.getHolder();
        holder.setFormat(-2);
        holder.addCallback(this);
    }

    public void ILil() {
        this.f8008.getHolder().setFormat(-1);
        this.f8008.getHolder().setFormat(-2);
    }

    public void Ilil() {
        MediaPlayer mediaPlayer = this.f8007ill;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f8007ill.setOnPreparedListener(null);
            this.f8007ill.setOnCompletionListener(null);
            this.f8007ill.setOnErrorListener(null);
            this.f8007ill = null;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public MediaPlayer m7296IL() {
        if (this.f8007ill == null) {
            this.f8007ill = new MediaPlayer();
        }
        this.f8007ill.setOnVideoSizeChangedListener(new IL1Iii());
        return this.f8007ill;
    }

    public MediaPlayer getMediaPlayer() {
        return this.f8007ill;
    }

    public VideoSurfaceView getSurfaceView() {
        return this.f8008;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f8007ill.setAudioStreamType(3);
        this.f8007ill.setDisplay(surfaceHolder);
    }

    public MediaPlayerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        I1I();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m7297lLi1LL(String str) {
        try {
            if (I1I.I1I(str)) {
                this.f8007ill.setDataSource(getContext(), Uri.parse(str));
            } else {
                this.f8007ill.setDataSource(str);
            }
            this.f8007ill.prepareAsync();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public MediaPlayerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        I1I();
    }
}
