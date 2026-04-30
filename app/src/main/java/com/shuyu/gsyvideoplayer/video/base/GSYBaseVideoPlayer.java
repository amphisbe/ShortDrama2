package com.shuyu.gsyvideoplayer.video.base;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.transition.TransitionManager;
import com.shuyu.gsyvideoplayer.R$id;
import p050LL111l.C1261il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class GSYBaseVideoPlayer extends GSYVideoControlView {
    protected boolean isNeedAutoAdaptation;
    protected boolean mActionBar;
    protected boolean mAutoFullWithSize;
    protected View.OnClickListener mBackFromFullScreenListener;
    protected Runnable mCheckoutTask;
    protected boolean mFullAnimEnd;
    protected Handler mInnerHandler;
    private boolean mIsOnlyRotateLand;
    protected int[] mListItemRect;
    protected int[] mListItemSize;
    protected boolean mLockLand;
    protected boolean mNeedOrientationUtils;
    protected C1261il mOrientationUtils;
    protected boolean mRotateViewAuto;
    protected boolean mRotateWithSystem;
    protected boolean mShowFullAnimation;
    protected View mSmallClose;
    protected boolean mStatusBar;
    protected int mSystemUiVisibility;

    public class I1I implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ GSYBaseVideoPlayer f14118L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ FrameLayout f14119LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f14120ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f14121;

        public I1I(boolean z, boolean z2, GSYBaseVideoPlayer gSYBaseVideoPlayer, FrameLayout frameLayout) {
            this.f14120ill = z;
            this.f14121 = z2;
            this.f14118L11 = gSYBaseVideoPlayer;
            this.f14119LlIl = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1261il c1261il;
            if (!this.f14120ill && this.f14121 && (c1261il = GSYBaseVideoPlayer.this.mOrientationUtils) != null && c1261il.m2143llL1ii() != 1) {
                GSYBaseVideoPlayer.this.mOrientationUtils.I11li1();
            }
            this.f14118L11.setVisibility(0);
            this.f14119LlIl.setVisibility(0);
        }
    }

    public class IL1Iii implements OnApplyWindowInsetsListener {
        public IL1Iii() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(insets.left, insets.f23568top, insets.right, insets.bottom);
            return windowInsetsCompat;
        }
    }

    public class ILL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ GSYBaseVideoPlayer f14122ill;

        public ILL(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
            this.f14122ill = gSYBaseVideoPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14122ill.getCurrentPlayer().autoAdaptation();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseVideoPlayer.this.hideSmallVideo();
            GSYBaseVideoPlayer.this.releaseVideos();
        }
    }

    /* JADX INFO: renamed from: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$I丨L, reason: invalid class name */
    public class IL implements Runnable {
        public IL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYBaseVideoPlayer.this.backToNormal();
        }
    }

    /* JADX INFO: renamed from: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$I丨iL, reason: invalid class name */
    public class IiL implements View.OnClickListener {
        public IiL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = GSYBaseVideoPlayer.this;
            View.OnClickListener onClickListener = gSYBaseVideoPlayer.mBackFromFullScreenListener;
            if (onClickListener == null) {
                gSYBaseVideoPlayer.clearFullscreenLayout();
            } else {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements View.OnClickListener {
        public L11I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = GSYBaseVideoPlayer.this;
            View.OnClickListener onClickListener = gSYBaseVideoPlayer.mBackFromFullScreenListener;
            if (onClickListener == null) {
                gSYBaseVideoPlayer.clearFullscreenLayout();
            } else {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {
        public iILLL1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            GSYVideoPlayer fullWindowPlayer = GSYBaseVideoPlayer.this.getFullWindowPlayer();
            if (fullWindowPlayer == null || (i = fullWindowPlayer.mCurrentState) == (i2 = GSYBaseVideoPlayer.this.mCurrentState) || i != 3 || i2 == 1) {
                return;
            }
            fullWindowPlayer.setStateAndUi(i2);
        }
    }

    /* JADX INFO: renamed from: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ GSYVideoPlayer f14129L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ View f14131ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ ViewGroup f14132;

        public lLi1LL(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
            this.f14131ill = view;
            this.f14132 = viewGroup;
            this.f14129L11 = gSYVideoPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYBaseVideoPlayer.this.resolveNormalVideoShow(this.f14131ill, this.f14132, this.f14129L11);
        }
    }

    /* JADX INFO: renamed from: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$丨il, reason: invalid class name and case insensitive filesystem */
    public class RunnableC3218il implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ GSYBaseVideoPlayer f14134L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ FrameLayout f14135LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewGroup f14136ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Context f14137;

        public RunnableC3218il(ViewGroup viewGroup, Context context, GSYBaseVideoPlayer gSYBaseVideoPlayer, FrameLayout frameLayout) {
            this.f14136ill = viewGroup;
            this.f14137 = context;
            this.f14134L11 = gSYBaseVideoPlayer;
            this.f14135LlIl = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition(this.f14136ill);
            GSYBaseVideoPlayer.this.resolveFullVideoShow(this.f14137, this.f14134L11, this.f14135LlIl);
            GSYBaseVideoPlayer.this.mFullAnimEnd = true;
        }
    }

    public GSYBaseVideoPlayer(Context context) {
        super(context);
        this.mActionBar = false;
        this.mStatusBar = false;
        this.mShowFullAnimation = true;
        this.mRotateViewAuto = true;
        this.mRotateWithSystem = true;
        this.mLockLand = false;
        this.mAutoFullWithSize = false;
        this.mNeedOrientationUtils = true;
        this.isNeedAutoAdaptation = false;
        this.mFullAnimEnd = true;
        this.mIsOnlyRotateLand = false;
        this.mInnerHandler = new Handler();
        this.mCheckoutTask = new iILLL1();
    }

    public final void Ilil() {
        setPadding(0, 0, 0, 0);
    }

    public abstract int getFullId();

    public p050LL111l.L11I getOrientationOption() {
        return null;
    }

    public abstract int getSmallId();

    public void onConfigurationChanged(Activity activity, Configuration configuration, C1261il c1261il) {
        onConfigurationChanged(activity, configuration, c1261il, true, true);
    }

    public void resolveNormalVideoShow(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (view != null && view.getParent() != null) {
            viewGroup.removeView((ViewGroup) view.getParent());
        }
        this.mCurrentState = getGSYVideoManager().mo9029lLi1LL();
        if (gSYVideoPlayer != null) {
            cloneParams(gSYVideoPlayer, this);
        }
        int i = this.mCurrentState;
        if (i != 0 || i != 6) {
            createNetWorkState();
        }
        getGSYVideoManager().mo9022ILl(getGSYVideoManager().mo9030il());
        getGSYVideoManager().mo9027lIiI(null);
        setStateAndUi(this.mCurrentState);
        addTextureView();
        this.mSaveChangeViewTIme = System.currentTimeMillis();
        if (this.mVideoAllCallBack != null) {
            p050LL111l.ILil.IL1Iii("onQuitFullscreen");
            this.mVideoAllCallBack.onQuitFullscreen(this.mOriginUrl, this.mTitle, this);
        }
        this.mIfCurrentIsFullscreen = false;
        if (this.mHideKey) {
            p050LL111l.IL1Iii.Lil(this.mContext, this.mSystemUiVisibility);
        }
        p050LL111l.IL1Iii.LlLI1(this.mContext, this.mActionBar, this.mStatusBar);
        if (getFullscreenButton() != null) {
            getFullscreenButton().setImageResource(getEnlargeImageRes());
        }
    }

    public GSYBaseVideoPlayer showSmallVideo(Point point, boolean z, boolean z2) {
        ViewGroup viewGroup = getViewGroup();
        m9020IL(viewGroup, getSmallId());
        if (this.mTextureViewContainer.getChildCount() > 0) {
            this.mTextureViewContainer.removeAllViews();
        }
        try {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = (GSYBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(getActivityContext());
            gSYBaseVideoPlayer.setId(getSmallId());
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(this.mContext);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(point.x, point.y);
            int iM2112IiL = p050LL111l.IL1Iii.m2112IiL(this.mContext) - point.x;
            int iM2115iILLL1 = p050LL111l.IL1Iii.m2115iILLL1(this.mContext) - point.y;
            if (z) {
                iM2115iILLL1 -= p050LL111l.IL1Iii.ILil((Activity) this.mContext);
            }
            if (z2) {
                iM2115iILLL1 -= p050LL111l.IL1Iii.m2114L11I(this.mContext);
            }
            layoutParams2.setMargins(iM2112IiL, iM2115iILLL1, 0, 0);
            frameLayout.addView(gSYBaseVideoPlayer, layoutParams2);
            viewGroup.addView(frameLayout, layoutParams);
            cloneParams(this, gSYBaseVideoPlayer);
            gSYBaseVideoPlayer.setIsTouchWiget(false);
            gSYBaseVideoPlayer.addTextureView();
            gSYBaseVideoPlayer.onClickUiToggle(null);
            gSYBaseVideoPlayer.setVideoAllCallBack(this.mVideoAllCallBack);
            gSYBaseVideoPlayer.setSmallVideoTextureView(new p1921IlI.IL1Iii(gSYBaseVideoPlayer, iM2112IiL, iM2115iILLL1));
            getGSYVideoManager().mo9027lIiI(this);
            getGSYVideoManager().mo9022ILl(gSYBaseVideoPlayer);
            if (this.mVideoAllCallBack != null) {
                p050LL111l.ILil.IL1Iii("onEnterSmallWidget");
                this.mVideoAllCallBack.onEnterSmallWidget(this.mOriginUrl, this.mTitle, gSYBaseVideoPlayer);
            }
            return gSYBaseVideoPlayer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public GSYBaseVideoPlayer startWindowFullscreen(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer gSYBaseVideoPlayer;
        Exception exc;
        this.mSystemUiVisibility = p050LL111l.IL1Iii.m2111IL(context).getWindow().getDecorView().getSystemUiVisibility();
        p050LL111l.IL1Iii.m2113Ll1(context, z, z2);
        if (this.mHideKey) {
            p050LL111l.IL1Iii.ILL(context);
        }
        this.mActionBar = z;
        this.mStatusBar = z2;
        this.mListItemRect = new int[2];
        this.mListItemSize = new int[2];
        ViewGroup viewGroup = getViewGroup();
        m9020IL(viewGroup, getFullId());
        I1I();
        if (this.mTextureViewContainer.getChildCount() > 0) {
            this.mTextureViewContainer.removeAllViews();
        }
        m9021lLi1LL(context, z2, z);
        cancelProgressTimer();
        try {
            try {
                getClass().getConstructor(Context.class, Boolean.class);
            } catch (Exception unused) {
                gSYBaseVideoPlayer = (GSYBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(this.mContext);
            }
        } catch (Exception e) {
            e = e;
            exc = e;
            exc.printStackTrace();
            return null;
        }
        try {
            gSYBaseVideoPlayer = (GSYBaseVideoPlayer) getClass().getConstructor(Context.class, Boolean.class).newInstance(this.mContext, Boolean.TRUE);
            GSYBaseVideoPlayer gSYBaseVideoPlayer2 = gSYBaseVideoPlayer;
            gSYBaseVideoPlayer2.setId(getFullId());
            gSYBaseVideoPlayer2.setIfCurrentIsFullscreen(true);
            gSYBaseVideoPlayer2.setVideoAllCallBack(this.mVideoAllCallBack);
            cloneParams(this, gSYBaseVideoPlayer2);
            if (gSYBaseVideoPlayer2.getFullscreenButton() != null) {
                gSYBaseVideoPlayer2.getFullscreenButton().setImageResource(getShrinkImageRes());
                gSYBaseVideoPlayer2.getFullscreenButton().setOnClickListener(new IiL());
            }
            if (gSYBaseVideoPlayer2.getBackButton() != null) {
                gSYBaseVideoPlayer2.getBackButton().setVisibility(0);
                gSYBaseVideoPlayer2.getBackButton().setOnClickListener(new L11I());
            }
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            try {
                if (this.mShowFullAnimation) {
                    this.mFullAnimEnd = false;
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(getWidth(), getHeight());
                    int[] iArr = this.mListItemRect;
                    layoutParams2.setMargins(iArr[0], iArr[1], 0, 0);
                    frameLayout.addView(gSYBaseVideoPlayer2, layoutParams2);
                    viewGroup.addView(frameLayout, layoutParams);
                    this.mInnerHandler.postDelayed(new RunnableC3218il(viewGroup, context, gSYBaseVideoPlayer2, frameLayout), 300L);
                } else {
                    frameLayout.addView(gSYBaseVideoPlayer2, new FrameLayout.LayoutParams(getWidth(), getHeight()));
                    viewGroup.addView(frameLayout, layoutParams);
                    gSYBaseVideoPlayer2.setVisibility(4);
                    frameLayout.setVisibility(4);
                    resolveFullVideoShow(context, gSYBaseVideoPlayer2, frameLayout);
                }
                gSYBaseVideoPlayer2.addTextureView();
                gSYBaseVideoPlayer2.startProgressTimer();
                getGSYVideoManager().mo9027lIiI(this);
                getGSYVideoManager().mo9022ILl(gSYBaseVideoPlayer2);
                checkoutState();
                return gSYBaseVideoPlayer2;
            } catch (Exception e2) {
                e = e2;
                exc = e;
                exc.printStackTrace();
                return null;
            }
        } catch (Exception e3) {
            exc = e3;
            exc.printStackTrace();
            return null;
        }
    }

    public final void I1I() {
        if (this.mCurrentState != 5 || this.mTextureView == null) {
            return;
        }
        Bitmap bitmap = this.mFullPauseBitmap;
        if ((bitmap == null || bitmap.isRecycled()) && this.mShowPauseCover) {
            try {
                initCover();
            } catch (Exception e) {
                e.printStackTrace();
                this.mFullPauseBitmap = null;
            }
        }
    }

    public final void IL1Iii() {
        ViewCompat.setOnApplyWindowInsetsListener(this, new IL1Iii());
    }

    public final void ILil(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        if (gSYBaseVideoPlayer.mCurrentState == 5 && gSYBaseVideoPlayer.mTextureView != null && this.mShowPauseCover) {
            Bitmap bitmap = gSYBaseVideoPlayer.mFullPauseBitmap;
            if (bitmap != null && !bitmap.isRecycled() && this.mShowPauseCover) {
                this.mFullPauseBitmap = gSYBaseVideoPlayer.mFullPauseBitmap;
                return;
            }
            if (this.mShowPauseCover) {
                try {
                    gSYBaseVideoPlayer.initCover();
                } catch (Exception e) {
                    e.printStackTrace();
                    this.mFullPauseBitmap = null;
                }
            }
        }
    }

    public void checkAutoFullSizeWhenFull() {
        C1261il c1261il;
        if (this.mIfCurrentIsFullscreen) {
            boolean zIsVerticalFullByVideoSize = isVerticalFullByVideoSize();
            p050LL111l.ILil.m2120IL("GSYVideoBase onPrepared isVerticalFullByVideoSize " + zIsVerticalFullByVideoSize);
            if (!zIsVerticalFullByVideoSize || (c1261il = this.mOrientationUtils) == null) {
                return;
            }
            c1261il.LlLI1();
            checkAutoFullWithSizeAndAdaptation(this);
        }
    }

    public void checkAutoFullWithSizeAndAdaptation(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        if (gSYBaseVideoPlayer != null && this.isNeedAutoAdaptation && isAutoFullWithSize() && isVerticalVideo() && isFullHideStatusBar()) {
            this.mInnerHandler.postDelayed(new ILL(gSYBaseVideoPlayer), 100L);
        }
    }

    public void checkoutState() {
        removeCallbacks(this.mCheckoutTask);
        this.mInnerHandler.postDelayed(this.mCheckoutTask, 500L);
    }

    public void clearFullscreenLayout() {
        int iLlLI1;
        if (this.mFullAnimEnd) {
            this.mIfCurrentIsFullscreen = false;
            C1261il c1261il = this.mOrientationUtils;
            if (c1261il != null) {
                iLlLI1 = c1261il.LlLI1();
                this.mOrientationUtils.m2144lL(false);
                C1261il c1261il2 = this.mOrientationUtils;
                if (c1261il2 != null) {
                    c1261il2.iIlLiL();
                    this.mOrientationUtils = null;
                }
            } else {
                iLlLI1 = 0;
            }
            if (!this.mShowFullAnimation) {
                iLlLI1 = 0;
            }
            View viewFindViewById = getViewGroup().findViewById(getFullId());
            if (viewFindViewById != null) {
                ((GSYVideoPlayer) viewFindViewById).mIfCurrentIsFullscreen = false;
            }
            this.mInnerHandler.postDelayed(new IL(), iLlLI1);
        }
    }

    public void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        GSYBaseVideoPlayer gSYBaseVideoPlayer3;
        gSYBaseVideoPlayer2.mHadPlay = gSYBaseVideoPlayer.mHadPlay;
        gSYBaseVideoPlayer2.mPlayTag = gSYBaseVideoPlayer.mPlayTag;
        gSYBaseVideoPlayer2.mPlayPosition = gSYBaseVideoPlayer.mPlayPosition;
        gSYBaseVideoPlayer2.mEffectFilter = gSYBaseVideoPlayer.mEffectFilter;
        gSYBaseVideoPlayer2.mCurrentPosition = gSYBaseVideoPlayer.mCurrentPosition;
        gSYBaseVideoPlayer2.mFullPauseBitmap = gSYBaseVideoPlayer.mFullPauseBitmap;
        gSYBaseVideoPlayer2.mNeedShowWifiTip = gSYBaseVideoPlayer.mNeedShowWifiTip;
        gSYBaseVideoPlayer2.mShrinkImageRes = gSYBaseVideoPlayer.mShrinkImageRes;
        gSYBaseVideoPlayer2.mEnlargeImageRes = gSYBaseVideoPlayer.mEnlargeImageRes;
        gSYBaseVideoPlayer2.mRotate = gSYBaseVideoPlayer.mRotate;
        gSYBaseVideoPlayer2.mShowPauseCover = gSYBaseVideoPlayer.mShowPauseCover;
        gSYBaseVideoPlayer2.mDismissControlTime = gSYBaseVideoPlayer.mDismissControlTime;
        gSYBaseVideoPlayer2.mSeekRatio = gSYBaseVideoPlayer.mSeekRatio;
        gSYBaseVideoPlayer2.mNetChanged = gSYBaseVideoPlayer.mNetChanged;
        gSYBaseVideoPlayer2.mNetSate = gSYBaseVideoPlayer.mNetSate;
        gSYBaseVideoPlayer2.mRotateViewAuto = gSYBaseVideoPlayer.mRotateViewAuto;
        gSYBaseVideoPlayer2.mRotateWithSystem = gSYBaseVideoPlayer.mRotateWithSystem;
        gSYBaseVideoPlayer2.mBackUpPlayingBufferState = gSYBaseVideoPlayer.mBackUpPlayingBufferState;
        gSYBaseVideoPlayer2.mRenderer = gSYBaseVideoPlayer.mRenderer;
        gSYBaseVideoPlayer2.mMode = gSYBaseVideoPlayer.mMode;
        gSYBaseVideoPlayer2.mBackFromFullScreenListener = gSYBaseVideoPlayer.mBackFromFullScreenListener;
        gSYBaseVideoPlayer2.mGSYVideoProgressListener = gSYBaseVideoPlayer.mGSYVideoProgressListener;
        gSYBaseVideoPlayer2.mHadPrepared = gSYBaseVideoPlayer.mHadPrepared;
        gSYBaseVideoPlayer2.mSurfaceErrorPlay = gSYBaseVideoPlayer.mSurfaceErrorPlay;
        gSYBaseVideoPlayer2.mStartAfterPrepared = gSYBaseVideoPlayer.mStartAfterPrepared;
        gSYBaseVideoPlayer2.mPauseBeforePrepared = gSYBaseVideoPlayer.mPauseBeforePrepared;
        gSYBaseVideoPlayer2.mReleaseWhenLossAudio = gSYBaseVideoPlayer.mReleaseWhenLossAudio;
        gSYBaseVideoPlayer2.mVideoAllCallBack = gSYBaseVideoPlayer.mVideoAllCallBack;
        gSYBaseVideoPlayer2.mRotateViewAuto = gSYBaseVideoPlayer.mRotateViewAuto;
        gSYBaseVideoPlayer2.mActionBar = gSYBaseVideoPlayer.mActionBar;
        gSYBaseVideoPlayer2.mStatusBar = gSYBaseVideoPlayer.mStatusBar;
        gSYBaseVideoPlayer2.mAutoFullWithSize = gSYBaseVideoPlayer.mAutoFullWithSize;
        gSYBaseVideoPlayer2.mOverrideExtension = gSYBaseVideoPlayer.mOverrideExtension;
        gSYBaseVideoPlayer2.mNeedOrientationUtils = gSYBaseVideoPlayer.mNeedOrientationUtils;
        gSYBaseVideoPlayer2.onAudioFocusChangeListener = gSYBaseVideoPlayer.onAudioFocusChangeListener;
        if (gSYBaseVideoPlayer.mSetUpLazy) {
            gSYBaseVideoPlayer3 = gSYBaseVideoPlayer2;
            gSYBaseVideoPlayer3.setUpLazy(gSYBaseVideoPlayer.mOriginUrl, gSYBaseVideoPlayer.mCache, gSYBaseVideoPlayer.mCachePath, gSYBaseVideoPlayer.mMapHeadData, gSYBaseVideoPlayer.mTitle);
            gSYBaseVideoPlayer3.mUrl = gSYBaseVideoPlayer.mUrl;
        } else {
            gSYBaseVideoPlayer3 = gSYBaseVideoPlayer2;
            gSYBaseVideoPlayer3.setUp(gSYBaseVideoPlayer.mOriginUrl, gSYBaseVideoPlayer.mCache, gSYBaseVideoPlayer.mCachePath, gSYBaseVideoPlayer.mMapHeadData, gSYBaseVideoPlayer.mTitle);
        }
        gSYBaseVideoPlayer3.setLooping(gSYBaseVideoPlayer.isLooping());
        gSYBaseVideoPlayer3.setIsTouchWigetFull(gSYBaseVideoPlayer.mIsTouchWigetFull);
        gSYBaseVideoPlayer3.setSpeed(gSYBaseVideoPlayer.getSpeed(), gSYBaseVideoPlayer.mSoundTouch, false);
        gSYBaseVideoPlayer3.setStateAndUi(gSYBaseVideoPlayer.mCurrentState);
    }

    public int getSaveBeforeFullSystemUiVisibility() {
        return this.mSystemUiVisibility;
    }

    public boolean isAutoFullWithSize() {
        return this.mAutoFullWithSize;
    }

    public boolean isFullHideActionBar() {
        return this.mActionBar;
    }

    public boolean isFullHideStatusBar() {
        return this.mStatusBar;
    }

    public boolean isLockLand() {
        return this.mLockLand;
    }

    public boolean isLockLandByAutoFullSize() {
        return isAutoFullWithSize() ? isVerticalVideo() : this.mLockLand;
    }

    public boolean isNeedAutoAdaptation() {
        return this.isNeedAutoAdaptation;
    }

    public boolean isNeedOrientationUtils() {
        return this.mNeedOrientationUtils;
    }

    public boolean isOnlyRotateLand() {
        return this.mIsOnlyRotateLand;
    }

    public boolean isRotateViewAuto() {
        if (this.mAutoFullWithSize) {
            return false;
        }
        return this.mRotateViewAuto;
    }

    public boolean isRotateWithSystem() {
        return this.mRotateWithSystem;
    }

    public boolean isShowFullAnimation() {
        return this.mShowFullAnimation;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m9021lLi1LL(Context context, boolean z, boolean z2) {
        getLocationOnScreen(this.mListItemRect);
        if (context instanceof Activity) {
            int iM2114L11I = p050LL111l.IL1Iii.m2114L11I(context);
            int iILil = p050LL111l.IL1Iii.ILil(p050LL111l.IL1Iii.m2111IL(context));
            boolean z3 = (p050LL111l.IL1Iii.m2111IL(context).getWindow().getAttributes().flags & 67108864) == 67108864;
            p050LL111l.ILil.m2120IL("*************isTranslucent*************** " + z3);
            if (z && !z3) {
                int[] iArr = this.mListItemRect;
                iArr[1] = iArr[1] - iM2114L11I;
            }
            if (z2) {
                int[] iArr2 = this.mListItemRect;
                iArr2[1] = iArr2[1] - iILil;
            }
        }
        this.mListItemSize[0] = getWidth();
        this.mListItemSize[1] = getHeight();
    }

    public void onConfigurationChanged(Activity activity, Configuration configuration, C1261il c1261il, boolean z, boolean z2) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 2) {
            if (isIfCurrentIsFullscreen()) {
                return;
            }
            startWindowFullscreen(activity, z, z2);
        } else {
            if (isIfCurrentIsFullscreen() && !isVerticalFullByVideoSize()) {
                backFromFull(activity);
            }
            if (c1261il != null) {
                c1261il.m2144lL(isRotateWithSystem());
            }
        }
    }

    public void setAdaptToEdgeToEdge(boolean z) {
        if (z) {
            IL1Iii();
        } else {
            Ilil();
        }
    }

    public void setAutoFullWithSize(boolean z) {
        this.mAutoFullWithSize = z;
    }

    public void setBackFromFullScreenListener(View.OnClickListener onClickListener) {
        this.mBackFromFullScreenListener = onClickListener;
    }

    public void setFullHideActionBar(boolean z) {
        this.mActionBar = z;
    }

    public void setFullHideStatusBar(boolean z) {
        this.mStatusBar = z;
    }

    public void setLockLand(boolean z) {
        this.mLockLand = z;
    }

    public void setNeedAutoAdaptation(boolean z) {
        this.isNeedAutoAdaptation = z;
    }

    public void setNeedOrientationUtils(boolean z) {
        this.mNeedOrientationUtils = z;
    }

    public void setOnlyRotateLand(boolean z) {
        this.mIsOnlyRotateLand = z;
        C1261il c1261il = this.mOrientationUtils;
        if (c1261il != null) {
            c1261il.llliI(z);
        }
    }

    public void setRotateViewAuto(boolean z) {
        this.mRotateViewAuto = z;
        C1261il c1261il = this.mOrientationUtils;
        if (c1261il != null) {
            c1261il.m2144lL(z);
        }
    }

    public void setRotateWithSystem(boolean z) {
        this.mRotateWithSystem = z;
        C1261il c1261il = this.mOrientationUtils;
        if (c1261il != null) {
            c1261il.m21461(z);
        }
    }

    public void setSaveBeforeFullSystemUiVisibility(int i) {
        this.mSystemUiVisibility = i;
    }

    public void setShowFullAnimation(boolean z) {
        this.mShowFullAnimation = z;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void setSmallVideoTextureView() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null) {
            seekBar.setOnTouchListener(null);
            this.mProgressBar.setVisibility(4);
        }
        ImageView imageView = this.mFullscreenButton;
        if (imageView != null) {
            imageView.setOnTouchListener(null);
            this.mFullscreenButton.setVisibility(4);
        }
        TextView textView = this.mCurrentTimeTextView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        ViewGroup viewGroup = this.mTextureViewContainer;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
        }
        View view = this.mSmallClose;
        if (view != null) {
            view.setVisibility(0);
            this.mSmallClose.setOnClickListener(new ILil());
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m9020IL(ViewGroup viewGroup, int i) {
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById != null && viewFindViewById.getParent() != null) {
            viewGroup.removeView((ViewGroup) viewFindViewById.getParent());
        }
    }

    public void autoAdaptation() {
        Context context = getContext();
        if (isVerticalVideo()) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                setPadding(0, p050LL111l.IL1Iii.m2114L11I(context), 0, 0);
                p050LL111l.ILil.m2120IL("竖屏，系统未将布局下移");
            } else {
                p050LL111l.ILil.m2120IL("竖屏，系统将布局下移；y:" + iArr[1]);
            }
        }
    }

    public void backToNormal() {
        ViewGroup viewGroup = getViewGroup();
        View viewFindViewById = viewGroup.findViewById(getFullId());
        if (viewFindViewById != null) {
            GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) viewFindViewById;
            ILil(gSYVideoPlayer);
            if (this.mShowFullAnimation) {
                TransitionManager.beginDelayedTransition(viewGroup);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYVideoPlayer.getLayoutParams();
                int[] iArr = this.mListItemRect;
                layoutParams.setMargins(iArr[0], iArr[1], 0, 0);
                int[] iArr2 = this.mListItemSize;
                layoutParams.width = iArr2[0];
                layoutParams.height = iArr2[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                this.mInnerHandler.postDelayed(new lLi1LL(viewFindViewById, viewGroup, gSYVideoPlayer), 400L);
                return;
            }
            resolveNormalVideoShow(viewFindViewById, viewGroup, gSYVideoPlayer);
            return;
        }
        resolveNormalVideoShow(null, viewGroup, null);
    }

    public GSYBaseVideoPlayer getCurrentPlayer() {
        if (getFullWindowPlayer() != null) {
            return getFullWindowPlayer();
        }
        if (getSmallWindowPlayer() != null) {
            return getSmallWindowPlayer();
        }
        return this;
    }

    public GSYVideoPlayer getFullWindowPlayer() {
        View viewFindViewById;
        Activity activityM2110ILl = p050LL111l.IL1Iii.m2110ILl(getContext());
        if (activityM2110ILl == null || (viewFindViewById = ((ViewGroup) activityM2110ILl.findViewById(R.id.content)).findViewById(getFullId())) == null) {
            return null;
        }
        return (GSYVideoPlayer) viewFindViewById;
    }

    public GSYVideoPlayer getSmallWindowPlayer() {
        View viewFindViewById = ((ViewGroup) p050LL111l.IL1Iii.m2110ILl(getContext()).findViewById(R.id.content)).findViewById(getSmallId());
        if (viewFindViewById != null) {
            return (GSYVideoPlayer) viewFindViewById;
        }
        return null;
    }

    public ViewGroup getViewGroup() {
        return (ViewGroup) p050LL111l.IL1Iii.m2110ILl(getContext()).findViewById(R.id.content);
    }

    public void hideSmallVideo() {
        ViewGroup viewGroup = getViewGroup();
        GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) viewGroup.findViewById(getSmallId());
        m9020IL(viewGroup, getSmallId());
        this.mCurrentState = getGSYVideoManager().mo9029lLi1LL();
        if (gSYVideoPlayer != null) {
            cloneParams(gSYVideoPlayer, this);
        }
        getGSYVideoManager().mo9022ILl(getGSYVideoManager().mo9030il());
        getGSYVideoManager().mo9027lIiI(null);
        setStateAndUi(this.mCurrentState);
        addTextureView();
        this.mSaveChangeViewTIme = System.currentTimeMillis();
        if (this.mVideoAllCallBack != null) {
            p050LL111l.ILil.m2120IL("onQuitSmallWidget");
            this.mVideoAllCallBack.onQuitSmallWidget(this.mOriginUrl, this.mTitle, this);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        this.mSmallClose = findViewById(R$id.small_close);
    }

    public boolean isVerticalFullByVideoSize() {
        if (isVerticalVideo() && isAutoFullWithSize()) {
            return true;
        }
        return false;
    }

    public boolean isVerticalVideo() {
        int currentVideoHeight = getCurrentVideoHeight();
        int currentVideoWidth = getCurrentVideoWidth();
        p050LL111l.ILil.m2120IL("GSYVideoBase isVerticalVideo  videoHeight " + currentVideoHeight + " videoWidth " + currentVideoWidth);
        StringBuilder sb = new StringBuilder();
        sb.append("GSYVideoBase isVerticalVideo  mRotate ");
        sb.append(this.mRotate);
        p050LL111l.ILil.m2120IL(sb.toString());
        if (currentVideoHeight > 0 && currentVideoWidth > 0) {
            int i = this.mRotate;
            if (i != 90 && i != 270) {
                if (currentVideoHeight <= currentVideoWidth) {
                    return false;
                }
                return true;
            }
            if (currentVideoWidth > currentVideoHeight) {
                return true;
            }
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void lockTouchLogic() {
        super.lockTouchLogic();
        if (!this.mLockCurScreen) {
            C1261il c1261il = this.mOrientationUtils;
            if (c1261il != null) {
                c1261il.m2144lL(isRotateViewAuto());
                return;
            }
            return;
        }
        C1261il c1261il2 = this.mOrientationUtils;
        if (c1261il2 != null) {
            c1261il2.m2144lL(false);
        }
    }

    @Override // p200II.IL1Iii
    public void onBackFullscreen() {
        clearFullscreenLayout();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, p200II.IL1Iii
    public void onInfo(int i, int i2) {
        super.onInfo(i, i2);
        if (i == getGSYVideoManager().ILL()) {
            checkAutoFullSizeWhenFull();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, p200II.IL1Iii
    public void onPrepared() {
        super.onPrepared();
        checkAutoFullSizeWhenFull();
    }

    public void resolveFullVideoShow(Context context, GSYBaseVideoPlayer gSYBaseVideoPlayer, FrameLayout frameLayout) {
        GSYBaseVideoPlayer gSYBaseVideoPlayer2;
        GSYBaseVideoPlayer gSYBaseVideoPlayer3;
        C1261il c1261il;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYBaseVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        gSYBaseVideoPlayer.setLayoutParams(layoutParams);
        gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
        if (this.mNeedOrientationUtils) {
            C1261il c1261il2 = new C1261il((Activity) context, gSYBaseVideoPlayer, getOrientationOption());
            this.mOrientationUtils = c1261il2;
            c1261il2.m2144lL(isRotateViewAuto());
            this.mOrientationUtils.m21461(this.mRotateWithSystem);
            this.mOrientationUtils.llliI(this.mIsOnlyRotateLand);
            gSYBaseVideoPlayer.mOrientationUtils = this.mOrientationUtils;
        }
        boolean zIsVerticalFullByVideoSize = isVerticalFullByVideoSize();
        boolean zIsLockLandByAutoFullSize = isLockLandByAutoFullSize();
        if (isShowFullAnimation()) {
            gSYBaseVideoPlayer2 = this;
            gSYBaseVideoPlayer3 = gSYBaseVideoPlayer;
            this.mInnerHandler.postDelayed(gSYBaseVideoPlayer2.new I1I(zIsVerticalFullByVideoSize, zIsLockLandByAutoFullSize, gSYBaseVideoPlayer3, frameLayout), 300L);
        } else {
            gSYBaseVideoPlayer2 = this;
            gSYBaseVideoPlayer3 = gSYBaseVideoPlayer;
            if (!zIsVerticalFullByVideoSize && zIsLockLandByAutoFullSize && (c1261il = gSYBaseVideoPlayer2.mOrientationUtils) != null) {
                c1261il.I11li1();
            }
            gSYBaseVideoPlayer3.setVisibility(0);
            frameLayout.setVisibility(0);
        }
        if (gSYBaseVideoPlayer2.mVideoAllCallBack != null) {
            p050LL111l.ILil.IL1Iii("onEnterFullscreen");
            gSYBaseVideoPlayer2.mVideoAllCallBack.onEnterFullscreen(gSYBaseVideoPlayer2.mOriginUrl, gSYBaseVideoPlayer2.mTitle, gSYBaseVideoPlayer3);
        }
        gSYBaseVideoPlayer2.mIfCurrentIsFullscreen = true;
        checkoutState();
        checkAutoFullWithSizeAndAdaptation(gSYBaseVideoPlayer3);
    }

    public GSYBaseVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mActionBar = false;
        this.mStatusBar = false;
        this.mShowFullAnimation = true;
        this.mRotateViewAuto = true;
        this.mRotateWithSystem = true;
        this.mLockLand = false;
        this.mAutoFullWithSize = false;
        this.mNeedOrientationUtils = true;
        this.isNeedAutoAdaptation = false;
        this.mFullAnimEnd = true;
        this.mIsOnlyRotateLand = false;
        this.mInnerHandler = new Handler();
        this.mCheckoutTask = new iILLL1();
    }

    public GSYBaseVideoPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mActionBar = false;
        this.mStatusBar = false;
        this.mShowFullAnimation = true;
        this.mRotateViewAuto = true;
        this.mRotateWithSystem = true;
        this.mLockLand = false;
        this.mAutoFullWithSize = false;
        this.mNeedOrientationUtils = true;
        this.isNeedAutoAdaptation = false;
        this.mFullAnimEnd = true;
        this.mIsOnlyRotateLand = false;
        this.mInnerHandler = new Handler();
        this.mCheckoutTask = new iILLL1();
    }
}
