package com.shuyu.gsyvideoplayer.video.base;

import I11IIL1.I1I;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import p050LL111l.IL;
import p050LL111l.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements I1I, lLi1LL.IL1Iii {
    protected GSYVideoGLView.I1I mEffectFilter;
    protected Bitmap mFullPauseBitmap;
    protected float[] mMatrixGL;
    protected int mMode;
    protected IiLIl1I.IL1Iii mRenderer;
    protected int mRotate;
    protected Surface mSurface;
    protected p169ll1111i.IL1Iii mTextureView;
    protected ViewGroup mTextureViewContainer;

    public GSYTextureRenderView(@NonNull Context context) {
        super(context);
        this.mEffectFilter = new p1931L1il.IL1Iii();
        this.mMatrixGL = null;
        this.mMode = 0;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public abstract /* synthetic */ int getCurrentVideoHeight();

    @Override // p050LL111l.lLi1LL.IL1Iii
    public abstract /* synthetic */ int getCurrentVideoWidth();

    @Override // p050LL111l.lLi1LL.IL1Iii
    public abstract /* synthetic */ int getVideoSarDen();

    @Override // p050LL111l.lLi1LL.IL1Iii
    public abstract /* synthetic */ int getVideoSarNum();

    @Override // I11IIL1.I1I
    public boolean onSurfaceDestroyed(Surface surface) {
        setDisplay(null);
        releaseSurface(surface);
        return true;
    }

    @Override // I11IIL1.I1I
    public void onSurfaceSizeChanged(Surface surface, int i, int i2) {
    }

    public abstract void releasePauseCover();

    public abstract void releaseSurface(Surface surface);

    public abstract void setDisplay(Surface surface);

    public abstract void setSmallVideoTextureView();

    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.mTextureViewContainer.setOnTouchListener(onTouchListener);
        this.mTextureViewContainer.setOnClickListener(null);
        setSmallVideoTextureView();
    }

    public abstract void showPauseCover();

    public void addTextureView() {
        p169ll1111i.IL1Iii iL1Iii = new p169ll1111i.IL1Iii();
        this.mTextureView = iL1Iii;
        iL1Iii.ILil(getContext(), this.mTextureViewContainer, this.mRotate, this, this, this.mEffectFilter, this.mMatrixGL, this.mRenderer, this.mMode);
    }

    public void changeTextureViewShowType() {
        if (this.mTextureView != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams layoutParamsM13446IL = this.mTextureView.m13446IL();
            layoutParamsM13446IL.width = textureParams;
            layoutParamsM13446IL.height = textureParams;
            this.mTextureView.Lil(layoutParamsM13446IL);
        }
    }

    public GSYVideoGLView.I1I getEffectFilter() {
        return this.mEffectFilter;
    }

    public p169ll1111i.IL1Iii getRenderProxy() {
        return this.mTextureView;
    }

    public void initCover() {
        p169ll1111i.IL1Iii iL1Iii = this.mTextureView;
        if (iL1Iii != null) {
            this.mFullPauseBitmap = iL1Iii.m13447IiL();
        }
    }

    public void onSurfaceAvailable(Surface surface) {
        p169ll1111i.IL1Iii iL1Iii = this.mTextureView;
        pauseLogic(surface, iL1Iii != null && (iL1Iii.Ilil() instanceof TextureView));
    }

    public void pauseLogic(Surface surface, boolean z) {
        this.mSurface = surface;
        if (z) {
            showPauseCover();
        }
        setDisplay(this.mSurface);
    }

    public void setCustomGLRenderer(IiLIl1I.IL1Iii iL1Iii) {
        this.mRenderer = iL1Iii;
        p169ll1111i.IL1Iii iL1Iii2 = this.mTextureView;
        if (iL1Iii2 != null) {
            iL1Iii2.m13445ILl(iL1Iii);
        }
    }

    public void setEffectFilter(GSYVideoGLView.I1I i1i) {
        this.mEffectFilter = i1i;
        p169ll1111i.IL1Iii iL1Iii = this.mTextureView;
        if (iL1Iii != null) {
            iL1Iii.m13448Ll1(i1i);
        }
    }

    public void setGLRenderMode(int i) {
        this.mMode = i;
        p169ll1111i.IL1Iii iL1Iii = this.mTextureView;
        if (iL1Iii != null) {
            iL1Iii.m13451lIiI(i);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.mMatrixGL = fArr;
        p169ll1111i.IL1Iii iL1Iii = this.mTextureView;
        if (iL1Iii != null) {
            iL1Iii.LlLI1(fArr);
        }
    }

    public int getTextureParams() {
        if (IL.I1I() != 0) {
            return -2;
        }
        return -1;
    }

    public void onSurfaceUpdated(Surface surface) {
        releasePauseCover();
    }

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mEffectFilter = new p1931L1il.IL1Iii();
        this.mMatrixGL = null;
        this.mMode = 0;
    }

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        this.mEffectFilter = new p1931L1il.IL1Iii();
        this.mMatrixGL = null;
        this.mMode = 0;
    }
}
