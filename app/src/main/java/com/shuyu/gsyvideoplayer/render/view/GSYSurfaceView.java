package com.shuyu.gsyvideoplayer.render.view;

import I11IIL1.I1I;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.view.PixelCopy;
import android.view.PixelCopy$OnPixelCopyFinishedListener;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;
import p050LL111l.ILil;
import p050LL111l.lLi1LL;
import p200II.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class GSYSurfaceView extends SurfaceView implements SurfaceHolder.Callback2, com.shuyu.gsyvideoplayer.render.view.IL1Iii, lLi1LL.IL1Iii {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public lLi1LL f14085L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public I1I f14086ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public lLi1LL.IL1Iii f14087;

    public class IL1Iii implements PixelCopy$OnPixelCopyFinishedListener {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ HandlerThread f29258I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ p200II.lLi1LL f29259IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Bitmap f29260ILil;

        public IL1Iii(p200II.lLi1LL lli1ll, Bitmap bitmap, HandlerThread handlerThread) {
            this.f29259IL1Iii = lli1ll;
            this.f29260ILil = bitmap;
            this.f29258I1I = handlerThread;
        }

        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                this.f29259IL1Iii.IL1Iii(this.f29260ILil);
            }
            this.f29258I1I.quitSafely();
        }
    }

    public GSYSurfaceView(Context context) {
        super(context);
        m9007lLi1LL();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public View getRenderView() {
        return this;
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void I1I() {
        ILil.m2120IL(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void IL1Iii(p200II.lLi1LL lli1ll, boolean z) {
        Bitmap bitmapM9006iILLL1 = z ? m9006iILLL1() : ILil();
        try {
            HandlerThread handlerThread = new HandlerThread("PixelCopier");
            handlerThread.start();
            if (Build.VERSION.SDK_INT >= 24) {
                PixelCopy.request(this, bitmapM9006iILLL1, new IL1Iii(lli1ll, bitmapM9006iILLL1, handlerThread), new Handler());
                return;
            }
            ILil.m2120IL(getClass().getSimpleName() + " Build.VERSION.SDK_INT < Build.VERSION_CODES.N not support taskShotPic now");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo9005IL(File file, boolean z, iILLL1 iilll1) {
        ILil.m2120IL(getClass().getSimpleName() + " not support saveFrame now, use taskShotPic");
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getCurrentVideoHeight() {
        lLi1LL.IL1Iii iL1Iii = this.f14087;
        if (iL1Iii != null) {
            return iL1Iii.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getCurrentVideoWidth() {
        lLi1LL.IL1Iii iL1Iii = this.f14087;
        if (iL1Iii != null) {
            return iL1Iii.getCurrentVideoWidth();
        }
        return 0;
    }

    public I1I getIGSYSurfaceListener() {
        return this.f14086ill;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getVideoSarDen() {
        lLi1LL.IL1Iii iL1Iii = this.f14087;
        if (iL1Iii != null) {
            return iL1Iii.getVideoSarDen();
        }
        return 0;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getVideoSarNum() {
        lLi1LL.IL1Iii iL1Iii = this.f14087;
        if (iL1Iii != null) {
            return iL1Iii.getVideoSarNum();
        }
        return 0;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m9007lLi1LL() {
        this.f14085L11 = new lLi1LL(this, this);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        this.f14085L11.m2130IL(i, i2, (int) getRotation());
        setMeasuredDimension(this.f14085L11.I1I(), this.f14085L11.ILil());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void setGLEffectFilter(GSYVideoGLView.I1I i1i) {
        ILil.m2120IL(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void setGLMVPMatrix(float[] fArr) {
        ILil.m2120IL(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void setGLRenderer(IiLIl1I.IL1Iii iL1Iii) {
        ILil.m2120IL(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void setRenderMode(int i) {
        ILil.m2120IL(getClass().getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        ILil.m2120IL(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(lLi1LL.IL1Iii iL1Iii) {
        this.f14087 = iL1Iii;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        I1I i1i = this.f14086ill;
        if (i1i != null) {
            i1i.onSurfaceSizeChanged(surfaceHolder.getSurface(), i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        I1I i1i = this.f14086ill;
        if (i1i != null) {
            i1i.onSurfaceAvailable(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        I1I i1i = this.f14086ill;
        if (i1i != null) {
            i1i.onSurfaceDestroyed(surfaceHolder.getSurface());
        }
    }

    public GSYSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m9007lLi1LL();
    }

    public static GSYSurfaceView Ilil(Context context, ViewGroup viewGroup, int i, I1I i1i, lLi1LL.IL1Iii iL1Iii) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYSurfaceView gSYSurfaceView = new GSYSurfaceView(context);
        gSYSurfaceView.setIGSYSurfaceListener(i1i);
        gSYSurfaceView.setVideoParamsListener(iL1Iii);
        gSYSurfaceView.setRotation(i);
        p169ll1111i.IL1Iii.IL1Iii(viewGroup, gSYSurfaceView);
        return gSYSurfaceView;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public Bitmap ILil() {
        if (getSizeW() > 0 && getSizeH() > 0) {
            return Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565);
        }
        return null;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Bitmap m9006iILLL1() {
        if (getSizeW() > 0 && getSizeH() > 0) {
            return Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888);
        }
        return null;
    }

    public void setIGSYSurfaceListener(I1I i1i) {
        getHolder().addCallback(this);
        this.f14086ill = i1i;
    }
}
