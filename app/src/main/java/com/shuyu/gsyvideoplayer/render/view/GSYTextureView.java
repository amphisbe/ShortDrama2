package com.shuyu.gsyvideoplayer.render.view;

import I11IIL1.I1I;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;
import p050LL111l.IL;
import p050LL111l.ILil;
import p050LL111l.lLi1LL;
import p200II.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, com.shuyu.gsyvideoplayer.render.view.IL1Iii, lLi1LL.IL1Iii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Surface f14089IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public lLi1LL f14090L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public SurfaceTexture f14091LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public I1I f14092ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public lLi1LL.IL1Iii f14093;

    public class IL1Iii implements p200II.lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ File f29261IL1Iii;

        public IL1Iii(iILLL1 iilll1, File file) {
            this.f29261IL1Iii = file;
        }

        @Override // p200II.lLi1LL
        public void IL1Iii(Bitmap bitmap) {
            bitmap.getClass();
            p050LL111l.I1I.IL1Iii(bitmap, this.f29261IL1Iii);
            throw null;
        }
    }

    public GSYTextureView(Context context) {
        super(context);
        m9008lLi1LL();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public View getRenderView() {
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    private void m9008lLi1LL() {
        this.f14090L11 = new lLi1LL(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void I1I() {
        ILil.m2120IL(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void IL1Iii(p200II.lLi1LL lli1ll, boolean z) {
        if (z) {
            lli1ll.IL1Iii(m9009iILLL1());
        } else {
            lli1ll.IL1Iii(ILil());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public void mo9005IL(File file, boolean z, iILLL1 iilll1) {
        IL1Iii iL1Iii = new IL1Iii(iilll1, file);
        if (z) {
            iL1Iii.IL1Iii(m9009iILLL1());
        } else {
            iL1Iii.IL1Iii(ILil());
        }
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getCurrentVideoHeight() {
        lLi1LL.IL1Iii iL1Iii = this.f14093;
        if (iL1Iii != null) {
            return iL1Iii.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getCurrentVideoWidth() {
        lLi1LL.IL1Iii iL1Iii = this.f14093;
        if (iL1Iii != null) {
            return iL1Iii.getCurrentVideoWidth();
        }
        return 0;
    }

    public I1I getIGSYSurfaceListener() {
        return this.f14092ill;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getVideoSarDen() {
        lLi1LL.IL1Iii iL1Iii = this.f14093;
        if (iL1Iii != null) {
            return iL1Iii.getVideoSarDen();
        }
        return 0;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getVideoSarNum() {
        lLi1LL.IL1Iii iL1Iii = this.f14093;
        if (iL1Iii != null) {
            return iL1Iii.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.f14090L11.m2130IL(i, i2, (int) getRotation());
        setMeasuredDimension(this.f14090L11.I1I(), this.f14090L11.ILil());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        I1I i1i = this.f14092ill;
        if (i1i != null) {
            i1i.onSurfaceDestroyed(this.f14089IIiI);
        }
        return !IL.m2123IL() || this.f14091LlIl == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        I1I i1i = this.f14092ill;
        if (i1i != null) {
            i1i.onSurfaceSizeChanged(this.f14089IIiI, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        I1I i1i = this.f14092ill;
        if (i1i != null) {
            i1i.onSurfaceUpdated(this.f14089IIiI);
        }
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

    public void setVideoParamsListener(lLi1LL.IL1Iii iL1Iii) {
        this.f14093 = iL1Iii;
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m9008lLi1LL();
    }

    public static GSYTextureView Ilil(Context context, ViewGroup viewGroup, int i, I1I i1i, lLi1LL.IL1Iii iL1Iii) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(i1i);
        gSYTextureView.setVideoParamsListener(iL1Iii);
        gSYTextureView.setRotation(i);
        p169ll1111i.IL1Iii.IL1Iii(viewGroup, gSYTextureView);
        return gSYTextureView;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public Bitmap ILil() {
        if (getSizeW() > 0 && getSizeH() > 0) {
            return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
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
    public Bitmap m9009iILLL1() {
        if (getSizeW() > 0 && getSizeH() > 0) {
            return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
        }
        return null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (IL.m2123IL()) {
            SurfaceTexture surfaceTexture2 = this.f14091LlIl;
            if (surfaceTexture2 == null) {
                this.f14091LlIl = surfaceTexture;
                this.f14089IIiI = new Surface(surfaceTexture);
            } else {
                setSurfaceTexture(surfaceTexture2);
            }
            I1I i1i = this.f14092ill;
            if (i1i != null) {
                i1i.onSurfaceAvailable(this.f14089IIiI);
                return;
            }
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        this.f14089IIiI = surface;
        I1I i1i2 = this.f14092ill;
        if (i1i2 != null) {
            i1i2.onSurfaceAvailable(surface);
        }
    }

    public void setIGSYSurfaceListener(I1I i1i) {
        setSurfaceTextureListener(this);
        this.f14092ill = i1i;
    }

    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }
}
